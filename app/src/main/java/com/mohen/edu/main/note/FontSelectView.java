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

/* JADX INFO: loaded from: classes.dex */
public class FontSelectView extends LinearLayout {
    private ImageView btnGpen;
    private ImageView btnYpen;
    private FontAttr fontAttr;
    private ImageView ivColorBlack;
    private ImageView ivColorBlue;
    private ImageView ivColorGreen;
    private ImageView ivColorRed;
    private ImageView ivColorYellow;
    private int qAdd;
    private SeekBar seekBar;
    private int yAdd;

    enum TYPE {
        PEN,
        COLOR
    }

    public FontSelectView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.qAdd = 5;
        this.yAdd = 15;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.btnGpen = (ImageView) findViewById(R.id.btn_gpen);
        this.btnYpen = (ImageView) findViewById(R.id.btn_ypen);
        this.ivColorGreen = (ImageView) findViewById(R.id.iv_color_green);
        this.ivColorBlack = (ImageView) findViewById(R.id.iv_color_black);
        this.ivColorRed = (ImageView) findViewById(R.id.iv_color_red);
        this.ivColorBlue = (ImageView) findViewById(R.id.iv_color_blue);
        this.ivColorYellow = (ImageView) findViewById(R.id.iv_color_yellow);
        SeekBar seekBar = (SeekBar) findViewById(R.id.sb_font_thickness);
        this.seekBar = seekBar;
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.mohen.edu.main.note.FontSelectView.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
                int progress;
                int i;
                Logger.debug("onStopTrack" + seekBar2.getProgress());
                int thickness = FontSelectView.this.fontAttr.getThickness();
                int type_pen_id = FontSelectView.this.fontAttr.getType_pen_id();
                if (type_pen_id != 0) {
                    if (type_pen_id == 1) {
                        progress = seekBar2.getProgress() / 10;
                        i = FontSelectView.this.qAdd;
                    } else if (type_pen_id == 2) {
                        progress = seekBar2.getProgress() / 10;
                        i = FontSelectView.this.yAdd;
                    }
                    thickness = i + progress;
                } else {
                    thickness = seekBar2.getProgress() / 10;
                }
                if (thickness < 1) {
                    FontSelectView.this.fontAttr.setThickness(1);
                } else {
                    FontSelectView.this.fontAttr.setThickness(thickness);
                }
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
                Logger.debug("onStopTrack");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                Logger.debug("onProgress changed " + i);
            }
        });
        this.btnGpen.setOnClickListener(new FontOnClickListener(TYPE.PEN));
        this.btnYpen.setOnClickListener(new FontOnClickListener(TYPE.PEN));
        this.ivColorBlack.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.ivColorBlue.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.ivColorGreen.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.ivColorYellow.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
        this.ivColorRed.setOnClickListener(new FontOnClickListener(TYPE.COLOR));
    }

    public void initFontView(FontAttr fontAttr) {
        this.fontAttr = fontAttr;
        this.ivColorBlack.setSelected(false);
        this.ivColorGreen.setSelected(false);
        this.ivColorYellow.setSelected(false);
        this.ivColorBlue.setSelected(false);
        this.ivColorRed.setSelected(false);
        this.seekBar.setProgress(fontAttr.getThickness());
        int type_pen_id = fontAttr.getType_pen_id();
        if (type_pen_id == 0) {
            this.btnGpen.setSelected(true);
            this.seekBar.setProgress(fontAttr.getThickness() * 10);
        } else if (type_pen_id == 2) {
            this.btnYpen.setSelected(true);
            this.seekBar.setProgress((fontAttr.getThickness() - this.yAdd) * 10);
        }
        int color_id = fontAttr.getColor_id();
        if (color_id == 1) {
            this.ivColorBlack.setSelected(true);
            return;
        }
        if (color_id == 2) {
            this.ivColorBlue.setSelected(true);
            return;
        }
        if (color_id == 3) {
            this.ivColorRed.setSelected(true);
        } else if (color_id == 4) {
            this.ivColorYellow.setSelected(true);
        } else {
            if (color_id != 5) {
                return;
            }
            this.ivColorGreen.setSelected(true);
        }
    }

    class FontOnClickListener implements View.OnClickListener {
        private TYPE type;

        public FontOnClickListener(TYPE type) {
            this.type = type;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int i = AnonymousClass2.$SwitchMap$com$mohen$edu$main$note$FontSelectView$TYPE[this.type.ordinal()];
            if (i == 1) {
                FontSelectView.this.btnGpen.setSelected(false);
                FontSelectView.this.btnYpen.setSelected(false);
            } else if (i == 2) {
                FontSelectView.this.ivColorBlack.setSelected(false);
                FontSelectView.this.ivColorBlue.setSelected(false);
                FontSelectView.this.ivColorGreen.setSelected(false);
                FontSelectView.this.ivColorYellow.setSelected(false);
                FontSelectView.this.ivColorRed.setSelected(false);
            }
            int id = view.getId();
            if (id == R.id.btn_gpen) {
                FontSelectView.this.btnGpen.setSelected(true);
                FontSelectView.this.fontAttr.setType_pen(PenType.GPen);
                FontSelectView.this.fontAttr.setType_pen_id(0);
                if (FontSelectView.this.seekBar.getProgress() / 10 < 1) {
                    FontSelectView.this.fontAttr.setThickness(1);
                } else {
                    FontSelectView.this.fontAttr.setThickness(FontSelectView.this.seekBar.getProgress() / 10);
                }
            } else if (id != R.id.btn_ypen) {
                switch (id) {
                    case R.id.iv_color_black /* 2131231468 */:
                        FontSelectView.this.ivColorBlack.setSelected(true);
                        FontSelectView.this.fontAttr.setColor(MyColor.BLACK);
                        FontSelectView.this.fontAttr.setColor_id(1);
                        break;
                    case R.id.iv_color_blue /* 2131231469 */:
                        FontSelectView.this.ivColorBlue.setSelected(true);
                        FontSelectView.this.fontAttr.setColor(MyColor.BLUE);
                        FontSelectView.this.fontAttr.setColor_id(2);
                        break;
                    case R.id.iv_color_green /* 2131231470 */:
                        FontSelectView.this.ivColorGreen.setSelected(true);
                        FontSelectView.this.fontAttr.setColor(MyColor.GREEN);
                        FontSelectView.this.fontAttr.setColor_id(5);
                        break;
                    case R.id.iv_color_red /* 2131231471 */:
                        FontSelectView.this.ivColorRed.setSelected(true);
                        FontSelectView.this.fontAttr.setColor(MyColor.RED);
                        FontSelectView.this.fontAttr.setColor_id(3);
                        break;
                    case R.id.iv_color_yellow /* 2131231472 */:
                        FontSelectView.this.ivColorYellow.setSelected(true);
                        FontSelectView.this.fontAttr.setColor(MyColor.YELLOW);
                        FontSelectView.this.fontAttr.setColor_id(4);
                        break;
                }
            } else {
                FontSelectView.this.btnYpen.setSelected(true);
                FontSelectView.this.fontAttr.setType_pen(PenType.YPen);
                FontSelectView.this.fontAttr.setType_pen_id(2);
                FontSelectView.this.fontAttr.setThickness((FontSelectView.this.seekBar.getProgress() / 10) + FontSelectView.this.yAdd);
            }
            if (FontSelectView.this.fontAttr.getType_pen_id() == 2) {
                FontSelectView.this.fontAttr.setColor(Color.argb(125, Color.red(FontSelectView.this.fontAttr.getColor()), Color.green(FontSelectView.this.fontAttr.getColor()), Color.blue(FontSelectView.this.fontAttr.getColor())));
                return;
            }
            FontSelectView.this.fontAttr.setColor(Color.rgb(Color.red(FontSelectView.this.fontAttr.getColor()), Color.green(FontSelectView.this.fontAttr.getColor()), Color.blue(FontSelectView.this.fontAttr.getColor())));
        }
    }

    /* JADX INFO: renamed from: com.mohen.edu.main.note.FontSelectView$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$mohen$edu$main$note$FontSelectView$TYPE;

        static {
            int[] iArr = new int[TYPE.values().length];
            $SwitchMap$com$mohen$edu$main$note$FontSelectView$TYPE = iArr;
            try {
                iArr[TYPE.PEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$mohen$edu$main$note$FontSelectView$TYPE[TYPE.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public FontAttr getFontAttr() {
        return this.fontAttr;
    }
}
