package com.mohen.edu.main.newbc;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public class RepareData {
    private String ip;
    private ArrayList<Integer> sequences;

    public RepareData(String str, ArrayList<Integer> arrayList) {
        this.ip = str;
        this.sequences = arrayList;
    }

    public String getIp() {
        return this.ip;
    }

    public void setIp(String str) {
        this.ip = str;
    }

    public ArrayList<Integer> getSequences() {
        return this.sequences;
    }

    public void setSequences(ArrayList<Integer> arrayList) {
        this.sequences = arrayList;
    }
}
