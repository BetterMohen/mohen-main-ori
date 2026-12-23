package com.mohen.edu.main.view;

import android.content.Context;
import android.content.res.Configuration;
import android.database.DataSetObserver;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.Adapter;
import android.widget.AdapterView;
import android.widget.Scroller;
import com.mohen.edu.main.R;
import java.util.EnumSet;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class MyViewFlow extends AdapterView<Adapter> {
    private static final int INVALID_SCREEN = -1;
    private static final int SNAP_VELOCITY = 1000;
    private static final int TOUCH_STATE_REST = 0;
    private static final int TOUCH_STATE_SCROLLING = 1;
    private Adapter mAdapter;
    private int mCurrentAdapterIndex;
    private int mCurrentBufferIndex;
    private int mCurrentScreen;
    private AdapterDataSetObserver mDataSetObserver;
    private boolean mFirstLayout;
    private FlowIndicator mIndicator;
    private float mLastMotionX;
    private boolean mLastObtainedViewWasRecycled;
    private int mLastOrientation;
    private int mLastScrollDirection;
    private EnumSet<LazyInit> mLazyInit;
    private LinkedList<View> mLoadedViews;
    private int mMaximumVelocity;
    private int mNextScreen;
    private LinkedList<View> mRecycledViews;
    private Scroller mScroller;
    private int mSideBuffer;
    private int mTouchSlop;
    private int mTouchState;
    private VelocityTracker mVelocityTracker;
    private ViewLazyInitializeListener mViewInitializeListener;
    private ViewSwitchListener mViewSwitchListener;
    private ViewTreeObserver.OnGlobalLayoutListener orientationChangeListener;

    enum LazyInit {
        LEFT,
        RIGHT
    }

    public interface ViewLazyInitializeListener {
        void onViewLazyInitialize(View view, int i);
    }

    public interface ViewSwitchListener {
        void onSwitched(View view, int i);
    }

    @Override // android.view.View
    protected float getBottomFadingEdgeStrength() {
        return 0.0f;
    }

    @Override // android.view.View
    protected float getLeftFadingEdgeStrength() {
        return 1.0f;
    }

    @Override // android.view.View
    protected float getRightFadingEdgeStrength() {
        return 1.0f;
    }

    @Override // android.view.View
    protected float getTopFadingEdgeStrength() {
        return 0.0f;
    }

    public MyViewFlow(Context context) {
        super(context);
        this.mSideBuffer = 2;
        this.mTouchState = 0;
        this.mNextScreen = -1;
        this.mFirstLayout = true;
        this.mLazyInit = EnumSet.allOf(LazyInit.class);
        this.mLastOrientation = -1;
        this.mLastObtainedViewWasRecycled = false;
        this.orientationChangeListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.edu.main.view.MyViewFlow.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                MyViewFlow.this.getViewTreeObserver().removeGlobalOnLayoutListener(MyViewFlow.this.orientationChangeListener);
                MyViewFlow myViewFlow = MyViewFlow.this;
                myViewFlow.setSelection(myViewFlow.mCurrentAdapterIndex);
            }
        };
        this.mSideBuffer = 3;
        init();
    }

    public MyViewFlow(Context context, int i) {
        super(context);
        this.mSideBuffer = 2;
        this.mTouchState = 0;
        this.mNextScreen = -1;
        this.mFirstLayout = true;
        this.mLazyInit = EnumSet.allOf(LazyInit.class);
        this.mLastOrientation = -1;
        this.mLastObtainedViewWasRecycled = false;
        this.orientationChangeListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.edu.main.view.MyViewFlow.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                MyViewFlow.this.getViewTreeObserver().removeGlobalOnLayoutListener(MyViewFlow.this.orientationChangeListener);
                MyViewFlow myViewFlow = MyViewFlow.this;
                myViewFlow.setSelection(myViewFlow.mCurrentAdapterIndex);
            }
        };
        this.mSideBuffer = i;
        init();
    }

    public MyViewFlow(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mSideBuffer = 2;
        this.mTouchState = 0;
        this.mNextScreen = -1;
        this.mFirstLayout = true;
        this.mLazyInit = EnumSet.allOf(LazyInit.class);
        this.mLastOrientation = -1;
        this.mLastObtainedViewWasRecycled = false;
        this.orientationChangeListener = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.edu.main.view.MyViewFlow.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                MyViewFlow.this.getViewTreeObserver().removeGlobalOnLayoutListener(MyViewFlow.this.orientationChangeListener);
                MyViewFlow myViewFlow = MyViewFlow.this;
                myViewFlow.setSelection(myViewFlow.mCurrentAdapterIndex);
            }
        };
        this.mSideBuffer = context.obtainStyledAttributes(attributeSet, R.styleable.MyViewFlow).getInt(0, 3);
        init();
    }

    private void init() {
        this.mLoadedViews = new LinkedList<>();
        this.mRecycledViews = new LinkedList<>();
        this.mScroller = new Scroller(getContext());
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
        this.mMaximumVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        if (configuration.orientation != this.mLastOrientation) {
            this.mLastOrientation = configuration.orientation;
            getViewTreeObserver().addOnGlobalLayoutListener(this.orientationChangeListener);
        }
    }

    public int getViewsCount() {
        return this.mAdapter.getCount();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int measuredHeight;
        int measuredState;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        int widthPadding = getWidthPadding();
        int heightPadding = getHeightPadding();
        Adapter adapter = this.mAdapter;
        int measuredWidth = 0;
        if ((adapter == null ? 0 : adapter.getCount()) > 0) {
            View viewObtainView = obtainView(0);
            measureChild(viewObtainView, i, i2);
            measuredWidth = viewObtainView.getMeasuredWidth();
            measuredHeight = viewObtainView.getMeasuredHeight();
            measuredState = viewObtainView.getMeasuredState();
            this.mRecycledViews.add(viewObtainView);
        } else {
            measuredHeight = 0;
            measuredState = 0;
        }
        if (mode == Integer.MIN_VALUE) {
            size = (measuredWidth + widthPadding) | measuredState;
        } else if (mode == 0) {
            size = measuredWidth + widthPadding;
        } else if (mode == 1073741824 && size < measuredWidth + widthPadding) {
            size |= 16777216;
        }
        if (mode2 == Integer.MIN_VALUE) {
            size2 = (measuredHeight + heightPadding) | (measuredState >> 16);
        } else if (mode2 == 0) {
            size2 = measuredHeight + heightPadding;
        } else if (mode2 == 1073741824 && size2 < measuredHeight + heightPadding) {
            size2 |= 16777216;
        }
        setMeasuredDimension(size, mode2 == 0 ? heightPadding + measuredHeight : size2 | ((-16777216) & measuredState));
    }

    private int getWidthPadding() {
        return getPaddingLeft() + getPaddingRight() + (getHorizontalFadingEdgeLength() * 2);
    }

    public int getChildWidth() {
        return getWidth() - getWidthPadding();
    }

    private int getHeightPadding() {
        return getPaddingTop() + getPaddingBottom();
    }

    public int getChildHeight() {
        return getHeight() - getHeightPadding();
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            getChildAt(i5).measure(View.MeasureSpec.makeMeasureSpec(getChildWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getChildHeight(), 1073741824));
        }
        if (this.mFirstLayout) {
            this.mScroller.startScroll(0, 0, this.mCurrentScreen * getChildWidth(), 0, 0);
            this.mFirstLayout = false;
        }
    }

    @Override // android.widget.AdapterView, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingLeft = getPaddingLeft() + getHorizontalFadingEdgeLength();
        int childCount = getChildCount();
        for (int i5 = 0; i5 < childCount; i5++) {
            View childAt = getChildAt(i5);
            if (childAt.getVisibility() != 8) {
                int measuredWidth = childAt.getMeasuredWidth() + paddingLeft;
                childAt.layout(paddingLeft, getPaddingTop(), measuredWidth, getPaddingTop() + childAt.getMeasuredHeight());
                paddingLeft = measuredWidth;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int i;
        int right;
        if (getChildCount() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        if (action == 0) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            }
            this.mLastMotionX = x;
            this.mTouchState = !this.mScroller.isFinished() ? 1 : 0;
        } else if (action == 1) {
            if (this.mTouchState == 1) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                int xVelocity = (int) velocityTracker.getXVelocity();
                if (xVelocity > 1000 && (i = this.mCurrentScreen) > 0) {
                    snapToScreen(i - 1);
                } else if (xVelocity < -1000 && this.mCurrentScreen < getChildCount() - 1) {
                    snapToScreen(this.mCurrentScreen + 1);
                } else {
                    snapToDestination();
                }
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.mVelocityTracker = null;
                }
            }
            this.mTouchState = 0;
        } else if (action == 2) {
            int i2 = (int) (this.mLastMotionX - x);
            if ((Math.abs(i2) > this.mTouchSlop) != false) {
                this.mTouchState = 1;
                if (this.mViewInitializeListener != null) {
                    initializeView(i2);
                }
            }
            if (this.mTouchState == 1) {
                this.mLastMotionX = x;
                int scrollX = getScrollX();
                if (i2 < 0) {
                    if (scrollX > 0) {
                        scrollBy(Math.max(-scrollX, i2), 0);
                    }
                } else if (i2 > 0 && (right = (((getChildAt(getChildCount() - 1).getRight() - getPaddingRight()) - getHorizontalFadingEdgeLength()) - scrollX) - getWidth()) > 0) {
                    scrollBy(Math.min(right, i2), 0);
                }
                return true;
            }
        } else if (action == 3) {
            this.mTouchState = 0;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        int i;
        int right;
        if (getChildCount() == 0) {
            return false;
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int action = motionEvent.getAction();
        float x = motionEvent.getX();
        if (action == 0) {
            if (!this.mScroller.isFinished()) {
                this.mScroller.abortAnimation();
            }
            this.mLastMotionX = x;
            this.mTouchState = !this.mScroller.isFinished() ? 1 : 0;
        } else if (action == 1) {
            if (this.mTouchState == 1) {
                VelocityTracker velocityTracker = this.mVelocityTracker;
                velocityTracker.computeCurrentVelocity(1000, this.mMaximumVelocity);
                int xVelocity = (int) velocityTracker.getXVelocity();
                if (xVelocity > 1000 && (i = this.mCurrentScreen) > 0) {
                    snapToScreen(i - 1);
                } else if (xVelocity < -1000 && this.mCurrentScreen < getChildCount() - 1) {
                    snapToScreen(this.mCurrentScreen + 1);
                } else {
                    snapToDestination();
                }
                VelocityTracker velocityTracker2 = this.mVelocityTracker;
                if (velocityTracker2 != null) {
                    velocityTracker2.recycle();
                    this.mVelocityTracker = null;
                }
            }
            this.mTouchState = 0;
        } else if (action == 2) {
            int i2 = (int) (this.mLastMotionX - x);
            if ((Math.abs(i2) > this.mTouchSlop) != false) {
                this.mTouchState = 1;
                if (this.mViewInitializeListener != null) {
                    initializeView(i2);
                }
            }
            if (this.mTouchState == 1) {
                this.mLastMotionX = x;
                int scrollX = getScrollX();
                if (i2 < 0) {
                    if (scrollX > 0) {
                        scrollBy(Math.max(-scrollX, i2), 0);
                    }
                } else if (i2 > 0 && (right = (((getChildAt(getChildCount() - 1).getRight() - getPaddingRight()) - getHorizontalFadingEdgeLength()) - scrollX) - getChildWidth()) > 0) {
                    scrollBy(Math.min(right, i2), 0);
                }
                return true;
            }
        } else if (action == 3) {
            snapToDestination();
            this.mTouchState = 0;
        }
        return true;
    }

    private void initializeView(float f) {
        if (f > 0.0f) {
            if (this.mLazyInit.contains(LazyInit.RIGHT)) {
                this.mLazyInit.remove(LazyInit.RIGHT);
                if (this.mCurrentBufferIndex + 1 < this.mLoadedViews.size()) {
                    this.mViewInitializeListener.onViewLazyInitialize(this.mLoadedViews.get(this.mCurrentBufferIndex + 1), this.mCurrentAdapterIndex + 1);
                    return;
                }
                return;
            }
            return;
        }
        if (this.mLazyInit.contains(LazyInit.LEFT)) {
            this.mLazyInit.remove(LazyInit.LEFT);
            int i = this.mCurrentBufferIndex;
            if (i > 0) {
                this.mViewInitializeListener.onViewLazyInitialize(this.mLoadedViews.get(i - 1), this.mCurrentAdapterIndex - 1);
            }
        }
    }

    @Override // android.view.View
    protected void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (this.mIndicator != null) {
            this.mIndicator.onScrolled(i + ((this.mCurrentAdapterIndex - this.mCurrentBufferIndex) * getChildWidth()), i2, i3, i4);
        }
    }

    private void snapToDestination() {
        int childWidth = getChildWidth();
        snapToScreen((getScrollX() + (childWidth / 2)) / childWidth);
    }

    private void snapToScreen(int i) {
        this.mLastScrollDirection = i - this.mCurrentScreen;
        if (this.mScroller.isFinished()) {
            int iMax = Math.max(0, Math.min(i, getChildCount() - 1));
            this.mNextScreen = iMax;
            int childWidth = (iMax * getChildWidth()) - getScrollX();
            this.mScroller.startScroll(getScrollX(), 0, childWidth, 0, Math.abs(childWidth) * 2);
            invalidate();
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        if (this.mScroller.computeScrollOffset()) {
            scrollTo(this.mScroller.getCurrX(), this.mScroller.getCurrY());
            postInvalidate();
            return;
        }
        int i = this.mNextScreen;
        if (i != -1) {
            this.mCurrentScreen = Math.max(0, Math.min(i, getChildCount() - 1));
            this.mNextScreen = -1;
            post(new Runnable() { // from class: com.mohen.edu.main.view.MyViewFlow.2
                @Override // java.lang.Runnable
                public void run() {
                    MyViewFlow myViewFlow = MyViewFlow.this;
                    myViewFlow.postViewSwitched(myViewFlow.mLastScrollDirection);
                }
            });
        }
    }

    private void setVisibleView(int i, boolean z) {
        int iMax = Math.max(0, Math.min(i, getChildCount() - 1));
        this.mCurrentScreen = iMax;
        int childWidth = (iMax * getChildWidth()) - this.mScroller.getCurrX();
        Scroller scroller = this.mScroller;
        scroller.startScroll(scroller.getCurrX(), this.mScroller.getCurrY(), childWidth, 0, 0);
        if (childWidth == 0) {
            onScrollChanged(this.mScroller.getCurrX() + childWidth, this.mScroller.getCurrY(), this.mScroller.getCurrX() + childWidth, this.mScroller.getCurrY());
        }
        if (z) {
            invalidate();
        } else {
            postInvalidate();
        }
    }

    public void setOnViewSwitchListener(ViewSwitchListener viewSwitchListener) {
        this.mViewSwitchListener = viewSwitchListener;
    }

    public void setOnViewLazyInitializeListener(ViewLazyInitializeListener viewLazyInitializeListener) {
        this.mViewInitializeListener = viewLazyInitializeListener;
    }

    @Override // android.widget.AdapterView
    public Adapter getAdapter() {
        return this.mAdapter;
    }

    @Override // android.widget.AdapterView
    public void setAdapter(Adapter adapter) {
        setAdapter(adapter, 0);
    }

    public void setAdapter(Adapter adapter, int i) {
        Adapter adapter2 = this.mAdapter;
        if (adapter2 != null) {
            adapter2.unregisterDataSetObserver(this.mDataSetObserver);
        }
        this.mAdapter = adapter;
        if (adapter != null) {
            AdapterDataSetObserver adapterDataSetObserver = new AdapterDataSetObserver();
            this.mDataSetObserver = adapterDataSetObserver;
            this.mAdapter.registerDataSetObserver(adapterDataSetObserver);
        }
        Adapter adapter3 = this.mAdapter;
        if (adapter3 == null || adapter3.getCount() == 0) {
            return;
        }
        setSelection(i);
    }

    @Override // android.widget.AdapterView
    public View getSelectedView() {
        if (this.mCurrentBufferIndex < this.mLoadedViews.size()) {
            return this.mLoadedViews.get(this.mCurrentBufferIndex);
        }
        return null;
    }

    @Override // android.widget.AdapterView
    public int getSelectedItemPosition() {
        return this.mCurrentAdapterIndex;
    }

    public void setFlowIndicator(FlowIndicator flowIndicator) {
        this.mIndicator = flowIndicator;
        flowIndicator.setViewFlow(this);
    }

    protected void recycleViews() {
        while (!this.mLoadedViews.isEmpty()) {
            recycleView(this.mLoadedViews.remove());
        }
    }

    protected void recycleView(View view) {
        if (view == null) {
            return;
        }
        this.mRecycledViews.addFirst(view);
        detachViewFromParent(view);
    }

    protected View getRecycledView() {
        if (this.mRecycledViews.isEmpty()) {
            return null;
        }
        return this.mRecycledViews.remove();
    }

    @Override // android.widget.AdapterView
    public void setSelection(int i) {
        this.mNextScreen = -1;
        this.mScroller.forceFinished(true);
        if (this.mAdapter == null) {
            return;
        }
        int iMin = Math.min(Math.max(i, 0), this.mAdapter.getCount() - 1);
        recycleViews();
        View viewMakeAndAddView = makeAndAddView(iMin, true);
        this.mLoadedViews.addLast(viewMakeAndAddView);
        ViewLazyInitializeListener viewLazyInitializeListener = this.mViewInitializeListener;
        if (viewLazyInitializeListener != null) {
            viewLazyInitializeListener.onViewLazyInitialize(viewMakeAndAddView, iMin);
        }
        for (int i2 = 1; this.mSideBuffer - i2 >= 0; i2++) {
            int i3 = iMin - i2;
            int i4 = iMin + i2;
            if (i3 >= 0) {
                this.mLoadedViews.addFirst(makeAndAddView(i3, false));
            }
            if (i4 < this.mAdapter.getCount()) {
                this.mLoadedViews.addLast(makeAndAddView(i4, true));
            }
        }
        this.mCurrentBufferIndex = this.mLoadedViews.indexOf(viewMakeAndAddView);
        this.mCurrentAdapterIndex = iMin;
        requestLayout();
        setVisibleView(this.mCurrentBufferIndex, false);
        FlowIndicator flowIndicator = this.mIndicator;
        if (flowIndicator != null) {
            flowIndicator.onSwitched(viewMakeAndAddView, this.mCurrentAdapterIndex);
        }
        ViewSwitchListener viewSwitchListener = this.mViewSwitchListener;
        if (viewSwitchListener != null) {
            viewSwitchListener.onSwitched(viewMakeAndAddView, this.mCurrentAdapterIndex);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetFocus() {
        logBuffer();
        recycleViews();
        removeAllViewsInLayout();
        this.mLazyInit.addAll(EnumSet.allOf(LazyInit.class));
        for (int iMax = Math.max(0, this.mCurrentAdapterIndex - this.mSideBuffer); iMax < Math.min(this.mAdapter.getCount(), this.mCurrentAdapterIndex + this.mSideBuffer + 1); iMax++) {
            this.mLoadedViews.addLast(makeAndAddView(iMax, true));
            if (iMax == this.mCurrentAdapterIndex) {
                this.mCurrentBufferIndex = this.mLoadedViews.size() - 1;
                ViewLazyInitializeListener viewLazyInitializeListener = this.mViewInitializeListener;
                if (viewLazyInitializeListener != null) {
                    viewLazyInitializeListener.onViewLazyInitialize(this.mLoadedViews.getLast(), this.mCurrentAdapterIndex);
                }
            }
        }
        logBuffer();
        requestLayout();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void postViewSwitched(int i) {
        if (i == 0) {
            return;
        }
        if (i > 0) {
            this.mCurrentAdapterIndex++;
            this.mCurrentBufferIndex++;
            this.mLazyInit.remove(LazyInit.LEFT);
            this.mLazyInit.add(LazyInit.RIGHT);
            if (this.mCurrentAdapterIndex > this.mSideBuffer) {
                recycleView(this.mLoadedViews.removeFirst());
                this.mCurrentBufferIndex--;
            }
            int i2 = this.mCurrentAdapterIndex + this.mSideBuffer;
            if (i2 < this.mAdapter.getCount()) {
                this.mLoadedViews.addLast(makeAndAddView(i2, true));
            }
        } else {
            this.mCurrentAdapterIndex--;
            this.mCurrentBufferIndex--;
            this.mLazyInit.add(LazyInit.LEFT);
            this.mLazyInit.remove(LazyInit.RIGHT);
            if ((this.mAdapter.getCount() - 1) - this.mCurrentAdapterIndex > this.mSideBuffer) {
                recycleView(this.mLoadedViews.removeLast());
            }
            int i3 = this.mCurrentAdapterIndex - this.mSideBuffer;
            if (i3 > -1) {
                this.mLoadedViews.addFirst(makeAndAddView(i3, false));
                this.mCurrentBufferIndex++;
            }
        }
        requestLayout();
        setVisibleView(this.mCurrentBufferIndex, true);
        FlowIndicator flowIndicator = this.mIndicator;
        if (flowIndicator != null) {
            flowIndicator.onSwitched(this.mLoadedViews.get(this.mCurrentBufferIndex), this.mCurrentAdapterIndex);
        }
        ViewSwitchListener viewSwitchListener = this.mViewSwitchListener;
        if (viewSwitchListener != null) {
            viewSwitchListener.onSwitched(this.mLoadedViews.get(this.mCurrentBufferIndex), this.mCurrentAdapterIndex);
        }
        logBuffer();
    }

    @Override // android.view.ViewGroup
    protected void measureChild(View view, int i, int i2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(getChildMeasureSpec(i, getWidthPadding(), layoutParams.width), getChildMeasureSpec(i2, getHeightPadding(), layoutParams.height));
    }

    private View setupChild(View view, boolean z, boolean z2) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        view.measure(View.MeasureSpec.makeMeasureSpec(getChildWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getChildHeight(), 1073741824));
        if (z2) {
            attachViewToParent(view, z ? -1 : 0, layoutParams);
        } else {
            addViewInLayout(view, z ? -1 : 0, layoutParams, true);
        }
        return view;
    }

    private View makeAndAddView(int i, boolean z) {
        return setupChild(obtainView(i), z, this.mLastObtainedViewWasRecycled);
    }

    private View obtainView(int i) {
        View recycledView = getRecycledView();
        View view = this.mAdapter.getView(i, recycledView, this);
        if (view != recycledView && recycledView != null) {
            this.mRecycledViews.add(recycledView);
        }
        this.mLastObtainedViewWasRecycled = view == recycledView;
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        }
        return view;
    }

    class AdapterDataSetObserver extends DataSetObserver {
        @Override // android.database.DataSetObserver
        public void onInvalidated() {
        }

        AdapterDataSetObserver() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            MyViewFlow myViewFlow = MyViewFlow.this;
            View childAt = myViewFlow.getChildAt(myViewFlow.mCurrentBufferIndex);
            if (childAt != null) {
                for (int i = 0; i < MyViewFlow.this.mAdapter.getCount(); i++) {
                    if (childAt.equals(MyViewFlow.this.mAdapter.getItem(i))) {
                        MyViewFlow.this.mCurrentAdapterIndex = i;
                        break;
                    }
                }
            }
            MyViewFlow.this.resetFocus();
        }
    }

    private void logBuffer() {
        Log.d("viewflow", "Size of mLoadedViews: " + this.mLoadedViews.size() + ", Size of mRecycledViews: " + this.mRecycledViews.size() + ", X: " + this.mScroller.getCurrX() + ", Y: " + this.mScroller.getCurrY());
        Log.d("viewflow", "IndexInAdapter: " + this.mCurrentAdapterIndex + ", IndexInBuffer: " + this.mCurrentBufferIndex);
    }
}
