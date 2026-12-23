package com.mohen.practice.utils;

import com.mohen.practice.cfg.Config;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import org.apache.http.message.TokenParser;

/* JADX INFO: loaded from: classes2.dex */
public class StringUtils {
    public static String escapeQueryChars(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char cCharAt = s.charAt(i);
            if (cCharAt == '\\' || cCharAt == '\'' || cCharAt == '\"') {
                sb.append(TokenParser.ESCAPE);
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    public static String forStandJson(String data) {
        return data.replace("\\", "").replace("\"[", LatexConstant.Bracket_Left).replace("]\"", LatexConstant.Bracket_Right).replace("\"{", LatexConstant.Brace_Left).replace("}\"", "}").replace("'", "`");
    }

    public static String getPorviderString() {
        return Config.debug ? "com.mohen.practice.fileprovider.debug" : "com.mohen.practice.fileprovider";
    }
}
