package com.tianshaokai.mathkeyboard.manager;

/* JADX INFO: loaded from: classes2.dex */
public class SelectedStruct {
    private String selectedClickView;
    private String selectedLatexView;
    private boolean isRootSelected = false;
    private int index = -1;

    public String getSelectedLatexView() {
        return this.selectedLatexView;
    }

    public void setSelectedLatexView(String selectedLatexView) {
        this.selectedLatexView = selectedLatexView;
    }

    public String getSelectedClickView() {
        return this.selectedClickView;
    }

    public void setSelectedClickView(String selectedClickView) {
        this.selectedClickView = selectedClickView;
    }

    public int getIndex() {
        return this.index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public boolean isRootSelected() {
        return this.isRootSelected;
    }

    public void setRootSelected(boolean rootSelected) {
        this.isRootSelected = rootSelected;
    }
}
