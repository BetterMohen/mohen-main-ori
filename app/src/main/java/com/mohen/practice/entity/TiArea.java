package com.mohen.practice.entity;

import android.graphics.Bitmap;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class TiArea implements Serializable {
    private static final long serialVersionUID = 10007;
    public Bitmap Bmp;
    public int _sort = 0;
    public int ID = 0;
    public int GID = 0;
    public int SID = 0;
    public int Type = 0;
    public ORect Rt = new ORect();
    public String Answer = "";
    public double SetScore = 2.0d;
    public int BackStyle = 1;
    public int AnsW = 0;
    public int AnsH = 0;
    public String Rtf = "";

    public int getSID() {
        return this.SID;
    }

    public String getAnswer() {
        return this.Answer;
    }

    public void setAnswer(String answer) {
        this.Answer = answer;
    }

    public int getID() {
        return this.ID;
    }

    public void setID(int iD) {
        this.ID = iD;
    }

    public int getAnsW() {
        return this.AnsW;
    }

    public void setAnsW(int ansW) {
        this.AnsW = ansW;
    }

    public int getAnsH() {
        return this.AnsH;
    }

    public void setAnsH(int ansH) {
        this.AnsH = ansH;
    }

    public int getBackStyle() {
        return this.BackStyle;
    }

    public void setBackStyle(int backStyle) {
        this.BackStyle = backStyle;
    }

    public ORect getRt() {
        return this.Rt;
    }

    public double getSetScore() {
        return this.SetScore;
    }

    public void setSetScore(double setScore) {
        this.SetScore = setScore;
    }

    public void setRt(ORect rt) {
        this.Rt = rt;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int type) {
        this.Type = type;
    }

    public void setSID(int sID) {
        this.SID = sID;
    }

    public int getGID() {
        return this.GID;
    }

    public void setGID(int gID) {
        this.GID = gID;
    }

    public int get_sort() {
        return this._sort;
    }

    public void set_sort(int _sort) {
        this._sort = _sort;
    }

    public String getRtf() {
        return this.Rtf;
    }

    public void setRtf(String rtf) {
        this.Rtf = rtf;
    }
}
