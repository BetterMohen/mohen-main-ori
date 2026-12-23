package com.mohen.edu.main;

import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.SpinnerAdapter;
import androidx.appcompat.widget.AppCompatSpinner;
import com.mohen.edu.main.adapter.PasswordVerifyQuestionAdatper;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.login.LoginHelper;
import com.mohen.edu.main.util.EditTextUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes.dex */
public class ModifyPasswordActivity extends BaseActivity implements View.OnClickListener {
    public static final String DEFINE_KEY = "define";
    private View defineLine;
    private EditText etFirstNewPassword;
    private EditText etInputAnswer;
    private EditText etInputProblem;
    private EditText etOldPassword;
    private EditText etSecondNewPassword;
    private String[] items;
    private ImageView ivFirstNewPasswordSign;
    private ImageView ivOldPasswordSign;
    private ImageView ivSecondNewPasswordSign;
    private LinearLayout llSetDefineProblem;
    private PasswordVerifyQuestionAdatper mAdapter;
    private String question;
    private RelativeLayout rlBack;
    private RelativeLayout rlModifySure;
    private AppCompatSpinner spQuestionList;
    private boolean hideOldPassword = true;
    private boolean hideFirstNewPassword = true;
    private boolean hideSecondNewPassword = true;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_modify_password_layout);
        initView();
    }

    private void initView() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rlBack);
        this.rlBack = relativeLayout;
        relativeLayout.setOnClickListener(this);
        this.etOldPassword = (EditText) findViewById(R.id.etOldPwdInput);
        this.etFirstNewPassword = (EditText) findViewById(R.id.etNewFirstPwdInput);
        this.etSecondNewPassword = (EditText) findViewById(R.id.etNewSecondPwdInput);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.etOldPassword);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.etFirstNewPassword);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.etSecondNewPassword);
        this.ivOldPasswordSign = (ImageView) findViewById(R.id.ivOldPwdSign);
        this.ivFirstNewPasswordSign = (ImageView) findViewById(R.id.ivNewFirstPwdSign);
        this.ivSecondNewPasswordSign = (ImageView) findViewById(R.id.ivNewSecondPwdSign);
        this.ivOldPasswordSign.setOnClickListener(this);
        this.ivFirstNewPasswordSign.setOnClickListener(this);
        this.ivSecondNewPasswordSign.setOnClickListener(this);
        this.llSetDefineProblem = (LinearLayout) findViewById(R.id.llSetDefineProblem);
        this.defineLine = findViewById(R.id.defineLine);
        this.etInputProblem = (EditText) findViewById(R.id.etInputProblem);
        this.etInputAnswer = (EditText) findViewById(R.id.etInputAnswer);
        this.rlModifySure = (RelativeLayout) findViewById(R.id.rlModifySure);
        this.spQuestionList = (AppCompatSpinner) findViewById(R.id.spQuestionList);
        this.items = getResources().getStringArray(R.array.modify_password_questions);
        PasswordVerifyQuestionAdatper passwordVerifyQuestionAdatper = new PasswordVerifyQuestionAdatper(this, this.items);
        this.mAdapter = passwordVerifyQuestionAdatper;
        this.spQuestionList.setAdapter((SpinnerAdapter) passwordVerifyQuestionAdatper);
        this.spQuestionList.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.mohen.edu.main.ModifyPasswordActivity.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> adapterView) {
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> adapterView, View view, int i, long j) {
                Log.d("johnson", "choose item " + i);
                if (i == ModifyPasswordActivity.this.items.length - 1) {
                    ModifyPasswordActivity.this.llSetDefineProblem.setVisibility(0);
                    ModifyPasswordActivity.this.defineLine.setVisibility(0);
                    ModifyPasswordActivity.this.question = ModifyPasswordActivity.DEFINE_KEY;
                } else {
                    ModifyPasswordActivity modifyPasswordActivity = ModifyPasswordActivity.this;
                    modifyPasswordActivity.question = modifyPasswordActivity.items[i];
                }
            }
        });
        LoginHelper.enableEditText(this.etFirstNewPassword);
        LoginHelper.enableEditText(this.etSecondNewPassword);
        LoginHelper.enableEditText(this.etInputProblem);
        LoginHelper.enableEditText(this.etInputAnswer);
        LoginHelper.enableEditText(this.etOldPassword);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        switch (view.getId()) {
            case R.id.ivNewFirstPwdSign /* 2131231322 */:
                if (this.hideFirstNewPassword) {
                    this.hideFirstNewPassword = false;
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivFirstNewPasswordSign.setImageResource(R.drawable.login_pwd_show);
                    } else {
                        this.ivFirstNewPasswordSign.setImageResource(R.drawable.login_pwd_show_eyes);
                    }
                    this.etFirstNewPassword.setInputType(144);
                    Editable text = this.etFirstNewPassword.getText();
                    Selection.setSelection(text, text.length());
                } else {
                    this.hideFirstNewPassword = true;
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivFirstNewPasswordSign.setImageResource(R.drawable.login_pwd_hide);
                    } else {
                        this.ivFirstNewPasswordSign.setImageResource(R.drawable.login_pwd_hide_eyes);
                    }
                    this.etFirstNewPassword.setInputType(129);
                    Editable text2 = this.etFirstNewPassword.getText();
                    Selection.setSelection(text2, text2.length());
                }
                break;
            case R.id.ivNewSecondPwdSign /* 2131231323 */:
                if (this.hideSecondNewPassword) {
                    this.hideSecondNewPassword = false;
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivSecondNewPasswordSign.setImageResource(R.drawable.login_pwd_show);
                    } else {
                        this.ivSecondNewPasswordSign.setImageResource(R.drawable.login_pwd_show_eyes);
                    }
                    this.etSecondNewPassword.setInputType(144);
                    Editable text3 = this.etSecondNewPassword.getText();
                    Selection.setSelection(text3, text3.length());
                } else {
                    this.hideSecondNewPassword = true;
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivSecondNewPasswordSign.setImageResource(R.drawable.login_pwd_hide);
                    } else {
                        this.ivSecondNewPasswordSign.setImageResource(R.drawable.login_pwd_hide_eyes);
                    }
                    this.etSecondNewPassword.setInputType(129);
                    Editable text4 = this.etSecondNewPassword.getText();
                    Selection.setSelection(text4, text4.length());
                }
                break;
            case R.id.ivOldPwdSign /* 2131231335 */:
                if (this.hideOldPassword) {
                    this.hideOldPassword = false;
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivOldPasswordSign.setImageResource(R.drawable.login_pwd_show);
                    } else {
                        this.ivOldPasswordSign.setImageResource(R.drawable.login_pwd_show_eyes);
                    }
                    this.etOldPassword.setInputType(144);
                    Editable text5 = this.etOldPassword.getText();
                    Selection.setSelection(text5, text5.length());
                } else {
                    this.hideOldPassword = true;
                    if (ProtectedEyesUtils.getUIMode() == 0) {
                        this.ivOldPasswordSign.setImageResource(R.drawable.login_pwd_hide);
                    } else {
                        this.ivOldPasswordSign.setImageResource(R.drawable.login_pwd_hide_eyes);
                    }
                    this.etOldPassword.setInputType(129);
                    Editable text6 = this.etOldPassword.getText();
                    Selection.setSelection(text6, text6.length());
                }
                break;
            case R.id.rlBack /* 2131231793 */:
                finish();
                break;
            case R.id.rlModifySure /* 2131231853 */:
                executeSubmitQuestionVerify();
                break;
        }
    }

    private void executeSubmitQuestionVerify() {
        String string;
        if (this.question.equals(DEFINE_KEY)) {
            string = this.etInputProblem.getText().toString();
        } else {
            string = this.question;
        }
        if (string == null || string.equals("")) {
            MoHenApplication.moHenSelf.showToast("请设置密保问题并填写答案，以便忘记密码时找回密码");
        }
    }
}
