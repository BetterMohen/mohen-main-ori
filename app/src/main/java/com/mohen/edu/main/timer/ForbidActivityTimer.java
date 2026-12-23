package com.mohen.edu.main.timer;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import com.mohen.edu.main.CryActivity;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.response.UserInfo;
import java.lang.reflect.Method;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes2.dex */
public class ForbidActivityTimer {
    private String curActivity;
    private String curPackage;
    private List<String> forbidList;
    private Context mContext;
    private DbManager mDbManager;
    private ActivityManager mManager;
    private Task mTask;
    private Timer timer;
    private UserInfo user;

    public void init(Context context, UserInfo userInfo) {
        this.timer = new Timer();
        this.mTask = new Task();
        this.mContext = context;
        this.user = userInfo;
        this.mManager = (ActivityManager) context.getSystemService("activity");
        DbManager dbManager = DbManager.getInstance(context);
        this.mDbManager = dbManager;
        this.forbidList = dbManager.getAllForbidData();
    }

    class Task extends TimerTask {
        Task() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            ForbidActivityTimer.this.checkActivity();
        }
    }

    public void start(long j) {
        this.timer.schedule(this.mTask, 0L, j);
    }

    public void stop() {
        Timer timer = this.timer;
        if (timer != null) {
            timer.cancel();
            this.timer = null;
        }
        Task task = this.mTask;
        if (task != null) {
            task.cancel();
            this.mTask = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkActivity() {
        this.curPackage = this.mManager.getRunningTasks(1).get(0).topActivity.getPackageName();
        String className = this.mManager.getRunningTasks(1).get(0).topActivity.getClassName();
        this.curActivity = className;
        if (isCurrentActivityNeedForbid(className)) {
            forceStopPackage(this.curPackage);
            Intent intent = new Intent(this.mContext, (Class<?>) CryActivity.class);
            intent.setFlags(268435456);
            this.mContext.startActivity(intent);
        }
    }

    private void forceStopPackage(String str) {
        try {
            Method declaredMethod = this.mManager.getClass().getDeclaredMethod("forceStopPackage", String.class);
            declaredMethod.setAccessible(true);
            declaredMethod.invoke(this.mManager, str);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isCurrentActivityNeedForbid(String str) {
        if (str.equalsIgnoreCase("com.google.android.apps.inputmethod.libs.framework.core.LicenseActivity")) {
            return true;
        }
        List<String> list = this.forbidList;
        if (list != null && list.size() != 0) {
            for (int i = 0; i < this.forbidList.size(); i++) {
                if (str.trim().equalsIgnoreCase(this.forbidList.get(i).trim())) {
                    return true;
                }
            }
        }
        return false;
    }
}
