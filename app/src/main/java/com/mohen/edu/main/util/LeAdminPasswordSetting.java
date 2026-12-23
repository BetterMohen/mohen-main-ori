package com.mohen.edu.main.util;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class LeAdminPasswordSetting {
    private Context mContext;

    public LeAdminPasswordSetting(Context context) {
        this.mContext = context;
    }

    public void createSettingDialog() {
        final EditText editText = new EditText(this.mContext);
        editText.setEms(20);
        editText.setSingleLine(true);
        AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
        builder.setTitle(this.mContext.getString(R.string.pls_input_admin_password));
        builder.setView(editText);
        builder.setPositiveButton(this.mContext.getString(R.string.input_sure), new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.util.LeAdminPasswordSetting.1
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                if (editText.getText().toString().equals(LeAdminPasswordSetting.this.mContext.getString(R.string.admin_settings))) {
                    LeAdminPasswordSetting.this.dismissDialog(dialogInterface);
                    LeAdminPasswordSetting.this.createDialogForModifyIp();
                } else {
                    editText.setError(LeAdminPasswordSetting.this.mContext.getString(R.string.input_wrong_password));
                    LeAdminPasswordSetting.this.dismissCancel(dialogInterface);
                }
            }
        });
        builder.setNegativeButton(this.mContext.getString(R.string.input_cancel), new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.util.LeAdminPasswordSetting.2
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                LeAdminPasswordSetting.this.dismissDialog(dialogInterface);
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createDialogForModifyIp() {
        View viewInflate = LayoutInflater.from(this.mContext).inflate(R.layout.activity_login_settings_layout, (ViewGroup) null);
        final EditText editText = (EditText) viewInflate.findViewById(R.id.etServerAddress);
        final EditText editText2 = (EditText) viewInflate.findViewById(R.id.etApplicationName);
        editText.setText(MoHenApplication.moHenSelf.getServerAddressPrelude());
        editText2.setText(MoHenApplication.moHenSelf.getApplicationSettingsName());
        AlertDialog.Builder builder = new AlertDialog.Builder(this.mContext);
        builder.setTitle(this.mContext.getString(R.string.modify_server_address));
        builder.setView(viewInflate);
        builder.setPositiveButton(this.mContext.getString(R.string.input_sure), new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.util.LeAdminPasswordSetting.3
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                String string = editText.getText().toString();
                String string2 = editText2.getText().toString();
                if (MoHenApplication.moHenSelf.getFunctionSupportHomeModel()) {
                    if (!string.equals(MoHenApplication.moHenSelf.getServerAddressPrelude())) {
                        MoHenApplication.moHenSelf.setServerAddressPrelude(string);
                        MoHenApplication.moHenSelf.setVPNServerDomin("");
                    }
                    MoHenApplication.moHenSelf.setApplicationSettingsName(string2);
                    return;
                }
                MoHenApplication.moHenSelf.setServerAddressPrelude(string);
                MoHenApplication.moHenSelf.setApplicationSettingsName(string2);
            }
        });
        builder.setNegativeButton(this.mContext.getString(R.string.input_cancel), new DialogInterface.OnClickListener() { // from class: com.mohen.edu.main.util.LeAdminPasswordSetting.4
            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
            }
        });
        builder.create().show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dismissCancel(DialogInterface dialogInterface) {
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
