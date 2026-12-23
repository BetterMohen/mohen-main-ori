package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class CumulativeScriptsAtom extends Atom {
    private Atom base;
    private RowAtom sub;
    private RowAtom sup;

    public CumulativeScriptsAtom(Atom base, Atom sub, Atom sup) {
        if (base instanceof CumulativeScriptsAtom) {
            CumulativeScriptsAtom cumulativeScriptsAtom = (CumulativeScriptsAtom) base;
            this.base = cumulativeScriptsAtom.base;
            cumulativeScriptsAtom.sup.add(sup);
            cumulativeScriptsAtom.sub.add(sub);
            this.sup = cumulativeScriptsAtom.sup;
            this.sub = cumulativeScriptsAtom.sub;
            return;
        }
        if (base == null) {
            this.base = new PhantomAtom(new CharAtom('M', "mathnormal"), false, true, true);
        } else {
            this.base = base;
        }
        this.sup = new RowAtom(sup);
        this.sub = new RowAtom(sub);
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        return new ScriptsAtom(this.base, this.sub, this.sup).createBox(env);
    }
}
