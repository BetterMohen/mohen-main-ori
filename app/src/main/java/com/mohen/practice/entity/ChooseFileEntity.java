package com.mohen.practice.entity;

import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class ChooseFileEntity {
    private File file;
    private String name;
    private long size;

    public long getSize() {
        return this.size;
    }

    public String getName() {
        return this.name;
    }

    public File getFile() {
        return this.file;
    }

    public void setSize(long size) {
        this.size = size;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFile(File file) {
        this.file = file;
    }
}
