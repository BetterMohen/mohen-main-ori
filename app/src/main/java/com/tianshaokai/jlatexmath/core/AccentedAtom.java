package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class AccentedAtom extends Atom {
    private boolean acc;
    private final SymbolAtom accent;
    protected Atom base;
    private boolean changeSize;
    protected Atom underbase;

    public AccentedAtom(Atom base, Atom accent) throws InvalidSymbolTypeException {
        this.acc = false;
        this.changeSize = true;
        this.underbase = null;
        this.base = base;
        if (base instanceof AccentedAtom) {
            this.underbase = ((AccentedAtom) base).underbase;
        } else {
            this.underbase = base;
        }
        if (!(accent instanceof SymbolAtom)) {
            throw new InvalidSymbolTypeException("Invalid accent");
        }
        this.accent = (SymbolAtom) accent;
        this.acc = true;
    }

    public AccentedAtom(Atom base, Atom accent, boolean changeSize) throws InvalidSymbolTypeException {
        this(base, accent);
        this.changeSize = changeSize;
    }

    public AccentedAtom(Atom base, String accentName) throws InvalidSymbolTypeException, SymbolNotFoundException {
        this.acc = false;
        this.changeSize = true;
        this.base = null;
        this.underbase = null;
        SymbolAtom symbolAtom = SymbolAtom.get(accentName);
        this.accent = symbolAtom;
        if (symbolAtom.type == 10) {
            this.base = base;
            if (base instanceof AccentedAtom) {
                this.underbase = ((AccentedAtom) base).underbase;
                return;
            } else {
                this.underbase = base;
                return;
            }
        }
        throw new InvalidSymbolTypeException("The symbol with the name '" + accentName + "' is not defined as an accent (type='acc') in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
    }

    public AccentedAtom(Atom base, TeXFormula acc) throws InvalidSymbolTypeException, InvalidTeXFormulaException {
        this.acc = false;
        this.changeSize = true;
        this.base = null;
        this.underbase = null;
        if (acc == null) {
            throw new InvalidTeXFormulaException("The accent TeXFormula can't be null!");
        }
        Atom atom = acc.root;
        if (atom instanceof SymbolAtom) {
            SymbolAtom symbolAtom = (SymbolAtom) atom;
            this.accent = symbolAtom;
            if (symbolAtom.type == 10) {
                this.base = base;
                return;
            }
            throw new InvalidSymbolTypeException("The accent TeXFormula represents a single symbol with the name '" + symbolAtom.getName() + "', but this symbol is not defined as an accent (type='acc') in '" + TeXSymbolParser.RESOURCE_NAME + "'!");
        }
        throw new InvalidTeXFormulaException("The accent TeXFormula does not represent a single symbol!");
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        TeXFont teXFont = env.getTeXFont();
        int style = env.getStyle();
        Atom atom = this.base;
        Box strutBox = atom == null ? new StrutBox(0.0f, 0.0f, 0.0f, 0.0f) : atom.createBox(env.crampStyle());
        float width = strutBox.getWidth();
        Atom atom2 = this.underbase;
        float skew = atom2 instanceof CharSymbol ? teXFont.getSkew(((CharSymbol) atom2).getCharFont(teXFont), style) : 0.0f;
        Char r6 = teXFont.getChar(this.accent.getName(), style);
        while (teXFont.hasNextLarger(r6)) {
            Char nextLarger = teXFont.getNextLarger(r6, style);
            if (nextLarger.getWidth() > width) {
                break;
            }
            r6 = nextLarger;
        }
        float fMin = -SpaceAtom.getFactor(5, env);
        if (!this.acc) {
            fMin = Math.min(strutBox.getHeight(), teXFont.getXHeight(style, r6.getFontCode()));
        }
        VerticalBox verticalBox = new VerticalBox();
        float italic = r6.getItalic();
        Box charBox = new CharBox(r6);
        if (this.acc) {
            SymbolAtom symbolAtom = this.accent;
            if (this.changeSize) {
                env = env.subStyle();
            }
            charBox = symbolAtom.createBox(env);
        }
        if (Math.abs(italic) > 1.0E-7f) {
            HorizontalBox horizontalBox = new HorizontalBox(new StrutBox(-italic, 0.0f, 0.0f, 0.0f));
            horizontalBox.add(charBox);
            charBox = horizontalBox;
        }
        float width2 = (width - charBox.getWidth()) / 2.0f;
        charBox.setShift(skew + (width2 > 0.0f ? width2 : 0.0f));
        if (width2 < 0.0f) {
            strutBox = new HorizontalBox(strutBox, charBox.getWidth(), 2);
        }
        verticalBox.add(charBox);
        verticalBox.add(new StrutBox(0.0f, this.changeSize ? -fMin : -strutBox.getHeight(), 0.0f, 0.0f));
        verticalBox.add(strutBox);
        float height = verticalBox.getHeight() + verticalBox.getDepth();
        float depth = strutBox.getDepth();
        verticalBox.setDepth(depth);
        verticalBox.setHeight(height - depth);
        if (width2 >= 0.0f) {
            return verticalBox;
        }
        HorizontalBox horizontalBox2 = new HorizontalBox(new StrutBox(width2, 0.0f, 0.0f, 0.0f));
        horizontalBox2.add(verticalBox);
        horizontalBox2.setWidth(width);
        return horizontalBox2;
    }
}
