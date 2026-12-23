package com.mohen.practice.entity;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class OCRPage implements Serializable {
    private static final long serialVersionUID = 10002;
    public boolean IsSelected = false;
    public int State = 0;
    public int PageNum = 1;
    public OCRPageSolution PageSetting = new OCRPageSolution();
    public List<OCRNode> OcrResult = new ArrayList();
    public List<OCRNode> OcrSplitResult = new ArrayList();
    public int PageID = 0;

    public OCRPage() {
    }

    public OCRPage(String file) {
    }

    public void getSplitResult() {
        if (this.OcrSplitResult.size() == 0) {
            return;
        }
        this.OcrSplitResult.get(0).Rt.getY();
        for (int i = 0; i < this.OcrSplitResult.size(); i++) {
            this.OcrSplitResult.size();
        }
    }

    public int getPageNum() {
        return this.PageNum;
    }

    public void setPageNum(int pageNum) {
        this.PageNum = pageNum;
    }

    public boolean isIsSelected() {
        return this.IsSelected;
    }

    public void setIsSelected(boolean isSelected) {
        this.IsSelected = isSelected;
    }

    public OCRPageSolution getPageSetting() {
        return this.PageSetting;
    }

    public void setPageSetting(OCRPageSolution pageSetting) {
        this.PageSetting = pageSetting;
    }

    public int getState() {
        return this.State;
    }

    public void setState(int state) {
        this.State = state;
    }

    public List<OCRNode> getOcrResult() {
        return this.OcrResult;
    }

    public void setOcrResult(List<OCRNode> ocrResult) {
        this.OcrResult = ocrResult;
    }

    public List<OCRNode> getOcrSplitResult() {
        return this.OcrSplitResult;
    }

    public void setOcrSplitResult(List<OCRNode> ocrSplitResult) {
        this.OcrSplitResult = ocrSplitResult;
    }

    public int getPageID() {
        return this.PageID;
    }

    public void setPageID(int pageID) {
        this.PageID = pageID;
    }

    public static boolean merge(ORect rect1, ORect rect2) {
        if (rect1.getX() + rect1.getWidth() < rect2.getX() || rect1.getX() > rect2.getX() + rect2.getWidth() || rect1.getY() + rect1.getHeight() < rect2.getY() || rect1.getY() > rect2.getY() + rect2.getHeight()) {
            return false;
        }
        int iMax = Math.max(rect1.getX() + rect1.getWidth(), rect2.getX() + rect2.getWidth());
        rect1.X = Math.min(rect1.getX(), rect2.getX());
        rect1.Width = iMax - rect1.getX();
        int iMax2 = Math.max(rect1.getY() + rect1.getHeight(), rect2.getY() + rect2.getHeight());
        rect1.Y = Math.min(rect1.getY(), rect2.getY());
        rect1.Height = iMax2 - rect1.getY();
        return true;
    }
}
