package com.tianshaokai.jlatexmath.core;

import com.itextpdf.text.html.HtmlTags;

/* JADX INFO: loaded from: classes2.dex */
public class SmashedAtom extends Atom {

    /* JADX INFO: renamed from: at */
    private Atom f723at;

    /* JADX INFO: renamed from: d */
    private boolean f724d;

    /* JADX INFO: renamed from: h */
    private boolean f725h;

    public SmashedAtom(Atom at, String opt) {
        this.f725h = true;
        this.f724d = true;
        this.f723at = at;
        if ("t".equals(opt)) {
            this.f724d = false;
        } else if (HtmlTags.f216B.equals(opt)) {
            this.f725h = false;
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box boxCreateBox = this.f723at.createBox(env);
        if (this.f725h) {
            boxCreateBox.setHeight(0.0f);
        }
        if (this.f724d) {
            boxCreateBox.setDepth(0.0f);
        }
        return boxCreateBox;
    }
}
