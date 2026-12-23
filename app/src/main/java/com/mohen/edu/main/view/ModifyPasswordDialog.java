package com.mohen.edu.main.view;

import android.app.Dialog;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.graphics.Color;
import android.os.IBinder;
import android.os.RemoteException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.EditTextUtil;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes2.dex */
public class ModifyPasswordDialog extends Dialog implements View.OnClickListener {
    private ServiceConnection conn;
    private Context context;
    private EditText editNewPwd;
    private EditText editOldPwd;
    private EditText editRePwd;
    private ICallback.Stub iCallback;
    private IHttpService iHttpService;
    private ImageView image_pwd_cancel;
    private ImageView image_pwd_sure;
    private UserInfo mInfo;
    private TextView tvModifyPwdTitle;

    public ModifyPasswordDialog(Context context, int i, UserInfo userInfo) {
        super(context, i);
        this.conn = new ServiceConnection() { // from class: com.mohen.edu.main.view.ModifyPasswordDialog.1
            @Override // android.content.ServiceConnection
            public void onServiceDisconnected(ComponentName componentName) {
                ModifyPasswordDialog.this.iHttpService = null;
            }

            @Override // android.content.ServiceConnection
            public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
                if (iBinder != null) {
                    ModifyPasswordDialog.this.context.unbindService(ModifyPasswordDialog.this.conn);
                }
                ModifyPasswordDialog.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
                try {
                    ModifyPasswordDialog.this.iHttpService.registorCallback(ModifyPasswordDialog.this.iCallback);
                } catch (RemoteException e) {
                    e.printStackTrace();
                }
            }
        };
        this.iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.view.ModifyPasswordDialog.2
            @Override // com.mohen.edu.main.aidl.ICallback
            public void onProgress(int i2, int i3) throws RemoteException {
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onStart(int i2) throws RemoteException {
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onCompelete(int i2, String str) throws RemoteException {
                MoHenApplication.moHenSelf.showToast("密码修改成功");
                ModifyPasswordDialog.this.cancel();
            }

            @Override // com.mohen.edu.main.aidl.ICallback
            public void onError(int i2, String str) throws RemoteException {
                MoHenApplication.moHenSelf.showToast(str);
                ModifyPasswordDialog.this.cancel();
            }
        };
        this.context = context;
        this.mInfo = userInfo;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_modify_password, (ViewGroup) null);
        setContentView(viewInflate, new ViewGroup.LayoutParams((int) context.getResources().getDimension(R.dimen.myinfo_modify_password_dialog_width), (int) context.getResources().getDimension(R.dimen.myinfo_modify_password_dialog_height)));
        this.tvModifyPwdTitle = (TextView) findViewById(R.id.tvModifyPwdTitle);
        this.image_pwd_cancel = (ImageView) findViewById(R.id.image_pwd_cancel);
        this.image_pwd_sure = (ImageView) findViewById(R.id.image_pwd_sure);
        this.image_pwd_cancel.setOnClickListener(this);
        this.image_pwd_sure.setOnClickListener(this);
        this.editNewPwd = (EditText) viewInflate.findViewById(R.id.edit_pwd_new);
        this.editOldPwd = (EditText) viewInflate.findViewById(R.id.edit_pwd_old);
        this.editRePwd = (EditText) viewInflate.findViewById(R.id.edit_pwd_re);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.editNewPwd);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.editOldPwd);
        EditTextUtil.setEditTextInhibitInputSpeChat(this.editRePwd);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.tvModifyPwdTitle.setTextColor(Color.parseColor("#5f8dad"));
            this.image_pwd_sure.setImageResource(R.drawable.btn_pwd_sure);
            this.image_pwd_cancel.setImageResource(R.drawable.btn_pwd_cancel);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.tvModifyPwdTitle.setTextColor(Color.parseColor("#ababab"));
            this.image_pwd_sure.setImageResource(R.drawable.btn_pwd_sure_eyes);
            this.image_pwd_cancel.setImageResource(R.drawable.btn_pwd_cancel_eyes);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        switch (view.getId()) {
            case R.id.image_pwd_cancel /* 2131231179 */:
                cancel();
                break;
            case R.id.image_pwd_sure /* 2131231180 */:
                if (this.editOldPwd.length() == 0) {
                    this.editOldPwd.setError("不能为空!");
                } else if (this.editNewPwd.length() == 0) {
                    this.editNewPwd.setError("不能为空!");
                } else if (this.editRePwd.length() == 0) {
                    this.editRePwd.setError("不能为空!");
                } else if (!this.editNewPwd.getText().toString().equals(this.editRePwd.getText().toString())) {
                    this.editRePwd.setError("密码不一致!");
                } else if (this.editOldPwd.getText().toString().equals(this.editNewPwd.getText().toString())) {
                    this.editRePwd.setError("新旧密码一样，请设置不一样的密码!");
                } else {
                    modifyPassword(this.editOldPwd.getText().toString(), this.editRePwd.getText().toString());
                }
                break;
        }
    }

    private void modifyPassword(String str, String str2) {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.context);
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("setMyInfo"));
        serviceIntent.putExtra("key", Configure.transferUrl(this.mInfo.getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("name", Configure.transferUrl(this.mInfo.getUserName()));
        serviceIntent.putExtra("txt", "");
        serviceIntent.putExtra("pwd", Configure.transferUrl(str));
        serviceIntent.putExtra("npwd", Configure.transferUrl(str2));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 20);
        this.context.bindService(serviceIntent, this.conn, 1);
    }
}
