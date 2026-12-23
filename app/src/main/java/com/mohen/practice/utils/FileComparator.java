package com.mohen.practice.utils;

import com.mohen.practice.entity.PhotoBean;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class FileComparator implements Comparator<PhotoBean> {
    @Override // java.util.Comparator
    public int compare(PhotoBean file1, PhotoBean file2) {
        return file1.getFile().lastModified() < file2.getFile().lastModified() ? 1 : -1;
    }
}
