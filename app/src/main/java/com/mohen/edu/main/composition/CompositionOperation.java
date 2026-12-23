package com.mohen.edu.main.composition;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mohen.edu.main.R;

/* JADX INFO: loaded from: classes.dex */
public class CompositionOperation extends RelativeLayout {
    public static byte CENTERBOTTOM = 2;
    public static byte CENTERTOP = 6;
    public static byte LEFTBOTTOM = 3;
    public static byte LEFTCENTER = 4;
    public static byte LEFTTOP = 5;
    public static byte RIGHTBOTTOM = 1;
    public static byte RIGHTCENTER = 8;
    public static byte RIGHTTOP = 7;
    private boolean areButtonsShowing;
    private ImageView cross;
    private int duretime;
    private boolean hasInit;
    private LinearLayout[] llayouts;
    private Animations myani;
    private Context mycontext;
    private RelativeLayout rlButton;

    public CompositionOperation(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.hasInit = false;
        this.areButtonsShowing = false;
        this.duretime = 300;
        this.mycontext = context;
    }

    public CompositionOperation(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.hasInit = false;
        this.areButtonsShowing = false;
        this.duretime = 300;
        this.mycontext = context;
    }

    public CompositionOperation(Context context) {
        super(context);
        this.hasInit = false;
        this.areButtonsShowing = false;
        this.duretime = 300;
        this.mycontext = context;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0098  */
    /* JADX WARN: Code duplicated, block: B:43:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:62:0x0101  */
    /* JADX WARN: Code duplicated, block: B:66:0x0119  */
    /* JADX WARN: Code duplicated, block: B:70:0x0146 A[LOOP:0: B:68:0x0142->B:70:0x0146, LOOP_END] */
    public void init(int[] iArr, int i, int i2, byte b, int i3, int i4) {
        RelativeLayout.LayoutParams layoutParams;
        Bitmap bitmapDecodeResource;
        double d;
        double d2;
        RelativeLayout relativeLayout;
        int i5;
        this.duretime = i4;
        int i6 = 15;
        int i7 = 9;
        if (b == RIGHTBOTTOM) {
            i7 = 11;
        } else {
            if (b != CENTERBOTTOM) {
                if (b != LEFTBOTTOM) {
                    if (b != LEFTCENTER) {
                        if (b == LEFTTOP) {
                            i6 = 10;
                        } else if (b == CENTERTOP) {
                            i6 = 10;
                            i7 = 14;
                        } else {
                            if (b == RIGHTTOP) {
                                i6 = 10;
                            } else if (b != RIGHTCENTER) {
                                i6 = 14;
                                i7 = 12;
                            }
                            i7 = 11;
                        }
                    }
                }
                layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
                bitmapDecodeResource = BitmapFactory.decodeResource(this.mycontext.getResources(), iArr[0]);
                if (b != CENTERBOTTOM || b == CENTERTOP) {
                    if (layoutParams.width != -1 && layoutParams.width != -2) {
                        d = i3;
                        if (layoutParams.width < (((double) (bitmapDecodeResource.getWidth() + i3)) + (d * 0.1d)) * 2.0d) {
                            layoutParams.width = (int) (((d * 1.1d) + ((double) bitmapDecodeResource.getWidth())) * 2.0d);
                        }
                    }
                } else if (layoutParams.width != -1 && layoutParams.width != -2) {
                    double d3 = i3;
                    if (layoutParams.width < ((double) (i3 + bitmapDecodeResource.getWidth())) + (d3 * 0.1d)) {
                        layoutParams.width = (int) ((d3 * 1.1d) + ((double) bitmapDecodeResource.getWidth()));
                    }
                }
                if (b != LEFTCENTER || b == RIGHTCENTER) {
                    if (layoutParams.height != -1 && layoutParams.height != -2) {
                        d2 = i3;
                        if (layoutParams.height < (((double) (bitmapDecodeResource.getHeight() + i3)) + (0.1d * d2)) * 2.0d) {
                            layoutParams.width = (int) (((d2 * 1.1d) + ((double) bitmapDecodeResource.getHeight())) * 2.0d);
                        }
                    }
                } else if (layoutParams.height != -1 && layoutParams.height != -2) {
                    double d4 = i3;
                    if (layoutParams.height < ((double) (bitmapDecodeResource.getHeight() + i3)) + (0.1d * d4)) {
                        layoutParams.height = (int) ((d4 * 1.1d) + ((double) bitmapDecodeResource.getHeight()));
                    }
                }
                setLayoutParams(layoutParams);
                relativeLayout = new RelativeLayout(this.mycontext);
                this.rlButton = new RelativeLayout(this.mycontext);
                this.llayouts = new LinearLayout[iArr.length];
                for (i5 = 0; i5 < iArr.length; i5++) {
                    ImageView imageView = new ImageView(this.mycontext);
                    imageView.setImageResource(iArr[i5]);
                    imageView.setLayoutParams(new LinearLayout.LayoutParams((int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_operation_size), (int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_operation_size)));
                    this.llayouts[i5] = new LinearLayout(this.mycontext);
                    this.llayouts[i5].setId(i5 + 100);
                    this.llayouts[i5].addView(imageView);
                    RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_operation_size), (int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_operation_size));
                    layoutParams2.alignWithParent = true;
                    layoutParams2.addRule(i7, -1);
                    layoutParams2.addRule(i6, -1);
                    this.llayouts[i5].setLayoutParams(layoutParams2);
                    this.llayouts[i5].setVisibility(4);
                    relativeLayout.addView(this.llayouts[i5]);
                }
                RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-1, -1);
                layoutParams3.alignWithParent = true;
                layoutParams3.addRule(i7, -1);
                layoutParams3.addRule(i6, -1);
                relativeLayout.setLayoutParams(layoutParams3);
                RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams((int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_button_width), (int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_button_height));
                layoutParams4.alignWithParent = true;
                layoutParams4.addRule(i7, -1);
                layoutParams4.addRule(i6, -1);
                this.rlButton.setLayoutParams(layoutParams4);
                this.rlButton.setBackgroundResource(i);
                ImageView imageView2 = new ImageView(this.mycontext);
                this.cross = imageView2;
                imageView2.setImageResource(i2);
                RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams((int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_button_width), (int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_button_height));
                layoutParams5.alignWithParent = true;
                layoutParams5.addRule(13, -1);
                this.cross.setLayoutParams(layoutParams5);
                this.rlButton.addView(this.cross);
                this.myani = new Animations(relativeLayout, b, i3);
                this.rlButton.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.composition.CompositionOperation.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        if (CompositionOperation.this.areButtonsShowing) {
                            CompositionOperation.this.myani.startAnimationsOut(CompositionOperation.this.duretime);
                            CompositionOperation.this.cross.startAnimation(Animations.getRotateAnimation(-270.0f, 0.0f, CompositionOperation.this.duretime));
                        } else {
                            CompositionOperation.this.myani.startAnimationsIn(CompositionOperation.this.duretime);
                            CompositionOperation.this.cross.startAnimation(Animations.getRotateAnimation(0.0f, -270.0f, CompositionOperation.this.duretime));
                        }
                        CompositionOperation compositionOperation = CompositionOperation.this;
                        compositionOperation.areButtonsShowing = !compositionOperation.areButtonsShowing;
                    }
                });
                this.cross.startAnimation(Animations.getRotateAnimation(0.0f, 360.0f, 200));
                addView(relativeLayout);
                addView(this.rlButton);
                this.hasInit = true;
            }
            i7 = 14;
        }
        i6 = 12;
        layoutParams = (RelativeLayout.LayoutParams) getLayoutParams();
        bitmapDecodeResource = BitmapFactory.decodeResource(this.mycontext.getResources(), iArr[0]);
        if (b != CENTERBOTTOM) {
            if (layoutParams.width != -1) {
                d = i3;
                if (layoutParams.width < (((double) (bitmapDecodeResource.getWidth() + i3)) + (d * 0.1d)) * 2.0d) {
                    layoutParams.width = (int) (((d * 1.1d) + ((double) bitmapDecodeResource.getWidth())) * 2.0d);
                }
            }
        } else if (layoutParams.width != -1) {
            d = i3;
            if (layoutParams.width < (((double) (bitmapDecodeResource.getWidth() + i3)) + (d * 0.1d)) * 2.0d) {
                layoutParams.width = (int) (((d * 1.1d) + ((double) bitmapDecodeResource.getWidth())) * 2.0d);
            }
        }
        if (b != LEFTCENTER) {
            if (layoutParams.height != -1) {
                d2 = i3;
                if (layoutParams.height < (((double) (bitmapDecodeResource.getHeight() + i3)) + (0.1d * d2)) * 2.0d) {
                    layoutParams.width = (int) (((d2 * 1.1d) + ((double) bitmapDecodeResource.getHeight())) * 2.0d);
                }
            }
        } else if (layoutParams.height != -1) {
            d2 = i3;
            if (layoutParams.height < (((double) (bitmapDecodeResource.getHeight() + i3)) + (0.1d * d2)) * 2.0d) {
                layoutParams.width = (int) (((d2 * 1.1d) + ((double) bitmapDecodeResource.getHeight())) * 2.0d);
            }
        }
        setLayoutParams(layoutParams);
        relativeLayout = new RelativeLayout(this.mycontext);
        this.rlButton = new RelativeLayout(this.mycontext);
        this.llayouts = new LinearLayout[iArr.length];
        while (i5 < iArr.length) {
            ImageView imageView3 = new ImageView(this.mycontext);
            imageView3.setImageResource(iArr[i5]);
            imageView3.setLayoutParams(new LinearLayout.LayoutParams((int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_operation_size), (int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_operation_size)));
            this.llayouts[i5] = new LinearLayout(this.mycontext);
            this.llayouts[i5].setId(i5 + 100);
            this.llayouts[i5].addView(imageView3);
            RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams((int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_operation_size), (int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_operation_size));
            layoutParams6.alignWithParent = true;
            layoutParams6.addRule(i7, -1);
            layoutParams6.addRule(i6, -1);
            this.llayouts[i5].setLayoutParams(layoutParams6);
            this.llayouts[i5].setVisibility(4);
            relativeLayout.addView(this.llayouts[i5]);
        }
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams7.alignWithParent = true;
        layoutParams7.addRule(i7, -1);
        layoutParams7.addRule(i6, -1);
        relativeLayout.setLayoutParams(layoutParams7);
        RelativeLayout.LayoutParams layoutParams8 = new RelativeLayout.LayoutParams((int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_button_width), (int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_button_height));
        layoutParams8.alignWithParent = true;
        layoutParams8.addRule(i7, -1);
        layoutParams8.addRule(i6, -1);
        this.rlButton.setLayoutParams(layoutParams8);
        this.rlButton.setBackgroundResource(i);
        ImageView imageView4 = new ImageView(this.mycontext);
        this.cross = imageView4;
        imageView4.setImageResource(i2);
        RelativeLayout.LayoutParams layoutParams9 = new RelativeLayout.LayoutParams((int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_button_width), (int) this.mycontext.getResources().getDimension(R.dimen.composition_compose_button_height));
        layoutParams9.alignWithParent = true;
        layoutParams9.addRule(13, -1);
        this.cross.setLayoutParams(layoutParams9);
        this.rlButton.addView(this.cross);
        this.myani = new Animations(relativeLayout, b, i3);
        this.rlButton.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.composition.CompositionOperation.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (CompositionOperation.this.areButtonsShowing) {
                    CompositionOperation.this.myani.startAnimationsOut(CompositionOperation.this.duretime);
                    CompositionOperation.this.cross.startAnimation(Animations.getRotateAnimation(-270.0f, 0.0f, CompositionOperation.this.duretime));
                } else {
                    CompositionOperation.this.myani.startAnimationsIn(CompositionOperation.this.duretime);
                    CompositionOperation.this.cross.startAnimation(Animations.getRotateAnimation(0.0f, -270.0f, CompositionOperation.this.duretime));
                }
                CompositionOperation compositionOperation = CompositionOperation.this;
                compositionOperation.areButtonsShowing = !compositionOperation.areButtonsShowing;
            }
        });
        this.cross.startAnimation(Animations.getRotateAnimation(0.0f, 360.0f, 200));
        addView(relativeLayout);
        addView(this.rlButton);
        this.hasInit = true;
    }

    public void switchCenterBackground(int i) {
        this.rlButton.setBackgroundResource(i);
    }

    public void switchCrossImage(int i) {
        this.cross.setImageResource(i);
    }

    public void collapse() {
        this.myani.startAnimationsOut(this.duretime);
        this.cross.startAnimation(Animations.getRotateAnimation(-270.0f, 0.0f, this.duretime));
        this.areButtonsShowing = false;
    }

    public void expand() {
        this.myani.startAnimationsIn(this.duretime);
        this.cross.startAnimation(Animations.getRotateAnimation(0.0f, -270.0f, this.duretime));
        this.areButtonsShowing = true;
    }

    public boolean isInit() {
        return this.hasInit;
    }

    public boolean isShow() {
        return this.areButtonsShowing;
    }

    public void setButtonsOnClickListener(final View.OnClickListener onClickListener) {
        if (this.llayouts == null) {
            return;
        }
        int i = 0;
        while (true) {
            LinearLayout[] linearLayoutArr = this.llayouts;
            if (i >= linearLayoutArr.length) {
                return;
            }
            if (linearLayoutArr[i] != null) {
                linearLayoutArr[i].setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.composition.CompositionOperation.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                        CompositionOperation.this.collapse();
                        onClickListener.onClick(view);
                    }
                });
            }
            i++;
        }
    }
}
