package com.tianshaokai.mathkeyboard.manager;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.TextView;
import com.tianshaokai.mathkeyboard.widget.FormulaView;

/* JADX INFO: loaded from: classes2.dex */
public class LateXConfig {
    private static LateXConfig instance;
    private Context context;
    private HorizontalScrollView hsvLatex;
    private FormulaView rl_root;
    private TextView tvConfirm;

    public static LateXConfig getInstance() {
        synchronized (LateXConfig.class) {
            if (instance == null) {
                instance = new LateXConfig();
            }
        }
        return instance;
    }

    public void setEditRoot(FormulaView rl_root, HorizontalScrollView hsvLatex) {
        this.rl_root = rl_root;
        this.context = rl_root.getContext().getApplicationContext();
        this.hsvLatex = hsvLatex;
        ViewAssembleManager.getInstance().resetData();
        ViewAssembleManager.getInstance().addRootLine();
    }

    public void setConfirmView(TextView tvConfirm) {
        this.tvConfirm = tvConfirm;
    }

    public TextView getTvConfirm() {
        return this.tvConfirm;
    }

    public ViewGroup getEditRoot() {
        return this.rl_root;
    }

    public Context getContext() {
        return this.context;
    }

    public HorizontalScrollView getHsvLatex() {
        return this.hsvLatex;
    }

    public void setHsvLatex(HorizontalScrollView hsvLatex) {
        this.hsvLatex = hsvLatex;
    }

    public void setRl_root(FormulaView rl_root) {
        this.rl_root = rl_root;
    }
}
