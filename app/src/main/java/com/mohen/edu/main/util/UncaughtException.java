package com.mohen.edu.main.util;

import android.content.Context;
import android.content.Intent;
import android.os.Process;
import com.mohen.edu.main.ProblemInformActivity;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: loaded from: classes2.dex */
public class UncaughtException implements Thread.UncaughtExceptionHandler {
    private final Context myContext;

    public UncaughtException(Context context) {
        this.myContext = context;
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        System.err.println(stringWriter);
        Intent intent = new Intent(this.myContext, (Class<?>) ProblemInformActivity.class);
        intent.putExtra("STACKTRACE", stringWriter.toString());
        this.myContext.startActivity(intent);
        Process.killProcess(Process.myPid());
        System.exit(10);
    }
}
