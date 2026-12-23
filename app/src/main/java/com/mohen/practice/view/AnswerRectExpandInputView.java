package com.mohen.practice.view;

import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.os.Handler;
import android.os.Message;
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
import android.widget.TextView;
import android.widget.Toast;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.MediaHelper;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.common.AnswerRectClickAuth;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.recorder.MP3Recorder;
import com.mohen.practice.utils.PracticePenUtils;
import com.mohen.practice.utils.SubjectiveAnswerFileUtil;
import com.mohen.practice.utils.ToastUtils;
import com.mohen.practice.utils.ViewUtil;
import java.io.File;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerRectExpandInputView extends FrameLayout implements View.OnTouchListener, View.OnClickListener, RadioGroup.OnCheckedChangeListener {
    private static final int BOTTOM = 23;
    private static final int CENTER = 25;
    private static final int LEFT = 22;
    private static final int LEFT_BOTTOM = 19;
    private static final int LEFT_TOP = 17;
    public static final int MAX_RECORD_TIME = 20;
    public static final int MIN_RECORD_TIME = 1000;
    public static final int MSG_RECORD_COUNT = 3;
    public static final int MSG_RECORD_END = 4;
    public static final int MSG_RECORD_START = 2;
    public static final int MSG_RECORD_TOO_SHORT = 5;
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
    private ImageView ivPlayOperate;
    private ImageView ivRecordHint;
    private ImageView ivRecordOperate;
    private ImageView ivRecordReset;
    private ImageView ivRecordSign;
    private ImageView ivRecordStatic;
    private ImageView ivRightBottomChange;
    private ImageView ivRightTopChange;
    protected int lastX;
    protected int lastY;
    private AnimationDrawable mAnimation;
    protected Context mContext;
    private Handler mHandler;
    protected LayoutInflater mInflater;
    private PracticeMainActivity mInstance;
    protected MediaHelper mMediaHelper;
    protected MP3Recorder mRecorder;
    private PrintTiRectUnit mRectUnit;
    protected int maxHeight;
    protected int maxWidth;
    protected int minHeight;
    protected int minWidth;
    private int oriBottom;
    private int oriLeft;
    private int oriRight;
    private int oriTop;
    private String practiceInfo;
    private int practiceStatus;
    private RadioButton rbEraser;
    private RadioButton rbPen;
    private long recordEndTime;
    private long recordStartTime;
    private int recordTime;
    private RadioGroup rgWrite;
    private RelativeLayout rlRecordArea;
    private RelativeLayout rlRecordHint;
    private RelativeLayout rlSubjectiveAll;
    private RelativeLayout rlSubjectiveToolArea;
    private RelativeLayout rlSubjectiveWriteArea;
    private int scaleWidth;
    protected int screenHeight;
    protected int screenWidth;
    private InkView surface;
    private TextView tvRecordHintText;
    private String uid;

    public void open(int type) {
    }

    public void setCorrectLocus(byte[] buffer) {
    }

    public void setInfo(int tiId, PrintTiRectUnit mRectUnit, int practiceStatus, String practiceInfo) {
    }

    static /* synthetic */ int access$308(AnswerRectExpandInputView answerRectExpandInputView) {
        int i = answerRectExpandInputView.recordTime;
        answerRectExpandInputView.recordTime = i + 1;
        return i;
    }

    protected void initScreenW_H() {
        this.screenHeight = getResources().getDisplayMetrics().heightPixels;
        int i = getResources().getDisplayMetrics().widthPixels;
        this.screenWidth = i;
        this.initCenterX = i / 2;
        this.initCenterY = this.screenHeight / 2;
    }

    public AnswerRectExpandInputView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this.curWidth = 0;
        this.curHeight = 0;
        this.minWidth = 0;
        this.minHeight = 0;
        this.maxWidth = 0;
        this.maxHeight = 0;
        this.editStatus = false;
        this.practiceStatus = 0;
        this.scaleWidth = 0;
        this.recordStartTime = 0L;
        this.recordEndTime = 0L;
        this.recordTime = 0;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectExpandInputView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 2) {
                    AnswerRectExpandInputView.this.mHandler.sendEmptyMessageDelayed(3, 1000L);
                    AnswerRectExpandInputView.this.rlRecordHint.setVisibility(0);
                    AnswerRectExpandInputView.this.tvRecordHintText.setText(AnswerRectExpandInputView.this.mContext.getString(R.string.record_hint_text_second, "20"));
                    return;
                }
                if (msg.what == 3) {
                    AnswerRectExpandInputView.access$308(AnswerRectExpandInputView.this);
                    if (AnswerRectExpandInputView.this.recordTime % 2 == 0) {
                        AnswerRectExpandInputView.this.ivRecordHint.setVisibility(0);
                    } else {
                        AnswerRectExpandInputView.this.ivRecordHint.setVisibility(8);
                    }
                    AnswerRectExpandInputView.this.tvRecordHintText.setText(AnswerRectExpandInputView.this.mContext.getString(R.string.record_hint_text_second, (20 - AnswerRectExpandInputView.this.recordTime) + ""));
                    if (AnswerRectExpandInputView.this.recordTime == 20) {
                        AnswerRectExpandInputView.this.stopRecord();
                        AnswerRectExpandInputView.this.rlRecordHint.setVisibility(8);
                        return;
                    } else {
                        sendEmptyMessageDelayed(3, 1000L);
                        return;
                    }
                }
                if (msg.what == 4) {
                    AnswerRectExpandInputView.this.rlRecordHint.setVisibility(8);
                } else if (msg.what == 5) {
                    Toast.makeText(AnswerRectExpandInputView.this.mContext, "录音时间太短了", 0).show();
                }
            }
        };
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public AnswerRectExpandInputView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.curWidth = 0;
        this.curHeight = 0;
        this.minWidth = 0;
        this.minHeight = 0;
        this.maxWidth = 0;
        this.maxHeight = 0;
        this.editStatus = false;
        this.practiceStatus = 0;
        this.scaleWidth = 0;
        this.recordStartTime = 0L;
        this.recordEndTime = 0L;
        this.recordTime = 0;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectExpandInputView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 2) {
                    AnswerRectExpandInputView.this.mHandler.sendEmptyMessageDelayed(3, 1000L);
                    AnswerRectExpandInputView.this.rlRecordHint.setVisibility(0);
                    AnswerRectExpandInputView.this.tvRecordHintText.setText(AnswerRectExpandInputView.this.mContext.getString(R.string.record_hint_text_second, "20"));
                    return;
                }
                if (msg.what == 3) {
                    AnswerRectExpandInputView.access$308(AnswerRectExpandInputView.this);
                    if (AnswerRectExpandInputView.this.recordTime % 2 == 0) {
                        AnswerRectExpandInputView.this.ivRecordHint.setVisibility(0);
                    } else {
                        AnswerRectExpandInputView.this.ivRecordHint.setVisibility(8);
                    }
                    AnswerRectExpandInputView.this.tvRecordHintText.setText(AnswerRectExpandInputView.this.mContext.getString(R.string.record_hint_text_second, (20 - AnswerRectExpandInputView.this.recordTime) + ""));
                    if (AnswerRectExpandInputView.this.recordTime == 20) {
                        AnswerRectExpandInputView.this.stopRecord();
                        AnswerRectExpandInputView.this.rlRecordHint.setVisibility(8);
                        return;
                    } else {
                        sendEmptyMessageDelayed(3, 1000L);
                        return;
                    }
                }
                if (msg.what == 4) {
                    AnswerRectExpandInputView.this.rlRecordHint.setVisibility(8);
                } else if (msg.what == 5) {
                    Toast.makeText(AnswerRectExpandInputView.this.mContext, "录音时间太短了", 0).show();
                }
            }
        };
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public AnswerRectExpandInputView(Context context) {
        super(context);
        this.curWidth = 0;
        this.curHeight = 0;
        this.minWidth = 0;
        this.minHeight = 0;
        this.maxWidth = 0;
        this.maxHeight = 0;
        this.editStatus = false;
        this.practiceStatus = 0;
        this.scaleWidth = 0;
        this.recordStartTime = 0L;
        this.recordEndTime = 0L;
        this.recordTime = 0;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectExpandInputView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 2) {
                    AnswerRectExpandInputView.this.mHandler.sendEmptyMessageDelayed(3, 1000L);
                    AnswerRectExpandInputView.this.rlRecordHint.setVisibility(0);
                    AnswerRectExpandInputView.this.tvRecordHintText.setText(AnswerRectExpandInputView.this.mContext.getString(R.string.record_hint_text_second, "20"));
                    return;
                }
                if (msg.what == 3) {
                    AnswerRectExpandInputView.access$308(AnswerRectExpandInputView.this);
                    if (AnswerRectExpandInputView.this.recordTime % 2 == 0) {
                        AnswerRectExpandInputView.this.ivRecordHint.setVisibility(0);
                    } else {
                        AnswerRectExpandInputView.this.ivRecordHint.setVisibility(8);
                    }
                    AnswerRectExpandInputView.this.tvRecordHintText.setText(AnswerRectExpandInputView.this.mContext.getString(R.string.record_hint_text_second, (20 - AnswerRectExpandInputView.this.recordTime) + ""));
                    if (AnswerRectExpandInputView.this.recordTime == 20) {
                        AnswerRectExpandInputView.this.stopRecord();
                        AnswerRectExpandInputView.this.rlRecordHint.setVisibility(8);
                        return;
                    } else {
                        sendEmptyMessageDelayed(3, 1000L);
                        return;
                    }
                }
                if (msg.what == 4) {
                    AnswerRectExpandInputView.this.rlRecordHint.setVisibility(8);
                } else if (msg.what == 5) {
                    Toast.makeText(AnswerRectExpandInputView.this.mContext, "录音时间太短了", 0).show();
                }
            }
        };
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    @Override // android.view.View
    protected void onSizeChanged(int w, int h, int oldw, int oldh) {
        super.onSizeChanged(w, h, oldw, oldh);
        InkView.setMode(InkInputMode.INKING);
        this.rbPen.setChecked(true);
    }

    private void init(Context mContext) {
        this.mContext = mContext;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mContext);
        this.mInflater = layoutInflaterFrom;
        initView(layoutInflaterFrom.inflate(R.layout.answer_expand_input_layout, this));
        this.uid = MyApplication.getUserId();
        this.mMediaHelper = MediaHelper.getInstance();
    }

    private void initView(View root) {
        this.ivLeftTopChange = (ImageView) root.findViewById(R.id.ivLeftTopChange);
        this.ivLeftBottomChange = (ImageView) root.findViewById(R.id.ivLeftBottomChange);
        this.ivRightTopChange = (ImageView) root.findViewById(R.id.ivRightTopChange);
        this.ivRightBottomChange = (ImageView) root.findViewById(R.id.ivRightBottomChange);
        this.rlSubjectiveAll = (RelativeLayout) root.findViewById(R.id.rlSubjectiveAll);
        this.rlSubjectiveToolArea = (RelativeLayout) root.findViewById(R.id.rlSubjectiveToolArea);
        this.ivClose = (ImageView) root.findViewById(R.id.ivClose);
        this.ivEdit = (ImageView) root.findViewById(R.id.ivEdit);
        this.rgWrite = (RadioGroup) root.findViewById(R.id.rgWrite);
        this.rbEraser = (RadioButton) root.findViewById(R.id.rbEraser);
        this.rbPen = (RadioButton) root.findViewById(R.id.rbPen);
        this.rlSubjectiveWriteArea = (RelativeLayout) root.findViewById(R.id.rlSubjectiveWriteArea);
        this.cfwPractice = (CloseFingerWirte) root.findViewById(R.id.cfwPractice);
        InkView inkView = (InkView) root.findViewById(R.id.surface);
        this.surface = inkView;
        inkView.setUserId(MyApplication.getUserId());
        PracticePenUtils.setPenStrokeSize(this.surface);
        this.surface.setAllowEdit(true);
        this.surface.setStrokeColor(-16777216);
        if (MyApplication.getDeviceStyle() == 7) {
            this.surface.setStrokeWidth(4.0f);
        } else if (MyApplication.getDeviceStyle() == 47 || MyApplication.getDeviceStyle() == 32) {
            this.surface.setStrokeWidth(20.0f);
        }
        InkView.setMode(InkInputMode.INKING);
        this.surface.setOnDrawListener(new InkView.OnDrawListener() { // from class: com.mohen.practice.view.AnswerRectExpandInputView.2
            @Override // com.mohen.ink.InkView.OnDrawListener
            public void down() {
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void move() {
                Log.d("johnson", "surface move");
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void end(boolean b) {
                Log.d("johnson", "surface end +b");
                try {
                    Thread.sleep(50L);
                    if (b || !AnswerRectExpandInputView.this.surface.isEmpty()) {
                        return;
                    }
                    SubjectiveAnswerFileUtil.deleteExpandLocus(AnswerRectExpandInputView.this.uid, AnswerRectExpandInputView.this.mRectUnit, AnswerRectExpandInputView.this.practiceInfo);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        this.rlRecordArea = (RelativeLayout) root.findViewById(R.id.rlRecordArea);
        this.tvRecordHintText = (TextView) root.findViewById(R.id.tvRecordHintText);
        this.ivRecordStatic = (ImageView) root.findViewById(R.id.ivRecordStatic);
        this.ivRecordSign = (ImageView) root.findViewById(R.id.ivRecordSign);
        ImageView imageView = (ImageView) root.findViewById(R.id.ivRecordOperate);
        this.ivRecordOperate = imageView;
        imageView.setOnTouchListener(new RecordTouchListener());
        this.ivPlayOperate = (ImageView) root.findViewById(R.id.ivPlayOperate);
        this.ivRecordReset = (ImageView) root.findViewById(R.id.ivRecordReset);
        this.ivPlayOperate.setOnClickListener(this);
        this.ivRecordReset.setOnClickListener(this);
        this.rlRecordHint = (RelativeLayout) root.findViewById(R.id.rlRecordHint);
        this.ivRecordHint = (ImageView) root.findViewById(R.id.ivRecordHintCircle);
        this.tvRecordHintText = (TextView) root.findViewById(R.id.tvRecordHintText);
        this.ivClose.setOnClickListener(this);
        this.ivEdit.setOnClickListener(this);
        this.rgWrite.setOnCheckedChangeListener(this);
        this.rbPen.setChecked(true);
        if (MyApplication.getUiMode() == 0) {
            this.rbEraser.setBackgroundResource(R.drawable.answer_rect_eraser);
            this.rbPen.setBackgroundResource(R.drawable.answer_rect_pen);
            this.rlSubjectiveToolArea.setBackgroundColor(getResources().getColor(R.color.practice_input_view_title_color));
            this.rlSubjectiveWriteArea.setBackgroundResource(R.drawable.answer_rect_white_background);
            this.ivRecordHint.setImageResource(R.drawable.record_hint_circle);
            this.ivRecordSign.setImageResource(R.drawable.record_sign_anim);
            this.ivRecordStatic.setImageResource(R.drawable.record_sign_default_1);
            this.rlRecordArea.setBackgroundResource(R.drawable.answer_rect_white_background);
            this.ivRecordOperate.setImageResource(R.drawable.record_start);
            this.ivPlayOperate.setImageResource(R.drawable.record_play);
            this.ivRecordReset.setImageResource(R.drawable.record_reset);
            this.ivClose.setImageResource(R.drawable.answer_rect_close);
        } else if (MyApplication.getUiMode() == 1) {
            this.rbEraser.setBackgroundResource(R.drawable.answer_rect_eraser_eyes);
            this.rbPen.setBackgroundResource(R.drawable.answer_rect_pen_eyes);
            this.rlSubjectiveToolArea.setBackgroundColor(getResources().getColor(R.color.practice_input_view_title_color_eyes));
            this.rlSubjectiveWriteArea.setBackgroundResource(R.drawable.answer_rect_white_background_eyes);
            this.ivRecordHint.setImageResource(R.drawable.record_hint_circle);
            this.ivRecordSign.setImageResource(R.drawable.record_sign_anim_eyes);
            this.ivRecordStatic.setImageResource(R.drawable.record_sign_default_1_eyes);
            this.rlRecordArea.setBackgroundResource(R.drawable.answer_rect_white_background_eyes);
            this.ivRecordOperate.setImageResource(R.drawable.record_start_eyes);
            this.ivPlayOperate.setImageResource(R.drawable.record_play_eyes);
            this.ivRecordReset.setImageResource(R.drawable.record_reset_eyes);
            this.ivClose.setImageResource(R.drawable.answer_rect_close_eyes);
        }
        this.mAnimation = (AnimationDrawable) this.ivRecordSign.getDrawable();
        normalRectEdge();
    }

    public void updatePenEraserStatus() {
        if (InkView.getMode() == InkInputMode.INKING) {
            this.rbPen.setChecked(true);
        } else if (InkView.getMode() == InkInputMode.ERASING) {
            this.rbEraser.setChecked(true);
        }
    }

    public void openRecordView(String uid, PrintTiRectUnit mRectUnit, String practiceInfo, PracticeMainActivity mInstance) {
        this.uid = uid;
        this.mRectUnit = mRectUnit;
        this.practiceInfo = practiceInfo;
        this.mInstance = mInstance;
        updatePracticeStatus(PracticeHelper.getPracticeStatus(practiceInfo));
        showRecordView();
        Log.d("johnson", "openRecordView devices is " + MyApplication.getDeviceStyle());
        if (Config.isPad(this.mContext)) {
            if (MyApplication.getDeviceStyle() == 7) {
                AnswerRectClickAuth.params.width = (int) (((double) this.screenWidth) / 2.5d);
                AnswerRectClickAuth.params.height = (int) (((double) this.screenHeight) / 2.2d);
            } else if (MyApplication.getDeviceStyle() == 5 || MyApplication.getDeviceStyle() == 16 || MyApplication.getDeviceStyle() == 17 || MyApplication.getDeviceStyle() == 18 || MyApplication.getDeviceStyle() == 19 || MyApplication.getDeviceStyle() == 21 || MyApplication.getDeviceStyle() == 22 || MyApplication.getDeviceStyle() == 23 || MyApplication.getDeviceStyle() == 26 || MyApplication.getDeviceStyle() == 27 || MyApplication.getDeviceStyle() == 28 || MyApplication.getDeviceStyle() == 29 || MyApplication.getDeviceStyle() == 30) {
                AnswerRectClickAuth.params.width = this.screenWidth / 2;
                AnswerRectClickAuth.params.height = this.screenHeight / 2;
                Log.d("johnson", "open record view set width = " + AnswerRectClickAuth.params.width + ", height = " + AnswerRectClickAuth.params.height);
            } else {
                AnswerRectClickAuth.params.width = this.screenWidth / 3;
                AnswerRectClickAuth.params.height = this.screenHeight / 3;
            }
        } else {
            AnswerRectClickAuth.params.width = this.screenWidth / 2;
            AnswerRectClickAuth.params.height = (int) (((double) this.screenHeight) / 1.5d);
        }
        AnswerRectClickAuth.addOrUpdate();
    }

    private void showRecordView() {
        ViewUtil.setViewGone(this.rlSubjectiveWriteArea, this.rbPen, this.rbEraser, this.ivEdit, this.surface);
        ViewUtil.setViewVisible(this.rlRecordArea, this.ivRecordStatic);
        if (SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, this.mRectUnit, this.practiceInfo) == 3) {
            ViewUtil.setViewVisible(this.ivPlayOperate);
            ViewUtil.setViewGone(this.ivRecordOperate);
        } else {
            ViewUtil.setViewVisible(this.ivRecordOperate);
            ViewUtil.setViewGone(this.ivPlayOperate);
        }
    }

    public void openLocusView(String uid, PrintTiRectUnit mRectUnit, String practiceInfo, int scaleWidth, PracticeMainActivity mInstance) {
        showLocusView();
        this.uid = uid;
        this.practiceInfo = practiceInfo;
        this.mRectUnit = mRectUnit;
        this.scaleWidth = scaleWidth;
        this.mInstance = mInstance;
        updatePracticeStatus(PracticeHelper.getPracticeStatus(practiceInfo));
        updateMyLimitSize();
        AnswerRectClickAuth.params.width = this.curWidth;
        AnswerRectClickAuth.params.height = this.curHeight;
        AnswerRectClickAuth.addOrUpdate();
        File file = new File(PracticeHelper.getAnswerExpandLocusPath(uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
        try {
            if (file.exists()) {
                this.surface.clear();
                this.surface.load(file.getPath());
                String strokeSize = this.surface.getStrokeSize();
                if (strokeSize.contains("@")) {
                    int i = (int) (Integer.parseInt(strokeSize.split("@")[0]) + (this.mContext.getResources().getDimension(R.dimen.test_subject_close_size_self) * 2.0f));
                    int i2 = (int) (Integer.parseInt(strokeSize.split("@")[1]) + (this.mContext.getResources().getDimension(R.dimen.test_subject_close_size_self) * 2.0f) + this.mContext.getResources().getDimension(R.dimen.test_subject_title_height_self));
                    if (this.curWidth < i) {
                        this.curWidth = i;
                    }
                    if (this.curHeight < i2) {
                        this.curHeight = i2;
                    }
                    AnswerRectClickAuth.params.width = this.curWidth;
                    AnswerRectClickAuth.params.height = this.curHeight;
                    AnswerRectClickAuth.addOrUpdate();
                    return;
                }
                return;
            }
            this.surface.clear();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void showLocusView() {
        ViewUtil.setViewGone(this.rlRecordArea);
        ViewUtil.setViewVisible(this.rlSubjectiveWriteArea, this.rbPen, this.rbEraser, this.ivEdit, this.surface);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) throws Throwable {
        if (v.getId() == R.id.ivEdit) {
            boolean z = !this.editStatus;
            this.editStatus = z;
            controlExpandSign(z);
        } else {
            if (v.getId() == R.id.ivClose) {
                close();
                return;
            }
            if (v.getId() == R.id.ivPlayOperate) {
                playOperate();
            } else if (v.getId() == R.id.ivRecordReset) {
                if (PracticeHelper.getPracticeStatus(this.practiceInfo) == 0) {
                    recordReset();
                } else {
                    Toast.makeText(this.mContext, "完成提交后不能删除答案", 0).show();
                }
            }
        }
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View v, MotionEvent event) {
        if (!this.editStatus) {
            return false;
        }
        int action = event.getAction();
        if (action == 0) {
            this.oriLeft = v.getLeft();
            this.oriRight = v.getRight();
            this.oriTop = v.getTop();
            this.oriBottom = v.getBottom();
            this.lastY = (int) event.getRawY();
            this.lastX = (int) event.getRawX();
            this.dragDirection = getDirection(v, (int) event.getX(), (int) event.getY());
        }
        delDrag(v, event, action);
        invalidate();
        return false;
    }

    protected int getDirection(View v, int x, int y) {
        int left = v.getLeft();
        int right = v.getRight();
        int bottom = v.getBottom();
        int top = v.getTop();
        if (x < 40 && y < 40) {
            return 17;
        }
        if (y < 40 && (right - left) - x < 40) {
            return 18;
        }
        if (x < 40 && (bottom - top) - y < 40) {
            return 19;
        }
        int i = (right - left) - x;
        if (i < 40 && (bottom - top) - y < 40) {
            return 20;
        }
        if (x < 40) {
            return 22;
        }
        if (y < 60) {
            return 21;
        }
        if (i < 40) {
            return 24;
        }
        return (bottom - top) - y < 40 ? 23 : 25;
    }

    protected void delDrag(View v, MotionEvent event, int action) {
        if (action == 1) {
            this.dragDirection = 0;
            normalRectEdge();
            return;
        }
        if (action != 2) {
            return;
        }
        int rawX = ((int) event.getRawX()) - this.lastX;
        int rawY = ((int) event.getRawY()) - this.lastY;
        int i = this.dragDirection;
        if (i == 25) {
            center(v, event, rawX, rawY);
        } else {
            switch (i) {
                case 17:
                    leftTop(event);
                    break;
                case 18:
                    rightTop(event);
                    break;
                case 19:
                    leftBottom(event);
                    break;
                case 20:
                    rightBottom(event);
                    break;
                case 21:
                    top(v, event, rawX, rawY);
                    break;
            }
        }
        if (this.dragDirection != 25) {
            v.layout(this.oriLeft, this.oriTop, this.oriRight, this.oriBottom);
        }
        this.lastX = (int) event.getRawX();
        this.lastY = (int) event.getRawY();
    }

    private void normalRectEdge() {
        if (MyApplication.getUiMode() == 0) {
            this.ivLeftTopChange.setImageResource(R.drawable.rect_left_top);
            this.ivLeftBottomChange.setImageResource(R.drawable.rect_left_down);
            this.ivRightTopChange.setImageResource(R.drawable.rect_right_top);
            this.ivRightBottomChange.setImageResource(R.drawable.rect_right_down);
            return;
        }
        if (MyApplication.getUiMode() == 1) {
            this.ivLeftTopChange.setImageResource(R.drawable.rect_left_top_eyes);
            this.ivLeftBottomChange.setImageResource(R.drawable.rect_left_down_eyes);
            this.ivRightTopChange.setImageResource(R.drawable.rect_right_top_eyes);
            this.ivRightBottomChange.setImageResource(R.drawable.rect_right_down_eyes);
        }
    }

    private void center(View v, MotionEvent event, int dx, int dy) {
        AnswerRectClickAuth.params.x = ((int) event.getRawX()) - this.initCenterX;
        AnswerRectClickAuth.params.y = ((int) event.getRawY()) - this.initCenterY;
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
    }

    private void top(View v, MotionEvent event, int dx, int dy) {
        int i = AnswerRectClickAuth.params.x;
        int i2 = AnswerRectClickAuth.params.y;
        AnswerRectClickAuth.params.x = i + dx;
        AnswerRectClickAuth.params.y = i2 + dy;
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
    }

    private void leftTop(MotionEvent event) {
        if (MyApplication.getUiMode() == 0) {
            this.ivLeftTopChange.setImageResource(R.drawable.rect_left_top_sel);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivLeftTopChange.setImageResource(R.drawable.rect_left_top_sel_eyes);
        }
        judgeSize(((AnswerRectClickAuth.params.x + this.initCenterX) + (AnswerRectClickAuth.params.width / 2)) - ((int) event.getRawX()), ((AnswerRectClickAuth.params.y + this.initCenterY) + (AnswerRectClickAuth.params.height / 2)) - ((int) event.getRawY()));
        AnswerRectClickAuth.params.x -= (this.curWidth - AnswerRectClickAuth.params.width) / 2;
        AnswerRectClickAuth.params.y -= (this.curHeight - AnswerRectClickAuth.params.height) / 2;
        AnswerRectClickAuth.params.width = this.curWidth;
        AnswerRectClickAuth.params.height = this.curHeight;
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
        this.mRectUnit.setShowWidth(this.curWidth);
        this.mRectUnit.setShowHeight(this.curHeight);
    }

    private void rightTop(MotionEvent event) {
        if (MyApplication.getUiMode() == 0) {
            this.ivRightTopChange.setImageResource(R.drawable.rect_right_top_sel);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivRightTopChange.setImageResource(R.drawable.rect_right_top_sel_eyes);
        }
        judgeSize(((int) event.getRawX()) - ((AnswerRectClickAuth.params.x + this.initCenterX) - (AnswerRectClickAuth.params.width / 2)), ((AnswerRectClickAuth.params.y + this.initCenterY) + (AnswerRectClickAuth.params.height / 2)) - ((int) event.getRawY()));
        AnswerRectClickAuth.params.x += (this.curWidth - AnswerRectClickAuth.params.width) / 2;
        AnswerRectClickAuth.params.y -= (this.curHeight - AnswerRectClickAuth.params.height) / 2;
        AnswerRectClickAuth.params.width = this.curWidth;
        AnswerRectClickAuth.params.height = this.curHeight;
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
        this.mRectUnit.setShowWidth(this.curWidth);
        this.mRectUnit.setShowHeight(this.curHeight);
    }

    private void leftBottom(MotionEvent event) {
        if (MyApplication.getUiMode() == 0) {
            this.ivLeftBottomChange.setImageResource(R.drawable.rect_left_down_sel);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivLeftBottomChange.setImageResource(R.drawable.rect_left_down_sel_eyes);
        }
        judgeSize(((AnswerRectClickAuth.params.x + this.initCenterX) + (AnswerRectClickAuth.params.width / 2)) - ((int) event.getRawX()), ((int) event.getRawY()) - ((AnswerRectClickAuth.params.y + this.initCenterY) - (AnswerRectClickAuth.params.height / 2)));
        AnswerRectClickAuth.params.x -= (this.curWidth - AnswerRectClickAuth.params.width) / 2;
        AnswerRectClickAuth.params.y += (this.curHeight - AnswerRectClickAuth.params.height) / 2;
        AnswerRectClickAuth.params.width = this.curWidth;
        AnswerRectClickAuth.params.height = this.curHeight;
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
        this.mRectUnit.setShowWidth(this.curWidth);
        this.mRectUnit.setShowHeight(this.curHeight);
    }

    private void rightBottom(MotionEvent event) {
        if (MyApplication.getUiMode() == 0) {
            this.ivRightBottomChange.setImageResource(R.drawable.rect_right_down_sel);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivRightBottomChange.setImageResource(R.drawable.rect_right_down_sel_eyes);
        }
        judgeSize(((int) event.getRawX()) - ((AnswerRectClickAuth.params.x + this.initCenterX) - (AnswerRectClickAuth.params.width / 2)), ((int) event.getRawY()) - ((AnswerRectClickAuth.params.y + this.initCenterY) - (AnswerRectClickAuth.params.height / 2)));
        AnswerRectClickAuth.params.x += (this.curWidth - AnswerRectClickAuth.params.width) / 2;
        AnswerRectClickAuth.params.y += (this.curHeight - AnswerRectClickAuth.params.height) / 2;
        AnswerRectClickAuth.params.width = this.curWidth;
        AnswerRectClickAuth.params.height = this.curHeight;
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
        this.mRectUnit.setShowWidth(this.curWidth);
        this.mRectUnit.setShowHeight(this.curHeight);
    }

    private void judgeSize(int width, int height) {
        if (width < this.minWidth) {
            ToastUtils.showSingleToast(this.mContext, "输入框宽度不能调整到更小");
            this.curWidth = this.minWidth;
        } else {
            int i = this.maxWidth;
            if (width > i) {
                this.curWidth = i;
            } else {
                this.curWidth = width;
            }
        }
        if (height < this.minHeight) {
            ToastUtils.showSingleToast(this.mContext, "输入框高度不能调整到更小");
            this.curHeight = this.minHeight;
            return;
        }
        int i2 = this.maxHeight;
        if (height > i2) {
            this.curHeight = i2;
        } else {
            this.curHeight = height;
        }
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup group, int checkedId) {
        if (checkedId == R.id.rbPen) {
            InkView.setMode(InkInputMode.INKING);
        } else if (checkedId == R.id.rbEraser) {
            InkView.setMode(InkInputMode.ERASING);
        }
    }

    private void controlExpandSign(boolean editStatus) {
        if (editStatus) {
            this.ivLeftTopChange.setVisibility(0);
            this.ivLeftBottomChange.setVisibility(0);
            this.ivRightTopChange.setVisibility(0);
            this.ivRightBottomChange.setVisibility(0);
            if (MyApplication.getUiMode() == 0) {
                this.ivEdit.setImageResource(R.drawable.answer_rect_adjust_sel);
                return;
            } else {
                if (MyApplication.getUiMode() == 1) {
                    this.ivEdit.setImageResource(R.drawable.answer_rect_adjust_sel_eyes);
                    return;
                }
                return;
            }
        }
        this.ivLeftTopChange.setVisibility(8);
        this.ivLeftBottomChange.setVisibility(8);
        this.ivRightTopChange.setVisibility(8);
        this.ivRightBottomChange.setVisibility(8);
        if (MyApplication.getUiMode() == 0) {
            this.ivEdit.setImageResource(R.drawable.answer_rect_adjust_nor);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivEdit.setImageResource(R.drawable.answer_rect_adjust_nor_eyes);
        }
    }

    private void updateMyLimitSize() {
        PrintTiRectUnit printTiRectUnit = this.mRectUnit;
        if (printTiRectUnit != null) {
            this.minWidth = (int) ((printTiRectUnit.getWidth() * MyApplication.getPracticeScale()) + (this.mContext.getResources().getDimension(R.dimen.test_subject_close_size_self) * 2.0f));
            if (MyApplication.getDeviceStyle() == 22 || MyApplication.getDeviceStyle() == 9) {
                if (this.minWidth < 800) {
                    this.minWidth = 800;
                }
            } else if (this.minWidth < 600) {
                this.minWidth = Videoio.CAP_UNICAP;
            }
            this.minHeight = (int) ((this.mRectUnit.getHeight() * MyApplication.getPracticeScale()) + (this.mContext.getResources().getDimension(R.dimen.test_subject_close_size_self) * 2.0f) + this.mContext.getResources().getDimension(R.dimen.test_subject_title_height_self));
            this.maxWidth = getResources().getDisplayMetrics().widthPixels;
            this.maxHeight = getResources().getDisplayMetrics().heightPixels;
            this.curWidth = this.minWidth;
            this.curHeight = this.minHeight;
        }
    }

    public MediaHelper getMediaHelper() {
        return this.mMediaHelper;
    }

    public void updatePracticeStatus(int status) {
        this.practiceStatus = status;
    }

    public void forbiddenInputAnswer() {
        InkView inkView = this.surface;
        if (inkView != null) {
            inkView.setAllowEdit(false);
        }
        this.ivRecordReset.setEnabled(false);
    }

    private class RecordTouchListener implements View.OnTouchListener {
        private RecordTouchListener() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View arg0, MotionEvent arg1) {
            int action = arg1.getAction();
            if (action == 0) {
                AnswerRectExpandInputView.this.startRecord();
                return false;
            }
            if (action == 1) {
                AnswerRectExpandInputView.this.stopRecord();
                return false;
            }
            if (action != 3) {
                return false;
            }
            AnswerRectExpandInputView.this.stopRecord();
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void startRecord() {
        this.recordTime = 0;
        this.recordStartTime = System.currentTimeMillis();
        this.mHandler.sendEmptyMessage(2);
        ViewUtil.setViewVisible(this.ivRecordSign);
        ViewUtil.setViewGone(this.ivRecordStatic);
        this.mAnimation.start();
        try {
            MP3Recorder mP3Recorder = new MP3Recorder(new File(PracticeHelper.getAnswerAudioPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo)));
            this.mRecorder = mP3Recorder;
            mP3Recorder.start();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopRecord() {
        this.recordEndTime = System.currentTimeMillis();
        ViewUtil.setViewVisible(this.ivRecordStatic);
        ViewUtil.setViewGone(this.ivRecordSign);
        this.mAnimation.stop();
        MP3Recorder mP3Recorder = this.mRecorder;
        if (mP3Recorder != null && mP3Recorder.isRecording()) {
            this.mRecorder.stop();
        }
        if (this.recordEndTime - this.recordStartTime < 1000) {
            this.mHandler.sendEmptyMessage(5);
            recordReset();
        } else {
            ViewUtil.setViewGone(this.ivRecordOperate);
            ViewUtil.setViewVisible(this.ivPlayOperate);
        }
        requestLayout();
        invalidate();
        this.mHandler.removeMessages(3);
        this.mHandler.sendEmptyMessage(4);
    }

    private void playOperate() {
        if (this.mMediaHelper.getPlaySignString() != null && !MediaHelper.makePlaySignString(this.uid, 1, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo).equals(this.mMediaHelper.getPlaySignString())) {
            this.mMediaHelper.release();
        }
        if (this.mMediaHelper.getMediaPlayer() == null || (this.mMediaHelper.getMediaPlayer() != null && this.mMediaHelper.getPlaySignString() == null)) {
            this.mMediaHelper.init(new MediaHelper.MediaPlayerCallback() { // from class: com.mohen.practice.view.AnswerRectExpandInputView.3
                @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
                public void playProgress(int progress) {
                }

                @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
                public void playProgress(int progress, int tiId, int index) {
                }

                @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
                public void playComplete() {
                    AnswerRectExpandInputView.this.stopPlayView();
                    AnswerRectExpandInputView.this.mMediaHelper.release();
                }

                @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
                public void playBreak() {
                    AnswerRectExpandInputView.this.stopPlayView();
                }
            });
            this.mMediaHelper.play(PracticeHelper.getAnswerAudioPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
            startPlayView();
            this.mMediaHelper.setPlaySignString(MediaHelper.makePlaySignString(this.uid, 1, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
            return;
        }
        if (this.mMediaHelper.getMediaPlayer().isPlaying()) {
            this.mMediaHelper.pause();
            stopPlayView();
        } else {
            this.mMediaHelper.restart();
            startPlayView();
        }
    }

    private void startPlayView() {
        this.ivRecordStatic.setVisibility(8);
        this.ivRecordSign.setVisibility(0);
        this.mAnimation.start();
        if (MyApplication.getUiMode() == 0) {
            this.ivPlayOperate.setImageResource(R.drawable.record_pause);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivPlayOperate.setImageResource(R.drawable.record_pause_eyes);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopPlayView() {
        this.ivRecordStatic.setVisibility(0);
        this.ivRecordSign.setVisibility(8);
        this.mAnimation.stop();
        if (MyApplication.getUiMode() == 0) {
            this.ivPlayOperate.setImageResource(R.drawable.record_play);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivPlayOperate.setImageResource(R.drawable.record_play_eyes);
        }
    }

    private void recordReset() {
        File file = new File(PracticeHelper.getAnswerAudioPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
        if (file.exists()) {
            file.delete();
        }
        ViewUtil.setViewGone(this.ivPlayOperate);
        ViewUtil.setViewVisible(this.ivRecordOperate);
        if (getMediaHelper() != null) {
            getMediaHelper().release();
        }
    }

    public void close() throws Throwable {
        this.editStatus = false;
        controlExpandSign(false);
        if (PracticeHelper.getPracticeStatus(this.practiceInfo) == 0 && this.surface.getVisibility() == 0 && !this.surface.isEmpty()) {
            SubjectiveAnswerFileUtil.checkKeepExpandLocus(this.uid, this.mRectUnit, this.practiceInfo);
            File file = new File(PracticeHelper.getAnswerExpandLocusPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
            File file2 = new File(PracticeHelper.getAnswerExpandLocusThrumb(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
            this.surface.save(file.getPath());
            this.surface.saveInkSizeThrumb(file.getPath(), file2.getPath());
        }
        PracticeMainActivity practiceMainActivity = this.mInstance;
        if (practiceMainActivity != null) {
            PrintTiRectUnit printTiRectUnit = this.mRectUnit;
            practiceMainActivity.achieveInputLocus(printTiRectUnit, printTiRectUnit.getShowWidth(), this.mRectUnit.getShowHeight());
        }
    }
}
