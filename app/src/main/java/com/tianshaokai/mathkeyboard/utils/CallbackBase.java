package com.tianshaokai.mathkeyboard.utils;

/* JADX INFO: loaded from: classes2.dex */
public interface CallbackBase<T> {
    void onFailed(String errMsg);

    void onSuccess(T entity);
}
