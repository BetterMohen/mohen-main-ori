package com.mohen.edu.main.util;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.RemoteException;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.view.CommonDialog;
import com.mohen.edu.main.view.TwoEditTextCommonDialo;

/* JADX INFO: loaded from: classes2.dex */
public class AdminPasswordSetting {
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.util.AdminPasswordSetting.4
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            AdminPasswordSetting.this.iHttpService = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                AdminPasswordSetting.this.mContext.unbindService(AdminPasswordSetting.this.conn);
            }
            AdminPasswordSetting.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                AdminPasswordSetting.this.iHttpService.registorCallback(AdminPasswordSetting.this.iCallback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }
    };
    private ICallback.Stub iCallback = new ICallback.Stub() { // from class: com.mohen.edu.main.util.AdminPasswordSetting.5
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
            Logger.debug("login onstart");
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            Logger.debug("login http type " + i);
            if (i == 89) {
                ServerConfigInfo.setSoftwareConfig(str);
                AdminPasswordSetting.this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.LOGO_CHANGED_SETTINGS_BROADCAST));
            }
        }
    };
    private IHttpService iHttpService;
    private Context mContext;

    public AdminPasswordSetting(Context context) {
        this.mContext = context;
    }

    public void createSettingDialog() {
        final CommonDialog commonDialog = new CommonDialog(this.mContext, 1);
        commonDialog.setTitle(this.mContext.getString(R.string.pls_input_admin_password));
        commonDialog.setPositive(this.mContext.getString(R.string.input_sure));
        commonDialog.setNegtive(this.mContext.getString(R.string.input_cancel));
        commonDialog.setOnClickBottomListener(new CommonDialog.OnClickBottomListener() { // from class: com.mohen.edu.main.util.AdminPasswordSetting.1
            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                if (!commonDialog.getInput().equals(AdminPasswordSetting.this.mContext.getString(R.string.admin_settings))) {
                    commonDialog.getEtInput().setError(AdminPasswordSetting.this.mContext.getString(R.string.input_wrong_password));
                    return;
                }
                if (MoHenApplication.moHenSelf.getSettingsLogo() == 9) {
                    AdminPasswordSetting.this.createDialogForModifyIpAndApplication();
                } else {
                    AdminPasswordSetting.this.createDialogForModifyIp();
                }
                commonDialog.dismiss();
            }

            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                commonDialog.dismiss();
            }
        });
        commonDialog.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createDialogForModifyIp() {
        final CommonDialog commonDialog = new CommonDialog(this.mContext, 1);
        commonDialog.setTitle(this.mContext.getString(R.string.modify_server_address));
        commonDialog.setPositive(this.mContext.getString(R.string.input_sure));
        commonDialog.setNegtive(this.mContext.getString(R.string.input_cancel));
        commonDialog.setOnClickBottomListener(new CommonDialog.OnClickBottomListener() { // from class: com.mohen.edu.main.util.AdminPasswordSetting.2
            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                MoHenApplication.moHenSelf.setServerAddressPrelude(commonDialog.getInput());
                AdminPasswordSetting.this.getSoftwareSettings();
                commonDialog.dismiss();
            }

            @Override // com.mohen.edu.main.view.CommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                commonDialog.dismiss();
            }
        });
        commonDialog.show();
        commonDialog.setEditTextInput(MoHenApplication.moHenSelf.getServerAddressPrelude());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createDialogForModifyIpAndApplication() {
        final TwoEditTextCommonDialo twoEditTextCommonDialo = new TwoEditTextCommonDialo(this.mContext);
        twoEditTextCommonDialo.setTitle(this.mContext.getString(R.string.modify_server_Address_le));
        twoEditTextCommonDialo.setPositive(this.mContext.getString(R.string.input_sure));
        twoEditTextCommonDialo.setNegtive(this.mContext.getString(R.string.input_cancel));
        twoEditTextCommonDialo.setOnClickBottomListener(new TwoEditTextCommonDialo.OnClickBottomListener() { // from class: com.mohen.edu.main.util.AdminPasswordSetting.3
            @Override // com.mohen.edu.main.view.TwoEditTextCommonDialo.OnClickBottomListener
            public void onPositiveClick() {
                String inputOne = twoEditTextCommonDialo.getInputOne();
                String inputTwo = twoEditTextCommonDialo.getInputTwo();
                if (MoHenApplication.moHenSelf.getFunctionSupportHomeModel()) {
                    if (!inputOne.equals(MoHenApplication.moHenSelf.getServerAddressPrelude())) {
                        MoHenApplication.moHenSelf.setServerAddressPrelude(inputOne);
                    }
                    MoHenApplication.moHenSelf.setApplicationSettingsName(inputTwo);
                } else {
                    MoHenApplication.moHenSelf.setServerAddressPrelude(inputOne);
                    MoHenApplication.moHenSelf.setApplicationSettingsName(inputTwo);
                }
                AdminPasswordSetting.this.getSoftwareSettings();
                twoEditTextCommonDialo.dismiss();
            }

            @Override // com.mohen.edu.main.view.TwoEditTextCommonDialo.OnClickBottomListener
            public void onNegtiveClick() {
                twoEditTextCommonDialo.dismiss();
            }
        });
        twoEditTextCommonDialo.show();
        twoEditTextCommonDialo.getEtOneInput().setText(MoHenApplication.moHenSelf.getServerAddressPrelude());
        twoEditTextCommonDialo.getEtTwoInput().setText(MoHenApplication.moHenSelf.getApplicationSettingsName());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void getSoftwareSettings() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("School"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getSetting"));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("firstTime", false);
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 89);
        this.mContext.bindService(serviceIntent, this.conn, 1);
    }
}
