package com.tianshaokai.jlatexmath.cache;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import com.tianshaokai.jlatexmath.core.Insets;
import com.tianshaokai.jlatexmath.core.ParseException;
import com.tianshaokai.jlatexmath.core.TeXFormula;
import com.tianshaokai.jlatexmath.core.TeXIcon;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: loaded from: classes2.dex */
public final class JLaTeXMathCache {
    private static Matrix matrix = new Matrix();
    private static ConcurrentMap<CachedTeXFormula, SoftReference<CachedImage>> cache = new ConcurrentHashMap(128);
    private static int max = Integer.MAX_VALUE;
    private static ReferenceQueue queue = new ReferenceQueue();

    private JLaTeXMathCache() {
    }

    public static void setMaxCachedObjects(int max2) {
        max = Math.max(max2, 1);
        cache.clear();
        cache = new ConcurrentHashMap(max);
    }

    public static int[] getCachedTeXFormulaDimensions(String f, int style, int type, int size, int inset, Integer fgcolor) throws ParseException {
        return getCachedTeXFormulaDimensions(new CachedTeXFormula(f, style, type, size, inset, fgcolor));
    }

    public static int[] getCachedTeXFormulaDimensions(String f, int style, int size, int inset) throws ParseException {
        return getCachedTeXFormulaDimensions(f, style, 0, size, inset, null);
    }

    public static int[] getCachedTeXFormulaDimensions(Object o) throws ParseException {
        if (o == null || !(o instanceof CachedTeXFormula)) {
            return new int[]{0, 0, 0};
        }
        CachedTeXFormula cachedTeXFormula = (CachedTeXFormula) o;
        SoftReference<CachedImage> softReference = cache.get(cachedTeXFormula);
        if (softReference == null || softReference.get() == null) {
            makeImage(cachedTeXFormula);
        }
        return new int[]{cachedTeXFormula.width, cachedTeXFormula.height, cachedTeXFormula.depth};
    }

    public static Object getCachedTeXFormula(String f, int style, int type, int size, int inset, Integer fgcolor) throws ParseException {
        CachedTeXFormula cachedTeXFormula = new CachedTeXFormula(f, style, type, size, inset, fgcolor);
        SoftReference<CachedImage> softReference = cache.get(cachedTeXFormula);
        if (softReference == null || softReference.get() == null) {
            makeImage(cachedTeXFormula);
        }
        return cachedTeXFormula;
    }

    public static Object getCachedTeXFormula(String f, int style, int size, int inset) throws ParseException {
        return getCachedTeXFormula(f, style, 0, size, inset, null);
    }

    public static void clearCache() {
        cache.clear();
    }

    public static void removeCachedTeXFormula(String f, int style, int type, int size, int inset, Integer fgcolor) throws ParseException {
        cache.remove(new CachedTeXFormula(f, style, type, size, inset, fgcolor));
    }

    public static void removeCachedTeXFormula(String f, int style, int size, int inset) throws ParseException {
        removeCachedTeXFormula(f, style, 0, size, inset, null);
    }

    public static void removeCachedTeXFormula(Object o) throws ParseException {
        if (o == null || !(o instanceof CachedTeXFormula)) {
            return;
        }
        cache.remove((CachedTeXFormula) o);
    }

    public static Object paintCachedTeXFormula(String f, int style, int type, int size, int inset, Integer fgcolor, Canvas g) throws ParseException {
        return paintCachedTeXFormula(new CachedTeXFormula(f, style, type, size, inset, fgcolor), g);
    }

    public static Object paintCachedTeXFormula(String f, int style, int size, int inset, Canvas g) throws ParseException {
        return paintCachedTeXFormula(f, style, 0, size, inset, null, g);
    }

    public static Object paintCachedTeXFormula(Object o, Canvas g) throws ParseException {
        if (o == null || !(o instanceof CachedTeXFormula)) {
            return null;
        }
        CachedTeXFormula cachedTeXFormula = (CachedTeXFormula) o;
        SoftReference<CachedImage> softReferenceMakeImage = cache.get(cachedTeXFormula);
        if (softReferenceMakeImage == null || softReferenceMakeImage.get() == null) {
            softReferenceMakeImage = makeImage(cachedTeXFormula);
        }
        g.drawBitmap(softReferenceMakeImage.get().image, matrix, null);
        return cachedTeXFormula;
    }

    public static Bitmap getCachedTeXFormulaImage(String f, int style, int type, int size, int inset, Integer fgcolor) throws ParseException {
        return getCachedTeXFormulaImage(new CachedTeXFormula(f, style, type, size, inset, fgcolor));
    }

    public static Bitmap getCachedTeXFormulaImage(String f, int style, int size, int inset) throws ParseException {
        return getCachedTeXFormulaImage(f, style, 0, size, inset, null);
    }

    public static Bitmap getCachedTeXFormulaImage(Object o) throws ParseException {
        if (o == null || !(o instanceof CachedTeXFormula)) {
            return null;
        }
        CachedTeXFormula cachedTeXFormula = (CachedTeXFormula) o;
        SoftReference<CachedImage> softReferenceMakeImage = cache.get(cachedTeXFormula);
        if (softReferenceMakeImage == null || softReferenceMakeImage.get() == null) {
            softReferenceMakeImage = makeImage(cachedTeXFormula);
        }
        return softReferenceMakeImage.get().image;
    }

    private static SoftReference<CachedImage> makeImage(CachedTeXFormula cached) throws ParseException {
        TeXIcon teXIconCreateTeXIcon = new TeXFormula(cached.f676f).createTeXIcon(cached.style, cached.size, cached.type, cached.fgcolor);
        teXIconCreateTeXIcon.setInsets(new Insets(cached.inset, cached.inset, cached.inset, cached.inset));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(teXIconCreateTeXIcon.getIconWidth(), teXIconCreateTeXIcon.getIconHeight(), Bitmap.Config.ARGB_8888);
        teXIconCreateTeXIcon.paintIcon(new Canvas(bitmapCreateBitmap), 0, 0);
        cached.setDimensions(teXIconCreateTeXIcon.getIconWidth(), teXIconCreateTeXIcon.getIconHeight(), teXIconCreateTeXIcon.getIconDepth());
        SoftReference<CachedImage> softReference = new SoftReference<>(new CachedImage(bitmapCreateBitmap, cached), queue);
        if (cache.size() >= max) {
            while (true) {
                Reference referencePoll = queue.poll();
                if (referencePoll == null) {
                    break;
                }
                CachedImage cachedImage = (CachedImage) referencePoll.get();
                if (cachedImage != null) {
                    cache.remove(cachedImage.cachedTf);
                }
            }
            Iterator<CachedTeXFormula> it = cache.keySet().iterator();
            if (it.hasNext()) {
                CachedTeXFormula next = it.next();
                SoftReference<CachedImage> softReference2 = cache.get(next);
                if (softReference2 != null) {
                    softReference2.clear();
                }
                cache.remove(next);
            }
        }
        cache.put(cached, softReference);
        return softReference;
    }

    private static class CachedImage {
        CachedTeXFormula cachedTf;
        Bitmap image;

        CachedImage(Bitmap image, CachedTeXFormula cachedTf) {
            this.image = image;
            this.cachedTf = cachedTf;
        }
    }

    private static class CachedTeXFormula {
        int depth;

        /* JADX INFO: renamed from: f */
        String f676f;
        Integer fgcolor;
        int height;
        int inset;
        int size;
        int style;
        int type;
        int width = -1;

        CachedTeXFormula(String f, int style, int type, int size, int inset, Integer fgcolor) {
            this.f676f = f;
            this.style = style;
            this.type = type;
            this.size = size;
            this.inset = inset;
            this.fgcolor = fgcolor;
        }

        void setDimensions(int width, int height, int depth) {
            this.width = width;
            this.height = height;
            this.depth = depth;
        }

        public boolean equals(Object o) {
            boolean z = false;
            if (o != null && (o instanceof CachedTeXFormula)) {
                CachedTeXFormula cachedTeXFormula = (CachedTeXFormula) o;
                if (cachedTeXFormula.f676f.equals(this.f676f) && cachedTeXFormula.style == this.style && cachedTeXFormula.type == this.type && cachedTeXFormula.size == this.size && cachedTeXFormula.inset == this.inset && cachedTeXFormula.fgcolor.equals(this.fgcolor)) {
                    z = true;
                }
                if (z) {
                    int i = cachedTeXFormula.width;
                    if (i == -1) {
                        cachedTeXFormula.width = this.width;
                        cachedTeXFormula.height = this.height;
                        cachedTeXFormula.depth = this.depth;
                    } else if (this.width == -1) {
                        this.width = i;
                        this.height = cachedTeXFormula.height;
                        this.depth = cachedTeXFormula.depth;
                    }
                }
            }
            return z;
        }

        public int hashCode() {
            return this.f676f.hashCode();
        }
    }
}
