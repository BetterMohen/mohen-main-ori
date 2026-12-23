package com.mohen.edu.main.phone;

/* JADX INFO: loaded from: classes.dex */
public class PhoneItem {
    private String name;
    private String number;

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

    public String toString() {
        return "PhoneItem{name='" + this.name + "', number='" + this.number + "'}";
    }
}
