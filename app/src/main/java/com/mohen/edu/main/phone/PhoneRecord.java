package com.mohen.edu.main.phone;

/* JADX INFO: loaded from: classes.dex */
public class PhoneRecord {
    public static final int TYPE_PHONE_IN = 0;
    public static final int TYPE_PHONE_MISS = 2;
    public static final int TYPE_PHONE_OUT = 1;
    private String name;
    private String number;
    private String spend;
    private String time;
    private int type;

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getNumber() {
        return this.number;
    }

    public void setNumber(String str) {
        this.number = str;
    }

    public String getSpend() {
        return this.spend;
    }

    public void setSpend(String str) {
        this.spend = str;
    }

    public String getTime() {
        return this.time;
    }

    public void setTime(String str) {
        this.time = str;
    }

    public String toString() {
        return "PhoneRecord{type=" + this.type + ", name='" + this.name + "', number='" + this.number + "', spend='" + this.spend + "', time='" + this.time + "'}";
    }
}
