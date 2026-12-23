package com.mohen.practice.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OTiRectInfo implements Serializable {
    private static final long serialVersionUID = 10006;
    public ORect rt = new ORect();
    public List<OCRNode> nodelist = new ArrayList();
    public List<TiArea> tilist = new ArrayList();
    public int PageID = 0;

    public int getPageID() {
        return this.PageID;
    }

    public void setPageID(int pageID) {
        this.PageID = pageID;
    }
}
