package com.mohen.practice.view;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class ChoiceAlertDialog extends Dialog {
    private static ChoiceAlertDialog mCustomProgressDialog;
    private List<String> answerList;
    private CheckBox cbCheckBoxA;
    private CheckBox cbCheckBoxB;
    private CheckBox cbCheckBoxC;
    private CheckBox cbCheckBoxD;
    private CheckBox cbCheckBoxE;
    private CheckBox cbCheckBoxRight;
    private CheckBox cbCheckBoxWrong;
    private List<CheckBox> checkBoxs;
    private ChoiceCallback mChoiceCallback;
    private Context mContext;

    public interface ChoiceCallback {
        void chooseAnswer(String answer);
    }

    public void setChoiceCallback(ChoiceCallback mChoiceCallback) {
        this.mChoiceCallback = mChoiceCallback;
    }

    public ChoiceAlertDialog(Context context) {
        super(context);
    }

    public ChoiceAlertDialog(Context context, int theme) {
        super(context, theme);
        this.mContext = context;
    }

    public static ChoiceAlertDialog createDialog(Context context) {
        return createDialog(context, false);
    }

    public static ChoiceAlertDialog createDialog(Context context, boolean cancel) {
        ChoiceAlertDialog choiceAlertDialog = new ChoiceAlertDialog(context, R.style.CustomDialog);
        mCustomProgressDialog = choiceAlertDialog;
        choiceAlertDialog.setContentView(R.layout.choice_dialog_layout);
        mCustomProgressDialog.getWindow().getAttributes().gravity = 17;
        mCustomProgressDialog.setCancelable(cancel);
        return mCustomProgressDialog;
    }

    public void initView() {
        this.cbCheckBoxA = (CheckBox) mCustomProgressDialog.findViewById(R.id.cbChoiceA);
        this.cbCheckBoxB = (CheckBox) mCustomProgressDialog.findViewById(R.id.cbChoiceB);
        this.cbCheckBoxC = (CheckBox) mCustomProgressDialog.findViewById(R.id.cbChoiceC);
        this.cbCheckBoxD = (CheckBox) mCustomProgressDialog.findViewById(R.id.cbChoiceD);
        this.cbCheckBoxE = (CheckBox) mCustomProgressDialog.findViewById(R.id.cbChoiceE);
        this.cbCheckBoxRight = (CheckBox) mCustomProgressDialog.findViewById(R.id.cbChoiceRight);
        this.cbCheckBoxWrong = (CheckBox) mCustomProgressDialog.findViewById(R.id.cbChoiceWrong);
        updateView();
        init();
    }

    private void updateView() {
        if (MyApplication.getUiMode() == 0) {
            this.cbCheckBoxA.setBackgroundResource(R.drawable.choice_background);
            this.cbCheckBoxB.setBackgroundResource(R.drawable.choice_background);
            this.cbCheckBoxC.setBackgroundResource(R.drawable.choice_background);
            this.cbCheckBoxD.setBackgroundResource(R.drawable.choice_background);
            this.cbCheckBoxE.setBackgroundResource(R.drawable.choice_background);
            this.cbCheckBoxRight.setBackgroundResource(R.drawable.choice_background);
            this.cbCheckBoxWrong.setBackgroundResource(R.drawable.choice_background);
            return;
        }
        if (MyApplication.getUiMode() == 1) {
            this.cbCheckBoxA.setBackgroundResource(R.drawable.choice_background_eyes);
            this.cbCheckBoxB.setBackgroundResource(R.drawable.choice_background_eyes);
            this.cbCheckBoxC.setBackgroundResource(R.drawable.choice_background_eyes);
            this.cbCheckBoxD.setBackgroundResource(R.drawable.choice_background_eyes);
            this.cbCheckBoxE.setBackgroundResource(R.drawable.choice_background_eyes);
            this.cbCheckBoxRight.setBackgroundResource(R.drawable.choice_background_eyes);
            this.cbCheckBoxWrong.setBackgroundResource(R.drawable.choice_background_eyes);
        }
    }

    private void init() {
        ArrayList arrayList = new ArrayList();
        this.checkBoxs = arrayList;
        arrayList.add(this.cbCheckBoxA);
        this.checkBoxs.add(this.cbCheckBoxB);
        this.checkBoxs.add(this.cbCheckBoxC);
        this.checkBoxs.add(this.cbCheckBoxD);
        this.checkBoxs.add(this.cbCheckBoxE);
        this.checkBoxs.add(this.cbCheckBoxRight);
        this.checkBoxs.add(this.cbCheckBoxWrong);
        ArrayList arrayList2 = new ArrayList();
        this.answerList = arrayList2;
        arrayList2.add(this.mContext.getString(R.string.choices_a));
        this.answerList.add(this.mContext.getString(R.string.choices_b));
        this.answerList.add(this.mContext.getString(R.string.choices_c));
        this.answerList.add(this.mContext.getString(R.string.choices_d));
        this.answerList.add(this.mContext.getString(R.string.choices_e));
        this.answerList.add(this.mContext.getString(R.string.judge_yes));
        this.answerList.add(this.mContext.getString(R.string.judge_no));
        Iterator<CheckBox> it = this.checkBoxs.iterator();
        while (it.hasNext()) {
            it.next().setOnCheckedChangeListener(new MyCheckedChangedListener());
        }
        setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.mohen.practice.view.ChoiceAlertDialog.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialog) {
            }
        });
    }

    class MyCheckedChangedListener implements CompoundButton.OnCheckedChangeListener {
        MyCheckedChangedListener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
            if (isChecked) {
                buttonView.setTextColor(-1);
                ChoiceAlertDialog.this.judgeChoice(buttonView.getId());
            } else {
                buttonView.setTextColor(-16777216);
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < ChoiceAlertDialog.this.checkBoxs.size(); i++) {
                if (((CheckBox) ChoiceAlertDialog.this.checkBoxs.get(i)).isChecked()) {
                    sb.append((String) ChoiceAlertDialog.this.answerList.get(i));
                }
            }
            if (ChoiceAlertDialog.this.mChoiceCallback != null) {
                ChoiceAlertDialog.this.mChoiceCallback.chooseAnswer(sb.toString());
            }
        }
    }

    public void loadChoice(String choice) {
        if (choice.contains(this.mContext.getString(R.string.choices_a))) {
            this.cbCheckBoxA.setChecked(true);
        } else {
            this.cbCheckBoxA.setChecked(false);
        }
        if (choice.contains(this.mContext.getString(R.string.choices_b))) {
            this.cbCheckBoxB.setChecked(true);
        } else {
            this.cbCheckBoxB.setChecked(false);
        }
        if (choice.contains(this.mContext.getString(R.string.choices_c))) {
            this.cbCheckBoxC.setChecked(true);
        } else {
            this.cbCheckBoxC.setChecked(false);
        }
        if (choice.contains(this.mContext.getString(R.string.choices_d))) {
            this.cbCheckBoxD.setChecked(true);
        } else {
            this.cbCheckBoxD.setChecked(false);
        }
        if (choice.contains(this.mContext.getString(R.string.choices_e))) {
            this.cbCheckBoxE.setChecked(true);
        } else {
            this.cbCheckBoxE.setChecked(false);
        }
        if (choice.contains(this.mContext.getString(R.string.judge_yes))) {
            this.cbCheckBoxRight.setChecked(true);
        } else {
            this.cbCheckBoxRight.setChecked(false);
        }
        if (choice.contains(this.mContext.getString(R.string.judge_no))) {
            this.cbCheckBoxWrong.setChecked(true);
        } else {
            this.cbCheckBoxWrong.setChecked(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void judgeChoice(int id) {
        if (id == R.id.cbChoiceA || id == R.id.cbChoiceB || id == R.id.cbChoiceC || id == R.id.cbChoiceD || id == R.id.cbChoiceE) {
            this.cbCheckBoxRight.setChecked(false);
            this.cbCheckBoxWrong.setChecked(false);
            return;
        }
        if (id == R.id.cbChoiceRight) {
            this.cbCheckBoxA.setChecked(false);
            this.cbCheckBoxB.setChecked(false);
            this.cbCheckBoxC.setChecked(false);
            this.cbCheckBoxD.setChecked(false);
            this.cbCheckBoxE.setChecked(false);
            this.cbCheckBoxWrong.setChecked(false);
            return;
        }
        if (id == R.id.cbChoiceWrong) {
            this.cbCheckBoxA.setChecked(false);
            this.cbCheckBoxB.setChecked(false);
            this.cbCheckBoxC.setChecked(false);
            this.cbCheckBoxD.setChecked(false);
            this.cbCheckBoxE.setChecked(false);
            this.cbCheckBoxRight.setChecked(false);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        if (mCustomProgressDialog == null || hasFocus) {
            return;
        }
        dismiss();
    }
}
