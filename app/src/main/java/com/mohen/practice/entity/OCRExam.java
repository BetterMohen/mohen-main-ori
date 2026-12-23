package com.mohen.practice.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OCRExam implements Serializable {
    private static final long serialVersionUID = 10000;
    public String Cfg;
    public long CreateTick;
    public int Mode;
    public String Name;
    public String UUID;
    public OCRUser User;
    public String md5;
    public List<OCRPage> Pages = new ArrayList();
    public String ID = "";
    public List<OCRTi> Tilist = new ArrayList();
    public boolean IsGroupMode = false;
    public double Score = 0.0d;
    public boolean IsTiSPID = false;

    public int getPageTiStartID(OCRPage page) {
        OCRPage next;
        Iterator<OCRPage> it = this.Pages.iterator();
        int i = 0;
        while (it.hasNext() && (next = it.next()) != page) {
            for (OCRNode oCRNode : next.OcrSplitResult) {
                if (oCRNode.getType() == 1) {
                    try {
                        i = Integer.parseInt(oCRNode.Name);
                    } catch (Exception unused) {
                    }
                }
            }
        }
        return i;
    }

    public double getScore() {
        return this.Score;
    }

    public void setScore(double score) {
        this.Score = score;
    }

    public boolean isIsGroupMode() {
        return this.IsGroupMode;
    }

    public void setIsGroupMode(boolean isGroupMode) {
        this.IsGroupMode = isGroupMode;
    }

    public boolean isIsTiSPID() {
        return this.IsTiSPID;
    }

    public void setIsTiSPID(boolean isTiSPID) {
        this.IsTiSPID = isTiSPID;
    }

    public String getID() {
        return this.ID;
    }

    public void setID(String iD) {
        this.ID = iD;
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public List<OCRPage> getPages() {
        return this.Pages;
    }

    public void setPages(List<OCRPage> pages) {
        this.Pages = pages;
    }

    public List<OCRTi> getTilist() {
        return this.Tilist;
    }

    public void setTilist(List<OCRTi> tilist) {
        this.Tilist = tilist;
    }

    public String getUUID() {
        return this.UUID;
    }

    public void setUUID(String uUID) {
        this.UUID = uUID;
    }

    public String getMd5() {
        return this.md5;
    }

    public void setMd5(String md5) {
        this.md5 = md5;
    }

    public OCRUser getUser() {
        return this.User;
    }

    public void setUser(OCRUser user) {
        this.User = user;
    }

    public String getCfg() {
        return this.Cfg;
    }

    public void setCfg(String cfg) {
        this.Cfg = cfg;
    }

    public long getCreateTick() {
        return this.CreateTick;
    }

    public void setCreateTick(long createTick) {
        this.CreateTick = createTick;
    }

    public int getMode() {
        return this.Mode;
    }

    public void setMode(int mode) {
        this.Mode = mode;
    }
}
