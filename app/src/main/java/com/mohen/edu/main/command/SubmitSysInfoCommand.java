package com.mohen.edu.main.command;

import android.content.Context;
import com.mohen.edu.main.action.SubmitSysInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;

/* JADX INFO: loaded from: classes.dex */
public class SubmitSysInfoCommand extends MoHenCommand {
    private int commandInt = -16;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        FileUtil.saveSysLog(DateUtil.getCurrentDetailTime() + " receive commnad from teacher \n");
        SysInfo.saveSysInfo(context, MoHenApplication.moHenSelf.getTeacherId());
        new SubmitSysInfo(context).submit();
        return super.open(context);
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        return super.close(context);
    }
}
