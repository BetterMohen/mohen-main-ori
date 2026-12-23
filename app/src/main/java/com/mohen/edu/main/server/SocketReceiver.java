package com.mohen.edu.main.server;

import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: loaded from: classes.dex */
public class SocketReceiver implements Parcelable {
    public int dataLength;
    public boolean isReceiveable = true;
    public Object receiveObject;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
    }

    public SocketReceiver(Object obj) {
        this.receiveObject = obj;
    }

    public Object getReceiveObject() {
        return this.receiveObject;
    }

    public int getDataLength() {
        return this.dataLength;
    }

    public boolean isReceiveable() {
        return this.isReceiveable;
    }

    public void setDataLength(int i) {
        this.dataLength = i;
    }

    public void setReceiveable(boolean z) {
        this.isReceiveable = z;
    }

    public void setReceiveObject(Object obj) {
        this.receiveObject = obj;
    }
}
