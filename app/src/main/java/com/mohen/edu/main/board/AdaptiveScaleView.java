package com.mohen.edu.main.board;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.ebensz.widget.inkEditor.InkContext;
import com.ebensz.widget.svgBrowser.SVGBrowserCommon;
import com.mohen.edu.main.R;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.locus.transfer.InkHelper;
import com.mohen.edu.main.locus.transfer.StrokeToEbenEncoder;
import com.mohen.edu.main.svg.SVGEditorEx;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.view.CloseFingerWirte;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class AdaptiveScaleView extends FrameLayout implements View.OnTouchListener, View.OnClickListener {
    private static final int BOTTOM = 23;
    private static final int CENTER = 25;
    private static final int LEFT = 22;
    private static final int LEFT_BOTTOM = 19;
    private static final int LEFT_TOP = 17;
    private static final int RIGHT = 24;
    private static final int RIGHT_BOTTOM = 20;
    private static final int RIGHT_TOP = 18;
    private static final int TOP = 21;
    public static final String _CHANGE_TO_ERASER = "change_to_eraser";
    public static final String _CHANGE_TO_WRITE = "change_to_write";
    public static final int _MIN_HEIGHT = 100;
    public static final int _MIN_WIDTH = 250;
    private CloseFingerWirte cfwWrite;
    private int dragDirection;
    private boolean editStatus;
    private int initCenterX;
    private int initCenterY;
    private ImageView ivClose;
    private ImageView ivEdit;
    private ImageView ivLeftBottomChange;
    private ImageView ivLeftTopChange;
    private ImageView ivRightBottomChange;
    private ImageView ivRightTopChange;
    protected int lastX;
    protected int lastY;
    private Context mContext;
    private IntentFilter mFilter;
    private LayoutInflater mInflater;
    private InputAnswerListener mListener;
    private WindowManager.LayoutParams mParams;
    private BroadcastReceiver mReceiver;
    private WindowManager mWindowManager;
    private int offset;
    private int oriBottom;
    private int oriLeft;
    private int oriRight;
    private int oriTop;
    protected Paint paint;
    private int position;
    private String practiceId;
    protected int screenHeight;
    protected int screenWidth;
    private SVGEditorEx svgWrite;

    public interface InputAnswerListener {
        void achieveInput(int i);

        void notifyNewSize(int i, int i2, int i3);
    }

    protected void initScreenW_H() {
        this.screenHeight = getResources().getDisplayMetrics().heightPixels - 40;
        this.screenWidth = getResources().getDisplayMetrics().widthPixels;
    }

    public AdaptiveScaleView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.offset = 20;
        this.paint = new Paint();
        this.initCenterX = SubjectiveBoardItem.DEFAULT_WIDTH;
        this.initCenterY = 400;
        this.editStatus = false;
        this.mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.board.AdaptiveScaleView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals("change_to_write")) {
                    if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
                        AdaptiveScaleView.this.cfwWrite.setWiserSolid(false);
                    }
                    InkContext.getInstance().setSw(false);
                } else if (intent.getAction().equals("change_to_eraser")) {
                    if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
                        AdaptiveScaleView.this.cfwWrite.setWiserSolid(true);
                    }
                    InkContext.getInstance().setSw(true);
                }
            }
        };
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public AdaptiveScaleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.offset = 20;
        this.paint = new Paint();
        this.initCenterX = SubjectiveBoardItem.DEFAULT_WIDTH;
        this.initCenterY = 400;
        this.editStatus = false;
        this.mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.board.AdaptiveScaleView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals("change_to_write")) {
                    if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
                        AdaptiveScaleView.this.cfwWrite.setWiserSolid(false);
                    }
                    InkContext.getInstance().setSw(false);
                } else if (intent.getAction().equals("change_to_eraser")) {
                    if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
                        AdaptiveScaleView.this.cfwWrite.setWiserSolid(true);
                    }
                    InkContext.getInstance().setSw(true);
                }
            }
        };
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public AdaptiveScaleView(Context context) {
        super(context);
        this.offset = 20;
        this.paint = new Paint();
        this.initCenterX = SubjectiveBoardItem.DEFAULT_WIDTH;
        this.initCenterY = 400;
        this.editStatus = false;
        this.mReceiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.board.AdaptiveScaleView.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context2, Intent intent) {
                if (intent.getAction().equals("change_to_write")) {
                    if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
                        AdaptiveScaleView.this.cfwWrite.setWiserSolid(false);
                    }
                    InkContext.getInstance().setSw(false);
                } else if (intent.getAction().equals("change_to_eraser")) {
                    if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
                        AdaptiveScaleView.this.cfwWrite.setWiserSolid(true);
                    }
                    InkContext.getInstance().setSw(true);
                }
            }
        };
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public void setInfo(WindowManager windowManager, WindowManager.LayoutParams layoutParams, int i, String str) {
        this.mWindowManager = windowManager;
        this.mParams = layoutParams;
        this.position = i;
        this.practiceId = str;
        if (!checkFileExist(ContentParser.getAnswerCardItemLocusName(i, str)) || isFileZero(ContentParser.getAnswerCardItemLocusName(i, str))) {
            return;
        }
        SVGBrowserCommon sVGBrowserCommon = (SVGBrowserCommon) this.svgWrite.getSVGBrowser();
        try {
            sVGBrowserCommon.parse(FileUtil.getBytesFromFile(ContentParser.getAnswerCardItemLocusName(i, str)));
        } catch (Exception e) {
            e.printStackTrace();
        }
        sVGBrowserCommon.updateBitmap();
    }

    private void init(Context context) {
        this.mContext = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.mInflater = layoutInflaterFrom;
        initView(layoutInflaterFrom.inflate(R.layout.answer_card_subjective_layout, this));
    }

    private void initView(View view) {
        this.ivClose = (ImageView) view.findViewById(R.id.ivClose);
        this.ivEdit = (ImageView) view.findViewById(R.id.ivEdit);
        this.ivClose.setOnClickListener(this);
        this.ivEdit.setOnClickListener(this);
        this.cfwWrite = (CloseFingerWirte) view.findViewById(R.id.cfwPractice);
        this.svgWrite = (SVGEditorEx) view.findViewById(R.id.nv_workspace);
        this.ivLeftTopChange = (ImageView) view.findViewById(R.id.ivLeftTopChange);
        this.ivLeftBottomChange = (ImageView) view.findViewById(R.id.ivLeftBottomChange);
        this.ivRightTopChange = (ImageView) view.findViewById(R.id.ivRightTopChange);
        this.ivRightBottomChange = (ImageView) view.findViewById(R.id.ivRightBottomChange);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivLeftTopChange.setImageResource(R.drawable.rect_left_top);
            this.ivLeftBottomChange.setImageResource(R.drawable.rect_left_down);
            this.ivRightTopChange.setImageResource(R.drawable.rect_right_top);
            this.ivRightBottomChange.setImageResource(R.drawable.rect_right_down);
            this.ivClose.setImageResource(R.drawable.subjective_close);
            this.ivEdit.setImageResource(R.drawable.subjective_edit_nor);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.ivLeftTopChange.setImageResource(R.drawable.rect_left_top_eyes);
            this.ivLeftBottomChange.setImageResource(R.drawable.rect_left_down_eyes);
            this.ivRightTopChange.setImageResource(R.drawable.rect_right_top_eyes);
            this.ivRightBottomChange.setImageResource(R.drawable.rect_right_down_eyes);
            this.ivClose.setImageResource(R.drawable.subjective_close_eyes);
            this.ivEdit.setImageResource(R.drawable.subjective_edit_nor_eyes);
        }
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction("change_to_write");
        this.mFilter.addAction("change_to_eraser");
        this.mContext.registerReceiver(this.mReceiver, this.mFilter);
    }

    public void setInputAnswerListener(InputAnswerListener inputAnswerListener) {
        this.mListener = inputAnswerListener;
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (!this.editStatus) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.oriLeft = view.getLeft();
            this.oriRight = view.getRight();
            this.oriTop = view.getTop();
            this.oriBottom = view.getBottom();
            this.lastY = (int) motionEvent.getRawY();
            this.lastX = (int) motionEvent.getRawX();
            this.dragDirection = getDirection(view, (int) motionEvent.getX(), (int) motionEvent.getY());
        }
        delDrag(view, motionEvent, action);
        invalidate();
        return false;
    }

    protected void delDrag(View view, MotionEvent motionEvent, int i) {
        if (i == 1) {
            this.dragDirection = 0;
            return;
        }
        if (i != 2) {
            return;
        }
        int rawX = ((int) motionEvent.getRawX()) - this.lastX;
        int rawY = ((int) motionEvent.getRawY()) - this.lastY;
        int i2 = this.dragDirection;
        if (i2 == 25) {
            center(view, motionEvent, rawX, rawY);
        } else {
            switch (i2) {
                case 17:
                    leftTop(motionEvent);
                    break;
                case 18:
                    rightTop(motionEvent);
                    break;
                case 19:
                    leftBottom(motionEvent);
                    break;
                case 20:
                    rightBottom(motionEvent);
                    break;
            }
        }
        if (this.dragDirection != 25) {
            view.layout(this.oriLeft, this.oriTop, this.oriRight, this.oriBottom);
        }
        this.lastX = (int) motionEvent.getRawX();
        this.lastY = (int) motionEvent.getRawY();
    }

    private void center(View view, MotionEvent motionEvent, int i, int i2) {
        this.mParams.x = ((int) motionEvent.getRawX()) - this.initCenterX;
        this.mParams.y = ((int) motionEvent.getRawY()) - this.initCenterY;
        this.mWindowManager.updateViewLayout(this, this.mParams);
    }

    private void top(View view, int i) {
        int i2 = this.oriTop + i;
        this.oriTop = i2;
        int i3 = this.offset;
        if (i2 < (-i3)) {
            this.oriTop = -i3;
        }
        int i4 = this.oriBottom;
        if ((i4 - this.oriTop) - (i3 * 2) < 200) {
            this.oriTop = (i4 - (i3 * 2)) - 200;
        }
    }

    private void bottom(View view, int i) {
        int i2 = this.oriBottom + i;
        this.oriBottom = i2;
        int i3 = this.screenHeight;
        int i4 = this.offset;
        if (i2 > i3 + i4) {
            this.oriBottom = i3 + i4;
        }
        int i5 = this.oriBottom;
        int i6 = this.oriTop;
        if ((i5 - i6) - (i4 * 2) < 200) {
            this.oriBottom = i6 + 200 + (i4 * 2);
        }
    }

    private void right(View view, int i) {
        int i2 = this.oriRight + i;
        this.oriRight = i2;
        int i3 = this.screenWidth;
        int i4 = this.offset;
        if (i2 > i3 + i4) {
            this.oriRight = i3 + i4;
        }
        int i5 = this.oriRight;
        int i6 = this.oriLeft;
        if ((i5 - i6) - (i4 * 2) < 200) {
            this.oriRight = i6 + (i4 * 2) + 200;
        }
    }

    private void left(View view, MotionEvent motionEvent, int i) {
        int i2 = this.oriLeft + i;
        this.oriLeft = i2;
        int i3 = this.offset;
        if (i2 < (-i3)) {
            this.oriLeft = -i3;
        }
        int i4 = this.oriRight;
        if ((i4 - this.oriLeft) - (i3 * 2) < 200) {
            this.oriLeft = (i4 - (i3 * 2)) - 200;
        }
    }

    private void leftTop(MotionEvent motionEvent) {
        int rawX = ((this.mParams.x + this.initCenterX) + (this.mParams.width / 2)) - ((int) motionEvent.getRawX());
        int rawY = ((this.mParams.y + this.initCenterY) + (this.mParams.height / 2)) - ((int) motionEvent.getRawY());
        if (rawX < 250) {
            rawX = 250;
        }
        if (rawY < 100) {
            rawY = 100;
        }
        this.mParams.x -= (rawX - this.mParams.width) / 2;
        this.mParams.y -= (rawY - this.mParams.height) / 2;
        this.mParams.width = rawX;
        this.mParams.height = rawY;
        this.mWindowManager.updateViewLayout(this, this.mParams);
        InputAnswerListener inputAnswerListener = this.mListener;
        if (inputAnswerListener != null) {
            inputAnswerListener.notifyNewSize(this.position, rawX, rawY);
        }
    }

    private void rightTop(MotionEvent motionEvent) {
        int rawX = ((int) motionEvent.getRawX()) - ((this.mParams.x + this.initCenterX) - (this.mParams.width / 2));
        int rawY = ((this.mParams.y + this.initCenterY) + (this.mParams.height / 2)) - ((int) motionEvent.getRawY());
        if (rawX < 250) {
            rawX = 250;
        }
        if (rawY < 100) {
            rawY = 100;
        }
        this.mParams.x += (rawX - this.mParams.width) / 2;
        this.mParams.y -= (rawY - this.mParams.height) / 2;
        this.mParams.width = rawX;
        this.mParams.height = rawY;
        this.mWindowManager.updateViewLayout(this, this.mParams);
        InputAnswerListener inputAnswerListener = this.mListener;
        if (inputAnswerListener != null) {
            inputAnswerListener.notifyNewSize(this.position, rawX, rawY);
        }
    }

    private void leftBottom(MotionEvent motionEvent) {
        int rawX = ((this.mParams.x + this.initCenterX) + (this.mParams.width / 2)) - ((int) motionEvent.getRawX());
        int rawY = ((int) motionEvent.getRawY()) - ((this.mParams.y + this.initCenterY) - (this.mParams.height / 2));
        if (rawX < 250) {
            rawX = 250;
        }
        if (rawY < 100) {
            rawY = 100;
        }
        this.mParams.x -= (rawX - this.mParams.width) / 2;
        this.mParams.y += (rawY - this.mParams.height) / 2;
        this.mParams.width = rawX;
        this.mParams.height = rawY;
        this.mWindowManager.updateViewLayout(this, this.mParams);
        InputAnswerListener inputAnswerListener = this.mListener;
        if (inputAnswerListener != null) {
            inputAnswerListener.notifyNewSize(this.position, rawX, rawY);
        }
    }

    private void rightBottom(MotionEvent motionEvent) {
        int rawX = ((int) motionEvent.getRawX()) - ((this.mParams.x + this.initCenterX) - (this.mParams.width / 2));
        int rawY = ((int) motionEvent.getRawY()) - ((this.mParams.y + this.initCenterY) - (this.mParams.height / 2));
        if (rawX < 250) {
            rawX = 250;
        }
        if (rawY < 100) {
            rawY = 100;
        }
        this.mParams.x += (rawX - this.mParams.width) / 2;
        this.mParams.y += (rawY - this.mParams.height) / 2;
        this.mParams.width = rawX;
        this.mParams.height = rawY;
        this.mWindowManager.updateViewLayout(this, this.mParams);
        InputAnswerListener inputAnswerListener = this.mListener;
        if (inputAnswerListener != null) {
            inputAnswerListener.notifyNewSize(this.position, rawX, rawY);
        }
    }

    protected int getDirection(View view, int i, int i2) {
        int left = view.getLeft();
        int right = view.getRight();
        int bottom = view.getBottom();
        int top = view.getTop();
        if (i < 40 && i2 < 40) {
            return 17;
        }
        if (i2 < 40 && (right - left) - i < 40) {
            return 18;
        }
        if (i < 40 && (bottom - top) - i2 < 40) {
            return 19;
        }
        int i3 = (right - left) - i;
        if (i3 < 40 && (bottom - top) - i2 < 40) {
            return 20;
        }
        if (i < 40) {
            return 22;
        }
        if (i2 < 40) {
            return 21;
        }
        if (i3 < 40) {
            return 24;
        }
        return (bottom - top) - i2 < 40 ? 23 : 25;
    }

    public int getCutWidth() {
        return getWidth() - (this.offset * 2);
    }

    public int getCutHeight() {
        return getHeight() - (this.offset * 2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.ivEdit) {
            boolean z = !this.editStatus;
            this.editStatus = z;
            controlExpandSign(z);
        } else if (view.getId() == R.id.ivClose) {
            saveAnswerItemLocus(this.position);
            saveAnswerItemThrumb(this.position);
            this.mListener.achieveInput(this.position);
            try {
                this.mContext.unregisterReceiver(this.mReceiver);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    private void saveAnswerItemLocus(int i) {
        byte[] bArrSerialize;
        SVGBrowserCommon sVGBrowserCommon = (SVGBrowserCommon) this.svgWrite.getSVGBrowser();
        if (sVGBrowserCommon.isDocumentEmpty()) {
            File file = new File(ContentParser.getAnswerCardItemLocusName(i, this.practiceId));
            if (file.exists()) {
                file.delete();
                return;
            }
            return;
        }
        if (DevicesModel.getDeviceStyle() == 1) {
            bArrSerialize = new StrokeToEbenEncoder().EncodeStrokesWithinRectangle(InkHelper.decode(sVGBrowserCommon.serialize()), 0.0d, 0.0d, 1920.0d, 1280.0d);
        } else {
            bArrSerialize = sVGBrowserCommon.serialize();
        }
        FileUtil.saveByteToFile(bArrSerialize, ContentParser.getAnswerCardItemLocusName(i, this.practiceId));
    }

    private void saveAnswerItemThrumb(int i) {
        SVGBrowserCommon sVGBrowserCommon = (SVGBrowserCommon) this.svgWrite.getSVGBrowser();
        if (sVGBrowserCommon.isDocumentEmpty()) {
            File file = new File(ContentParser.getAnswerCardItemThrumbName(i, this.practiceId));
            if (file.exists()) {
                file.delete();
                return;
            }
            return;
        }
        FileUtil.saveByteToFile(sVGBrowserCommon.getThumbnail(270, 200), ContentParser.getAnswerCardItemThrumbName(i, this.practiceId));
    }

    private void controlExpandSign(boolean z) {
        if (z) {
            this.ivLeftTopChange.setVisibility(0);
            this.ivLeftBottomChange.setVisibility(0);
            this.ivRightTopChange.setVisibility(0);
            this.ivRightBottomChange.setVisibility(0);
            if (ProtectedEyesUtils.getUIMode() == 0) {
                this.ivEdit.setImageResource(R.drawable.subjective_edit_sel);
                return;
            } else {
                if (ProtectedEyesUtils.getUIMode() == 1) {
                    this.ivEdit.setImageResource(R.drawable.subjective_edit_sel_eyes);
                    return;
                }
                return;
            }
        }
        this.ivLeftTopChange.setVisibility(8);
        this.ivLeftBottomChange.setVisibility(8);
        this.ivRightTopChange.setVisibility(8);
        this.ivRightBottomChange.setVisibility(8);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivEdit.setImageResource(R.drawable.subjective_edit_nor);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.ivEdit.setImageResource(R.drawable.subjective_edit_nor_eyes);
        }
    }

    private boolean checkFileExist(String str) {
        return new File(str).exists();
    }

    private boolean isFileZero(String str) {
        long jAvailable;
        try {
            jAvailable = new FileInputStream(new File(str)).available();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            jAvailable = 0;
        } catch (IOException e2) {
            e2.printStackTrace();
            jAvailable = 0;
        }
        return jAvailable == 0;
    }
}
