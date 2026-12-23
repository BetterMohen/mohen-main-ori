package com.mohen.practice.view;

import android.content.Context;
import android.content.Intent;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListAdapter;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.mohen.edu.main.board.SubjectiveBoardItem;
import com.mohen.edu.main.util.UpgradeConfig;
import com.mohen.ink.InkBackgroundStyle;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.adapter.AnswerPhotoAdapter;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.MediaHelper;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.common.AnswerRectClickAuth;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.recorder.MP3Recorder;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.CommonUriUtils;
import com.mohen.practice.utils.SubjectiveAnswerFileUtil;
import com.mohen.practice.utils.ToastUtils;
import com.mohen.practice.utils.ViewUtil;
import java.io.File;
import org.opencv.videoio.Videoio;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerRectInputView extends FrameLayout implements View.OnTouchListener, View.OnClickListener, RadioGroup.OnCheckedChangeListener, AnswerPhotoAdapter.DeleteCallBack {
    private static final int BOTTOM = 23;
    private static final int CENTER = 25;
    public static final int INPUT_AUDIO = 2;
    public static final int INPUT_LOCUS = 0;
    public static final int INPUT_PHOTO = 1;
    public static final int INPUT_UNDEFINE = -1;
    private static final int LEFT = 22;
    private static final int LEFT_BOTTOM = 19;
    private static final int LEFT_TOP = 17;
    public static final int MAX_RECORD_TIME = 20;
    public static final int MIN_RECORD_TIME = 1000;
    public static final int MSG_COMBINE_ARG_FROM_ACHIEVE = 12;
    public static final int MSG_COMBINE_ARG_FROM_CLOSE = 10;
    public static final int MSG_COMBINE_ARG_FROM_PREVIEW = 11;
    public static final int MSG_COMBINE_PHOTO = 0;
    public static final int MSG_EMPTY_PHOTO = 1;
    public static final int MSG_RECORD_COUNT = 3;
    public static final int MSG_RECORD_END = 4;
    public static final int MSG_RECORD_START = 2;
    public static final int MSG_RECORD_TOO_SHORT = 5;
    private static final int RIGHT = 24;
    private static final int RIGHT_BOTTOM = 20;
    private static final int RIGHT_TOP = 18;
    private static final int TOP = 21;
    public static final String _CHANGE_TO_ERASER = "change_to_eraser";
    public static final String _CHANGE_TO_WRITE = "change_to_write";
    public static final int _EXPAND_SIZE_C5 = 36;
    public static final int _EXPAND_SIZE_DEFAULT = 24;
    public static final int _EXPAND_SIZE_M5 = 45;
    public static final int _EXPAND_SIZE_XKP = 36;
    public static final int _MAX_HEIGHT_C5 = 1200;
    public static final int _MAX_HEIGHT_DEFAULT = 800;
    public static final int _MAX_HEIGHT_M5 = 1600;
    public static final int _MAX_HEIGHT_XKP = 1128;
    public static final int _MAX_WIDTH_C5 = 1920;
    public static final int _MAX_WIDTH_DEFAULT = 1280;
    public static final int _MAX_WIDTH_M5 = 2560;
    public static final int _MAX_WIDTH_XKP = 1920;
    public static final int _MIN_HEIGHT_C5 = 212;
    public static final int _MIN_HEIGHT_DEFAULT = 135;
    public static final int _MIN_HEIGHT_M5 = 265;
    public static final int _MIN_HEIGHT_XKP = 212;
    public static final int _MIN_WIDTH_C5 = 675;
    public static final int _MIN_WIDTH_DEFAULT = 450;
    public static final int _MIN_WIDTH_M5 = 843;
    public static final int _MIN_WIDTH_XKP = 675;
    public static final int _PIC_DEFAULT_HEIGHT = 326;
    public static final int _PIC_DEFAULT_HEIGHT_C5 = 650;
    public static final int _PIC_DEFAULT_HEIGHT_M5 = 611;
    public static final int _PIC_DEFAULT_HEIGHT_XKP = 489;
    public static final int _PIC_DEFAULT_WIDTH = 495;
    public static final int _PIC_DEFAULT_WIDTH_C5 = 1000;
    public static final int _PIC_DEFAULT_WIDTH_M5 = 927;
    public static final int _PIC_DEFAULT_WIDTH_XKP = 742;
    public static final int _TITLE_HEIGHT_C5 = 126;
    public static final int _TITLE_HEIGHT_DEFAULT = 84;
    public static final int _TITLE_HEIGHT_M5 = 157;
    public static final int _TITLE_HEIGHT_XKP = 126;
    private int _EXPAND_SIZE;
    private int _MAX_HEIGHT;
    private int _MAX_WIDTH;
    private int _MIN_HEIGHT;
    private int _MIN_WIDTH;
    private int _PIC_DEFINE_HEIGHT;
    private int _PIC_DEFINE_WIDTH;
    private int _TITLE_HEIGHT;
    private boolean allowClose;
    private boolean allowPreview;
    private boolean allowUserPhoto;
    private int backgroundStyleSign;
    private int curHeight;
    private int curWidth;
    private boolean deleteStatus;
    private int dragDirection;
    private boolean editStatus;
    private GridView gvPhotos;
    private int initCenterX;
    private int initCenterY;
    private int initHeight;
    private int initWidth;
    private ImageView ivAudioSwitch;
    private ImageView ivAudioSwitchByPhoto;
    private ImageView ivClose;
    private ImageView ivDeletePhoto;
    private ImageView ivEdit;
    private ImageView ivExpand;
    private ImageView ivGetBackground;
    private ImageView ivLeftBottomChange;
    private ImageView ivLeftTopChange;
    private ImageView ivPhotoCapture;
    private ImageView ivPhotoParser;
    private ImageView ivPhotoPreview;
    private ImageView ivPhotoSwitch;
    private ImageView ivPhotoSwitchByAudio;
    private ImageView ivPictureChoice;
    private ImageView ivPlayOperate;
    private ImageView ivReback;
    private ImageView ivRebackCorrect;
    private ImageView ivRebackToLocus;
    private ImageView ivRecordHint;
    private ImageView ivRecordOperate;
    private ImageView ivRecordReset;
    private ImageView ivRecordSign;
    private ImageView ivRecordStatic;
    private ImageView ivReduce;
    private ImageView ivRightBottomChange;
    private ImageView ivRightTopChange;
    private ImageView ivSeperate;
    private ImageView ivSetBackgroundStyle;
    private ImageView ivWriteReference;
    protected int lastX;
    protected int lastY;
    private AnimationDrawable mAnimation;
    private Context mContext;
    private Handler mHandler;
    private LayoutInflater mInflater;
    private PracticeMainActivity mInstance;
    private MediaHelper mMediaHelper;
    private AnswerPhotoAdapter mPhotoAdapter;
    private MP3Recorder mRecorder;
    private PrintTiRectUnit mRectUnit;
    private boolean needCombinePhoto;
    private int offset;
    private int oriBottom;
    private int oriLeft;
    private int oriRight;
    private int oriTop;
    protected Paint paint;
    private String practiceInfo;
    private int practiceStatus;
    private RadioButton rbEraser;
    private RadioButton rbPen;
    private long recordEndTime;
    private long recordStartTime;
    private int recordTime;
    private RadioGroup rgWrite;
    private RelativeLayout rlMorePicArea;
    private RelativeLayout rlRecordArea;
    private RelativeLayout rlRecordHint;
    private RelativeLayout rlSubjectiveToolArea;
    private RelativeLayout rlSubjectiveWriteArea;
    protected int screenHeight;
    protected int screenWidth;
    private InkView surface;
    private int tiId;
    private TextView tvRecordHintText;
    private String uid;

    private void normalRectEdge() {
    }

    static /* synthetic */ int access$1108(AnswerRectInputView answerRectInputView) {
        int i = answerRectInputView.recordTime;
        answerRectInputView.recordTime = i + 1;
        return i;
    }

    protected void initScreenW_H() {
        this.screenHeight = getResources().getDisplayMetrics().heightPixels - 40;
        this.screenWidth = getResources().getDisplayMetrics().widthPixels;
        this.initCenterX = 960;
        this.initCenterY = Videoio.CAP_UNICAP;
    }

    public AnswerRectInputView(Context context, AttributeSet attrs, int defStyle) {
        super(context, attrs, defStyle);
        this._PIC_DEFINE_WIDTH = 495;
        this._PIC_DEFINE_HEIGHT = 326;
        this._TITLE_HEIGHT = 84;
        this._MIN_WIDTH = 450;
        this._MIN_HEIGHT = 135;
        this._MAX_WIDTH = 1280;
        this._MAX_HEIGHT = 800;
        this._EXPAND_SIZE = 24;
        this.offset = 20;
        this.paint = new Paint();
        this.initCenterX = SubjectiveBoardItem.DEFAULT_WIDTH;
        this.initCenterY = 400;
        this.editStatus = false;
        this.deleteStatus = false;
        this.practiceStatus = 0;
        this.allowUserPhoto = true;
        this.needCombinePhoto = false;
        this.backgroundStyleSign = 0;
        this.allowClose = true;
        this.allowPreview = true;
        this.recordStartTime = 0L;
        this.recordEndTime = 0L;
        this.recordTime = 0;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectInputView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    Toast.makeText(AnswerRectInputView.this.mContext, "图片拼接成功", 0).show();
                    if (msg.arg1 == 10) {
                        AnswerRectInputView.this.allowClose = true;
                        if (AnswerRectInputView.this.mInstance != null) {
                            AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                            return;
                        }
                        return;
                    }
                    if (msg.arg1 == 11) {
                        if (AnswerRectInputView.this.mInstance != null) {
                            AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                        }
                        AnswerRectInputView.this.allowPreview = true;
                        AnswerRectInputView answerRectInputView = AnswerRectInputView.this;
                        answerRectInputView.previewPhoto(PracticeHelper.getAnswerPhotoPath(answerRectInputView.uid, AnswerRectInputView.this.mRectUnit.getTiId(), AnswerRectInputView.this.mRectUnit.getRectId(), AnswerRectInputView.this.mRectUnit.getSid(), AnswerRectInputView.this.practiceInfo));
                        return;
                    }
                    return;
                }
                if (msg.what == 1) {
                    if (AnswerRectInputView.this.mInstance != null) {
                        AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                        return;
                    }
                    return;
                }
                if (msg.what == 2) {
                    AnswerRectInputView.this.mHandler.sendEmptyMessageDelayed(3, 1000L);
                    AnswerRectInputView.this.rlRecordHint.setVisibility(0);
                    AnswerRectInputView.this.tvRecordHintText.setText(AnswerRectInputView.this.mContext.getString(R.string.record_hint_text_second, "20"));
                    return;
                }
                if (msg.what == 3) {
                    AnswerRectInputView.access$1108(AnswerRectInputView.this);
                    if (AnswerRectInputView.this.recordTime % 2 == 0) {
                        AnswerRectInputView.this.ivRecordHint.setVisibility(0);
                    } else {
                        AnswerRectInputView.this.ivRecordHint.setVisibility(8);
                    }
                    AnswerRectInputView.this.tvRecordHintText.setText(AnswerRectInputView.this.mContext.getString(R.string.record_hint_text_second, (20 - AnswerRectInputView.this.recordTime) + ""));
                    if (AnswerRectInputView.this.recordTime == 20) {
                        AnswerRectInputView.this.stopRecord();
                        AnswerRectInputView.this.rlRecordHint.setVisibility(8);
                        return;
                    } else {
                        sendEmptyMessageDelayed(3, 1000L);
                        return;
                    }
                }
                if (msg.what == 4) {
                    AnswerRectInputView.this.rlRecordHint.setVisibility(8);
                } else if (msg.what == 5) {
                    Toast.makeText(AnswerRectInputView.this.mContext, "录音时间太短了", 0).show();
                }
            }
        };
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public AnswerRectInputView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this._PIC_DEFINE_WIDTH = 495;
        this._PIC_DEFINE_HEIGHT = 326;
        this._TITLE_HEIGHT = 84;
        this._MIN_WIDTH = 450;
        this._MIN_HEIGHT = 135;
        this._MAX_WIDTH = 1280;
        this._MAX_HEIGHT = 800;
        this._EXPAND_SIZE = 24;
        this.offset = 20;
        this.paint = new Paint();
        this.initCenterX = SubjectiveBoardItem.DEFAULT_WIDTH;
        this.initCenterY = 400;
        this.editStatus = false;
        this.deleteStatus = false;
        this.practiceStatus = 0;
        this.allowUserPhoto = true;
        this.needCombinePhoto = false;
        this.backgroundStyleSign = 0;
        this.allowClose = true;
        this.allowPreview = true;
        this.recordStartTime = 0L;
        this.recordEndTime = 0L;
        this.recordTime = 0;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectInputView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    Toast.makeText(AnswerRectInputView.this.mContext, "图片拼接成功", 0).show();
                    if (msg.arg1 == 10) {
                        AnswerRectInputView.this.allowClose = true;
                        if (AnswerRectInputView.this.mInstance != null) {
                            AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                            return;
                        }
                        return;
                    }
                    if (msg.arg1 == 11) {
                        if (AnswerRectInputView.this.mInstance != null) {
                            AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                        }
                        AnswerRectInputView.this.allowPreview = true;
                        AnswerRectInputView answerRectInputView = AnswerRectInputView.this;
                        answerRectInputView.previewPhoto(PracticeHelper.getAnswerPhotoPath(answerRectInputView.uid, AnswerRectInputView.this.mRectUnit.getTiId(), AnswerRectInputView.this.mRectUnit.getRectId(), AnswerRectInputView.this.mRectUnit.getSid(), AnswerRectInputView.this.practiceInfo));
                        return;
                    }
                    return;
                }
                if (msg.what == 1) {
                    if (AnswerRectInputView.this.mInstance != null) {
                        AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                        return;
                    }
                    return;
                }
                if (msg.what == 2) {
                    AnswerRectInputView.this.mHandler.sendEmptyMessageDelayed(3, 1000L);
                    AnswerRectInputView.this.rlRecordHint.setVisibility(0);
                    AnswerRectInputView.this.tvRecordHintText.setText(AnswerRectInputView.this.mContext.getString(R.string.record_hint_text_second, "20"));
                    return;
                }
                if (msg.what == 3) {
                    AnswerRectInputView.access$1108(AnswerRectInputView.this);
                    if (AnswerRectInputView.this.recordTime % 2 == 0) {
                        AnswerRectInputView.this.ivRecordHint.setVisibility(0);
                    } else {
                        AnswerRectInputView.this.ivRecordHint.setVisibility(8);
                    }
                    AnswerRectInputView.this.tvRecordHintText.setText(AnswerRectInputView.this.mContext.getString(R.string.record_hint_text_second, (20 - AnswerRectInputView.this.recordTime) + ""));
                    if (AnswerRectInputView.this.recordTime == 20) {
                        AnswerRectInputView.this.stopRecord();
                        AnswerRectInputView.this.rlRecordHint.setVisibility(8);
                        return;
                    } else {
                        sendEmptyMessageDelayed(3, 1000L);
                        return;
                    }
                }
                if (msg.what == 4) {
                    AnswerRectInputView.this.rlRecordHint.setVisibility(8);
                } else if (msg.what == 5) {
                    Toast.makeText(AnswerRectInputView.this.mContext, "录音时间太短了", 0).show();
                }
            }
        };
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public AnswerRectInputView(Context context, PracticeMainActivity mInstance) {
        super(context);
        this._PIC_DEFINE_WIDTH = 495;
        this._PIC_DEFINE_HEIGHT = 326;
        this._TITLE_HEIGHT = 84;
        this._MIN_WIDTH = 450;
        this._MIN_HEIGHT = 135;
        this._MAX_WIDTH = 1280;
        this._MAX_HEIGHT = 800;
        this._EXPAND_SIZE = 24;
        this.offset = 20;
        this.paint = new Paint();
        this.initCenterX = SubjectiveBoardItem.DEFAULT_WIDTH;
        this.initCenterY = 400;
        this.editStatus = false;
        this.deleteStatus = false;
        this.practiceStatus = 0;
        this.allowUserPhoto = true;
        this.needCombinePhoto = false;
        this.backgroundStyleSign = 0;
        this.allowClose = true;
        this.allowPreview = true;
        this.recordStartTime = 0L;
        this.recordEndTime = 0L;
        this.recordTime = 0;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectInputView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    Toast.makeText(AnswerRectInputView.this.mContext, "图片拼接成功", 0).show();
                    if (msg.arg1 == 10) {
                        AnswerRectInputView.this.allowClose = true;
                        if (AnswerRectInputView.this.mInstance != null) {
                            AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                            return;
                        }
                        return;
                    }
                    if (msg.arg1 == 11) {
                        if (AnswerRectInputView.this.mInstance != null) {
                            AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                        }
                        AnswerRectInputView.this.allowPreview = true;
                        AnswerRectInputView answerRectInputView = AnswerRectInputView.this;
                        answerRectInputView.previewPhoto(PracticeHelper.getAnswerPhotoPath(answerRectInputView.uid, AnswerRectInputView.this.mRectUnit.getTiId(), AnswerRectInputView.this.mRectUnit.getRectId(), AnswerRectInputView.this.mRectUnit.getSid(), AnswerRectInputView.this.practiceInfo));
                        return;
                    }
                    return;
                }
                if (msg.what == 1) {
                    if (AnswerRectInputView.this.mInstance != null) {
                        AnswerRectInputView.this.mInstance.achieveInputLocus(AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.mRectUnit.getShowWidth(), AnswerRectInputView.this.mRectUnit.getShowHeight());
                        return;
                    }
                    return;
                }
                if (msg.what == 2) {
                    AnswerRectInputView.this.mHandler.sendEmptyMessageDelayed(3, 1000L);
                    AnswerRectInputView.this.rlRecordHint.setVisibility(0);
                    AnswerRectInputView.this.tvRecordHintText.setText(AnswerRectInputView.this.mContext.getString(R.string.record_hint_text_second, "20"));
                    return;
                }
                if (msg.what == 3) {
                    AnswerRectInputView.access$1108(AnswerRectInputView.this);
                    if (AnswerRectInputView.this.recordTime % 2 == 0) {
                        AnswerRectInputView.this.ivRecordHint.setVisibility(0);
                    } else {
                        AnswerRectInputView.this.ivRecordHint.setVisibility(8);
                    }
                    AnswerRectInputView.this.tvRecordHintText.setText(AnswerRectInputView.this.mContext.getString(R.string.record_hint_text_second, (20 - AnswerRectInputView.this.recordTime) + ""));
                    if (AnswerRectInputView.this.recordTime == 20) {
                        AnswerRectInputView.this.stopRecord();
                        AnswerRectInputView.this.rlRecordHint.setVisibility(8);
                        return;
                    } else {
                        sendEmptyMessageDelayed(3, 1000L);
                        return;
                    }
                }
                if (msg.what == 4) {
                    AnswerRectInputView.this.rlRecordHint.setVisibility(8);
                } else if (msg.what == 5) {
                    Toast.makeText(AnswerRectInputView.this.mContext, "录音时间太短了", 0).show();
                }
            }
        };
        this.mInstance = mInstance;
        setOnTouchListener(this);
        initScreenW_H();
        init(context);
    }

    public void setInfo(int tiId, PrintTiRectUnit mRectUnit, int practiceStatus, String practiceInfo) {
        this.tiId = tiId;
        this.mRectUnit = mRectUnit;
        this.practiceStatus = practiceStatus;
        this.practiceInfo = practiceInfo;
        this.initWidth = mRectUnit.getShowWidth();
        int showHeight = mRectUnit.getShowHeight();
        this.initHeight = showHeight;
        this.curWidth = this.initWidth;
        this.curHeight = showHeight;
        int answerFileType = SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, mRectUnit, practiceInfo);
        if (answerFileType == 1) {
            switchToLocusView();
        } else if (answerFileType == 4) {
            switchToPhotoView();
        } else if (answerFileType == 3) {
            switchToAudioView();
        }
        if (new File(PracticeHelper.getAnswerLocusPath(this.uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists()) {
            try {
                this.surface.clear();
                this.surface.load(PracticeHelper.getAnswerLocusPath(this.uid, mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo));
                String strokeSize = this.surface.getStrokeSize();
                int i = Integer.parseInt(strokeSize.split("@")[0]);
                int i2 = Integer.parseInt(strokeSize.split("@")[1]);
                int i3 = this._EXPAND_SIZE;
                int i4 = (i3 * 2) + i;
                int i5 = this._MAX_WIDTH;
                if (i4 > i5) {
                    mRectUnit.setShowWidth(i5);
                } else {
                    mRectUnit.setShowWidth(i + (i3 * 2));
                }
                int i6 = this._TITLE_HEIGHT;
                int i7 = i2 + i6;
                int i8 = this._MAX_HEIGHT;
                if (i7 > i8) {
                    mRectUnit.setShowHeight(i8);
                } else {
                    mRectUnit.setShowHeight(i2 + i6);
                }
                int showWidth = mRectUnit.getShowWidth();
                int i9 = this._MIN_WIDTH;
                if (showWidth < i9) {
                    mRectUnit.setShowWidth(i9);
                }
                int showHeight2 = mRectUnit.getShowHeight();
                int i10 = this._MIN_HEIGHT;
                if (showHeight2 < i10) {
                    mRectUnit.setShowHeight(i10);
                }
                this.initWidth = mRectUnit.getShowWidth();
                int showHeight3 = mRectUnit.getShowHeight();
                this.initHeight = showHeight3;
                this.curWidth = this.initWidth;
                this.curHeight = showHeight3;
            } catch (Exception e) {
                e.printStackTrace();
            }
        } else {
            this.surface.clear();
        }
        if (practiceStatus != 0) {
            forbiddenInputAnswer();
        } else {
            allowInputAnswer();
        }
    }

    public void updatePracticeStatus(int status) {
        this.practiceStatus = status;
    }

    private void init(Context mContext) {
        this.mContext = mContext;
        this._PIC_DEFINE_WIDTH = 1000;
        this._PIC_DEFINE_HEIGHT = _PIC_DEFAULT_HEIGHT_C5;
        this._TITLE_HEIGHT = 126;
        this._MIN_WIDTH = 1200;
        this._MIN_HEIGHT = Videoio.CAP_UNICAP;
        this._MAX_WIDTH = 1920;
        this._MAX_HEIGHT = 1200;
        this._EXPAND_SIZE = 36;
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(mContext);
        this.mInflater = layoutInflaterFrom;
        initView(layoutInflaterFrom.inflate(R.layout.answer_rect_new_layout, this));
        this.uid = MyApplication.getUserId();
        this.mMediaHelper = MediaHelper.getInstance();
    }

    private void initView(View rootView) {
        this.rlSubjectiveToolArea = (RelativeLayout) rootView.findViewById(R.id.rlSubjectiveToolArea);
        this.rlSubjectiveWriteArea = (RelativeLayout) rootView.findViewById(R.id.rlSubjectiveWriteArea);
        this.rlRecordArea = (RelativeLayout) rootView.findViewById(R.id.rlRecordArea);
        this.rlMorePicArea = (RelativeLayout) rootView.findViewById(R.id.rlMorePicArea);
        this.ivClose = (ImageView) rootView.findViewById(R.id.ivClose);
        this.ivEdit = (ImageView) rootView.findViewById(R.id.ivEdit);
        this.ivExpand = (ImageView) rootView.findViewById(R.id.ivExpand);
        this.ivReduce = (ImageView) rootView.findViewById(R.id.ivReduce);
        this.ivSetBackgroundStyle = (ImageView) rootView.findViewById(R.id.ivSetBackgroundStyle);
        this.ivGetBackground = (ImageView) rootView.findViewById(R.id.ivGetBackground);
        this.ivPhotoSwitch = (ImageView) rootView.findViewById(R.id.ivPhotoSwitch);
        this.ivAudioSwitch = (ImageView) rootView.findViewById(R.id.ivAudioSwitch);
        this.ivReback = (ImageView) rootView.findViewById(R.id.ivReback);
        this.ivRebackCorrect = (ImageView) rootView.findViewById(R.id.ivRebackCorrect);
        this.ivRebackToLocus = (ImageView) rootView.findViewById(R.id.ivRebackToLocus);
        this.ivAudioSwitchByPhoto = (ImageView) rootView.findViewById(R.id.ivAudioSwitchByPhoto);
        this.ivDeletePhoto = (ImageView) rootView.findViewById(R.id.ivDeletePhoto);
        this.ivPhotoSwitchByAudio = (ImageView) rootView.findViewById(R.id.ivPhotoSwitchByAudio);
        this.ivRecordStatic = (ImageView) rootView.findViewById(R.id.ivRecordStatic);
        this.ivRecordSign = (ImageView) rootView.findViewById(R.id.ivRecordSign);
        this.ivRecordOperate = (ImageView) rootView.findViewById(R.id.ivRecordOperate);
        this.ivPlayOperate = (ImageView) rootView.findViewById(R.id.ivPlayOperate);
        this.ivRecordReset = (ImageView) rootView.findViewById(R.id.ivRecordReset);
        this.ivPhotoCapture = (ImageView) rootView.findViewById(R.id.ivPhotoCapture);
        this.ivPhotoPreview = (ImageView) rootView.findViewById(R.id.ivPhotoPreview);
        this.ivPictureChoice = (ImageView) rootView.findViewById(R.id.ivPictureChoice);
        this.ivPhotoParser = (ImageView) rootView.findViewById(R.id.ivParserText);
        this.ivClose.setOnClickListener(this);
        this.ivEdit.setOnClickListener(this);
        this.ivExpand.setOnClickListener(this);
        this.ivReduce.setOnClickListener(this);
        this.ivSetBackgroundStyle.setOnClickListener(this);
        this.ivGetBackground.setOnClickListener(this);
        this.ivPhotoSwitch.setOnClickListener(this);
        this.ivAudioSwitch.setOnClickListener(this);
        this.ivReback.setOnClickListener(this);
        this.ivRebackCorrect.setOnClickListener(this);
        this.ivRebackToLocus.setOnClickListener(this);
        this.ivAudioSwitchByPhoto.setOnClickListener(this);
        this.ivDeletePhoto.setOnClickListener(this);
        this.ivPhotoSwitchByAudio.setOnClickListener(this);
        this.ivRecordOperate.setOnTouchListener(new RecordTouchListener());
        this.ivPlayOperate.setOnClickListener(this);
        this.ivRecordReset.setOnClickListener(this);
        this.ivPhotoCapture.setOnClickListener(this);
        this.ivPhotoPreview.setOnClickListener(this);
        this.ivPictureChoice.setOnClickListener(this);
        this.ivPhotoParser.setOnClickListener(this);
        InkView inkView = (InkView) rootView.findViewById(R.id.surface);
        this.surface = inkView;
        inkView.setUserId(MyApplication.getUserId());
        this.surface.setAllowEdit(true);
        this.surface.setStrokeColor(-16777216);
        this.surface.setStrokeWidth(2.0f);
        if (MyApplication.getDeviceStyle() == 47 || MyApplication.getDeviceStyle() == 32) {
            this.surface.setStrokeWidth(20.0f);
        }
        InkView.setMode(InkInputMode.INKING);
        this.surface.setOnDrawListener(new InkView.OnDrawListener() { // from class: com.mohen.practice.view.AnswerRectInputView.2
            @Override // com.mohen.ink.InkView.OnDrawListener
            public void down() {
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void move() {
            }

            @Override // com.mohen.ink.InkView.OnDrawListener
            public void end(boolean b) {
                try {
                    Thread.sleep(50L);
                    if (b || !AnswerRectInputView.this.surface.isEmpty()) {
                        return;
                    }
                    SubjectiveAnswerFileUtil.deleteExpandLocus(AnswerRectInputView.this.uid, AnswerRectInputView.this.mRectUnit, AnswerRectInputView.this.practiceInfo);
                } catch (InterruptedException e) {
                    e.printStackTrace();
                }
            }
        });
        this.ivLeftTopChange = (ImageView) rootView.findViewById(R.id.ivLeftTopChange);
        this.ivLeftBottomChange = (ImageView) rootView.findViewById(R.id.ivLeftBottomChange);
        this.ivRightTopChange = (ImageView) rootView.findViewById(R.id.ivRightTopChange);
        this.ivRightBottomChange = (ImageView) rootView.findViewById(R.id.ivRightBottomChange);
        this.ivSeperate = (ImageView) rootView.findViewById(R.id.ivSeperate);
        this.ivWriteReference = (ImageView) rootView.findViewById(R.id.ivWriteReference);
        this.rlRecordHint = (RelativeLayout) rootView.findViewById(R.id.rlRecordHint);
        this.ivRecordHint = (ImageView) rootView.findViewById(R.id.ivRecordHintCircle);
        this.tvRecordHintText = (TextView) rootView.findViewById(R.id.tvRecordHintText);
        this.rgWrite = (RadioGroup) rootView.findViewById(R.id.rgWrite);
        this.rbPen = (RadioButton) rootView.findViewById(R.id.rbPen);
        this.rbEraser = (RadioButton) rootView.findViewById(R.id.rbEraser);
        this.rgWrite.setOnCheckedChangeListener(this);
        this.gvPhotos = (GridView) rootView.findViewById(R.id.gvPhotos);
        if (MyApplication.getUiMode() == 0) {
            this.rlSubjectiveToolArea.setBackgroundColor(getResources().getColor(R.color.practice_input_view_title_color));
            this.rlSubjectiveWriteArea.setBackgroundResource(R.drawable.answer_rect_white_background);
            this.rlRecordArea.setBackgroundResource(R.drawable.answer_rect_white_background);
            this.rlMorePicArea.setBackgroundResource(R.drawable.answer_rect_white_background);
        } else if (MyApplication.getUiMode() == 1) {
            this.rlSubjectiveToolArea.setBackgroundColor(getResources().getColor(R.color.practice_input_view_title_color_eyes));
            this.rlSubjectiveWriteArea.setBackgroundResource(R.drawable.answer_rect_white_background_eyes);
            this.rlRecordArea.setBackgroundResource(R.drawable.answer_rect_white_background_eyes);
            this.rlMorePicArea.setBackgroundResource(R.drawable.answer_rect_white_background_eyes);
        }
        this.ivClose.setImageResource(R.drawable.answer_rect_close);
        this.ivEdit.setImageResource(R.drawable.answer_rect_adjust_nor);
        this.ivSeperate.setImageResource(R.drawable.answer_rect_seperate);
        Drawable drawable = getResources().getDrawable(R.drawable.answer_rect_eraser);
        drawable.setBounds(0, 0, (int) getResources().getDimension(R.dimen.test_subject_close_size_self), (int) getResources().getDimension(R.dimen.test_subject_close_size_self));
        this.rbEraser.setCompoundDrawables(null, drawable, null, null);
        Drawable drawable2 = getResources().getDrawable(R.drawable.answer_rect_pen);
        drawable2.setBounds(0, 0, (int) getResources().getDimension(R.dimen.test_subject_close_size_self), (int) getResources().getDimension(R.dimen.test_subject_close_size_self));
        this.rbPen.setCompoundDrawables(null, drawable2, null, null);
        this.ivReback.setImageResource(R.drawable.student_reback);
        this.ivRebackCorrect.setImageResource(R.drawable.teacher_reback);
        this.ivPhotoSwitch.setImageResource(R.drawable.photo_switch);
        this.ivPhotoSwitchByAudio.setImageResource(R.drawable.photo_switch);
        this.ivAudioSwitch.setImageResource(R.drawable.audio_switch);
        this.ivAudioSwitchByPhoto.setImageResource(R.drawable.audio_switch);
        this.ivRebackToLocus.setImageResource(R.drawable.reback_to_photo);
        this.ivRecordOperate.setImageResource(R.drawable.record_start);
        this.ivPlayOperate.setImageResource(R.drawable.record_play);
        this.ivRecordReset.setImageResource(R.drawable.record_reset);
        this.ivPhotoCapture.setImageResource(R.drawable.photo_capture);
        this.ivPhotoPreview.setImageResource(R.drawable.photo_preview);
        this.ivDeletePhoto.setImageResource(R.drawable.photo_delete_icon_nor);
        this.ivRecordHint.setImageResource(R.drawable.record_hint_circle);
        this.ivRecordSign.setImageResource(R.drawable.record_sign_anim);
        this.ivRecordStatic.setImageResource(R.drawable.record_sign_default_1);
        this.mAnimation = (AnimationDrawable) this.ivRecordSign.getDrawable();
        this.rbPen.setChecked(true);
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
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
        int rawX = ((AnswerRectClickAuth.params.x + this.initCenterX) + (AnswerRectClickAuth.params.width / 2)) - ((int) event.getRawX());
        int rawY = ((AnswerRectClickAuth.params.y + this.initCenterY) + (AnswerRectClickAuth.params.height / 2)) - ((int) event.getRawY());
        int i = this.initWidth;
        if (rawX < i) {
            if (rawX < i - 10) {
                ToastUtils.showSingleToast(this.mContext, "输入框宽度不能调整到更小");
            }
            rawX = this.initWidth;
        }
        int i2 = this._MAX_WIDTH;
        if (rawX > i2) {
            rawX = i2;
        }
        int i3 = this.initHeight;
        if (rawY < i3) {
            if (rawY < i3 - 10) {
                ToastUtils.showSingleToast(this.mContext, "输入框高度不能调整到更小");
            }
            rawY = this.initHeight;
        }
        int i4 = this._MAX_HEIGHT;
        if (rawY > i4) {
            rawY = i4;
        }
        this.mRectUnit.setShowWidth(rawX);
        this.mRectUnit.setShowHeight(rawY);
        AnswerRectClickAuth.params.x -= (rawX - AnswerRectClickAuth.params.width) / 2;
        AnswerRectClickAuth.params.y -= (rawY - AnswerRectClickAuth.params.height) / 2;
        AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
        AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
        this.curWidth = rawX;
        this.curHeight = rawY;
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
    }

    private void rightTop(MotionEvent event) {
        int rawX = ((int) event.getRawX()) - ((AnswerRectClickAuth.params.x + this.initCenterX) - (AnswerRectClickAuth.params.width / 2));
        int rawY = ((AnswerRectClickAuth.params.y + this.initCenterY) + (AnswerRectClickAuth.params.height / 2)) - ((int) event.getRawY());
        int i = this.initWidth;
        if (rawX < i) {
            if (rawX < i - 10) {
                ToastUtils.showSingleToast(this.mContext, "输入框宽度不能调整到更小");
            }
            rawX = this.initWidth;
        }
        int i2 = this._MAX_WIDTH;
        if (rawX > i2) {
            rawX = i2;
        }
        int i3 = this.initHeight;
        if (rawY < i3) {
            if (rawY < i3 - 10) {
                ToastUtils.showSingleToast(this.mContext, "输入框高度不能调整到更小");
            }
            rawY = this.initHeight;
        }
        int i4 = this._MAX_HEIGHT;
        if (rawY > i4) {
            rawY = i4;
        }
        this.mRectUnit.setShowWidth(rawX);
        this.mRectUnit.setShowHeight(rawY);
        AnswerRectClickAuth.params.x += (rawX - AnswerRectClickAuth.params.width) / 2;
        AnswerRectClickAuth.params.y -= (rawY - AnswerRectClickAuth.params.height) / 2;
        AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
        AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
        this.curWidth = rawX;
        this.curHeight = rawY;
    }

    private void leftBottom(MotionEvent event) {
        int rawX = ((AnswerRectClickAuth.params.x + this.initCenterX) + (AnswerRectClickAuth.params.width / 2)) - ((int) event.getRawX());
        int rawY = ((int) event.getRawY()) - ((AnswerRectClickAuth.params.y + this.initCenterY) - (AnswerRectClickAuth.params.height / 2));
        int i = this.initWidth;
        if (rawX < i) {
            if (rawX < i - 10) {
                ToastUtils.showSingleToast(this.mContext, "输入框宽度不能调整到更小");
            }
            rawX = this.initWidth;
        }
        int i2 = this._MAX_WIDTH;
        if (rawX > i2) {
            rawX = i2;
        }
        int i3 = this.initHeight;
        if (rawY < i3) {
            if (rawY < i3 - 10) {
                ToastUtils.showSingleToast(this.mContext, "输入框高度不能调整到更小");
            }
            rawY = this.initHeight;
        }
        int i4 = this._MAX_HEIGHT;
        if (rawY > i4) {
            rawY = i4;
        }
        this.mRectUnit.setShowWidth(rawX);
        this.mRectUnit.setShowHeight(rawY);
        AnswerRectClickAuth.params.x -= (rawX - AnswerRectClickAuth.params.width) / 2;
        AnswerRectClickAuth.params.y += (rawY - AnswerRectClickAuth.params.height) / 2;
        AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
        AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
        this.curWidth = rawX;
        this.curHeight = rawY;
    }

    private void rightBottom(MotionEvent event) {
        int rawX = ((int) event.getRawX()) - ((AnswerRectClickAuth.params.x + this.initCenterX) - (AnswerRectClickAuth.params.width / 2));
        int rawY = ((int) event.getRawY()) - ((AnswerRectClickAuth.params.y + this.initCenterY) - (AnswerRectClickAuth.params.height / 2));
        int i = this.initWidth;
        if (rawX < i) {
            if (rawX < i - 10) {
                ToastUtils.showSingleToast(this.mContext, "输入框宽度不能调整到更小");
            }
            rawX = this.initWidth;
        }
        int i2 = this._MAX_WIDTH;
        if (rawX > i2) {
            rawX = i2;
        }
        int i3 = this.initHeight;
        if (rawY < i3) {
            if (rawY < i3 - 10) {
                ToastUtils.showSingleToast(this.mContext, "输入框高度不能调整到更小");
            }
            rawY = this.initHeight;
        }
        int i4 = this._MAX_HEIGHT;
        if (rawY > i4) {
            rawY = i4;
        }
        this.mRectUnit.setShowWidth(rawX);
        this.mRectUnit.setShowHeight(rawY);
        AnswerRectClickAuth.params.x += (rawX - AnswerRectClickAuth.params.width) / 2;
        AnswerRectClickAuth.params.y += (rawY - AnswerRectClickAuth.params.height) / 2;
        AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
        AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
        AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
        this.curWidth = rawX;
        this.curHeight = rawY;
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

    public int getCutWidth() {
        return getWidth() - (this.offset * 2);
    }

    public int getCutHeight() {
        return getHeight() - (this.offset * 2);
    }

    public boolean isNeedCombinePhoto() {
        return this.needCombinePhoto;
    }

    public void setNeedCombinePhoto(boolean needCombinePhoto) {
        this.needCombinePhoto = needCombinePhoto;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == R.id.ivEdit) {
            boolean z = !this.editStatus;
            this.editStatus = z;
            controlExpandSign(z);
            return;
        }
        if (v.getId() == R.id.ivClose) {
            close();
            return;
        }
        if (v.getId() == R.id.ivExpand) {
            int i = (int) (((double) AnswerRectClickAuth.params.width) * 1.1d);
            int i2 = (int) (((double) AnswerRectClickAuth.params.height) * 1.1d);
            if (i > this._MAX_WIDTH || i2 > this._MAX_HEIGHT) {
                Toast.makeText(this.mContext, "不能继续放大书写框，请使用调整大小功能进行调整", 0).show();
                return;
            }
            this.mRectUnit.setShowWidth(i);
            this.mRectUnit.setShowHeight(i2);
            AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
            AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
            AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
            this.curWidth = i;
            this.curHeight = i2;
            return;
        }
        if (v.getId() == R.id.ivReduce) {
            int i3 = (int) (((double) AnswerRectClickAuth.params.width) / 1.1d);
            int i4 = (int) (((double) AnswerRectClickAuth.params.height) / 1.1d);
            if (i3 < this._MIN_WIDTH || i4 < this._MIN_HEIGHT) {
                Toast.makeText(this.mContext, "不能继续缩小书写框，请使用调整大小功能进行调整", 0).show();
                return;
            }
            this.mRectUnit.setShowWidth(i3);
            this.mRectUnit.setShowHeight(i4);
            AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
            AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
            AnswerRectClickAuth.mWindowManager.updateViewLayout(this, AnswerRectClickAuth.params);
            this.curWidth = i3;
            this.curHeight = i4;
            return;
        }
        if (v.getId() == R.id.ivGetBackground) {
            if (this.ivWriteReference.getVisibility() == 0) {
                this.ivWriteReference.setVisibility(8);
                return;
            }
            this.ivWriteReference.setVisibility(0);
            ImageView imageView = this.ivWriteReference;
            MoHenPractice.me();
            imageView.setImageBitmap(BitmapUtil.decodeFile(PracticeHelper.getSheetRectBackgroundPath(MoHenPractice.getMd5(), this.tiId, this.mRectUnit.getRectId())));
            return;
        }
        if (v.getId() == R.id.ivPhotoSwitch || v.getId() == R.id.ivPhotoSwitchByAudio) {
            switchToPhoto();
            return;
        }
        if (v.getId() == R.id.ivAudioSwitch || v.getId() == R.id.ivAudioSwitchByPhoto) {
            switchToAudio();
            return;
        }
        if (v.getId() == R.id.ivReback || v.getId() == R.id.ivRebackCorrect) {
            return;
        }
        if (v.getId() == R.id.ivRebackToLocus) {
            switchToLocus();
            return;
        }
        if (v.getId() == R.id.ivPlayOperate) {
            playOperate();
            return;
        }
        if (v.getId() == R.id.ivRecordReset) {
            if (PracticeHelper.getPracticeStatus(this.practiceInfo) == 0) {
                recordReset();
                return;
            } else {
                Toast.makeText(this.mContext, "完成提交后不能删除答案", 0).show();
                return;
            }
        }
        if (v.getId() == R.id.ivDeletePhoto) {
            GridView gridView = this.gvPhotos;
            if (gridView != null && gridView.getChildCount() == 0) {
                Toast.makeText(this.mContext, "还没有照片，赶紧先去拍照吧", 0).show();
                return;
            }
            boolean z2 = this.deleteStatus;
            if (z2) {
                this.deleteStatus = !z2;
                this.ivDeletePhoto.setImageResource(R.drawable.photo_delete_icon_nor);
                AnswerPhotoAdapter answerPhotoAdapter = this.mPhotoAdapter;
                if (answerPhotoAdapter != null) {
                    answerPhotoAdapter.setShowDelete(false);
                    return;
                }
                return;
            }
            this.deleteStatus = !z2;
            this.ivDeletePhoto.setImageResource(R.drawable.photo_delete_icon_sel);
            AnswerPhotoAdapter answerPhotoAdapter2 = this.mPhotoAdapter;
            if (answerPhotoAdapter2 != null) {
                answerPhotoAdapter2.setShowDelete(true);
                return;
            }
            return;
        }
        if (v.getId() == R.id.ivPhotoCapture) {
            if (this.gvPhotos != null) {
                if (SubjectiveAnswerFileUtil.isCompositionType(this.mRectUnit)) {
                    if (this.gvPhotos.getChildCount() >= 4) {
                        Toast.makeText(this.mContext, "最多拍摄4张照片", 0).show();
                        return;
                    }
                } else if (this.gvPhotos.getChildCount() >= 1) {
                    Toast.makeText(this.mContext, "这种题型只能拍摄一张图片", 0).show();
                    return;
                }
            }
            if (this.allowUserPhoto) {
                this.mInstance.callTakePicture(this.mRectUnit, false, null);
                AnswerPhotoAdapter answerPhotoAdapter3 = this.mPhotoAdapter;
                if (answerPhotoAdapter3 != null) {
                    answerPhotoAdapter3.setShowDelete(false);
                    return;
                }
                return;
            }
            return;
        }
        if (v.getId() == R.id.ivPhotoPreview) {
            if (this.allowPreview) {
                if (this.gvPhotos.getChildCount() == 0) {
                    Toast.makeText(this.mContext, "请先进行拍照", 0).show();
                    return;
                }
                AnswerPhotoAdapter answerPhotoAdapter4 = this.mPhotoAdapter;
                if (answerPhotoAdapter4 != null) {
                    answerPhotoAdapter4.setShowDelete(false);
                }
                if (SubjectiveAnswerFileUtil.isCompositionType(this.mRectUnit) && isNeedCombinePhoto()) {
                    SubjectiveAnswerFileUtil.checkKeepPhoto(this.uid, this.mRectUnit, this.practiceInfo);
                    Toast.makeText(this.mContext, "正在拼接照片，请稍后", 0).show();
                    this.allowPreview = false;
                    new CombinePhotoThread(this.uid, this.mRectUnit, this.practiceInfo, this.mHandler, 11).start();
                    setNeedCombinePhoto(false);
                    return;
                }
                previewPhoto(PracticeHelper.getAnswerPhotoPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
                return;
            }
            return;
        }
        if (v.getId() == R.id.ivPictureChoice) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.PICK");
            intent.setType("image/*");
            this.mInstance.startActivityForResult(intent, 2);
            return;
        }
        if (v.getId() == R.id.ivSetBackgroundStyle) {
            setBackgroundStyle();
        } else {
            v.getId();
            int i5 = R.id.ivParserText;
        }
    }

    public void open(int type) {
        if (this.practiceStatus != 0) {
            this.editStatus = false;
            controlExpandSign(false);
        }
        if (type == 1) {
            switchToLocus();
        } else if (type == 4) {
            switchToPhoto();
        } else if (type == 3) {
            switchToAudio();
        }
    }

    public void switchToLocus() {
        switchToLocusView();
        this.mRectUnit.setAnswerType(1);
        if (getMediaHelper() != null) {
            getMediaHelper().release();
        }
        this.mRectUnit.setShowWidth(this.curWidth);
        this.mRectUnit.setShowHeight(this.curHeight);
        AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
        AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
        AnswerRectClickAuth.addOrUpdate();
    }

    public void switchToLocusView() {
        setAllViewGone();
        if (this.practiceStatus == 0) {
            if (SubjectiveAnswerFileUtil.isAllowCapture(this.mRectUnit)) {
                ViewUtil.setViewVisible(this.ivEdit, this.ivExpand, this.ivReduce, this.rgWrite, this.ivGetBackground, this.ivPhotoSwitch, this.ivAudioSwitch, this.ivSetBackgroundStyle);
                ViewUtil.setViewGone(this.ivGetBackground);
            } else {
                ViewUtil.setViewVisible(this.ivEdit, this.ivExpand, this.ivReduce, this.rgWrite, this.ivGetBackground, this.ivAudioSwitch, this.ivSetBackgroundStyle);
                ViewUtil.setViewGone(this.ivGetBackground);
            }
        }
        ViewUtil.setViewVisible(this.surface, this.rlSubjectiveWriteArea);
    }

    public void switchToPhoto() {
        switchToPhotoView();
        this.mRectUnit.setAnswerType(4);
        this.mRectUnit.setShowWidth(this._PIC_DEFINE_WIDTH);
        this.mRectUnit.setShowHeight(this._PIC_DEFINE_HEIGHT);
        AnswerRectClickAuth.params.width = this.mRectUnit.getShowWidth();
        AnswerRectClickAuth.params.height = this.mRectUnit.getShowHeight();
        AnswerRectClickAuth.addOrUpdate();
        requestLayout();
        invalidate();
        if (getMediaHelper() != null) {
            getMediaHelper().release();
        }
        notifyUpdatePhotoGridView();
        AnswerPhotoAdapter answerPhotoAdapter = this.mPhotoAdapter;
        if (answerPhotoAdapter != null) {
            answerPhotoAdapter.setShowDelete(false);
            this.deleteStatus = false;
            this.ivDeletePhoto.setImageResource(R.drawable.photo_delete_icon_nor);
        }
    }

    public void switchToPhotoView() {
        setAllViewGone();
        if (this.practiceStatus == 0) {
            ViewUtil.setViewVisible(this.ivRebackToLocus, this.ivAudioSwitchByPhoto, this.ivDeletePhoto, this.rlMorePicArea);
        } else {
            ViewUtil.setViewGone(this.ivDeletePhoto, this.ivAudioSwitchByPhoto, this.ivRebackToLocus);
            AnswerPhotoAdapter answerPhotoAdapter = this.mPhotoAdapter;
            if (answerPhotoAdapter != null) {
                answerPhotoAdapter.setRePhotoValue(false);
            }
            ViewUtil.setViewVisible(this.rlMorePicArea);
        }
        this.editStatus = false;
        controlExpandSign(false);
    }

    public void switchToAudio() {
        switchToAudioView();
        this.mRectUnit.setAnswerType(3);
        this.mRectUnit.setShowWidth(this._PIC_DEFINE_WIDTH);
        this.mRectUnit.setShowHeight(this._PIC_DEFINE_HEIGHT);
        if (Config.isPad(this.mContext)) {
            AnswerRectClickAuth.params.width = (int) (((double) this.screenWidth) / 3.6d);
            AnswerRectClickAuth.params.height = (int) (((double) this.screenHeight) / 3.6d);
        } else {
            AnswerRectClickAuth.params.width = this.screenWidth / 2;
            AnswerRectClickAuth.params.height = this.screenHeight / 2;
        }
        AnswerRectClickAuth.addOrUpdate();
        requestLayout();
        invalidate();
    }

    public void openRecordView(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        this.mRectUnit = mRectUnit;
        this.practiceInfo = practiceInfo;
        ViewUtil.setViewVisible(this.rlRecordArea, this.ivRecordStatic);
        ViewUtil.setViewGone(this.ivRecordSign);
        if (SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, uid, mRectUnit, practiceInfo) == 3) {
            ViewUtil.setViewVisible(this.ivPlayOperate);
            ViewUtil.setViewGone(this.ivRecordOperate);
        } else {
            ViewUtil.setViewVisible(this.ivRecordOperate);
            ViewUtil.setViewGone(this.ivPlayOperate);
        }
        mRectUnit.setAnswerType(3);
        mRectUnit.setShowWidth(this._PIC_DEFINE_WIDTH);
        mRectUnit.setShowHeight(this._PIC_DEFINE_HEIGHT);
        if (Config.isPad(this.mContext)) {
            AnswerRectClickAuth.params.width = (int) (((double) this.screenWidth) / 3.6d);
            AnswerRectClickAuth.params.height = (int) (((double) this.screenHeight) / 3.6d);
        } else {
            AnswerRectClickAuth.params.width = this.screenWidth / 2;
            AnswerRectClickAuth.params.height = this.screenHeight / 2;
        }
        AnswerRectClickAuth.addOrUpdate();
        requestLayout();
        invalidate();
    }

    public void openLocusView(String uid, PrintTiRectUnit mRectUnit, String practiceInfo) {
        this.mRectUnit = mRectUnit;
        this.practiceInfo = practiceInfo;
        switchToLocusView();
        int width = mRectUnit.getWidth() * 4;
        int height = mRectUnit.getHeight() * 4;
        mRectUnit.setShowWidth(width);
        mRectUnit.setShowHeight(height);
        this.initWidth = width;
        this.initHeight = height;
        this.curWidth = width;
        this.curHeight = height;
        AnswerRectClickAuth.params.width = mRectUnit.getShowWidth();
        AnswerRectClickAuth.params.height = mRectUnit.getShowHeight();
        AnswerRectClickAuth.addOrUpdate();
        requestLayout();
        invalidate();
    }

    public void switchToAudioView() {
        setAllViewGone();
        if (SubjectiveAnswerFileUtil.isAllowCapture(this.mRectUnit)) {
            ViewUtil.setViewVisible(this.ivRebackToLocus, this.ivPhotoSwitchByAudio);
        } else {
            ViewUtil.setViewVisible(this.ivRebackToLocus);
        }
        ViewUtil.setViewVisible(this.rlRecordArea, this.ivRecordStatic);
        ViewUtil.setViewGone(this.ivRecordSign);
        if (SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, this.mRectUnit, this.practiceInfo) == 3) {
            ViewUtil.setViewGone(this.ivRecordOperate);
            ViewUtil.setViewVisible(this.ivPlayOperate);
        } else {
            ViewUtil.setViewGone(this.ivPlayOperate);
            ViewUtil.setViewVisible(this.ivRecordOperate);
        }
        if (this.practiceStatus != 0) {
            ViewUtil.setViewGone(this.ivRebackToLocus, this.ivPhotoSwitchByAudio);
        }
        this.editStatus = false;
        controlExpandSign(false);
    }

    public void forbiddenInputAnswer() {
        InkView inkView = this.surface;
        if (inkView != null) {
            inkView.setAllowEdit(false);
        }
        this.ivPhotoCapture.setEnabled(false);
        this.ivRecordReset.setEnabled(false);
        ViewUtil.setViewGone(this.ivRebackToLocus, this.ivRecordOperate, this.ivAudioSwitch, this.ivAudioSwitchByPhoto, this.ivPhotoSwitch, this.ivPhotoSwitchByAudio);
        AnswerPhotoAdapter answerPhotoAdapter = this.mPhotoAdapter;
        if (answerPhotoAdapter != null) {
            answerPhotoAdapter.setRePhotoValue(false);
        }
    }

    public void allowInputAnswer() {
        InkView inkView = this.surface;
        if (inkView != null) {
            inkView.setAllowEdit(true);
        }
        this.ivPhotoCapture.setEnabled(true);
        this.ivRecordReset.setEnabled(true);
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

    private void setAllViewGone() {
        this.rlSubjectiveWriteArea.setVisibility(8);
        this.surface.setVisibility(8);
        this.rlRecordArea.setVisibility(8);
        this.rlMorePicArea.setVisibility(8);
        this.ivEdit.setVisibility(8);
        this.ivExpand.setVisibility(8);
        this.ivReduce.setVisibility(8);
        this.rgWrite.setVisibility(8);
        this.ivPhotoSwitch.setVisibility(8);
        this.ivPhotoSwitchByAudio.setVisibility(8);
        this.ivAudioSwitch.setVisibility(8);
        this.ivAudioSwitchByPhoto.setVisibility(8);
        this.ivGetBackground.setVisibility(8);
        this.ivSetBackgroundStyle.setVisibility(8);
        this.ivReback.setVisibility(8);
        this.ivRebackCorrect.setVisibility(8);
        this.ivRebackToLocus.setVisibility(8);
        this.ivDeletePhoto.setVisibility(8);
    }

    private class RecordTouchListener implements View.OnTouchListener {
        private RecordTouchListener() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View arg0, MotionEvent arg1) {
            int action = arg1.getAction();
            if (action == 0) {
                AnswerRectInputView.this.startRecord();
                return false;
            }
            if (action == 1) {
                AnswerRectInputView.this.stopRecord();
                return false;
            }
            if (action != 3) {
                return false;
            }
            AnswerRectInputView.this.stopRecord();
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

    /* JADX INFO: Access modifiers changed from: private */
    public void previewPhoto(String path) {
        if (AnswerRectClickAuth.isOpenStatus()) {
            AnswerRectClickAuth.remove();
        }
        Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION);
        intent.addCategory("android.intent.category.DEFAULT");
        intent.addFlags(268435456);
        intent.setDataAndType(CommonUriUtils.getUri(this.mContext, intent, new File(path)), "image/*");
        this.mContext.startActivity(intent);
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

    private void playOperate() {
        if (this.mMediaHelper.getPlaySignString() != null && !MediaHelper.makePlaySignString(this.uid, 1, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo).equals(this.mMediaHelper.getPlaySignString())) {
            this.mMediaHelper.release();
        }
        if (this.mMediaHelper.getMediaPlayer() == null) {
            this.mMediaHelper.init(new MediaHelper.MediaPlayerCallback() { // from class: com.mohen.practice.view.AnswerRectInputView.3
                @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
                public void playProgress(int progress) {
                }

                @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
                public void playProgress(int progress, int tiId, int index) {
                }

                @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
                public void playComplete() {
                    AnswerRectInputView.this.stopPlayView();
                    AnswerRectInputView.this.mMediaHelper.release();
                }

                @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
                public void playBreak() {
                    AnswerRectInputView.this.stopPlayView();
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
        this.ivPlayOperate.setImageResource(R.drawable.record_pause);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void stopPlayView() {
        this.ivRecordStatic.setVisibility(0);
        this.ivRecordSign.setVisibility(8);
        this.mAnimation.stop();
        this.ivPlayOperate.setImageResource(R.drawable.record_play);
    }

    @Override // android.widget.RadioGroup.OnCheckedChangeListener
    public void onCheckedChanged(RadioGroup arg0, int arg1) {
        if (arg1 == R.id.rbPen) {
            if (this.surface != null) {
                InkView.setMode(InkInputMode.INKING);
                this.rbPen.setChecked(true);
                return;
            }
            return;
        }
        if (arg1 != R.id.rbEraser || this.surface == null) {
            return;
        }
        InkView.setMode(InkInputMode.ERASING);
        this.rbEraser.setChecked(true);
    }

    public MediaHelper getMediaHelper() {
        return this.mMediaHelper;
    }

    public void notifyUpdatePhotoGridView() {
        if (this.mPhotoAdapter == null) {
            SubjectiveAnswerFileUtil.isCompositionType(this.mRectUnit);
            this.gvPhotos.setAdapter((ListAdapter) this.mPhotoAdapter);
        } else {
            SubjectiveAnswerFileUtil.isCompositionType(this.mRectUnit);
        }
    }

    public void updatePenEraserStatus() {
        if (InkView.getMode() == InkInputMode.INKING) {
            this.rbPen.setChecked(true);
        } else if (InkView.getMode() == InkInputMode.ERASING) {
            this.rbEraser.setChecked(true);
        }
    }

    private void judgeAnswerTypeWhenClose() {
        int answerType = this.mRectUnit.getAnswerType();
        if (answerType == 1) {
            if (this.surface.isEmpty()) {
                return;
            }
            this.mRectUnit.setAnswerType(1);
        } else if (answerType == 4) {
            this.mRectUnit.setAnswerType(4);
        } else if (answerType == 3 && new File(PracticeHelper.getAnswerAudioPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo)).exists()) {
            this.mRectUnit.setAnswerType(3);
        }
    }

    private void setBackgroundStyle() {
        int i = this.backgroundStyleSign + 1;
        this.backgroundStyleSign = i;
        int i2 = i % 5;
        if (i2 == 0) {
            this.surface.setBackgroundStyle(InkBackgroundStyle.NONE);
            this.ivSetBackgroundStyle.setImageResource(R.drawable.background_style_null);
            return;
        }
        if (i2 == 1) {
            this.surface.setBackgroundStyle(InkBackgroundStyle.LINE);
            this.ivSetBackgroundStyle.setImageResource(R.drawable.background_style_line);
            return;
        }
        if (i2 == 2) {
            this.surface.setBackgroundStyle(InkBackgroundStyle.ENGLISH);
            this.ivSetBackgroundStyle.setImageResource(R.drawable.background_style_english);
        } else if (i2 == 3) {
            this.surface.setBackgroundStyle(InkBackgroundStyle.RECTANGLE);
            this.ivSetBackgroundStyle.setImageResource(R.drawable.background_style_rectangle);
        } else {
            if (i2 != 4) {
                return;
            }
            this.surface.setBackgroundStyle(InkBackgroundStyle.MATTS);
            this.ivSetBackgroundStyle.setImageResource(R.drawable.background_style_tianzi);
        }
    }

    @Override // com.mohen.practice.adapter.AnswerPhotoAdapter.DeleteCallBack
    public void deletePhoto() {
        setNeedCombinePhoto(true);
        if (this.gvPhotos.getChildCount() == 1) {
            this.deleteStatus = false;
            this.ivDeletePhoto.setImageResource(R.drawable.photo_delete_icon_nor);
        }
    }

    public void close() {
        SubjectiveAnswerFileUtil.checkKeepAudio(this.uid, this.mRectUnit, this.practiceInfo);
        PracticeMainActivity practiceMainActivity = this.mInstance;
        if (practiceMainActivity != null) {
            PrintTiRectUnit printTiRectUnit = this.mRectUnit;
            practiceMainActivity.achieveInputLocus(printTiRectUnit, printTiRectUnit.getShowWidth(), this.mRectUnit.getShowHeight());
        }
    }

    class CombinePhotoThread extends Thread {
        private int arg;
        private Handler mHandler;
        private PrintTiRectUnit mRectUnit;
        private String practiceInfo;
        private String uid;

        public CombinePhotoThread(String uid, PrintTiRectUnit mRectUnit, String practiceInfo, Handler mHandler, int arg) {
            this.uid = uid;
            this.mRectUnit = mRectUnit;
            this.practiceInfo = practiceInfo;
            this.mHandler = mHandler;
            this.arg = arg;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            super.run();
            Looper.prepare();
        }
    }
}
