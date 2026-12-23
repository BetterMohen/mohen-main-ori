package com.mohen.edu.main.command;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.util.Log;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.util.IntentUtil;

/* JADX INFO: loaded from: classes.dex */
public class JumpCommand extends StateCommand {
    public static final String[] packageNames = {"com.mohen.edu.main", "com.mohen.edu.store", "com.mohen.edu.apps2", "com.mohen.edu.videoplayer", "com.mohen.thinkmap", "com.eebbk.camera"};
    private int commandInt = 64;
    private Context mContext;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        this.mContext = context;
        Log.d("johnson", "JumpCommand will show button to switch bubugao");
        this.mContext.sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_SHOW_SWITCH_BUBUGAO));
        return super.open(context);
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(final Context context) {
        Log.d("johnson", "JumpCommand will close button to switch bubugao " + Log.getStackTraceString(new Throwable()));
        context.sendBroadcast(new Intent(Configure.BroadcastKey.BROADCAST_CLOSE_SWITCH_BUBUGAO));
        new Handler().postDelayed(new Runnable() { // from class: com.mohen.edu.main.command.JumpCommand.1
            @Override // java.lang.Runnable
            public void run() {
                if (IntentUtil.isPackageOnTop(context, JumpCommand.packageNames)) {
                    return;
                }
                Context context2 = context;
                IntentUtil.forceStopPackage(context2, IntentUtil.getTopPackageName(context2));
                Intent intent = new Intent();
                intent.setPackage("com.mohen.edu.main");
                intent.setAction("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.HOME");
                intent.addFlags(268435456);
                context.startActivity(intent);
            }
        }, 1000L);
        return super.close(context);
    }
}
