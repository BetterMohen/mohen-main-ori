package com.tianshaokai.jlatexmath.core;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.StringTokenizer;

/* JADX INFO: loaded from: classes2.dex */
public final class ParseOption {
    public static final Map<String, String> parseMap(String options) {
        HashMap map = new HashMap();
        if (options != null && options.length() != 0) {
            StringTokenizer stringTokenizer = new StringTokenizer(options, LatexConstant.COMMA);
            while (stringTokenizer.hasMoreTokens()) {
                String[] strArrSplit = stringTokenizer.nextToken().trim().split(LatexConstant.EQUAL);
                if (strArrSplit != null) {
                    if (strArrSplit.length == 2) {
                        map.put(strArrSplit[0].trim(), strArrSplit[1].trim());
                    } else if (strArrSplit.length == 1) {
                        map.put(strArrSplit[0].trim(), null);
                    }
                }
            }
        }
        return map;
    }
}
