package com.mohen.edu.main.command;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import com.mohen.edu.main.vote.VoteMainActivity;

/* JADX INFO: loaded from: classes.dex */
public class VoteCommand extends StateCommand {
    private int commandInt = 120;
    private Context mContext;
    private String voteId;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        this.mContext = context;
        Log.d("johnson", "VoteCommand will open vote main");
        Intent intent = new Intent(this.mContext, (Class<?>) VoteMainActivity.class);
        intent.putExtra("key", false);
        intent.putExtra("id", this.voteId);
        this.mContext.startActivity(intent);
        return super.open(context);
    }

    public void setVoteId(String str) {
        this.voteId = str;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        return super.close(context);
    }
}
