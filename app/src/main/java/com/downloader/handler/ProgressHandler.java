package com.downloader.handler;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.downloader.OnProgressListener;
import com.downloader.Progress;

/* JADX INFO: loaded from: classes.dex */
public class ProgressHandler extends Handler {
    private final OnProgressListener listener;

    public ProgressHandler(OnProgressListener listener) {
        super(Looper.getMainLooper());
        this.listener = listener;
    }

    @Override // android.os.Handler
    public void handleMessage(Message msg) {
        if (msg.what == 1) {
            if (this.listener != null) {
                this.listener.onProgress((Progress) msg.obj);
                return;
            }
            return;
        }
        super.handleMessage(msg);
    }
}
