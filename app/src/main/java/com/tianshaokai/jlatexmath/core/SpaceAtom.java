package com.tianshaokai.jlatexmath.core;

import com.itextpdf.text.html.HtmlTags;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class SpaceAtom extends Atom {
    private static UnitConversion[] unitConversions;
    private static Map<String, Integer> units;
    private boolean blankSpace;
    private int blankType;
    private int dUnit;
    private float depth;
    private int hUnit;
    private float height;
    private int wUnit;
    private float width;

    private interface UnitConversion {
        float getPixelConversion(TeXEnvironment env);
    }

    static {
        HashMap map = new HashMap();
        units = map;
        map.put(HtmlTags.f218EM, 0);
        units.put("ex", 1);
        units.put("px", 2);
        units.put("pix", 2);
        units.put("pixel", 2);
        units.put("pt", 10);
        units.put("bp", 3);
        units.put("pica", 4);
        units.put("pc", 4);
        units.put("mu", 5);
        units.put("cm", 6);
        units.put("mm", 7);
        units.put("in", 8);
        units.put("sp", 9);
        units.put("dd", 11);
        units.put("cc", 12);
        unitConversions = new UnitConversion[]{new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.1
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return env.getTeXFont().getEM(env.getStyle());
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.2
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return env.getTeXFont().getXHeight(env.getStyle(), env.getLastFontId());
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.3
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return 1.0f / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.4
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return TeXFormula.PIXELS_PER_POINT / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.5
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return (TeXFormula.PIXELS_PER_POINT * 12.0f) / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.6
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                TeXFont teXFont = env.getTeXFont();
                return teXFont.getQuad(env.getStyle(), teXFont.getMuFontId()) / 18.0f;
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.7
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return (TeXFormula.PIXELS_PER_POINT * 28.346457f) / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.8
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return (TeXFormula.PIXELS_PER_POINT * 2.8346457f) / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.9
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return (TeXFormula.PIXELS_PER_POINT * 72.0f) / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.10
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return (TeXFormula.PIXELS_PER_POINT * 65536.0f) / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.11
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return (TeXFormula.PIXELS_PER_POINT * 0.996264f) / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.12
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return (TeXFormula.PIXELS_PER_POINT * 1.0660349f) / env.getSize();
            }
        }, new UnitConversion() { // from class: com.tianshaokai.jlatexmath.core.SpaceAtom.13
            @Override // com.tianshaokai.jlatexmath.core.SpaceAtom.UnitConversion
            public float getPixelConversion(TeXEnvironment env) {
                return (TeXFormula.PIXELS_PER_POINT * 12.792419f) / env.getSize();
            }
        }};
    }

    public SpaceAtom() {
        this.blankSpace = true;
    }

    public SpaceAtom(int type) {
        this.blankSpace = true;
        this.blankType = type;
    }

    public SpaceAtom(int unit, float width, float height, float depth) throws InvalidUnitException {
        checkUnit(unit);
        this.wUnit = unit;
        this.hUnit = unit;
        this.dUnit = unit;
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    public static void checkUnit(int unit) throws InvalidUnitException {
        if (unit < 0 || unit >= unitConversions.length) {
            throw new InvalidUnitException();
        }
    }

    public SpaceAtom(int widthUnit, float width, int heightUnit, float height, int depthUnit, float depth) throws InvalidUnitException {
        checkUnit(widthUnit);
        checkUnit(heightUnit);
        checkUnit(depthUnit);
        this.wUnit = widthUnit;
        this.hUnit = heightUnit;
        this.dUnit = depthUnit;
        this.width = width;
        this.height = height;
        this.depth = depth;
    }

    public static int getUnit(String unit) {
        Integer num = units.get(unit);
        if (num == null) {
            return 2;
        }
        return num.intValue();
    }

    public static float[] getLength(String lgth) {
        if (lgth == null) {
            return new float[]{2.0f, 0.0f};
        }
        int i = 0;
        while (i < lgth.length() && !Character.isLetter(lgth.charAt(i))) {
            i++;
        }
        try {
            return new float[]{i != lgth.length() ? getUnit(lgth.substring(i).toLowerCase()) : 2, Float.parseFloat(lgth.substring(0, i))};
        } catch (NumberFormatException unused) {
            return new float[]{Float.NaN};
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        Box box;
        if (this.blankSpace) {
            int i = this.blankType;
            if (i == 0) {
                return new StrutBox(env.getSpace(), 0.0f, 0.0f, 0.0f);
            }
            if (i < 0) {
                i = -i;
            }
            if (i == 1) {
                box = Glue.get(7, 1, env);
            } else if (i == 2) {
                box = Glue.get(2, 1, env);
            } else {
                box = Glue.get(3, 1, env);
            }
            if (this.blankType < 0) {
                box.negWidth();
            }
            return box;
        }
        return new StrutBox(this.width * getFactor(this.wUnit, env), this.height * getFactor(this.hUnit, env), this.depth * getFactor(this.dUnit, env), 0.0f);
    }

    public static float getFactor(int unit, TeXEnvironment env) {
        return unitConversions[unit].getPixelConversion(env);
    }
}
