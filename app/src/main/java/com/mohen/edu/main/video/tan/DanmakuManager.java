package com.mohen.edu.main.video.tan;

import android.content.Context;
import android.graphics.Color;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class DanmakuManager {
    public static final int RESULT_FULL_POOL = 2;
    public static final int RESULT_NULL_ROOT_VIEW = 1;
    public static final int RESULT_OK = 0;
    private static final String TAG = "DanmakuManager";
    public static final int TOO_MANY_DANMAKU = 2;
    private static DanmakuManager sInstance;
    private Config mConfig;
    private WeakReference<FrameLayout> mDanmakuContainer;
    private DanmakuViewPool mDanmakuViewPool;
    private boolean mInit = false;
    private DanmakuPositionCalculator mPositionCal;

    public class Config {
        private int durationBottom;
        private int durationScroll;
        private int durationTop;
        private int maxScrollLine;
        private int textSizeNormal;
        private int textSizeSmall;

        public Config() {
        }

        public int getTextSizeNormal() {
            if (this.textSizeNormal == 0) {
                this.textSizeNormal = ScreenUtil.autoWidth(40);
            }
            return this.textSizeNormal;
        }

        @Deprecated
        public void setTextSizeNormal(int i) {
            this.textSizeNormal = i;
        }

        @Deprecated
        public int getTextSizeSmall() {
            if (this.textSizeNormal == 0) {
                this.textSizeNormal = ScreenUtil.autoWidth(28);
            }
            return this.textSizeSmall;
        }

        @Deprecated
        public void setTextSizeSmall(int i) {
            this.textSizeSmall = i;
        }

        public int getDurationScroll() {
            if (this.durationScroll == 0) {
                this.durationScroll = 10000;
            }
            return this.durationScroll;
        }

        public void setDurationScroll(int i) {
            this.durationScroll = i;
        }

        public int getDurationTop() {
            if (this.durationTop == 0) {
                this.durationTop = 5000;
            }
            return this.durationTop;
        }

        public void setDurationTop(int i) {
            this.durationTop = i;
        }

        public int getDurationBottom() {
            if (this.durationBottom == 0) {
                this.durationBottom = 5000;
            }
            return this.durationBottom;
        }

        public void setDurationBottom(int i) {
            this.durationBottom = i;
        }

        public int getMaxDanmakuLine() {
            if (this.maxScrollLine == 0) {
                this.maxScrollLine = 12;
            }
            return this.maxScrollLine;
        }

        public void setMaxScrollLine(int i) {
            this.maxScrollLine = i;
        }
    }

    private class DanmakuPositionCalculator {
        boolean[] bottom;
        List<DanmakuView> lastOnesOnEachLine = new ArrayList();
        private int lineHeight;
        private int parentHeight;
        private int parentWidth;
        boolean[] top;

        DanmakuPositionCalculator() {
            this.lineHeight = (int) (((double) DanmakuManager.this.getConfig().getTextSizeNormal()) * 1.35d);
            this.parentWidth = ((FrameLayout) DanmakuManager.this.mDanmakuContainer.get()).getWidth();
            this.parentHeight = ((FrameLayout) DanmakuManager.this.mDanmakuContainer.get()).getHeight();
            L.d(DanmakuManager.TAG, "DanmakuPositionCalculator: lineHeight = " + this.lineHeight);
            int maxDanmakuLine = DanmakuManager.this.getConfig().getMaxDanmakuLine();
            this.top = new boolean[maxDanmakuLine];
            this.bottom = new boolean[maxDanmakuLine];
        }

        int getY(DanmakuView danmakuView) {
            int i = AnonymousClass1.$SwitchMap$com$mohen$edu$main$video$tan$Danmaku$Mode[danmakuView.getDanmaku().mode.ordinal()];
            if (i == 1) {
                return getScrollY(danmakuView);
            }
            if (i == 2) {
                return getTopY(danmakuView);
            }
            if (i != 3) {
                return -1;
            }
            return getBottomY(danmakuView);
        }

        int getTopY(DanmakuView danmakuView) {
            final int i = 0;
            while (true) {
                boolean[] zArr = this.top;
                if (i >= zArr.length) {
                    return -1;
                }
                if (!zArr[i]) {
                    zArr[i] = true;
                    danmakuView.addOnExitListener(new DanmakuView.OnExitListener() { // from class: com.mohen.edu.main.video.tan.DanmakuManager.DanmakuPositionCalculator.1
                        @Override // com.mohen.edu.main.video.tan.DanmakuView.OnExitListener
                        public void onExit(DanmakuView danmakuView2) {
                            DanmakuPositionCalculator.this.top[i] = false;
                        }
                    });
                    return i * this.lineHeight;
                }
                i++;
            }
        }

        int getBottomY(DanmakuView danmakuView) {
            final int i = 0;
            while (true) {
                boolean[] zArr = this.bottom;
                if (i >= zArr.length) {
                    return -1;
                }
                if (!zArr[i]) {
                    zArr[i] = true;
                    danmakuView.addOnExitListener(new DanmakuView.OnExitListener() { // from class: com.mohen.edu.main.video.tan.DanmakuManager.DanmakuPositionCalculator.2
                        @Override // com.mohen.edu.main.video.tan.DanmakuView.OnExitListener
                        public void onExit(DanmakuView danmakuView2) {
                            DanmakuPositionCalculator.this.bottom[i] = false;
                        }
                    });
                    return this.parentHeight - ((i + 1) * this.lineHeight);
                }
                i++;
            }
        }

        int getScrollY(DanmakuView danmakuView) {
            int i = 0;
            if (this.lastOnesOnEachLine.size() == 0) {
                this.lastOnesOnEachLine.add(danmakuView);
                return 0;
            }
            while (i < this.lastOnesOnEachLine.size()) {
                DanmakuView danmakuView2 = this.lastOnesOnEachLine.get(i);
                int timeToDisappear = getTimeToDisappear(danmakuView2);
                int timeToArrive = getTimeToArrive(danmakuView);
                boolean zIsFullyShown = isFullyShown(danmakuView2);
                if (timeToDisappear <= timeToArrive && zIsFullyShown) {
                    this.lastOnesOnEachLine.set(i, danmakuView);
                    return i * this.lineHeight;
                }
                i++;
            }
            int maxDanmakuLine = DanmakuManager.this.getConfig().getMaxDanmakuLine();
            if (maxDanmakuLine != 0 && i >= maxDanmakuLine) {
                return -1;
            }
            this.lastOnesOnEachLine.add(danmakuView);
            return i * this.lineHeight;
        }

        private boolean isFullyShown(DanmakuView danmakuView) {
            if (danmakuView == null) {
                return true;
            }
            return danmakuView.getTextLength() - danmakuView.getScrollX() < this.parentWidth;
        }

        private int getTimeToDisappear(DanmakuView danmakuView) {
            if (danmakuView == null) {
                return 0;
            }
            return (int) ((danmakuView.getTextLength() - danmakuView.getScrollX()) / getSpeed(danmakuView));
        }

        private int getTimeToArrive(DanmakuView danmakuView) {
            return (int) (this.parentWidth / getSpeed(danmakuView));
        }

        private float getSpeed(DanmakuView danmakuView) {
            return ((danmakuView.getTextLength() + this.parentWidth) + 0.0f) / DanmakuManager.this.getRealDisplayDuration(danmakuView.getDanmaku());
        }
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.video.tan.DanmakuManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$mohen$edu$main$video$tan$Danmaku$Mode;

        static {
            int[] iArr = new int[Danmaku.Mode.values().length];
            $SwitchMap$com$mohen$edu$main$video$tan$Danmaku$Mode = iArr;
            try {
                iArr[Danmaku.Mode.scroll.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$video$tan$Danmaku$Mode[Danmaku.Mode.top.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$video$tan$Danmaku$Mode[Danmaku.Mode.bottom.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private DanmakuManager() {
    }

    public static DanmakuManager getInstance() {
        if (sInstance == null) {
            sInstance = new DanmakuManager();
        }
        return sInstance;
    }

    public void init(Context context) {
        if (this.mInit) {
            L.e(TAG, "init: already init");
            return;
        }
        if (this.mDanmakuViewPool == null) {
            this.mDanmakuViewPool = new DanmakuViewPool(context);
        }
        if (!ScreenUtil.isInit()) {
            ScreenUtil.init(context);
        }
        this.mInit = true;
    }

    public Config getConfig() {
        if (this.mConfig == null) {
            this.mConfig = new Config();
        }
        return this.mConfig;
    }

    private DanmakuPositionCalculator getPositionCalculator() {
        if (this.mPositionCal == null) {
            this.mPositionCal = new DanmakuPositionCalculator();
        }
        return this.mPositionCal;
    }

    public void setDanmakuViewPool(DanmakuViewPool danmakuViewPool) {
        DanmakuViewPool danmakuViewPool2 = this.mDanmakuViewPool;
        if (danmakuViewPool2 != null) {
            danmakuViewPool2.release();
        }
        this.mDanmakuViewPool = danmakuViewPool;
    }

    public void setMaxDanmakuSize(int i) {
        DanmakuViewPool danmakuViewPool = this.mDanmakuViewPool;
        if (danmakuViewPool == null) {
            return;
        }
        danmakuViewPool.setMaxSize(i);
    }

    public void setDanmakuContainer(FrameLayout frameLayout) {
        WeakReference<FrameLayout> weakReference = this.mDanmakuContainer;
        if (weakReference != null) {
            weakReference.get();
        }
        this.mDanmakuContainer = new WeakReference<>(frameLayout);
        this.mDanmakuViewPool.setContainer(frameLayout);
    }

    public int send(Danmaku danmaku) {
        if (!this.mInit) {
            throw new IllegalStateException("must call init() first");
        }
        DanmakuView danmakuView = this.mDanmakuViewPool.get();
        if (danmakuView == null) {
            L.w(TAG, "show: Too many danmaku, discard");
            return 2;
        }
        WeakReference<FrameLayout> weakReference = this.mDanmakuContainer;
        if (weakReference == null || weakReference.get() == null) {
            L.w(TAG, "show: Root view is null.");
            return 1;
        }
        danmakuView.setDanmaku(danmaku);
        danmakuView.setTextSize(0, getRealTextSize(danmaku));
        try {
            danmakuView.setTextColor(Color.parseColor(danmaku.color));
        } catch (Exception e) {
            e.printStackTrace();
            danmakuView.setTextColor(-1);
        }
        int y = getPositionCalculator().getY(danmakuView);
        if (y == -1) {
            L.d(TAG, "send: screen is full, too many danmaku" + danmaku);
            return 2;
        }
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) danmakuView.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new FrameLayout.LayoutParams(-1, -2);
        }
        layoutParams.topMargin = y;
        danmakuView.setLayoutParams(layoutParams);
        danmakuView.setMinHeight((int) (((double) getConfig().getTextSizeNormal()) * 1.35d));
        danmakuView.show(this.mDanmakuContainer.get(), getRealDisplayDuration(danmaku));
        return 0;
    }

    public void setLogEnabled(boolean z) {
        L.setEnabled(z);
    }

    private int getRealTextSize(Danmaku danmaku) {
        if (danmaku.textSize != null && danmaku.size == 24) {
            Config config = getConfig();
            return danmaku.textSize == Danmaku.TextSize.small ? config.getTextSizeSmall() : config.getTextSizeNormal();
        }
        return danmaku.size;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int getRealDisplayDuration(Danmaku danmaku) {
        Config config = getConfig();
        int i = AnonymousClass1.$SwitchMap$com$mohen$edu$main$video$tan$Danmaku$Mode[danmaku.mode.ordinal()];
        if (i == 2) {
            return config.getDurationTop();
        }
        if (i == 3) {
            return config.getDurationBottom();
        }
        return config.getDurationScroll();
    }
}
