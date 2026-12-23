package com.mohen.practice.listener;

import android.view.View;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.common.AnswerRectClickAuth;
import com.mohen.practice.entity.PrintTiRectUnit;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerRectClickListener implements View.OnClickListener {
    private byte[] buffer;
    private PracticeMainActivity mInstance;
    private PrintTiRectUnit mRectUnit;
    private String practiceInfo;
    private int practiceStatus;
    private int tiId;

    public AnswerRectClickListener(int tiId, PrintTiRectUnit mRectUnit, int practiceStatus, byte[] buffer, String practiceInfo, PracticeMainActivity mInstance) {
        this.tiId = tiId;
        this.mRectUnit = mRectUnit;
        this.practiceStatus = practiceStatus;
        this.practiceInfo = practiceInfo;
        this.buffer = buffer;
        this.mInstance = mInstance;
        init(buffer, practiceInfo);
    }

    private void init(byte[] buffer, String practiceInfo) {
        int width = this.mRectUnit.getWidth() + 72;
        int height = this.mRectUnit.getHeight() + 126;
        if (width < 675) {
            width = 675;
        } else if (width > 1920) {
            width = 1920;
        }
        if (height < 212) {
            height = 212;
        } else if (height > 1200) {
            height = 1200;
        }
        this.mRectUnit.setShowWidth(width);
        this.mRectUnit.setShowHeight(height);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View arg0) {
        open();
    }

    public void open() {
        if (AnswerRectClickAuth.isOpenStatus()) {
            return;
        }
        AnswerRectClickAuth.mInputView.setInfo(this.tiId, this.mRectUnit, this.practiceStatus, this.practiceInfo);
        if (this.mRectUnit.getAnswerType() == 1) {
            if (this.practiceStatus == 2) {
                AnswerRectClickAuth.mInputView.setCorrectLocus(this.buffer);
            }
        } else {
            this.mRectUnit.getAnswerType();
        }
        AnswerRectClickAuth.mInputView.updatePenEraserStatus();
        AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
        AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
        AnswerRectClickAuth.addOrUpdate();
        AnswerRectClickAuth.mInputView.open(this.mRectUnit.getAnswerType());
        this.mInstance.setFocus(this.mRectUnit);
    }
}
