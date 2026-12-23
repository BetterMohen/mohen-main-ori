package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.TextView;

/* JADX INFO: loaded from: classes2.dex */
public class CustomTextView extends TextView {
    private static final String TAG = "CustomTextView";
    private Typeface iconfont;

    public CustomTextView(Context context) {
        super(context);
        init(context);
    }

    public CustomTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public CustomTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        init(context);
    }

    private void init(Context context) {
        try {
            this.iconfont = Typeface.createFromAsset(context.getAssets(), "iconfont/iconfont.ttf");
        } catch (Exception unused) {
            Log.e(TAG, " 加载 iconfont 字体文件失败");
        }
        setTypeface(this.iconfont);
    }
}
