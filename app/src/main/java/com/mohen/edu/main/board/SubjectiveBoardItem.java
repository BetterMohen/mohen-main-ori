package com.mohen.edu.main.board;

/* JADX INFO: loaded from: classes.dex */
public class SubjectiveBoardItem extends SuperBoardItem {
    public static final int DEFAULT_HEIGHT = 465;
    public static final int DEFAULT_THRUMB_HEIGHT = 200;
    public static final int DEFAULT_THRUMB_WIDTH = 270;
    public static final int DEFAULT_WIDTH = 640;
    private String answer;
    private String cardInfo;
    private int getScore;
    private int height;
    private boolean isAllowEdit;
    private boolean isAuto;
    private boolean isExpand;
    private boolean showTeacherAnswer;
    private String thrumbPath;
    private int width;

    public SubjectiveBoardItem(boolean z, String str, int i, String str2, int i2, boolean z2, boolean z3, boolean z4, String str3) {
        setType(1);
        setOrder(i);
        this.isAuto = z;
        this.cardInfo = str;
        this.thrumbPath = str2;
        this.getScore = i2;
        this.isAllowEdit = z2;
        this.isExpand = z3;
        this.showTeacherAnswer = z4;
        this.answer = str3;
    }

    public void setSubjectiveSize(int i, int i2) {
        this.width = i;
        this.height = i2;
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

    public String getThrumbPath() {
        return this.thrumbPath;
    }

    public void setThrumbPath(String str) {
        this.thrumbPath = str;
    }

    public int getGetScore() {
        return this.getScore;
    }

    public void setGetScore(int i) {
        this.getScore = i;
    }

    public boolean isAllowEdit() {
        return this.isAllowEdit;
    }

    public void setAllowEdit(boolean z) {
        this.isAllowEdit = z;
    }

    public int getWidth() {
        return this.width;
    }

    public int getHeight() {
        return this.height;
    }

    public boolean isExpand() {
        return this.isExpand;
    }

    public void setExpand(boolean z) {
        this.isExpand = z;
    }

    public boolean isShowTeacherAnswer() {
        return this.showTeacherAnswer;
    }

    public void setShowTeacherAnswer(boolean z) {
        this.showTeacherAnswer = z;
    }

    public String getAnswer() {
        return this.answer;
    }

    public void setAnswer(String str) {
        this.answer = str;
    }
}
