package com.mohen.edu.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Scroller;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.practice.ScrollViewListener;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes2.dex */
public class MyViewGroup extends ViewGroup implements GestureDetector.OnGestureListener {
    public static final int TOP_DISTANCE_BASIC = 14;
    private static final int TOUCH_STATE_REST = 0;
    private static final int TOUCH_STATE_SCROLLING = 1;
    public static final int _TYPE_COMPOSITION = 1;
    public static final int _TYPE_NEW_PRACTICE = 2;
    public static final int _TYPE_PRACTICE = 0;
    public static final int _TYPE_TEST_MANAGER = 3;
    int Fling_move;
    int MAXMOVE;
    private int TOP_DISTANCE;
    private GestureDetector detector;
    int down_excess_move;
    private boolean enable;
    private Context mContext;
    private float mLastMotionY;
    private int mScrollBarHeight;
    private ScrollViewListener mScrollViewListener;
    private Scroller mScroller;
    private int mTouchSlop;
    private int mTouchState;
    int move;
    int up_excess_move;

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onDown(MotionEvent motionEvent) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent motionEvent) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        return false;
    }

    public MyViewGroup(Context context) {
        super(context);
        this.move = 0;
        this.TOP_DISTANCE = 14;
        this.MAXMOVE = 714;
        this.up_excess_move = 0;
        this.down_excess_move = 0;
        this.mTouchState = 0;
        this.Fling_move = 0;
        init(context);
    }

    public MyViewGroup(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.move = 0;
        this.TOP_DISTANCE = 14;
        this.MAXMOVE = 714;
        this.up_excess_move = 0;
        this.down_excess_move = 0;
        this.mTouchState = 0;
        this.Fling_move = 0;
        init(context);
    }

    public MyViewGroup(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.move = 0;
        this.TOP_DISTANCE = 14;
        this.MAXMOVE = 714;
        this.up_excess_move = 0;
        this.down_excess_move = 0;
        this.mTouchState = 0;
        this.Fling_move = 0;
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        this.mScroller = new Scroller(context);
        this.detector = new GestureDetector(this);
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public void setScrollBarHeight(int i) {
        this.mScrollBarHeight = i;
        this.TOP_DISTANCE = 0;
        this.MAXMOVE = MoHenApplication.getWindowScreenSize()[1];
        ImageView imageView = new ImageView(this.mContext);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, this.mScrollBarHeight));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            imageView.setImageResource(R.drawable.scrollbar);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            imageView.setImageResource(R.drawable.scrollbar_eyes);
        }
        addView(imageView);
    }

    public int getmScrollBarHeight() {
        return this.mScrollBarHeight;
    }

    public void setmScrollBarHeight(int i) {
        this.mScrollBarHeight = i;
    }

    public void setScrollChangeListener(ScrollViewListener scrollViewListener) {
        this.mScrollViewListener = scrollViewListener;
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(0, this.mScroller.getCurrY());
            postInvalidate();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.enable) {
            return false;
        }
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mLastMotionY = y;
            this.mTouchState = !this.mScroller.isFinished() ? 1 : 0;
        } else if (action == 1) {
            this.mTouchState = 0;
        } else if (action == 2) {
            if ((((int) Math.abs(y - this.mLastMotionY)) > this.mTouchSlop) != false) {
                this.mTouchState = 1;
            }
        }
        return this.mTouchState != 0;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        if (!this.enable) {
            return false;
        }
        float y = motionEvent.getY();
        int action = motionEvent.getAction();
        if (action == 0) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.forceFinished(true);
                this.move = this.mScroller.getFinalY();
            }
            this.mLastMotionY = y;
        } else if (action != 1) {
            if (action == 2 && motionEvent.getPointerCount() == 1) {
                int i2 = (int) (this.mLastMotionY - y);
                this.mLastMotionY = y;
                if (i2 < 0) {
                    int i3 = this.up_excess_move;
                    if (i3 == 0) {
                        int i4 = this.MAXMOVE;
                        int i5 = this.move;
                        if (i4 - i5 > 0) {
                            int iMin = Math.min(i4 - i5, i2);
                            int i6 = this.move + iMin;
                            this.move = i6;
                            if (Math.abs(i6) <= this.MAXMOVE - this.mScrollBarHeight) {
                                scrollBy(0, iMin);
                                ScrollViewListener scrollViewListener = this.mScrollViewListener;
                                if (scrollViewListener != null) {
                                    scrollViewListener.onScrollChanged(((double) Math.abs(this.move)) / ((double) (this.MAXMOVE - this.mScrollBarHeight)));
                                }
                            } else {
                                this.move -= iMin;
                            }
                        } else if (i4 - i5 == 0 && i3 <= 100) {
                            int i7 = i2 / 2;
                            this.up_excess_move = i3 + i7;
                            scrollBy(0, i7);
                        }
                    } else if (i3 > 0) {
                        if (i3 >= (-i2)) {
                            this.up_excess_move = i3 + i2;
                            scrollBy(0, i2);
                        } else {
                            this.up_excess_move = 0;
                            scrollBy(0, -0);
                        }
                    }
                } else if (i2 > 0) {
                    int i8 = this.down_excess_move;
                    if (i8 == 0) {
                        int i9 = this.MAXMOVE;
                        int i10 = this.move;
                        if (i9 - i10 > 0) {
                            int iMin2 = Math.min(i9 - i10, i2);
                            int i11 = this.move + iMin2;
                            this.move = i11;
                            if (i11 <= 0) {
                                scrollBy(0, iMin2);
                                ScrollViewListener scrollViewListener2 = this.mScrollViewListener;
                                if (scrollViewListener2 != null) {
                                    scrollViewListener2.onScrollChanged(((double) Math.abs(this.move)) / ((double) (this.MAXMOVE - this.mScrollBarHeight)));
                                }
                            } else {
                                this.move = i11 - iMin2;
                            }
                        } else if (i9 - i10 == 0 && (i = this.up_excess_move) <= 100) {
                            int i12 = i2 / 2;
                            this.up_excess_move = i + i12;
                            scrollBy(0, i12);
                        }
                    } else if (i8 > 0) {
                        if (i8 >= i2) {
                            this.down_excess_move = i8 - i2;
                            scrollBy(0, i2);
                        } else {
                            this.down_excess_move = 0;
                            scrollBy(0, 0);
                        }
                    }
                }
            }
        } else {
            int i13 = this.up_excess_move;
            if (i13 > 0) {
                scrollBy(0, -i13);
                invalidate();
                this.up_excess_move = 0;
            }
            int i14 = this.down_excess_move;
            if (i14 > 0) {
                scrollBy(0, i14);
                invalidate();
                this.down_excess_move = 0;
            }
            this.mTouchState = 0;
            ScrollViewListener scrollViewListener3 = this.mScrollViewListener;
            if (scrollViewListener3 != null) {
                scrollViewListener3.onScrollEnd();
            }
        }
        return this.detector.onTouchEvent(motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            getChildAt(i5).layout(0, this.TOP_DISTANCE, i3, this.mScrollBarHeight);
        }
    }

    public void scrollTheBar(int i) {
        scrollBy(0, i);
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean z) {
        this.enable = z;
    }
}
