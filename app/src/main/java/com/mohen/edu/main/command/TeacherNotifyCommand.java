package com.mohen.edu.main.command;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.mohen.edu.main.ClassGroupActivity;
import com.mohen.edu.main.action.SubmitSysInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.IntentUtil;

/* JADX INFO: loaded from: classes.dex */
public class TeacherNotifyCommand extends MoHenCommand {
    private int commandInt = 123;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    public boolean open(Context context, String str) {
        Log.d("johnson", "TeacherNotifyCommand info is " + str);
        FileUtil.saveSysLog(DateUtil.getCurrentDetailTime() + " receive commnad from teacher \n");
        SysInfo.saveSysInfo(context, MoHenApplication.moHenSelf.getTeacherId());
        new SubmitSysInfo(context).submit();
        try {
            if (IntentUtil.isActivityTop(context, "com.mohen.edu.main.ClassGroupActivity")) {
                Log.d("johnson", "ClassGroup is top");
                Intent intent = new Intent(ClassGroupActivity.BROADCAST_NOFITY_STUDENT);
                intent.putExtra("gid", str);
                context.sendBroadcast(intent);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return super.open(context);
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        return super.close(context);
    }
}
