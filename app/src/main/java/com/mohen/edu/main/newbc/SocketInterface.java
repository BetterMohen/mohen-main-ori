package com.mohen.edu.main.newbc;

/* JADX INFO: loaded from: classes.dex */
public interface SocketInterface {
    void onClose();

    void onConnect();

    void onDisconnect(String str);

    void onReady();

    void onResult(byte[] bArr, String str);
}
