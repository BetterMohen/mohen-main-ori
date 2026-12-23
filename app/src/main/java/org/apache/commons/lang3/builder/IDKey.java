package org.apache.commons.lang3.builder;

/* JADX INFO: loaded from: classes2.dex */
final class IDKey {

    /* JADX INFO: renamed from: id */
    private final int f780id;
    private final Object value;

    IDKey(Object obj) {
        this.f780id = System.identityHashCode(obj);
        this.value = obj;
    }

    public int hashCode() {
        return this.f780id;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IDKey)) {
            return false;
        }
        IDKey iDKey = (IDKey) obj;
        return this.f780id == iDKey.f780id && this.value == iDKey.value;
    }
}
