package com.mohen.edu.main.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.core.AnswerInputAuth;
import com.mohen.edu.main.util.ToastUtils;
import com.mohen.edu.main.util.ViewUtil;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;

/* JADX INFO: loaded from: classes2.dex */
public class WriteInputView extends FrameLayout implements View.OnTouchListener, View.OnClickListener, RadioGroup.OnCheckedChangeListener {
    private static final int BOTTOM = 23;
    private static final int CENTER = 25;
    private static final int LEFT = 22;
    private static final int LEFT_BOTTOM = 19;
    private static final int LEFT_TOP = 17;
    private static final int RIGHT = 24;
    private static final int RIGHT_BOTTOM = 20;
    private static final int RIGHT_TOP = 18;
    private static final int TOP = 21;
    private CloseFingerWirte cfwPractice;
    protected int curHeight;
    protected int curWidth;
    private int dragDirection;
    private boolean editStatus;
    protected int initCenterX;
    protected int initCenterY;
    private ImageView ivClose;
    private ImageView ivEdit;
    private ImageView ivLeftBottomChange;
    private ImageView ivLeftTopChange;
    private ImageView ivRightBottomChange;
    private ImageView ivRightTopChange;
    protected int lastX;
    protected int lastY;
    protected Context mContext;
    protected LayoutInflater mInflater;
    protected int maxHeight;
    protected int maxWidth;
    protected int minHeight;
    protected int minWidth;
    private int oriBottom;
    private int oriLeft;
    private int oriRight;
    private int oriTop;
    private RadioButton rbEraser;
    private RadioButton rbPen;
    private RadioGroup rgWrite;
    private RelativeLayout rlSubjectiveAll;
    private RelativeLayout rlSubjectiveToolArea;
    private RelativeLayout rlSubjectiveWriteArea;
    protected int screenHeight;
    protected int screenWidth;
    private InkView surface;

    public void open(int i) {
    }

    protected void initScreenW_H() {
        this.screenHeight = getResources().getDisplayMetrics().heightPixels;
        int i = getResources().getDisplayMetrics().widthPixels;
        this.screenWidth = i;
        this.initCenterX = i / 2;
        this.initCenterY = this.screenHeight / 2;
    }

    public WriteInputView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.curWidth = 0;
        this.curHeight = 0;
        this.minWidth = 0;
        this.minHeight = 0;
        this.maxWidth = 0;
        this.maxHeight = 0;
        this.editStatus = false;
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public WriteInputView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.curWidth = 0;
        this.curHeight = 0;
        this.minWidth = 0;
        this.minHeight = 0;
        this.maxWidth = 0;
        this.maxHeight = 0;
        this.editStatus = false;
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public WriteInputView(Context context) {
        super(context);
        this.curWidth = 0;
        this.curHeight = 0;
        this.minWidth = 0;
        this.minHeight = 0;
        this.maxWidth = 0;
        this.maxHeight = 0;
        this.editStatus = false;
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    @Override // android.view.View
    protected void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        InkView.setMode(InkInputMode.INKING);
        this.rbPen.setChecked(true);
    }

    private void init(Context context) {
        this.mContext = context;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        this.mInflater = layoutInflaterFrom;
        initView(layoutInflaterFrom.inflate(R.layout.write_input_layout, this));
        this.minWidth = getResources().getDisplayMetrics().widthPixels / 2;
        this.minHeight = getResources().getDisplayMetrics().heightPixels / 2;
        this.maxWidth = getResources().getDisplayMetrics().widthPixels;
        this.maxHeight = getResources().getDisplayMetrics().heightPixels;
    }

    private void initView(View view) {
        this.ivLeftTopChange = (ImageView) view.findViewById(R.id.ivLeftTopChange);
        this.ivLeftBottomChange = (ImageView) view.findViewById(R.id.ivLeftBottomChange);
        this.ivRightTopChange = (ImageView) view.findViewById(R.id.ivRightTopChange);
        this.ivRightBottomChange = (ImageView) view.findViewById(R.id.ivRightBottomChange);
        this.rlSubjectiveAll = (RelativeLayout) view.findViewById(R.id.rlSubjectiveAll);
        this.rlSubjectiveToolArea = (RelativeLayout) view.findViewById(R.id.rlSubjectiveToolArea);
        this.ivClose = (ImageView) view.findViewById(R.id.ivClose);
        this.ivEdit = (ImageView) view.findViewById(R.id.ivEdit);
        this.rgWrite = (RadioGroup) view.findViewById(R.id.rgWrite);
        this.rbEraser = (RadioButton) view.findViewById(R.id.rbEraser);
        this.rbPen = (RadioButton) view.findViewById(R.id.rbPen);
        this.rbEraser.setBackgroundResource(R.drawable.answer_rect_eraser);
        this.rbPen.setBackgroundResource(R.drawable.answer_rect_pen);
        this.rlSubjectiveWriteArea = (RelativeLayout) view.findViewById(R.id.rlSubjectiveWriteArea);
        this.cfwPractice = (CloseFingerWirte) view.findViewById(R.id.cfwPractice);
        InkView inkView = (InkView) view.findViewById(R.id.surface);
        this.surface = inkView;
        inkView.setUserId(((BaseActivity) this.mContext).getMyInfo().getUserId());
        this.surface.setAllowEdit(true);
        this.surface.setStrokeColor(-16777216);
        InkView.setMode(InkInputMode.INKING);
        this.surface.setOnDrawListener(new InkView.OnDrawListener() { // from class: com.mohen.edu.main.view.WriteInputView.1
            @Override // com.mohen.ink.InkView.OnDrawListener
            public void down() {
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void move() {
                Log.d("johnson", "surface move");
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void end(boolean z) {
                Log.d("johnson", "surface end +b");
                try {
                    Thread.sleep(50L);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        this.ivClose.setOnClickListener(this);
        this.ivEdit.setOnClickListener(this);
        this.rgWrite.setOnCheckedChangeListener(this);
        this.rbPen.setChecked(true);
    }

    public void showInputView() {
        Log.d("johnson", "param is " + AnswerInputAuth.params);
        AnswerInputAuth.params.width = this.curWidth;
        AnswerInputAuth.params.height = this.curHeight;
        int i = this.curWidth;
        int i2 = this.screenWidth;
        if (i < i2 / 2) {
            this.curWidth = i2 / 2;
            AnswerInputAuth.params.width = this.curWidth;
        }
        int i3 = this.curHeight;
        int i4 = this.screenHeight;
        if (i3 < i4 / 2) {
            this.curHeight = i4 / 2;
            AnswerInputAuth.params.height = this.curHeight;
        }
        AnswerInputAuth.addOrUpdate();
    }

    public void updatePenEraserStatus() {
        if (InkView.getMode() == InkInputMode.INKING) {
            this.rbPen.setChecked(true);
        } else if (InkView.getMode() == InkInputMode.ERASING) {
            this.rbEraser.setChecked(true);
        }
    }

    private void showLocusView() {
        ViewUtil.setViewVisible(this.rlSubjectiveWriteArea, this.rbPen, this.rbEraser, this.ivEdit, this.surface);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.ivEdit) {
            boolean z = !this.editStatus;
            this.editStatus = z;
            controlExpandSign(z);
        } else if (view.getId() == R.id.ivClose) {
            close();
        }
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
        if (i2 < 60) {
            return 21;
        }
        if (i3 < 40) {
            return 24;
        }
        return (bottom - top) - i2 < 40 ? 23 : 25;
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
                case 21:
                    top(view, motionEvent, rawX, rawY);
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
        AnswerInputAuth.params.x = ((int) motionEvent.getRawX()) - this.initCenterX;
        AnswerInputAuth.params.y = ((int) motionEvent.getRawY()) - this.initCenterY;
        AnswerInputAuth.mWindowManager.updateViewLayout(this, AnswerInputAuth.params);
    }

    private void top(View view, MotionEvent motionEvent, int i, int i2) {
        int i3 = AnswerInputAuth.params.x;
        int i4 = AnswerInputAuth.params.y;
        AnswerInputAuth.params.x = i3 + i;
        AnswerInputAuth.params.y = i4 + i2;
        AnswerInputAuth.mWindowManager.updateViewLayout(this, AnswerInputAuth.params);
    }

    private void leftTop(MotionEvent motionEvent) {
        judgeSize(((AnswerInputAuth.params.x + this.initCenterX) + (AnswerInputAuth.params.width / 2)) - ((int) motionEvent.getRawX()), ((AnswerInputAuth.params.y + this.initCenterY) + (AnswerInputAuth.params.height / 2)) - ((int) motionEvent.getRawY()));
        AnswerInputAuth.params.x -= (this.curWidth - AnswerInputAuth.params.width) / 2;
        AnswerInputAuth.params.y -= (this.curHeight - AnswerInputAuth.params.height) / 2;
        AnswerInputAuth.params.width = this.curWidth;
        AnswerInputAuth.params.height = this.curHeight;
        AnswerInputAuth.mWindowManager.updateViewLayout(this, AnswerInputAuth.params);
    }

    private void rightTop(MotionEvent motionEvent) {
        judgeSize(((int) motionEvent.getRawX()) - ((AnswerInputAuth.params.x + this.initCenterX) - (AnswerInputAuth.params.width / 2)), ((AnswerInputAuth.params.y + this.initCenterY) + (AnswerInputAuth.params.height / 2)) - ((int) motionEvent.getRawY()));
        AnswerInputAuth.params.x += (this.curWidth - AnswerInputAuth.params.width) / 2;
        AnswerInputAuth.params.y -= (this.curHeight - AnswerInputAuth.params.height) / 2;
        AnswerInputAuth.params.width = this.curWidth;
        AnswerInputAuth.params.height = this.curHeight;
        AnswerInputAuth.mWindowManager.updateViewLayout(this, AnswerInputAuth.params);
        this.curWidth = AnswerInputAuth.params.width;
        this.curHeight = AnswerInputAuth.params.height;
    }

    private void leftBottom(MotionEvent motionEvent) {
        judgeSize(((AnswerInputAuth.params.x + this.initCenterX) + (AnswerInputAuth.params.width / 2)) - ((int) motionEvent.getRawX()), ((int) motionEvent.getRawY()) - ((AnswerInputAuth.params.y + this.initCenterY) - (AnswerInputAuth.params.height / 2)));
        AnswerInputAuth.params.x -= (this.curWidth - AnswerInputAuth.params.width) / 2;
        AnswerInputAuth.params.y += (this.curHeight - AnswerInputAuth.params.height) / 2;
        AnswerInputAuth.params.width = this.curWidth;
        AnswerInputAuth.params.height = this.curHeight;
        AnswerInputAuth.mWindowManager.updateViewLayout(this, AnswerInputAuth.params);
    }

    private void rightBottom(MotionEvent motionEvent) {
        judgeSize(((int) motionEvent.getRawX()) - ((AnswerInputAuth.params.x + this.initCenterX) - (AnswerInputAuth.params.width / 2)), ((int) motionEvent.getRawY()) - ((AnswerInputAuth.params.y + this.initCenterY) - (AnswerInputAuth.params.height / 2)));
        AnswerInputAuth.params.x += (this.curWidth - AnswerInputAuth.params.width) / 2;
        AnswerInputAuth.params.y += (this.curHeight - AnswerInputAuth.params.height) / 2;
        AnswerInputAuth.params.width = this.curWidth;
        AnswerInputAuth.params.height = this.curHeight;
        AnswerInputAuth.mWindowManager.updateViewLayout(this, AnswerInputAuth.params);
    }

    private void judgeSize(int i, int i2) {
        if (i < this.minWidth) {
            ToastUtils.showSingleToast(this.mContext, "输入框宽度不能调整到更小");
            this.curWidth = this.minWidth;
        } else {
            int i3 = this.maxWidth;
            if (i > i3) {
                this.curWidth = i3;
            } else {
                this.curWidth = i;
            }
        }
        if (i2 < this.minHeight) {
            ToastUtils.showSingleToast(this.mContext, "输入框高度不能调整到更小");
            this.curHeight = this.minHeight;
            return;
        }
        int i4 = this.maxHeight;
        if (i2 > i4) {
            this.curHeight = i4;
        } else {
            this.curHeight = i2;
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup radioGroup, int i) {
        if (i == R.id.rbPen) {
            InkView.setMode(InkInputMode.INKING);
        } else if (i == R.id.rbEraser) {
            InkView.setMode(InkInputMode.ERASING);
        }
    }

    private void controlExpandSign(boolean z) {
        if (z) {
            this.ivLeftTopChange.setVisibility(0);
            this.ivLeftBottomChange.setVisibility(0);
            this.ivRightTopChange.setVisibility(0);
            this.ivRightBottomChange.setVisibility(0);
            return;
        }
        this.ivLeftTopChange.setVisibility(8);
        this.ivLeftBottomChange.setVisibility(8);
        this.ivRightTopChange.setVisibility(8);
        this.ivRightBottomChange.setVisibility(8);
    }

    public void enableInput() {
        InkView inkView = this.surface;
        if (inkView != null) {
            inkView.setAllowEdit(true);
        }
    }

    public void disableInput() {
        InkView inkView = this.surface;
        if (inkView != null) {
            inkView.setAllowEdit(false);
        }
    }

    public void close() {
        this.editStatus = false;
        controlExpandSign(false);
        AnswerInputAuth.remove();
    }
}
