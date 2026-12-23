package com.tianshaokai.mathkeyboard.utils;

import com.itextpdf.text.html.HtmlTags;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.HashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Attributes;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes2.dex */
public class HtmlUtil {
    public static HashMap<String, String> getImgWidthHeightByHtmlStr(String htmlStr) {
        HashMap<String, String> map = new HashMap<>();
        for (Element element : Jsoup.parse(htmlStr).select(HtmlTags.IMG)) {
            Attributes attributes = element.attributes();
            String str = "";
            if (attributes != null) {
                String strReplaceAll = attributes.get("style").replaceAll(" ", "");
                Matcher matcher = Pattern.compile("width:([0-9]+)", 34).matcher(strReplaceAll);
                str = matcher.find() ? "" + matcher.group(1) : "";
                Matcher matcher2 = Pattern.compile("height:([0-9]+)", 34).matcher(strReplaceAll);
                if (matcher2.find()) {
                    str = str + LatexConstant.COMMA + matcher2.group(1);
                }
            }
            map.put(element.attr(HtmlTags.SRC), str);
        }
        return map;
    }
}
