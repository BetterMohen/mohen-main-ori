package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public interface TeXFont {
    public static final int NO_FONT = -1;

    TeXFont copy();

    TeXFont deriveFont(float pointSize);

    float getAxisHeight(int style);

    float getBigOpSpacing1(int style);

    float getBigOpSpacing2(int style);

    float getBigOpSpacing3(int style);

    float getBigOpSpacing4(int style);

    float getBigOpSpacing5(int style);

    boolean getBold();

    Char getChar(char c, String textStyle, int style) throws TextStyleMappingNotFoundException;

    Char getChar(CharFont cf, int style);

    Char getChar(String name, int style) throws SymbolMappingNotFoundException;

    Char getDefaultChar(char c, int style);

    float getDefaultRuleThickness(int style);

    float getDenom1(int style);

    float getDenom2(int style);

    float getEM(int style);

    Extension getExtension(Char c, int style);

    boolean getIt();

    float getKern(CharFont left, CharFont right, int style);

    CharFont getLigature(CharFont left, CharFont right);

    int getMuFontId();

    Char getNextLarger(Char c, int style);

    float getNum1(int style);

    float getNum2(int style);

    float getNum3(int style);

    float getQuad(int style, int fontCode);

    boolean getRoman();

    float getScaleFactor();

    float getSize();

    float getSkew(CharFont cf, int style);

    float getSpace(int style);

    boolean getSs();

    float getSub1(int style);

    float getSub2(int style);

    float getSubDrop(int style);

    float getSup1(int style);

    float getSup2(int style);

    float getSup3(int style);

    float getSupDrop(int style);

    boolean getTt();

    float getXHeight(int style, int fontCode);

    boolean hasNextLarger(Char c);

    boolean hasSpace(int font);

    boolean isExtensionChar(Char c);

    TeXFont scaleFont(float factor);

    void setBold(boolean bold);

    void setIt(boolean it);

    void setRoman(boolean rm);

    void setSs(boolean ss);

    void setTt(boolean tt);
}
