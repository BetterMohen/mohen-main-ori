package com.mohen.edu.main.command;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.CountDownTimer;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import com.mohen.edu.main.R;
import com.mohen.edu.main.action.ActionCollection;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.database.entity.User;
import com.mohen.edu.main.database.entity.UserAction;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import org.json.JSONObject;
import org.mozilla.thirdparty.com.google.android.exoplayer2.trackselection.AdaptiveTrackSelection;
import org.opencv.core.Core;

/* JADX INFO: loaded from: classes.dex */
public class QianDaCommand extends MoHenCommand implements View.OnClickListener {
    private Button btQianda;
    private String kid;
    private ActionCollection mCollection;
    private Context mContext;
    private View qiandaView;
    private String sid;
    private long startTime;
    private int commandInt = 26;
    private MyTimer timer = null;

    @Override // com.mohen.edu.main.command.MoHenCommand
    protected int getCommandInd() {
        return this.commandInt;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", DateUtil.getCurrentDetailTime());
            ContentValues contentValues = new ContentValues();
            contentValues.put("v1", (Integer) 1);
            contentValues.put("v2", Integer.valueOf(getSpendTime(System.currentTimeMillis())));
            contentValues.put("name", "抢答");
            contentValues.put("type", (Integer) 304);
            contentValues.put("kid", this.kid);
            contentValues.put("sid", this.sid);
            contentValues.put("cfg", jSONObject.toString());
            this.mContext.getContentResolver().insert(UserAction.CONTENT_URI, contentValues);
        } catch (Exception e) {
            e.printStackTrace();
        }
        MoHenApplication.sendQiangdaResult(this.mContext, getSpendTime(System.currentTimeMillis()));
        this.btQianda.setEnabled(false);
        this.btQianda.setFocusable(false);
        this.timer.start();
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean open(Context context) {
        double dRandom;
        double dRandom2;
        int i;
        if (super.open(context)) {
            this.mContext = context;
            this.mCollection = ActionCollection.getInstance();
            this.startTime = System.currentTimeMillis();
            if (this.qiandaView == null) {
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.qianda, (ViewGroup) null);
                this.qiandaView = viewInflate;
                this.btQianda = (Button) viewInflate.findViewById(R.id.qiangda);
                this.timer = new MyTimer(AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS, 1000L);
            }
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.btQianda.setBackgroundResource(R.drawable.qiangda_responder);
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                this.btQianda.setBackgroundResource(R.drawable.qiangda_responder_eyes);
            }
            int i2 = MoHenApplication.getWindowScreenSize()[0];
            int i3 = MoHenApplication.getWindowScreenSize()[1];
            if (i2 <= 1280) {
                dRandom = Math.random() * ((double) (i2 - 418));
                dRandom2 = Math.random();
                i = i3 + Core.OpenCLInitError;
            } else if (i2 <= 2000) {
                dRandom = Math.random() * ((double) (i2 - 627));
                dRandom2 = Math.random();
                i = i3 - 333;
            } else {
                dRandom = Math.random() * ((double) (i2 - 783));
                dRandom2 = Math.random();
                i = i3 - 416;
            }
            double d = dRandom2 * ((double) i);
            Logger.debug("qiangda x " + dRandom + " y " + d);
            float f = (float) dRandom;
            float f2 = (float) d;
            Logger.debug("qiangda float x " + f + " y " + f2);
            this.btQianda.setX(f);
            this.btQianda.setY(f2);
            this.btQianda.setOnClickListener(this);
            MoHenApplication.addViewToScreen(this.qiandaView);
        }
        return true;
    }

    private void initKnowledgeInfo() {
        Cursor cursorQuery = this.mContext.getContentResolver().query(Uri.parse(User.userContent), null, null, null, null);
        cursorQuery.moveToFirst();
        this.sid = cursorQuery.getString(cursorQuery.getColumnIndex("courseId"));
        this.kid = cursorQuery.getString(cursorQuery.getColumnIndex("knowledgeId"));
        if (cursorQuery.isClosed()) {
            return;
        }
        cursorQuery.close();
    }

    @Override // com.mohen.edu.main.command.MoHenCommand, com.mohen.edu.main.command.MoHenCommandInterface
    public boolean close(Context context) {
        if (!super.close(context)) {
            return true;
        }
        try {
            View view = this.qiandaView;
            if (view == null) {
                return true;
            }
            MoHenApplication.removeViewFromScreen(view);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return true;
        }
    }

    private class MyTimer extends CountDownTimer {
        @Override // android.os.CountDownTimer
        public void onTick(long j) {
        }

        public MyTimer(long j, long j2) {
            super(j, j2);
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            QianDaCommand.this.btQianda.setEnabled(true);
            QianDaCommand.this.btQianda.setFocusable(true);
        }
    }

    private int getSpendTime(long j) {
        int i = (int) (j - this.startTime);
        if (i < 0) {
            return 0;
        }
        return i;
    }
}
