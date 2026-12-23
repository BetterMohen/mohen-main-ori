package com.mohen.edu.main.video.tan;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes2.dex */
public class DanmakuViewFactory {
    public static DanmakuView createDanmakuView(Context context) {
        return (DanmakuView) LayoutInflater.from(context).inflate(R.layout.danmaku_view, (ViewGroup) null, false);
    }

    public static DanmakuView createDanmakuView(Context context, ViewGroup viewGroup) {
        return (DanmakuView) LayoutInflater.from(context).inflate(R.layout.danmaku_view, viewGroup, false);
    }
}
