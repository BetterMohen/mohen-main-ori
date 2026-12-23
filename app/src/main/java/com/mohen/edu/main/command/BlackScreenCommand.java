package com.mohen.edu.main.command;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.SuspendWindowService;
import com.mohen.edu.main.util.HangUtils;
import com.mohen.edu.main.util.StatusBarUtil;

/* JADX INFO: loaded from: classes.dex */
public class BlackScreenCommand extends StateCommand {
    private View blackView;
    private int commandInt = 8;
    private Context mContext;
    private DbManager mManager;
    private UserInfo userInfo;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        Log.d("johnson", "BlackScreen open");
        if (super.open(context)) {
            this.mContext = context;
            this.mManager = DbManager.getInstance(context);
            this.userInfo = ((BaseActivity) this.mContext).getMyInfo();
            lock();
            StatusBarUtil.disableStatusBar(this.mContext);
            this.mContext.sendBroadcast(new Intent(SuspendWindowService.BROADCAST_OPEN_BLACK_SCREEN));
            DbManager dbManager = this.mManager;
            if (dbManager != null) {
                dbManager.updateUserBlackStatus(this.mContext, this.userInfo.getUserKey(), 1);
            }
        }
        return true;
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        if (!super.close(context)) {
            return true;
        }
        unLock();
        StatusBarUtil.enableStatusBar(this.mContext);
        this.mContext.sendBroadcast(new Intent(SuspendWindowService.BROADCAST_CLOSE_BLACK_SCREEN));
        DbManager dbManager = this.mManager;
        if (dbManager == null) {
            return true;
        }
        dbManager.updateUserBlackStatus(this.mContext, this.userInfo.getUserKey(), 0);
        return true;
    }

    private void lock() {
        addViewToScreen(this.mContext);
        if (MoHenApplication.moHenSelf.isControlHand()) {
            HangUtils.hideHome(this.mContext, PdfBoolean.TRUE);
            HangUtils.hideBack(this.mContext, PdfBoolean.TRUE);
            HangUtils.hideMenu(this.mContext, PdfBoolean.TRUE);
        }
    }

    private void addViewToScreen(Context context) {
        if (this.blackView == null) {
            this.blackView = LayoutInflater.from(this.mContext).inflate(R.layout.blackscreen, (ViewGroup) null);
        }
        MoHenApplication.addViewToScreen(this.blackView);
    }

    private void removeFromScreen(Context context) {
        MoHenApplication.removeViewFromScreen(this.blackView);
    }

    private void unLock() {
        removeFromScreen(this.mContext);
        if (MoHenApplication.moHenSelf.isControlHand()) {
            HangUtils.hideHome(this.mContext, PdfBoolean.FALSE);
            HangUtils.hideBack(this.mContext, PdfBoolean.FALSE);
            HangUtils.hideMenu(this.mContext, PdfBoolean.FALSE);
        }
    }
}
