package com.tianshaokai.jlatexmath.core;

import android.graphics.Typeface;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.CharCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
public class FontInfo {
    public static final int NUMBER_OF_CHAR_CODES = 256;
    private static Map<Integer, FontInfo> fonts = new HashMap();
    private final Object base;
    private int boldId;
    protected final String boldVersion;
    private int[][] extensions;
    private Typeface font;
    private final int fontId;
    private final String fontName;
    private int itId;
    protected final String itVersion;
    private float[][] metrics;
    private CharFont[] nextLarger;
    private final float quad;
    private int romanId;
    protected final String romanVersion;
    private final float space;
    private int ssId;
    protected final String ssVersion;
    private int ttId;
    protected final String ttVersion;
    private HashMap<Character, Character> unicode;
    private final float xHeight;
    private final Map<CharCouple, Character> lig = new HashMap();
    private final Map<CharCouple, Float> kern = new HashMap();
    private char skewChar = CharCompanionObject.MAX_VALUE;

    private class CharCouple {
        private final char left;
        private final char right;

        CharCouple(char l, char r) {
            this.left = l;
            this.right = r;
        }

        public boolean equals(Object o) {
            CharCouple charCouple = (CharCouple) o;
            return this.left == charCouple.left && this.right == charCouple.right;
        }

        public int hashCode() {
            return (this.left + this.right) % 128;
        }
    }

    public FontInfo(int fontId, Object base, String fontName, int unicode, float xHeight, float space, float quad, String boldVersion, String romanVersion, String ssVersion, String ttVersion, String itVersion) {
        this.unicode = null;
        this.fontId = fontId;
        this.base = base;
        this.fontName = fontName;
        this.xHeight = xHeight;
        this.space = space;
        this.quad = quad;
        this.boldVersion = boldVersion;
        this.romanVersion = romanVersion;
        this.ssVersion = ssVersion;
        this.ttVersion = ttVersion;
        this.itVersion = itVersion;
        if (unicode != 0) {
            this.unicode = new HashMap<>(unicode);
        } else {
            unicode = 256;
        }
        this.metrics = new float[unicode][];
        this.nextLarger = new CharFont[unicode];
        this.extensions = new int[unicode][];
        fonts.put(Integer.valueOf(fontId), this);
    }

    public void addKern(char left, char right, float k) {
        this.kern.put(new CharCouple(left, right), Float.valueOf(k));
    }

    public void addLigature(char left, char right, char ligChar) {
        this.lig.put(new CharCouple(left, right), Character.valueOf(ligChar));
    }

    public int[] getExtension(char ch) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            return this.extensions[ch];
        }
        return this.extensions[map.get(Character.valueOf(ch)).charValue()];
    }

    public float getKern(char left, char right, float factor) {
        Float f = this.kern.get(new CharCouple(left, right));
        if (f == null) {
            return 0.0f;
        }
        return f.floatValue() * factor;
    }

    public CharFont getLigature(char left, char right) {
        Character ch = this.lig.get(new CharCouple(left, right));
        if (ch == null) {
            return null;
        }
        return new CharFont(ch.charValue(), this.fontId);
    }

    public float[] getMetrics(char c) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            return this.metrics[c];
        }
        return this.metrics[map.get(Character.valueOf(c)).charValue()];
    }

    public CharFont getNextLarger(char ch) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            return this.nextLarger[ch];
        }
        return this.nextLarger[map.get(Character.valueOf(ch)).charValue()];
    }

    public float getQuad(float factor) {
        return this.quad * factor;
    }

    public char getSkewChar() {
        return this.skewChar;
    }

    public float getSpace(float factor) {
        return this.space * factor;
    }

    public float getXHeight(float factor) {
        return this.xHeight * factor;
    }

    public boolean hasSpace() {
        return this.space > 1.0E-7f;
    }

    public void setExtension(char ch, int[] ext) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            this.extensions[ch] = ext;
        } else {
            if (!map.containsKey(Character.valueOf(ch))) {
                char size = (char) this.unicode.size();
                this.unicode.put(Character.valueOf(ch), Character.valueOf(size));
                this.extensions[size] = ext;
                return;
            }
            this.extensions[this.unicode.get(Character.valueOf(ch)).charValue()] = ext;
        }
    }

    public void setMetrics(char c, float[] arr) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            this.metrics[c] = arr;
        } else {
            if (!map.containsKey(Character.valueOf(c))) {
                char size = (char) this.unicode.size();
                this.unicode.put(Character.valueOf(c), Character.valueOf(size));
                this.metrics[size] = arr;
                return;
            }
            this.metrics[this.unicode.get(Character.valueOf(c)).charValue()] = arr;
        }
    }

    public void setNextLarger(char ch, char larger, int fontLarger) {
        HashMap<Character, Character> map = this.unicode;
        if (map == null) {
            this.nextLarger[ch] = new CharFont(larger, fontLarger);
        } else {
            if (!map.containsKey(Character.valueOf(ch))) {
                char size = (char) this.unicode.size();
                this.unicode.put(Character.valueOf(ch), Character.valueOf(size));
                this.nextLarger[size] = new CharFont(larger, fontLarger);
                return;
            }
            this.nextLarger[this.unicode.get(Character.valueOf(ch)).charValue()] = new CharFont(larger, fontLarger);
        }
    }

    public void setSkewChar(char c) {
        this.skewChar = c;
    }

    public int getId() {
        return this.fontId;
    }

    public int getBoldId() {
        return this.boldId;
    }

    public int getRomanId() {
        return this.romanId;
    }

    public int getTtId() {
        return this.ttId;
    }

    public int getItId() {
        return this.itId;
    }

    public int getSsId() {
        return this.ssId;
    }

    public void setSsId(int id) {
        if (id == -1) {
            id = this.fontId;
        }
        this.ssId = id;
    }

    public void setTtId(int id) {
        if (id == -1) {
            id = this.fontId;
        }
        this.ttId = id;
    }

    public void setItId(int id) {
        if (id == -1) {
            id = this.fontId;
        }
        this.itId = id;
    }

    public void setRomanId(int id) {
        if (id == -1) {
            id = this.fontId;
        }
        this.romanId = id;
    }

    public void setBoldId(int id) {
        if (id == -1) {
            id = this.fontId;
        }
        this.boldId = id;
    }

    public Typeface getFont() {
        if (this.font == null) {
            this.font = DefaultTeXFontParser.createFont(this.fontName);
        }
        return this.font;
    }

    public static Typeface getFont(int id) {
        return fonts.get(Integer.valueOf(id)).getFont();
    }
}
