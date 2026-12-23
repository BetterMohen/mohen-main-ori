package com.mohen.edu.main.video.tan;

/* JADX INFO: loaded from: classes2.dex */
public interface Pool<T> {
    int count();

    T get();

    void release();
}
