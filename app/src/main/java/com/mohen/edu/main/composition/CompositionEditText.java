package com.mohen.edu.main.composition;

import android.content.Context;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;

/* JADX INFO: loaded from: classes.dex */
public class CompositionEditText extends EditText {
    public CompositionEditText(Context context) {
        super(context);
    }

    public CompositionEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CompositionEditText(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        return new mInputConnecttion(super.onCreateInputConnection(editorInfo), false);
    }
}
