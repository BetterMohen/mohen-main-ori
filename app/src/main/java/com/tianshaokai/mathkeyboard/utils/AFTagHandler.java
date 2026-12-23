package com.tianshaokai.mathkeyboard.utils;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.Editable;
import android.text.Html;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.ImageSpan;
import android.text.style.TextAppearanceSpan;
import android.view.View;
import com.itextpdf.text.html.HtmlTags;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.lang.reflect.Field;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Locale;
import org.xml.sax.XMLReader;

/* JADX INFO: loaded from: classes2.dex */
public class AFTagHandler implements Html.TagHandler {
    private RichText.OnImgClickListener mImgClickListener;
    private ColorStateList mOriginColors;
    private int startIndex = 0;
    private int stopIndex = 0;
    final HashMap<String, String> attributes = new HashMap<>();
    private long lastClickTime = 0;

    public AFTagHandler(ColorStateList originColors, RichText.OnImgClickListener imgClickListener) {
        this.mOriginColors = originColors;
        this.mImgClickListener = imgClickListener;
    }

    @Override // android.text.Html.TagHandler
    public void handleTag(boolean opening, String tag, Editable output, XMLReader xmlReader) {
        processAttributes(xmlReader);
        if (tag.equalsIgnoreCase("span")) {
            if (opening) {
                startSpan(tag, output, xmlReader);
                return;
            } else {
                endSpan(tag, output, xmlReader);
                this.attributes.clear();
                return;
            }
        }
        if (!tag.toLowerCase(Locale.getDefault()).equals(HtmlTags.IMG) || this.mImgClickListener == null) {
            return;
        }
        int length = output.length();
        int i = length - 1;
        output.setSpan(new ClickableImage(((ImageSpan[]) output.getSpans(i, length, ImageSpan.class))[0].getSource()), i, length, 33);
    }

    public void startSpan(String tag, Editable output, XMLReader xmlReader) {
        this.startIndex = output.length();
    }

    public void endSpan(String tag, Editable output, XMLReader xmlReader) {
        this.stopIndex = output.length();
        String str = this.attributes.get("color");
        String str2 = this.attributes.get("size");
        String str3 = this.attributes.get("style");
        if (!TextUtils.isEmpty(str3)) {
            analysisStyle(this.startIndex, this.stopIndex, output, str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            String str4 = str2.split("px")[0];
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.startsWith("@")) {
            int identifier = Resources.getSystem().getIdentifier(str.substring(1), "color", "android");
            if (identifier != 0) {
                output.setSpan(new ForegroundColorSpan(identifier), this.startIndex, this.stopIndex, 33);
                return;
            }
            return;
        }
        try {
            output.setSpan(new ForegroundColorSpan(Color.parseColor(str)), this.startIndex, this.stopIndex, 33);
        } catch (Exception e) {
            e.printStackTrace();
            reductionFontColor(this.startIndex, this.stopIndex, output);
        }
    }

    private void processAttributes(final XMLReader xmlReader) {
        try {
            Field declaredField = xmlReader.getClass().getDeclaredField("theNewElement");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(xmlReader);
            Field declaredField2 = obj.getClass().getDeclaredField("theAtts");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            Field declaredField3 = obj2.getClass().getDeclaredField("data");
            declaredField3.setAccessible(true);
            String[] strArr = (String[]) declaredField3.get(obj2);
            Field declaredField4 = obj2.getClass().getDeclaredField("length");
            declaredField4.setAccessible(true);
            int iIntValue = ((Integer) declaredField4.get(obj2)).intValue();
            for (int i = 0; i < iIntValue; i++) {
                int i2 = i * 5;
                this.attributes.put(strArr[i2 + 1], strArr[i2 + 4]);
            }
        } catch (Exception unused) {
        }
    }

    private void reductionFontColor(int startIndex, int stopIndex, Editable editable) {
        if (this.mOriginColors != null) {
            editable.setSpan(new TextAppearanceSpan(null, 0, 0, this.mOriginColors, null), startIndex, stopIndex, 33);
        } else {
            editable.setSpan(new ForegroundColorSpan(-13948117), startIndex, stopIndex, 33);
        }
    }

    private void analysisStyle(int startIndex, int stopIndex, Editable editable, String style) {
        String[] strArrSplit = style.split(";");
        HashMap map = new HashMap();
        if (strArrSplit != null) {
            for (String str : strArrSplit) {
                String[] strArrSplit2 = str.split(LatexConstant.Colon);
                if (strArrSplit2 != null && strArrSplit2.length == 2) {
                    map.put(strArrSplit2[0].trim(), strArrSplit2[1].trim());
                }
            }
        }
        String str2 = (String) map.get("color");
        String str3 = (String) map.get(HtmlTags.FONTSIZE);
        if (!TextUtils.isEmpty(str3)) {
            String str4 = str3.split("px")[0];
        }
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        if (str2.startsWith("@")) {
            int identifier = Resources.getSystem().getIdentifier(str2.substring(1), "color", "android");
            if (identifier != 0) {
                editable.setSpan(new ForegroundColorSpan(identifier), startIndex, stopIndex, 33);
                return;
            }
            return;
        }
        try {
            editable.setSpan(new ForegroundColorSpan(Color.parseColor(str2)), startIndex, stopIndex, 33);
        } catch (Exception e) {
            e.printStackTrace();
            reductionFontColor(startIndex, stopIndex, editable);
        }
    }

    private class ClickableImage extends ClickableSpan {
        private String url;

        public ClickableImage(String url) {
            this.url = url;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            long timeInMillis = Calendar.getInstance().getTimeInMillis();
            if (timeInMillis - AFTagHandler.this.lastClickTime > 2000) {
                AFTagHandler.this.lastClickTime = timeInMillis;
                if (AFTagHandler.this.mImgClickListener != null) {
                    AFTagHandler.this.mImgClickListener.onImgClick(this.url);
                }
            }
        }
    }
}
