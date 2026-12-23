package org.mozilla.gecko.util;

import android.graphics.Bitmap;
import android.util.Log;
import com.itextpdf.text.html.HtmlTags;
import com.mohen.edu.main.note.NoteItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.mozilla.geckoview.GeckoResult;

/* JADX INFO: loaded from: classes3.dex */
public class ImageResource {
    private static final boolean DEBUG = false;
    private static final String LOGTAG = "ImageResource";
    public final Size[] sizes;
    public final String src;
    public final String type;

    public static class Size {
        public final int height;
        public final int width;

        public Size(int i, int i2) {
            this.width = i;
            this.height = i2;
        }
    }

    public ImageResource(String str, String str2, Size[] sizeArr) {
        this.src = str.toLowerCase(Locale.ROOT);
        this.type = str2 != null ? str2.toLowerCase(Locale.ROOT) : null;
        this.sizes = sizeArr;
    }

    public ImageResource(String str, String str2, String str3) {
        this(str, str2, parseSizes(str3));
    }

    private static Size[] parseSizes(String str) {
        if (str == null || str.isEmpty()) {
            return null;
        }
        String[] strArrSplit = str.toLowerCase(Locale.ROOT).split(" ");
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            if (str.equals("any")) {
                arrayList.add(new Size(0, 0));
            } else {
                String[] strArrSplit2 = str2.split("x");
                if (strArrSplit2.length == 2) {
                    try {
                        arrayList.add(new Size(Integer.valueOf(strArrSplit2[0]).intValue(), Integer.valueOf(strArrSplit2[1]).intValue()));
                    } catch (NumberFormatException e) {
                        Log.e(LOGTAG, "Invalid image resource size", e);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return (Size[]) arrayList.toArray(new Size[0]);
    }

    public static ImageResource fromBundle(GeckoBundle geckoBundle) {
        return new ImageResource(geckoBundle.getString(HtmlTags.SRC), geckoBundle.getString("type"), geckoBundle.getString("sizes"));
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ImageResource {");
        sb.append("src=").append(this.src).append("type=").append(this.type).append("sizes=").append(this.sizes).append("}");
        return sb.toString();
    }

    public GeckoResult<Bitmap> getBitmap(int i) {
        return ImageDecoder.instance().decode(this.src, i);
    }

    public static class Collection {
        private final List<ImageResource> mImages = new ArrayList();
        private final List<SizeIndexPair> mSizeIndex = new ArrayList();

        /* JADX INFO: Access modifiers changed from: private */
        static class SizeIndexPair {
            public final int idx;
            public final int width;

            public SizeIndexPair(int i, int i2) {
                this.width = i;
                this.idx = i2;
            }
        }

        Collection() {
        }

        public static class Builder {
            final Collection mCollection = new Collection();

            public Builder add(ImageResource imageResource) {
                int size = this.mCollection.mImages.size();
                if (imageResource.sizes == null) {
                    this.mCollection.mSizeIndex.add(new SizeIndexPair(0, size));
                } else {
                    for (Size size2 : imageResource.sizes) {
                        this.mCollection.mSizeIndex.add(new SizeIndexPair(size2.width, size));
                    }
                }
                this.mCollection.mImages.add(imageResource);
                return this;
            }

            public Collection build() {
                Collections.sort(this.mCollection.mSizeIndex, new Comparator() { // from class: org.mozilla.gecko.util.ImageResource$Collection$Builder$$ExternalSyntheticLambda0
                    @Override // java.util.Comparator
                    public final int compare(Object obj, Object obj2) {
                        return Integer.compare(((ImageResource.Collection.SizeIndexPair) obj).width, ((ImageResource.Collection.SizeIndexPair) obj2).width);
                    }
                });
                return this.mCollection;
            }
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("ImageResource.Collection {");
            sb.append("images=[");
            Iterator<ImageResource> it = this.mImages.iterator();
            while (it.hasNext()) {
                sb.append(it.next()).append(", ");
            }
            sb.append("]}");
            return sb.toString();
        }

        public ImageResource getBest(int i) {
            if (this.mSizeIndex.isEmpty()) {
                return null;
            }
            int i2 = this.mSizeIndex.get(0).idx;
            int i3 = i;
            for (SizeIndexPair sizeIndexPair : this.mSizeIndex) {
                int iAbs = Math.abs(sizeIndexPair.width - i);
                if (i3 <= iAbs) {
                    break;
                }
                i2 = sizeIndexPair.idx;
                i3 = iAbs;
            }
            return this.mImages.get(i2);
        }

        public GeckoResult<Bitmap> getBitmap(int i) {
            ImageResource best = getBest(i);
            if (best == null) {
                return GeckoResult.fromValue(null);
            }
            return best.getBitmap(i);
        }

        public static Collection fromSizeSrcBundle(GeckoBundle geckoBundle) {
            Builder builder = new Builder();
            for (String str : geckoBundle.keys()) {
                Integer numValueOf = Integer.valueOf(str);
                if (numValueOf == null) {
                    Log.e(ImageResource.LOGTAG, "Non-integer image key: " + numValueOf);
                } else {
                    String imageValue = getImageValue(geckoBundle.get(str));
                    if (imageValue != null) {
                        builder.add(new ImageResource(imageValue, (String) null, new Size[]{new Size(numValueOf.intValue(), numValueOf.intValue())}));
                    }
                }
            }
            return builder.build();
        }

        private static String getImageValue(Object obj) {
            if (obj instanceof GeckoBundle) {
                Object obj2 = ((GeckoBundle) obj).get(NoteItem._NOTE_DEFAULT_NAME);
                if (!(obj2 instanceof String)) {
                    Log.e(ImageResource.LOGTAG, "Unexpected themed_icon value.");
                    return null;
                }
                return (String) obj2;
            }
            if (obj instanceof String) {
                return (String) obj;
            }
            Log.e(ImageResource.LOGTAG, "Unexpected image value.");
            return null;
        }
    }
}
