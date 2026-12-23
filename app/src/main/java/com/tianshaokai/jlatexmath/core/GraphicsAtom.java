package com.tianshaokai.jlatexmath.core;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.itextpdf.text.html.HtmlTags;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Map;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes2.dex */
public class GraphicsAtom extends Atom {
    private Atom base;
    private Bitmap bimage;

    /* JADX INFO: renamed from: h */
    private int f690h;
    private Bitmap image;

    /* JADX INFO: renamed from: w */
    private int f691w;
    private boolean first = true;
    private int interp = -1;

    public GraphicsAtom(String path, String option) {
        this.image = null;
        this.image = BitmapFactory.decodeFile(path);
        draw();
        buildAtom(option);
    }

    protected void buildAtom(String option) {
        this.base = this;
        Map<String, String> map = ParseOption.parseMap(option);
        if (map.containsKey(HtmlTags.WIDTH) || map.containsKey(HtmlTags.HEIGHT)) {
            this.base = new ResizeAtom(this.base, map.get(HtmlTags.WIDTH), map.get(HtmlTags.HEIGHT), map.containsKey("keepaspectratio"));
        }
        if (map.containsKey("scale")) {
            double d = Double.parseDouble(map.get("scale"));
            this.base = new ScaleAtom(this.base, d, d);
        }
        if (map.containsKey(LatexConstant._Angle) || map.containsKey(TtmlNode.ATTR_TTS_ORIGIN)) {
            this.base = new RotateAtom(this.base, map.get(LatexConstant._Angle), map.get(TtmlNode.ATTR_TTS_ORIGIN));
        }
        if (map.containsKey("interpolation")) {
            String str = map.get("interpolation");
            if (str.equalsIgnoreCase("bilinear")) {
                this.interp = 0;
            } else if (str.equalsIgnoreCase("bicubic")) {
                this.interp = 2;
            } else if (str.equalsIgnoreCase("nearest_neighbor")) {
                this.interp = 1;
            }
        }
    }

    public void draw() {
        this.bimage = this.image;
    }

    @Override // com.tianshaokai.jlatexmath.core.Atom
    public Box createBox(TeXEnvironment env) {
        if (this.image != null) {
            if (this.first) {
                this.first = false;
                return this.base.createBox(env);
            }
            env.isColored = true;
            return new GraphicsBox(this.bimage, this.f691w * SpaceAtom.getFactor(2, env), this.f690h * SpaceAtom.getFactor(2, env), env.getSize(), this.interp);
        }
        return new TeXFormula("\\text{ No such image file ! }").root.createBox(env);
    }
}
