package com.tianshaokai.mathkeyboard.widget;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tianshaokai.mathkeyboard.manager.ConvertResult;
import com.tianshaokai.mathkeyboard.manager.Parser;
import com.tianshaokai.mathkeyboard.manager.ViewAssembleManager;
import com.tianshaokai.mathkeyboard.utils.UUIDUtil;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class FormulaView extends LinearLayout {
    private static final String TAG = "FormulaView";
    private View.OnClickListener clickListener;
    private Map<String, ViewGroup> clickViews;
    private boolean isRootSelected;
    protected String latexView;
    protected int level;
    private String parentClickViewName;
    private String parentFormulaViewName;
    private ViewGroup rootView;

    public boolean isSpecial(String clickName) {
        return false;
    }

    protected FormulaView(Context context, int level) {
        super(context);
        this.level = 1;
        this.isRootSelected = false;
        this.clickViews = new HashMap();
        this.clickListener = new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.widget.FormulaView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (FormulaView.this.getClass().getSimpleName().equals("EditView")) {
                    FormulaView.this.notifyClicked(null);
                    return;
                }
                int id = v.getId();
                if (FormulaView.this.rootView != null) {
                    if (id == FormulaView.this.rootView.getId()) {
                        FormulaView.this.isRootSelected = true;
                    } else {
                        FormulaView.this.isRootSelected = false;
                    }
                    for (Map.Entry entry : FormulaView.this.clickViews.entrySet()) {
                        if (((ViewGroup) entry.getValue()).getId() == id) {
                            ((ViewGroup) entry.getValue()).setBackgroundColor(Color.parseColor("#CC33B5E5"));
                            FormulaView formulaView = FormulaView.this;
                            formulaView.notifyClicked(formulaView.getResources().getResourceEntryName(id));
                        } else {
                            ((ViewGroup) entry.getValue()).setBackgroundColor(0);
                        }
                    }
                    return;
                }
                Log.e(FormulaView.TAG, "此布局没有root view");
            }
        };
        this.level = level;
        this.latexView = getClass().getSimpleName() + "&" + UUIDUtil.generator();
    }

    protected FormulaView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.level = 1;
        this.isRootSelected = false;
        this.clickViews = new HashMap();
        this.clickListener = new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.widget.FormulaView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (FormulaView.this.getClass().getSimpleName().equals("EditView")) {
                    FormulaView.this.notifyClicked(null);
                    return;
                }
                int id = v.getId();
                if (FormulaView.this.rootView != null) {
                    if (id == FormulaView.this.rootView.getId()) {
                        FormulaView.this.isRootSelected = true;
                    } else {
                        FormulaView.this.isRootSelected = false;
                    }
                    for (Map.Entry entry : FormulaView.this.clickViews.entrySet()) {
                        if (((ViewGroup) entry.getValue()).getId() == id) {
                            ((ViewGroup) entry.getValue()).setBackgroundColor(Color.parseColor("#CC33B5E5"));
                            FormulaView formulaView = FormulaView.this;
                            formulaView.notifyClicked(formulaView.getResources().getResourceEntryName(id));
                        } else {
                            ((ViewGroup) entry.getValue()).setBackgroundColor(0);
                        }
                    }
                    return;
                }
                Log.e(FormulaView.TAG, "此布局没有root view");
            }
        };
        this.latexView = getClass().getSimpleName() + "&" + UUIDUtil.generator();
    }

    protected FormulaView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.level = 1;
        this.isRootSelected = false;
        this.clickViews = new HashMap();
        this.clickListener = new View.OnClickListener() { // from class: com.tianshaokai.mathkeyboard.widget.FormulaView.1
            @Override // android.view.View.OnClickListener
            public void onClick(View v) {
                if (FormulaView.this.getClass().getSimpleName().equals("EditView")) {
                    FormulaView.this.notifyClicked(null);
                    return;
                }
                int id = v.getId();
                if (FormulaView.this.rootView != null) {
                    if (id == FormulaView.this.rootView.getId()) {
                        FormulaView.this.isRootSelected = true;
                    } else {
                        FormulaView.this.isRootSelected = false;
                    }
                    for (Map.Entry entry : FormulaView.this.clickViews.entrySet()) {
                        if (((ViewGroup) entry.getValue()).getId() == id) {
                            ((ViewGroup) entry.getValue()).setBackgroundColor(Color.parseColor("#CC33B5E5"));
                            FormulaView formulaView = FormulaView.this;
                            formulaView.notifyClicked(formulaView.getResources().getResourceEntryName(id));
                        } else {
                            ((ViewGroup) entry.getValue()).setBackgroundColor(0);
                        }
                    }
                    return;
                }
                Log.e(FormulaView.TAG, "此布局没有root view");
            }
        };
        this.latexView = getClass().getSimpleName() + "&" + UUIDUtil.generator();
    }

    public String getLatexView() {
        return this.latexView;
    }

    public int getLevel() {
        return this.level;
    }

    public void setCanClickView(ViewGroup view, boolean isFirst, boolean isRoot) {
        this.clickViews.put(getResources().getResourceEntryName(view.getId()), view);
        view.setOnClickListener(this.clickListener);
        if (isFirst) {
            view.setBackgroundColor(Color.parseColor("#CC33B5E5"));
            notifyClicked(getResources().getResourceEntryName(view.getId()));
        }
        if (isRoot) {
            this.rootView = view;
        }
    }

    public void imitateClick(int id) {
        if (getClass().getSimpleName().equals("EditView")) {
            notifyClicked(null);
            return;
        }
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            Log.e(TAG, "此布局没有root view");
            return;
        }
        if (id == viewGroup.getId()) {
            this.isRootSelected = true;
        } else {
            this.isRootSelected = false;
        }
        for (Map.Entry<String, ViewGroup> entry : this.clickViews.entrySet()) {
            if (entry.getValue().getId() == id) {
                entry.getValue().setBackgroundColor(Color.parseColor("#CC33B5E5"));
                notifyClicked(getResources().getResourceEntryName(id));
            } else {
                entry.getValue().setBackgroundColor(0);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void notifyClicked(String clickViewName) {
        ViewAssembleManager.getInstance().notifyClicked(this.latexView, clickViewName, this.isRootSelected);
    }

    public void clearBackground() {
        Iterator<Map.Entry<String, ViewGroup>> it = this.clickViews.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().setBackgroundColor(0);
        }
        this.isRootSelected = false;
    }

    public boolean isRootSelected() {
        return this.isRootSelected;
    }

    public void selectRootView() {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            Log.e(TAG, "此布局没有root view");
        } else {
            viewGroup.performClick();
        }
    }

    public String getParentFormulaViewName() {
        return this.parentFormulaViewName;
    }

    public void setParentFormulaViewName(String parentViewName) {
        this.parentFormulaViewName = parentViewName;
    }

    public String getParentClickViewName() {
        return this.parentClickViewName;
    }

    public void setParentClickViewName(String parentClickViewName) {
        this.parentClickViewName = parentClickViewName;
    }

    public boolean hasChildCount(String clickViewName) {
        if (this.clickViews.containsKey(clickViewName)) {
            return this.clickViews.get(clickViewName).getChildCount() > 1;
        }
        Log.e(TAG, "在保存的数组中，没有找到对应的控件：" + clickViewName);
        return false;
    }

    public View getIndexPreviousView(String clickViewName, int index) {
        if (index <= 0 || !this.clickViews.containsKey(clickViewName)) {
            return null;
        }
        ViewGroup viewGroup = this.clickViews.get(clickViewName);
        if (viewGroup.getChildCount() <= 1) {
            return null;
        }
        return viewGroup.getChildAt(index - 1);
    }

    public void addChildView(String clickViewName, int index, SimpleSymbolView symbolView) {
        if (!this.clickViews.containsKey(clickViewName)) {
            Log.e(TAG, "在保存的数组中，没有找到对应的控件：" + clickViewName);
            return;
        }
        ViewGroup viewGroup = this.clickViews.get(clickViewName);
        if (viewGroup.getChildCount() <= 1) {
            viewGroup.getChildAt(0).setVisibility(8);
        }
        if (index != -1) {
            viewGroup.addView(symbolView, index);
        } else {
            viewGroup.addView(symbolView);
        }
        symbolView.setParentLatexView(this.latexView);
        symbolView.setParentClickView(clickViewName);
    }

    public void addChildView(String clickViewName, int index, FormulaView subViewGroup) {
        if (!this.clickViews.containsKey(clickViewName)) {
            Log.e(TAG, "在保存的数组中，没有找到对应的控件：" + clickViewName);
            return;
        }
        ViewGroup viewGroup = this.clickViews.get(clickViewName);
        if (viewGroup.getChildCount() <= 1) {
            viewGroup.getChildAt(0).setVisibility(8);
        }
        if (index == -1) {
            viewGroup.addView(subViewGroup);
        } else {
            viewGroup.addView(subViewGroup, index);
        }
        subViewGroup.setParentFormulaViewName(this.latexView);
        subViewGroup.setParentClickViewName(clickViewName);
    }

    public void removeChildView(String clickViewName, int index) {
        View childAt;
        ViewGroup viewGroup = this.clickViews.get(clickViewName);
        if (viewGroup == null || viewGroup.getChildCount() <= 1) {
            Log.e(TAG, "该元素只有一个子节点了，不能操作删除操作");
            return;
        }
        if (index == -1) {
            childAt = viewGroup.getChildAt(viewGroup.getChildCount() - 1);
        } else {
            childAt = viewGroup.getChildAt(index);
        }
        if (childAt instanceof FormulaView) {
            FormulaView formulaView = (FormulaView) childAt;
            if (!formulaView.isRootSelected()) {
                formulaView.selectRootView();
                return;
            }
            viewGroup.removeView(childAt);
            if (viewGroup.getChildCount() == 1) {
                showDashedBox(clickViewName);
                viewGroup.performClick();
                return;
            } else {
                if (formulaView.getLatexView().equals("LineView")) {
                    return;
                }
                ViewAssembleManager.getInstance().addLine(this.latexView, clickViewName, index, this.level + 1);
                return;
            }
        }
        if (childAt instanceof SimpleSymbolView) {
            viewGroup.removeView(childAt);
            if (viewGroup.getChildCount() == 2) {
                if (viewGroup.getChildAt(1) instanceof LineView) {
                    showDashedBox(clickViewName);
                    viewGroup.performClick();
                    return;
                }
                return;
            }
            ViewAssembleManager.getInstance().updateSelectedStructIndex(index);
            return;
        }
        Log.e(TAG, "不认识的子节点类型：" + childAt.getClass().getSimpleName());
    }

    public int getChildViewIndex(String clickViewName, String childViewName) {
        if (!this.clickViews.containsKey(clickViewName)) {
            Log.e(TAG, "在保存的数组中，没有找到对应的控件：" + clickViewName + "为了保证不崩溃，则删除第一个数据");
            return 0;
        }
        ViewGroup viewGroup = this.clickViews.get(clickViewName);
        for (int i = 1; i < viewGroup.getChildCount(); i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof SimpleSymbolView) {
                if (((SimpleSymbolView) childAt).getSymbolName().equals(childViewName)) {
                    return i;
                }
            } else if (childAt instanceof FormulaView) {
                if (((FormulaView) childAt).getLatexView().equals(childViewName)) {
                    return i;
                }
            } else {
                Log.e(TAG, "存在不能识别元素：" + childAt.toString());
            }
        }
        return 0;
    }

    private void showDashedBox(String clickViewName) {
        if (!this.clickViews.containsKey(clickViewName)) {
            Log.e(TAG, "在保存的数组中，没有找到对应的控件：" + clickViewName);
            return;
        }
        ViewGroup viewGroup = this.clickViews.get(clickViewName);
        if (viewGroup.getChildCount() != 1) {
            for (int i = 1; i < viewGroup.getChildCount(); i++) {
                viewGroup.removeViewAt(i);
            }
        }
        viewGroup.getChildAt(0).setVisibility(0);
    }

    public boolean isEmpty(String clickViewName) {
        return this.clickViews.get(clickViewName).getChildCount() == 1;
    }

    public void toLatexString(ConvertResult convertResult) {
        convertResult.message = "未实现" + getClass().getSimpleName() + "类型公式转换";
        convertResult.isSuccess = false;
    }

    protected void toLatexString(ViewGroup clickView, ConvertResult convertResult) {
        if (clickView.getChildCount() > 1) {
            for (int i = 1; i < clickView.getChildCount(); i++) {
                View childAt = clickView.getChildAt(i);
                if (childAt instanceof SimpleSymbolView) {
                    ((SimpleSymbolView) childAt).toLatexString(convertResult);
                } else if (childAt instanceof FormulaView) {
                    FormulaView formulaView = (FormulaView) childAt;
                    if (formulaView.getLatexView().equals("LineView")) {
                        continue;
                    } else {
                        formulaView.toLatexString(convertResult);
                        if (!convertResult.isSuccess) {
                            return;
                        }
                    }
                } else {
                    convertResult.message = "包含不能识别的内容";
                    convertResult.isSuccess = false;
                    return;
                }
            }
            convertResult.isSuccess = true;
            return;
        }
        convertResult.message = "公式：" + getClass().getSimpleName() + "中" + getResources().getResourceEntryName(clickView.getId()) + "为空";
        convertResult.isSuccess = false;
    }

    public void parseLatexString(String string) {
        throw new UnsupportedOperationException(getClass().getSimpleName() + "未实现latex解析");
    }

    protected void parseLatexString(ViewGroup viewGroup, String string) {
        Log.d(TAG, this.latexView + ">>>" + getResources().getResourceEntryName(viewGroup.getId()) + " latex：" + string);
        viewGroup.performClick();
        Parser.latex2View(getContext(), string);
    }

    @Override // android.view.View
    public String toString() {
        return this.latexView + " > " + this.level;
    }
}
