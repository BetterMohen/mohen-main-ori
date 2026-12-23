package com.mohen.edu.main.cal;

import java.util.Calendar;

/* JADX INFO: loaded from: classes.dex */
public class CardGridItem {
    private Object data;
    private Calendar date;
    private Integer dayOfMonth;
    private boolean enabled = true;

    public CardGridItem(Integer num) {
        setDayOfMonth(num);
    }

    public Integer getDayOfMonth() {
        return this.dayOfMonth;
    }

    public CardGridItem setDayOfMonth(Integer num) {
        this.dayOfMonth = num;
        return this;
    }

    public Object getData() {
        return this.data;
    }

    public CardGridItem setData(Object obj) {
        this.data = obj;
        return this;
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public CardGridItem setEnabled(boolean z) {
        this.enabled = z;
        return this;
    }

    public Calendar getDate() {
        return this.date;
    }

    public CardGridItem setDate(Calendar calendar) {
        this.date = calendar;
        return this;
    }
}
