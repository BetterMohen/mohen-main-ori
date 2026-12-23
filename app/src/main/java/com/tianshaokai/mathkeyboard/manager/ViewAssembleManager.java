package com.tianshaokai.mathkeyboard.manager;

import android.content.Context;
import android.graphics.Color;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tianshaokai.mathkeyboard.widget.FormulaView;
import com.tianshaokai.mathkeyboard.widget.LineView;
import com.tianshaokai.mathkeyboard.widget.SimpleSymbolView;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class ViewAssembleManager {
    private static final String TAG = "ViewAssembleManager";
    private static ViewAssembleManager instance;
    private Map<String, FormulaView> formulaViews = new HashMap();
    private SelectedStruct selectedStruct = null;

    private ViewAssembleManager() {
    }

    public static ViewAssembleManager getInstance() {
        synchronized (ViewAssembleManager.class) {
            if (instance == null) {
                instance = new ViewAssembleManager();
            }
        }
        return instance;
    }

    public ViewGroup getRootView() {
        return LateXConfig.getInstance().getEditRoot();
    }

    public Context getContext() {
        return LateXConfig.getInstance().getContext();
    }

    public SelectedStruct getSelectedStruct() {
        return this.selectedStruct;
    }

    public int getSelectedViewLevel() {
        SelectedStruct selectedStruct = this.selectedStruct;
        if (selectedStruct == null) {
            Log.e(TAG, "selected struct为null，为了保证程序不崩溃，则添加到根节点");
            return 1;
        }
        String selectedLatexView = selectedStruct.getSelectedLatexView();
        String selectedClickView = this.selectedStruct.getSelectedClickView();
        int index = this.selectedStruct.getIndex();
        if (selectedLatexView != null && !selectedLatexView.isEmpty() && selectedClickView != null && !selectedClickView.isEmpty()) {
            if (this.formulaViews.containsKey(this.selectedStruct.getSelectedLatexView())) {
                FormulaView formulaView = this.formulaViews.get(this.selectedStruct.getSelectedLatexView());
                if (index == -1 && formulaView.isRootSelected()) {
                    return formulaView.getLevel();
                }
                int level = formulaView.getLevel();
                return level + 1;
            }
            Log.e(TAG, "没找到对应的公式：" + selectedLatexView + "， 为保证程序不崩溃，添加到根节点");
        }
        return 1;
    }

    public int getSelectedViewLevelForSymbol() {
        int level;
        SelectedStruct selectedStruct = this.selectedStruct;
        if (selectedStruct == null) {
            Log.e(TAG, "selected struct为null，为了保证程序不崩溃，则添加到根节点");
            return 1;
        }
        String selectedLatexView = selectedStruct.getSelectedLatexView();
        String selectedClickView = this.selectedStruct.getSelectedClickView();
        int index = this.selectedStruct.getIndex();
        if (selectedLatexView != null && !selectedLatexView.isEmpty() && selectedClickView != null && !selectedClickView.isEmpty()) {
            if (this.formulaViews.containsKey(this.selectedStruct.getSelectedLatexView())) {
                FormulaView formulaView = this.formulaViews.get(this.selectedStruct.getSelectedLatexView());
                if (index == -1) {
                    if (formulaView.isRootSelected()) {
                        return formulaView.getLevel();
                    }
                    if (isSpecial(formulaView, selectedClickView)) {
                        return formulaView.getLevel();
                    }
                    level = formulaView.getLevel();
                } else {
                    if (isSpecial(formulaView, selectedClickView)) {
                        return formulaView.getLevel();
                    }
                    level = formulaView.getLevel();
                }
                return level + 1;
            }
            Log.e(TAG, "没找到对应的公式：" + selectedLatexView + "， 为保证程序不崩溃，添加到根节点");
        }
        return 1;
    }

    private boolean isSpecial(FormulaView formulaView, String clickView) {
        return formulaView.isSpecial(clickView);
    }

    public void addRootLine() {
        deleteLine();
        LineView lineView = new LineView(getContext(), 1);
        this.formulaViews.put(lineView.getLatexView(), lineView);
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            rootView.addView(lineView);
        }
        SelectedStruct selectedStruct = new SelectedStruct();
        this.selectedStruct = selectedStruct;
        selectedStruct.setSelectedLatexView(null);
        this.selectedStruct.setSelectedClickView(null);
        this.selectedStruct.setRootSelected(false);
        if (getRootView() != null) {
            this.selectedStruct.setIndex(getRootView().getChildCount() - 1);
        }
    }

    public void addLine(String latexView, String clickView, int index, int level) {
        deleteLine();
        Iterator<Map.Entry<String, FormulaView>> it = this.formulaViews.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clearBackground();
        }
        SelectedStruct selectedStruct = new SelectedStruct();
        this.selectedStruct = selectedStruct;
        selectedStruct.setSelectedLatexView(latexView);
        this.selectedStruct.setSelectedClickView(clickView);
        this.selectedStruct.setRootSelected(false);
        if (latexView == null) {
            LineView lineView = new LineView(getContext(), 1);
            this.formulaViews.put(lineView.getLatexView(), lineView);
            if (index == -1) {
                getRootView().addView(lineView);
                if (getRootView() != null) {
                    this.selectedStruct.setIndex(getRootView().getChildCount() - 1);
                    return;
                }
                return;
            }
            getRootView().addView(lineView, index);
            this.selectedStruct.setIndex(index);
            return;
        }
        FormulaView formulaView = this.formulaViews.get(latexView);
        if (formulaView != null) {
            LineView lineView2 = new LineView(getContext(), level);
            this.formulaViews.put(lineView2.getLatexView(), lineView2);
            formulaView.addChildView(clickView, index, lineView2);
            this.selectedStruct.setIndex(formulaView.getChildViewIndex(clickView, lineView2.getLatexView()));
            return;
        }
        Log.e(TAG, "不能找到对应的公式：" + latexView);
    }

    public void addLine(String pLatexView, String pClickView, String clickView, int level, boolean isFront) {
        deleteLine();
        Iterator<Map.Entry<String, FormulaView>> it = this.formulaViews.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clearBackground();
        }
        if (pLatexView == null) {
            if (getRootView() != null) {
                for (int i = 0; i < getRootView().getChildCount(); i++) {
                    View childAt = getRootView().getChildAt(i);
                    if ((childAt instanceof SimpleSymbolView) && ((SimpleSymbolView) childAt).getSymbolName().equals(clickView)) {
                        LineView lineView = new LineView(getContext(), 1);
                        this.formulaViews.put(lineView.getLatexView(), lineView);
                        if (isFront) {
                            getRootView().addView(lineView, i);
                        } else {
                            getRootView().addView(lineView, i + 1);
                        }
                        SelectedStruct selectedStruct = new SelectedStruct();
                        this.selectedStruct = selectedStruct;
                        selectedStruct.setSelectedLatexView(null);
                        this.selectedStruct.setSelectedClickView(null);
                        this.selectedStruct.setRootSelected(false);
                        if (isFront) {
                            this.selectedStruct.setIndex(i);
                            return;
                        } else {
                            this.selectedStruct.setIndex(i + 1);
                            return;
                        }
                    }
                }
                return;
            }
            return;
        }
        FormulaView formulaView = this.formulaViews.get(pLatexView);
        if (formulaView != null) {
            LineView lineView2 = new LineView(getContext(), level);
            this.formulaViews.put(lineView2.getLatexView(), lineView2);
            int childViewIndex = formulaView.getChildViewIndex(pClickView, clickView);
            if (isFront) {
                formulaView.addChildView(pClickView, childViewIndex, lineView2);
            } else {
                formulaView.addChildView(pClickView, childViewIndex + 1, lineView2);
            }
            SelectedStruct selectedStruct2 = new SelectedStruct();
            this.selectedStruct = selectedStruct2;
            selectedStruct2.setSelectedLatexView(pLatexView);
            this.selectedStruct.setSelectedClickView(pClickView);
            this.selectedStruct.setRootSelected(false);
            if (isFront) {
                this.selectedStruct.setIndex(childViewIndex);
                return;
            } else {
                this.selectedStruct.setIndex(childViewIndex + 1);
                return;
            }
        }
        Log.e(TAG, "不能找到对应的公式：" + pLatexView);
    }

    private void deleteLine() {
        if (this.formulaViews.containsKey("LineView")) {
            FormulaView formulaViewRemove = this.formulaViews.remove("LineView");
            if (formulaViewRemove.getParentFormulaViewName() != null) {
                FormulaView formulaView = this.formulaViews.get(formulaViewRemove.getParentFormulaViewName());
                if (formulaView != null) {
                    formulaView.removeChildView(formulaViewRemove.getParentClickViewName(), formulaView.getChildViewIndex(formulaViewRemove.getParentClickViewName(), formulaViewRemove.getLatexView()));
                } else {
                    Log.e(TAG, "没有找到相应的公式：" + formulaViewRemove.getParentFormulaViewName());
                }
            } else if (getRootView() != null) {
                getRootView().removeView(formulaViewRemove);
            }
        }
        this.selectedStruct = null;
    }

    public void updateSelectedStructIndex(int index) {
        this.selectedStruct.setIndex(index);
    }

    public void addMathFormula(FormulaView subViewGroup, SelectedStruct selectedStruct) {
        if (subViewGroup == null) {
            Log.e(TAG, "subViewGroup 为 null");
            return;
        }
        if (selectedStruct == null) {
            Log.e(TAG, "selected struct为null，请检查代码");
            return;
        }
        String selectedLatexView = selectedStruct.getSelectedLatexView();
        String selectedClickView = selectedStruct.getSelectedClickView();
        int index = selectedStruct.getIndex();
        boolean zIsRootSelected = selectedStruct.isRootSelected();
        if (selectedLatexView == null || selectedLatexView.isEmpty() || selectedClickView == null || selectedClickView.isEmpty()) {
            if (index != -1) {
                ViewGroup rootView = getRootView();
                if (rootView != null) {
                    rootView.addView(subViewGroup, index);
                }
                changeDoneViewState(true);
            } else {
                Log.e(TAG, "在没有选中元素的情况下，必然会有光标，请检查代码");
            }
        } else if (this.formulaViews.containsKey(selectedLatexView)) {
            FormulaView formulaView = this.formulaViews.get(selectedLatexView);
            if (index != -1) {
                formulaView.addChildView(selectedClickView, index, subViewGroup);
            } else if (zIsRootSelected) {
                String parentFormulaViewName = formulaView.getParentFormulaViewName();
                String parentClickViewName = formulaView.getParentClickViewName();
                if (parentFormulaViewName == null) {
                    if (getRootView() != null) {
                        for (int i = 0; i < getRootView().getChildCount(); i++) {
                            if (getRootView().getChildAt(i).equals(formulaView)) {
                                getRootView().addView(subViewGroup, i + 1);
                                break;
                            }
                        }
                    }
                } else {
                    FormulaView formulaView2 = this.formulaViews.get(parentFormulaViewName);
                    if (formulaView2 != null) {
                        formulaView2.addChildView(parentClickViewName, formulaView2.getChildViewIndex(parentClickViewName, formulaView.getLatexView()) + 1, subViewGroup);
                    } else {
                        Log.e(TAG, "有选中数据，在整体布局中没有，请查找代码问题");
                    }
                }
            } else {
                formulaView.addChildView(selectedClickView, -1, subViewGroup);
            }
        } else {
            Log.e(TAG, "没有找到对应公式：" + selectedLatexView);
        }
        this.formulaViews.put(subViewGroup.getLatexView(), subViewGroup);
        moveCoordinate();
    }

    public void addSimpleSymbol(SimpleSymbolView symbolView) {
        if (symbolView == null) {
            Log.e(TAG, "symbolView 为 null");
            return;
        }
        SelectedStruct selectedStruct = this.selectedStruct;
        if (selectedStruct == null) {
            Log.e(TAG, "select struct为null，请检查代码，查明原因");
            return;
        }
        String selectedLatexView = selectedStruct.getSelectedLatexView();
        String selectedClickView = this.selectedStruct.getSelectedClickView();
        int index = this.selectedStruct.getIndex();
        boolean zIsRootSelected = this.selectedStruct.isRootSelected();
        if (selectedLatexView == null || selectedLatexView.isEmpty() || selectedClickView == null || selectedClickView.isEmpty()) {
            if (index != -1) {
                ViewGroup rootView = getRootView();
                if (rootView != null) {
                    rootView.addView(symbolView, index);
                }
                changeDoneViewState(true);
                this.selectedStruct.setIndex(index + 1);
            } else {
                Log.e(TAG, "在没有选中元素的情况下，必然会有光标，请检查代码");
            }
        } else if (this.formulaViews.containsKey(selectedLatexView)) {
            FormulaView formulaView = this.formulaViews.get(selectedLatexView);
            if (index != -1) {
                formulaView.addChildView(selectedClickView, index, symbolView);
                this.selectedStruct.setIndex(index + 1);
            } else if (zIsRootSelected) {
                String parentFormulaViewName = formulaView.getParentFormulaViewName();
                String parentClickViewName = formulaView.getParentClickViewName();
                if (parentFormulaViewName == null) {
                    if (getRootView() != null) {
                        for (int i = 0; i < getRootView().getChildCount(); i++) {
                            if (getRootView().getChildAt(i).equals(formulaView)) {
                                getRootView().addView(symbolView, i + 1);
                                addLine(parentFormulaViewName, parentClickViewName, i + 2, formulaView.getLevel());
                                break;
                            }
                        }
                    }
                } else {
                    FormulaView formulaView2 = this.formulaViews.get(parentFormulaViewName);
                    if (formulaView2 != null) {
                        int childViewIndex = formulaView2.getChildViewIndex(parentClickViewName, formulaView.getLatexView());
                        formulaView2.addChildView(parentClickViewName, childViewIndex + 1, symbolView);
                        addLine(parentFormulaViewName, parentClickViewName, childViewIndex + 2, formulaView2.getLevel());
                    } else {
                        Log.e(TAG, "有选中数据，在整体布局中没有，请查找代码问题");
                    }
                }
            } else {
                formulaView.addChildView(selectedClickView, -1, symbolView);
                if (isSpecial(formulaView, selectedClickView)) {
                    addLine(selectedLatexView, selectedClickView, -1, formulaView.getLevel());
                } else {
                    addLine(selectedLatexView, selectedClickView, -1, formulaView.getLevel() + 1);
                }
            }
        } else {
            Log.e(TAG, "没有找到对应公式：" + selectedLatexView);
        }
        moveCoordinate();
    }

    public void deleteMathFormula() {
        ViewGroup rootView;
        SelectedStruct selectedStruct = this.selectedStruct;
        if (selectedStruct == null) {
            Log.e(TAG, "select struct为null，请检查代码，查明原因");
            return;
        }
        String selectedLatexView = selectedStruct.getSelectedLatexView();
        String selectedClickView = this.selectedStruct.getSelectedClickView();
        int index = this.selectedStruct.getIndex();
        boolean zIsRootSelected = this.selectedStruct.isRootSelected();
        if (selectedLatexView == null || selectedLatexView.isEmpty() || selectedClickView == null || selectedClickView.isEmpty()) {
            if (index == -1) {
                Log.e(TAG, "在没有选中元素的情况下，必然会有光标，请检查代码");
                return;
            }
            if (index == 0 || (rootView = getRootView()) == null) {
                return;
            }
            int i = index - 1;
            View childAt = rootView.getChildAt(i);
            if (childAt instanceof FormulaView) {
                ((FormulaView) childAt).selectRootView();
                return;
            }
            if (childAt instanceof SimpleSymbolView) {
                rootView.removeView(childAt);
                this.selectedStruct.setIndex(i);
                if (rootView.getChildCount() == 1) {
                    changeDoneViewState(false);
                    return;
                }
                return;
            }
            Log.e(TAG, "不能解析的公式：" + childAt.getClass().getSimpleName());
            return;
        }
        if (this.formulaViews.containsKey(selectedLatexView)) {
            FormulaView formulaView = this.formulaViews.get(selectedLatexView);
            if (index != -1) {
                formulaView.removeChildView(selectedClickView, index - 1);
                return;
            }
            if (zIsRootSelected) {
                String parentFormulaViewName = formulaView.getParentFormulaViewName();
                String parentClickViewName = formulaView.getParentClickViewName();
                if (parentFormulaViewName == null) {
                    if (getRootView() != null) {
                        for (int i2 = 0; i2 < getRootView().getChildCount(); i2++) {
                            if (getRootView().getChildAt(i2).equals(formulaView)) {
                                getRootView().removeView(formulaView);
                                addLine(parentFormulaViewName, parentClickViewName, i2, formulaView.getLevel());
                                this.formulaViews.remove(selectedLatexView);
                                if (getRootView().getChildCount() == 1) {
                                    changeDoneViewState(false);
                                    return;
                                }
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                FormulaView formulaView2 = this.formulaViews.get(parentFormulaViewName);
                if (formulaView2 != null) {
                    formulaView2.removeChildView(parentClickViewName, formulaView2.getChildViewIndex(parentClickViewName, formulaView.getLatexView()));
                    this.formulaViews.remove(selectedLatexView);
                    return;
                } else {
                    Log.e(TAG, "有选中数据，在整体布局中没有，请查找代码问题");
                    return;
                }
            }
            if (!formulaView.hasChildCount(selectedClickView)) {
                formulaView.selectRootView();
                return;
            } else {
                addLine(selectedLatexView, selectedClickView, -1, formulaView.getLevel());
                return;
            }
        }
        Log.e(TAG, "没有找到对应公式：" + selectedLatexView);
    }

    public void notifyClicked(String latexView, String clickViewName, boolean isRootSelected) {
        Log.d(TAG, "选中了：" + latexView + "..." + clickViewName);
        if (latexView.equals("EditView")) {
            addRootLine();
        } else {
            deleteLine();
            SelectedStruct selectedStruct = new SelectedStruct();
            this.selectedStruct = selectedStruct;
            selectedStruct.setSelectedLatexView(latexView);
            this.selectedStruct.setSelectedClickView(clickViewName);
            this.selectedStruct.setRootSelected(isRootSelected);
            this.selectedStruct.setIndex(-1);
        }
        for (Map.Entry<String, FormulaView> entry : this.formulaViews.entrySet()) {
            if (!entry.getKey().equals(latexView)) {
                entry.getValue().clearBackground();
            }
        }
    }

    public void resetData() {
        this.selectedStruct = null;
        this.formulaViews.clear();
    }

    private void changeDoneViewState(boolean isDone) {
        TextView tvConfirm = LateXConfig.getInstance().getTvConfirm();
        if (tvConfirm != null) {
            if (isDone) {
                tvConfirm.setText("确定");
                tvConfirm.setBackgroundColor(Color.parseColor("#6492ff"));
            } else {
                tvConfirm.setText("关闭");
                tvConfirm.setBackgroundColor(Color.parseColor("#b8b8b8"));
            }
        }
    }

    public ConvertResult toLatexString() {
        ConvertResult convertResult = new ConvertResult();
        ViewGroup rootView = getRootView();
        if (rootView != null) {
            for (int i = 0; i < rootView.getChildCount(); i++) {
                View childAt = rootView.getChildAt(i);
                if (childAt instanceof SimpleSymbolView) {
                    ((SimpleSymbolView) childAt).toLatexString(convertResult);
                } else if (childAt instanceof FormulaView) {
                    FormulaView formulaView = (FormulaView) childAt;
                    if (formulaView.getLatexView().equals("LineView")) {
                        continue;
                    } else {
                        formulaView.toLatexString(convertResult);
                        if (!convertResult.isSuccess) {
                            return convertResult;
                        }
                    }
                } else {
                    convertResult.message = "包含不能识别的内容";
                    convertResult.isSuccess = false;
                    return convertResult;
                }
            }
        }
        if (convertResult.message.isEmpty()) {
            convertResult.message = "输入框中内容为空";
            convertResult.isSuccess = false;
        } else {
            Log.d(TAG, "latex公式为:" + convertResult.message);
            convertResult.isSuccess = true;
        }
        return convertResult;
    }

    private void moveCoordinate() {
        if (this.formulaViews.containsKey("LineView")) {
            FormulaView formulaView = this.formulaViews.get("LineView");
            int[] iArr = new int[2];
            formulaView.getLocationOnScreen(iArr);
            ViewGroup rootView = getRootView();
            if (rootView != null) {
                LateXConfig.getInstance().getHsvLatex().scrollTo(iArr[0] + formulaView.getWidth() + rootView.getWidth(), iArr[1]);
            }
        }
    }

    public void release() {
        Map<String, FormulaView> map = this.formulaViews;
        if (map != null) {
            map.clear();
        }
    }
}
