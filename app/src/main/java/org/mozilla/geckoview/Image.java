package org.mozilla.geckoview;

import android.graphics.Bitmap;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.gecko.util.ImageResource;

/* JADX INFO: loaded from: classes3.dex */
public class Image {
    private final ImageResource.Collection mCollection;

    Image(ImageResource.Collection collection) {
        this.mCollection = collection;
    }

    static Image fromSizeSrcBundle(GeckoBundle geckoBundle) {
        return new Image(ImageResource.Collection.fromSizeSrcBundle(geckoBundle));
    }

    public GeckoResult<Bitmap> getBitmap(int i) {
        return this.mCollection.getBitmap(i);
    }

    @WrapForJNI
    public static class ImageProcessingException extends RuntimeException {
        public ImageProcessingException(String str) {
            super(str);
        }
    }
}
