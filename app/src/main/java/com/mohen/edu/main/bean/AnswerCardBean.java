package com.mohen.edu.main.bean;

/* JADX INFO: loaded from: classes.dex */
public class AnswerCardBean {
    public static final int _TYPE_OBJECTIVE = 0;
    public static final int _TYPE_SUBJECTIVE = 1;
    private String answer;
    private int id;
    private String path;
    private int score;
    private int type;

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getAnswer() {
        return this.answer;
    }

    public void setAnswer(String str) {
        this.answer = str;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String str) {
        this.path = str;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int i) {
        this.score = i;
    }
}
