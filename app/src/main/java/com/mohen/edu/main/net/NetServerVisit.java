package com.mohen.edu.main.net;

import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.downloader.Error;
import com.downloader.OnDownloadListener;
import com.downloader.OnProgressListener;
import com.downloader.PRDownloader;
import com.downloader.Progress;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.client.MoHenHttpClient;
import com.mohen.edu.main.util.Base64Utils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

/* JADX INFO: loaded from: classes.dex */
public class NetServerVisit {

    public interface ServerVisitCallback {
        void executeFail(String str);

        void executeProgress(int i);

        void executeSuccess(String str);
    }

    public static String doGet(String str) {
        InputStream inputStream = null;
        try {
            try {
                Log.d("johnson", "doGet url is " + str);
                HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
                httpURLConnection.setConnectTimeout(5000);
                httpURLConnection.setRequestMethod("GET");
                if (httpURLConnection.getResponseCode() == 200) {
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    String strDealResponseResult = dealResponseResult(inputStream2);
                    try {
                        inputStream2.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return strDealResponseResult;
                }
                InputStream inputStream3 = httpURLConnection.getInputStream();
                ExecuteResult executeResult = new ExecuteResult();
                executeResult.setData(dealResponseResult(inputStream3));
                executeResult.setResult(-1);
                String jSONString = JSONObject.toJSONString(executeResult);
                try {
                    inputStream3.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return jSONString;
            } catch (IOException e3) {
                e3.printStackTrace();
                ExecuteResult executeResult2 = new ExecuteResult();
                executeResult2.setResult(-1);
                executeResult2.setData(e3.getMessage());
                String jSONString2 = JSONObject.toJSONString(executeResult2);
                try {
                    inputStream.close();
                } catch (Exception e4) {
                    e4.printStackTrace();
                }
                return jSONString2;
            }
        } catch (Throwable th) {
            try {
                inputStream.close();
            } catch (Exception e5) {
                e5.printStackTrace();
            }
            throw th;
        }
    }

    public static String doPost(String str, String str2) throws Throwable {
        OutputStream outputStream = null;
        InputStream inputStream = null;
        outputStream = null;
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            httpURLConnection.setConnectTimeout(5000);
            httpURLConnection.setRequestMethod("POST");
            httpURLConnection.setRequestProperty("Content-Type", "application/x-www-form-urlencoded");
            httpURLConnection.setRequestProperty("Content-Length", str2.length() + "");
            httpURLConnection.setDoOutput(true);
            OutputStream outputStream2 = httpURLConnection.getOutputStream();
            try {
                outputStream2.write(str2.getBytes());
                if (httpURLConnection.getResponseCode() == 200) {
                    InputStream inputStream2 = httpURLConnection.getInputStream();
                    ExecuteResult executeResult = new ExecuteResult();
                    executeResult.setData(dealResponseResult(inputStream2));
                    executeResult.setResult(0);
                    String jSONString = JSONObject.toJSONString(executeResult);
                    try {
                        outputStream2.close();
                        inputStream2.close();
                    } catch (Exception e) {
                        e.printStackTrace();
                    }
                    return jSONString;
                }
                InputStream inputStream3 = httpURLConnection.getInputStream();
                ExecuteResult executeResult2 = new ExecuteResult();
                executeResult2.setData(dealResponseResult(inputStream3));
                executeResult2.setResult(-1);
                String jSONString2 = JSONObject.toJSONString(executeResult2);
                try {
                    outputStream2.close();
                    inputStream3.close();
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                return jSONString2;
            } catch (IOException e3) {
                e = e3;
                outputStream = outputStream2;
                try {
                    e.printStackTrace();
                    ExecuteResult executeResult3 = new ExecuteResult();
                    executeResult3.setData(e.getMessage());
                    executeResult3.setResult(-1);
                    String jSONString3 = JSONObject.toJSONString(executeResult3);
                    try {
                        outputStream.close();
                        outputStream.close();
                    } catch (Exception e4) {
                        e4.printStackTrace();
                    }
                    return jSONString3;
                } catch (Throwable th) {
                    th = th;
                    try {
                        outputStream.close();
                        inputStream.close();
                    } catch (Exception e5) {
                        e5.printStackTrace();
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                inputStream = null;
                outputStream = outputStream2;
                outputStream.close();
                inputStream.close();
                throw th;
            }
        } catch (IOException e6) {
            e = e6;
        } catch (Throwable th3) {
            th = th3;
            inputStream = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.io.FileOutputStream, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public static String download(String str, String str2) throws Throwable {
        FileOutputStream fileOutputStream;
        InputStream r1 = null;
        r1 = null;
        try {
            String str3 = "/sdcard/mohen/" + str2;
            File file = new File(str3);
            if (file.exists()) {
                ExecuteResult executeResult = new ExecuteResult();
                executeResult.setResult(0);
                executeResult.setData(Base64Utils.imageToBase64(str3));
                String jSONString = JSONObject.toJSONString(executeResult);
                try {
                    r1.close();
                    r1.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
                return jSONString;
            }
            InputStream inputStream = ((HttpURLConnection) new URL(str).openConnection()).getInputStream();
            try {
                fileOutputStream = new FileOutputStream(file);
                try {
                    byte[] bArr = new byte[4096];
                    while (inputStream.read(bArr) != -1) {
                        fileOutputStream.write(bArr);
                        fileOutputStream.flush();
                    }
                    ExecuteResult executeResult2 = new ExecuteResult();
                    executeResult2.setResult(0);
                    executeResult2.setData(Base64Utils.imageToBase64(str3));
                    String jSONString2 = JSONObject.toJSONString(executeResult2);
                    try {
                        inputStream.close();
                        fileOutputStream.close();
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                    return jSONString2;
                } catch (Exception e3) {
                    e = e3;
                    r1 = inputStream;
                    e = e;
                    try {
                        e.printStackTrace();
                        ExecuteResult executeResult3 = new ExecuteResult();
                        executeResult3.setResult(-1);
                        executeResult3.setData(e.getMessage());
                        String jSONString3 = JSONObject.toJSONString(executeResult3);
                        try {
                            r1.close();
                            fileOutputStream.close();
                        } catch (Exception e4) {
                            e4.printStackTrace();
                        }
                        return jSONString3;
                    } catch (Throwable th) {
                        th = th;
                        try {
                            r1.close();
                            fileOutputStream.close();
                        } catch (Exception e5) {
                            e5.printStackTrace();
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r1 = inputStream;
                    th = th;
                    r1.close();
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Exception e6) {
                e = e6;
                fileOutputStream = null;
            } catch (Throwable th3) {
                th = th3;
                fileOutputStream = null;
            }
        } catch (Exception e7) {
            e = e7;
            fileOutputStream = null;
        } catch (Throwable th4) {
            th = th4;
            fileOutputStream = null;
        }
    }

    public static void doGetAsync(String str) {
        MoHenHttpClient.okHttpGet(str, new RequestParams(), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.net.NetServerVisit.1
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str2, String str3) {
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str2, String str3) {
            }
        });
    }

    public static void downloadAsync(String str, String str2) {
        PRDownloader.download(str, "", str2).build().setOnProgressListener(new OnProgressListener() { // from class: com.mohen.edu.main.net.NetServerVisit.3
            @Override // com.downloader.OnProgressListener
            public void onProgress(Progress progress) {
            }
        }).start(new OnDownloadListener() { // from class: com.mohen.edu.main.net.NetServerVisit.2
            @Override // com.downloader.OnDownloadListener
            public void onDownloadComplete() {
            }

            @Override // com.downloader.OnDownloadListener
            public void onError(Error error) {
            }
        });
    }

    public static void getModuleUUID(String str, String str2, final ServerVisitCallback serverVisitCallback) {
        MoHenHttpClient.okHttpGet(str, getModuleUUIDParams(str2), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.net.NetServerVisit.4
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str3, String str4) {
                ServerVisitCallback serverVisitCallback2 = serverVisitCallback;
                if (serverVisitCallback2 != null) {
                    serverVisitCallback2.executeSuccess(str3);
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str3, String str4) {
                ServerVisitCallback serverVisitCallback2 = serverVisitCallback;
                if (serverVisitCallback2 != null) {
                    serverVisitCallback2.executeFail(str3);
                }
            }
        });
    }

    public static void getModuleInfo(final ServerVisitCallback serverVisitCallback, String str, String str2) {
        MoHenHttpClient.okHttpGet(str, getModuleFileInfoParams(str2), new MoHenHttpClient.OkHttpCallBack() { // from class: com.mohen.edu.main.net.NetServerVisit.5
            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onResponse(String str3, String str4) {
                Log.d("johnson", "set default bind success, content is " + str3);
                ServerVisitCallback serverVisitCallback2 = serverVisitCallback;
                if (serverVisitCallback2 != null) {
                    serverVisitCallback2.executeSuccess(str3);
                }
            }

            @Override // com.mohen.edu.main.client.MoHenHttpClient.OkHttpCallBack
            public void onFailure(String str3, String str4) {
                Log.d("johnson", "set default bind fail, error is " + str3);
                ServerVisitCallback serverVisitCallback2 = serverVisitCallback;
                if (serverVisitCallback2 != null) {
                    serverVisitCallback2.executeFail(str3);
                }
            }
        });
    }

    private static RequestParams getModuleFileInfoParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Load");
        requestParams.put("mode", NetConfig.MODULE_FILE_MODE_KEY);
        requestParams.put(NetConfig.ROOT_KEY, str);
        requestParams.put("type", "1");
        return requestParams;
    }

    private static RequestParams getModuleUUIDParams(String str) {
        RequestParams requestParams = new RequestParams();
        requestParams.put("cmd", "Load");
        requestParams.put("mode", NetConfig.MODULE_UUID_MODE_KEY);
        requestParams.put(NetConfig.ROOT_KEY, str);
        return requestParams;
    }

    private static String dealResponseResult(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            try {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return new String(byteArrayOutputStream.toByteArray());
    }
}
