package com.mohen.edu.main.composition;

import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.RotateAnimation;
import android.widget.LinearLayout;
import com.nineoldandroids.animation.Animator;
import com.nineoldandroids.view.ViewPropertyAnimator;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class Animations {
    public static byte CENTERBOTTOM = 2;
    public static byte CENTERTOP = 6;
    public static byte LEFTBOTTOM = 3;
    public static byte LEFTCENTER = 4;
    public static byte LEFTTOP = 5;
    public static byte RIGHTBOTTOM = 1;
    public static byte RIGHTCENTER = 8;
    public static byte RIGHTTOP = 7;
    public final int R;
    private final int amount;
    private ViewGroup clayout;
    private double fullangle;
    private int pc;
    private byte xOri;
    private byte yOri;
    private boolean isOpen = false;
    private List<ViewPropertyAnimator> viewAnimators = new ArrayList();

    public Animations(ViewGroup viewGroup, int i, int i2) {
        this.fullangle = 180.0d;
        this.xOri = (byte) 1;
        this.yOri = (byte) 1;
        this.pc = i;
        this.clayout = viewGroup;
        this.amount = viewGroup.getChildCount();
        this.R = i2;
        for (int i3 = 0; i3 < this.amount; i3++) {
            this.viewAnimators.add(ViewPropertyAnimator.animate(this.clayout.getChildAt(i3)));
        }
        if (i == RIGHTBOTTOM) {
            this.fullangle = 90.0d;
            this.xOri = (byte) -1;
            this.yOri = (byte) -1;
            return;
        }
        if (i == CENTERBOTTOM) {
            this.fullangle = 180.0d;
            this.xOri = (byte) -1;
            this.yOri = (byte) -1;
            return;
        }
        if (i == LEFTBOTTOM) {
            this.fullangle = 90.0d;
            this.xOri = (byte) 1;
            this.yOri = (byte) -1;
            return;
        }
        if (i == LEFTCENTER) {
            this.fullangle = 180.0d;
            this.xOri = (byte) 1;
            this.yOri = (byte) -1;
            return;
        }
        if (i == LEFTTOP) {
            this.fullangle = 90.0d;
            this.xOri = (byte) 1;
            this.yOri = (byte) 1;
            return;
        }
        if (i == CENTERTOP) {
            this.fullangle = 180.0d;
            this.xOri = (byte) -1;
            this.yOri = (byte) 1;
        } else if (i == RIGHTTOP) {
            this.fullangle = 90.0d;
            this.xOri = (byte) -1;
            this.yOri = (byte) 1;
        } else if (i == RIGHTCENTER) {
            this.fullangle = 180.0d;
            this.xOri = (byte) -1;
            this.yOri = (byte) -1;
        }
    }

    private class AnimListener implements Animator.AnimatorListener {
        private View target;

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        public AnimListener(View view) {
            this.target = view;
        }

        @Override // com.nineoldandroids.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            if (Animations.this.isOpen) {
                return;
            }
            this.target.setVisibility(4);
        }
    }

    public void startAnimationsIn(int i) {
        double dCos;
        double dSin;
        this.isOpen = true;
        for (int i2 = 0; i2 < this.clayout.getChildCount(); i2++) {
            LinearLayout linearLayout = (LinearLayout) this.clayout.getChildAt(i2);
            double d = this.fullangle / ((double) (this.amount - 1));
            int i3 = this.pc;
            if (i3 == LEFTCENTER || i3 == RIGHTCENTER) {
                double d2 = ((d * ((double) i2)) * 3.141592653589793d) / 180.0d;
                double dSin2 = Math.sin(d2) * ((double) this.R);
                double dCos2 = Math.cos(d2) * ((double) this.R);
                dCos = dSin2;
                dSin = dCos2;
            } else {
                double d3 = ((d * ((double) i2)) * 3.141592653589793d) / 180.0d;
                dSin = Math.sin(d3) * ((double) this.R);
                dCos = Math.cos(d3) * ((double) this.R);
            }
            ViewPropertyAnimator viewPropertyAnimator = this.viewAnimators.get(i2);
            viewPropertyAnimator.setListener(null);
            linearLayout.setVisibility(0);
            viewPropertyAnimator.x((float) (((double) linearLayout.getLeft()) + (((double) this.xOri) * dCos))).y((float) (((double) linearLayout.getTop()) + (((double) this.yOri) * dSin)));
        }
    }

    public void startAnimationsOut(int i) {
        this.isOpen = false;
        for (int i2 = 0; i2 < this.clayout.getChildCount(); i2++) {
            LinearLayout linearLayout = (LinearLayout) this.clayout.getChildAt(i2);
            ViewPropertyAnimator viewPropertyAnimator = this.viewAnimators.get(i2);
            viewPropertyAnimator.setListener(null);
            viewPropertyAnimator.x(linearLayout.getLeft()).y(linearLayout.getTop());
            viewPropertyAnimator.setListener(new AnimListener(linearLayout));
        }
    }

    public int getPosCode() {
        return this.pc;
    }

    public static Animation getRotateAnimation(float f, float f2, int i) {
        RotateAnimation rotateAnimation = new RotateAnimation(f, f2, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(i);
        rotateAnimation.setFillAfter(true);
        return rotateAnimation;
    }
}
