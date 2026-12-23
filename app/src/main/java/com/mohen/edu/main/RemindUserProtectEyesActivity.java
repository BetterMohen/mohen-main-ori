package com.mohen.edu.main;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import com.mohen.edu.main.server.SuspendWindowService;
import com.mohen.edu.main.view.htextview.HTextView;
import com.mohen.edu.main.view.htextview.HTextViewType;

/* JADX INFO: loaded from: classes.dex */
public class RemindUserProtectEyesActivity extends BaseActivity {
    private HTextView remindText;
    private TextView tvOperationText;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_remind_user_protect_eyes);
        initView();
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        hideAllBar();
    }

    private void initView() {
        HTextView hTextView = (HTextView) findViewById(R.id.tvRemindText);
        this.remindText = hTextView;
        hTextView.setTextColor(-1);
        this.remindText.setBackgroundColor(-16777216);
        this.remindText.setTypeface(null);
        this.remindText.setAnimateType(HTextViewType.TYPER);
        this.remindText.animateText("已持续使用15分钟，请瞭望远处休息一下眼睛");
        TextView textView = (TextView) findViewById(R.id.tvMeKnowText);
        this.tvOperationText = textView;
        textView.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.RemindUserProtectEyesActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                RemindUserProtectEyesActivity.this.sendBroadcast(new Intent(SuspendWindowService.BROADCAST_USER_CONFIRM_REMIND));
                RemindUserProtectEyesActivity.this.finish();
            }
        });
    }

    protected void hideAllBar() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5126);
        }
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            sendBroadcast(new Intent(SuspendWindowService.BROADCAST_USER_CONFIRM_REMIND));
            finish();
        }
        return super.onKeyDown(i, keyEvent);
    }
}
