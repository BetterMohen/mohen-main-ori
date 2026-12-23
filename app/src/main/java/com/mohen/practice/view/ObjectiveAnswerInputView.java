package com.mohen.practice.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.mohen.practice.R;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class ObjectiveAnswerInputView extends FrameLayout implements View.OnClickListener {
    private CheckBox cbChoiceA;
    private CheckBox cbChoiceB;
    private CheckBox cbChoiceC;
    private CheckBox cbChoiceD;
    private CheckBox cbChoiceE;
    private CheckBox cbChoiceNo;
    private CheckBox cbChoiceYes;
    private ImageView ivClose;
    private Context mContext;
    protected LayoutInflater mInflater;

    public void close() {
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
    }

    public ObjectiveAnswerInputView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        init(context);
    }

    public ObjectiveAnswerInputView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    public ObjectiveAnswerInputView(Context context) {
        super(context);
        init(context);
    }

    private void init(Context mContext) {
        this.mContext = mContext;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mContext);
        this.mInflater = layoutInflaterFrom;
        initView(layoutInflaterFrom.inflate(R.layout.objective_answer_input_layout, this));
    }

    private void initView(View root) {
        this.cbChoiceA = (CheckBox) root.findViewById(R.id.cbChoiceA);
        this.cbChoiceB = (CheckBox) root.findViewById(R.id.cbChoiceB);
        this.cbChoiceC = (CheckBox) root.findViewById(R.id.cbChoiceC);
        this.cbChoiceD = (CheckBox) root.findViewById(R.id.cbChoiceD);
        this.cbChoiceE = (CheckBox) root.findViewById(R.id.cbChoiceE);
        this.cbChoiceYes = (CheckBox) root.findViewById(R.id.cbChoiceRight);
        this.cbChoiceNo = (CheckBox) root.findViewById(R.id.cbChoiceWrong);
        this.cbChoiceA.setOnCheckedChangeListener(new MyCheckBoxChangedListener());
        this.cbChoiceB.setOnCheckedChangeListener(new MyCheckBoxChangedListener());
        this.cbChoiceC.setOnCheckedChangeListener(new MyCheckBoxChangedListener());
        this.cbChoiceD.setOnCheckedChangeListener(new MyCheckBoxChangedListener());
        this.cbChoiceE.setOnCheckedChangeListener(new MyCheckBoxChangedListener());
        this.cbChoiceYes.setOnCheckedChangeListener(new MyCheckBoxChangedListener());
        this.cbChoiceNo.setOnCheckedChangeListener(new MyCheckBoxChangedListener());
        ImageView imageView = (ImageView) root.findViewById(R.id.ivClose);
        this.ivClose = imageView;
        imageView.setOnClickListener(this);
    }

    public void loadData(String answer) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < answer.length()) {
            int i2 = i + 1;
            arrayList.add(answer.substring(i, i2));
            i = i2;
        }
        for (int i3 = 0; i3 < arrayList.size(); i3++) {
            setAnswerChoice((String) arrayList.get(i3));
        }
    }

    private void setAnswerChoice(String answer) {
        this.cbChoiceA.setChecked(false);
        this.cbChoiceB.setChecked(false);
        this.cbChoiceC.setChecked(false);
        this.cbChoiceD.setChecked(false);
        this.cbChoiceE.setChecked(false);
        this.cbChoiceYes.setChecked(false);
        this.cbChoiceNo.setChecked(false);
        if (answer.equalsIgnoreCase(this.mContext.getString(R.string.choices_a))) {
            this.cbChoiceA.setChecked(true);
            return;
        }
        if (answer.equalsIgnoreCase(this.mContext.getString(R.string.choices_b))) {
            this.cbChoiceB.setChecked(true);
            return;
        }
        if (answer.equalsIgnoreCase(this.mContext.getString(R.string.choices_c))) {
            this.cbChoiceC.setChecked(true);
            return;
        }
        if (answer.equalsIgnoreCase(this.mContext.getString(R.string.choices_d))) {
            this.cbChoiceD.setChecked(true);
            return;
        }
        if (answer.equalsIgnoreCase(this.mContext.getString(R.string.choices_e))) {
            this.cbChoiceE.setChecked(true);
        } else if (answer.equalsIgnoreCase(this.mContext.getString(R.string.judge_yes))) {
            this.cbChoiceYes.setChecked(true);
        } else if (answer.equalsIgnoreCase(this.mContext.getString(R.string.judge_no))) {
            this.cbChoiceNo.setChecked(true);
        }
    }

    private String getCurAnswer() {
        StringBuilder sb = new StringBuilder();
        if (this.cbChoiceA.isChecked()) {
            sb.append(this.mContext.getString(R.string.choices_a));
        }
        if (this.cbChoiceB.isChecked()) {
            sb.append(this.mContext.getString(R.string.choices_b));
        }
        if (this.cbChoiceC.isChecked()) {
            sb.append(this.mContext.getString(R.string.choices_c));
        }
        if (this.cbChoiceD.isChecked()) {
            sb.append(this.mContext.getString(R.string.choices_d));
        }
        if (this.cbChoiceE.isChecked()) {
            sb.append(this.mContext.getString(R.string.choices_e));
        }
        if (this.cbChoiceYes.isChecked()) {
            sb.append(this.mContext.getString(R.string.judge_yes));
        }
        if (this.cbChoiceNo.isChecked()) {
            sb.append(this.mContext.getString(R.string.judge_no));
        }
        return sb.toString();
    }

    private class MyCheckBoxChangedListener implements CompoundButton.OnCheckedChangeListener {
        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
        }

        private MyCheckBoxChangedListener() {
        }
    }
}
