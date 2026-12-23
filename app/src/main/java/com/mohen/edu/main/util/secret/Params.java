package com.mohen.edu.main.util.secret;

import com.google.gson.JsonElement;

/* JADX INFO: loaded from: classes2.dex */
public class Params {
    public JsonElement arg;
    public String function;

    public Params(String str, JsonElement jsonElement) {
        this.function = str;
        this.arg = jsonElement;
    }
}
