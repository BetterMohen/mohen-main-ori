package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.mohen.practice.R;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class BorderTextView extends CustomTextView {
    private static final String TAG = "BorderTextView";
    String borderDir;
    List<String> borderDir_trans;
    Integer borderWidth;
    View.OnTouchListener mOnTouchListener;
    private Paint mPaint;
    private int sroke_width;

    public BorderTextView(Context context) {
        super(context);
        this.sroke_width = 1;
        this.mOnTouchListener = new View.OnTouchListener() { // from class: com.tianshaokai.mathkeyboard.widget.BorderTextView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    Log.i(BorderTextView.TAG, "onTouch: --------->down");
                    Drawable drawable = BorderTextView.this.getContext().getResources().getDrawable(R.drawable.textview_bg_press);
                    if (Build.VERSION.SDK_INT >= 16) {
                        BorderTextView.this.setBackground(drawable);
                    }
                }
                if (event.getAction() != 1) {
                    return false;
                }
                Log.i(BorderTextView.TAG, "onTouch: --------->up");
                Drawable drawable2 = BorderTextView.this.getContext().getResources().getDrawable(R.drawable.textview_bg_normal);
                if (Build.VERSION.SDK_INT < 16) {
                    return false;
                }
                BorderTextView.this.setBackground(drawable2);
                return false;
            }
        };
    }

    public BorderTextView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.sroke_width = 1;
        this.mOnTouchListener = new View.OnTouchListener() { // from class: com.tianshaokai.mathkeyboard.widget.BorderTextView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    Log.i(BorderTextView.TAG, "onTouch: --------->down");
                    Drawable drawable = BorderTextView.this.getContext().getResources().getDrawable(R.drawable.textview_bg_press);
                    if (Build.VERSION.SDK_INT >= 16) {
                        BorderTextView.this.setBackground(drawable);
                    }
                }
                if (event.getAction() != 1) {
                    return false;
                }
                Log.i(BorderTextView.TAG, "onTouch: --------->up");
                Drawable drawable2 = BorderTextView.this.getContext().getResources().getDrawable(R.drawable.textview_bg_normal);
                if (Build.VERSION.SDK_INT < 16) {
                    return false;
                }
                BorderTextView.this.setBackground(drawable2);
                return false;
            }
        };
        init(attrs);
    }

    public BorderTextView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.sroke_width = 1;
        this.mOnTouchListener = new View.OnTouchListener() { // from class: com.tianshaokai.mathkeyboard.widget.BorderTextView.1
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() == 0) {
                    Log.i(BorderTextView.TAG, "onTouch: --------->down");
                    Drawable drawable = BorderTextView.this.getContext().getResources().getDrawable(R.drawable.textview_bg_press);
                    if (Build.VERSION.SDK_INT >= 16) {
                        BorderTextView.this.setBackground(drawable);
                    }
                }
                if (event.getAction() != 1) {
                    return false;
                }
                Log.i(BorderTextView.TAG, "onTouch: --------->up");
                Drawable drawable2 = BorderTextView.this.getContext().getResources().getDrawable(R.drawable.textview_bg_normal);
                if (Build.VERSION.SDK_INT < 16) {
                    return false;
                }
                BorderTextView.this.setBackground(drawable2);
                return false;
            }
        };
        init(attrs);
    }

    private void init(AttributeSet attrs) {
        TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attrs, R.styleable.TYTextView);
        this.borderDir = typedArrayObtainStyledAttributes.getString(R.styleable.TYTextView_borderDir);
        this.borderDir_trans = new ArrayList();
        String str = this.borderDir;
        if (str != null && !"".equals(str.trim())) {
            String upperCase = this.borderDir.toUpperCase();
            if (!upperCase.contains(LatexConstant.COMMA)) {
                if ("ALL".equals(upperCase)) {
                    this.borderDir_trans.add("L");
                    this.borderDir_trans.add("T");
                    this.borderDir_trans.add("R");
                    this.borderDir_trans.add("B");
                } else if ("LEFT".equals(upperCase)) {
                    this.borderDir_trans.add("L");
                } else if ("TOP".equals(upperCase)) {
                    this.borderDir_trans.add("T");
                } else if ("RIGHT".equals(upperCase)) {
                    this.borderDir_trans.add("R");
                } else if ("BOTTOM".equals(upperCase)) {
                    this.borderDir_trans.add("B");
                } else if ("NULL".equals(upperCase)) {
                    this.borderDir_trans.add("N");
                }
            } else {
                String[] strArrSplit = upperCase.split(LatexConstant.COMMA);
                for (int i = 0; i < strArrSplit.length; i++) {
                    if ("ALL".equals(strArrSplit[i])) {
                        this.borderDir_trans.add("L");
                        this.borderDir_trans.add("T");
                        this.borderDir_trans.add("R");
                        this.borderDir_trans.add("B");
                        break;
                    }
                    if ("LEFT".equals(strArrSplit[i])) {
                        this.borderDir_trans.add("L");
                    } else if ("TOP".equals(strArrSplit[i])) {
                        this.borderDir_trans.add("T");
                    } else if ("RIGHT".equals(strArrSplit[i])) {
                        this.borderDir_trans.add("R");
                    } else if ("BOTTOM".equals(strArrSplit[i])) {
                        this.borderDir_trans.add("B");
                    }
                }
            }
        } else {
            this.borderDir_trans.add("L");
            this.borderDir_trans.add("T");
            this.borderDir_trans.add("R");
            this.borderDir_trans.add("B");
        }
        Integer numValueOf = Integer.valueOf(typedArrayObtainStyledAttributes.getInt(R.styleable.TYTextView_TYBorderWidth, 1));
        this.borderWidth = numValueOf;
        this.sroke_width = numValueOf.intValue();
        setClickable(true);
        setOnTouchListener(this.mOnTouchListener);
        Paint paint = new Paint();
        this.mPaint = paint;
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        this.mPaint.setColor(getResources().getColor(R.color.colorBorder));
        Drawable drawable = getContext().getResources().getDrawable(R.drawable.textview_bg_normal);
        if (Build.VERSION.SDK_INT >= 16) {
            setBackground(drawable);
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.borderDir_trans.size() > 0) {
            for (int i = 0; i < this.borderDir_trans.size(); i++) {
                if ("L".equals(this.borderDir_trans.get(i))) {
                    canvas.drawRect(0.0f, 0.0f, 1, getHeight(), this.mPaint);
                } else if ("T".equals(this.borderDir_trans.get(i))) {
                    canvas.drawRect(0.0f, 0.0f, getWidth(), 1, this.mPaint);
                } else if ("R".equals(this.borderDir_trans.get(i))) {
                    canvas.drawRect(getWidth() - 1, 0.0f, getWidth(), getHeight(), this.mPaint);
                } else if ("B".equals(this.borderDir_trans.get(i))) {
                    canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), this.mPaint);
                }
            }
            return;
        }
        float f = 1;
        canvas.drawRect(0.0f, 0.0f, getWidth(), f, this.mPaint);
        canvas.drawRect(0.0f, 0.0f, f, getHeight(), this.mPaint);
        canvas.drawRect(getWidth() - 1, 0.0f, getWidth(), getHeight(), this.mPaint);
        canvas.drawRect(0.0f, getHeight() - 1, getWidth(), getHeight(), this.mPaint);
    }
}
