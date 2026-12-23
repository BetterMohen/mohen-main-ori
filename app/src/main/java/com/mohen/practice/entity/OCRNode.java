package com.mohen.practice.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OCRNode implements Serializable {
    private static final long serialVersionUID = 10001;
    public ORect Rt = new ORect();
    public String Name = "";
    public List<OCRNode> Childs = new ArrayList();
    public int Type = 0;

    public Object clone() {
        return clone();
    }

    public String getName() {
        return this.Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public int getType() {
        return this.Type;
    }

    public void setType(int type) {
        this.Type = type;
    }

    public ORect getRt() {
        return this.Rt;
    }

    public void setRt(ORect rt) {
        this.Rt = rt;
    }

    public List<OCRNode> getChilds() {
        return this.Childs;
    }

    public void setChilds(List<OCRNode> childs) {
        this.Childs = childs;
    }

    public String toString() {
        return this.Name + " " + this.Rt.toString();
    }
}
