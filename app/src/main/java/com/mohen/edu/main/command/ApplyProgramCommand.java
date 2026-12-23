package com.mohen.edu.main.command;

import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public class ApplyProgramCommand extends MoHenCommand {
    public static final int _SOFTWARE_IS_APPLY = 1;
    public static final int _SOFTWARE_IS_NOT_APPLY = 0;
    private int commandInt = 100;
    private Context mContext;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    public boolean open(Context context, int i) {
        this.mContext = context;
        return super.open(context);
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        return super.close(context);
    }
}
