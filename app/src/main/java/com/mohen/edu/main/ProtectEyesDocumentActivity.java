package com.mohen.edu.main;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes.dex */
public class ProtectEyesDocumentActivity extends BaseActivity {
    private LinearLayout llProtectDocumentLayout;
    private RelativeLayout rlProtectDocumentTitleBackground;
    private View textOneView;
    private View textTwoView;
    private TextView tvTextOneContent;
    private TextView tvTextOneTitle;
    private TextView tvTextTwoContent;
    private TextView tvTextTwoTitle;
    private TextView tvTitle;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_protect_eye_document);
        initView();
    }

    private void initView() {
        this.tvTitle = (TextView) findViewById(R.id.tvTitle);
        this.llProtectDocumentLayout = (LinearLayout) findViewById(R.id.llProtectDocumentLayout);
        this.rlProtectDocumentTitleBackground = (RelativeLayout) findViewById(R.id.rlProtectDocumentTitleBackground);
        this.textOneView = findViewById(R.id.textOneView);
        this.textTwoView = findViewById(R.id.textTwoView);
        this.tvTextOneTitle = (TextView) findViewById(R.id.tvTextOneTitle);
        this.tvTextOneContent = (TextView) findViewById(R.id.tvTextOneContent);
        this.tvTextTwoTitle = (TextView) findViewById(R.id.tvTextTwoTitle);
        this.tvTextTwoContent = (TextView) findViewById(R.id.tvTextTwoContent);
        if (DevicesModel.getDeviceStyle() == 10 || MoHenApplication.moHenSelf.getSettingsLogo() == 10) {
            this.tvTitle.setText(getString(R.string.protect_eye_document_title_weilai));
        } else if (DevicesModel.getDeviceStyle() == 13) {
            this.tvTitle.setText(getString(R.string.protect_eye_document_title_qinghong));
        } else {
            this.tvTitle.setText(getString(R.string.protect_eye_document_title));
        }
        if (MoHenApplication.moHenSelf.getSettingsLogo() == -1) {
            this.tvTitle.setText(getString(R.string.protect_eye_document_title_middle));
        }
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        switchUIMode();
    }

    private void switchUIMode() {
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.llProtectDocumentLayout.setBackgroundColor(Color.parseColor("#ffffff"));
            this.rlProtectDocumentTitleBackground.setBackgroundResource(R.drawable.pretect_eye_title_background);
            this.textOneView.setBackgroundColor(Color.parseColor("#D5E3EF"));
            this.textTwoView.setBackgroundColor(Color.parseColor("#D5E3EF"));
            this.tvTextOneTitle.setTextColor(Color.parseColor("#236AA6"));
            this.tvTextOneContent.setTextColor(-16777216);
            this.tvTextTwoTitle.setTextColor(Color.parseColor("#236AA6"));
            this.tvTextTwoContent.setTextColor(-16777216);
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.llProtectDocumentLayout.setBackgroundColor(Color.parseColor("#DFDCCC"));
            this.rlProtectDocumentTitleBackground.setBackgroundResource(R.drawable.pretect_eye_title_background_eyes);
            this.textOneView.setBackgroundColor(Color.parseColor("#979789"));
            this.textTwoView.setBackgroundColor(Color.parseColor("#979789"));
            this.tvTextOneTitle.setTextColor(Color.parseColor("#6C6C5B"));
            this.tvTextOneContent.setTextColor(Color.parseColor("#514C3A"));
            this.tvTextTwoTitle.setTextColor(Color.parseColor("#6C6C5B"));
            this.tvTextTwoContent.setTextColor(Color.parseColor("#514C3A"));
        }
    }
}
