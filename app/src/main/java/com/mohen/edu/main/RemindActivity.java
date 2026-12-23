package com.mohen.edu.main;

import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import com.mohen.edu.main.view.htextview.HTextView;
import com.mohen.edu.main.view.htextview.HTextViewType;

/* JADX INFO: loaded from: classes.dex */
public class RemindActivity extends BaseActivity {
    private int delayTime = 0;
    private Handler mHandler = new Handler() { // from class: com.mohen.edu.main.RemindActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                RemindActivity.access$008(RemindActivity.this);
                if (RemindActivity.this.delayTime == 3) {
                    RemindActivity.this.finish();
                }
                sendEmptyMessageDelayed(0, 1000L);
            }
        }
    };
    private HTextView tvRemindView;

    static /* synthetic */ int access$008(RemindActivity remindActivity) {
        int i = remindActivity.delayTime;
        remindActivity.delayTime = i + 1;
        return i;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_remind);
        init();
        this.mHandler.sendEmptyMessageDelayed(0, 1000L);
    }

    private void init() {
        HTextView hTextView = (HTextView) findViewById(R.id.tvRemindText);
        this.tvRemindView = hTextView;
        hTextView.setTextColor(-1);
        this.tvRemindView.setBackgroundColor(-16777216);
        this.tvRemindView.setTypeface(null);
        this.tvRemindView.setAnimateType(HTextViewType.LINE);
        this.tvRemindView.animateText(getString(R.string.remind_text));
    }
}
