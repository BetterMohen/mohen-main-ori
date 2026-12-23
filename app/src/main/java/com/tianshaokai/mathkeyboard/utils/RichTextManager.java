package com.tianshaokai.mathkeyboard.utils;

import android.util.Log;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class RichTextManager {
    private static final String TAG = "RichTextManager";
    private static final HashMap<String, HashMap<String, RichText>> instances = new HashMap<>();

    public static void bind(String tag, RichText richText) {
        HashMap<String, HashMap<String, RichText>> map = instances;
        HashMap<String, RichText> map2 = map.get(tag);
        if (map2 == null || map2.size() == 0) {
            map2 = new HashMap<>();
            map.put(tag, map2);
        }
        if (map2.containsKey(richText.getId())) {
            Log.d(TAG, "bind--->该" + richText.getId() + "对应的RichText已存在集合，先释放资源并移除，再绑定新的");
            RichText richText2 = map2.get(richText.getId());
            if (richText2 != null) {
                richText2.release();
            }
            map2.remove(richText.getId());
        }
        map2.put(richText.getId(), richText);
    }

    public static void clear(String tag) {
        Log.d(TAG, "clear--->清除tag绑定的所有RichText，并释放所有的图片缓存，tag：" + tag);
        HashMap<String, RichText> map = instances.get(tag);
        if (map != null) {
            for (RichText richText : map.values()) {
                if (richText != null) {
                    richText.release();
                }
            }
        } else {
            Log.d(TAG, "clear--->该tag绑定的RichText集合为空,tag：" + tag);
        }
        instances.remove(tag);
    }

    public static void release() {
        Log.d(TAG, "release--->释放所有tag绑定的RichText资源");
        for (HashMap<String, RichText> map : instances.values()) {
            if (map != null) {
                for (RichText richText : map.values()) {
                    if (richText != null) {
                        richText.release();
                    }
                }
                map.clear();
            }
        }
        instances.clear();
    }
}
