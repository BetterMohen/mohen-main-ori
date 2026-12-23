package com.mohen.practice.utils;

import com.mohen.practice.entity.PaperCorrectRectUnit;
import java.util.Comparator;

/* JADX INFO: loaded from: classes2.dex */
public class IndexComparator implements Comparator<PaperCorrectRectUnit> {
    @Override // java.util.Comparator
    public int compare(PaperCorrectRectUnit arg0, PaperCorrectRectUnit arg1) {
        if (arg0.getRectId() > arg1.getRectId()) {
            return 1;
        }
        return arg0.getRectId() < arg1.getRectId() ? -1 : 0;
    }
}
