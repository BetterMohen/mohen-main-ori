package com.mohen.edu.main.util;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.widget.EditText;
import android.widget.Toast;
import com.mohen.edu.main.R;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class PasswordDialog {
    private InputCallback mCallback;
    private Context mContext;

    public interface InputCallback {
        void dialogCancel();

        void passwordRight();

        void passwordWrong();
    }

    public PasswordDialog(Context context, InputCallback inputCallback) {
        this.mContext = context;
        this.mCallback = inputCallback;
    }

    public void createSettingDialog() {
        final EditText editText = new EditText(this.mContext);
        editText.setEms(20);
        editText.setSingleLine(true);
        editText.setInputType(129);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
        builder.setTitle("注意");
        builder.setMessage("请输入密码后点击确认");
        builder.setView(editText);
        builder.setCancelable(false);
        builder.setPositiveButton(this.mContext.getString(R.string.input_sure), new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.util.PasswordDialog.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(final DialogInterface dialogInterface, int i) {
                PasswordCheckUtils.checkPassword(editText.getText().toString().trim(), PasswordDialog.this.mContext, new PasswordCheckUtils.PasswordCallback() { // from class: com.mohen.edu.main.util.PasswordDialog.1.1
                    @Override // com.mohen.edu.main.util.PasswordCheckUtils.PasswordCallback
                    public void checkRight() {
                        PasswordDialog.this.dismissDialog(dialogInterface);
                        if (PasswordDialog.this.mCallback != null) {
                            PasswordDialog.this.mCallback.passwordRight();
                        }
                    }

                    @Override // com.mohen.edu.main.util.PasswordCheckUtils.PasswordCallback
                    public void checkWrong(String str) {
                        PasswordDialog.this.dismissDialog(dialogInterface);
                        Toast.makeText(PasswordDialog.this.mContext, str, 0).show();
                        if (PasswordDialog.this.mCallback != null) {
                            PasswordDialog.this.mCallback.passwordWrong();
                        }
                    }
                });
            }
        });
        builder.setNegativeButton(this.mContext.getString(R.string.input_cancel), new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.util.PasswordDialog.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                PasswordDialog.this.dismissDialog(dialogInterface);
                if (PasswordDialog.this.mCallback != null) {
                    PasswordDialog.this.mCallback.dialogCancel();
                }
            }
        });
        builder.create().show();
    }

    private void dismissCancel(DialogInterface dialogInterface) {
        try {
            Field declaredField = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
            declaredField.setAccessible(true);
            declaredField.set(dialogInterface, false);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissDialog(DialogInterface dialogInterface) {
        try {
            Field declaredField = dialogInterface.getClass().getSuperclass().getDeclaredField("mShowing");
            declaredField.setAccessible(true);
            declaredField.set(dialogInterface, true);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
