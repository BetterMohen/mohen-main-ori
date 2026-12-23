package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class TeXEnvironment {
    private Integer background;
    private Integer color;
    private float interline;
    private int interlineUnit;
    public boolean isColored;
    private int lastFontId;
    private float scaleFactor;
    private boolean smallCap;
    private int style;
    private String textStyle;
    private float textwidth;

    /* JADX INFO: renamed from: tf */
    private TeXFont f728tf;

    public TeXEnvironment(int style, TeXFont tf) {
        this(style, tf, (Integer) null, (Integer) null);
    }

    public TeXEnvironment(int style, TeXFont tf, int widthUnit, float textwidth) {
        this(style, tf, (Integer) null, (Integer) null);
        this.textwidth = textwidth * SpaceAtom.getFactor(widthUnit, this);
    }

    private TeXEnvironment(int style, TeXFont tf, Integer bg, Integer c) {
        this.lastFontId = -1;
        this.textwidth = Float.POSITIVE_INFINITY;
        this.scaleFactor = 1.0f;
        this.isColored = false;
        this.style = style;
        this.f728tf = tf;
        this.background = bg;
        this.color = c;
        setInterline(1, 1.0f);
    }

    private TeXEnvironment(int style, float scaleFactor, TeXFont tf, Integer bg, Integer c, String textStyle, boolean smallCap) {
        this.lastFontId = -1;
        this.textwidth = Float.POSITIVE_INFINITY;
        this.isColored = false;
        this.style = style;
        this.scaleFactor = scaleFactor;
        this.f728tf = tf;
        this.textStyle = textStyle;
        this.smallCap = smallCap;
        this.background = bg;
        this.color = c;
        setInterline(1, 1.0f);
    }

    public void setInterline(int unit, float len) {
        this.interline = len;
        this.interlineUnit = unit;
    }

    public float getInterline() {
        return this.interline * SpaceAtom.getFactor(this.interlineUnit, this);
    }

    public void setTextwidth(int widthUnit, float textwidth) {
        this.textwidth = textwidth * SpaceAtom.getFactor(widthUnit, this);
    }

    public float getTextwidth() {
        return this.textwidth;
    }

    public void setScaleFactor(float f) {
        this.scaleFactor = f;
    }

    public float getScaleFactor() {
        return this.scaleFactor;
    }

    protected TeXEnvironment copy() {
        return new TeXEnvironment(this.style, this.scaleFactor, this.f728tf, this.background, this.color, this.textStyle, this.smallCap);
    }

    protected TeXEnvironment copy(TeXFont tf) {
        TeXEnvironment teXEnvironment = new TeXEnvironment(this.style, this.scaleFactor, tf, this.background, this.color, this.textStyle, this.smallCap);
        teXEnvironment.textwidth = this.textwidth;
        teXEnvironment.interline = this.interline;
        teXEnvironment.interlineUnit = this.interlineUnit;
        return teXEnvironment;
    }

    public TeXEnvironment crampStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        int i = this.style;
        if (i % 2 != 1) {
            i++;
        }
        teXEnvironmentCopy.style = i;
        return teXEnvironmentCopy;
    }

    public TeXEnvironment denomStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        int i = this.style;
        teXEnvironmentCopy.style = ((((i / 2) * 2) + 1) + 2) - ((i / 6) * 2);
        return teXEnvironmentCopy;
    }

    public Integer getBackground() {
        return this.background;
    }

    public Integer getColor() {
        return this.color;
    }

    public float getSize() {
        return this.f728tf.getSize();
    }

    public int getStyle() {
        return this.style;
    }

    public void setStyle(int style) {
        this.style = style;
    }

    public String getTextStyle() {
        return this.textStyle;
    }

    public void setTextStyle(String textStyle) {
        this.textStyle = textStyle;
    }

    public boolean getSmallCap() {
        return this.smallCap;
    }

    public void setSmallCap(boolean smallCap) {
        this.smallCap = smallCap;
    }

    public TeXFont getTeXFont() {
        return this.f728tf;
    }

    public TeXEnvironment numStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        int i = this.style;
        teXEnvironmentCopy.style = (i + 2) - ((i / 6) * 2);
        return teXEnvironmentCopy;
    }

    public void reset() {
        this.color = null;
        this.background = null;
    }

    public TeXEnvironment rootStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        teXEnvironmentCopy.style = 6;
        return teXEnvironmentCopy;
    }

    public void setBackground(Integer c) {
        this.background = c;
    }

    public void setColor(Integer c) {
        this.color = c;
    }

    public TeXEnvironment subStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        teXEnvironmentCopy.style = ((this.style / 4) * 2) + 4 + 1;
        return teXEnvironmentCopy;
    }

    public TeXEnvironment supStyle() {
        TeXEnvironment teXEnvironmentCopy = copy();
        int i = this.style;
        teXEnvironmentCopy.style = ((i / 4) * 2) + 4 + (i % 2);
        return teXEnvironmentCopy;
    }

    public float getSpace() {
        return this.f728tf.getSpace(this.style) * this.f728tf.getScaleFactor();
    }

    public void setLastFontId(int id) {
        this.lastFontId = id;
    }

    public int getLastFontId() {
        int i = this.lastFontId;
        return i == -1 ? this.f728tf.getMuFontId() : i;
    }
}
