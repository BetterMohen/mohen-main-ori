package com.downloader.internal;

import com.downloader.Error;
import com.downloader.Progress;
import com.downloader.Response;
import com.downloader.Status;
import com.downloader.database.DownloadModel;
import com.downloader.handler.ProgressHandler;
import com.downloader.httpclient.HttpClient;
import com.downloader.internal.stream.FileDownloadOutputStream;
import com.downloader.internal.stream.FileDownloadRandomAccessFile;
import com.downloader.request.DownloadRequest;
import com.downloader.utils.Utils;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;

/* JADX INFO: loaded from: classes.dex */
public class DownloadTask {
    private static final int BUFFER_SIZE = 4096;
    private static final long MIN_BYTES_FOR_SYNC = 65536;
    private static final long TIME_GAP_FOR_SYNC = 2000;
    private String eTag;
    private HttpClient httpClient;
    private InputStream inputStream;
    private boolean isResumeSupported;
    private long lastSyncBytes;
    private long lastSyncTime;
    private FileDownloadOutputStream outputStream;
    private ProgressHandler progressHandler;
    private final DownloadRequest request;
    private int responseCode;
    private String tempPath;
    private long totalBytes;

    private DownloadTask(DownloadRequest request) {
        this.request = request;
    }

    static DownloadTask create(DownloadRequest request) {
        return new DownloadTask(request);
    }

    Response run() {
        Response response = new Response();
        if (this.request.getStatus() == Status.CANCELLED) {
            response.setCancelled(true);
            return response;
        }
        try {
            if (this.request.getStatus() == Status.PAUSED) {
                response.setPaused(true);
                return response;
            }
            try {
                if (this.request.getOnProgressListener() != null) {
                    this.progressHandler = new ProgressHandler(this.request.getOnProgressListener());
                }
                this.tempPath = Utils.getTempPath(this.request.getDirPath(), this.request.getFileName());
                File file = new File(this.tempPath);
                DownloadModel downloadModelIfAlreadyPresentInDatabase = getDownloadModelIfAlreadyPresentInDatabase();
                DownloadModel downloadModel = null;
                if (downloadModelIfAlreadyPresentInDatabase != null) {
                    if (file.exists()) {
                        this.request.setTotalBytes(downloadModelIfAlreadyPresentInDatabase.getTotalBytes());
                        this.request.setDownloadedBytes(downloadModelIfAlreadyPresentInDatabase.getDownloadedBytes());
                    } else {
                        removeNoMoreNeededModelFromDatabase();
                        this.request.setDownloadedBytes(0L);
                        this.request.setTotalBytes(0L);
                        downloadModelIfAlreadyPresentInDatabase = null;
                    }
                }
                HttpClient httpClient = ComponentHolder.getInstance().getHttpClient();
                this.httpClient = httpClient;
                httpClient.connect(this.request);
                if (this.request.getStatus() == Status.CANCELLED) {
                    response.setCancelled(true);
                } else if (this.request.getStatus() == Status.PAUSED) {
                    response.setPaused(true);
                } else {
                    HttpClient redirectedConnectionIfAny = Utils.getRedirectedConnectionIfAny(this.httpClient, this.request);
                    this.httpClient = redirectedConnectionIfAny;
                    this.responseCode = redirectedConnectionIfAny.getResponseCode();
                    this.eTag = this.httpClient.getResponseHeader("ETag");
                    if (!checkIfFreshStartRequiredAndStart(downloadModelIfAlreadyPresentInDatabase)) {
                        downloadModel = downloadModelIfAlreadyPresentInDatabase;
                    }
                    if (!isSuccessful()) {
                        Error error = new Error();
                        error.setServerError(true);
                        error.setServerErrorMessage(convertStreamToString(this.httpClient.getErrorStream()));
                        error.setHeaderFields(this.httpClient.getHeaderFields());
                        error.setResponseCode(this.responseCode);
                        response.setError(error);
                    } else {
                        setResumeSupportedOrNot();
                        this.totalBytes = this.request.getTotalBytes();
                        if (!this.isResumeSupported) {
                            deleteTempFile();
                        }
                        if (this.totalBytes == 0) {
                            long contentLength = this.httpClient.getContentLength();
                            this.totalBytes = contentLength;
                            this.request.setTotalBytes(contentLength);
                        }
                        if (this.isResumeSupported && downloadModel == null) {
                            createAndInsertNewModel();
                        }
                        if (this.request.getStatus() == Status.CANCELLED) {
                            response.setCancelled(true);
                        } else if (this.request.getStatus() == Status.PAUSED) {
                            response.setPaused(true);
                        } else {
                            this.request.deliverStartEvent();
                            this.inputStream = this.httpClient.getInputStream();
                            byte[] bArr = new byte[4096];
                            if (!file.exists() && (file.getParentFile() == null || file.getParentFile().exists() || file.getParentFile().mkdirs())) {
                                file.createNewFile();
                            }
                            this.outputStream = FileDownloadRandomAccessFile.create(file);
                            if (this.isResumeSupported && this.request.getDownloadedBytes() != 0) {
                                this.outputStream.seek(this.request.getDownloadedBytes());
                            }
                            if (this.request.getStatus() == Status.CANCELLED) {
                                response.setCancelled(true);
                            } else if (this.request.getStatus() == Status.PAUSED) {
                                response.setPaused(true);
                            } else {
                                do {
                                    int i = this.inputStream.read(bArr, 0, 4096);
                                    if (i != -1) {
                                        this.outputStream.write(bArr, 0, i);
                                        DownloadRequest downloadRequest = this.request;
                                        downloadRequest.setDownloadedBytes(downloadRequest.getDownloadedBytes() + ((long) i));
                                        sendProgress();
                                        syncIfRequired(this.outputStream);
                                        if (this.request.getStatus() == Status.CANCELLED) {
                                            response.setCancelled(true);
                                        }
                                    } else {
                                        Utils.renameFileName(this.tempPath, Utils.getPath(this.request.getDirPath(), this.request.getFileName()));
                                        response.setSuccessful(true);
                                        if (this.isResumeSupported) {
                                            removeNoMoreNeededModelFromDatabase();
                                        }
                                        closeAllSafely(this.outputStream);
                                        return response;
                                    }
                                } while (this.request.getStatus() != Status.PAUSED);
                                sync(this.outputStream);
                                response.setPaused(true);
                            }
                        }
                    }
                }
                closeAllSafely(this.outputStream);
                return response;
            } catch (IOException | IllegalAccessException e) {
                if (!this.isResumeSupported) {
                    deleteTempFile();
                }
                Error error2 = new Error();
                error2.setConnectionError(true);
                error2.setConnectionException(e);
                response.setError(error2);
            }
        } catch (Throwable th) {
            closeAllSafely(this.outputStream);
            throw th;
        }
    }

    private void deleteTempFile() {
        File file = new File(this.tempPath);
        if (file.exists()) {
            file.delete();
        }
    }

    private boolean isSuccessful() {
        int i = this.responseCode;
        return i >= 200 && i < 300;
    }

    private void setResumeSupportedOrNot() {
        this.isResumeSupported = this.responseCode == 206;
    }

    private boolean checkIfFreshStartRequiredAndStart(DownloadModel model) throws IllegalAccessException, IOException {
        if (this.responseCode != 416 && !isETagChanged(model)) {
            return false;
        }
        if (model != null) {
            removeNoMoreNeededModelFromDatabase();
        }
        deleteTempFile();
        this.request.setDownloadedBytes(0L);
        this.request.setTotalBytes(0L);
        HttpClient httpClient = ComponentHolder.getInstance().getHttpClient();
        this.httpClient = httpClient;
        httpClient.connect(this.request);
        HttpClient redirectedConnectionIfAny = Utils.getRedirectedConnectionIfAny(this.httpClient, this.request);
        this.httpClient = redirectedConnectionIfAny;
        this.responseCode = redirectedConnectionIfAny.getResponseCode();
        return true;
    }

    private boolean isETagChanged(DownloadModel model) {
        return (this.eTag == null || model == null || model.getETag() == null || model.getETag().equals(this.eTag)) ? false : true;
    }

    private DownloadModel getDownloadModelIfAlreadyPresentInDatabase() {
        return ComponentHolder.getInstance().getDbHelper().find(this.request.getDownloadId());
    }

    private void createAndInsertNewModel() {
        DownloadModel downloadModel = new DownloadModel();
        downloadModel.setId(this.request.getDownloadId());
        downloadModel.setUrl(this.request.getUrl());
        downloadModel.setETag(this.eTag);
        downloadModel.setDirPath(this.request.getDirPath());
        downloadModel.setFileName(this.request.getFileName());
        downloadModel.setDownloadedBytes(this.request.getDownloadedBytes());
        downloadModel.setTotalBytes(this.totalBytes);
        downloadModel.setLastModifiedAt(System.currentTimeMillis());
        ComponentHolder.getInstance().getDbHelper().insert(downloadModel);
    }

    private void removeNoMoreNeededModelFromDatabase() {
        ComponentHolder.getInstance().getDbHelper().remove(this.request.getDownloadId());
    }

    private void sendProgress() {
        ProgressHandler progressHandler;
        if (this.request.getStatus() == Status.CANCELLED || (progressHandler = this.progressHandler) == null) {
            return;
        }
        progressHandler.obtainMessage(1, new Progress(this.request.getDownloadedBytes(), this.totalBytes)).sendToTarget();
    }

    private void syncIfRequired(FileDownloadOutputStream outputStream) {
        long downloadedBytes = this.request.getDownloadedBytes();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = downloadedBytes - this.lastSyncBytes;
        long j2 = jCurrentTimeMillis - this.lastSyncTime;
        if (j <= 65536 || j2 <= 2000) {
            return;
        }
        sync(outputStream);
        this.lastSyncBytes = downloadedBytes;
        this.lastSyncTime = jCurrentTimeMillis;
    }

    private void sync(FileDownloadOutputStream outputStream) {
        boolean z;
        try {
            outputStream.flushAndSync();
            z = true;
        } catch (IOException e) {
            e.printStackTrace();
            z = false;
        }
        if (z && this.isResumeSupported) {
            ComponentHolder.getInstance().getDbHelper().updateProgress(this.request.getDownloadId(), this.request.getDownloadedBytes(), System.currentTimeMillis());
        }
    }

    private void closeAllSafely(FileDownloadOutputStream outputStream) {
        HttpClient httpClient = this.httpClient;
        if (httpClient != null) {
            try {
                httpClient.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        InputStream inputStream = this.inputStream;
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (IOException e2) {
                e2.printStackTrace();
            }
        }
        if (outputStream != null) {
            try {
                try {
                    sync(outputStream);
                } finally {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                    }
                }
            } catch (Exception e4) {
                e4.printStackTrace();
            }
        }
    }

    private String convertStreamToString(InputStream stream) throws Throwable {
        StringBuilder sb = new StringBuilder();
        if (stream != null) {
            BufferedReader bufferedReader = null;
            try {
                try {
                    BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(stream));
                    while (true) {
                        try {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            sb.append(line);
                        } catch (IOException unused) {
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                bufferedReader.close();
                            }
                            return sb.toString();
                        } catch (Throwable th) {
                            th = th;
                            bufferedReader = bufferedReader2;
                            if (bufferedReader != null) {
                                try {
                                    bufferedReader.close();
                                } catch (IOException | NullPointerException unused2) {
                                }
                            }
                            throw th;
                        }
                    }
                    bufferedReader2.close();
                } catch (IOException unused3) {
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (IOException | NullPointerException unused4) {
            }
        }
        return sb.toString();
    }
}
