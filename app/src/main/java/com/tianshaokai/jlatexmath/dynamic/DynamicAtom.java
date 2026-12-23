package com.tianshaokai.jlatexmath.dynamic;

import com.itextpdf.text.html.HtmlTags;
import com.tianshaokai.jlatexmath.core.Atom;
import com.tianshaokai.jlatexmath.core.Box;
import com.tianshaokai.jlatexmath.core.EmptyAtom;
import com.tianshaokai.jlatexmath.core.StrutBox;
import com.tianshaokai.jlatexmath.core.TeXEnvironment;
import com.tianshaokai.jlatexmath.core.TeXFormula;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicAtom extends Atom {
    private static ExternalConverterFactory ecFactory;
    private ExternalConverter converter;
    private String externalCode;
    private TeXFormula formula = new TeXFormula();
    private boolean insert;
    private boolean refreshed;

    public DynamicAtom(String externalCode, String option) {
        this.externalCode = externalCode;
        ExternalConverterFactory externalConverterFactory = ecFactory;
        if (externalConverterFactory != null) {
            this.converter = externalConverterFactory.getExternalConverter();
        }
        if (option == null || !option.equals(HtmlTags.f226I)) {
            return;
        }
        this.insert = true;
    }

    public static boolean hasAnExternalConverterFactory() {
        return ecFactory != null;
    }

    public static void setExternalConverterFactory(ExternalConverterFactory factory) {
        ecFactory = factory;
    }

    public boolean getInsertMode() {
        return this.insert;
    }

    public Atom getAtom() {
        if (!this.refreshed) {
            this.formula.setLaTeX(this.converter.getLaTeXString(this.externalCode));
            this.refreshed = true;
        }
        if (this.formula.root == null) {
            return new EmptyAtom();
        }
        return this.formula.root;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        ExternalConverter externalConverter = this.converter;
        if (externalConverter != null) {
            if (this.refreshed) {
                this.refreshed = false;
            } else {
                this.formula.setLaTeX(externalConverter.getLaTeXString(this.externalCode));
            }
            if (this.formula.root != null) {
                return this.formula.root.createBox(env);
            }
        }
        return new StrutBox(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
