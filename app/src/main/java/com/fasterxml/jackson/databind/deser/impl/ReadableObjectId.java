package com.fasterxml.jackson.databind.deser.impl;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class ReadableObjectId {

    /* JADX INFO: renamed from: id */
    public final Object f67id;
    public Object item;

    public ReadableObjectId(Object obj) {
        this.f67id = obj;
    }

    public void bindItem(Object obj) throws IOException {
        if (this.item != null) {
            throw new IllegalStateException("Already had POJO for id (" + this.f67id.getClass().getName() + ") [" + this.f67id + LatexConstant.Bracket_Right);
        }
        this.item = obj;
    }
}
