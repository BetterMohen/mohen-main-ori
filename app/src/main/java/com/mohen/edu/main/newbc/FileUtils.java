package com.mohen.edu.main.newbc;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;

/* JADX INFO: loaded from: classes.dex */
public class FileUtils {
    public static final String setFile = "/mnt/sdcard/mohen/log.txt";

    public static void writeLogToFile(final String str, final String str2) {
        new Thread(new Runnable() { // from class: com.mohen.edu.main.newbc.FileUtils.1
            @Override // java.lang.Runnable
            public void run() throws Throwable {
                BufferedWriter bufferedWriter = null;
                try {
                    try {
                        File file = new File(str);
                        if (!file.exists()) {
                            file.createNewFile();
                        }
                        BufferedWriter bufferedWriter2 = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(str, true)));
                        try {
                            bufferedWriter2.write(str2);
                            bufferedWriter2.close();
                        } catch (Exception e) {
                            e = e;
                            bufferedWriter = bufferedWriter2;
                            e.printStackTrace();
                            bufferedWriter.close();
                        } catch (Throwable th) {
                            th = th;
                            bufferedWriter = bufferedWriter2;
                            try {
                                bufferedWriter.close();
                            } catch (IOException e2) {
                                e2.printStackTrace();
                            }
                            throw th;
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
        }).start();
    }
}
