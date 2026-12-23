package com.mohen.edu.main.imagedata;

import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes.dex */
public class ImageDataQueue extends LinkedBlockingQueue<byte[][]> {
    private static final long serialVersionUID = 1;

    @Override // java.util.concurrent.LinkedBlockingQueue, java.util.Queue, java.util.concurrent.BlockingQueue
    public boolean offer(byte[][] bArr) {
        if (size() == 2) {
            try {
                take();
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
        return super.offer(bArr);
    }
}
