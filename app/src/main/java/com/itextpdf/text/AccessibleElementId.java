package com.itextpdf.text;

import java.io.Serializable;

/* JADX INFO: loaded from: classes.dex */
public class AccessibleElementId implements Comparable<AccessibleElementId>, Serializable {
    private static int id_counter;

    /* JADX INFO: renamed from: id */
    private int f175id;

    public AccessibleElementId() {
        int i = id_counter + 1;
        id_counter = i;
        this.f175id = i;
    }

    public String toString() {
        return Integer.toString(this.f175id);
    }

    public int hashCode() {
        return this.f175id;
    }

    public boolean equals(Object obj) {
        return (obj instanceof AccessibleElementId) && this.f175id == ((AccessibleElementId) obj).f175id;
    }

    @Override // java.lang.Comparable
    public int compareTo(AccessibleElementId accessibleElementId) {
        int i = this.f175id;
        int i2 = accessibleElementId.f175id;
        if (i < i2) {
            return -1;
        }
        return i > i2 ? 1 : 0;
    }
}
