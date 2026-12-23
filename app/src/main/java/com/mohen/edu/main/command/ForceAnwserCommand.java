package com.mohen.edu.main.command;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes.dex */
public class ForceAnwserCommand extends MoHenCommand {
    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        context.sendBroadcast(new Intent("force commit answer to teacher"));
        return super.open(context);
    }

    public boolean open(Context context, String str) {
        Intent intent = new Intent("force commit answer to teacher");
        intent.putExtra("id", str);
        context.sendBroadcast(intent);
        return super.open(context);
    }
}
