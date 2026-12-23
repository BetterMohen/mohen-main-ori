package com.mohen.edu.main.view;

import android.app.ProgressDialog;
import android.content.Context;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.ProtectedEyesUtils;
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
        this.mHandler = new Handler() { // from class: com.mohen.edu.main.view.CommonProgressDialog.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 0) {
                    Log.d("johnson", "CommonProgressDialog handler dismiss");
                    CommonProgressDialog.this.dismiss();
                }
            }
        };
        this.mContext = context;
    }

    @Override // android.app.ProgressDialog, android.app.AlertDialog, android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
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
        if (!TextUtils.isEmpty(this.title)) {
            this.tvTitle.setText(this.title);
            this.tvTitle.setVisibility(0);
        } else {
            this.tvTitle.setVisibility(8);
        }
        if (!TextUtils.isEmpty(this.message)) {
            this.tvMessage.setText(this.message);
        }
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.sperate.setBackgroundColor(Color.parseColor("#33b5e5"));
            this.tvTitle.setTextColor(Color.parseColor("#33b5e5"));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.sperate.setBackgroundColor(Color.parseColor("#E4E4E4"));
            this.tvTitle.setTextColor(Color.parseColor("#6f6f6f"));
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

    public void setMessage(String str) {
        this.message = str;
    }

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setOnProgressDismissListener(OnProgressDialogDismissListener onProgressDialogDismissListener) {
        this.mListener = onProgressDialogDismissListener;
    }
}
