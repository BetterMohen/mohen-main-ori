package com.tianshaokai.jlatexmath.core;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.BitSet;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SymbolAtom extends CharSymbol {
    public static Map<String, SymbolAtom> symbols;
    private static BitSet validSymbolTypes;
    private final boolean delimiter;
    private final String name;
    private char unicode;

    static {
        try {
            symbols = new TeXSymbolParser().readSymbols();
        } catch (ResourceParseException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
        BitSet bitSet = new BitSet(16);
        validSymbolTypes = bitSet;
        bitSet.set(0);
        validSymbolTypes.set(1);
        validSymbolTypes.set(2);
        validSymbolTypes.set(3);
        validSymbolTypes.set(4);
        validSymbolTypes.set(5);
        validSymbolTypes.set(6);
        validSymbolTypes.set(10);
    }

    public SymbolAtom(SymbolAtom s, int type) throws InvalidSymbolTypeException {
        if (!validSymbolTypes.get(type)) {
            throw new InvalidSymbolTypeException("The symbol type was not valid! Use one of the symbol type constants from the class 'TeXConstants'.");
        }
        this.name = s.name;
        this.type = type;
        if (type == 1) {
            this.type_limits = 0;
        }
        this.delimiter = s.delimiter;
    }

    public SymbolAtom(String name, int type, boolean del) {
        this.name = name;
        this.type = type;
        if (type == 1) {
            this.type_limits = 0;
        }
        this.delimiter = del;
    }

    public SymbolAtom setUnicode(char c) {
        this.unicode = c;
        return this;
    }

    public char getUnicode() {
        return this.unicode;
    }

    public static void addSymbolAtom(String file) {
        try {
            addSymbolAtom(new FileInputStream(file), file);
        } catch (FileNotFoundException e) {
            throw new ResourceParseException(file, e);
        }
    }

    public static void addSymbolAtom(InputStream in, String name) {
        symbols.putAll(new TeXSymbolParser(in, name).readSymbols());
    }

    public static void addSymbolAtom(SymbolAtom sym) {
        symbols.put(sym.name, sym);
    }

    public static SymbolAtom get(String name) throws SymbolNotFoundException {
        SymbolAtom symbolAtom = symbols.get(name);
        if (symbolAtom == null) {
            throw new SymbolNotFoundException(name);
        }
        return symbolAtom;
    }

    public boolean isDelimiter() {
        return this.delimiter;
    }

    public String getName() {
        return this.name;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        char c;
        TeXFont teXFont = env.getTeXFont();
        int style = env.getStyle();
        Char nextLarger = teXFont.getChar(this.name, style);
        Box charBox = new CharBox(nextLarger);
        if (env.getSmallCap() && (c = this.unicode) != 0 && Character.isLowerCase(c)) {
            try {
                charBox = new ScaleBox(new CharBox(teXFont.getChar(TeXFormula.symbolTextMappings[Character.toUpperCase(this.unicode)], style)), 0.8d, 0.8d);
            } catch (SymbolMappingNotFoundException unused) {
            }
        }
        if (this.type != 1) {
            return charBox;
        }
        if (style < 2 && teXFont.hasNextLarger(nextLarger)) {
            nextLarger = teXFont.getNextLarger(nextLarger, style);
        }
        CharBox charBox2 = new CharBox(nextLarger);
        charBox2.setShift(((-(charBox2.getHeight() + charBox2.getDepth())) / 2.0f) - env.getTeXFont().getAxisHeight(env.getStyle()));
        float italic = nextLarger.getItalic();
        HorizontalBox horizontalBox = new HorizontalBox(charBox2);
        if (italic > 1.0E-7f) {
            horizontalBox.add(new StrutBox(italic, 0.0f, 0.0f, 0.0f));
        }
        return horizontalBox;
    }

    @Override // com.tianshaokai.jlatexmath.core.CharSymbol
    public CharFont getCharFont(TeXFont tf) {
        return tf.getChar(this.name, 0).getCharFont();
    }
}
