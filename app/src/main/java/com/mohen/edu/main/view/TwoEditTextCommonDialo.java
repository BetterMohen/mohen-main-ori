package com.mohen.edu.main.view;

import android.app.Dialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes2.dex */
public class TwoEditTextCommonDialo extends Dialog {
    private View columnLineView;
    private EditText etInput1;
    private EditText etInput2;
    private ImageView imageIv;
    private int imageResId;
    private boolean isSingle;
    private String message;
    private String negtive;
    private Button negtiveBn;
    public OnClickBottomListener onClickBottomListener;
    private String positive;
    private Button positiveBn;
    private View sperate;
    private String title;
    private TextView titleTv;

    public interface OnClickBottomListener {
        void onNegtiveClick();

        void onPositiveClick();
    }

    public TwoEditTextCommonDialo(Context context) {
        super(context, R.style.CustomDialog);
        this.imageResId = -1;
        this.isSingle = false;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.two_edittext_common_dialog_layout);
        setCanceledOnTouchOutside(false);
        initView();
        refreshView();
        initEvent();
    }

    private void initEvent() {
        this.positiveBn.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.view.TwoEditTextCommonDialo.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TwoEditTextCommonDialo.this.onClickBottomListener != null) {
                    TwoEditTextCommonDialo.this.onClickBottomListener.onPositiveClick();
                }
            }
        });
        this.negtiveBn.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.view.TwoEditTextCommonDialo.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (TwoEditTextCommonDialo.this.onClickBottomListener != null) {
                    TwoEditTextCommonDialo.this.onClickBottomListener.onNegtiveClick();
                }
            }
        });
    }

    private void refreshView() {
        if (!TextUtils.isEmpty(this.title)) {
            this.titleTv.setText(this.title);
            this.titleTv.setVisibility(0);
        } else {
            this.titleTv.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.positive)) {
            this.positiveBn.setText(this.positive);
        } else {
            this.positiveBn.setText("确定");
        }
        if (!TextUtils.isEmpty(this.negtive)) {
            this.negtiveBn.setText(this.negtive);
        } else {
            this.negtiveBn.setText("取消");
        }
        int i = this.imageResId;
        if (i != -1) {
            this.imageIv.setImageResource(i);
            this.imageIv.setVisibility(0);
        } else {
            this.imageIv.setVisibility(8);
        }
        if (this.isSingle) {
            this.columnLineView.setVisibility(8);
            this.negtiveBn.setVisibility(8);
        } else {
            this.negtiveBn.setVisibility(0);
            this.columnLineView.setVisibility(0);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        super.show();
        refreshView();
    }

    private void initView() {
        this.negtiveBn = (Button) findViewById(R.id.negtive);
        this.positiveBn = (Button) findViewById(R.id.positive);
        this.titleTv = (TextView) findViewById(R.id.title);
        this.etInput1 = (EditText) findViewById(R.id.etInput1);
        this.etInput2 = (EditText) findViewById(R.id.etInput2);
        this.imageIv = (ImageView) findViewById(R.id.image);
        this.columnLineView = findViewById(R.id.column_line);
        this.sperate = findViewById(R.id.sperate);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.sperate.setBackgroundColor(Color.parseColor("#33b5e5"));
            this.titleTv.setTextColor(Color.parseColor("#33b5e5"));
            this.positiveBn.setTextColor(-16777216);
            this.negtiveBn.setTextColor(-16777216);
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.sperate.setBackgroundColor(Color.parseColor("#E4E4E4"));
            this.titleTv.setTextColor(Color.parseColor("#6f6f6f"));
            this.positiveBn.setTextColor(Color.parseColor("#999999"));
            this.negtiveBn.setTextColor(Color.parseColor("#999999"));
        }
    }

    public TwoEditTextCommonDialo setOnClickBottomListener(OnClickBottomListener onClickBottomListener) {
        this.onClickBottomListener = onClickBottomListener;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    public TwoEditTextCommonDialo setMessage(String str) {
        this.message = str;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public TwoEditTextCommonDialo setTitle(String str) {
        this.title = str;
        return this;
    }

    public String getPositive() {
        return this.positive;
    }

    public TwoEditTextCommonDialo setPositive(String str) {
        this.positive = str;
        return this;
    }

    public String getNegtive() {
        return this.negtive;
    }

    public TwoEditTextCommonDialo setNegtive(String str) {
        this.negtive = str;
        return this;
    }

    public int getImageResId() {
        return this.imageResId;
    }

    public boolean isSingle() {
        return this.isSingle;
    }

    public TwoEditTextCommonDialo setSingle(boolean z) {
        this.isSingle = z;
        return this;
    }

    public TwoEditTextCommonDialo setImageResId(int i) {
        this.imageResId = i;
        return this;
    }

    public String getInputOne() {
        return this.etInput1.getText().toString();
    }

    public String getInputTwo() {
        return this.etInput2.getText().toString();
    }

    public void setEditTextOneInput(String str) {
        this.etInput1.setText(str);
    }

    public void setEditTextTwoInput(String str) {
        this.etInput2.setText(str);
    }

    public EditText getEtOneInput() {
        return this.etInput1;
    }

    public void setEtOneInput(EditText editText) {
        this.etInput1 = editText;
    }

    public EditText getEtTwoInput() {
        return this.etInput2;
    }

    public void setEtTwoInput(EditText editText) {
        this.etInput2 = editText;
    }
}
