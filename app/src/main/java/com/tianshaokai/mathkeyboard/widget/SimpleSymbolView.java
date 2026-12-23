package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import com.tianshaokai.mathkeyboard.manager.ViewAssembleManager;
import com.tianshaokai.mathkeyboard.utils.UUIDUtil;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleSymbolView extends AppCompatTextView {
    private static final String TAG = "SimpleSymbolView";
    private View.OnClickListener clickListener;
    private int level;
    private String parentClickView;
    private String parentLatexView;
    private String symbolName;
    private View.OnTouchListener touchListener;
    private float touchX;
    private float touchY;

    public void parseLatexString(String string) {
    }

    public SimpleSymbolView(Context context, String text, int level) {
        super(context);
        this.level = 1;
        this.clickListener = new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.widget.SimpleSymbolView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                v.getLocationOnScreen(new int[2]);
                if (SimpleSymbolView.this.touchX < v.getWidth() / 2) {
                    ViewAssembleManager.getInstance().addLine(SimpleSymbolView.this.parentLatexView, SimpleSymbolView.this.parentClickView, SimpleSymbolView.this.symbolName, SimpleSymbolView.this.level, true);
                } else {
                    ViewAssembleManager.getInstance().addLine(SimpleSymbolView.this.parentLatexView, SimpleSymbolView.this.parentClickView, SimpleSymbolView.this.symbolName, SimpleSymbolView.this.level, false);
                }
            }
        };
        this.touchListener = new View.OnTouchListener() { // from class: com.tianshaokai.mathkeyboard.widget.SimpleSymbolView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() != 0) {
                    return false;
                }
                SimpleSymbolView.this.touchX = event.getX();
                SimpleSymbolView.this.touchY = event.getY();
                return false;
            }
        };
        this.symbolName = getClass().getSimpleName() + "&" + UUIDUtil.generator();
        initView(text, level);
        this.level = level;
    }

    public SimpleSymbolView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.level = 1;
        this.clickListener = new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.widget.SimpleSymbolView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                v.getLocationOnScreen(new int[2]);
                if (SimpleSymbolView.this.touchX < v.getWidth() / 2) {
                    ViewAssembleManager.getInstance().addLine(SimpleSymbolView.this.parentLatexView, SimpleSymbolView.this.parentClickView, SimpleSymbolView.this.symbolName, SimpleSymbolView.this.level, true);
                } else {
                    ViewAssembleManager.getInstance().addLine(SimpleSymbolView.this.parentLatexView, SimpleSymbolView.this.parentClickView, SimpleSymbolView.this.symbolName, SimpleSymbolView.this.level, false);
                }
            }
        };
        this.touchListener = new View.OnTouchListener() { // from class: com.tianshaokai.mathkeyboard.widget.SimpleSymbolView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() != 0) {
                    return false;
                }
                SimpleSymbolView.this.touchX = event.getX();
                SimpleSymbolView.this.touchY = event.getY();
                return false;
            }
        };
        this.symbolName = getClass().getSimpleName() + "&" + UUIDUtil.generator();
    }

    public SimpleSymbolView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.level = 1;
        this.clickListener = new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.widget.SimpleSymbolView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                v.getLocationOnScreen(new int[2]);
                if (SimpleSymbolView.this.touchX < v.getWidth() / 2) {
                    ViewAssembleManager.getInstance().addLine(SimpleSymbolView.this.parentLatexView, SimpleSymbolView.this.parentClickView, SimpleSymbolView.this.symbolName, SimpleSymbolView.this.level, true);
                } else {
                    ViewAssembleManager.getInstance().addLine(SimpleSymbolView.this.parentLatexView, SimpleSymbolView.this.parentClickView, SimpleSymbolView.this.symbolName, SimpleSymbolView.this.level, false);
                }
            }
        };
        this.touchListener = new View.OnTouchListener() { // from class: com.tianshaokai.mathkeyboard.widget.SimpleSymbolView.2
            @Override // android.view.View.OnTouchListener
            public boolean onTouch(View v, MotionEvent event) {
                if (event.getAction() != 0) {
                    return false;
                }
                SimpleSymbolView.this.touchX = event.getX();
                SimpleSymbolView.this.touchY = event.getY();
                return false;
            }
        };
        this.symbolName = getClass().getSimpleName() + "&" + UUIDUtil.generator();
    }

    private void initView(String textContent, int level) {
        Log.d(TAG, "添加符号：" + textContent + "  level：" + level);
        setText(textContent);
        setGravity(17);
        if (level == 1) {
            setTextSize(2, 36.0f);
        } else if (level == 2) {
            setTextSize(2, 26.0f);
        } else {
            setTextSize(2, 14.0f);
        }
        setOnClickListener(this.clickListener);
        setOnTouchListener(this.touchListener);
    }

    public String getSymbolName() {
        return this.symbolName;
    }

    public void setSymbolName(String symbolName) {
        this.symbolName = symbolName;
    }

    public int getLevel() {
        return this.level;
    }

    public String getParentLatexView() {
        return this.parentLatexView;
    }

    public void setParentLatexView(String parentLatexView) {
        this.parentLatexView = parentLatexView;
    }

    public String getParentClickView() {
        return this.parentClickView;
    }

    public void setParentClickView(String parentClickView) {
        this.parentClickView = parentClickView;
    }

    public void imitateCick(boolean isFront) {
        ViewAssembleManager.getInstance().addLine(this.parentLatexView, this.parentClickView, this.symbolName, this.level, isFront);
    }

    public void toLatexString(ConvertResult convertResult) {
        if (getText().toString().equals(LatexConstant.Parenthesis_Left)) {
            convertResult.message += "\\left(";
            return;
        }
        if (getText().toString().equals(LatexConstant.Parenthesis_Right)) {
            convertResult.message += "\\right)";
            return;
        }
        if (getText().toString().equals(LatexConstant.AddSubtract)) {
            convertResult.message += "\\pm ";
            return;
        }
        if (getText().toString().equals(LatexConstant.MULTIPLICATION)) {
            convertResult.message += "\\times ";
            return;
        }
        if (getText().toString().equals(LatexConstant.DIVISION)) {
            convertResult.message += "\\div ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Less_Than_And_Equal)) {
            convertResult.message += "\\le ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Greater_Than_And_Equal)) {
            convertResult.message += "\\ge ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Not_Equal)) {
            convertResult.message += "\\ne ";
            return;
        }
        if (getText().toString().equals("%")) {
            convertResult.message += "\\% ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Approx)) {
            convertResult.message += "\\approx ";
            return;
        }
        if (getText().toString().equals(LatexConstant.DoubleLine)) {
            convertResult.message += "\\parallel ";
            return;
        }
        if (getText().toString().equals(LatexConstant.f737or)) {
            convertResult.message += "\\cup ";
            return;
        }
        if (getText().toString().equals(LatexConstant.and)) {
            convertResult.message += "\\cap ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Triangle)) {
            convertResult.message += "\\triangle ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Angle)) {
            convertResult.message += "\\angle ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Cong)) {
            convertResult.message += "\\cong ";
            return;
        }
        if (getText().toString().equals(LatexConstant.f736PI)) {
            convertResult.message += "\\pi ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Perp)) {
            convertResult.message += "\\perp ";
            return;
        }
        if (getText().toString().equals(LatexConstant.ALPHA)) {
            convertResult.message += "\\alpha ";
            return;
        }
        if (getText().toString().equals(LatexConstant.BETA)) {
            convertResult.message += "\\beta ";
            return;
        }
        if (getText().toString().equals(LatexConstant.THETA)) {
            convertResult.message += "\\theta ";
            return;
        }
        if (getText().toString().equals(LatexConstant.DELTA)) {
            convertResult.message += "\\Delta ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Sim)) {
            convertResult.message += "\\sim ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Because)) {
            convertResult.message += "\\because ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Therefore)) {
            convertResult.message += "\\therefore ";
            return;
        }
        if (getText().toString().equals(LatexConstant.Product)) {
            convertResult.message += "\\cdot ";
        } else if (getText().toString().equals(LatexConstant.Circle)) {
            convertResult.message += "\\odot ";
        } else {
            convertResult.message += getText().toString();
        }
    }

    @Override // android.view.View
    public String toString() {
        return getClass().getSimpleName() + ">>>" + getText().toString();
    }
}
