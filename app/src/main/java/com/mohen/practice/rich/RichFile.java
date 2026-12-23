package com.mohen.practice.rich;

import android.content.Context;
import android.util.Log;
import com.mohen.practice.MyApplication;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.utils.ByteUtil;
import com.mohen.practice.utils.FileUtil;
import com.mohen.practice.utils.JsonUtil;
import java.io.ByteArrayInputStream;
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
public class RichFile {
    public static final int TYPE_BACKGROUND = 2;
    public static final int TYPE_LOCUS = 1;
    public static final int TYPE_NULL = 0;
    public static final String TYPE_VIDEO_DATA = "MHURLVIDEO_ANS";
    List<RichObj> rolist = new ArrayList();
    List<String> files = new ArrayList();

    public void outPut(String outputfile) {
        try {
            String strSerializer = JsonUtil.serializer(this.rolist);
            FileOutputStream fileOutputStream = new FileOutputStream(outputfile);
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

    public void addFile(int type, String cfg, String file) {
        RichObj richObj = new RichObj();
        if (type == 0) {
            richObj.length = 0;
            richObj.name = "";
            richObj.type = type;
            richObj.cfg = cfg;
            this.rolist.add(richObj);
            return;
        }
        File file2 = new File(file);
        richObj.length = (int) file2.length();
        richObj.name = file2.getName();
        richObj.type = type;
        richObj.cfg = cfg;
        this.rolist.add(richObj);
        this.files.add(file);
    }

    public void addFile(int type, String cfg, String file, String name) {
        RichObj richObj = new RichObj();
        if (type == 0) {
            richObj.length = 0;
            richObj.name = name;
            richObj.type = type;
            richObj.cfg = cfg;
            this.rolist.add(richObj);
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

    public String DecodePDFSheet(Object object, String savepath, String md5, String info) {
        String practiceAttachName;
        String string = "";
        ByteArrayInputStream byteArrayInputStream = null;
        try {
            if (object instanceof String) {
                byteArrayInputStream = new ByteArrayInputStream(FileUtil.getBytesFromFile(new File((String) object)));
            } else if (object instanceof byte[]) {
                byteArrayInputStream = new ByteArrayInputStream((byte[]) object);
            }
            byte[] bArr = new byte[4];
            byteArrayInputStream.read(bArr, 0, 4);
            int iBytesToInt = ByteUtil.bytesToInt(bArr, 0);
            byte[] bArr2 = new byte[iBytesToInt];
            byteArrayInputStream.read(bArr2, 0, iBytesToInt);
            string = EncodingUtils.getString(bArr2, "utf-8");
            File file = new File(savepath);
            if (!file.exists()) {
                file.mkdirs();
            }
            JSONArray jSONArray = new JSONArray(string);
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getJSONObject(i).getInt("type") == 1) {
                    String string2 = jSONArray.getJSONObject(i).getString("name");
                    if (string2.equals("pagepic")) {
                        practiceAttachName = md5 + "_" + jSONArray.getJSONObject(i).getString("cfg") + PracticeHelper.PAGE_FORMAT;
                    } else if (string2.equalsIgnoreCase("AttachFile")) {
                        JSONObject jSONObject = new JSONObject(jSONArray.getJSONObject(i).getString("cfg"));
                        jSONObject.getString("file");
                        practiceAttachName = PracticeHelper.getPracticeAttachName(MyApplication.getUserId(), info, jSONObject.getInt("ID"), jSONObject.getInt("attchID"), jSONObject.getString("Name"));
                        Log.d("johnson", "attachFile name is " + practiceAttachName);
                    } else {
                        practiceAttachName = md5 + "_" + i + PracticeHelper.ANSBUF_FORMAT;
                    }
                    long j = jSONArray.getJSONObject(i).getLong("length");
                    FileOutputStream fileOutputStream = new FileOutputStream(file + "/" + practiceAttachName);
                    long j2 = 800000;
                    int i2 = (int) (j / j2);
                    int i3 = (int) (j % j2);
                    byte[] bArr3 = new byte[800000];
                    for (int i4 = 0; i4 < i2; i4++) {
                        byteArrayInputStream.read(bArr3, 0, 800000);
                        fileOutputStream.write(bArr3, 0, 800000);
                    }
                    byteArrayInputStream.read(bArr3, 0, i3);
                    fileOutputStream.write(bArr3, 0, i3);
                    fileOutputStream.close();
                }
            }
            byteArrayInputStream.close();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        } catch (JSONException e3) {
            e3.printStackTrace();
        }
        return string;
    }

    public String DecodeFile(Context mContext, String file, String savepath, String practiceInfo, String userId) {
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
                int i = 0;
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    if (jSONArray.getJSONObject(i2).getInt("type") == 2) {
                        String captureAnswerPicturePath = PracticeHelper.getCaptureAnswerPicturePath(userId, i, PracticeHelper.getPracticeId(practiceInfo));
                        i++;
                        if (!captureAnswerPicturePath.equals("")) {
                            long j = jSONArray.getJSONObject(i2).getLong("length");
                            FileOutputStream fileOutputStream = new FileOutputStream(captureAnswerPicturePath);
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
}
