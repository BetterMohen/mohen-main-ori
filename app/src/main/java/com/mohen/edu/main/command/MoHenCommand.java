package com.mohen.edu.main.command;

import android.content.Context;
import android.util.Log;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.util.StringUtil;

/* JADX INFO: loaded from: classes.dex */
public class MoHenCommand implements MoHenCommandInterface {
    private int commandInd = 0;
    private State state = State.CLOSE;

    public enum State {
        OPEN,
        CLOSE
    }

    protected int getCommandInd() {
        return this.commandInd;
    }

    public void setState(State state) {
        this.state = state;
    }

    public State getState() {
        return this.state;
    }

    @Override // com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        if (this.state == State.OPEN) {
            restart(context);
            return false;
        }
        if (this.state == State.OPEN) {
            return false;
        }
        this.state = State.OPEN;
        return true;
    }

    @Override // com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context, UserInfo userInfo) {
        if (this.state == State.OPEN) {
            restart(context);
            return false;
        }
        this.state = State.OPEN;
        return true;
    }

    @Override // com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        if (this.state == State.CLOSE) {
            return false;
        }
        this.state = State.CLOSE;
        return true;
    }

    protected void restart(Context context) {
        close(context);
    }

    protected void log(String str) {
        if (StringUtil.isNull(str)) {
            return;
        }
        Log.i(getClass().getSimpleName(), str);
    }
}
