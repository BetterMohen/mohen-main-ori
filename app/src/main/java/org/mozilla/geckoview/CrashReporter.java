package org.mozilla.geckoview;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.itextpdf.text.pdf.BidiOrder;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLDecoder;
import java.nio.channels.Channels;
import java.nio.channels.FileChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.zip.GZIPOutputStream;
import org.apache.commons.lang3.StringUtils;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.gecko.util.ProxySelector;

/* JADX INFO: loaded from: classes3.dex */
public class CrashReporter {
    private static final String LOGTAG = "GeckoCrashReporter";
    private static final String MINIDUMP_SHA256_HASH_KEY = "MinidumpSha256Hash";
    private static final String MINI_DUMP_PATH_KEY = "upload_file_minidump";
    private static final String NOTES_KEY = "Notes";
    private static final String PRODUCT_ID = "{eeb82917-e434-4870-8148-5c03d4caa81b}";
    private static final String PRODUCT_ID_KEY = "ProductID";
    private static final String PRODUCT_NAME_KEY = "ProductName";
    private static final String PAGE_URL_KEY = "URL";
    private static final String SERVER_URL_KEY = "ServerURL";
    private static final String STACK_TRACES_KEY = "StackTraces";
    private static final List<String> IGNORE_KEYS = Arrays.asList(PAGE_URL_KEY, SERVER_URL_KEY, STACK_TRACES_KEY);

    public static GeckoResult<String> sendCrashReport(Context context, Intent intent, String str) throws URISyntaxException, IOException {
        return sendCrashReport(context, intent.getExtras(), str);
    }

    public static GeckoResult<String> sendCrashReport(Context context, Bundle bundle, String str) throws URISyntaxException, IOException {
        return sendCrashReport(context, new File(bundle.getString(GeckoRuntime.EXTRA_MINIDUMP_PATH)), new File(bundle.getString(GeckoRuntime.EXTRA_EXTRAS_PATH)), str);
    }

    public static GeckoResult<String> sendCrashReport(Context context, File file, File file2, String str) throws URISyntaxException, IOException {
        JSONObject crashAnnotations = getCrashAnnotations(context, file, file2, str);
        String strOptString = crashAnnotations.optString(SERVER_URL_KEY, null);
        if (strOptString == null) {
            return GeckoResult.fromException(new Exception("No server url present"));
        }
        Iterator<String> it = IGNORE_KEYS.iterator();
        while (it.hasNext()) {
            crashAnnotations.remove(it.next());
        }
        return sendCrashReport(strOptString, file, crashAnnotations);
    }

    public static GeckoResult<String> sendCrashReport(String str, File file, JSONObject jSONObject) throws Throwable {
        Log.d(LOGTAG, "Sending crash report: " + file.getPath());
        HttpURLConnection httpURLConnection = null;
        bufferedReader = null;
        BufferedReader bufferedReader = null;
        httpURLConnection = null;
        try {
            try {
                URL url = new URL(URLDecoder.decode(str, "UTF-8"));
                HttpURLConnection httpURLConnection2 = (HttpURLConnection) ProxySelector.openConnectionWithProxy(new URI(url.getProtocol(), url.getUserInfo(), url.getHost(), url.getPort(), url.getPath(), url.getQuery(), url.getRef()));
                try {
                    httpURLConnection2.setRequestMethod("POST");
                    String strGenerateBoundary = generateBoundary();
                    httpURLConnection2.setDoOutput(true);
                    httpURLConnection2.setRequestProperty("Content-Type", "multipart/form-data; boundary=" + strGenerateBoundary);
                    httpURLConnection2.setRequestProperty("Content-Encoding", "gzip");
                    GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(httpURLConnection2.getOutputStream());
                    sendAnnotations(gZIPOutputStream, strGenerateBoundary, jSONObject);
                    sendFile(gZIPOutputStream, strGenerateBoundary, MINI_DUMP_PATH_KEY, file);
                    gZIPOutputStream.write(("\r\n--" + strGenerateBoundary + "--\r\n").getBytes());
                    gZIPOutputStream.flush();
                    gZIPOutputStream.close();
                    try {
                        try {
                            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(httpURLConnection2.getInputStream()));
                            try {
                                HashMap<String, String> stringsFromReader = readStringsFromReader(bufferedReader2);
                                if (httpURLConnection2.getResponseCode() == 200) {
                                    String str2 = stringsFromReader.get("CrashID");
                                    if (str2 != null) {
                                        Log.i(LOGTAG, "Successfully sent crash report: " + str2);
                                        GeckoResult<String> geckoResultFromValue = GeckoResult.fromValue(str2);
                                        try {
                                            bufferedReader2.close();
                                            if (httpURLConnection2 != null) {
                                                httpURLConnection2.disconnect();
                                            }
                                            return geckoResultFromValue;
                                        } catch (IOException e) {
                                            GeckoResult<String> geckoResultFromException = GeckoResult.fromException(new Exception("Failed to submit crash report", e));
                                            if (httpURLConnection2 != null) {
                                                httpURLConnection2.disconnect();
                                            }
                                            return geckoResultFromException;
                                        }
                                    }
                                    Log.i(LOGTAG, "Server rejected crash report");
                                } else {
                                    Log.w(LOGTAG, "Received failure HTTP response code from server: " + httpURLConnection2.getResponseCode());
                                }
                                try {
                                    bufferedReader2.close();
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    return GeckoResult.fromException(new Exception("Failed to submit crash report"));
                                } catch (IOException e2) {
                                    GeckoResult<String> geckoResultFromException2 = GeckoResult.fromException(new Exception("Failed to submit crash report", e2));
                                    if (httpURLConnection2 != null) {
                                        httpURLConnection2.disconnect();
                                    }
                                    return geckoResultFromException2;
                                }
                            } catch (Exception e3) {
                                e = e3;
                                bufferedReader = bufferedReader2;
                                GeckoResult<String> geckoResultFromException3 = GeckoResult.fromException(new Exception("Failed to submit crash report", e));
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e4) {
                                        GeckoResult<String> geckoResultFromException4 = GeckoResult.fromException(new Exception("Failed to submit crash report", e4));
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        return geckoResultFromException4;
                                    }
                                }
                                if (httpURLConnection2 != null) {
                                    httpURLConnection2.disconnect();
                                }
                                return geckoResultFromException3;
                            } catch (Throwable th) {
                                th = th;
                                bufferedReader = bufferedReader2;
                                if (bufferedReader != null) {
                                    try {
                                        bufferedReader.close();
                                    } catch (IOException e5) {
                                        GeckoResult<String> geckoResultFromException5 = GeckoResult.fromException(new Exception("Failed to submit crash report", e5));
                                        if (httpURLConnection2 != null) {
                                            httpURLConnection2.disconnect();
                                        }
                                        return geckoResultFromException5;
                                    }
                                }
                                throw th;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e7) {
                    e = e7;
                    httpURLConnection = httpURLConnection2;
                    GeckoResult<String> geckoResultFromException6 = GeckoResult.fromException(new Exception("Failed to submit crash report", e));
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    return geckoResultFromException6;
                } catch (Throwable th3) {
                    th = th3;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (Exception e8) {
            e = e8;
        }
    }

    private static String computeMinidumpHash(File file) throws IOException {
        int i;
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                byte[] bArr = new byte[4096];
                while (true) {
                    int i2 = fileInputStream.read(bArr);
                    if (i2 == -1) {
                        break;
                    }
                    messageDigest.update(bArr, 0, i2);
                }
                fileInputStream.close();
                byte[] bArrDigest = messageDigest.digest();
                StringBuilder sb = new StringBuilder(64);
                for (i = 0; i < bArrDigest.length; i++) {
                    sb.append(Integer.toHexString((bArrDigest[i] & 240) >> 4));
                    sb.append(Integer.toHexString(bArrDigest[i] & BidiOrder.f258B));
                }
                return sb.toString();
            } catch (NoSuchAlgorithmException e) {
                throw new IOException(e);
            }
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    private static HashMap<String, String> readStringsFromReader(BufferedReader bufferedReader) throws IOException {
        HashMap<String, String> map = new HashMap<>();
        while (true) {
            String line = bufferedReader.readLine();
            if (line == null) {
                return map;
            }
            int iIndexOf = line.indexOf(61);
            if (iIndexOf != -1) {
                map.put(line.substring(0, iIndexOf), unescape(line.substring(iIndexOf + 1)));
            }
        }
    }

    private static JSONObject readExtraFile(String str) throws JSONException, IOException {
        byte[] bArr = new byte[4096];
        FileInputStream fileInputStream = new FileInputStream(str);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        while (true) {
            int i = fileInputStream.read(bArr);
            if (i != -1) {
                byteArrayOutputStream.write(bArr, 0, i);
            } else {
                return new JSONObject(new String(byteArrayOutputStream.toByteArray(), "UTF-8"));
            }
        }
    }

    private static JSONObject getCrashAnnotations(Context context, File file, File file2, String str) throws IOException {
        try {
            JSONObject extraFile = readExtraFile(file2.getPath());
            try {
                extraFile.put(MINIDUMP_SHA256_HASH_KEY, computeMinidumpHash(file));
            } catch (Exception e) {
                Log.e(LOGTAG, "exception while computing the minidump hash: ", e);
            }
            extraFile.put(PRODUCT_NAME_KEY, str);
            extraFile.put(PRODUCT_ID_KEY, PRODUCT_ID);
            extraFile.put("Android_Manufacturer", Build.MANUFACTURER);
            extraFile.put("Android_Model", Build.MODEL);
            extraFile.put("Android_Board", Build.BOARD);
            extraFile.put("Android_Brand", Build.BRAND);
            extraFile.put("Android_Device", Build.DEVICE);
            extraFile.put("Android_Display", Build.DISPLAY);
            extraFile.put("Android_Fingerprint", Build.FINGERPRINT);
            extraFile.put("Android_CPU_ABI", Build.CPU_ABI);
            extraFile.put("Android_PackageName", context.getPackageName());
            try {
                extraFile.put("Android_CPU_ABI2", Build.CPU_ABI2);
                extraFile.put("Android_Hardware", Build.HARDWARE);
            } catch (Exception e2) {
                Log.e(LOGTAG, "Exception while sending SDK version 8 keys", e2);
            }
            extraFile.put("Android_Version", Build.VERSION.SDK_INT + " (" + Build.VERSION.CODENAME + LatexConstant.Parenthesis_Right);
            return extraFile;
        } catch (JSONException e3) {
            throw new IOException(e3);
        }
    }

    private static String generateBoundary() {
        return String.format("---------------------------%08X%08X", Integer.valueOf((int) (Math.random() * 2.147483647E9d)), Integer.valueOf((int) (Math.random() * 2.147483647E9d)));
    }

    private static void sendAnnotations(OutputStream outputStream, String str, JSONObject jSONObject) throws IOException {
        outputStream.write(("--" + str + "\r\nContent-Disposition: form-data; name=\"extra\"; filename=\"extra.json\"\r\nContent-Type: application/json\r\n\r\n").getBytes());
        outputStream.write(jSONObject.toString().getBytes("UTF-8"));
        outputStream.write(10);
    }

    private static void sendFile(OutputStream outputStream, String str, String str2, File file) throws IOException {
        outputStream.write(("--" + str + "\r\nContent-Disposition: form-data; name=\"" + str2 + "\"; filename=\"" + file.getName() + "\"\r\nContent-Type: application/octet-stream\r\n\r\n").getBytes());
        FileChannel channel = new FileInputStream(file).getChannel();
        channel.transferTo(0L, channel.size(), Channels.newChannel(outputStream));
        channel.close();
    }

    private static String unescape(String str) {
        return str.replaceAll("\\\\\\\\", "\\").replaceAll("\\\\n", StringUtils.f779LF).replaceAll("\\\\t", "\t");
    }
}
