package com.mohen.practice.view;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;

/* JADX INFO: loaded from: classes2.dex */
public class CommonProgressDialog extends ProgressDialog {
    private Context mContext;
    private Handler mHandler;
    public OnProgressDialogDismissListener mListener;
    private String message;
    private View sperate;
    private String title;
    private TextView tvMessage;
    private TextView tvTitle;

    public interface OnProgressDialogDismissListener {
        void onDismiss();
    }

    public CommonProgressDialog(Context context) {
        super(context, R.style.CustomDialog);
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.CommonProgressDialog.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    Log.d("johnson", "CommonProgressDialog handler dismiss");
                    CommonProgressDialog.this.dismiss();
                }
            }
        };
        this.mContext = context;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.common_progress_dialog_layout);
        initView();
        refreshView();
        initEvent();
    }

    private void initView() {
        this.tvTitle = (TextView) findViewById(R.id.title);
        this.tvMessage = (TextView) findViewById(R.id.message);
        this.sperate = findViewById(R.id.sperate);
    }

    public void refreshView() {
        if (this.tvTitle == null || this.tvMessage == null || this.sperate == null) {
            return;
        }
        if (!TextUtils.isEmpty(this.title)) {
            this.tvTitle.setText(this.title);
            this.tvTitle.setVisibility(0);
        } else {
            this.tvTitle.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.message)) {
            this.tvMessage.setText(this.message);
        }
        if (MyApplication.getUiMode() == 0) {
            this.sperate.setBackgroundColor(this.mContext.getResources().getColor(R.color.common_dialog_sperate_color));
            this.tvTitle.setTextColor(this.mContext.getResources().getColor(R.color.common_dialog_sperate_color));
        } else if (MyApplication.getUiMode() == 1) {
            this.sperate.setBackgroundColor(this.mContext.getResources().getColor(R.color.common_dialog_sperate_color_eyes));
            this.tvTitle.setTextColor(this.mContext.getResources().getColor(R.color.common_dialog_sperate_color_eyes));
        }
    }

    public void showMe() {
        Log.d("johnson", "CommomProgressDialog showMe will send empty message");
        show();
        this.mHandler.sendEmptyMessageDelayed(0, AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS);
    }

    public void initEvent() {
        setCanceledOnTouchOutside(false);
    }

    public String getMessage() {
        return this.message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public void setOnProgressDismissListener(OnProgressDialogDismissListener mListener) {
        this.mListener = mListener;
    }
}
