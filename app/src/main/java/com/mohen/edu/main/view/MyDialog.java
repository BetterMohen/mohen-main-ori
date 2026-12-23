package com.mohen.edu.main.view;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;

/* JADX INFO: loaded from: classes2.dex */
public class MyDialog extends AlertDialog {
    public MyDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    public MyDialog(Context context, int i) {
        super(context, i);
    }

    public MyDialog(Context context) {
        super(context);
    }
}
