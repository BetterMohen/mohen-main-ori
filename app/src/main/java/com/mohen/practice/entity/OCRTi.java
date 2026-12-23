package com.mohen.practice.entity;

import android.graphics.Bitmap;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OCRTi implements Serializable {
    private static final long serialVersionUID = 10004;
    public int ID = 0;
    public List<OTiRectInfo> Rtlist = new ArrayList();
    public List<TiArea> TiAreaList = new ArrayList();
    public List<NameObj> Tags = new ArrayList();
    public String Txt = "";
    public List<String> Taglist = new ArrayList();
    public int GroupID = 1;
    public double Score = 0.0d;
    public double GroupScore = 0.0d;
    public List<AttachArea> AttachList = new ArrayList();
    public int Width = 0;
    public int Height = 0;
    public Bitmap Bmp = null;

    public void fixTiArea() {
        double height = 0.0d;
        for (int i = 0; i < this.Rtlist.size(); i++) {
            for (int i2 = 0; i2 < this.Rtlist.get(i).tilist.size(); i2++) {
                TiArea tiArea = this.Rtlist.get(i).tilist.get(i2);
                tiArea.Rt = new ORect(tiArea.Rt.getX() - this.Rtlist.get(i).rt.getX(), (int) (((double) (tiArea.Rt.getY() - this.Rtlist.get(i).rt.getY())) + height), tiArea.Rt.Width, tiArea.Rt.Height);
            }
            height += (double) this.Rtlist.get(i).rt.getHeight();
        }
    }

    public int getGroupID() {
        return this.GroupID;
    }

    public void setGroupID(int groupID) {
        this.GroupID = groupID;
    }

    public int getID() {
        return this.ID;
    }

    public void setID(int iD) {
        this.ID = iD;
    }

    public double getGroupScore() {
        return this.GroupScore;
    }

    public void setGroupScore(double groupScore) {
        this.GroupScore = groupScore;
    }

    public double getScore() {
        return this.Score;
    }

    public void setScore(double score) {
        this.Score = score;
    }

    public String getTxt() {
        return this.Txt;
    }

    public void setTxt(String txt) {
        this.Txt = txt;
    }

    public List<OTiRectInfo> getRtlist() {
        return this.Rtlist;
    }

    public void setRtlist(List<OTiRectInfo> rtlist) {
        this.Rtlist = rtlist;
    }

    public List<String> getTaglist() {
        return this.Taglist;
    }

    public void setTaglist(List<String> taglist) {
        this.Taglist = taglist;
    }

    public List<TiArea> getTiAreaList() {
        return this.TiAreaList;
    }

    public void setTiAreaList(List<TiArea> tiAreaList) {
        this.TiAreaList = tiAreaList;
    }

    public List<NameObj> getTags() {
        return this.Tags;
    }

    public void setTags(List<NameObj> tags) {
        this.Tags = tags;
    }

    public List<AttachArea> getAttachList() {
        return this.AttachList;
    }

    public void setAttachList(List<AttachArea> attachList) {
        this.AttachList = attachList;
    }

    public int getWidth() {
        return this.Width;
    }

    public void setWidth(int width) {
        this.Width = width;
    }

    public int getHeight() {
        return this.Height;
    }

    public void setHeight(int height) {
        this.Height = height;
    }
}
