package org.mozilla.geckoview;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.os.Build;
import android.widget.EdgeEffect;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public final class OverscrollEdgeEffect {
    static final int AXIS_X = 0;
    static final int AXIS_Y = 1;
    private static final int BOTTOM = 1;
    private static final int LEFT = 2;
    private static final int RIGHT = 3;
    private static final int TOP = 0;
    private static Field sPaintField;
    private static Method sSetType;
    private final EdgeEffect[] mEdges = new EdgeEffect[4];
    private int mHeight;
    private Runnable mInvalidationCallback;
    private final GeckoSession mSession;
    private int mWidth;

    OverscrollEdgeEffect(GeckoSession geckoSession) {
        this.mSession = geckoSession;
    }

    private void setType(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31 || Build.VERSION.CODENAME.equals("S")) {
            if (sSetType == null) {
                try {
                    sSetType = EdgeEffect.class.getDeclaredMethod("setType", Integer.TYPE);
                } catch (NoSuchMethodException unused) {
                    return;
                }
            }
            try {
                sSetType.invoke(edgeEffect, 0);
            } catch (Exception unused2) {
            }
        }
    }

    private void setBlendMode(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 29) {
            edgeEffect.setBlendMode(BlendMode.SRC);
            return;
        }
        if (sPaintField == null) {
            try {
                Field declaredField = EdgeEffect.class.getDeclaredField("mPaint");
                sPaintField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException unused) {
                return;
            }
        }
        try {
            ((Paint) sPaintField.get(edgeEffect)).setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC));
        } catch (IllegalAccessException unused2) {
        }
    }

    public void setTheme(Context context) {
        ThreadUtils.assertOnUiThread();
        for (int i = 0; i < this.mEdges.length; i++) {
            EdgeEffect edgeEffect = new EdgeEffect(context);
            setBlendMode(edgeEffect);
            setType(edgeEffect);
            this.mEdges[i] = edgeEffect;
        }
    }

    public void setInvalidationCallback(Runnable runnable) {
        ThreadUtils.assertOnUiThread();
        this.mInvalidationCallback = runnable;
    }

    public Runnable getInvalidationCallback() {
        ThreadUtils.assertOnUiThread();
        return this.mInvalidationCallback;
    }

    void setSize(int i, int i2) {
        this.mEdges[2].setSize(i2, i);
        this.mEdges[3].setSize(i2, i);
        this.mEdges[0].setSize(i, i2);
        this.mEdges[1].setSize(i, i2);
        this.mWidth = i;
        this.mHeight = i2;
    }

    private EdgeEffect getEdgeForAxisAndSide(int i, float f) {
        if (i == 1) {
            if (f < 0.0f) {
                return this.mEdges[0];
            }
            return this.mEdges[1];
        }
        if (f < 0.0f) {
            return this.mEdges[2];
        }
        return this.mEdges[3];
    }

    void setVelocity(float f, int i) {
        EdgeEffect edgeForAxisAndSide = getEdgeForAxisAndSide(i, f);
        if (!edgeForAxisAndSide.isFinished()) {
            edgeForAxisAndSide.onRelease();
        } else {
            edgeForAxisAndSide.onAbsorb((int) f);
        }
        Runnable runnable = this.mInvalidationCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    void setDistance(float f, int i) {
        if (f == 0.0f) {
            return;
        }
        getEdgeForAxisAndSide(i, (int) f).onPull(f / (i == 0 ? this.mWidth : this.mHeight));
        Runnable runnable = this.mInvalidationCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    public void draw(Canvas canvas) {
        Runnable runnable;
        ThreadUtils.assertOnUiThread();
        Rect rect = new Rect();
        this.mSession.getSurfaceBounds(rect);
        boolean zDraw = this.mEdges[0].isFinished() ? false : false | draw(this.mEdges[0], canvas, rect.left, rect.top, 0.0f);
        if (!this.mEdges[1].isFinished()) {
            zDraw |= draw(this.mEdges[1], canvas, rect.right, rect.bottom, 180.0f);
        }
        if (!this.mEdges[2].isFinished()) {
            zDraw |= draw(this.mEdges[2], canvas, rect.left, rect.bottom, 270.0f);
        }
        if (!this.mEdges[3].isFinished()) {
            zDraw |= draw(this.mEdges[3], canvas, rect.right, rect.top, 90.0f);
        }
        if (!zDraw || (runnable = this.mInvalidationCallback) == null) {
            return;
        }
        runnable.run();
    }

    private static boolean draw(EdgeEffect edgeEffect, Canvas canvas, float f, float f2, float f3) {
        int iSave = canvas.save();
        canvas.translate(f, f2);
        canvas.rotate(f3);
        boolean zDraw = edgeEffect.draw(canvas);
        canvas.restoreToCount(iSave);
        return zDraw;
    }
}
