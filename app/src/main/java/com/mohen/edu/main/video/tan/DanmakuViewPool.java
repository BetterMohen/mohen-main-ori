package com.mohen.edu.main.video.tan;

import android.content.Context;
import android.widget.FrameLayout;
import java.lang.ref.WeakReference;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import org.apache.commons.lang.time.DateUtils;

/* JADX INFO: loaded from: classes2.dex */
public class DanmakuViewPool implements Pool<DanmakuView> {
    private static final String TAG = "DanmakuViewPool";
    private WeakReference<FrameLayout> mContainer;
    private Context mContext;
    private int mCoreSize;
    private BlockingQueue<DanmakuView> mDanmakuQueue;
    private int mInUseSize;
    private int mKeepAliveTime;
    private int mMaxSize;

    public DanmakuViewPool(Context context) {
        this(context, 5, 100, new LinkedBlockingQueue(100));
    }

    public DanmakuViewPool(Context context, int i, int i2, BlockingQueue<DanmakuView> blockingQueue) {
        this.mInUseSize = 0;
        this.mKeepAliveTime = DateUtils.MILLIS_IN_MINUTE;
        this.mContext = context;
        this.mCoreSize = i;
        this.mMaxSize = i2;
        this.mDanmakuQueue = blockingQueue;
    }

    public void setMaxSize(int i) {
        if (i == -1 || i > 1000) {
            i = 1000;
        }
        if (i != this.mMaxSize) {
            this.mMaxSize = i;
            this.mDanmakuQueue = new LinkedBlockingQueue(i);
            System.gc();
        }
    }

    public void setContainer(FrameLayout frameLayout) {
        this.mContainer = new WeakReference<>(frameLayout);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.mohen.edu.main.video.tan.Pool
    public DanmakuView get() {
        DanmakuView danmakuViewPoll;
        if (count() < this.mCoreSize) {
            L.v(TAG, "get: 总弹幕量小于弹幕池核心数，直接新建");
            danmakuViewPoll = createView();
            this.mInUseSize++;
        } else if (count() <= this.mMaxSize) {
            danmakuViewPoll = this.mDanmakuQueue.poll();
            if (danmakuViewPoll == null) {
                L.v(TAG, "get: 总弹幕量大于弹幕池核心数，空闲队列中取不到，新建");
                danmakuViewPoll = createView();
            } else {
                danmakuViewPoll.restore();
                L.v(TAG, "get: 总弹幕量大于弹幕池核心数，从空闲队列取");
            }
            this.mInUseSize++;
        } else {
            L.v(TAG, "get: 总弹幕量超过了最大值，那么就丢弃请求，返回Null");
            return null;
        }
        danmakuViewPoll.addOnExitListener(new DanmakuView.OnExitListener() { // from class: com.mohen.edu.main.video.tan.DanmakuViewPool.1
            @Override // com.mohen.edu.main.video.tan.DanmakuView.OnExitListener
            public void onExit(DanmakuView danmakuView) {
                DanmakuViewPool.this.recycle(danmakuView);
            }
        });
        return danmakuViewPoll;
    }

    private DanmakuView createView() {
        WeakReference<FrameLayout> weakReference = this.mContainer;
        return weakReference == null ? DanmakuViewFactory.createDanmakuView(this.mContext) : DanmakuViewFactory.createDanmakuView(this.mContext, weakReference.get());
    }

    @Override // com.mohen.edu.main.video.tan.Pool
    public void release() {
        while (this.mDanmakuQueue.poll() != null) {
            L.v(TAG, "release: remain " + this.mDanmakuQueue.size());
        }
    }

    @Override // com.mohen.edu.main.video.tan.Pool
    public int count() {
        return this.mInUseSize + this.mDanmakuQueue.size();
    }

    public void recycle(DanmakuView danmakuView) {
        danmakuView.restore();
        L.v(TAG, "recycle: " + (this.mDanmakuQueue.offer(danmakuView) ? "success" : "fail"));
        this.mInUseSize--;
    }
}
