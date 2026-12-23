package com.mohen.practice.utils;

import android.content.Context;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class DebugUtils {
    public static void copyAnswerToSdcard(Context mContext) {
        try {
            String[] list = mContext.getAssets().list("answer");
            for (int i = 0; i < list.length; i++) {
                InputStream inputStreamOpen = mContext.getAssets().open("answer/" + list[i]);
                FileOutputStream fileOutputStream = new FileOutputStream("/sdcard/mohen/practice/" + list[i]);
                byte[] bArr = new byte[1024];
                for (int i2 = inputStreamOpen.read(bArr); i2 > 0; i2 = inputStreamOpen.read(bArr)) {
                    fileOutputStream.write(bArr, 0, i2);
                }
                fileOutputStream.flush();
                inputStreamOpen.close();
                fileOutputStream.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static String getRandomAnswer(Context mContext) {
        File[] fileArrListFiles = new File("/sdcard/mohen/practice").listFiles();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < fileArrListFiles.length; i++) {
            if ((fileArrListFiles[i].getName().endsWith("lou") || fileArrListFiles[i].getName().endsWith("pho")) && !fileArrListFiles[i].getName().endsWith("tal.lou")) {
                arrayList.add(fileArrListFiles[i]);
            }
        }
        return ((File) arrayList.get((int) (Math.random() * ((double) arrayList.size())))).getName();
    }

    public static String getRandomChoice() {
        return new String[]{"A", "B", "C", "D"}[(int) (Math.random() * 4.0d)];
    }
}
