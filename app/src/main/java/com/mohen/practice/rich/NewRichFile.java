package com.mohen.practice.rich;

import android.util.Log;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.entity.RichFileParserBean;
import com.mohen.practice.utils.ByteUtil;
import com.mohen.practice.utils.JsonUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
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
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class NewRichFile {
    List<RichObj> rolist = new ArrayList();
    List<byte[]> streamlist = new ArrayList();

    public void addBuf(int type, String cfg, byte[] buf, String name) {
        RichObj richObj = new RichObj();
        richObj.name = name;
        richObj.type = type;
        richObj.cfg = cfg;
        this.rolist.add(richObj);
        if (buf != null) {
            richObj.length = buf.length;
            this.streamlist.add(buf);
        }
    }

    public byte[] outPutStream() {
        ByteArrayOutputStream byteArrayOutputStream;
        IOException e;
        try {
            int length = JsonUtil.serializer(this.rolist).getBytes().length;
            byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                byteArrayOutputStream.write(ByteUtil.intToByte(length), 0, 4);
                for (int i = 0; i < this.streamlist.size(); i++) {
                    int length2 = this.streamlist.get(i).length;
                    byte[] bArr = new byte[length2];
                    byteArrayOutputStream.write(this.streamlist.get(i), 0, length2);
                }
                byteArrayOutputStream.close();
            } catch (IOException e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (IOException e3) {
            byteArrayOutputStream = null;
            e = e3;
        }
        return byteArrayOutputStream.toByteArray();
    }

    public void outPut(String outputfile) {
        try {
            String strSerializer = JsonUtil.serializer(this.rolist);
            FileOutputStream fileOutputStream = new FileOutputStream(outputfile);
            fileOutputStream.write(ByteUtil.intToByte(strSerializer.getBytes().length), 0, 4);
            byte[] bytes = strSerializer.getBytes();
            fileOutputStream.write(bytes, 0, bytes.length);
            for (int i = 0; i < this.streamlist.size(); i++) {
                ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(this.streamlist.get(i));
                byte[] bArr = new byte[8388608];
                while (true) {
                    int i2 = byteArrayInputStream.read(bArr, 0, 8388608);
                    if (i2 <= 0) {
                        break;
                    } else {
                        fileOutputStream.write(bArr, 0, i2);
                    }
                }
                byteArrayInputStream.close();
            }
            fileOutputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void addFile(int type, String cfg, String file, String name) {
        try {
            RichObj richObj = new RichObj();
            richObj.length = (int) new File(file).length();
            richObj.name = name;
            richObj.type = type;
            richObj.cfg = cfg;
            this.rolist.add(richObj);
            this.streamlist.add(getBytes(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void addFile(int type, String cfg, String file) {
        try {
            RichObj richObj = new RichObj();
            File file2 = new File(file);
            richObj.length = (int) file2.length();
            richObj.name = file2.getName();
            richObj.type = type;
            richObj.cfg = cfg;
            this.rolist.add(richObj);
            this.streamlist.add(getBytes(file));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public String DecodeFile(String file, String savepath) {
        String str = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr, 0, 4);
            int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
            byte[] bArr2 = new byte[iBytesToInt];
            fileInputStream.read(bArr2, 0, iBytesToInt);
            String string = EncodingUtils.getString(bArr2, "utf-8");
            try {
                File file2 = new File(savepath);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                JSONArray jSONArray = new JSONArray(string);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string2 = jSONArray.getJSONObject(i).getString("name");
                    if (!string2.equals("")) {
                        long j = jSONArray.getJSONObject(i).getLong("length");
                        FileOutputStream fileOutputStream = new FileOutputStream(file2 + "/" + string2);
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
                str = string;
                e.printStackTrace();
                return str;
            } catch (IOException e2) {
                e = e2;
                str = string;
                e.printStackTrace();
                return str;
            } catch (JSONException e3) {
                e = e3;
                str = string;
                e.printStackTrace();
                return str;
            }
        } catch (FileNotFoundException e4) {
            e = e4;
        } catch (IOException e5) {
            e = e5;
        } catch (JSONException e6) {
            e = e6;
        }
    }

    public String newDecodeFile(String file, String savePath) {
        String string = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr, 0, 4);
            int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
            byte[] bArr2 = new byte[iBytesToInt];
            fileInputStream.read(bArr2, 0, iBytesToInt);
            String string2 = EncodingUtils.getString(bArr2, "utf-8");
            try {
                File file2 = new File(savePath);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                JSONArray jSONArray = new JSONArray(string2);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string3 = jSONArray.getJSONObject(i).getString("name");
                    int i2 = jSONArray.getJSONObject(i).getInt("type");
                    if ((string3.equals(PracticeHelper.SUBMIT_LOCUS_SIGN) || string3.equals(PracticeHelper.SUBMIT_PHOTO_SIGN)) && i2 != 0) {
                        if (string3.equals(PracticeHelper.SUBMIT_LOCUS_SIGN)) {
                            string = new JSONObject(jSONArray.getJSONObject(i).getString("cfg")).getString("name");
                        } else if (string3.equals(PracticeHelper.SUBMIT_PHOTO_SIGN)) {
                            string = new JSONObject(jSONArray.getJSONObject(i).getString("cfg")).getString("path");
                        }
                        long j = jSONArray.getJSONObject(i).getLong("length");
                        FileOutputStream fileOutputStream = new FileOutputStream(string);
                        long j2 = 800000;
                        int i3 = (int) (j / j2);
                        int i4 = (int) (j % j2);
                        byte[] bArr3 = new byte[800000];
                        for (int i5 = 0; i5 < i3; i5++) {
                            fileInputStream.read(bArr3, 0, 800000);
                            fileOutputStream.write(bArr3, 0, 800000);
                        }
                        fileInputStream.read(bArr3, 0, i4);
                        fileOutputStream.write(bArr3, 0, i4);
                        fileOutputStream.close();
                    }
                }
                fileInputStream.close();
                return string2;
            } catch (FileNotFoundException e) {
                e = e;
                string = string2;
                e.printStackTrace();
                return string;
            } catch (IOException e2) {
                e = e2;
                string = string2;
                e.printStackTrace();
                return string;
            } catch (JSONException e3) {
                e = e3;
                string = string2;
                e.printStackTrace();
                return string;
            }
        } catch (FileNotFoundException e4) {
            e = e4;
        } catch (IOException e5) {
            e = e5;
        } catch (JSONException e6) {
            e = e6;
        }
    }

    public String netDecodeFile(String file, String savePath) {
        String string = "";
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr, 0, 4);
            int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
            byte[] bArr2 = new byte[iBytesToInt];
            fileInputStream.read(bArr2, 0, iBytesToInt);
            String string2 = EncodingUtils.getString(bArr2, "utf-8");
            try {
                File file2 = new File(savePath);
                if (!file2.exists()) {
                    file2.mkdirs();
                }
                JSONArray jSONArray = new JSONArray(string2);
                for (int i = 0; i < jSONArray.length(); i++) {
                    String string3 = jSONArray.getJSONObject(i).getString("name");
                    int i2 = jSONArray.getJSONObject(i).getInt("type");
                    if ((string3.equals(PracticeHelper.SUBMIT_LOCUS_SIGN) || string3.equals(PracticeHelper.SUBMIT_PHOTO_SIGN)) && i2 != 0) {
                        if (string3.equals(PracticeHelper.SUBMIT_LOCUS_SIGN)) {
                            string = new JSONObject(jSONArray.getJSONObject(i).getString("cfg")).getString("name");
                        } else if (string3.equals(PracticeHelper.SUBMIT_PHOTO_SIGN)) {
                            string = new JSONObject(jSONArray.getJSONObject(i).getString("cfg")).getString("path");
                        }
                        long j = jSONArray.getJSONObject(i).getLong("length");
                        FileOutputStream fileOutputStream = new FileOutputStream(string);
                        long j2 = 800000;
                        int i3 = (int) (j / j2);
                        int i4 = (int) (j % j2);
                        byte[] bArr3 = new byte[800000];
                        for (int i5 = 0; i5 < i3; i5++) {
                            fileInputStream.read(bArr3, 0, 800000);
                            fileOutputStream.write(bArr3, 0, 800000);
                        }
                        fileInputStream.read(bArr3, 0, i4);
                        fileOutputStream.write(bArr3, 0, i4);
                        fileOutputStream.close();
                    }
                }
                fileInputStream.close();
                return string2;
            } catch (FileNotFoundException e) {
                e = e;
                string = string2;
                e.printStackTrace();
                return string;
            } catch (IOException e2) {
                e = e2;
                string = string2;
                e.printStackTrace();
                return string;
            } catch (JSONException e3) {
                e = e3;
                string = string2;
                e.printStackTrace();
                return string;
            }
        } catch (FileNotFoundException e4) {
            e = e4;
        } catch (IOException e5) {
            e = e5;
        } catch (JSONException e6) {
            e = e6;
        }
    }

    public String getRichFileCfg(String file) {
        try {
            if (!new File(file).exists()) {
                return "";
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr, 0, 4);
            int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
            byte[] bArr2 = new byte[iBytesToInt];
            fileInputStream.read(bArr2, 0, iBytesToInt);
            return EncodingUtils.getString(bArr2, "utf-8");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public void decodeRichFile(String file, String path, List<RichFileParserBean> richParsers) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr, 0, 4);
            int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
            fileInputStream.read(new byte[iBytesToInt], 0, iBytesToInt);
            String richFileCfg = getRichFileCfg(file);
            Log.d("johnson", "cfg is " + richFileCfg);
            JSONArray jSONArray = new JSONArray(richFileCfg);
            for (int i = 0; i < jSONArray.length(); i++) {
                int i2 = jSONArray.getJSONObject(i).getInt("length");
                if (i2 != 0) {
                    JSONObject jSONObject = new JSONObject(jSONArray.getJSONObject(i).getString("cfg"));
                    int i3 = jSONObject.getInt("id");
                    int i4 = jSONObject.getInt("index");
                    int i5 = jSONObject.getInt("SID");
                    String string = jSONArray.getJSONObject(i).getString("name");
                    Log.d("johnson", "NewRichFile cfgObject contains newType is " + jSONObject.isNull("newType"));
                    Log.d("johnson", "NewRichFile cfgObject contains SubType is " + jSONObject.isNull("SubType"));
                    if (jSONObject.isNull("newType")) {
                        string = getSepcialName(i3, i4, i5, richParsers);
                    }
                    Log.d("johnson", "will save file " + path + string);
                    FileOutputStream fileOutputStream = new FileOutputStream(path + string);
                    int i6 = i2 / 800000;
                    int i7 = i2 % 800000;
                    byte[] bArr2 = new byte[800000];
                    for (int i8 = 0; i8 < i6; i8++) {
                        fileInputStream.read(bArr2, 0, 800000);
                        fileOutputStream.write(bArr2, 0, 800000);
                    }
                    fileInputStream.read(bArr2, 0, i7);
                    fileOutputStream.write(bArr2, 0, i7);
                    fileOutputStream.close();
                }
                try {
                } catch (IOException e) {
                    e = e;
                    e.printStackTrace();
                    return;
                } catch (JSONException e2) {
                    e = e2;
                    e.printStackTrace();
                    return;
                }
            }
            fileInputStream.close();
        } catch (IOException e3) {
            e = e3;
        } catch (JSONException e4) {
            e = e4;
        }
    }

    public void decodeRichFile(String file, String path) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            byte[] bArr = new byte[4];
            fileInputStream.read(bArr, 0, 4);
            int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
            fileInputStream.read(new byte[iBytesToInt], 0, iBytesToInt);
            JSONArray jSONArray = new JSONArray(getRichFileCfg(file));
            for (int i = 0; i < jSONArray.length(); i++) {
                int i2 = jSONArray.getJSONObject(i).getInt("length");
                if (i2 != 0) {
                    FileOutputStream fileOutputStream = new FileOutputStream(path + new JSONObject(jSONArray.getJSONObject(i).getString("cfg")).getString("name"));
                    int i3 = i2 / 800000;
                    int i4 = i2 % 800000;
                    byte[] bArr2 = new byte[800000];
                    for (int i5 = 0; i5 < i3; i5++) {
                        fileInputStream.read(bArr2, 0, 800000);
                        fileOutputStream.write(bArr2, 0, 800000);
                    }
                    fileInputStream.read(bArr2, 0, i4);
                    fileOutputStream.write(bArr2, 0, i4);
                    fileOutputStream.close();
                }
            }
            fileInputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private byte[] getBytes(String filePath) {
        try {
            FileInputStream fileInputStream = new FileInputStream(new File(filePath));
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1000);
            byte[] bArr = new byte[1000];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    byteArrayOutputStream.write(bArr, 0, i);
                } else {
                    fileInputStream.close();
                    byteArrayOutputStream.close();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    private String getSepcialName(int id, int index, int SID, List<RichFileParserBean> richParsers) {
        for (int i = 0; i < richParsers.size(); i++) {
            if (richParsers.get(i).getId() == id && richParsers.get(i).getIndex() == index && richParsers.get(i).getSID() == SID) {
                return richParsers.get(i).getName();
            }
        }
        return "";
    }
}
