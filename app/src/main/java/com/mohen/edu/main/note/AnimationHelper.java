package com.mohen.edu.main.note;

import android.content.Context;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.TranslateAnimation;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes.dex */
public class AnimationHelper {
    public static final int _TYPE_EXPAND = 0;
    public static final int _TYPE_HIDE = 1;
    private Context mContext;
    private NoteThrumbListener mListener;

    public interface NoteThrumbListener {
        void expandFinish();

        void expandStart();

        void hideFinish();

        void hideStart();
    }

    public AnimationHelper(Context context) {
        this.mContext = context;
    }

    public void setNoteThrumbListener(NoteThrumbListener noteThrumbListener) {
        this.mListener = noteThrumbListener;
    }

    public void moveViewWithAnimation(final int i, final View view, final float f, final float f2, final float f3, final float f4, int i2, int i3, final boolean z) {
        TranslateAnimation translateAnimation = new TranslateAnimation(f, f2, f3, f4);
        translateAnimation.setDuration(i2);
        translateAnimation.setStartOffset(i3);
        translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mohen.edu.main.note.AnimationHelper.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                if (i == 1) {
                    AnimationHelper.this.mListener.hideStart();
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                int i4 = (int) (f2 - f);
                int i5 = (int) (f4 - f3);
                int left = view.getLeft();
                int top = view.getTop();
                int width = view.getWidth();
                int height = view.getHeight();
                view.clearAnimation();
                if (!z) {
                    int i6 = left + i4;
                    int i7 = top + i5;
                    view.layout(i6, i7, width + i6, height + i7);
                } else {
                    view.layout(left, top, width + left, height + top);
                }
                if (i == 0) {
                    AnimationHelper.this.mListener.expandFinish();
                }
            }
        });
        view.startAnimation(translateAnimation);
    }

    public void expandAnimation(final View view, View view2) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.note_thrumb_expand_anim);
        animationLoadAnimation.setFillAfter(true);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mohen.edu.main.note.AnimationHelper.2
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                AnimationHelper.this.mListener.expandStart();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                view.clearAnimation();
                AnimationHelper.this.mListener.expandFinish();
            }
        });
        view.startAnimation(animationLoadAnimation);
    }

    public void hideAnimation(final View view, View view2) {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this.mContext, R.anim.note_thrumb_hide_anim);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mohen.edu.main.note.AnimationHelper.3
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                AnimationHelper.this.mListener.hideStart();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                view.clearAnimation();
                AnimationHelper.this.mListener.hideFinish();
            }
        });
        view.startAnimation(animationLoadAnimation);
    }
}
