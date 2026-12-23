package com.mohen.edu.main.svg;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ebensz.widget.inkBrowser.InkBrowser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes.dex */
public class SVGEditorEx extends SVGEditor {
    private Daemon mDaemon;
    private OnStrokesChangedListener mListener;

    public interface OnStrokesChangedListener {
        void onAddStrokes(List<float[]> list);

        void onRraseStrokes(List<float[]> list);
    }

    public SVGEditorEx(Context context) {
        super(context);
    }

    public SVGEditorEx(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public void setOnStrokeChangedListener(OnStrokesChangedListener onStrokesChangedListener) {
        this.mListener = onStrokesChangedListener;
    }

    public void checkStrokeChange() {
        Daemon daemon = this.mDaemon;
        if (daemon != null) {
            synchronized (daemon) {
                this.mDaemon.notifyAll();
            }
        }
    }

    @Override // com.ebensz.widget.InkEditor
    public void setSVGBrowser(InkBrowser inkBrowser) {
        super.setSVGBrowser(inkBrowser);
        if (this.mDaemon == null) {
            Daemon daemon = new Daemon();
            this.mDaemon = daemon;
            daemon.start();
        }
        this.mDaemon.load();
        this.mDaemon.begin();
    }

    @Override // com.ebensz.widget.InkEditor
    public void dispose() {
        super.dispose();
        Daemon daemon = this.mDaemon;
        if (daemon != null) {
            daemon.stop();
            this.mDaemon = null;
        }
    }

    public void updateMyLayout() {
        int[] iArr = new int[2];
        getLocationInWindow(iArr);
        int width = getWidth();
        int height = getHeight();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(width, height, 51);
        layoutParams.leftMargin = iArr[0];
        layoutParams.topMargin = iArr[1] - 1;
        if (this.mCanvasView.getParent() == null) {
            ((FrameLayout) getRootView()).addView(this.mCanvasView, layoutParams);
        } else {
            this.mCanvasView.setLayoutParams(layoutParams);
        }
        this.mCanvasView.measure(View.MeasureSpec.makeMeasureSpec(width, 1073741824), View.MeasureSpec.makeMeasureSpec(height, 1073741824));
        this.mCanvasView.layout(iArr[0], iArr[1], iArr[0] + width, iArr[1] + height);
    }

    class Daemon implements Runnable {
        private String TAG = "SVGEditorDaemon";
        private ExecutorService mExecutor = Executors.newSingleThreadExecutor();
        private List<float[]> mStrokes = new ArrayList();
        private boolean mCheck = false;

        Daemon() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (true) {
                Log.d(this.TAG, "begin...");
                if (this.mCheck) {
                    checkStrokeChange();
                }
                try {
                    Log.d(this.TAG, "wait...");
                    synchronized (this) {
                        wait();
                    }
                } catch (InterruptedException unused) {
                    Log.d(this.TAG, "exit.");
                    return;
                }
            }
        }

        public void start() {
            ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
            this.mExecutor = executorServiceNewSingleThreadExecutor;
            executorServiceNewSingleThreadExecutor.execute(new Thread(this));
            Log.d(this.TAG, "start.");
        }

        public void stop() {
            this.mExecutor.shutdownNow();
            Log.d(this.TAG, "stop.");
        }

        public void load() {
            this.mStrokes.clear();
            List<float[]> allStrokePoints = SVGEditorEx.this.getAllStrokePoints();
            if (allStrokePoints != null) {
                this.mStrokes = allStrokePoints;
            }
        }

        public void begin() {
            this.mCheck = true;
        }

        private void checkStrokeChange() {
            Log.d(this.TAG, "checkStrokeChange.");
            List<float[]> allStrokePoints = SVGEditorEx.this.getAllStrokePoints();
            if (allStrokePoints == null) {
                return;
            }
            List<float[]> listCompareStrokes = compareStrokes(this.mStrokes, allStrokePoints);
            if (listCompareStrokes.size() > 0 && SVGEditorEx.this.mListener != null) {
                SVGEditorEx.this.mListener.onAddStrokes(listCompareStrokes);
            }
            List<float[]> listCompareStrokes2 = compareStrokes(allStrokePoints, this.mStrokes);
            if (listCompareStrokes2.size() > 0 && SVGEditorEx.this.mListener != null) {
                SVGEditorEx.this.mListener.onRraseStrokes(listCompareStrokes2);
            }
            this.mStrokes = allStrokePoints;
        }

        private List<float[]> compareStrokes(List<float[]> list, List<float[]> list2) {
            ArrayList arrayList = new ArrayList();
            for (float[] fArr : list2) {
                if (!exists(list, fArr)) {
                    arrayList.add(fArr);
                }
            }
            return arrayList;
        }

        private boolean exists(List<float[]> list, float[] fArr) {
            Iterator<float[]> it = list.iterator();
            while (it.hasNext()) {
                if (equal(it.next(), fArr)) {
                    return true;
                }
            }
            return false;
        }

        private boolean equal(float[] fArr, float[] fArr2) {
            if (fArr.length != fArr2.length) {
                return false;
            }
            int length = fArr.length;
            for (int i = 0; i < length; i++) {
                if (fArr[i] != fArr2[i]) {
                    return false;
                }
            }
            return true;
        }
    }
}
