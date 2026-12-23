package com.mohen.edu.main.practice;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.ServiceConnection;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ebensz.widget.inkEditor.InkContext;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mohen.edu.main.BaseActivity;
import com.mohen.edu.main.R;
import com.mohen.edu.main.aidl.ICallback;
import com.mohen.edu.main.aidl.IHttpService;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.core.Configure;
import com.mohen.edu.main.core.DevicesModel;
import com.mohen.edu.main.database.entity.ContentParser;
import com.mohen.edu.main.database.entity.DbManager;
import com.mohen.edu.main.database.entity.NewInformationData;
import com.mohen.edu.main.response.UserInfo;
import com.mohen.edu.main.server.HttpService;
import com.mohen.edu.main.util.BitmapUtil;
import com.mohen.edu.main.util.DateUtil;
import com.mohen.edu.main.util.FileUtil;
import com.mohen.edu.main.util.PenUtils;
import com.mohen.edu.main.util.PermissionManager;
import com.mohen.edu.main.util.ProtectedEyesUtils;
import com.mohen.edu.main.util.UriUtils;
import com.mohen.edu.main.view.CloseFingerWirte;
import com.mohen.edu.main.view.CommonDialog;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.activity.SingleCropImageActivity;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.File;
import org.json.JSONArray;
import org.opencv.features2d.FeatureDetector;

/* JADX INFO: loaded from: classes.dex */
public abstract class ClassRoomTestActivity extends BaseActivity implements ScrollViewListener {
    public static final int MSG_LOAD_CHANGE_LOCUS = 1;
    public static final int MSG_LOAD_WRITE_LOCUS = 0;
    public static final int MSG_RE_LAYOUT_VIEW = 5;
    public static final int MSG_SET_PEN_COLOR = 2;
    public static final int MSG_SET_PEN_SIZE = 3;
    public static final int MSG_SHOW_PRACTICE_DELAY = 4;
    public static final String PRACTICE_DATE = "practice_date";
    public static final String PRACTICE_KEY = "practice";
    public static final String PRACTICE_OPERATE_TYPE = "practice_operate";
    public static final int _PRACTICE_CHANGE = 2;
    public static final int _PRACTICE_COMMON = 0;
    public static final int _PRACTICE_CORRECTED = 2;
    public static final int _PRACTICE_CORRET = 1;
    public static final int _PRACTICE_SUBMITED = 1;
    public static final int _PRACTICE_UNDO = 0;
    protected SelfBackgroundLayout backgroundLayout;
    protected int bitmapHeight;
    protected CloseFingerWirte cfwPractice;
    protected SelfContentLayout changeLayout;
    protected SelfContentLayout contentLayout;
    protected CommonDialog dialog;
    private IHttpService iHttpService;
    protected ImageView image;
    protected ImageView ivAnswerView;
    protected ImageView ivCommit;
    protected ImageView ivHideMark;
    protected ImageView ivPhotoCapture;
    protected ImageView ivPhotoPracticeSign;
    protected ImageView ivPracticeBack;
    protected ImageView ivScoreView;
    protected ImageView ivWriteEraser;
    protected ImageView ivWritePen;
    protected CommitModel mCommitModel;
    protected IntentFilter mFilter;
    protected LayoutInflater mInflater;
    protected DbManager mManager;
    protected WindowManager mWindowManager;
    protected MyViewGroup mvgScrollView;
    protected UserInfo myInfo;
    protected WindowManager.LayoutParams params;
    protected PracticeBoardView pbvBoardView;
    protected String practiceInfo;
    protected int practiceModel;
    protected RelativeLayout rlLeftScrollLayout;
    protected RelativeLayout rlTopToolsLayout;
    protected String selectDate;
    protected InkView selfChangeWorkspace;
    protected InkView selfWriteWorkspace;
    protected TextView tvPracticeDesc;
    protected Object useChnageWorkspace;
    protected Object useWriteWorkspace;
    protected boolean isScoreBoardOpen = false;
    protected boolean isShareBoardOpen = false;
    protected boolean isAnswerHide = false;
    protected boolean isPracticeBoardOpen = false;
    protected int practiceBoardType = 4;
    protected boolean hasCommit = false;
    protected int statusBarHeight = 0;
    protected boolean boardStatus = false;
    protected boolean submitStatus = false;
    protected final float penSize = 2.0f;
    protected int practiceViewWidth = 0;
    protected int practiceViewHeight = 0;
    protected Message msg = null;
    protected Handler mHandler = new Handler() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 0) {
                if (ClassRoomTestActivity.this.getWriteWorkspace() != null) {
                    ((InkView) ClassRoomTestActivity.this.getWriteWorkspace()).load((byte[]) message.obj);
                    ClassRoomTestActivity.this.contentLayout.requestLayout();
                    ClassRoomTestActivity.this.contentLayout.invalidate();
                    return;
                }
                return;
            }
            if (message.what == 1) {
                if (ClassRoomTestActivity.this.getChangeWorkspace() != null) {
                    ((InkView) ClassRoomTestActivity.this.getChangeWorkspace()).load((byte[]) message.obj);
                    ClassRoomTestActivity.this.changeLayout.requestLayout();
                    ClassRoomTestActivity.this.changeLayout.invalidate();
                    return;
                }
                return;
            }
            if (message.what == 2) {
                if (ClassRoomTestActivity.this.getWriteWorkspace() != null) {
                    ((InkView) ClassRoomTestActivity.this.getWriteWorkspace()).setStrokeColor(message.arg1);
                }
                if (ClassRoomTestActivity.this.getChangeWorkspace() != null) {
                    ((InkView) ClassRoomTestActivity.this.getChangeWorkspace()).setStrokeColor(message.arg1);
                    return;
                }
                return;
            }
            if (message.what == 3) {
                if (ClassRoomTestActivity.this.getWriteWorkspace() != null) {
                    ((InkView) ClassRoomTestActivity.this.getWriteWorkspace()).setStrokeWidth(message.arg1);
                }
                if (ClassRoomTestActivity.this.getChangeWorkspace() != null) {
                    ((InkView) ClassRoomTestActivity.this.getChangeWorkspace()).setStrokeWidth(message.arg1);
                    return;
                }
                return;
            }
            if (message.what == 4) {
                Log.d("johnson", "ClassRoomTestActivity MSG_SHOW_PRACTICE_DELAY~");
                ClassRoomTestActivity classRoomTestActivity = ClassRoomTestActivity.this;
                classRoomTestActivity.hideView(classRoomTestActivity.ivWritePen, ClassRoomTestActivity.this.ivWriteEraser, ClassRoomTestActivity.this.ivHideMark, ClassRoomTestActivity.this.ivAnswerView, ClassRoomTestActivity.this.ivScoreView, ClassRoomTestActivity.this.ivPhotoCapture);
                ClassRoomTestActivity.this.initCommit();
                ClassRoomTestActivity.this.initBoardInfo();
                ClassRoomTestActivity.this.hideBoard();
                ClassRoomTestActivity.this.loadDoPracticeInfoByStatus();
                ClassRoomTestActivity.this.initBroadcast();
                ClassRoomTestActivity.this.changeToPen();
                ClassRoomTestActivity classRoomTestActivity2 = ClassRoomTestActivity.this;
                classRoomTestActivity2.registerReceiver(classRoomTestActivity2.receiver, ClassRoomTestActivity.this.mFilter);
                return;
            }
            if (message.what == 5) {
                ClassRoomTestActivity.this.backgroundLayout.requestLayout();
            }
        }
    };
    protected BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.7
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            Log.d("johnson", "ClassRoomTestActivity receiver " + intent.getAction().toString());
            if (intent.getAction().equals("force commit answer to teacher") && intent.getExtras().getString("id").equals(ContentParser.parserBmpId(ClassRoomTestActivity.this.practiceInfo))) {
                Log.d("johnson", "intent id adapter for ClassRoomTestActivity~, will force commit");
                ClassRoomTestActivity.this.forceSubmit();
            }
        }
    };
    private ServiceConnection conn = new ServiceConnection() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.8
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            if (iBinder != null) {
                ClassRoomTestActivity classRoomTestActivity = ClassRoomTestActivity.this;
                classRoomTestActivity.unbindService(classRoomTestActivity.conn);
            }
            ClassRoomTestActivity.this.iHttpService = IHttpService.Stub.asInterface(iBinder);
            try {
                ClassRoomTestActivity.this.iHttpService.registorCallback(ClassRoomTestActivity.this.callback);
            } catch (RemoteException e) {
                e.printStackTrace();
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            ClassRoomTestActivity.this.iHttpService = null;
        }
    };
    private ICallback.Stub callback = new ICallback.Stub() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.9
        @Override // com.mohen.edu.main.aidl.ICallback
        public void onError(int i, String str) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onProgress(int i, int i2) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onStart(int i) throws RemoteException {
        }

        @Override // com.mohen.edu.main.aidl.ICallback
        public void onCompelete(int i, String str) throws RemoteException {
            if (i != 21) {
                return;
            }
            try {
                String str2 = ContentParser.parserBmpId(ClassRoomTestActivity.this.practiceInfo);
                JSONArray jSONArray = new JSONArray(str);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    if (str2.equalsIgnoreCase(ContentParser.parserBmpId(jSONArray.getJSONObject(i2).toString()))) {
                        ClassRoomTestActivity.this.practiceInfo = jSONArray.getJSONObject(i2).toString();
                        NewInformationData newInformationDataQueryNewInformationDataById = ClassRoomTestActivity.this.mManager.queryNewInformationDataById(str2);
                        newInformationDataQueryNewInformationDataById.setContent(ClassRoomTestActivity.this.practiceInfo);
                        ClassRoomTestActivity.this.mManager.updatePracticeRecord(newInformationDataQueryNewInformationDataById);
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    };

    abstract void exit();

    abstract void forceSubmit();

    @Override // com.mohen.edu.main.practice.ScrollViewListener
    public void onScrollEnd() {
    }

    abstract void release();

    abstract void save();

    abstract void submit();

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_class_room_test_layout);
        if (MoHenApplication.moHenSelf.getAnswerMap() != null) {
            MoHenApplication.moHenSelf.getAnswerMap().clear();
        }
        Log.d("johnson", "onCreate");
        this.myInfo = getMyInfo();
        Configure.setNowPracticeActivity(this);
        initData();
        initView();
        countView();
        this.mHandler.sendEmptyMessageDelayed(4, 500L);
    }

    protected void initData() {
        this.practiceInfo = getIntent().getStringExtra(PRACTICE_KEY);
        this.practiceModel = getIntent().getIntExtra(PRACTICE_OPERATE_TYPE, 0);
        this.selectDate = getIntent().getStringExtra(PRACTICE_DATE);
        this.mManager = DbManager.getInstance(this);
    }

    protected void initView() {
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rlLeftScrollBar);
        this.rlLeftScrollLayout = relativeLayout;
        MyViewGroup myViewGroup = (MyViewGroup) relativeLayout.findViewById(R.id.mvgScrollView);
        this.mvgScrollView = myViewGroup;
        myViewGroup.setEnable(true);
        this.rlTopToolsLayout = (RelativeLayout) findViewById(R.id.rlTopToolsBar);
        ImageView imageView = (ImageView) findViewById(R.id.ivPracticeBack);
        this.ivPracticeBack = imageView;
        imageView.setOnClickListener(this);
        this.tvPracticeDesc = (TextView) findViewById(R.id.tvPracticeDesc);
        this.cfwPractice = (CloseFingerWirte) findViewById(R.id.cfwPractice);
        this.backgroundLayout = (SelfBackgroundLayout) findViewById(R.id.backgroundLayout);
        this.contentLayout = (SelfContentLayout) findViewById(R.id.contentLayout);
        this.changeLayout = (SelfContentLayout) findViewById(R.id.changeLayout);
        this.contentLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.2
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int width = ClassRoomTestActivity.this.contentLayout.getWidth();
                int height = ClassRoomTestActivity.this.contentLayout.getHeight();
                int i = ClassRoomTestActivity.this.bitmapHeight < ClassRoomTestActivity.this.practiceViewHeight ? ClassRoomTestActivity.this.practiceViewHeight : ClassRoomTestActivity.this.bitmapHeight;
                if (width == ClassRoomTestActivity.this.practiceViewWidth && height == i) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = ClassRoomTestActivity.this.contentLayout.getLayoutParams();
                layoutParams.width = ClassRoomTestActivity.this.practiceViewWidth;
                layoutParams.height = i;
                ClassRoomTestActivity.this.contentLayout.setLayoutParams(layoutParams);
            }
        });
        this.changeLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.3
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                int width = ClassRoomTestActivity.this.changeLayout.getWidth();
                int height = ClassRoomTestActivity.this.changeLayout.getHeight();
                int i = ClassRoomTestActivity.this.bitmapHeight < ClassRoomTestActivity.this.practiceViewHeight ? ClassRoomTestActivity.this.practiceViewHeight : ClassRoomTestActivity.this.bitmapHeight;
                if (width == ClassRoomTestActivity.this.practiceViewWidth && height == i) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = ClassRoomTestActivity.this.changeLayout.getLayoutParams();
                layoutParams.width = ClassRoomTestActivity.this.practiceViewWidth;
                layoutParams.height = i;
                ClassRoomTestActivity.this.changeLayout.setLayoutParams(layoutParams);
            }
        });
        ImageView imageView2 = (ImageView) this.rlTopToolsLayout.findViewById(R.id.ivCommit);
        this.ivCommit = imageView2;
        imageView2.setOnClickListener(this);
        ImageView imageView3 = (ImageView) this.rlTopToolsLayout.findViewById(R.id.ivHideMark);
        this.ivHideMark = imageView3;
        imageView3.setOnClickListener(this);
        ImageView imageView4 = (ImageView) this.rlTopToolsLayout.findViewById(R.id.ivScoreView);
        this.ivScoreView = imageView4;
        imageView4.setOnClickListener(this);
        ImageView imageView5 = (ImageView) this.rlTopToolsLayout.findViewById(R.id.ivAnswerView);
        this.ivAnswerView = imageView5;
        imageView5.setOnClickListener(this);
        ImageView imageView6 = (ImageView) this.rlTopToolsLayout.findViewById(R.id.ivPhotoCapture);
        this.ivPhotoCapture = imageView6;
        imageView6.setOnClickListener(this);
        this.ivWritePen = (ImageView) findViewById(R.id.ivWritePen);
        this.ivWriteEraser = (ImageView) findViewById(R.id.ivWriteEraser);
        this.ivWritePen.setOnClickListener(this);
        this.ivWriteEraser.setOnClickListener(this);
        this.ivPhotoPracticeSign = (ImageView) findViewById(R.id.ivPhotoPracticeSign);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.rlTopToolsLayout.setBackgroundColor(Color.parseColor("#4cc389"));
            this.ivPracticeBack.setImageResource(R.drawable.practice_back);
            this.ivAnswerView.setImageResource(R.drawable.answer_card_board);
            this.ivPhotoPracticeSign.setImageResource(R.drawable.practice_photo_background);
            return;
        }
        if (ProtectedEyesUtils.getUIMode() == 1) {
            this.rlTopToolsLayout.setBackgroundColor(Color.parseColor("#6F6F6F"));
            this.ivPracticeBack.setImageResource(R.drawable.practice_back_eyes);
            this.ivAnswerView.setImageResource(R.drawable.answer_card_board_eyes);
            this.ivPhotoPracticeSign.setImageResource(R.drawable.practice_photo_background_eyes);
        }
    }

    private void countView() {
        Log.d("johnson", "countView");
        this.rlLeftScrollLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (ClassRoomTestActivity.this.practiceViewWidth == 0) {
                    ClassRoomTestActivity.this.practiceViewWidth = MoHenApplication.getWindowViewSize()[0] - ClassRoomTestActivity.this.rlLeftScrollLayout.getWidth();
                }
                Log.d("johnson", "count practice view width is " + ClassRoomTestActivity.this.practiceViewWidth);
            }
        });
        this.rlTopToolsLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.5
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                if (ClassRoomTestActivity.this.practiceViewHeight == 0) {
                    ClassRoomTestActivity.this.practiceViewHeight = MoHenApplication.getWindowViewSize()[1] - ClassRoomTestActivity.this.rlTopToolsLayout.getHeight();
                }
                Log.d("johnson", "count practice view height is " + ClassRoomTestActivity.this.practiceViewHeight);
            }
        });
        int identifier = getApplicationContext().getResources().getIdentifier("status_bar_height", "dimen", "android");
        if (identifier > 0) {
            this.statusBarHeight = getApplicationContext().getResources().getDimensionPixelSize(identifier);
        }
    }

    protected void initCommit() {
        CommitModel commitModel = new CommitModel(this, getMyInfo(), this.bitmapHeight, this.practiceInfo, this.practiceViewWidth, this.practiceViewHeight);
        this.mCommitModel = commitModel;
        commitModel.setSubmitListener(new CommitModel.SubmitListener() { // from class: com.mohen.edu.main.practice.ClassRoomTestActivity.6
            @Override // com.mohen.edu.main.practice.CommitModel.SubmitListener
            public void submitFail(int i, String str) {
                ClassRoomTestActivity.this.submitStatus = false;
                MoHenApplication.moHenSelf.showToast("提交答案失败：" + str);
            }

            @Override // com.mohen.edu.main.practice.CommitModel.SubmitListener
            public void submitAchieve(int i, String str) {
                ClassRoomTestActivity.this.submitStatus = false;
                MoHenApplication.moHenSelf.showToast("提交答案成功");
                ClassRoomTestActivity.this.refuseCommit();
                ClassRoomTestActivity.this.ivPhotoCapture.setEnabled(false);
                if (PracticeHelper.getPracticeType(ClassRoomTestActivity.this.practiceInfo) == 3 || !ContentParser.parserMyCorretExist(ClassRoomTestActivity.this.practiceInfo)) {
                    ClassRoomTestActivity.this.pbvBoardView.setBoardEdit(false);
                }
                ClassRoomTestActivity.this.refreshPracticeInfo();
            }
        });
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        Log.d("johnson", "ClassRoomTestActivity onResume~");
        hideAllBar();
    }

    protected void hideAllBar() {
        if (Build.VERSION.SDK_INT >= 19) {
            getWindow().getDecorView().setSystemUiVisibility(5126);
        } else {
            getWindow().getDecorView().setSystemUiVisibility(1030);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        Log.d("johnson", "onWindowFocusChanged~");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.d("johnson", "onAttachedToWindow~");
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        try {
            if (this.boardStatus) {
                hideBoard();
            }
            if (PracticeHelper.getPracticeStatus(this.practiceInfo) == 0) {
                save();
            } else {
                if (ContentParser.parserMyCorretExist(this.practiceInfo)) {
                    return;
                }
                save();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void changeToPen() {
        this.mContext.sendBroadcast(new Intent("change_to_write"));
        if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
            this.cfwPractice.setWiserSolid(false);
        }
        if (DevicesModel.isSupportInitLocus()) {
            InkContext.getInstance().setSw(false);
        }
        InkView.setMode(InkInputMode.INKING);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivWritePen.setImageResource(R.drawable.practice_pen_sel);
            this.ivWriteEraser.setImageResource(R.drawable.practice_wiper_nor);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.ivWritePen.setImageResource(R.drawable.practice_pen_sel_eyes);
            this.ivWriteEraser.setImageResource(R.drawable.practice_wiper_nor_eyes);
        }
    }

    private void changeToEraser() {
        if (MoHenApplication.moHenSelf.getFunctionSupportCapClean()) {
            this.cfwPractice.setWiserSolid(true);
        }
        if (DevicesModel.isSupportInitLocus()) {
            InkContext.getInstance().setSw(true);
        }
        InkView.setMode(InkInputMode.ERASING);
        if (ProtectedEyesUtils.getUIMode() == 0) {
            this.ivWritePen.setImageResource(R.drawable.practice_pen_nor);
            this.ivWriteEraser.setImageResource(R.drawable.practice_wiper_sel);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            this.ivWritePen.setImageResource(R.drawable.practice_pen_nor_eyes);
            this.ivWriteEraser.setImageResource(R.drawable.practice_wiper_sel_eyes);
        }
    }

    @Override // com.mohen.edu.main.practice.ScrollViewListener
    public void onScrollChanged(double d) {
        int i = (int) (((double) (this.bitmapHeight - this.practiceViewHeight)) * d);
        this.backgroundLayout.scrollTo(0, i);
        this.contentLayout.scrollTo(0, i);
        this.changeLayout.scrollTo(0, i);
    }

    @Override // com.mohen.edu.main.BaseActivity, android.view.View.OnClickListener
    public void onClick(View view) {
        super.onClick(view);
        switch (view.getId()) {
            case R.id.ivAnswerView /* 2131231215 */:
            case R.id.ivScoreView /* 2131231412 */:
                if (this.boardStatus) {
                    hideBoard();
                } else {
                    openBoard();
                }
                break;
            case R.id.ivCommit /* 2131231242 */:
                if (!this.submitStatus) {
                    submit();
                } else {
                    MoHenApplication.moHenSelf.showToast("正在提交，请勿重复操作");
                }
                break;
            case R.id.ivPhotoCapture /* 2131231354 */:
                callTakePicture();
                break;
            case R.id.ivPracticeBack /* 2131231367 */:
                exit();
                break;
            case R.id.ivWriteEraser /* 2131231464 */:
                changeToEraser();
                break;
            case R.id.ivWritePen /* 2131231465 */:
                changeToPen();
                break;
        }
    }

    protected void loadDoPracticeInfoByStatus() {
        int practiceStatus = PracticeHelper.getPracticeStatus(this.practiceInfo);
        int practiceType = PracticeHelper.getPracticeType(this.practiceInfo);
        refuseCommit();
        int i = this.practiceModel;
        if (i != 0) {
            if (i == 1) {
                if (ContentParser.parserMyCorretExist(this.practiceInfo)) {
                    if (practiceType == 1) {
                        needShowView(this.ivWritePen, this.ivWriteEraser, this.ivScoreView);
                        loadResource();
                        loadOtherLocus();
                        loadMyChange();
                        refuseCommit();
                        setPenColorMessage(Color.parseColor("#FFA213"));
                        setPenSizeMessage();
                        this.pbvBoardView.setInfo(0, 2, this.practiceInfo, this.myInfo, this.practiceModel, true, false, null, false);
                        openBoard();
                        return;
                    }
                    if (practiceType == 2) {
                        needShowView(this.ivScoreView);
                        loadChangePhoto();
                        loadMyChange();
                        refuseCommit();
                        setPenColorMessage(Color.parseColor("#FFA213"));
                        setPenSizeMessage();
                        this.pbvBoardView.setInfo(0, 2, this.practiceInfo, this.myInfo, this.practiceModel, true, false, null, false);
                        openBoard();
                        return;
                    }
                    return;
                }
                if (practiceType == 1) {
                    needShowView(this.ivWritePen, this.ivWriteEraser, this.ivScoreView);
                    loadResource();
                    loadOtherLocus();
                    if (new File(ContentParser.getMyCorretPath(this.practiceInfo, getMyInfo().getUserId())).exists()) {
                        loadMyChange();
                    } else {
                        addInitChangeWorkspace();
                    }
                    allowCommit();
                    setPenColorMessage(Color.parseColor("#FFA213"));
                    setPenSizeMessage();
                    this.pbvBoardView.setInfo(0, 12, this.practiceInfo, this.myInfo, this.practiceModel, false, false, null, false);
                    openBoard();
                    return;
                }
                if (practiceType == 2) {
                    needShowView(this.ivWritePen, this.ivWriteEraser, this.ivScoreView);
                    loadChangePhoto();
                    if (new File(ContentParser.getMyCorretPath(this.practiceInfo, getMyInfo().getUserId())).exists()) {
                        loadMyChange();
                    } else {
                        addInitChangeWorkspace();
                    }
                    allowCommit();
                    setPenColorMessage(Color.parseColor("#FFA213"));
                    setPenSizeMessage();
                    this.pbvBoardView.setInfo(0, 12, this.practiceInfo, this.myInfo, this.practiceModel, false, false, null, false);
                    openBoard();
                    return;
                }
                return;
            }
            return;
        }
        if (practiceStatus == 0) {
            if (practiceType == 1) {
                needShowView(this.ivWritePen, this.ivWriteEraser);
                loadResource();
                loadMyLocus();
                setPenColorMessage(-16777216);
                setPenSizeMessage();
                allowCommit();
                return;
            }
            if (practiceType == 2) {
                needShowView(this.ivPhotoCapture);
                loadMyPhoto();
                setPenColorMessage(-16777216);
                setPenSizeMessage();
                allowCommit();
                return;
            }
            if (practiceType != 3) {
                return;
            }
            needShowView(this.ivWritePen, this.ivWriteEraser, this.ivAnswerView);
            loadResource();
            addInitWriteWorkspace();
            this.pbvBoardView.setInfo(6, 6, this.practiceInfo, this.myInfo, this.practiceModel, false, false, null, false);
            openBoard();
            loadObjectiveCacheAnswer();
            setPenColorMessage(-16777216);
            setPenSizeMessage();
            allowCommit();
            return;
        }
        if (practiceStatus == 1) {
            if (practiceType == 1) {
                needShowView(this.ivWritePen, this.ivWriteEraser);
                loadResource();
                loadMyLocus();
                setPenColorMessage(-16777216);
                setPenSizeMessage();
                return;
            }
            if (practiceType == 2) {
                loadMyPhoto();
                setPenColorMessage(-16777216);
                setPenSizeMessage();
                return;
            } else {
                if (practiceType != 3) {
                    return;
                }
                needShowView(this.ivWritePen, this.ivWriteEraser, this.ivAnswerView);
                loadResource();
                this.pbvBoardView.setInfo(6, 6, this.practiceInfo, this.myInfo, this.practiceModel, true, false, null, false);
                openBoard();
                loadObjectiveCacheAnswer();
                this.pbvBoardView.setBoardEdit(false);
                setPenColorMessage(-16777216);
                setPenSizeMessage();
                return;
            }
        }
        if (practiceStatus != 2) {
            return;
        }
        if (practiceType == 1) {
            needShowView(this.ivWritePen, this.ivWriteEraser, this.ivScoreView);
            loadResource();
            loadMyLocus();
            loadOtherChange();
            setPenColorMessage(-16777216);
            setPenSizeMessage();
            this.pbvBoardView.setInfo(9, 1, this.practiceInfo, this.myInfo, this.practiceModel, true, false, null, false);
            openBoard();
            return;
        }
        if (practiceType == 2) {
            needShowView(this.ivScoreView);
            loadMyPhoto();
            loadOtherChange();
            setPenColorMessage(-16777216);
            setPenSizeMessage();
            this.pbvBoardView.setInfo(0, 3, this.practiceInfo, this.myInfo, this.practiceModel, true, false, null, false);
            openBoard();
            return;
        }
        if (practiceType != 3) {
            return;
        }
        needShowView(this.ivWritePen, this.ivWriteEraser, this.ivAnswerView);
        loadResource();
        setPenColorMessage(-16777216);
        setPenSizeMessage();
        this.pbvBoardView.setInfo(6, 6, this.practiceInfo, this.myInfo, this.practiceModel, true, false, null, false);
        openBoard();
        this.pbvBoardView.setBoardEdit(false);
    }

    protected void loadResource() {
        if (new File(ContentParser.getQuestionSourcePath(this.practiceInfo, getMyInfo().getUserId())).exists()) {
            Bitmap bitmapTransferPracticeBitmap = BitmapUtil.transferPracticeBitmap(ContentParser.getQuestionSourcePath(this.practiceInfo, getMyInfo().getUserId()), this.practiceViewWidth);
            Log.d("johnson", "load bitmap height is " + bitmapTransferPracticeBitmap.getHeight());
            int height = bitmapTransferPracticeBitmap.getHeight();
            this.bitmapHeight = height;
            CommitModel commitModel = this.mCommitModel;
            if (commitModel != null) {
                commitModel.updateBitmapHeight(height);
            }
            this.backgroundLayout.updateSize(this.bitmapHeight, this.practiceViewWidth, this.practiceViewHeight);
            this.contentLayout.updateSize(this.bitmapHeight, this.practiceViewWidth, this.practiceViewHeight);
            this.changeLayout.updateSize(this.bitmapHeight, this.practiceViewWidth, this.practiceViewHeight);
            this.mvgScrollView.setScrollBarHeight((int) (Math.pow(this.practiceViewHeight, 2.0d) / ((double) this.bitmapHeight)), 2, this.practiceViewHeight);
            this.mvgScrollView.setScrollChangeListener(this);
            this.image = new ImageView(this);
            this.image.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
            this.image.setScaleType(ImageView.ScaleType.FIT_START);
            this.image.setImageBitmap(bitmapTransferPracticeBitmap);
            this.backgroundLayout.addView(this.image);
            this.ivPhotoPracticeSign.setVisibility(8);
            return;
        }
        MoHenApplication.moHenSelf.showToast("不能完成测试，未获取到试图图片");
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0050  */
    protected void loadMyPhoto() {
        Bitmap bitmapDecodeResource;
        if (!new File(ContentParser.getPracticeRealCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId())).exists()) {
            bitmapDecodeResource = null;
        } else if (ProtectedEyesUtils.getUIMode() == 0) {
            bitmapDecodeResource = BitmapFactory.decodeFile(ContentParser.getPracticeRealCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            bitmapDecodeResource = BitmapUtil.convert2Gray(BitmapFactory.decodeFile(ContentParser.getPracticeRealCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId())));
        } else {
            bitmapDecodeResource = null;
        }
        if (bitmapDecodeResource == null) {
            bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.photo_practice_default);
            this.ivPhotoPracticeSign.setVisibility(0);
        } else {
            this.ivPhotoPracticeSign.setVisibility(8);
        }
        SelfBackgroundLayout selfBackgroundLayout = this.backgroundLayout;
        int i = this.practiceViewHeight;
        selfBackgroundLayout.updateSize(i, this.practiceViewWidth, i);
        SelfContentLayout selfContentLayout = this.contentLayout;
        int i2 = this.practiceViewHeight;
        selfContentLayout.updateSize(i2, this.practiceViewWidth, i2);
        SelfContentLayout selfContentLayout2 = this.changeLayout;
        int i3 = this.practiceViewHeight;
        selfContentLayout2.updateSize(i3, this.practiceViewWidth, i3);
        this.image = new ImageView(this);
        this.image.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.image.setScaleType(ImageView.ScaleType.FIT_START);
        this.image.setImageBitmap(bitmapDecodeResource);
        this.backgroundLayout.addView(this.image);
        this.mHandler.sendEmptyMessageDelayed(5, 200L);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0050  */
    protected void loadChangePhoto() {
        Bitmap bitmapDecodeResource;
        if (!new File(ContentParser.getPracticeCorretPhotoPath(this.practiceInfo, getMyInfo().getUserId())).exists()) {
            bitmapDecodeResource = null;
        } else if (ProtectedEyesUtils.getUIMode() == 0) {
            bitmapDecodeResource = BitmapFactory.decodeFile(ContentParser.getPracticeCorretPhotoPath(this.practiceInfo, getMyInfo().getUserId()));
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            bitmapDecodeResource = BitmapUtil.convert2Gray(BitmapFactory.decodeFile(ContentParser.getPracticeCorretPhotoPath(this.practiceInfo, getMyInfo().getUserId())));
        } else {
            bitmapDecodeResource = null;
        }
        if (bitmapDecodeResource == null) {
            bitmapDecodeResource = BitmapFactory.decodeResource(getResources(), R.drawable.photo_practice_default);
        }
        int height = bitmapDecodeResource.getHeight();
        this.bitmapHeight = height;
        this.backgroundLayout.updateSize(height, this.practiceViewWidth, this.practiceViewHeight);
        this.contentLayout.updateSize(this.bitmapHeight, this.practiceViewWidth, this.practiceViewHeight);
        this.changeLayout.updateSize(this.bitmapHeight, this.practiceViewWidth, this.practiceViewHeight);
        this.image = new ImageView(this);
        this.image.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        this.image.setScaleType(ImageView.ScaleType.FIT_START);
        this.image.setImageBitmap(bitmapDecodeResource);
        this.backgroundLayout.addView(this.image);
        this.ivPhotoPracticeSign.setVisibility(8);
        this.mHandler.sendEmptyMessageDelayed(5, 200L);
    }

    protected void loadMyLocus() {
        try {
            if (FileUtil.getBytesFromFile(ContentParser.getMyLocusPath(this.practiceInfo, getMyInfo().getUserId())) == null) {
                addInitWriteWorkspace();
            } else if (InkView.isMohenLocus(ContentParser.getMyLocusPath(this.practiceInfo, getMyInfo().getUserId()))) {
                InkView inkView = new InkView(this);
                this.selfWriteWorkspace = inkView;
                inkView.setUserId(getMyInfo().getUserId());
                this.contentLayout.addView(this.selfWriteWorkspace);
                setWriteWorkspace(this.selfWriteWorkspace);
                this.selfWriteWorkspace.load(ContentParser.getMyLocusPath(this.practiceInfo, getMyInfo().getUserId()));
                PenUtils.setPenStrokeSize(this.selfWriteWorkspace);
            } else {
                InkView inkView2 = new InkView(this);
                this.selfWriteWorkspace = inkView2;
                inkView2.setUserId(getMyInfo().getUserId());
                this.contentLayout.addView(this.selfWriteWorkspace);
                setWriteWorkspace(this.selfWriteWorkspace);
                this.selfWriteWorkspace.load(ContentParser.getMyLocusPath(this.practiceInfo, getMyInfo().getUserId()));
                PenUtils.setPenStrokeSize(this.selfWriteWorkspace);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void loadOtherLocus() {
        try {
            if (FileUtil.getBytesFromFile(ContentParser.getOtherLocusPath(this.practiceInfo, getMyInfo().getUserId())) == null) {
                return;
            }
            if (InkView.isMohenLocus(ContentParser.getOtherLocusPath(this.practiceInfo, getMyInfo().getUserId()))) {
                Log.d("johnson", "new HandwritingSurfaceView~");
                InkView inkView = new InkView(this);
                this.selfWriteWorkspace = inkView;
                inkView.setUserId(getMyInfo().getUserId());
                this.contentLayout.addView(this.selfWriteWorkspace);
                setWriteWorkspace(this.selfWriteWorkspace);
                this.selfWriteWorkspace.load(ContentParser.getOtherLocusPath(this.practiceInfo, getMyInfo().getUserId()));
                PenUtils.setPenStrokeSize(this.selfWriteWorkspace);
            } else {
                InkView inkView2 = new InkView(this);
                this.selfWriteWorkspace = inkView2;
                inkView2.setUserId(getMyInfo().getUserId());
                this.contentLayout.addView(this.selfWriteWorkspace);
                setWriteWorkspace(this.selfWriteWorkspace);
                this.selfWriteWorkspace.load(ContentParser.getOtherLocusPath(this.practiceInfo, getMyInfo().getUserId()));
                PenUtils.setPenStrokeSize(this.selfWriteWorkspace);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void loadMyChange() {
        try {
            if (FileUtil.getBytesFromFile(ContentParser.getMyCorretPath(this.practiceInfo, getMyInfo().getUserId())) == null) {
                return;
            }
            if (InkView.isMohenLocus(ContentParser.getMyCorretPath(this.practiceInfo, getMyInfo().getUserId()))) {
                InkView inkView = new InkView(this);
                this.selfChangeWorkspace = inkView;
                inkView.setUserId(getMyInfo().getUserId());
                this.changeLayout.addView(this.selfChangeWorkspace);
                setChangeWorkspace(this.selfChangeWorkspace);
                this.selfChangeWorkspace.load(ContentParser.getMyCorretPath(this.practiceInfo, getMyInfo().getUserId()));
                PenUtils.setPenStrokeSize(this.selfChangeWorkspace);
            } else {
                InkView inkView2 = new InkView(this);
                this.selfChangeWorkspace = inkView2;
                inkView2.setUserId(getMyInfo().getUserId());
                this.changeLayout.addView(this.selfChangeWorkspace);
                setChangeWorkspace(this.selfChangeWorkspace);
                this.selfChangeWorkspace.load(ContentParser.getMyCorretPath(this.practiceInfo, getMyInfo().getUserId()));
                PenUtils.setPenStrokeSize(this.selfChangeWorkspace);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void loadOtherChange() {
        try {
            if (FileUtil.getBytesFromFile(ContentParser.getOtherCorretPath(this.practiceInfo, getMyInfo().getUserId())) == null) {
                return;
            }
            if (InkView.isMohenLocus(ContentParser.getOtherCorretPath(this.practiceInfo, getMyInfo().getUserId()))) {
                InkView inkView = new InkView(this);
                this.selfChangeWorkspace = inkView;
                inkView.setUserId(getMyInfo().getUserId());
                this.changeLayout.addView(this.selfChangeWorkspace);
                setChangeWorkspace(this.selfChangeWorkspace);
                this.selfChangeWorkspace.load(ContentParser.getOtherCorretPath(this.practiceInfo, getMyInfo().getUserId()));
                PenUtils.setPenStrokeSize(this.selfChangeWorkspace);
            } else {
                InkView inkView2 = new InkView(this);
                this.selfChangeWorkspace = inkView2;
                inkView2.setUserId(getMyInfo().getUserId());
                this.changeLayout.addView(this.selfChangeWorkspace);
                setChangeWorkspace(this.selfChangeWorkspace);
                this.selfChangeWorkspace.load(ContentParser.getOtherCorretPath(this.practiceInfo, getMyInfo().getUserId()));
                PenUtils.setPenStrokeSize(this.selfChangeWorkspace);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    protected void loadObjectiveCacheAnswer() {
        if (new File(ContentParser.getAnswerTotalLocus(this.practiceInfo)).exists()) {
            this.pbvBoardView.loadObjectiveCacheAnswer(ContentParser.getAnswerTotalLocus(this.practiceInfo));
        }
    }

    protected void addInitWriteWorkspace() {
        InkView inkView = new InkView(this);
        this.selfWriteWorkspace = inkView;
        inkView.setUserId(getMyInfo().getUserId());
        PenUtils.setPenStrokeSize(this.selfWriteWorkspace);
        this.contentLayout.addView(this.selfWriteWorkspace);
        setWriteWorkspace(this.selfWriteWorkspace);
        setPenColorMessage(-16777216);
        setPenSizeMessage();
    }

    protected void addInitChangeWorkspace() {
        InkView inkView = new InkView(this);
        this.selfChangeWorkspace = inkView;
        inkView.setUserId(getMyInfo().getUserId());
        PenUtils.setPenStrokeSize(this.selfChangeWorkspace);
        this.contentLayout.addView(this.selfChangeWorkspace);
        setChangeWorkspace(this.selfChangeWorkspace);
        setPenColorMessage(Color.parseColor("#FFA213"));
        setPenSizeMessage();
    }

    protected void hideView(Object... objArr) {
        for (Object obj : objArr) {
            if (obj instanceof View) {
                ((View) obj).setVisibility(8);
            }
        }
    }

    protected void needShowView(Object... objArr) {
        for (Object obj : objArr) {
            if (obj instanceof View) {
                ((View) obj).setVisibility(0);
            }
        }
    }

    protected Object getWriteWorkspace() {
        return this.useWriteWorkspace;
    }

    protected void setWriteWorkspace(Object obj) {
        this.useWriteWorkspace = obj;
    }

    protected Object getChangeWorkspace() {
        return this.useChnageWorkspace;
    }

    protected void setChangeWorkspace(Object obj) {
        this.useChnageWorkspace = obj;
    }

    protected byte[] getWriteContent() {
        byte[] strokeData = ((InkView) getWriteWorkspace()).getStrokeData();
        return strokeData == null ? new byte[0] : strokeData;
    }

    protected byte[] getChangeContent() {
        if (getChangeWorkspace() == null) {
            return new byte[0];
        }
        byte[] strokeData = ((InkView) getChangeWorkspace()).getStrokeData();
        return strokeData == null ? new byte[0] : strokeData;
    }

    protected void initBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction("force commit answer to teacher");
    }

    protected void initBoardInfo() {
        Log.d("johnson", "ClassRoomTestActivity initBoardInfo~");
        this.mWindowManager = (WindowManager) this.mContext.getSystemService("window");
        this.params = new WindowManager.LayoutParams();
        if (Build.VERSION.SDK_INT >= 26) {
            this.params.type = 2038;
        } else {
            this.params.type = FeatureDetector.PYRAMID_STAR;
        }
        this.params.flags = 40;
        this.params.format = -3;
        int i = MoHenApplication.getWindowScreenSize()[0];
        if (i <= 1280) {
            this.params.width = 397;
        } else if (i <= 2000) {
            this.params.width = 595;
        } else {
            this.params.width = 743;
        }
        this.params.height = this.practiceViewHeight;
        this.params.gravity = 17;
        WindowManager.LayoutParams layoutParams = this.params;
        layoutParams.x = this.practiceViewWidth - layoutParams.width;
        if (DevicesModel.getDeviceStyle() == 24) {
            this.params.y = 30;
        } else {
            this.params.y = MoHenApplication.getWindowScreenSize()[1] - this.practiceViewHeight;
        }
        if (DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37) {
            this.params.x += 75;
            this.params.y -= 85;
        }
        Log.d("johnson", "params x = " + this.params.x + ", params y = " + this.params.y);
        this.params.alpha = 1.0f;
        PracticeBoardView practiceBoardView = new PracticeBoardView(this.mContext);
        this.pbvBoardView = practiceBoardView;
        this.mWindowManager.addView(practiceBoardView, this.params);
        this.boardStatus = true;
        setBoardViewInfo();
    }

    protected void openBoard() {
        WindowManager windowManager = this.mWindowManager;
        if (windowManager == null || this.boardStatus) {
            return;
        }
        windowManager.addView(this.pbvBoardView, this.params);
        this.boardStatus = true;
        this.ivAnswerView.setImageResource(R.drawable.answer_card_board_sel);
        this.ivScoreView.setImageResource(R.drawable.score_board_sel);
    }

    protected void hideBoard() {
        WindowManager windowManager = this.mWindowManager;
        if (windowManager == null || !this.boardStatus) {
            return;
        }
        windowManager.removeView(this.pbvBoardView);
        this.boardStatus = false;
        this.ivAnswerView.setImageResource(R.drawable.answer_card_board_nor);
        this.ivScoreView.setImageResource(R.drawable.score_board_nor);
    }

    protected void allowCommit() {
        this.ivCommit.setEnabled(true);
        this.ivCommit.setImageResource(R.drawable.practice_commit_nor);
    }

    protected void refuseCommit() {
        this.ivCommit.setEnabled(false);
        this.ivCommit.setImageResource(R.drawable.practice_commit_sel);
    }

    protected void setBoardViewInfo() {
        int practiceType = PracticeHelper.getPracticeType(this.practiceInfo);
        int practiceStatus = PracticeHelper.getPracticeStatus(this.practiceInfo);
        if (practiceType == 1 || practiceType == 2 || practiceType != 3) {
            return;
        }
        if (practiceStatus == 0) {
            PracticeBoardView practiceBoardView = this.pbvBoardView;
            String str = this.practiceInfo;
            practiceBoardView.setInfo(6, 6, str, this.myInfo, PracticeHelper.getPracticeType(str), false, false, null, false);
        } else if (practiceStatus == 1) {
            PracticeBoardView practiceBoardView2 = this.pbvBoardView;
            String str2 = this.practiceInfo;
            practiceBoardView2.setInfo(6, 6, str2, this.myInfo, PracticeHelper.getPracticeType(str2), true, false, null, false);
        }
    }

    protected void callTakePicture() {
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        intent.addCategory("android.intent.category.DEFAULT");
        File file = new File(ContentParser.getPracticeCaptureTempPath(this.practiceInfo, getMyInfo().getUserId()));
        if (!file.exists()) {
            file.delete();
        }
        intent.putExtra("output", UriUtils.getUri(this.mContext, intent, file));
        intent.putExtra("return-data", false);
        ((BaseActivity) this.mContext).startActivityForResult(intent, 0);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        if (i2 != -1) {
            if (i2 == 0 && DevicesModel.getDeviceStyle() == 1 && i == 1 && intent != null && intent.getExtras() != null) {
                madeScaleBitmap();
                setCapturePhoto(ContentParser.getPracticeRealCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()));
                removeTemp();
                return;
            }
            return;
        }
        if (i != 0) {
            if (i == 1) {
                if (intent != null) {
                    madeScaleBitmap();
                    setCapturePhoto(ContentParser.getPracticeRealCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()));
                    removeTemp();
                    return;
                }
                return;
            }
            if (i == 101) {
                madeScaleBitmap();
                setCapturePhoto(ContentParser.getPracticeRealCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()));
                removeTemp();
                return;
            }
            return;
        }
        if (DevicesModel.getDeviceStyle() == 5 || DevicesModel.getDeviceStyle() == 26 || DevicesModel.getDeviceStyle() == 27 || DevicesModel.getDeviceStyle() == 16 || DevicesModel.getDeviceStyle() == 21 || DevicesModel.getDeviceStyle() == 9 || DevicesModel.getDeviceStyle() == 22 || DevicesModel.getDeviceStyle() == 18 || DevicesModel.getDeviceStyle() == 7 || DevicesModel.getDeviceStyle() == 6 || DevicesModel.getDeviceStyle() == 8 || DevicesModel.getDeviceStyle() == 28 || DevicesModel.getDeviceStyle() == 37 || DevicesModel.getDeviceStyle() == 31 || DevicesModel.getDeviceStyle() == 34 || DevicesModel.getDeviceStyle() == 17 || DevicesModel.getDeviceStyle() == 19 || DevicesModel.getDeviceStyle() == 20 || DevicesModel.getDeviceStyle() == 29 || DevicesModel.getDeviceStyle() == 30 || DevicesModel.getDeviceStyle() == 11 || DevicesModel.getDeviceStyle() == 23 || DevicesModel.getDeviceStyle() == 32 || DevicesModel.getDeviceStyle() == 36 || DevicesModel.getDeviceStyle() == 40 || DevicesModel.getDeviceStyle() == 45 || DevicesModel.getDeviceStyle() == 47 || DevicesModel.getDeviceStyle() == 33 || DevicesModel.getDeviceStyle() == 42 || DevicesModel.getDeviceStyle() == 46 || DevicesModel.getDeviceStyle() == 43 || DevicesModel.getDeviceStyle() == 49 || DevicesModel.getDeviceStyle() == 48) {
            Intent intent2 = new Intent(this, (Class<?>) SingleCropImageActivity.class);
            intent2.putExtra("path", ContentParser.getPracticeCaptureTempPath(this.practiceInfo, getMyInfo().getUserId()));
            intent2.putExtra("savePath", ContentParser.getPracticeCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()));
            startActivityForResult(intent2, 101);
            return;
        }
        cropImageUri();
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0026  */
    protected void setCapturePhoto(String str) {
        Bitmap bitmapConvert2Gray;
        if (!new File(str).exists()) {
            bitmapConvert2Gray = null;
        } else if (ProtectedEyesUtils.getUIMode() == 0) {
            bitmapConvert2Gray = BitmapUtil.convertToBitmap(str);
        } else if (ProtectedEyesUtils.getUIMode() == 1) {
            bitmapConvert2Gray = BitmapUtil.convert2Gray(BitmapUtil.convertToBitmap(str));
        } else {
            bitmapConvert2Gray = null;
        }
        if (bitmapConvert2Gray == null) {
            this.image.setImageResource(R.drawable.photo_practice_default);
            BitmapUtil.saveDrawableResource(this.mContext, ContentParser.getPracticeRealCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()), R.drawable.photo_practice_default);
            return;
        }
        int height = bitmapConvert2Gray.getHeight();
        this.bitmapHeight = height;
        this.backgroundLayout.updateSize(height, this.practiceViewWidth, this.practiceViewHeight);
        this.contentLayout.updateSize(this.bitmapHeight, this.practiceViewWidth, this.practiceViewHeight);
        this.changeLayout.updateSize(this.bitmapHeight, this.practiceViewWidth, this.practiceViewHeight);
        this.image.setImageBitmap(bitmapConvert2Gray);
        this.image.requestLayout();
        this.backgroundLayout.requestLayout();
        this.image.invalidate();
        this.backgroundLayout.invalidate();
        this.ivPhotoPracticeSign.setVisibility(8);
    }

    protected void cropImageUri() {
        Intent intent = new Intent("com.android.camera.action.CROP");
        Uri uri = UriUtils.getUri(this.mContext, intent, new File(ContentParser.getPracticeCaptureTempPath(this.practiceInfo, getMyInfo().getUserId())));
        Uri uri2 = UriUtils.getUri(this.mContext, intent, new File(ContentParser.getPracticeCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId())));
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", PdfBoolean.TRUE);
        intent.putExtra("scale", true);
        intent.putExtra("output", uri2);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        startActivityForResult(intent, 1);
    }

    protected void madeScaleBitmap() {
        FileUtil.saveByteToFile(BitmapUtil.compressBitmap(BitmapUtil.getScaleBitmap(ContentParser.getPracticeCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()), BitmapUtil.get_DEF_PHOTO_WIDTH(), BitmapUtil.get_DEF_PHOTO_HEIGHT())), ContentParser.getPracticeRealCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()));
    }

    protected void removeTemp() {
        File file = new File(ContentParser.getPracticeCaptureTempPath(this.practiceInfo, getMyInfo().getUserId()));
        if (file.exists()) {
            file.delete();
        }
        File file2 = new File(ContentParser.getPracticeCapturePhotoPath(this.practiceInfo, getMyInfo().getUserId()));
        if (file2.exists()) {
            file2.delete();
        }
    }

    protected void loadWriteLocusMessage(byte[] bArr) {
        Message message = new Message();
        this.msg = message;
        message.what = 0;
        this.msg.obj = bArr;
        this.mHandler.sendMessageDelayed(this.msg, 200L);
    }

    protected void loadChangeLocusMessage(byte[] bArr) {
        Message message = new Message();
        this.msg = message;
        message.what = 1;
        this.msg.obj = bArr;
        this.mHandler.sendMessageDelayed(this.msg, 200L);
    }

    protected void setPenColorMessage(int i) {
        Message message = new Message();
        this.msg = message;
        message.what = 2;
        this.msg.arg1 = i;
        this.mHandler.sendMessageDelayed(this.msg, 200L);
    }

    protected void setPenSizeMessage() {
        Message message = new Message();
        this.msg = message;
        message.what = 3;
        this.msg.arg1 = (int) PenUtils.getPenWidth();
        this.mHandler.sendMessageDelayed(this.msg, 200L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshPracticeInfo() {
        Intent serviceIntent = PermissionManager.getServiceIntent(this.mContext);
        serviceIntent.putExtra("cmd", Configure.transferUrl("ClassSpace"));
        serviceIntent.putExtra("mode", Configure.transferUrl("getMyDoc"));
        serviceIntent.putExtra("key", Configure.transferUrl(getMyInfo().getUserKey()));
        serviceIntent.putExtra("rid", Configure.transferUrl(Configure.getRandomString()));
        serviceIntent.putExtra("type", Configure.transferUrl(LatexConstant.Num_4));
        serviceIntent.putExtra("top", LatexConstant.Num_0);
        serviceIntent.putExtra("date", Configure.transferUrl(DateUtil.transferDateOfYear(this.selectDate) + ""));
        serviceIntent.putExtra(HttpService.KEY_SERVICE_TYPE, 21);
        bindService(serviceIntent, this.conn, 1);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        PracticeBoardView practiceBoardView;
        super.onDestroy();
        try {
            WindowManager windowManager = this.mWindowManager;
            if (windowManager == null || (practiceBoardView = this.pbvBoardView) == null) {
                return;
            }
            windowManager.removeViewImmediate(practiceBoardView);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
