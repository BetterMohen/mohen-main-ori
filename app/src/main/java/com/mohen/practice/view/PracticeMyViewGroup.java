package com.mohen.practice.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Scroller;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.listener.ScrollViewListener;

/* JADX INFO: loaded from: classes2.dex */
public class PracticeMyViewGroup extends ViewGroup implements GestureDetector.OnGestureListener {
    private static final int TOUCH_STATE_REST = 0;
    private static final int TOUCH_STATE_SCROLLING = 1;
    int Fling_move;
    int MAXMOVE;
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
    public boolean onDown(MotionEvent e) {
        return true;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onLongPress(MotionEvent e) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent e1, MotionEvent e2, float distanceX, float distanceY) {
        return false;
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public void onShowPress(MotionEvent e) {
    }

    @Override // android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent e) {
        return false;
    }

    public PracticeMyViewGroup(Context context) {
        super(context);
        this.move = 0;
        this.MAXMOVE = 0;
        this.up_excess_move = 0;
        this.down_excess_move = 0;
        this.mTouchState = 0;
        this.Fling_move = 0;
        init(context);
    }

    public PracticeMyViewGroup(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.move = 0;
        this.MAXMOVE = 0;
        this.up_excess_move = 0;
        this.down_excess_move = 0;
        this.mTouchState = 0;
        this.Fling_move = 0;
        init(context);
    }

    public PracticeMyViewGroup(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.move = 0;
        this.MAXMOVE = 0;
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

    public void setScrollBarHeight(int height, int allHeight) {
        this.mScrollBarHeight = height;
        this.MAXMOVE = allHeight;
        Log.d("johnson", "allHeight is " + allHeight + ", scrollBarHeight is " + this.mScrollBarHeight + ", maxMove is " + this.MAXMOVE);
        ImageView imageView = new ImageView(this.mContext);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, this.mScrollBarHeight));
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        if (MyApplication.getUiMode() == 0) {
            imageView.setImageResource(R.drawable.scrollbar);
        } else if (MyApplication.getUiMode() == 1) {
            imageView.setImageResource(R.drawable.scrollbar_eyes);
        }
        addView(imageView);
    }

    public void setScrollChangeListener(ScrollViewListener mScrollViewListener) {
        this.mScrollViewListener = mScrollViewListener;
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
    public boolean onTouchEvent(MotionEvent ev) {
        int i;
        if (!this.enable) {
            return false;
        }
        float y = ev.getY();
        int action = ev.getAction();
        if (action == 0) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.forceFinished(true);
                this.move = this.mScroller.getFinalY();
            }
            this.mLastMotionY = y;
        } else if (action != 1) {
            if (action == 2 && ev.getPointerCount() == 1) {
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
                                if (this.mScrollViewListener != null) {
                                    Log.d("johnson", "onTouchEvent move is " + this.move);
                                    this.mScrollViewListener.onScrollChanged(((double) Math.abs(this.move)) / ((double) (this.MAXMOVE - this.mScrollBarHeight)));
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
                                if (this.mScrollViewListener != null) {
                                    Log.d("johnson", "onTouchEvent move is " + this.move);
                                    this.mScrollViewListener.onScrollChanged(((double) Math.abs(this.move)) / ((double) (this.MAXMOVE - this.mScrollBarHeight)));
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
            ScrollViewListener scrollViewListener = this.mScrollViewListener;
            if (scrollViewListener != null) {
                scrollViewListener.onScrollEnd();
            }
        }
        return this.detector.onTouchEvent(ev);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).layout(0, 0, r, this.mScrollBarHeight);
        }
    }

    public void scrollTheBar(int y) {
        scrollBy(0, y);
    }

    public void scrollToBar(int y) {
        this.move = Math.abs(y);
        scrollTo(0, y);
    }

    public boolean isEnable() {
        return this.enable;
    }

    public void setEnable(boolean enable) {
        this.enable = enable;
    }
}
