package com.tianshaokai.mathkeyboard.utils;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ListView;

/* JADX INFO: loaded from: classes2.dex */
public class ListViewUtils {
    public static void setListViewHeightBasedOnChildren(Activity activity, ListView listView1) {
        BaseAdapter baseAdapter = (BaseAdapter) listView1.getAdapter();
        if (baseAdapter == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = listView1.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(activity.getWindowManager().getDefaultDisplay().getWidth(), Integer.MIN_VALUE);
        int measuredHeight = 0;
        for (int i = 0; i < baseAdapter.getCount(); i++) {
            View view = baseAdapter.getView(i, null, listView1);
            view.measure(iMakeMeasureSpec, 0);
            measuredHeight += view.getMeasuredHeight();
        }
        layoutParams.height = measuredHeight + (listView1.getDividerHeight() * (baseAdapter.getCount() + 1));
        listView1.setLayoutParams(layoutParams);
    }

    public static void setListViewWidthBasedOnChildren(Activity activity, ListView listView1) {
        BaseAdapter baseAdapter = (BaseAdapter) listView1.getAdapter();
        if (baseAdapter == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = listView1.getLayoutParams();
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(activity.getWindowManager().getDefaultDisplay().getWidth(), Integer.MIN_VALUE);
        int measuredWidth = 0;
        for (int i = 0; i < baseAdapter.getCount(); i++) {
            View view = baseAdapter.getView(i, null, listView1);
            view.measure(iMakeMeasureSpec, 0);
            if (measuredWidth < view.getMeasuredWidth()) {
                measuredWidth = view.getMeasuredWidth();
            }
        }
        layoutParams.width = measuredWidth;
        listView1.setLayoutParams(layoutParams);
    }
}
