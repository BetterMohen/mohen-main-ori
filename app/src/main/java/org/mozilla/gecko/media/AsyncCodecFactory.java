package org.mozilla.gecko.media;

import android.os.Build;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class AsyncCodecFactory {
    public static AsyncCodec create(String str) throws IOException {
        return Build.VERSION.SDK_INT >= 22 ? new LollipopAsyncCodec(str) : new JellyBeanAsyncCodec(str);
    }
}
