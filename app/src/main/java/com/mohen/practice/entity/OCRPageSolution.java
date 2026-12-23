package com.mohen.practice.entity;

import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class OCRPageSolution implements Serializable {
    private static final long serialVersionUID = 10003;
    public double Degree = 0.0d;
    public boolean IsLeftRightMode = false;
    public int LeftRightOffset = 0;
    public boolean ClearBK = true;
    public int MarginTop = 20;
    public int MarginLeft = 20;
    public int MarginRight = 20;
    public int MarginBottom = 20;
    public String Name = "";
    public boolean AutoTi = true;
    public boolean AutoCheckFill = false;
    public boolean AutoCheckSelect = false;

    public String getName() {
        return this.Name;
    }

    public void setName(String name) {
        this.Name = name;
    }

    public boolean isAutoTi() {
        return this.AutoTi;
    }

    public void setAutoTi(boolean autoTi) {
        this.AutoTi = autoTi;
    }

    public boolean isClearBK() {
        return this.ClearBK;
    }

    public void setClearBK(boolean clearBK) {
        this.ClearBK = clearBK;
    }

    public boolean isAutoCheckSelect() {
        return this.AutoCheckSelect;
    }

    public void setAutoCheckSelect(boolean autoCheckSelect) {
        this.AutoCheckSelect = autoCheckSelect;
    }

    public boolean isAutoCheckFill() {
        return this.AutoCheckFill;
    }

    public void setAutoCheckFill(boolean autoCheckFill) {
        this.AutoCheckFill = autoCheckFill;
    }

    public double getDegree() {
        return this.Degree;
    }

    public void setDegree(double degree) {
        this.Degree = degree;
    }

    public boolean isIsLeftRightMode() {
        return this.IsLeftRightMode;
    }

    public void setIsLeftRightMode(boolean isLeftRightMode) {
        this.IsLeftRightMode = isLeftRightMode;
    }

    public int getLeftRightOffset() {
        return this.LeftRightOffset;
    }

    public void setLeftRightOffset(int leftRightOffset) {
        this.LeftRightOffset = leftRightOffset;
    }

    public int getMarginTop() {
        return this.MarginTop;
    }

    public void setMarginTop(int marginTop) {
        this.MarginTop = marginTop;
    }

    public int getMarginLeft() {
        return this.MarginLeft;
    }

    public void setMarginLeft(int marginLeft) {
        this.MarginLeft = marginLeft;
    }

    public int getMarginRight() {
        return this.MarginRight;
    }

    public void setMarginRight(int marginRight) {
        this.MarginRight = marginRight;
    }

    public int getMarginBottom() {
        return this.MarginBottom;
    }

    public void setMarginBottom(int marginBottom) {
        this.MarginBottom = marginBottom;
    }
}
