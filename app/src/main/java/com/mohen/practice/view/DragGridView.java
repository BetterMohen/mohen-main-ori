package com.mohen.practice.view;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import com.mohen.practice.adapter.DragGridBaseAdapter;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.animation.AnimatorListenerAdapter;
import com.nineoldandroids.animation.AnimatorSet;
import com.nineoldandroids.animation.ObjectAnimator;
import java.util.LinkedList;

/* JADX INFO: loaded from: classes2.dex */
public class DragGridView extends GridView {
    private static final int speed = 30;
    private long dragResponseMS;
    private boolean isDrag;
    private boolean mAnimationEnd;
    private GridViewCallback mCallback;
    private int mColumnWidth;
    private int mDownScrollBorder;
    private int mDownX;
    private int mDownY;
    private DragGridBaseAdapter mDragAdapter;
    private Bitmap mDragBitmap;
    private ImageView mDragImageView;
    private int mDragPosition;
    private Handler mHandler;
    private int mHorizontalSpacing;
    private Runnable mLongClickRunnable;
    private int mNumColumns;
    private boolean mNumColumnsSet;
    private int mOffset2Left;
    private int mOffset2Top;
    private int mPoint2ItemLeft;
    private int mPoint2ItemTop;
    private Runnable mScrollRunnable;
    private View mStartDragItemView;
    private int mStatusHeight;
    private int mUpScrollBorder;
    private int mVerticalSpacing;
    private Vibrator mVibrator;
    private WindowManager.LayoutParams mWindowLayoutParams;
    private WindowManager mWindowManager;
    private int moveX;
    private int moveY;
    private boolean parentVisible;

    public interface GridViewCallback {
        void onItemLongClick();

        void onTouchActionUp(int position, int x, int y);

        void onTouchMove(int x, int y);
    }

    public void setCallback(GridViewCallback mCallback) {
        this.mCallback = mCallback;
    }

    public DragGridView(Context context) {
        this(context, null);
    }

    public DragGridView(Context context, AttributeSet attrs) {
        this(context, attrs, 0);
    }

    public DragGridView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.dragResponseMS = 1000L;
        this.isDrag = false;
        this.mStartDragItemView = null;
        this.mAnimationEnd = true;
        this.parentVisible = true;
        this.mHandler = new Handler();
        this.mLongClickRunnable = new Runnable() { // from class: com.mohen.practice.view.DragGridView.2
            @Override // java.lang.Runnable
            public void run() {
                DragGridView.this.isDrag = true;
                DragGridView.this.mVibrator.vibrate(50L);
                DragGridView.this.mStartDragItemView.setVisibility(4);
                DragGridView dragGridView = DragGridView.this;
                dragGridView.createDragImage(dragGridView.mDragBitmap, DragGridView.this.mDownX, DragGridView.this.mDownY);
                if (DragGridView.this.mCallback != null) {
                    DragGridView.this.mCallback.onItemLongClick();
                }
            }
        };
        this.mScrollRunnable = new Runnable() { // from class: com.mohen.practice.view.DragGridView.3
            @Override // java.lang.Runnable
            public void run() {
                int i;
                if (DragGridView.this.getFirstVisiblePosition() == 0 || DragGridView.this.getLastVisiblePosition() == DragGridView.this.getCount() - 1) {
                    DragGridView.this.mHandler.removeCallbacks(DragGridView.this.mScrollRunnable);
                }
                if (DragGridView.this.moveY > DragGridView.this.mUpScrollBorder) {
                    i = 30;
                    DragGridView.this.mHandler.postDelayed(DragGridView.this.mScrollRunnable, 25L);
                } else if (DragGridView.this.moveY < DragGridView.this.mDownScrollBorder) {
                    i = -30;
                    DragGridView.this.mHandler.postDelayed(DragGridView.this.mScrollRunnable, 25L);
                } else {
                    i = 0;
                    DragGridView.this.mHandler.removeCallbacks(DragGridView.this.mScrollRunnable);
                }
                DragGridView.this.smoothScrollBy(i, 10);
            }
        };
        this.mVibrator = (Vibrator) context.getSystemService("vibrator");
        this.mWindowManager = (WindowManager) context.getSystemService("window");
        this.mStatusHeight = getStatusHeight(context);
        if (this.mNumColumnsSet) {
            return;
        }
        this.mNumColumns = -1;
    }

    public void removeItemAnimation(final int position) {
        this.mDragAdapter.removeItem(position);
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.mohen.practice.view.DragGridView.1
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                viewTreeObserver.removeOnPreDrawListener(this);
                DragGridView dragGridView = DragGridView.this;
                dragGridView.animateReorder(position, dragGridView.getLastVisiblePosition() + 1);
                return true;
            }
        });
    }

    @Override // android.widget.AdapterView
    public void setAdapter(ListAdapter adapter) {
        super.setAdapter(adapter);
        if (adapter instanceof DragGridBaseAdapter) {
            this.mDragAdapter = (DragGridBaseAdapter) adapter;
            return;
        }
        throw new IllegalStateException("the adapter must be implements DragGridAdapter");
    }

    @Override // android.widget.GridView
    public void setNumColumns(int numColumns) {
        super.setNumColumns(numColumns);
        this.mNumColumnsSet = true;
        this.mNumColumns = numColumns;
    }

    @Override // android.widget.GridView
    public void setColumnWidth(int columnWidth) {
        super.setColumnWidth(columnWidth);
        this.mColumnWidth = columnWidth;
    }

    @Override // android.widget.GridView
    public void setHorizontalSpacing(int horizontalSpacing) {
        super.setHorizontalSpacing(horizontalSpacing);
        this.mHorizontalSpacing = horizontalSpacing;
    }

    @Override // android.widget.GridView
    public void setVerticalSpacing(int verticalSpacing) {
        super.setVerticalSpacing(verticalSpacing);
        this.mVerticalSpacing = verticalSpacing;
    }

    @Override // android.widget.GridView, android.widget.AbsListView, android.view.View
    protected void onMeasure(int widthMeasureSpec, int heightMeasureSpec) {
        int i;
        if (this.mNumColumns == -1) {
            if (this.mColumnWidth > 0) {
                int iMax = Math.max((View.MeasureSpec.getSize(widthMeasureSpec) - getPaddingLeft()) - getPaddingRight(), 0);
                int i2 = iMax / this.mColumnWidth;
                i = 1;
                if (i2 > 0) {
                    while (i2 != 1 && (this.mColumnWidth * i2) + ((i2 - 1) * this.mHorizontalSpacing) > iMax) {
                        i2--;
                    }
                    i = i2;
                }
            } else {
                i = 2;
            }
            this.mNumColumns = i;
        }
        super.onMeasure(widthMeasureSpec, heightMeasureSpec);
    }

    public void setDragResponseMS(long dragResponseMS) {
        this.dragResponseMS = dragResponseMS;
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (!isParentVisible()) {
            return false;
        }
        int action = ev.getAction();
        if (action == 0) {
            this.mDownX = (int) ev.getX();
            int y = (int) ev.getY();
            this.mDownY = y;
            this.mDragPosition = pointToPosition(this.mDownX, y);
            Log.d("johnson", "Action down mDragPosition is " + this.mDragPosition);
            if (this.mDragPosition == -1) {
                return super.dispatchTouchEvent(ev);
            }
            this.mHandler.postDelayed(this.mLongClickRunnable, this.dragResponseMS);
            View childAt = getChildAt(this.mDragPosition - getFirstVisiblePosition());
            this.mStartDragItemView = childAt;
            this.mPoint2ItemTop = this.mDownY - childAt.getTop();
            this.mPoint2ItemLeft = this.mDownX - this.mStartDragItemView.getLeft();
            this.mOffset2Top = (int) (ev.getRawY() - this.mDownY);
            this.mOffset2Left = (int) (ev.getRawX() - this.mDownX);
            this.mDownScrollBorder = getHeight() / 5;
            this.mUpScrollBorder = (getHeight() * 4) / 5;
            this.mStartDragItemView.setDrawingCacheEnabled(true);
            this.mDragBitmap = Bitmap.createBitmap(this.mStartDragItemView.getDrawingCache());
            this.mStartDragItemView.destroyDrawingCache();
        } else if (action == 1) {
            this.mHandler.removeCallbacks(this.mLongClickRunnable);
            this.mHandler.removeCallbacks(this.mScrollRunnable);
        } else if (action == 2) {
            if (!isTouchInItem(this.mStartDragItemView, (int) ev.getX(), (int) ev.getY())) {
                this.mHandler.removeCallbacks(this.mLongClickRunnable);
            }
        }
        return super.dispatchTouchEvent(ev);
    }

    private boolean isTouchInItem(View dragView, int x, int y) {
        if (dragView == null) {
            return false;
        }
        int left = dragView.getLeft();
        int top = dragView.getTop();
        return x >= left && x <= left + dragView.getWidth() && y >= top && y <= top + dragView.getHeight();
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent ev) {
        if (this.isDrag && this.mDragImageView != null) {
            int action = ev.getAction();
            if (action == 1) {
                Log.d("johnson", "DragGridView action up");
                onStopDrag();
                this.isDrag = false;
                GridViewCallback gridViewCallback = this.mCallback;
                if (gridViewCallback != null) {
                    gridViewCallback.onTouchActionUp(this.mDragPosition, (int) ev.getRawX(), (int) ev.getRawY());
                }
            } else if (action == 2) {
                this.moveX = (int) ev.getX();
                int y = (int) ev.getY();
                this.moveY = y;
                onDragItem(this.moveX, y);
                GridViewCallback gridViewCallback2 = this.mCallback;
                if (gridViewCallback2 != null) {
                    gridViewCallback2.onTouchMove((int) ev.getRawX(), (int) ev.getRawY());
                }
            }
            return true;
        }
        return super.onTouchEvent(ev);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createDragImage(Bitmap bitmap, int downX, int downY) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
        this.mWindowLayoutParams = layoutParams;
        layoutParams.format = -3;
        this.mWindowLayoutParams.gravity = 51;
        this.mWindowLayoutParams.x = (downX - this.mPoint2ItemLeft) + this.mOffset2Left;
        this.mWindowLayoutParams.y = ((downY - this.mPoint2ItemTop) + this.mOffset2Top) - this.mStatusHeight;
        this.mWindowLayoutParams.alpha = 0.55f;
        this.mWindowLayoutParams.width = -2;
        this.mWindowLayoutParams.height = -2;
        this.mWindowLayoutParams.flags = 24;
        ImageView imageView = new ImageView(getContext());
        this.mDragImageView = imageView;
        imageView.setImageBitmap(bitmap);
        this.mWindowManager.addView(this.mDragImageView, this.mWindowLayoutParams);
    }

    private void removeDragImage() {
        ImageView imageView = this.mDragImageView;
        if (imageView != null) {
            this.mWindowManager.removeView(imageView);
            this.mDragImageView = null;
        }
    }

    private void onDragItem(int moveX, int moveY) {
        this.mWindowLayoutParams.x = (moveX - this.mPoint2ItemLeft) + this.mOffset2Left;
        this.mWindowLayoutParams.y = ((moveY - this.mPoint2ItemTop) + this.mOffset2Top) - this.mStatusHeight;
        this.mWindowManager.updateViewLayout(this.mDragImageView, this.mWindowLayoutParams);
        onSwapItem(moveX, moveY);
        this.mHandler.post(this.mScrollRunnable);
    }

    private void onSwapItem(int moveX, int moveY) {
        final int iPointToPosition = pointToPosition(moveX, moveY);
        int i = this.mDragPosition;
        if (iPointToPosition == i || iPointToPosition == -1 || !this.mAnimationEnd) {
            return;
        }
        this.mDragAdapter.reorderItems(i, iPointToPosition);
        this.mDragAdapter.setHideItem(iPointToPosition);
        final ViewTreeObserver viewTreeObserver = getViewTreeObserver();
        viewTreeObserver.addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() { // from class: com.mohen.practice.view.DragGridView.4
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                viewTreeObserver.removeOnPreDrawListener(this);
                DragGridView dragGridView = DragGridView.this;
                dragGridView.animateReorder(dragGridView.mDragPosition, iPointToPosition);
                DragGridView.this.mDragPosition = iPointToPosition;
                Log.d("johnson", "observer mDragPosition is " + DragGridView.this.mDragPosition);
                return true;
            }
        });
    }

    private AnimatorSet createTranslationAnimations(View view, float startX, float endX, float startY, float endY) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "translationX", startX, endX);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "translationY", startY, endY);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        return animatorSet;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void animateReorder(final int oldPosition, final int newPosition) {
        boolean z = newPosition > oldPosition;
        LinkedList linkedList = new LinkedList();
        if (z) {
            while (oldPosition < newPosition) {
                View childAt = getChildAt(oldPosition - getFirstVisiblePosition());
                oldPosition++;
                if (oldPosition % this.mNumColumns == 0) {
                    linkedList.add(createTranslationAnimations(childAt, (-(childAt.getWidth() + this.mHorizontalSpacing)) * (this.mNumColumns - 1), 0.0f, childAt.getHeight() + this.mVerticalSpacing, 0.0f));
                } else {
                    linkedList.add(createTranslationAnimations(childAt, childAt.getWidth() + this.mHorizontalSpacing, 0.0f, 0.0f, 0.0f));
                }
            }
        } else {
            while (oldPosition > newPosition) {
                View childAt2 = getChildAt(oldPosition - getFirstVisiblePosition());
                if (oldPosition % this.mNumColumns == 0) {
                    linkedList.add(createTranslationAnimations(childAt2, (childAt2.getWidth() + this.mHorizontalSpacing) * (this.mNumColumns - 1), 0.0f, (-childAt2.getHeight()) - this.mVerticalSpacing, 0.0f));
                } else {
                    linkedList.add(createTranslationAnimations(childAt2, (-childAt2.getWidth()) - this.mHorizontalSpacing, 0.0f, 0.0f, 0.0f));
                }
                oldPosition--;
            }
        }
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(linkedList);
        animatorSet.setDuration(300L);
        animatorSet.setInterpolator(new AccelerateDecelerateInterpolator());
        animatorSet.addListener(new AnimatorListenerAdapter() { // from class: com.mohen.practice.view.DragGridView.5
            @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
            public void onAnimationStart(Animator animation) {
                DragGridView.this.mAnimationEnd = false;
            }

            @Override // com.nineoldandroids.animation.AnimatorListenerAdapter, com.nineoldandroids.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                DragGridView.this.mAnimationEnd = true;
            }
        });
        animatorSet.start();
    }

    private void onStopDrag() {
        View childAt = getChildAt(this.mDragPosition - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setVisibility(0);
        }
        this.mDragAdapter.setHideItem(-1);
        removeDragImage();
    }

    private static int getStatusHeight(Context context) {
        Rect rect = new Rect();
        ((Activity) context).getWindow().getDecorView().getWindowVisibleDisplayFrame(rect);
        int i = rect.top;
        if (i != 0) {
            return i;
        }
        try {
            Class<?> cls = Class.forName("com.android.internal.R$dimen");
            return context.getResources().getDimensionPixelSize(Integer.parseInt(cls.getField("status_bar_height").get(cls.newInstance()).toString()));
        } catch (Exception e) {
            e.printStackTrace();
            return i;
        }
    }

    public boolean isParentVisible() {
        return this.parentVisible;
    }

    public void setParentVisible(boolean parentVisible) {
        this.parentVisible = parentVisible;
    }
}
