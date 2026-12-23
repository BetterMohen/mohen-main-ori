package com.mohen.edu.main.practice;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes.dex */
public class AnswerView extends FrameLayout {
    public static final int _RIGHT = 0;
    public static final int _WRONG = 1;
    private int answerType;
    private ImageView ivAnswerRightSign;
    private LayoutInflater mInflater;
    private RelativeLayout rlAnswerView;
    private TextView tvAnswerChoice;
    private TextView tvAnswerOrder;

    public AnswerView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        init(context);
    }

    public AnswerView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        init(context);
    }

    public AnswerView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context context) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.mInflater = layoutInflaterFrom;
        View viewInflate = layoutInflaterFrom.inflate(R.layout.answer_layout, this);
        this.rlAnswerView = (RelativeLayout) viewInflate.findViewById(R.id.rlAnswerView);
        this.tvAnswerOrder = (TextView) viewInflate.findViewById(R.id.tvAnswerOrder);
        this.tvAnswerChoice = (TextView) viewInflate.findViewById(R.id.tvAnswerChoice);
        this.ivAnswerRightSign = (ImageView) viewInflate.findViewById(R.id.ivAnswerRightSign);
    }

    public void setAnswerInfo(int i, String str, String str2) {
        this.answerType = i;
        if (i == 0) {
            this.rlAnswerView.setBackgroundResource(R.drawable.answer_right_background);
        } else if (i == 1) {
            this.rlAnswerView.setBackgroundResource(R.drawable.answer_wrong_background);
        }
        this.ivAnswerRightSign.setVisibility(8);
        this.tvAnswerChoice.setVisibility(0);
        this.tvAnswerOrder.setVisibility(0);
        this.tvAnswerChoice.setText(str2);
        this.tvAnswerOrder.setText(str);
    }
}
