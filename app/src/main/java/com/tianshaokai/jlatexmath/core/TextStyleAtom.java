package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class TextStyleAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f731at;
    private String style;

    public TextStyleAtom(Atom at, String style) {
        this.style = style;
        this.f731at = at;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        String textStyle = env.getTextStyle();
        env.setTextStyle(this.style);
        Box boxCreateBox = this.f731at.createBox(env);
        env.setTextStyle(textStyle);
        return boxCreateBox;
    }
}
