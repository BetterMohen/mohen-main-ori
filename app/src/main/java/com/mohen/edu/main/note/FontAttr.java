package com.mohen.edu.main.note;

import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes.dex */
public class FontAttr {
    private int color;
    private int color_id;
    private int thickness;
    private String type_pen;
    private int type_pen_id;

    public FontAttr() {
    }

    public FontAttr(String str, int i, int i2, int i3, int i4) {
        this.type_pen = str;
        this.type_pen_id = i;
        this.thickness = i2;
        this.color = i3;
        this.color_id = i4;
    }

    public static FontAttr getDefaultFontAttr() {
        if (ProtectedEyesUtils.getUIMode() == 0) {
            return new FontAttr(PenType.GPen, 0, 2, MyColor.COLOR1_1, 1);
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            return new FontAttr(PenType.GPen, 0, 2, MyColor.COLOR1_1_eyes, 101);
        }
        return new FontAttr(PenType.GPen, 0, 2, MyColor.COLOR1_1, 1);
    }

    public String getType_pen() {
        return this.type_pen;
    }

    public void setType_pen(String str) {
        this.type_pen = str;
    }

    public int getType_pen_id() {
        return this.type_pen_id;
    }

    public void setType_pen_id(int i) {
        this.type_pen_id = i;
    }

    public int getThickness() {
        return this.thickness;
    }

    public void setThickness(int i) {
        this.thickness = i;
    }

    public int getColor() {
        return this.color;
    }

    public void setColor(int i) {
        this.color = i;
    }

    public int getColor_id() {
        return this.color_id;
    }

    public void setColor_id(int i) {
        this.color_id = i;
    }
}
