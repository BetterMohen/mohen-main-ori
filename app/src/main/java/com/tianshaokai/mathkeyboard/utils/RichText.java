package com.tianshaokai.mathkeyboard.utils;

import android.content.Context;
import android.text.Html;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.util.Log;
import android.widget.TextView;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class RichText {
    private static final String TAG = "RichText";
    private Context context;
    private AFImageGetter imageGetter;
    private OnImgClickListener imgClickListener;
    private boolean imgClickable;
    private boolean isDownload;
    private boolean isResize;
    private int margin;
    private String richText;
    private String tag;
    private AFTagHandler tagHandler;
    private TextView textView;

    public interface OnImgClickListener {
        void onImgClick(String filePath);
    }

    private RichText(boolean isResize, boolean isDownload) {
        this.margin = 100;
        this.isResize = isResize;
        this.isDownload = isDownload;
    }

    private RichText() {
        this(false, true);
    }

    public static RichText fromHtml(String richText) {
        RichText richText2 = new RichText();
        richText2.richText = richText;
        return richText2;
    }

    public RichText with(Context context) {
        this.context = context;
        return this;
    }

    public RichText isResize(boolean isResize) {
        this.isResize = isResize;
        return this;
    }

    public RichText isDownload(boolean isDownload) {
        this.isDownload = isDownload;
        return this;
    }

    public RichText setImgClickable(boolean imgClickable) {
        this.imgClickable = imgClickable;
        return this;
    }

    public RichText setImgClickListener(OnImgClickListener imgClickListener) {
        this.imgClickListener = imgClickListener;
        return this;
    }

    public RichText setMargin(int margin) {
        this.margin = margin;
        return this;
    }

    public RichText setTag(String tag) {
        this.tag = tag;
        return this;
    }

    public RichText into(TextView textView, AFCallback callback) {
        this.textView = textView;
        if (TextUtils.isEmpty(this.tag)) {
            this.tag = this.context.getClass().getName();
        }
        RichTextManager.bind(this.tag, this);
        if (this.imgClickable) {
            this.textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
        HashMap<String, String> imgWidthHeightByHtmlStr = this.isResize ? HtmlUtil.getImgWidthHeightByHtmlStr(this.richText) : null;
        AFImageGetter aFImageGetter = this.imageGetter;
        if (aFImageGetter != null) {
            aFImageGetter.recycleBitmap();
        }
        try {
            this.imageGetter = new AFImageGetter(this.context, this, textView, imgWidthHeightByHtmlStr, this.margin, this.isDownload, callback);
        } catch (OutOfMemoryError e) {
            e.printStackTrace();
        }
        AFTagHandler aFTagHandler = new AFTagHandler(textView.getTextColors(), this.imgClickListener);
        this.tagHandler = aFTagHandler;
        textView.setText(Html.fromHtml(this.richText, this.imageGetter, aFTagHandler));
        textView.setText(Html.fromHtml(this.richText, this.imageGetter, this.tagHandler));
        return this;
    }

    public String getId() {
        TextView textView = this.textView;
        if (textView != null) {
            return String.valueOf(textView.hashCode());
        }
        return UUIDUtil.generator();
    }

    public String getRichText() {
        return this.richText;
    }

    public void release() {
        AFImageGetter aFImageGetter = this.imageGetter;
        if (aFImageGetter != null) {
            aFImageGetter.recycleBitmap();
            this.imageGetter = null;
        }
        this.textView = null;
        this.context = null;
    }

    public void refresh() {
        if (this.textView == null) {
            Log.d(TAG, "--->textView 为空");
        } else {
            Log.d(TAG, "--->RichText 刷新");
            this.textView.setText(Html.fromHtml(this.richText, this.imageGetter, this.tagHandler));
        }
    }
}
