package com.mohen.edu.main.util;

import android.os.Environment;
import android.support.v4.media.session.PlaybackStateCompat;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.DecimalFormat;

/* JADX INFO: loaded from: classes2.dex */
public class SpaceUtils {
    public static long countDirectorySize(String str) {
        long jCountDirectorySize;
        File file = new File(str);
        long j = 0;
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                if (fileArrListFiles[i].isFile()) {
                    jCountDirectorySize = countFileSize(fileArrListFiles[i].getAbsolutePath());
                } else {
                    if (fileArrListFiles[i].isDirectory()) {
                        jCountDirectorySize = countDirectorySize(fileArrListFiles[i].getAbsolutePath());
                    }
                }
                j += jCountDirectorySize;
            }
        }
        return j;
    }

    public static long countFileSize(String str) {
        try {
            File file = new File(str);
            if (!file.exists()) {
                return 0L;
            }
            FileInputStream fileInputStream = new FileInputStream(file);
            long jAvailable = fileInputStream.available();
            fileInputStream.close();
            return jAvailable;
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            return 0L;
        } catch (IOException e2) {
            e2.printStackTrace();
            return 0L;
        }
    }

    public static String FormetFileSize(long j) {
        DecimalFormat decimalFormat = new DecimalFormat("#.00");
        if (j == 0) {
            return "0B";
        }
        if (j < 1024) {
            return decimalFormat.format(j) + "B";
        }
        if (j < PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
            return decimalFormat.format(j / 1024.0d) + "KB";
        }
        if (j < 1073741824) {
            return decimalFormat.format(j / 1048576.0d) + "MB";
        }
        return decimalFormat.format(j / 1.073741824E9d) + "GB";
    }

    public static boolean isSpaceEnough() {
        return ((double) (((Environment.getExternalStorageDirectory().getFreeSpace() / 1024) / 1024) / 1024)) >= 1.0d;
    }
}
