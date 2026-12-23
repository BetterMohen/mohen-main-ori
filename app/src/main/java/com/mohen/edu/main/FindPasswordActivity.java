package com.mohen.edu.main;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.mohen.edu.main.login.LoginHelper;

/* JADX INFO: loaded from: classes.dex */
public class FindPasswordActivity extends BaseActivity implements View.OnClickListener {
    private EditText etInputAnswer;
    private EditText etInputProblem;
    private RelativeLayout rlBack;
    private RelativeLayout rlFindPassword;
    private TextView tvShowPassword;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_find_password_layout);
        initView();
    }

    private void initView() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rlBack);
        this.rlBack = relativeLayout;
        relativeLayout.setOnClickListener(this);
        this.etInputProblem = (EditText) findViewById(R.id.etInputProblem);
        this.etInputAnswer = (EditText) findViewById(R.id.etInputAnswer);
        this.tvShowPassword = (TextView) findViewById(R.id.tvShowPassword);
        this.rlFindPassword = (RelativeLayout) findViewById(R.id.rlFindPassword);
        LoginHelper.enableEditText(this.etInputAnswer);
        LoginHelper.enableEditText(this.etInputProblem);
        this.rlFindPassword.setOnClickListener(this);
        this.tvShowPassword.setText("......");
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        if (view.getId() == R.id.rlBack) {
            finish();
        } else {
            view.getId();
        }
    }

    private void getPasswordSuccess(String str) {
        this.tvShowPassword.setText(str);
        this.tvShowPassword.invalidate();
    }
}
