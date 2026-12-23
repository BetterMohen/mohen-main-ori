package com.mohen.edu.main.note;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.Logger;
import com.mohen.edu.main.util.ProtectedEyesUtils;

/* JADX INFO: loaded from: classes.dex */
public class NotePenSettingsView extends LinearLayout {
    private ImageView btnGpen;
    private ImageView btnYpen;
    private FontAttr fontAttr;
    private Context mContext;
    private int qAdd;
    private ImageView rbOneToFive;
    private ImageView rbOneToFour;
    private ImageView rbOneToOne;
    private ImageView rbOneToSix;
    private ImageView rbOneToThree;
    private ImageView rbOneToTwo;
    private ImageView rbTwoToFive;
    private ImageView rbTwoToFour;
    private ImageView rbTwoToOne;
    private ImageView rbTwoToSix;
    private ImageView rbTwoToThree;
    private ImageView rbTwoToTwo;
    private SeekBar seekBar;
    private int yAdd;

    enum TYPE {
        PEN,
        COLOR
    }

    public NotePenSettingsView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.qAdd = 5;
        this.yAdd = 15;
        this.mContext = context;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.btnGpen = (ImageView) findViewById(R.id.btn_gpen);
        this.btnYpen = (ImageView) findViewById(R.id.btn_ypen);
        this.rbOneToOne = (ImageView) findViewById(R.id.rbColor1_1);
        this.rbOneToTwo = (ImageView) findViewById(R.id.rbColor1_2);
        this.rbOneToThree = (ImageView) findViewById(R.id.rbColor1_3);
        this.rbOneToFour = (ImageView) findViewById(R.id.rbColor1_4);
        this.rbOneToFive = (ImageView) findViewById(R.id.rbColor1_5);
        this.rbOneToSix = (ImageView) findViewById(R.id.rbColor1_6);
        this.rbTwoToOne = (ImageView) findViewById(R.id.rbColor2_1);
        this.rbTwoToTwo = (ImageView) findViewById(R.id.rbColor2_2);
        this.rbTwoToThree = (ImageView) findViewById(R.id.rbColor2_3);
        this.rbTwoToFour = (ImageView) findViewById(R.id.rbColor2_4);
        this.rbTwoToFive = (ImageView) findViewById(R.id.rbColor2_5);
        this.rbTwoToSix = (ImageView) findViewById(R.id.rbColor2_6);
        this.seekBar = (SeekBar) findViewById(R.id.sb_font_thickness);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rbOneToOne.setImageResource(R.drawable.color_1_1);
            this.rbOneToTwo.setImageResource(R.drawable.color_1_2);
            this.rbOneToThree.setImageResource(R.drawable.color_1_3);
            this.rbOneToFour.setImageResource(R.drawable.color_1_4);
            this.rbOneToFive.setImageResource(R.drawable.color_1_5);
            this.rbOneToSix.setImageResource(R.drawable.color_1_6);
            this.rbTwoToOne.setImageResource(R.drawable.color_2_1);
            this.rbTwoToTwo.setImageResource(R.drawable.color_2_2);
            this.rbTwoToThree.setImageResource(R.drawable.color_2_3);
            this.rbTwoToFour.setImageResource(R.drawable.color_2_4);
            this.rbTwoToFive.setImageResource(R.drawable.color_2_5);
            this.rbTwoToSix.setImageResource(R.drawable.color_2_6);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rbOneToOne.setImageResource(R.drawable.color_1_1_eyes);
            this.rbOneToTwo.setImageResource(R.drawable.color_1_2_eyes);
            this.rbOneToThree.setImageResource(R.drawable.color_1_3_eyes);
            this.rbOneToFour.setImageResource(R.drawable.color_1_4_eyes);
            this.rbOneToFive.setImageResource(R.drawable.color_1_5_eyes);
            this.rbOneToSix.setImageResource(R.drawable.color_1_6_eyes);
            this.rbTwoToOne.setImageResource(R.drawable.color_2_1_eyes);
            this.rbTwoToTwo.setImageResource(R.drawable.color_2_2_eyes);
            this.rbTwoToThree.setImageResource(R.drawable.color_2_3_eyes);
            this.rbTwoToFour.setImageResource(R.drawable.color_2_4_eyes);
            this.rbTwoToFive.setImageResource(R.drawable.color_2_5_eyes);
            this.rbTwoToSix.setImageResource(R.drawable.color_2_6_eyes);
        }
        this.seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.mohen.edu.main.note.NotePenSettingsView.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar) {
                int progress;
                int i;
                Logger.debug("onStopTrack" + seekBar.getProgress());
                int thickness = NotePenSettingsView.this.fontAttr.getThickness();
                int type_pen_id = NotePenSettingsView.this.fontAttr.getType_pen_id();
                if (type_pen_id != 0) {
                    if (type_pen_id == 1) {
                        progress = seekBar.getProgress() + 1;
                        i = NotePenSettingsView.this.qAdd;
                    } else if (type_pen_id == 2) {
                        progress = seekBar.getProgress() + 1;
                        i = NotePenSettingsView.this.yAdd;
                    }
                    thickness = progress + i;
                } else {
                    thickness = seekBar.getProgress() + 1;
                }
                NotePenSettingsView.this.fontAttr.setThickness(thickness);
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar) {
                Logger.debug("onStopTrack");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                Logger.debug("onProgress changed " + i);
            }
        });
        this.btnGpen.setOnClickListener(new FontOnClickListener(TYPE.PEN));
        this.btnYpen.setOnClickListener(new FontOnClickListener(TYPE.PEN));
        this.rbOneToOne.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbOneToTwo.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbOneToThree.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbOneToFour.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbOneToFive.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbOneToSix.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbTwoToOne.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbTwoToTwo.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbTwoToThree.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbTwoToFour.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbTwoToFive.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.rbTwoToSix.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
    }

    public void initFontView(FontAttr fontAttr) {
        this.fontAttr = fontAttr;
        clearColorViewSelected();
        this.seekBar.setProgress(fontAttr.getThickness() - 1);
        int type_pen_id = fontAttr.getType_pen_id();
        if (type_pen_id == 0) {
            this.btnGpen.setSelected(true);
            this.seekBar.setProgress(fontAttr.getThickness() - 1);
        } else if (type_pen_id == 2) {
            this.btnYpen.setSelected(true);
            this.seekBar.setProgress((fontAttr.getThickness() - this.yAdd) - 1);
        }
        if (ProtectedEyesUtils.getUIMode() == 0) {
            switch (fontAttr.getColor_id()) {
                case 1:
                    this.rbOneToOne.setSelected(true);
                    break;
                case 2:
                    this.rbOneToTwo.setSelected(true);
                    break;
                case 3:
                    this.rbOneToThree.setSelected(true);
                    break;
                case 4:
                    this.rbOneToFour.setSelected(true);
                    break;
                case 5:
                    this.rbOneToFive.setSelected(true);
                    break;
                case 6:
                    this.rbOneToSix.setSelected(true);
                    break;
                case 7:
                    this.rbTwoToOne.setSelected(true);
                    break;
                case 8:
                    this.rbTwoToTwo.setSelected(true);
                    break;
                case 9:
                    this.rbTwoToThree.setSelected(true);
                    break;
                case 10:
                    this.rbTwoToFour.setSelected(true);
                    break;
                case 11:
                    this.rbTwoToFive.setSelected(true);
                    break;
                case 12:
                    this.rbTwoToSix.setSelected(true);
                    break;
            }
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            switch (fontAttr.getColor_id()) {
                case 101:
                    this.rbOneToOne.setSelected(true);
                    break;
                case 102:
                    this.rbOneToTwo.setSelected(true);
                    break;
                case 103:
                    this.rbOneToThree.setSelected(true);
                    break;
                case 104:
                    this.rbOneToFour.setSelected(true);
                    break;
                case 105:
                    this.rbOneToFive.setSelected(true);
                    break;
                case 106:
                    this.rbOneToSix.setSelected(true);
                    break;
                case 107:
                    this.rbTwoToOne.setSelected(true);
                    break;
                case 108:
                    this.rbTwoToTwo.setSelected(true);
                    break;
                case 109:
                    this.rbTwoToThree.setSelected(true);
                    break;
                case 110:
                    this.rbTwoToFour.setSelected(true);
                    break;
                case 111:
                    this.rbTwoToFive.setSelected(true);
                    break;
                case 112:
                    this.rbTwoToSix.setSelected(true);
                    break;
            }
        }
    }

    class FontOnClickListener implements View.OnClickListener {
        private TYPE type;

        public FontOnClickListener(TYPE type) {
            this.type = type;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = AnonymousClass2.$SwitchMap$com$mohen$edu$main$note$NotePenSettingsView$TYPE[this.type.ordinal()];
            if (i == 1) {
                NotePenSettingsView.this.btnGpen.setSelected(false);
                NotePenSettingsView.this.btnYpen.setSelected(false);
            } else if (i == 2) {
                NotePenSettingsView.this.clearColorViewSelected();
            }
            if (ProtectedEyesUtils.getUIMode() == 0) {
                int id = view.getId();
                if (id == R.id.btn_gpen) {
                    NotePenSettingsView.this.btnGpen.setSelected(true);
                    NotePenSettingsView.this.fontAttr.setType_pen(PenType.GPen);
                    NotePenSettingsView.this.fontAttr.setType_pen_id(0);
                    NotePenSettingsView.this.fontAttr.setThickness(NotePenSettingsView.this.seekBar.getProgress() + 1);
                } else if (id != R.id.btn_ypen) {
                    switch (id) {
                        case R.id.rbColor1_1 /* 2131231717 */:
                            NotePenSettingsView.this.rbOneToOne.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_1);
                            NotePenSettingsView.this.fontAttr.setColor_id(1);
                            break;
                        case R.id.rbColor1_2 /* 2131231718 */:
                            NotePenSettingsView.this.rbOneToTwo.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_2);
                            NotePenSettingsView.this.fontAttr.setColor_id(2);
                            break;
                        case R.id.rbColor1_3 /* 2131231719 */:
                            NotePenSettingsView.this.rbOneToThree.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_3);
                            NotePenSettingsView.this.fontAttr.setColor_id(3);
                            break;
                        case R.id.rbColor1_4 /* 2131231720 */:
                            NotePenSettingsView.this.rbOneToFour.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_4);
                            NotePenSettingsView.this.fontAttr.setColor_id(4);
                            break;
                        case R.id.rbColor1_5 /* 2131231721 */:
                            NotePenSettingsView.this.rbOneToFive.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_5);
                            NotePenSettingsView.this.fontAttr.setColor_id(5);
                            break;
                        case R.id.rbColor1_6 /* 2131231722 */:
                            NotePenSettingsView.this.rbOneToSix.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_6);
                            NotePenSettingsView.this.fontAttr.setColor_id(6);
                            break;
                        case R.id.rbColor2_1 /* 2131231723 */:
                            NotePenSettingsView.this.rbTwoToOne.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_1);
                            NotePenSettingsView.this.fontAttr.setColor_id(7);
                            break;
                        case R.id.rbColor2_2 /* 2131231724 */:
                            NotePenSettingsView.this.rbTwoToTwo.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_2);
                            NotePenSettingsView.this.fontAttr.setColor_id(8);
                            break;
                        case R.id.rbColor2_3 /* 2131231725 */:
                            NotePenSettingsView.this.rbTwoToThree.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_3);
                            NotePenSettingsView.this.fontAttr.setColor_id(9);
                            break;
                        case R.id.rbColor2_4 /* 2131231726 */:
                            NotePenSettingsView.this.rbTwoToFour.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_4);
                            NotePenSettingsView.this.fontAttr.setColor_id(10);
                            break;
                        case R.id.rbColor2_5 /* 2131231727 */:
                            NotePenSettingsView.this.rbTwoToFive.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_5);
                            NotePenSettingsView.this.fontAttr.setColor_id(11);
                            break;
                        case R.id.rbColor2_6 /* 2131231728 */:
                            NotePenSettingsView.this.rbTwoToSix.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_6);
                            NotePenSettingsView.this.fontAttr.setColor_id(12);
                            break;
                    }
                } else {
                    NotePenSettingsView.this.btnYpen.setSelected(true);
                    NotePenSettingsView.this.fontAttr.setType_pen(PenType.YPen);
                    NotePenSettingsView.this.fontAttr.setType_pen_id(2);
                    NotePenSettingsView.this.fontAttr.setThickness(NotePenSettingsView.this.seekBar.getProgress() + 1 + NotePenSettingsView.this.yAdd);
                }
            } else if (ProtectedEyesUtils.getUIMode() == 1) {
                int id2 = view.getId();
                if (id2 == R.id.btn_gpen) {
                    NotePenSettingsView.this.btnGpen.setSelected(true);
                    NotePenSettingsView.this.fontAttr.setType_pen(PenType.GPen);
                    NotePenSettingsView.this.fontAttr.setType_pen_id(0);
                    NotePenSettingsView.this.fontAttr.setThickness(NotePenSettingsView.this.seekBar.getProgress() + 1);
                } else if (id2 != R.id.btn_ypen) {
                    switch (id2) {
                        case R.id.rbColor1_1 /* 2131231717 */:
                            NotePenSettingsView.this.rbOneToOne.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_1_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(101);
                            break;
                        case R.id.rbColor1_2 /* 2131231718 */:
                            NotePenSettingsView.this.rbOneToTwo.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_2_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(102);
                            break;
                        case R.id.rbColor1_3 /* 2131231719 */:
                            NotePenSettingsView.this.rbOneToThree.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_3_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(103);
                            break;
                        case R.id.rbColor1_4 /* 2131231720 */:
                            NotePenSettingsView.this.rbOneToFour.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_4_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(104);
                            break;
                        case R.id.rbColor1_5 /* 2131231721 */:
                            NotePenSettingsView.this.rbOneToFive.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_5_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(105);
                            break;
                        case R.id.rbColor1_6 /* 2131231722 */:
                            NotePenSettingsView.this.rbOneToSix.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR1_6_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(106);
                            break;
                        case R.id.rbColor2_1 /* 2131231723 */:
                            NotePenSettingsView.this.rbTwoToOne.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_1_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(107);
                            break;
                        case R.id.rbColor2_2 /* 2131231724 */:
                            NotePenSettingsView.this.rbTwoToTwo.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_2_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(108);
                            break;
                        case R.id.rbColor2_3 /* 2131231725 */:
                            NotePenSettingsView.this.rbTwoToThree.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_3_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(109);
                            break;
                        case R.id.rbColor2_4 /* 2131231726 */:
                            NotePenSettingsView.this.rbTwoToFour.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_4_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(110);
                            break;
                        case R.id.rbColor2_5 /* 2131231727 */:
                            NotePenSettingsView.this.rbTwoToFive.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_5_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(111);
                            break;
                        case R.id.rbColor2_6 /* 2131231728 */:
                            NotePenSettingsView.this.rbTwoToSix.setSelected(true);
                            NotePenSettingsView.this.fontAttr.setColor(MyColor.COLOR2_6_eyes);
                            NotePenSettingsView.this.fontAttr.setColor_id(112);
                            break;
                    }
                } else {
                    NotePenSettingsView.this.btnYpen.setSelected(true);
                    NotePenSettingsView.this.fontAttr.setType_pen(PenType.YPen);
                    NotePenSettingsView.this.fontAttr.setType_pen_id(2);
                    NotePenSettingsView.this.fontAttr.setThickness(NotePenSettingsView.this.seekBar.getProgress() + 1 + NotePenSettingsView.this.yAdd);
                }
            }
            if (NotePenSettingsView.this.fontAttr.getType_pen_id() == 2) {
                NotePenSettingsView.this.fontAttr.setColor(Color.argb(25, Color.red(NotePenSettingsView.this.fontAttr.getColor()), Color.green(NotePenSettingsView.this.fontAttr.getColor()), Color.blue(NotePenSettingsView.this.fontAttr.getColor())));
                return;
            }
            NotePenSettingsView.this.fontAttr.setColor(Color.rgb(Color.red(NotePenSettingsView.this.fontAttr.getColor()), Color.green(NotePenSettingsView.this.fontAttr.getColor()), Color.blue(NotePenSettingsView.this.fontAttr.getColor())));
        }
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.note.NotePenSettingsView$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$mohen$edu$main$note$NotePenSettingsView$TYPE;

        static {
            int[] iArr = new int[TYPE.values().length];
            $SwitchMap$com$mohen$edu$main$note$NotePenSettingsView$TYPE = iArr;
            try {
                iArr[TYPE.PEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$note$NotePenSettingsView$TYPE[TYPE.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void clearColorViewSelected() {
        this.rbOneToOne.setSelected(false);
        this.rbOneToTwo.setSelected(false);
        this.rbOneToThree.setSelected(false);
        this.rbOneToFour.setSelected(false);
        this.rbOneToFive.setSelected(false);
        this.rbOneToSix.setSelected(false);
        this.rbTwoToOne.setSelected(false);
        this.rbTwoToTwo.setSelected(false);
        this.rbTwoToThree.setSelected(false);
        this.rbTwoToFour.setSelected(false);
        this.rbTwoToFive.setSelected(false);
        this.rbTwoToSix.setSelected(false);
    }

    public FontAttr getFontAttr() {
        return this.fontAttr;
    }
}
