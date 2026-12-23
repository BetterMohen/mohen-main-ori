package com.tianshaokai.mathkeyboard.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.util.Log;
import android.widget.TextView;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import java.util.HashMap;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes2.dex */
public class AFImageGetter implements Html.ImageGetter {
    private final String TAG;
    private HashMap<String, Bitmap> bitmapMap;
    private AFCallback callback;
    private Context context;
    private int count;
    private Bitmap defaultBitmap;
    private HashMap<String, String> imageMap;
    private int imgTagCount;
    private boolean isDownload;
    private boolean isRefresh;
    private int maxWidth;

    /* JADX INFO: renamed from: r */
    private RichText f738r;
    private TextView textView;
    private URLDrawable urlDrawable;

    private void loadByGlide(final String source, final boolean is2Px) {
    }

    private void loadDefaultBitmap() {
    }

    static /* synthetic */ int access$008(AFImageGetter aFImageGetter) {
        int i = aFImageGetter.count;
        aFImageGetter.count = i + 1;
        return i;
    }

    public AFImageGetter(Context context, TextView textView, int margin, boolean isDownload) {
        this(context, null, textView, null, margin, isDownload, null);
    }

    public AFImageGetter(Context context, TextView textView, HashMap<String, String> imageMap, int margin, boolean isDownload, AFCallback callback) {
        this(context, null, textView, imageMap, margin, isDownload, callback);
    }

    public AFImageGetter(Context context, RichText r, TextView textView, HashMap<String, String> imageMap, int margin, boolean isDownload, AFCallback callback) {
        this.TAG = "AFImageGetter";
        this.urlDrawable = null;
        this.imageMap = null;
        this.imgTagCount = 0;
        this.count = 0;
        this.defaultBitmap = null;
        this.isRefresh = false;
        this.bitmapMap = new HashMap<>();
        this.textView = textView;
        this.f738r = r;
        this.context = context;
        this.imageMap = imageMap;
        this.callback = callback;
        this.isDownload = isDownload;
        this.maxWidth = DisplayUtils.getScreenWidth(context) - margin;
        if (r != null) {
            this.isRefresh = false;
            this.count = 0;
            this.imgTagCount = StringUtil.appearNumber(r.getRichText(), "<img");
        }
        recycleBitmapMap();
    }

    @Override // android.text.Html.ImageGetter
    public Drawable getDrawable(final String source) {
        RichText richText;
        RichText richText2;
        this.urlDrawable = new URLDrawable();
        try {
            boolean z = false;
            if (!source.startsWith(HttpHost.DEFAULT_SCHEME_NAME)) {
                if (source.matches("data:image.*base64.*")) {
                    Log.d("AFImageGetter", "--->加载base64图片：" + source);
                    z = true;
                }
                loadLocalBitmap(source, source, z);
                int i = this.count + 1;
                this.count = i;
                if (i == this.imgTagCount && (richText2 = this.f738r) != null && this.isRefresh) {
                    richText2.refresh();
                }
                return this.urlDrawable;
            }
            if (this.isDownload) {
                final String strSubstring = source.substring(source.lastIndexOf("/") + 1);
                final String packageDCIMPath = FileUtil.getPackageDCIMPath(this.context);
                String str = packageDCIMPath + "/" + strSubstring;
                final File file = new File(str);
                if (file.exists()) {
                    loadLocalBitmap(source, str, true);
                    int i2 = this.count + 1;
                    this.count = i2;
                    if (i2 == this.imgTagCount && (richText = this.f738r) != null && this.isRefresh) {
                        richText.refresh();
                    }
                } else {
                    this.isRefresh = true;
                    loadDefaultBitmap();
                    if (this.callback == null) {
                        this.callback = new AFCallback<String>() { // from class: com.tianshaokai.mathkeyboard.utils.AFImageGetter.1
                            @Override // com.tianshaokai.mathkeyboard.utils.AFCallback
                            public void onProcess(int i3) {
                            }

                            @Override // com.tianshaokai.mathkeyboard.utils.AFCallback
                            public void onStart(String uuid) {
                                Log.d("AFImageGetter", "开始缓冲" + packageDCIMPath + "/" + strSubstring);
                            }

                            @Override // com.tianshaokai.mathkeyboard.utils.CallbackBase
                            public void onSuccess(String s) {
                                Log.d("AFImageGetter", "下载完成" + packageDCIMPath + "/" + strSubstring);
                                AFImageGetter.access$008(AFImageGetter.this);
                                if (AFImageGetter.this.count != AFImageGetter.this.imgTagCount || AFImageGetter.this.f738r == null) {
                                    return;
                                }
                                AFImageGetter.this.f738r.refresh();
                                AFImageGetter.this.isRefresh = false;
                            }

                            @Override // com.tianshaokai.mathkeyboard.utils.CallbackBase
                            public void onFailed(String s) {
                                Log.e("AFImageGetter", "下载失败");
                                try {
                                    file.delete();
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        };
                    }
                }
            } else {
                loadByGlide(source, false);
            }
            return this.urlDrawable;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void loadLocalBitmap(String source, String fullPath, boolean is2Px) {
        Bitmap bitmapLoadBitmap = BitmapUtil.loadBitmap(this.context, fullPath);
        HashMap<String, String> map = this.imageMap;
        if (map != null) {
            String str = map.get(source);
            if (!TextUtils.isEmpty(str)) {
                String[] strArrSplit = str.split(LatexConstant.COMMA);
                if (strArrSplit != null && strArrSplit.length == 2 && !TextUtils.isEmpty(strArrSplit[0]) && !TextUtils.isEmpty(strArrSplit[1])) {
                    int iDp2px = DisplayUtils.dp2px(this.context, Float.parseFloat(strArrSplit[0]));
                    int iDp2px2 = DisplayUtils.dp2px(this.context, Float.parseFloat(strArrSplit[1]));
                    int i = this.maxWidth;
                    if (iDp2px > i) {
                        iDp2px = i;
                    }
                    this.urlDrawable.bitmap = BitmapUtil.scaleImage(bitmapLoadBitmap, iDp2px, iDp2px2);
                    setTextBitmap(source, this.urlDrawable.bitmap);
                    return;
                }
                getBitmap(source, is2Px, bitmapLoadBitmap);
                return;
            }
            getBitmap(source, is2Px, bitmapLoadBitmap);
            return;
        }
        getBitmap(source, is2Px, bitmapLoadBitmap);
    }

    private void getBitmap(String source, boolean is2Px, Bitmap originBitmap) {
        if (is2Px) {
            int iDp2px = DisplayUtils.dp2px(this.context, originBitmap.getWidth());
            int i = this.maxWidth;
            if (iDp2px > i) {
                iDp2px = i;
            }
            this.urlDrawable.bitmap = BitmapUtil.scaleImage(originBitmap, iDp2px, DisplayUtils.dp2px(this.context, originBitmap.getHeight()));
        } else {
            int width = originBitmap.getWidth();
            int i2 = this.maxWidth;
            if (width > i2) {
                this.urlDrawable.bitmap = BitmapUtil.scaleImage(originBitmap, i2, originBitmap.getHeight());
            } else {
                this.urlDrawable.bitmap = originBitmap;
            }
        }
        setTextBitmap(source, this.urlDrawable.bitmap);
    }

    private void setTextBitmap(String source, Bitmap bitmap) {
        if (bitmap != null) {
            this.urlDrawable.setBounds(0, 0, bitmap.getWidth(), bitmap.getHeight());
            this.textView.invalidate();
            TextView textView = this.textView;
            textView.setText(textView.getText());
        }
        addBitmap(source, bitmap);
    }

    public class URLDrawable extends BitmapDrawable {
        public Bitmap bitmap;

        public URLDrawable() {
        }

        @Override // android.graphics.drawable.BitmapDrawable, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            super.draw(canvas);
            Bitmap bitmap = this.bitmap;
            if (bitmap != null) {
                try {
                    canvas.drawBitmap(bitmap, 0.0f, 0.0f, getPaint());
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public void recycleBitmap() {
        this.textView = null;
        this.context = null;
        URLDrawable uRLDrawable = this.urlDrawable;
        if (uRLDrawable != null && uRLDrawable.bitmap != null) {
            this.urlDrawable.bitmap.recycle();
            this.urlDrawable.bitmap = null;
        }
        this.urlDrawable = null;
        Bitmap bitmap = this.defaultBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.defaultBitmap = null;
        }
        recycleBitmapMap();
    }

    private void recycleBitmapMap() {
        HashMap<String, Bitmap> map = this.bitmapMap;
        if (map == null || map.size() <= 0) {
            return;
        }
        for (Bitmap bitmap : this.bitmapMap.values()) {
            if (bitmap != null) {
                bitmap.recycle();
            }
        }
        this.bitmapMap.clear();
        this.bitmapMap = null;
    }

    private void addBitmap(String key, Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        if (this.bitmapMap == null) {
            this.bitmapMap = new HashMap<>();
        }
        if (this.bitmapMap.containsKey(key)) {
            key = key + "/" + UUIDUtil.generator();
        }
        this.bitmapMap.put(key, bitmap);
    }
}
