package com.mohen.practice.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class PaperCorrectRectUnit implements Serializable {
    private static final long serialVersionUID = 10002;
    private String answer;
    private byte[] correctLocus;
    private String fid;
    private int height;
    private String hint;
    private int id;
    private int marginLeft;
    private int marginTop;
    private String md5;
    private int rectId;
    private String rightAnswer;
    private double score;
    private double setScore;
    private int sid;
    private boolean single;
    private int type;
    private int width;

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRectId() {
        return this.rectId;
    }

    public void setRectId(int rectId) {
        this.rectId = rectId;
    }

    public String getAnswer() {
        return this.answer;
    }

    public double getScore() {
        return this.score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getSetScore() {
        return this.setScore;
    }

    public void setSetScore(double setScore) {
        this.setScore = setScore;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getRightAnswer() {
        return this.rightAnswer;
    }

    public void setRightAnswer(String rightAnswer) {
        this.rightAnswer = rightAnswer;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public int getMarginLeft() {
        return this.marginLeft;
    }

    public void setMarginLeft(int marginLeft) {
        this.marginLeft = marginLeft;
    }

    public int getMarginTop() {
        return this.marginTop;
    }

    public void setMarginTop(int marginTop) {
        this.marginTop = marginTop;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public byte[] getCorrectLocus() {
        return this.correctLocus;
    }

    public void setCorrectLocus(byte[] correctLocus) {
        this.correctLocus = correctLocus;
    }

    public String getFid() {
        return this.fid;
    }

    public void setFid(String fid) {
        this.fid = fid;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public int getSid() {
        return this.sid;
    }

    public void setSid(int sid) {
        this.sid = sid;
    }

    public boolean isSingle() {
        return this.single;
    }

    public void setSingle(boolean single) {
        this.single = single;
    }

    public String getHint() {
        return this.hint;
    }

    public void setHint(String hint) {
        this.hint = hint;
    }
}
