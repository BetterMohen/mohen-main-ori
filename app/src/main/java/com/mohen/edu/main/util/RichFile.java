package com.mohen.edu.main.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.util.EncodingUtils;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class RichFile {
    public static final int TYPE_BACKGROUND = 2;
    public static final int TYPE_LOCUS = 1;
    public static final int TYPE_NULL = 0;
    public static final String TYPE_VIDEO_DATA = "MHURLVIDEO_ANS";
    List<RichObj> rolist = new ArrayList();
    List<String> files = new ArrayList();

    public void outPut(String str) {
        try {
            String strSerializer = JsonUtil.serializer(this.rolist);
            FileOutputStream fileOutputStream = new FileOutputStream(str);
            fileOutputStream.write(ByteUtil.intToByte(strSerializer.getBytes().length), 0, 4);
            byte[] bytes = strSerializer.getBytes();
            fileOutputStream.write(bytes, 0, bytes.length);
            for (int i = 0; i < this.files.size(); i++) {
                FileInputStream fileInputStream = new FileInputStream(this.files.get(i));
                byte[] bArr = new byte[8388608];
                while (true) {
                    int i2 = fileInputStream.read(bArr, 0, 8388608);
                    if (i2 <= 0) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i2);
                    }
                }
                fileInputStream.close();
            }
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void addFile(int i, String str, String str2) {
        RichObj richObj = new RichObj();
        if (i == 0) {
            richObj.length = 0;
            richObj.name = "";
            richObj.type = i;
            richObj.cfg = str;
            this.rolist.add(richObj);
            return;
        }
        File file = new File(str2);
        richObj.length = (int) file.length();
        richObj.name = file.getName();
        richObj.type = i;
        richObj.cfg = str;
        this.rolist.add(richObj);
        this.files.add(str2);
    }

    public void addFile(int i, String str, String str2, String str3) {
        RichObj richObj = new RichObj();
        if (i == 0) {
            richObj.length = 0;
            richObj.name = str3;
            richObj.type = i;
            richObj.cfg = str;
            this.rolist.add(richObj);
        }
    }

    public String DecodeFile(String str, String str2) {
        String str3 = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr, 0, 4);
            int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
            byte[] bArr2 = new byte[iBytesToInt];
            fileInputStream.read(bArr2, 0, iBytesToInt);
            String string = EncodingUtils.getString(bArr2, "utf-8");
            try {
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string2 = jSONArray.getJSONObject(i).getString("name");
                    if (!string2.equals("")) {
                        long j = jSONArray.getJSONObject(i).getLong("length");
                        FileOutputStream fileOutputStream = new FileOutputStream(file + "/" + string2);
                        long j2 = 800000;
                        int i2 = (int) (j / j2);
                        int i3 = (int) (j % j2);
                        byte[] bArr3 = new byte[800000];
                        for (int i4 = 0; i4 < i2; i4++) {
                            fileInputStream.read(bArr3, 0, 800000);
                            fileOutputStream.write(bArr3, 0, 800000);
                        }
                        fileInputStream.read(bArr3, 0, i3);
                        fileOutputStream.write(bArr3, 0, i3);
                        fileOutputStream.close();
                    }
                }
                fileInputStream.close();
                return string;
            } catch (FileNotFoundException e) {
                e = e;
                str3 = string;
                e.printStackTrace();
                return str3;
            } catch (IOException e2) {
                e = e2;
                str3 = string;
                e.printStackTrace();
                return str3;
            } catch (JSONException e3) {
                e = e3;
                str3 = string;
                e.printStackTrace();
                return str3;
            }
        } catch (FileNotFoundException e4) {
            e = e4;
        } catch (IOException e5) {
            e = e5;
        } catch (JSONException e6) {
            e = e6;
        }
    }
}
