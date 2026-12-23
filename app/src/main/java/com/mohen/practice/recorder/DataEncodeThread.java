package com.mohen.practice.recorder;

import android.media.AudioRecord;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.czt.mp3recorder.util.LameUtil;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DataEncodeThread extends HandlerThread implements AudioRecord.OnRecordPositionUpdateListener {
    private static final int PROCESS_STOP = 1;
    private FileOutputStream mFileOutputStream;
    private StopHandler mHandler;
    private byte[] mMp3Buffer;
    private List<Task> mTasks;

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onMarkerReached(AudioRecord recorder) {
    }

    private static class StopHandler extends Handler {
        private DataEncodeThread encodeThread;

        public StopHandler(Looper looper, DataEncodeThread encodeThread) {
            super(looper);
            this.encodeThread = encodeThread;
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            if (msg.what == 1) {
                while (this.encodeThread.processData() > 0) {
                }
                removeCallbacksAndMessages(null);
                this.encodeThread.flushAndRelease();
                getLooper().quit();
            }
        }
    }

    public DataEncodeThread(File file, int bufferSize) throws FileNotFoundException {
        super("DataEncodeThread");
        this.mTasks = Collections.synchronizedList(new ArrayList());
        this.mFileOutputStream = new FileOutputStream(file);
        this.mMp3Buffer = new byte[(int) ((((double) (bufferSize * 2)) * 1.25d) + 7200.0d)];
    }

    @Override // java.lang.Thread
    public synchronized void start() {
        super.start();
        this.mHandler = new StopHandler(getLooper(), this);
    }

    private void check() {
        if (this.mHandler == null) {
            throw new IllegalStateException();
        }
    }

    public void sendStopMessage() {
        check();
        this.mHandler.sendEmptyMessage(1);
    }

    public Handler getHandler() {
        check();
        return this.mHandler;
    }

    @Override // android.media.AudioRecord.OnRecordPositionUpdateListener
    public void onPeriodicNotification(AudioRecord recorder) {
        processData();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int processData() {
        if (this.mTasks.size() <= 0) {
            return 0;
        }
        Task taskRemove = this.mTasks.remove(0);
        short[] data = taskRemove.getData();
        int readSize = taskRemove.getReadSize();
        int iEncode = LameUtil.encode(data, data, readSize, this.mMp3Buffer);
        if (iEncode > 0) {
            try {
                this.mFileOutputStream.write(this.mMp3Buffer, 0, iEncode);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        return readSize;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void flushAndRelease() {
        int iFlush = LameUtil.flush(this.mMp3Buffer);
        try {
            if (iFlush > 0) {
                this.mFileOutputStream.write(this.mMp3Buffer, 0, iFlush);
                if (this.mFileOutputStream != null) {
                    try {
                    } catch (IOException e) {
                        e = e;
                        e.printStackTrace();
                    }
                }
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            if (this.mFileOutputStream != null) {
                try {
                } catch (IOException e3) {
                    e = e3;
                    e.printStackTrace();
                }
            }
        } finally {
            FileOutputStream fileOutputStream = this.mFileOutputStream;
            if (fileOutputStream != null) {
                try {
                    fileOutputStream.close();
                } catch (IOException e4) {
                    e4.printStackTrace();
                }
            }
            LameUtil.close();
        }
    }

    public void addTask(short[] rawData, int readSize) {
        this.mTasks.add(new Task(rawData, readSize));
    }

    private class Task {
        private short[] rawData;
        private int readSize;

        public Task(short[] rawData, int readSize) {
            this.rawData = (short[]) rawData.clone();
            this.readSize = readSize;
        }

        public short[] getData() {
            return this.rawData;
        }

        public int getReadSize() {
            return this.readSize;
        }
    }
}
