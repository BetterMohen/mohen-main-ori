package com.downloader.internal;

import com.downloader.Status;
import com.downloader.core.Core;
import com.downloader.request.DownloadRequest;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes.dex */
public class DownloadRequestQueue {
    private static DownloadRequestQueue instance;
    private final Map<Integer, DownloadRequest> currentRequestMap = new ConcurrentHashMap();
    private final AtomicInteger sequenceGenerator = new AtomicInteger();

    private DownloadRequestQueue() {
    }

    public static void initialize() {
        getInstance();
    }

    public static DownloadRequestQueue getInstance() {
        if (instance == null) {
            synchronized (DownloadRequestQueue.class) {
                if (instance == null) {
                    instance = new DownloadRequestQueue();
                }
            }
        }
        return instance;
    }

    private int getSequenceNumber() {
        return this.sequenceGenerator.incrementAndGet();
    }

    public void pause(int downloadId) {
        DownloadRequest downloadRequest = this.currentRequestMap.get(Integer.valueOf(downloadId));
        if (downloadRequest != null) {
            downloadRequest.setStatus(Status.PAUSED);
        }
    }

    public void resume(int downloadId) {
        DownloadRequest downloadRequest = this.currentRequestMap.get(Integer.valueOf(downloadId));
        if (downloadRequest != null) {
            downloadRequest.setStatus(Status.QUEUED);
            downloadRequest.setFuture(Core.getInstance().getExecutorSupplier().forDownloadTasks().submit(new DownloadRunnable(downloadRequest)));
        }
    }

    private void cancelAndRemoveFromMap(DownloadRequest request) {
        if (request != null) {
            request.cancel();
            this.currentRequestMap.remove(Integer.valueOf(request.getDownloadId()));
        }
    }

    public void cancel(int downloadId) {
        cancelAndRemoveFromMap(this.currentRequestMap.get(Integer.valueOf(downloadId)));
    }

    public void cancel(Object tag) {
        Iterator<Map.Entry<Integer, DownloadRequest>> it = this.currentRequestMap.entrySet().iterator();
        while (it.hasNext()) {
            DownloadRequest value = it.next().getValue();
            if ((value.getTag() instanceof String) && (tag instanceof String)) {
                if (((String) value.getTag()).equals((String) tag)) {
                    cancelAndRemoveFromMap(value);
                }
            } else if (value.getTag().equals(tag)) {
                cancelAndRemoveFromMap(value);
            }
        }
    }

    public void cancelAll() {
        Iterator<Map.Entry<Integer, DownloadRequest>> it = this.currentRequestMap.entrySet().iterator();
        while (it.hasNext()) {
            cancelAndRemoveFromMap(it.next().getValue());
        }
    }

    public Status getStatus(int downloadId) {
        DownloadRequest downloadRequest = this.currentRequestMap.get(Integer.valueOf(downloadId));
        if (downloadRequest != null) {
            return downloadRequest.getStatus();
        }
        return Status.UNKNOWN;
    }

    public void addRequest(DownloadRequest request) {
        this.currentRequestMap.put(Integer.valueOf(request.getDownloadId()), request);
        request.setStatus(Status.QUEUED);
        request.setSequenceNumber(getSequenceNumber());
        request.setFuture(Core.getInstance().getExecutorSupplier().forDownloadTasks().submit(new DownloadRunnable(request)));
    }

    public void finish(DownloadRequest request) {
        this.currentRequestMap.remove(Integer.valueOf(request.getDownloadId()));
    }
}
