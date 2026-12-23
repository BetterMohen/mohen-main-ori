package com.mohen.edu.main.util;

import com.mohen.edu.main.bean.PhotoBean;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class FileComparator implements Comparator<PhotoBean> {
    @Override // java.util.Comparator
    public int compare(PhotoBean photoBean, PhotoBean photoBean2) {
        return photoBean.getFile().lastModified() < photoBean2.getFile().lastModified() ? 1 : -1;
    }
}
