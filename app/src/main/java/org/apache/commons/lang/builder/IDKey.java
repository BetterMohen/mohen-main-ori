package org.apache.commons.lang.builder;

/* JADX INFO: loaded from: classes2.dex */
final class IDKey {

    /* JADX INFO: renamed from: id */
    private final int f767id;
    private final Object value;

    public IDKey(Object obj) {
        this.f767id = System.identityHashCode(obj);
        this.value = obj;
    }

    public int hashCode() {
        return this.f767id;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IDKey)) {
            return false;
        }
        IDKey iDKey = (IDKey) obj;
        return this.f767id == iDKey.f767id && this.value == iDKey.value;
    }
}
