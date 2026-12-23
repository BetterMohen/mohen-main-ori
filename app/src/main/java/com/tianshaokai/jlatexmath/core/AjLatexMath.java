package com.tianshaokai.jlatexmath.core;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes2.dex */
public class AjLatexMath {
    private static Context mContext;

    /* JADX INFO: renamed from: st */
    private static Paint f677st;

    public static void init(Context context) {
        mContext = context;
        Paint paint = new Paint();
        f677st = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        f677st.setColor(-16777216);
        f677st.setStrokeWidth(0.0f);
        TeXFormula.getPartialTeXFormula("{x^{2}+ x-1= 0 }").setDEBUG(false);
    }

    public static AssetManager getAssetManager() {
        return mContext.getAssets();
    }

    public static void setColor(int color) {
        if (f677st == null) {
            init(mContext);
        }
        f677st.setColor(color);
    }

    public static Context getContext() {
        return mContext;
    }

    public static Paint getPaint() {
        return f677st;
    }

    public static float getLeading(float textSize) {
        f677st.setTextSize(textSize);
        return f677st.getFontSpacing();
    }
}
