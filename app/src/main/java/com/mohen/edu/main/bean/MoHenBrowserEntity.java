package com.mohen.edu.main.bean;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class MoHenBrowserEntity {
    private List<String> clsIds;
    private String name;
    private int order;
    private String url;

    public int getOrder() {
        return this.order;
    }

    public void setOrder(int i) {
        this.order = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getUrl() {
        return this.url;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public List<String> getClsIds() {
        return this.clsIds;
    }

    public void setClsIds(List<String> list) {
        this.clsIds = list;
    }
}
