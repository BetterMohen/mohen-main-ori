package com.mohen.edu.main.timer;

import android.content.Context;
import android.os.Environment;
import android.util.Log;
import java.io.File;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class DeleteFileTimer {
    private Context mContext;
    private Task mTask;
    private Timer timer;

    public void init(Context context) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            Log.d("johnson", "DeleteFileTimer Task run~");
            DeleteFileTimer.this.keepDeleteFile(new File(Environment.getExternalStorageDirectory() + "/DCIM"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void keepDeleteFile(File file) {
        File[] fileArrListFiles;
        if (file.isFile()) {
            Log.d("johnson", "delete file " + file.getPath());
            file.delete();
        } else {
            if (!file.isDirectory() || (fileArrListFiles = file.listFiles()) == null) {
                return;
            }
            for (File file2 : fileArrListFiles) {
                keepDeleteFile(file2);
            }
        }
    }

    public void start(long j) {
        this.timer.schedule(this.mTask, 0L, j);
    }

    public void stop() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        Task task = this.mTask;
        if (task != null) {
            task.cancel();
            this.mTask = null;
        }
    }
}
