package com.mohen.practice.entity;

/* JADX INFO: loaded from: classes2.dex */
public class CorrectEntity {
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

    public void setId(int id) {
        this.id = id;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int type) {
        this.type = type;
    }

    public String getAnswer() {
        return this.answer;
    }

    public void setAnswer(String answer) {
        this.answer = answer;
    }

    public String getPath() {
        return this.path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int score) {
        this.score = score;
    }
}
