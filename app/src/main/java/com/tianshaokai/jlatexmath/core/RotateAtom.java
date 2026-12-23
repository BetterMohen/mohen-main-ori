package com.tianshaokai.jlatexmath.core;

import java.util.Map;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes2.dex */
public class RotateAtom extends Atom {
    private double angle;
    private Atom base;
    private int option;

    /* JADX INFO: renamed from: x */
    private float f709x;
    private int xunit;

    /* JADX INFO: renamed from: y */
    private float f710y;
    private int yunit;

    public RotateAtom(Atom base, String angle, String option) {
        this.option = -1;
        this.type = base.type;
        this.base = base;
        this.angle = Double.parseDouble(angle);
        this.option = RotateBox.getOrigin(option);
    }

    public RotateAtom(Atom base, double angle, String option) {
        this.option = -1;
        this.type = base.type;
        this.base = base;
        this.angle = angle;
        Map<String, String> map = ParseOption.parseMap(option);
        if (map.containsKey(TtmlNode.ATTR_TTS_ORIGIN)) {
            this.option = RotateBox.getOrigin(map.get(TtmlNode.ATTR_TTS_ORIGIN));
            return;
        }
        if (map.containsKey("x")) {
            float[] length = SpaceAtom.getLength(map.get("x"));
            this.xunit = (int) length[0];
            this.f709x = length[1];
        } else {
            this.xunit = 3;
            this.f709x = 0.0f;
        }
        if (map.containsKey("y")) {
            float[] length2 = SpaceAtom.getLength(map.get("y"));
            this.yunit = (int) length2[0];
            this.f710y = length2[1];
        } else {
            this.yunit = 3;
            this.f710y = 0.0f;
        }
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        if (this.option != -1) {
            return new RotateBox(this.base.createBox(env), this.angle, this.option);
        }
        return new RotateBox(this.base.createBox(env), this.angle, this.f709x * SpaceAtom.getFactor(this.xunit, env), this.f710y * SpaceAtom.getFactor(this.yunit, env));
    }
}
