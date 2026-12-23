package com.mohen.practice.view;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;

/* JADX INFO: loaded from: classes2.dex */
public class SmallCommonDialog extends Dialog {
    public static final int SHOW_EDITTEXT = 1;
    public static final int SHOW_MESSAGE = 0;
    private View columnLineView;
    private EditText etInput;
    private ImageView imageIv;
    private int imageResId;
    private boolean isSingle;
    private Context mContext;
    private String message;
    private TextView messageTv;
    private String negtive;
    private Button negtiveBn;
    public OnClickBottomListener onClickBottomListener;
    private String positive;
    private Button positiveBn;
    private View sperate;
    private String title;
    private TextView titleTv;
    private int type;

    public interface OnClickBottomListener {
        void onNegtiveClick();

        void onPositiveClick();
    }

    public SmallCommonDialog(Context context, int type) {
        super(context, R.style.CustomDialog);
        this.imageResId = -1;
        this.isSingle = false;
        this.mContext = context;
        this.type = type;
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.small_common_dialog_layout);
        setCanceledOnTouchOutside(false);
        initView();
        refreshView();
        initEvent();
    }

    private void initEvent() {
        this.positiveBn.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.view.SmallCommonDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (SmallCommonDialog.this.onClickBottomListener != null) {
                    SmallCommonDialog.this.onClickBottomListener.onPositiveClick();
                }
            }
        });
        this.negtiveBn.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.view.SmallCommonDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (SmallCommonDialog.this.onClickBottomListener != null) {
                    SmallCommonDialog.this.onClickBottomListener.onNegtiveClick();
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
        if (!TextUtils.isEmpty(this.message)) {
            this.messageTv.setText(this.message);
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
        this.messageTv = (TextView) findViewById(R.id.message);
        this.etInput = (EditText) findViewById(R.id.etInput);
        this.imageIv = (ImageView) findViewById(R.id.image);
        this.columnLineView = findViewById(R.id.column_line);
        this.sperate = findViewById(R.id.sperate);
        int i = this.type;
        if (i == 0) {
            this.etInput.setVisibility(8);
            this.messageTv.setVisibility(0);
        } else if (i == 1) {
            this.etInput.setVisibility(0);
            this.messageTv.setVisibility(8);
        }
        if (MyApplication.getUiMode() == 0) {
            this.sperate.setBackgroundColor(this.mContext.getResources().getColor(R.color.common_dialog_sperate_color));
            this.messageTv.setTextColor(this.mContext.getResources().getColor(R.color.common_dialog_message_color));
            this.positiveBn.setTextColor(this.mContext.getResources().getColor(R.color.common_dialog_positive_color));
            this.negtiveBn.setTextColor(this.mContext.getResources().getColor(R.color.common_dialog_negative_color));
            return;
        }
        if (MyApplication.getUiMode() == 1) {
            this.sperate.setBackgroundColor(this.mContext.getResources().getColor(R.color.common_dialog_sperate_color_eyes));
            this.messageTv.setTextColor(this.mContext.getResources().getColor(R.color.common_dialog_message_color_eyes));
            this.positiveBn.setTextColor(this.mContext.getResources().getColor(R.color.common_dialog_positive_color_eyes));
            this.negtiveBn.setTextColor(this.mContext.getResources().getColor(R.color.common_dialog_negative_color_eyes));
        }
    }

    public SmallCommonDialog setOnClickBottomListener(OnClickBottomListener onClickBottomListener) {
        this.onClickBottomListener = onClickBottomListener;
        return this;
    }

    public String getMessage() {
        return this.message;
    }

    public SmallCommonDialog setMessage(String message) {
        this.message = message;
        return this;
    }

    public String getTitle() {
        return this.title;
    }

    public SmallCommonDialog setTitle(String title) {
        this.title = title;
        return this;
    }

    public String getPositive() {
        return this.positive;
    }

    public SmallCommonDialog setPositive(String positive) {
        this.positive = positive;
        return this;
    }

    public String getNegtive() {
        return this.negtive;
    }

    public SmallCommonDialog setNegtive(String negtive) {
        this.negtive = negtive;
        return this;
    }

    public int getImageResId() {
        return this.imageResId;
    }

    public boolean isSingle() {
        return this.isSingle;
    }

    public SmallCommonDialog setSingle(boolean single) {
        this.isSingle = single;
        return this;
    }

    public SmallCommonDialog setImageResId(int imageResId) {
        this.imageResId = imageResId;
        return this;
    }

    public String getInput() {
        return this.etInput.getText().toString();
    }

    public void setEditTextInput(String text) {
        this.etInput.setText(text);
    }

    public EditText getEtInput() {
        return this.etInput;
    }

    public void setEtInput(EditText etInput) {
        this.etInput = etInput;
    }
}
