package com.tianshaokai.jlatexmath.core;

/* JADX INFO: loaded from: classes2.dex */
public class Glue {
    private static final int[][][] glueTable;
    private static Glue[] glueTypes;
    private final String name;
    private final float shrink;
    private final float space;
    private final float stretch;

    static {
        GlueSettingsParser glueSettingsParser = new GlueSettingsParser();
        glueTypes = glueSettingsParser.getGlueTypes();
        glueTable = glueSettingsParser.createGlueTable();
    }

    public Glue(float space, float stretch, float shrink, String name) {
        this.space = space;
        this.stretch = stretch;
        this.shrink = shrink;
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public static Box get(int lType, int rType, TeXEnvironment env) {
        if (lType > 7) {
            lType = 0;
        }
        if (rType > 7) {
            rType = 0;
        }
        return glueTypes[glueTable[lType][rType][env.getStyle() / 2]].createBox(env);
    }

    private Box createBox(TeXEnvironment env) {
        TeXFont teXFont = env.getTeXFont();
        float quad = teXFont.getQuad(env.getStyle(), teXFont.getMuFontId());
        return new GlueBox((this.space / 18.0f) * quad, (this.stretch / 18.0f) * quad, (this.shrink / 18.0f) * quad);
    }
}
