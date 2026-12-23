package com.mohen.edu.main;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.method.ScrollingMovementMethod;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.CrashLog;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.server.CheckPhoneNumberService;
import com.mohen.edu.main.server.CommandService;
import com.mohen.edu.main.server.CorrectWifiService;
import com.mohen.edu.main.server.CrashLogService;
import com.mohen.edu.main.server.ForbidActivityService;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.server.NotApplyWindowService;
import com.mohen.edu.main.server.RemoteMicphotoServer;
import com.mohen.edu.main.server.SuspendWindowService;
import com.mohen.edu.main.server.UpgradeService;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.MD5Utils;
import com.mohen.edu.main.util.VersionUtils;
import java.io.IOException;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes.dex */
public class ProblemInformActivity extends Activity implements View.OnClickListener {
    public static final String _KEY_DEVICE = "Device:";
    public static final String _KEY_MANUFACTURER = "Manufacturer:";
    public static final String _KEY_MODEL = "Model:";
    public static final String _KEY_PRODUCT = "Product:";
    public static final String _KEY_RELEASE = "Version:";
    public static final int _TYPE_DEVICE = 1;
    public static final int _TYPE_MANUFACTURER = 3;
    public static final int _TYPE_MODEL = 0;
    public static final int _TYPE_PRODUCT = 2;
    public static final int _TYPE_RELEASE = 4;
    private Button btnCancelSend;
    private Button btnSendProblem;
    private DbManager mManager;
    private String problemContent;
    private String versionDetail;

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.problem_inform_view);
        String stringExtra = getIntent().getStringExtra("STACKTRACE");
        if (stringExtra.contains("invalid state") && stringExtra.contains("libvlc")) {
            finish();
            return;
        }
        this.mManager = DbManager.getInstance(this);
        this.btnSendProblem = (Button) findViewById(R.id.btnSendProblem);
        this.btnCancelSend = (Button) findViewById(R.id.btnCancelSend);
        this.btnSendProblem.setOnClickListener(this);
        this.btnCancelSend.setOnClickListener(this);
        StringBuilder sb = new StringBuilder();
        sb.append("Model:").append(getDeviceInfo(0)).append(StringUtils.LF).append("Device:").append(getDeviceInfo(1)).append(StringUtils.LF).append("Product:").append(getDeviceInfo(2)).append(StringUtils.LF).append("Manufacturer:").append(getDeviceInfo(3)).append(StringUtils.LF).append("Version:").append(VersionUtils.getVersionCode(this)).append(StringUtils.LF).append(getIntent().getStringExtra("STACKTRACE"));
        TextView textView = (TextView) findViewById(R.id.tvProbleamText);
        textView.setMovementMethod(ScrollingMovementMethod.getInstance());
        textView.setClickable(false);
        textView.setLongClickable(false);
        int versionCode = VersionUtils.getVersionCode(this);
        textView.append(getString(R.string.exception_all_system_1) + versionCode + getString(R.string.exception_all_system_2));
        textView.append(sb);
        this.problemContent = sb.toString();
        this.versionDetail = versionCode + "";
        Log.d("johnson", "ProblemInformActivity onCreate");
        stopService();
        DevicesModel.getDeviceStyle();
        recordBugInfor(this.problemContent);
    }

    private void stopService() {
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.HttpService", HttpService.class);
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.CommandService", CommandService.class);
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.RemoteMicphotoServer", RemoteMicphotoServer.class);
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.SuspendWindowService", SuspendWindowService.class);
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.NotApplyWindowService", NotApplyWindowService.class);
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.CrashLogService", CrashLogService.class);
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.CorrectWifiService", CorrectWifiService.class);
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.ForbidActivityService", ForbidActivityService.class);
        MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.UpgradeService", UpgradeService.class);
        if (DevicesModel.getDeviceStyle() == 34) {
            MoHenApplication.stopRunningService(this, "com.mohen.edu.main.server.CheckPhoneNumberService", CheckPhoneNumberService.class);
        }
        MoHenApplication.moHenSelf.stopTimer();
    }

    private void recordBugInfor(String str) {
        Log.d("johnson", "recrodBugInfo");
        StringBuilder sb = new StringBuilder();
        try {
            sb.append(Configure.getCurDate() + " " + Configure.getCurTime() + StringUtils.LF);
            sb.append(VersionUtils.getVersionName(this).replace("Foxconn", "Sign") + StringUtils.LF);
            sb.append(str + StringUtils.LF);
            sb.append(StringUtils.LF);
            if (Build.VERSION.SDK_INT < 28) {
                this.mManager.insertCrashLog(new CrashLog(Configure.getRandomUUID(), sb.toString(), new MD5Utils().getStrMD5("mohen" + sb.toString()), 0));
            }
            FileUtil.writeLogToFile(Configure.BUG_REPORT, sb.toString());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btnSendProblem) {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.putExtra("android.intent.extra.EMAIL", new String[]{getString(R.string.company_mail_address)});
            intent.putExtra("android.intent.extra.TEXT", this.problemContent);
            intent.putExtra("android.intent.extra.SUBJECT", "MoHen " + this.versionDetail + " exception report");
            intent.setType("message/rfc822");
            startActivity(intent);
            finish();
            return;
        }
        if (view.getId() == R.id.btnCancelSend) {
            try {
                MoHenApplication.moHenSelf.executeLogout();
            } catch (Exception e) {
                e.printStackTrace();
            }
            startActivity(new Intent(this, (Class<?>) LoginActivity.class));
            finish();
        }
    }

    private String getDeviceInfo(int i) {
        if (i == 0) {
            return Build.MODEL.toString();
        }
        if (i == 1) {
            return Build.DEVICE.toString();
        }
        if (i == 2) {
            return Build.PRODUCT.toString();
        }
        if (i != 3) {
            return i != 4 ? "" : Build.VERSION.RELEASE.toString();
        }
        return Build.MANUFACTURER.toString();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
    }
}
