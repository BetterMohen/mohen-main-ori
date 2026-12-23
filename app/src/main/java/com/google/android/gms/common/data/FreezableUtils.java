package com.google.android.gms.common.data;

import com.itextpdf.text.Anchor;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.4.0 */
/* JADX INFO: loaded from: classes.dex */
public final class FreezableUtils {
    public static <T, E extends Freezable<T>> ArrayList<T> freeze(ArrayList<E> arrayList) {
        Anchor anchor = (ArrayList<T>) new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            anchor.add(arrayList.get(i).freeze());
        }
        return anchor;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freezeIterable(Iterable<E> iterable) {
        Anchor anchor = (ArrayList<T>) new ArrayList();
        Iterator<E> it = iterable.iterator();
        while (it.hasNext()) {
            anchor.add(it.next().freeze());
        }
        return anchor;
    }

    public static <T, E extends Freezable<T>> ArrayList<T> freeze(E[] eArr) {
        Anchor anchor = (ArrayList<T>) new ArrayList(eArr.length);
        for (E e : eArr) {
            anchor.add(e.freeze());
        }
        return anchor;
    }
}
