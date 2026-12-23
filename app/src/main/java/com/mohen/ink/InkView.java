package com.mohen.ink;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class InkView extends View {
    private static String TAG = "InkCanvas";
    private boolean allowUseFinger;
    private Bitmap backgroundBitmap;
    private InkBackgroundStyle backgroundStyle;
    private boolean isEditable;
    private OnDrawListener mDrawListener;
    private MakeThrumbListener mThrumbListener;
    private InkPresenter presenter;
    private static InkInputMode inputMode = InkInputMode.INKING;
    private static List<WeakReference<InkView>> inkViews = new ArrayList();

    public interface MakeThrumbListener {
        void end(String str);
    }

    public interface OnDrawListener {
        void down();

        void end(boolean z);

        void move();
    }

    public void setOnDrawListener(OnDrawListener onDrawListener) {
        this.mDrawListener = onDrawListener;
    }

    public void setOnMakeThrumbListener(MakeThrumbListener makeThrumbListener) {
        this.mThrumbListener = makeThrumbListener;
    }

    public void setAllowUseFinger(boolean z) {
        this.allowUseFinger = z;
    }

    public InkView(Context context) {
        super(context);
        this.allowUseFinger = true;
        this.isEditable = true;
        this.backgroundStyle = InkBackgroundStyle.NONE;
        inkViews.add(new WeakReference<>(this));
    }

    public InkView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.allowUseFinger = true;
        this.isEditable = true;
        this.backgroundStyle = InkBackgroundStyle.NONE;
        inkViews.add(new WeakReference<>(this));
    }

    public InkView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.allowUseFinger = true;
        this.isEditable = true;
        this.backgroundStyle = InkBackgroundStyle.NONE;
        inkViews.add(new WeakReference<>(this));
    }

    public InkPresenter getPresenter() {
        if (this.presenter == null) {
            Log.d(TAG, "[Method] getPresenter. Create instance of InkPresenter.");
            this.presenter = new InkPresenter(this, getWidth(), getHeight());
        }
        return this.presenter;
    }

    public static InkInputMode getMode() {
        return inputMode;
    }

    public static void setMode(InkInputMode inkInputMode) {
        inputMode = inkInputMode;
        Iterator<WeakReference<InkView>> it = inkViews.iterator();
        while (it.hasNext()) {
            InkView inkView = it.next().get();
            if (inkView != null) {
                inkView.getPresenter().setInputMode(inkInputMode);
            }
        }
    }

    public void setStrokeWidth(float f) {
        getPresenter().setStrokeWidth(f);
    }

    public void setStrokeColor(int i) {
        getPresenter().setStrokeColor(i);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.isEditable) {
            return false;
        }
        if (this.allowUseFinger || motionEvent.getToolType(0) != 1) {
            return getPresenter().onTouchEvent(motionEvent, this.mDrawListener);
        }
        return false;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        Log.d("johnson", "InkView onSizeChanged:w=" + i + ", h=" + i2 + ", oldw=" + i3 + ", oldh=" + i4);
        super.onSizeChanged(i, i2, i3, i4);
        setBackgroundBitmap(null);
        getPresenter().onSizeChanged(i, i2, i3, i4);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        Bitmap backgroundBitmap = getBackgroundBitmap();
        if (backgroundBitmap != null) {
            canvas.drawBitmap(backgroundBitmap, 0.0f, 0.0f, (Paint) null);
        }
        if (getPresenter().getBitmap() != null) {
            canvas.drawBitmap(getPresenter().getBitmap(), 0.0f, 0.0f, (Paint) null);
        }
        super.onDraw(canvas);
    }

    public void startPlayback() {
        getPresenter().startPlayback();
    }

    public void addStroke(InkStroke inkStroke) {
        if (inkStroke == null) {
            return;
        }
        getPresenter().addStroke(inkStroke);
    }

    public void addStrokes(List<InkStroke> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        Iterator<InkStroke> it = list.iterator();
        while (it.hasNext()) {
            getPresenter().addStroke(it.next());
        }
    }

    public void drawStrokes() {
        getPresenter().drawStrokes();
    }

    public void addStrokeData(byte[] bArr) {
        getPresenter().addStrokeData(bArr);
    }

    public byte[] getStrokeData() {
        return getPresenter().getStrokeData();
    }

    public String getStrokeSize() {
        List<InkStroke> strokeList = getPresenter().getStrokeList();
        float f = 0.0f;
        float f2 = 0.0f;
        for (int i = 0; i < strokeList.size(); i++) {
            List<InkPoint> inkPoints = strokeList.get(i).getInkPoints();
            for (int i2 = 0; i2 < inkPoints.size(); i2++) {
                if (f < inkPoints.get(i2).x) {
                    f = inkPoints.get(i2).x;
                }
                if (f2 < inkPoints.get(i2).y) {
                    f2 = inkPoints.get(i2).y;
                }
            }
            inkPoints.clear();
        }
        strokeList.clear();
        return ((int) f) + "@" + ((int) f2);
    }

    public Rect getStrokeEdge() {
        List<InkStroke> strokeList = getPresenter().getStrokeList();
        float f = Float.MAX_VALUE;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = Float.MAX_VALUE;
        for (int i = 0; i < strokeList.size(); i++) {
            List<InkPoint> inkPoints = strokeList.get(i).getInkPoints();
            for (int i2 = 0; i2 < inkPoints.size(); i2++) {
                if (f2 < inkPoints.get(i2).x) {
                    f2 = inkPoints.get(i2).x;
                }
                if (f3 < inkPoints.get(i2).y) {
                    f3 = inkPoints.get(i2).y;
                }
                if (f > inkPoints.get(i2).x) {
                    f = inkPoints.get(i2).x;
                }
                if (f4 > inkPoints.get(i2).y) {
                    f4 = inkPoints.get(i2).y;
                }
            }
            inkPoints.clear();
        }
        strokeList.clear();
        return new Rect((int) f, (int) f4, (int) f2, (int) f3);
    }

    public void setUserId(String str) {
        getPresenter().setUserId(str);
    }

    public static boolean isMohenLocus(String str) {
        File file = new File(str);
        if (!file.exists()) {
            return false;
        }
        try {
            byte[] bArr = new byte[5];
            FileInputStream fileInputStream = new FileInputStream(file);
            fileInputStream.read(bArr, 0, 5);
            fileInputStream.close();
            return Arrays.equals(bArr, InkDataCodec.MOHEN_MAGIC_CODE);
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public boolean isEmpty() {
        return getPresenter().isEmpty();
    }

    public void clear() {
        getPresenter().clear();
    }

    public boolean load(String str) {
        List<InkStroke> listDecodeContentsOfFile = InkDataCodec.decodeContentsOfFile(str);
        if (listDecodeContentsOfFile == null || listDecodeContentsOfFile.size() == 0) {
            return false;
        }
        getPresenter().setStrokes(listDecodeContentsOfFile);
        return true;
    }

    public boolean load(byte[] bArr) {
        List<InkStroke> listDecodeData = InkDataCodec.decodeData(bArr);
        if (listDecodeData == null || listDecodeData.size() == 0) {
            return false;
        }
        getPresenter().setStrokes(listDecodeData);
        return true;
    }

    public boolean load(String str, float f) throws Throwable {
        List<InkStroke> listDecodeContentsOfFile = InkDataCodec.decodeContentsOfFile(str, f);
        if (listDecodeContentsOfFile == null || listDecodeContentsOfFile.size() == 0) {
            return false;
        }
        getPresenter().setStrokes(listDecodeContentsOfFile);
        return true;
    }

    public boolean load(byte[] bArr, float f) {
        List<InkStroke> listDecodeData = InkDataCodec.decodeData(bArr, f);
        if (listDecodeData == null || listDecodeData.size() == 0) {
            return false;
        }
        getPresenter().setStrokes(listDecodeData);
        return true;
    }

    public boolean load(String str, byte[] bArr, float f) throws Throwable {
        List<InkStroke> listDecodeContentsOfFile = InkDataCodec.decodeContentsOfFile(str);
        if (listDecodeContentsOfFile == null || listDecodeContentsOfFile.size() == 0) {
            return false;
        }
        getPresenter().setStrokes(listDecodeContentsOfFile);
        List<InkStroke> listDecodeData = InkDataCodec.decodeData(bArr, f);
        if (listDecodeData != null && listDecodeData.size() != 0) {
            getPresenter().addStrokes(listDecodeData);
        }
        return true;
    }

    public boolean save(String str) {
        Log.d("johnson", "save " + str);
        if (str == null) {
            return false;
        }
        byte[] strokeData = getStrokeData();
        Log.d("johnson", "will save ink " + strokeData.length);
        if (strokeData != null && strokeData.length != 0) {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                fileOutputStream.write(strokeData);
                fileOutputStream.close();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }

    public boolean saveThumb(String str) {
        Bitmap bitmap = getPresenter().getBitmap();
        if (bitmap == null) {
            return false;
        }
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, true);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str)));
            bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
            bufferedOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean saveInkSizeThrumb(String str, String str2) throws Throwable {
        Bitmap inkThrumbBitmap = getPresenter().getInkThrumbBitmap(str);
        if (inkThrumbBitmap == null) {
            return false;
        }
        Bitmap bitmapCopy = inkThrumbBitmap.copy(Bitmap.Config.ARGB_8888, true);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str2)));
            bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
            bufferedOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        MakeThrumbListener makeThrumbListener = this.mThrumbListener;
        if (makeThrumbListener != null) {
            makeThrumbListener.end(str2);
        }
        return false;
    }

    public boolean saveInkSizeThrumb(byte[] bArr, String str) {
        Bitmap inkThrumbBitmap = getPresenter().getInkThrumbBitmap(bArr);
        if (inkThrumbBitmap == null) {
            return false;
        }
        Bitmap bitmapCopy = inkThrumbBitmap.copy(Bitmap.Config.ARGB_8888, true);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str)));
            bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
            bufferedOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        MakeThrumbListener makeThrumbListener = this.mThrumbListener;
        if (makeThrumbListener != null) {
            makeThrumbListener.end(str);
        }
        return false;
    }

    public boolean saveInkSizeThrumb(byte[] bArr, String str, float f) {
        Bitmap inkThrumbBitmap = getPresenter().getInkThrumbBitmap(bArr, f);
        if (inkThrumbBitmap == null) {
            return false;
        }
        Bitmap bitmapCopy = inkThrumbBitmap.copy(Bitmap.Config.ARGB_8888, true);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str)));
            bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
            bufferedOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        MakeThrumbListener makeThrumbListener = this.mThrumbListener;
        if (makeThrumbListener != null) {
            makeThrumbListener.end(str);
        }
        return false;
    }

    public int getInitThrumbHeight(byte[] bArr) {
        int[] inkSize = InkDataCodec.getInkSize(bArr);
        return inkSize[3] - inkSize[1];
    }

    public boolean saveInkSizeThrumb(String str, byte[] bArr, float f, String str2, int i, int i2) throws Throwable {
        Bitmap inkThrumbBitmap = getPresenter().getInkThrumbBitmap(str, bArr, f, i, i2);
        if (inkThrumbBitmap == null) {
            return false;
        }
        Bitmap bitmapCopy = inkThrumbBitmap.copy(Bitmap.Config.ARGB_8888, true);
        try {
            BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(str2)));
            bitmapCopy.compress(Bitmap.CompressFormat.PNG, 100, bufferedOutputStream);
            bufferedOutputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        MakeThrumbListener makeThrumbListener = this.mThrumbListener;
        if (makeThrumbListener != null) {
            makeThrumbListener.end(str2);
        }
        return false;
    }

    public boolean isModify() {
        return getPresenter().getIsModified();
    }

    public void setAllowEdit(boolean z) {
        this.isEditable = z;
    }

    public void rebackLocus() {
        startPlayback();
    }

    public InkBackgroundStyle getBackgroundStyle() {
        return this.backgroundStyle;
    }

    public void setBackgroundStyle(InkBackgroundStyle inkBackgroundStyle) {
        this.backgroundStyle = inkBackgroundStyle;
        this.backgroundBitmap = null;
        invalidate();
    }

    /* JADX INFO: renamed from: com.mohen.ink.InkView$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mohen$ink$InkBackgroundStyle;

        static {
            int[] iArr = new int[InkBackgroundStyle.values().length];
            $SwitchMap$com$mohen$ink$InkBackgroundStyle = iArr;
            try {
                iArr[InkBackgroundStyle.LINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mohen$ink$InkBackgroundStyle[InkBackgroundStyle.ENGLISH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mohen$ink$InkBackgroundStyle[InkBackgroundStyle.RECTANGLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$mohen$ink$InkBackgroundStyle[InkBackgroundStyle.MATTS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public Bitmap getBackgroundBitmap() {
        if (this.backgroundBitmap == null) {
            int i = AnonymousClass1.$SwitchMap$com$mohen$ink$InkBackgroundStyle[getBackgroundStyle().ordinal()];
            if (i == 1) {
                this.backgroundBitmap = InkBackgroundBitmap.line(getWidth(), getHeight());
            } else if (i == 2) {
                this.backgroundBitmap = InkBackgroundBitmap.english(getWidth(), getHeight());
            } else if (i == 3) {
                this.backgroundBitmap = InkBackgroundBitmap.rectangle(getWidth(), getHeight());
            } else if (i == 4) {
                this.backgroundBitmap = InkBackgroundBitmap.matts(getWidth(), getHeight());
            } else {
                this.backgroundBitmap = null;
            }
        }
        return this.backgroundBitmap;
    }

    public void setBackgroundBitmap(Bitmap bitmap) {
        this.backgroundBitmap = bitmap;
    }
}
