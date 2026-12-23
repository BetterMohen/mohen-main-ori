package org.apache.commons.text.similarity;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
final class Counter {
    private Counter() {
    }

    /* JADX INFO: renamed from: of */
    public static Map<CharSequence, Integer> m179of(CharSequence[] charSequenceArr) {
        HashMap map = new HashMap();
        for (CharSequence charSequence : charSequenceArr) {
            if (map.containsKey(charSequence)) {
                map.put(charSequence, Integer.valueOf(((Integer) map.get(charSequence)).intValue() + 1));
            } else {
                map.put(charSequence, 1);
            }
        }
        return map;
    }
}
