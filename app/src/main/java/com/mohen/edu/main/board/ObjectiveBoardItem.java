package com.mohen.edu.main.board;

import android.content.Context;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes.dex */
public class ObjectiveBoardItem extends SuperBoardItem {
    public static final int _IS_ALL = 0;
    public static final int _IS_CHOICE_MUTILE = 2;
    public static final int _IS_CHOICE_SINGLE = 1;
    public static final int _IS_JUDGE = 3;
    private String answer;
    private String cardInfo;
    private boolean isAllowEdit;
    private boolean isAuto;
    private Context mContext;
    private String rightAnswer;
    private int type;

    public ObjectiveBoardItem(Context context, boolean z, String str, int i, String str2, String str3, int i2, boolean z2) {
        setType(0);
        setOrder(i);
        this.mContext = context;
        this.isAuto = z;
        this.cardInfo = str;
        this.answer = str2;
        this.rightAnswer = str3;
        this.type = i2;
        this.isAllowEdit = z2;
    }

    public boolean isAuto() {
        return this.isAuto;
    }

    public void setAuto(boolean z) {
        this.isAuto = z;
    }

    public String getCardInfo() {
        return this.cardInfo;
    }

    public void setCardInfo(String str) {
        this.cardInfo = str;
    }

    public String getAnswer() {
        return this.answer;
    }

    public void setAnswer(String str) {
        this.answer = str;
    }

    public String getRightAnswer() {
        return this.rightAnswer;
    }

    public void setRightAnswer(String str) {
        this.rightAnswer = str;
    }

    @Override // com.mohen.edu.main.board.SuperBoardItem
    public int getType() {
        return this.type;
    }

    @Override // com.mohen.edu.main.board.SuperBoardItem
    public void setType(int i) {
        this.type = i;
    }

    public boolean isAllowEdit() {
        return this.isAllowEdit;
    }

    public void setAllowEdit(boolean z) {
        this.isAllowEdit = z;
    }

    public boolean isJudgePractice() {
        return this.answer.contains(this.mContext.getString(R.string.judge_yes)) || this.answer.contains(this.mContext.getString(R.string.judge_no));
    }
}
