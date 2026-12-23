package com.tianshaokai.mathkeyboard.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import com.mohen.practice.cfg.PracticeHelper;
import com.tianshaokai.jlatexmath.core.AjLatexMath;
import com.tianshaokai.jlatexmath.core.Insets;
import com.tianshaokai.jlatexmath.core.TeXFormula;
import com.tianshaokai.jlatexmath.core.TeXFormula.TeXIconBuilder;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Objects;
import kotlin.UByte;

/* JADX INFO: loaded from: classes2.dex */
public class LatexUtil {

    /* JADX INFO: renamed from: id */
    private static String f739id;
    private static String md5;
    private static int position;
    private static String practiceId;
    private static int sid;
    private static String uid;
    public static String latexSavePath = Environment.getExternalStorageDirectory() + "/mohen/practice/";
    private static int deviceStyle = 0;
    private static boolean userFingerWrite = false;
    private static boolean isOld = false;

    public interface LatexCallback {
        void onAnalysisLatex(String content);

        void onError(String errMsg);
    }

    public static void asyncAnalysisLatex(final Context context, final String latexContent, final int textSize, final int margin, final LatexCallback callback) {
    }

    public static void init(Context context, String path) {
        latexSavePath = path;
        File file = new File(latexSavePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        AjLatexMath.init(context);
    }

    public static void setParams(String Ruid, String Rid, int Rposition, int Rsid, String RpracticeId) {
        uid = Ruid;
        f739id = Rid;
        position = Rposition;
        sid = Rsid;
        practiceId = RpracticeId;
    }

    public static void setParams(String curMd5) {
        md5 = curMd5;
    }

    public static String getMd5() {
        return md5;
    }

    public static void setMd5(String md6) {
        md5 = md6;
    }

    public static int getDeviceStyle() {
        return deviceStyle;
    }

    public static void setDeviceStyle(int deviceStyle2) {
        deviceStyle = deviceStyle2;
    }

    public static boolean isUserFingerWrite() {
        return userFingerWrite;
    }

    public static void setUserFingerWrite(boolean userFingerWrite2) {
        userFingerWrite = userFingerWrite2;
    }

    public static void setIsOld(boolean isOld2) {
        isOld = isOld2;
    }

    public static void asyncAnalysisLatex(final Context context, final String latexContent, final LatexCallback callback) {
        asyncAnalysisLatex(context, latexContent, 16, 150, callback);
    }

    public static void asyncAnalysisLatex(final Context context, final String latexContent, final int margin, final LatexCallback callback) {
        asyncAnalysisLatex(context, latexContent, 16, margin, callback);
    }

    public static synchronized String analysisLatex(Context context, String latexContent) {
        return analysisLatex(context, latexContent, 16, 200);
    }

    public static synchronized String analysisLatex(Context context, String latexContent, int margin) {
        return analysisLatex(context, latexContent, 16, margin);
    }

    public static synchronized String analysisLatex(Context context, String latexContent, int textSize, int margin) {
        if (latexContent.contains("$")) {
            String strReplace = latexContent.replace("$$", "$");
            int i = -1;
            boolean z = true;
            String strReplace2 = strReplace;
            for (int i2 = 0; i2 < strReplace.length(); i2++) {
                if (strReplace.charAt(i2) == '$') {
                    if (z) {
                        z = false;
                        i = i2;
                    } else {
                        String strSubstring = strReplace.substring(i, i2 + 1);
                        String strReplace3 = strSubstring.replace("$", "");
                        if (!TextUtils.isEmpty(strReplace3.trim())) {
                            strReplace2 = strReplace2.replace(strSubstring, createImgTag(context, strReplace3, true, textSize, margin));
                        } else {
                            strReplace2 = strReplace2.replace(strSubstring, "");
                        }
                        z = true;
                    }
                }
            }
            latexContent = strReplace2;
        }
        return latexContent;
    }

    private static String createImgTag(Context context, String latex, boolean isLeft, int textSize, int margin) throws Throwable {
        String answerInputPath;
        File file = new File(latexSavePath);
        if (!file.exists()) {
            file.mkdirs();
        }
        if (isOld) {
            answerInputPath = getAnswerInputPath(uid, f739id, position, sid, practiceId);
        } else {
            answerInputPath = getAnswerInputPath(md5);
        }
        Log.d("johnson", "will save file " + answerInputPath);
        String str = "<img src='" + answerInputPath + "' />";
        try {
            saveBitmap(context, latex, new File(answerInputPath), isLeft, textSize, margin);
        } catch (Exception e) {
            e.printStackTrace();
        }
        return str;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v6, types: [com.tianshaokai.jlatexmath.core.TeXIcon] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v4, types: [android.graphics.Canvas] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v7, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r8v8 */
    private static void saveBitmap(Context context, String str, File file, boolean z, int i, int i2) throws Throwable {
        Throwable th;
        FileOutputStream fileOutputStream;
        FileNotFoundException e;
        int i3 = context.getResources().getDisplayMetrics().widthPixels;
        int i4 = context.getResources().getDisplayMetrics().heightPixels;
        int i5 = !z ? 2 : 0;
        Log.d("johnson", "saveBitmap teX is " + str);
        TeXFormula teXFormula = new TeXFormula(str);
        Objects.requireNonNull(teXFormula);
        float f = i;
        com.tianshaokai.jlatexmath.core.TeXIcon Build = teXFormula.new TeXIconBuilder().setStyle(0).setSize(f).setWidth(2, i3 - i2, i5).setIsMaxWidth(z).setInterLineSpacing(2, AjLatexMath.getLeading(f)).build();
        Build.setInsets(new Insets(5, 5, 5, 5));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(Build.getIconWidth(), Build.getIconHeight(), Bitmap.Config.ARGB_4444);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        canvas.drawColor(0);
        Build.paintIcon(canvas, 0, 0);
        try {
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 80, fileOutputStream);
                        fileOutputStream.flush();
                        fileOutputStream.close();
                        bitmapCreateBitmap.recycle();
                        canvas = fileOutputStream;
                    } catch (FileNotFoundException e2) {
                        e = e2;
                        e.printStackTrace();
                        canvas = fileOutputStream;
                        if (fileOutputStream != null) {
                            fileOutputStream.flush();
                            fileOutputStream.close();
                            bitmapCreateBitmap.recycle();
                            canvas = fileOutputStream;
                        }
                    }
                } catch (FileNotFoundException e3) {
                    fileOutputStream = null;
                    e = e3;
                } catch (Throwable th2) {
                    canvas = 0;
                    th = th2;
                    if (canvas != 0) {
                        try {
                            canvas.flush();
                            canvas.close();
                            bitmapCreateBitmap.recycle();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
                if (canvas != 0) {
                    canvas.flush();
                    canvas.close();
                    bitmapCreateBitmap.recycle();
                }
                throw th;
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        }
    }

    public static String stringToMD5(String string) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("MD5").digest(string.getBytes("UTF-8"));
            StringBuilder sb = new StringBuilder(bArrDigest.length * 2);
            for (byte b : bArrDigest) {
                int i = b & UByte.MAX_VALUE;
                if (i < 16) {
                    sb.append(LatexConstant.Num_0);
                }
                sb.append(Integer.toHexString(i));
            }
            return sb.toString();
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            return null;
        } catch (NoSuchAlgorithmException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String getAnswerInputPath(String uid2, String id, int position2, int sid2, String practiceId2) {
        return latexSavePath + stringToMD5(uid2 + "_" + practiceId2 + "_" + id + "_" + position2 + "_" + sid2) + PracticeHelper.FORMAT_ANSWER_INPUT;
    }

    public static String getAnswerInputPath(String md6) {
        return latexSavePath + md6;
    }

    public static void clearData() {
        try {
            FileUtil.delAllFile(latexSavePath);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
