package org.mozilla.geckoview;

import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
class Base64Utils {
    @WrapForJNI
    public static native byte[] decode(String str);

    @WrapForJNI
    public static native String encode(byte[] bArr);

    Base64Utils() {
    }
}
