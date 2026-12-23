package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.CheckBox;

/* JADX INFO: loaded from: classes2.dex */
public class CommonCheckBox extends CheckBox {
    private static final String TAG = "CommonCheckBox";
    private Typeface iconfont;

    public CommonCheckBox(Context context) {
        super(context);
        init(context);
    }

    public CommonCheckBox(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public CommonCheckBox(Context context, AttributeSet attrs, int defStyleAttr) {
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
