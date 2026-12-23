package com.mohen.edu.main.command;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.alibaba.fastjson.JSONObject;
import com.mohen.edu.main.ClassGroupActivity;
import com.mohen.edu.main.action.SubmitSysInfo;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.IntentUtil;

/* JADX INFO: loaded from: classes.dex */
public class TeacherSendCommand extends MoHenCommand {
    private int commandInt = 50;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    public boolean open(Context context, String str) {
        Log.d("johnson", "TeacherSendCommand " + str);
        FileUtil.saveSysLog(DateUtil.getCurrentDetailTime() + " receive commnad from teacher \n");
        SysInfo.saveSysInfo(context, MoHenApplication.moHenSelf.getTeacherId());
        new SubmitSysInfo(context).submit();
        try {
            JSONObject object = JSONObject.parseObject(str);
            String string = object.getString("type");
            String string2 = object.getString("gid");
            String string3 = object.getString(ClassGroupActivity.KEY_EVENT_ID);
            Log.d("johnson", "type is " + string + ", gid is " + string2 + ", eventId is " + string3);
            if (IntentUtil.isActivityTop(context, "com.mohen.edu.main.ClassGroupActivity")) {
                Log.d("johnson", "ClassGroup is top");
                Intent intent = new Intent(ClassGroupActivity.BROADCAST_RECEIVE_COMMAND);
                intent.putExtra("gid", string2);
                intent.putExtra(ClassGroupActivity.KEY_EVENT_ID, string3);
                intent.putExtra("type", string);
                context.sendBroadcast(intent);
            } else {
                Log.d("johnson", "ClassGroup is not top");
                if (Configure.nowLauncherType == 2) {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("type", (Object) string);
                    jSONObject.put("gid", (Object) string2);
                    jSONObject.put(ClassGroupActivity.KEY_EVENT_ID, (Object) string3);
                    MoHenApplication.moHenSelf.getViewPageActivity().callOpenClassGroupWithMsg(object);
                } else if (Configure.nowLauncherType == 3) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("type", (Object) string);
                    jSONObject2.put("gid", (Object) string2);
                    jSONObject2.put(ClassGroupActivity.KEY_EVENT_ID, (Object) string3);
                    MoHenApplication.moHenSelf.getDynamicLauncherActivity().callOpenClassGroupWithMsg(object);
                }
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
