package com.mohen.edu.main.database.entity;

/* JADX INFO: loaded from: classes.dex */
public class AnswerData {
    public static final int _TYPE_OBJ = 0;
    public static final int _TYPE_SUB = 1;
    private String answer;
    private String answerFromTeacher;
    private int height;
    private int id;
    private int right;
    private int score;
    private int type;
    private int width;
    private int x;
    private int y;

    public AnswerData() {
    }

    public AnswerData(int i, int i2, int i3, int i4, int i5, int i6, String str, int i7, String str2, int i8) {
        this.id = i;
        this.x = i2;
        this.y = i3;
        this.width = i4;
        this.height = i5;
        this.type = i6;
        this.answer = str;
        this.right = i7;
        this.answerFromTeacher = str2;
        this.score = i8;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int i) {
        this.id = i;
    }

    public int getX() {
        return this.x;
    }

    public void setX(int i) {
        this.x = i;
    }

    public int getY() {
        return this.y;
    }

    public void setY(int i) {
        this.y = i;
    }

    public int getWidth() {
        return this.width;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public int getHeight() {
        return this.height;
    }

    public void setHeight(int i) {
        this.height = i;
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

    public int getRight() {
        return this.right;
    }

    public void setRight(int i) {
        this.right = i;
    }

    public String getAnswerFromTeacher() {
        return this.answerFromTeacher;
    }

    public void setAnswerFromTeacher(String str) {
        this.answerFromTeacher = str;
    }

    public int getScore() {
        return this.score;
    }

    public void setScore(int i) {
        this.score = i;
    }
}
