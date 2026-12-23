package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class CommonTextView extends TextView {
    private static final String TAG = "CommonTextView";
    private Typeface iconfont;

    public CommonTextView(Context context) {
        super(context);
        init(context);
    }

    public CommonTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public CommonTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        try {
            this.iconfont = Typeface.createFromAsset(context.getAssets(), "ourfonts/iconfont.ttf");
        } catch (Exception unused) {
            Log.e(TAG, " 加载 ourfont 字体文件失败");
        }
        setTypeface(this.iconfont);
    }
}
