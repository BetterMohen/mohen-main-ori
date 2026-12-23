package com.mohen.practice.cfg;

import android.content.Context;
import android.os.Build;
import android.os.Process;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.mohen.practice.MyApplication;
import com.mohen.practice.entity.CrashLog;
import com.mohen.practice.entity.PracticeDbManager;
import com.mohen.practice.utils.DateUtil;
import com.mohen.practice.utils.FileUtil;
import com.mohen.practice.utils.MD5Utils;
import com.mohen.practice.utils.VersionUtils;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringWriter;
import org.apache.commons.lang3.StringUtils;

/* JADX INFO: loaded from: classes2.dex */
public class PracticeUncaughtException implements Thread.UncaughtExceptionHandler {
    public static final String _KEY_DEVICE = "Device:";
    public static final String _KEY_MANUFACTURER = "Manufacturer:";
    public static final String _KEY_MODEL = "Model:";
    public static final String _KEY_NAME = "Name:";
    public static final String _KEY_PRODUCT = "Product:";
    public static final String _KEY_RELEASE = "Version:";
    public static final String _KEY_SCHOOL = "School:";
    public static final String _KEY_TIME = "Time:";
    public static final String _KEY_USERID = "UserId:";
    public static final String _KEY_USERKEY = "UserKey:";
    public static final int _TYPE_DEVICE = 1;
    public static final int _TYPE_MANUFACTURER = 3;
    public static final int _TYPE_MODEL = 0;
    public static final int _TYPE_PRODUCT = 2;
    public static final int _TYPE_RELEASE = 4;
    private PracticeDbManager mManager;
    private final Context myContext;

    public PracticeUncaughtException(Context context) {
        this.myContext = context;
        this.mManager = PracticeDbManager.getInstance(context);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable exception) throws Throwable {
        StringWriter stringWriter = new StringWriter();
        exception.printStackTrace(new PrintWriter(stringWriter));
        System.err.println(stringWriter);
        Log.d("johnson", "error info is " + stringWriter.toString());
        try {
            Toast.makeText(this.myContext, "出现未知异常，我们将记录这次不正常的现象并分析该问题，给您的使用带来不便非常抱歉!", 0).show();
            StringBuilder sb = new StringBuilder();
            sb.append("Model:").append(getDeviceInfo(0)).append(StringUtils.LF).append("Device:").append(getDeviceInfo(1)).append(StringUtils.LF).append("Product:").append(getDeviceInfo(2)).append(StringUtils.LF).append("Manufacturer:").append(getDeviceInfo(3)).append(StringUtils.LF).append("Version:").append(VersionUtils.getVersionCode(this.myContext)).append(StringUtils.LF).append(_KEY_TIME).append(DateUtil.getCurrentDetailTime()).append(StringUtils.LF).append(_KEY_SCHOOL).append(MyApplication.getSchoolName()).append(StringUtils.LF).append(_KEY_NAME).append(MyApplication.getUserName()).append(StringUtils.LF).append(_KEY_USERKEY).append(MyApplication.getUserKey()).append(StringUtils.LF).append(_KEY_USERID).append(MyApplication.getUserId()).append(StringUtils.LF).append(stringWriter.toString());
            FileUtil.writeLogToFile(PracticeHelper.BUG_REPORT, sb.toString());
            this.mManager.insertCrashLog(new CrashLog(Config.getRandomString(), sb.toString(), new MD5Utils().getStrMD5("mohen" + sb.toString()), 0));
        } catch (IOException e) {
            e.printStackTrace();
        }
        Context context = this.myContext;
        if (context instanceof AppCompatActivity) {
            ((AppCompatActivity) context).finish();
        }
        Process.killProcess(Process.myPid());
        System.exit(0);
    }

    private String getDeviceInfo(int type) {
        if (type == 0) {
            return Build.MODEL.toString();
        }
        if (type == 1) {
            return Build.DEVICE.toString();
        }
        if (type == 2) {
            return Build.PRODUCT.toString();
        }
        if (type != 3) {
            return type != 4 ? "" : Build.VERSION.RELEASE.toString();
        }
        return Build.MANUFACTURER.toString();
    }
}
