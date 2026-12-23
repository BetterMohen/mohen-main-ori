package com.mohen.practice.activity;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import com.itextpdf.text.pdf.PdfBoolean;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.MoHenPractice;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.adapter.DragAdapter;
import com.mohen.practice.adapter.ScoreInfoAdapter;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.MediaHelper;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.common.AnswerRectClickAuth;
import com.mohen.practice.crop.CropImage;
import com.mohen.practice.crop.CropImageView;
import com.mohen.practice.entity.AnswerRectBean;
import com.mohen.practice.entity.BatchPhotoHistory;
import com.mohen.practice.entity.GridItem;
import com.mohen.practice.entity.PaperCorrectQuestionUnit;
import com.mohen.practice.entity.PaperCorrectRectUnit;
import com.mohen.practice.entity.PracticeDbManager;
import com.mohen.practice.entity.PracticeLimitTimeEntity;
import com.mohen.practice.entity.PracticeUnit;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.entity.PrintTiUnit;
import com.mohen.practice.layout.DynamicPracticeAnswerAreaLayout;
import com.mohen.practice.layout.DynamicPracticeAttachFileLayout;
import com.mohen.practice.layout.DynamicPracticeCorrectLayout;
import com.mohen.practice.layout.DynamicPracticeMultiLayout;
import com.mohen.practice.layout.DynamicPracticePhotoAnswerLayout;
import com.mohen.practice.listener.ScrollViewListener;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.CommonUriUtils;
import com.mohen.practice.utils.DateUtil;
import com.mohen.practice.utils.PracticePermissionManager;
import com.mohen.practice.utils.QuestionBankHelper;
import com.mohen.practice.utils.SubjectiveAnswerFileUtil;
import com.mohen.practice.utils.TimeUtils;
import com.mohen.practice.view.AnswerRectSubjectiveView;
import com.mohen.practice.view.AttachView;
import com.mohen.practice.view.ChoiceAlertDialog;
import com.mohen.practice.view.CommonProgressDialog;
import com.mohen.practice.view.DragGridView;
import com.mohen.practice.view.PracticeMyScrollView;
import com.mohen.practice.view.PracticeMyViewGroup;
import com.mohen.practice.view.SmallCommonDialog;
import com.tianshaokai.mathkeyboard.utils.LatexUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class PracticeMainActivity extends BaseAppcompatActivity implements View.OnClickListener, ScrollViewListener, PracticeMyScrollView.OnScrollListener, DragGridView.GridViewCallback {
    public static final String BROADCAST_REQUEST_MORE_TEST = "broadcast_request_more_test";
    public static final String BROADCAST_SUBMIT_SUCCESS_ACTION = "broadcast_submit_success_action";
    public static final int MIN_WIDTH = 800;
    public static final int _CORRECT_HALF_RIGHT = 1;
    public static final int _CORRECT_RIGHT = 0;
    public static final int _CORRECT_WRONG = 2;
    public static final int _NO_CORRECT = -1;
    public static final int _NO_RIGHT_ANSWER = -2;
    public static Bitmap cropImage;
    protected List<List<Object>> allAnswerRectList;
    protected List<AttachView> attachViews;
    protected ImageView btnSubmit;
    protected Button btnXiuFuAnswer;
    protected FrameLayout cfwMainWorkspace;
    protected AnswerRectSubjectiveView curLongClickSubjective;
    protected RectF deleteRect;
    protected SmallCommonDialog dialog;
    protected DynamicPracticeAnswerAreaLayout dplAnswerAreaLayout;
    protected DynamicPracticeAttachFileLayout dplAttachAreaLayout;
    protected DynamicPracticeCorrectLayout dplCorrectLayout;
    protected DynamicPracticeMultiLayout dplMultiLayout;
    protected DynamicPracticePhotoAnswerLayout dplPhotoAnswerLayout;
    protected ImageView ivAnswerSwitch;
    protected ImageView ivArrowLeft;
    protected ImageView ivArrowRight;
    protected ImageView ivBack;
    protected ImageView ivBatchPhoto;
    protected ImageView ivBatchSeprate;
    protected ImageView ivBox;
    protected ImageView ivCaptureAnswerCard;
    protected ImageView ivEraser;
    protected ImageView ivExpand;
    protected ImageView ivInput;
    protected ImageView ivPen;
    protected ImageView ivPenSeprate;
    protected ImageView ivPhoto;
    protected ImageView ivPhotoCapture;
    protected ImageView ivRecord;
    protected ImageView ivScoreInfo;
    protected ImageView ivScoreInfoIcon;
    protected ImageView ivSwitchModel;
    protected LinearLayout llBatchDownUp;
    protected LinearLayout llBatchPhotoOperation;
    protected LinearLayout llOperationLayout;
    protected ListView lvScoreInfo;
    protected ChoiceAlertDialog mChoiceDialog;
    protected PrintTiRectUnit mCurrentRectUnit;
    protected DragAdapter mDragAdapter;
    protected DragGridView mDragGridView;
    protected IntentFilter mFilter;
    protected PracticeMainActivity mInstance;
    protected PracticeDbManager mManager;
    protected MediaHelper mMediaHelper;
    protected QuestionBankHelper mQuestionBankHelper;
    protected ScoreInfoAdapter mScoreInfoAdapter;
    protected CommonProgressDialog mSubmitDialog;
    protected TimeUtils mTimeUtils;
    protected PracticeMyViewGroup mvgScrollView;
    protected String photoPath;
    protected String practiceInfo;
    protected boolean rePhoto;
    protected PracticeMyScrollView realScrollView;
    protected RelativeLayout rlAutoArea;
    protected RelativeLayout rlBox;
    protected RelativeLayout rlClearArea;
    protected RelativeLayout rlDownArea;
    protected RelativeLayout rlOperationArea;
    protected RelativeLayout rlPracticeLayout;
    protected RelativeLayout rlRebackArea;
    protected RelativeLayout rlRightArea;
    protected RelativeLayout rlRightMirrorArea;
    protected LinearLayout rlScoreInfoArea;
    protected RelativeLayout rlTopTitleArea;
    protected RelativeLayout rlUpArea;
    protected String selectDate;
    public Mode selectMode;
    protected String tempUUID;
    protected TextView tvGetScore;
    protected TextView tvPracticeTitle;
    protected TextView tvRemindTime;
    protected TextView tvScorePercent;
    protected TextView tvTotalScore;
    private String path = Environment.getExternalStorageDirectory() + "/mohen/practice/";
    protected int actualScrollViewHeight = 0;
    protected List<PracticeUnit> units = new ArrayList();
    protected int practiceStatus = 0;
    protected int practiceStyle = 0;
    protected String answerFileCfg = "";
    protected boolean showLocusThrumb = true;
    protected List<PaperCorrectRectUnit> correctRectUnits = new ArrayList();
    protected List<HashMap<String, Object>> dataSourceList = new ArrayList();
    protected List<AnswerRectBean> answerRectAreas = new ArrayList();
    protected List<BatchPhotoHistory> batchHistroys = new ArrayList();
    protected boolean rightAreaShowStatus = true;
    protected int curScreenScroll = 0;
    protected boolean hasInitAnswerLocation = false;
    protected boolean showSource = true;
    protected boolean isSubmiting = false;
    protected PracticeLimitTimeEntity entity = null;
    protected int limitTime = 0;
    protected boolean isInitAnswerRectClick = false;
    protected boolean isInitLatex = false;
    protected String[] storagePermission = {"android.permission.WRITE_EXTERNAL_STORAGE", "android.permission.READ_EXTERNAL_STORAGE"};
    protected BroadcastReceiver receiver = new BroadcastReceiver() { // from class: com.mohen.practice.activity.PracticeMainActivity.2
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent.getAction().equals("force commit answer to teacher")) {
                if (intent.getExtras().getString("id").equals(PracticeHelper.getPracticeId(PracticeMainActivity.this.practiceInfo))) {
                    PracticeMainActivity.this.forceCommit();
                }
            } else if (intent.getAction().equals("auto create answer commit")) {
                Log.d("johnson", "debug broadcast commit receive");
                PracticeMainActivity.this.debugSaveAnswer();
            }
        }
    };

    public enum Mode {
        UNDEFINE,
        PEN,
        ERASER,
        EXPAND,
        INPUT,
        RECORD,
        PHOTO
    }

    abstract void addAttachLayout();

    abstract void addCorrectLayout();

    abstract void addUnitView(boolean showBySource);

    abstract void autoSetBatchPhoto();

    abstract void clearBatchPhoto();

    abstract void debugSaveAnswer();

    abstract void exit();

    abstract void forceCommit();

    abstract void forcePictureAnswerDown();

    abstract void forcePictureAnswerUp();

    abstract void hideRightArea(boolean manual);

    abstract void loadObjectiveInfoIfSupport();

    abstract void loadPractice();

    abstract void loadScoreInfo();

    abstract void lockAllAnswer();

    @Override // com.mohen.practice.listener.ScrollViewListener
    public void onScrollEnd() {
    }

    abstract void rebackBatchPhoto();

    abstract void saveAnswer();

    abstract void saveObjectiveAnswer();

    public void showAllScreen() {
    }

    abstract void showRightArea(boolean manual);

    abstract void submit();

    abstract void swtichViewMode(boolean sourceMode);

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        setContentView(R.layout.practice_main_layout);
        Log.d("johnson", "PracticeMainActivity onCreate~");
        this.mInstance = this;
        initSubmitProgressDialog();
        initBroadcast();
        initView();
        initData();
        initResource();
        initMediaHelper();
        this.mQuestionBankHelper = new QuestionBankHelper(this);
        if (Config.closeWrite) {
            this.selectMode = Mode.EXPAND;
        } else {
            this.selectMode = Mode.PEN;
        }
    }

    protected void initMediaHelper() {
        MediaHelper mediaHelper = MediaHelper.getInstance();
        this.mMediaHelper = mediaHelper;
        mediaHelper.init(new MediaHelper.MediaPlayerCallback() { // from class: com.mohen.practice.activity.PracticeMainActivity.1
            @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
            public void playBreak() {
            }

            @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
            public void playComplete() {
            }

            @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
            public void playProgress(int progress) {
            }

            @Override // com.mohen.practice.cfg.MediaHelper.MediaPlayerCallback
            public void playProgress(int progress, int tiId, int index) {
                PracticeMainActivity.this.updateAttachView(progress, tiId, index);
            }
        });
    }

    protected void initBroadcast() {
        IntentFilter intentFilter = new IntentFilter();
        this.mFilter = intentFilter;
        intentFilter.addAction("force commit answer to teacher");
        this.mFilter.addAction("auto create answer commit");
    }

    protected void initSubmitProgressDialog() {
        CommonProgressDialog commonProgressDialog = new CommonProgressDialog(this);
        this.mSubmitDialog = commonProgressDialog;
        commonProgressDialog.setTitle("提示");
        this.mSubmitDialog.setMessage("正在打包答案提交，请稍候...");
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        showAllScreen();
        registerReceiver(this.receiver, this.mFilter);
    }

    protected void initData() {
        ChoiceAlertDialog choiceAlertDialogCreateDialog = ChoiceAlertDialog.createDialog(this, true);
        this.mChoiceDialog = choiceAlertDialogCreateDialog;
        choiceAlertDialogCreateDialog.initView();
        String stringExtra = getIntent().getStringExtra("info");
        this.practiceInfo = stringExtra;
        this.limitTime = PracticeHelper.parserLimitTime(stringExtra);
        this.allAnswerRectList = new ArrayList();
        this.mManager = PracticeDbManager.getInstance(this);
        if (PracticeHelper.isSubmitPractice(this.practiceInfo)) {
            if (PracticeHelper.isExistCorrect(this.practiceInfo)) {
                this.practiceStatus = 2;
            } else {
                this.practiceStatus = 1;
            }
        } else {
            this.practiceStatus = 0;
        }
        if (this.practiceStatus != 0) {
            this.btnSubmit.setEnabled(false);
            if (MyApplication.getUiMode() == 0) {
                this.btnSubmit.setImageResource(R.drawable.test_manager_submited);
            } else if (MyApplication.getUiMode() == 1) {
                this.btnSubmit.setImageResource(R.drawable.test_manager_submited_eyes);
            }
            hideDoPracticeOperation();
        }
        this.selectDate = DateUtil.getCurrentDate();
        this.tvPracticeTitle.setText(MyApplication.getPracticeTitle());
    }

    protected void initView() {
        this.tvPracticeTitle = (TextView) findViewById(R.id.tvPracticeTitle);
        this.rlTopTitleArea = (RelativeLayout) findViewById(R.id.rlTopTitleArea);
        if (MyApplication.getUiMode() == 0) {
            this.rlTopTitleArea.setBackgroundColor(getResources().getColor(R.color.practice_top_title_color));
        } else if (MyApplication.getUiMode() == 1) {
            this.rlTopTitleArea.setBackgroundColor(getResources().getColor(R.color.practice_top_title_color_eyes));
        }
        PracticeMyViewGroup practiceMyViewGroup = (PracticeMyViewGroup) findViewById(R.id.mvgScrollView);
        this.mvgScrollView = practiceMyViewGroup;
        practiceMyViewGroup.setEnable(false);
        PracticeMyScrollView practiceMyScrollView = (PracticeMyScrollView) findViewById(R.id.realScrollView);
        this.realScrollView = practiceMyScrollView;
        practiceMyScrollView.setOnScrollListener(this);
        this.cfwMainWorkspace = (FrameLayout) findViewById(R.id.cfwMainWorkspace);
        this.dplMultiLayout = (DynamicPracticeMultiLayout) findViewById(R.id.dplMainLayout);
        this.dplAnswerAreaLayout = (DynamicPracticeAnswerAreaLayout) findViewById(R.id.dplAnswerAreaLayout);
        this.dplAttachAreaLayout = (DynamicPracticeAttachFileLayout) findViewById(R.id.dplAttachAreaLayout);
        this.dplPhotoAnswerLayout = (DynamicPracticePhotoAnswerLayout) findViewById(R.id.dplPhotoAnswerLayout);
        this.dplCorrectLayout = (DynamicPracticeCorrectLayout) findViewById(R.id.dplCorrectLayout);
        this.rlScoreInfoArea = (LinearLayout) findViewById(R.id.rlScoreInfoArea);
        this.btnSubmit = (ImageView) findViewById(R.id.btnSubmit);
        if (MyApplication.getUiMode() == 0) {
            this.btnSubmit.setImageResource(R.drawable.test_manager_submit);
        } else if (MyApplication.getUiMode() == 1) {
            this.btnSubmit.setImageResource(R.drawable.test_manager_submit_eyes);
        }
        this.btnSubmit.setOnClickListener(this);
        Button button = (Button) findViewById(R.id.btnXiuFuAnswer);
        this.btnXiuFuAnswer = button;
        button.setOnClickListener(this);
        this.ivPen = (ImageView) findViewById(R.id.ivPen);
        this.ivEraser = (ImageView) findViewById(R.id.ivEraser);
        this.ivPenSeprate = (ImageView) findViewById(R.id.ivPenSperate);
        this.ivExpand = (ImageView) findViewById(R.id.ivExpand);
        this.ivInput = (ImageView) findViewById(R.id.ivInput);
        this.ivRecord = (ImageView) findViewById(R.id.ivRecord);
        this.ivPhoto = (ImageView) findViewById(R.id.ivPhoto);
        this.ivBatchPhoto = (ImageView) findViewById(R.id.ivBatchPhoto);
        this.ivBatchSeprate = (ImageView) findViewById(R.id.ivBatchSperate);
        this.ivCaptureAnswerCard = (ImageView) findViewById(R.id.ivCaptureAnswerCard);
        this.ivPen.setOnClickListener(this);
        this.ivEraser.setOnClickListener(this);
        this.ivExpand.setOnClickListener(this);
        this.ivInput.setOnClickListener(this);
        this.ivRecord.setOnClickListener(this);
        this.ivPhoto.setOnClickListener(this);
        this.ivBatchPhoto.setOnClickListener(this);
        this.ivCaptureAnswerCard.setOnClickListener(this);
        this.ivScoreInfo = (ImageView) findViewById(R.id.ivScoreInfo);
        if (MyApplication.getUiMode() == 0) {
            this.ivScoreInfo.setImageResource(R.drawable.score_info_sel);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivScoreInfo.setImageResource(R.drawable.score_info_sel_eyes);
        }
        this.ivScoreInfo.setOnClickListener(this);
        this.tvGetScore = (TextView) findViewById(R.id.tvGetScore);
        if (MyApplication.getUiMode() == 0) {
            this.tvGetScore.setTextColor(getResources().getColor(R.color.practice_get_score_color));
        } else if (MyApplication.getUiMode() == 1) {
            this.tvGetScore.setTextColor(getResources().getColor(R.color.practice_get_score_color_eyes));
        }
        this.tvTotalScore = (TextView) findViewById(R.id.tvTotalScore);
        this.tvScorePercent = (TextView) findViewById(R.id.tvScorePercent);
        if (MyApplication.getUiMode() == 0) {
            this.tvScorePercent.setTextColor(getResources().getColor(R.color.practice_get_score_percent_color));
        } else if (MyApplication.getUiMode() == 1) {
            this.tvScorePercent.setTextColor(getResources().getColor(R.color.practice_get_score_percent_color_eyes));
        }
        this.lvScoreInfo = (ListView) findViewById(R.id.lvScoreInfo);
        this.ivScoreInfoIcon = (ImageView) findViewById(R.id.ivScoreInfoIcon);
        this.ivBack = (ImageView) findViewById(R.id.ivPracticeBack);
        if (MyApplication.getUiMode() == 0) {
            this.ivBack.setImageResource(R.drawable.test_manager_back);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivBack.setImageResource(R.drawable.test_manager_back_eyes);
        }
        this.ivBack.setOnClickListener(this);
        this.tvRemindTime = (TextView) findViewById(R.id.tvRemindTime);
        ImageView imageView = (ImageView) findViewById(R.id.ivPhotoCapture);
        this.ivPhotoCapture = imageView;
        imageView.setOnClickListener(this);
        ImageView imageView2 = (ImageView) findViewById(R.id.ivAnswerSwitch);
        this.ivAnswerSwitch = imageView2;
        imageView2.setOnClickListener(this);
        this.ivAnswerSwitch.setImageResource(R.drawable.submit_answer_switch_nor);
        DragGridView dragGridView = (DragGridView) findViewById(R.id.dragGridView);
        this.mDragGridView = dragGridView;
        dragGridView.setCallback(this);
        this.rlPracticeLayout = (RelativeLayout) findViewById(R.id.rlPracticeLayout);
        this.llOperationLayout = (LinearLayout) findViewById(R.id.llOperationLayout);
        this.rlBox = (RelativeLayout) findViewById(R.id.rlBox);
        this.ivBox = (ImageView) findViewById(R.id.ivBox);
        RelativeLayout relativeLayout = (RelativeLayout) findViewById(R.id.rlRightArea);
        this.rlRightArea = relativeLayout;
        relativeLayout.setClipChildren(true);
        this.rlRightMirrorArea = (RelativeLayout) findViewById(R.id.rlRightMirrorArea);
        this.rlOperationArea = (RelativeLayout) findViewById(R.id.rlOperation);
        this.llBatchPhotoOperation = (LinearLayout) findViewById(R.id.llBatchPhotoOperation);
        this.llBatchDownUp = (LinearLayout) findViewById(R.id.llBatchDownUp);
        RelativeLayout relativeLayout2 = (RelativeLayout) findViewById(R.id.rlAutoArea);
        this.rlAutoArea = relativeLayout2;
        relativeLayout2.setOnClickListener(this);
        RelativeLayout relativeLayout3 = (RelativeLayout) findViewById(R.id.rlRebackArea);
        this.rlRebackArea = relativeLayout3;
        relativeLayout3.setOnClickListener(this);
        RelativeLayout relativeLayout4 = (RelativeLayout) findViewById(R.id.rlClearArea);
        this.rlClearArea = relativeLayout4;
        relativeLayout4.setOnClickListener(this);
        this.ivArrowLeft = (ImageView) findViewById(R.id.ivArrowLeft);
        this.ivArrowRight = (ImageView) findViewById(R.id.ivArrowRight);
        this.ivArrowLeft.setOnClickListener(this);
        this.ivArrowRight.setOnClickListener(this);
        this.rlDownArea = (RelativeLayout) findViewById(R.id.rlDownArea);
        this.rlUpArea = (RelativeLayout) findViewById(R.id.rlUpArea);
        this.rlDownArea.setOnClickListener(this);
        this.rlUpArea.setOnClickListener(this);
        ImageView imageView3 = (ImageView) findViewById(R.id.ivSwitchModel);
        this.ivSwitchModel = imageView3;
        imageView3.setOnClickListener(this);
        if (MyApplication.getUiMode() == 0) {
            this.ivSwitchModel.setImageResource(R.drawable.mode_source_ti);
        } else if (MyApplication.getUiMode() == 1) {
            this.ivSwitchModel.setImageResource(R.drawable.mode_source_ti_eyes);
        }
        if (Config.closeWrite) {
            this.ivPen.setVisibility(8);
            this.ivEraser.setVisibility(8);
        } else {
            this.ivPen.setVisibility(0);
            this.ivEraser.setVisibility(0);
        }
        this.ivCaptureAnswerCard.setVisibility(8);
    }

    protected void hideDoPracticeOperation() {
        this.ivBatchPhoto.setVisibility(8);
        this.ivBatchSeprate.setVisibility(8);
        this.ivPhoto.setVisibility(8);
        this.ivRecord.setVisibility(8);
        this.ivInput.setVisibility(8);
        this.ivExpand.setVisibility(8);
        this.ivPenSeprate.setVisibility(8);
        this.ivPen.setVisibility(8);
        this.ivEraser.setVisibility(8);
        this.ivCaptureAnswerCard.setVisibility(8);
    }

    protected void initResource() {
        int size = MoHenPractice.getBitmaps().size();
        int width = Integer.MIN_VALUE;
        for (int i = 0; i < size; i++) {
            if (width < MoHenPractice.getBitmaps().get(i).getWidth()) {
                width = MoHenPractice.getBitmaps().get(i).getWidth();
            }
        }
        MyApplication.setPracticeScale(width);
        for (int i2 = 0; i2 < size; i2++) {
            this.units.add(new PracticeUnit(i2, MoHenPractice.getBitmaps().get(i2), (int) (MoHenPractice.getBitmaps().get(i2).getWidth() * MyApplication.getPracticeScale()), (int) (MoHenPractice.getBitmaps().get(i2).getHeight() * MyApplication.getPracticeScale()), (int) (MoHenPractice.getBitmaps().get(i2).getWidth() * MyApplication.getPracticeScale()), (int) (MoHenPractice.getBitmaps().get(i2).getHeight() * MyApplication.getPracticeScale()), ""));
        }
    }

    public void initLatex() {
        if (this.isInitLatex) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 23 && ContextCompat.checkSelfPermission(this, this.storagePermission[0]) != 0) {
            ActivityCompat.requestPermissions(this, this.storagePermission, 100);
        } else {
            LatexUtil.init(this, this.path);
        }
        this.isInitLatex = true;
    }

    protected PaperCorrectRectUnit getCurPaperCorrectRectUnit(List<PaperCorrectQuestionUnit> questionUints, int bigId, int rectId, int sid) {
        PaperCorrectRectUnit paperCorrectRectUnit = null;
        for (int i = 0; i < questionUints.size(); i++) {
            if (questionUints.get(i).getId() == bigId) {
                for (int i2 = 0; i2 < questionUints.get(i).getmRectUnits().size(); i2++) {
                    if (rectId == questionUints.get(i).getmRectUnits().get(i2).getRectId() && sid == questionUints.get(i).getmRectUnits().get(i2).getSid()) {
                        paperCorrectRectUnit = questionUints.get(i).getmRectUnits().get(i2);
                    }
                }
            }
        }
        return (paperCorrectRectUnit != null || questionUints.size() == 0 || questionUints.get(0).getmRectUnits().size() == 0) ? paperCorrectRectUnit : questionUints.get(0).getmRectUnits().get(0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.btnSubmit) {
            submit();
            return;
        }
        if (view.getId() == R.id.ivPracticeBack) {
            finish();
            return;
        }
        if (view.getId() == R.id.btnPen) {
            InkView.setMode(InkInputMode.INKING);
            return;
        }
        if (view.getId() == R.id.btnEraser) {
            InkView.setMode(InkInputMode.ERASING);
            return;
        }
        if (view.getId() == R.id.btnTransfer || view.getId() == R.id.btnThrumb || view.getId() == R.id.ivPhotoCapture) {
            return;
        }
        if (view.getId() == R.id.ivScoreInfo) {
            if (this.rlScoreInfoArea.getVisibility() == 0) {
                this.rlScoreInfoArea.setVisibility(8);
                if (MyApplication.getUiMode() == 0) {
                    this.ivScoreInfo.setImageResource(R.drawable.score_info_nor);
                    return;
                } else {
                    if (MyApplication.getUiMode() == 1) {
                        this.ivScoreInfo.setImageResource(R.drawable.score_info_nor_eyes);
                        return;
                    }
                    return;
                }
            }
            if (this.rlScoreInfoArea.getVisibility() == 8) {
                this.rlScoreInfoArea.setVisibility(0);
                if (MyApplication.getUiMode() == 0) {
                    this.ivScoreInfo.setImageResource(R.drawable.score_info_sel);
                    return;
                } else {
                    if (MyApplication.getUiMode() == 1) {
                        this.ivScoreInfo.setImageResource(R.drawable.score_info_sel_eyes);
                        return;
                    }
                    return;
                }
            }
            return;
        }
        if (view.getId() == R.id.ivAnswerSwitch) {
            boolean z = !this.showLocusThrumb;
            this.showLocusThrumb = z;
            if (z) {
                this.ivAnswerSwitch.setImageResource(R.drawable.submit_answer_switch_nor);
            } else {
                this.ivAnswerSwitch.setImageResource(R.drawable.submit_answer_switch_sel);
            }
            List<PrintTiUnit> list = MoHenPractice.parserTiInfo(MoHenPractice.getmExam(), this.answerFileCfg);
            List<PaperCorrectQuestionUnit> list2 = PracticeHelper.parserPaperCorrectResult(this.practiceInfo);
            for (int i = 0; i < this.allAnswerRectList.size(); i++) {
                for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                    if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                        if (this.showLocusThrumb) {
                            ((AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2)).iShouldDo(this.selectMode, this.answerFileCfg);
                        } else {
                            PaperCorrectRectUnit curPaperCorrectRectUnit = getCurPaperCorrectRectUnit(list2, list.get(i).getRectUnits().get(i2).getTiId(), list.get(i).getRectUnits().get(i2).getRectId(), list.get(i).getRectUnits().get(i2).getSid());
                            ((AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2)).loadCorrectFromTeacher(curPaperCorrectRectUnit.getCorrectLocus(), curPaperCorrectRectUnit.getHint());
                        }
                    }
                }
            }
            return;
        }
        if (view.getId() == R.id.ivPen) {
            changeMode(Mode.PEN);
            return;
        }
        if (view.getId() == R.id.ivEraser) {
            changeMode(Mode.ERASER);
            return;
        }
        if (view.getId() == R.id.ivExpand) {
            initAnswerRectClick();
            changeMode(Mode.EXPAND);
            return;
        }
        if (view.getId() == R.id.ivInput) {
            initLatex();
            changeMode(Mode.INPUT);
            return;
        }
        if (view.getId() == R.id.ivRecord) {
            initAnswerRectClick();
            changeMode(Mode.RECORD);
            return;
        }
        if (view.getId() == R.id.ivPhoto) {
            changeMode(Mode.PHOTO);
            return;
        }
        if (view.getId() == R.id.ivBatchPhoto) {
            changeMode(Mode.PHOTO);
            Intent intent = new Intent(this, (Class<?>) PortraitPhotoActivity.class);
            intent.putExtra("type", 0);
            startActivityForResult(intent, 11);
            return;
        }
        if (view.getId() == R.id.ivCaptureAnswerCard) {
            changeMode(Mode.PHOTO);
            Intent intent2 = new Intent(this, (Class<?>) PortraitPhotoActivity.class);
            intent2.putExtra("type", 1);
            startActivityForResult(intent2, 11);
            return;
        }
        if (view.getId() == R.id.rlAutoArea) {
            autoSetBatchPhoto();
            return;
        }
        if (view.getId() == R.id.rlRebackArea) {
            rebackBatchPhoto();
            return;
        }
        if (view.getId() == R.id.rlClearArea) {
            clearBatchPhoto();
            return;
        }
        if (view.getId() == R.id.ivArrowLeft) {
            showRightArea(true);
            return;
        }
        if (view.getId() == R.id.ivArrowRight) {
            hideRightArea(true);
            return;
        }
        if (view.getId() == R.id.rlDownArea) {
            forcePictureAnswerDown();
            return;
        }
        if (view.getId() == R.id.rlUpArea) {
            forcePictureAnswerUp();
            return;
        }
        if (view.getId() == R.id.ivSwitchModel) {
            if (this.practiceStatus == 2) {
                Toast.makeText(this, "已批改过的试题不允许切换", 0).show();
                return;
            }
            if (this.hasInitAnswerLocation) {
                if (this.showSource) {
                    this.showSource = false;
                    swtichViewMode(false);
                    if (MyApplication.getUiMode() == 0) {
                        this.ivSwitchModel.setImageResource(R.drawable.mode_answer_card);
                        return;
                    } else {
                        if (MyApplication.getUiMode() == 1) {
                            this.ivSwitchModel.setImageResource(R.drawable.mode_answer_card_eyes);
                            return;
                        }
                        return;
                    }
                }
                this.showSource = true;
                swtichViewMode(true);
                if (MyApplication.getUiMode() == 0) {
                    this.ivSwitchModel.setImageResource(R.drawable.mode_source_ti);
                    return;
                } else {
                    if (MyApplication.getUiMode() == 1) {
                        this.ivSwitchModel.setImageResource(R.drawable.mode_source_ti_eyes);
                        return;
                    }
                    return;
                }
            }
            Toast.makeText(this, "正在切换模式，请稍候再操作...", 0).show();
        }
    }

    protected void refreshScrollBar() {
        this.mvgScrollView.post(new Runnable() { // from class: com.mohen.practice.activity.PracticeMainActivity.3
            @Override // java.lang.Runnable
            public void run() {
                PracticeMainActivity practiceMainActivity = PracticeMainActivity.this;
                practiceMainActivity.actualScrollViewHeight = practiceMainActivity.mvgScrollView.getHeight();
                PracticeMainActivity.this.mvgScrollView.setScrollBarHeight((int) (Math.pow(PracticeMainActivity.this.actualScrollViewHeight, 2.0d) / ((double) PracticeMainActivity.this.dplMultiLayout.getTotalHeight())), PracticeMainActivity.this.actualScrollViewHeight);
            }
        });
    }

    public void initAnswerRectClick() {
        if (this.isInitAnswerRectClick) {
            return;
        }
        AnswerRectClickAuth.release();
        AnswerRectClickAuth.init(this, this.mInstance);
        this.isInitAnswerRectClick = true;
    }

    @Override // com.mohen.practice.listener.ScrollViewListener
    public void onScrollChanged(double scrollPercent) {
        int totalHeight = (int) (((double) (this.dplMultiLayout.getTotalHeight() - this.actualScrollViewHeight)) * scrollPercent);
        this.dplMultiLayout.scrollTo(0, totalHeight);
        this.dplAnswerAreaLayout.scrollTo(0, totalHeight);
        this.dplPhotoAnswerLayout.scrollTo(0, totalHeight);
        this.dplCorrectLayout.scrollTo(0, totalHeight);
    }

    @Override // com.mohen.practice.view.PracticeMyScrollView.OnScrollListener
    public void onScroll(int scrollY) {
        this.curScreenScroll = scrollY;
        double d = scrollY;
        int totalHeight = this.dplMultiLayout.getTotalHeight();
        int i = this.actualScrollViewHeight;
        this.mvgScrollView.scrollToBar(-((int) (((double) (i - ((int) (Math.pow(i, 2.0d) / ((double) this.dplMultiLayout.getTotalHeight()))))) * (d / ((double) (totalHeight - i))))));
    }

    public void callTakePicture(PrintTiRectUnit mRectUnit, boolean rePhoto, String path) {
        if (AnswerRectClickAuth.isOpenStatus()) {
            AnswerRectClickAuth.remove();
        }
        this.mCurrentRectUnit = mRectUnit;
        this.rePhoto = rePhoto;
        this.photoPath = path;
        PracticePermissionManager.checkPhotoPermission(this, new PracticePermissionManager.PermissionManagerCallback() { // from class: com.mohen.practice.activity.PracticeMainActivity.4
            @Override // com.mohen.practice.utils.PracticePermissionManager.PermissionManagerCallback
            public void goOnDirect() {
                PracticeMainActivity.this.execuetTakePhoto();
            }
        });
    }

    protected void execuetTakePhoto() {
        if (MyApplication.getDeviceStyle() == 43) {
            this.tempUUID = Config.getRandomString();
            File file = new File(PracticeHelper.getLocalTempPhotoPath(this.tempUUID));
            if (!file.exists()) {
                file.delete();
            }
            Intent intent = new Intent(this, (Class<?>) M10PhotoActivity.class);
            intent.putExtra(JSONDataFlag.JSON_FLAG_FILENAME, file.getPath());
            intent.putExtra("requestCode", 100);
            startActivityForResult(intent, 100);
            return;
        }
        Intent intent2 = new Intent();
        intent2.setAction("android.media.action.IMAGE_CAPTURE");
        intent2.addCategory("android.intent.category.DEFAULT");
        this.tempUUID = Config.getRandomString();
        File file2 = new File(PracticeHelper.getLocalTempPhotoPath(this.tempUUID));
        if (!file2.exists()) {
            file2.delete();
        }
        intent2.putExtra("output", CommonUriUtils.getUri(this, intent2, file2));
        intent2.putExtra("return-data", false);
        startActivityForResult(intent2, 100);
    }

    private void cropImageUri() {
        Intent intent = new Intent("com.android.camera.action.CROP");
        Uri uri = CommonUriUtils.getUri(this, intent, new File(PracticeHelper.getLocalTempPhotoPath(this.tempUUID)));
        Uri uri2 = CommonUriUtils.getUri(this, intent, new File(PracticeHelper.getAnswerPhotoPath(MyApplication.getUserId(), this.mCurrentRectUnit.getTiId(), this.mCurrentRectUnit.getRectId(), this.mCurrentRectUnit.getSid(), this.practiceInfo)));
        intent.setDataAndType(uri, "image/*");
        intent.putExtra("crop", PdfBoolean.TRUE);
        intent.putExtra("output", uri2);
        intent.putExtra("return-data", false);
        intent.putExtra("outputFormat", Bitmap.CompressFormat.JPEG.toString());
        intent.putExtra("noFaceDetection", true);
        startActivityForResult(intent, 1);
    }

    public void callGetPicture(PrintTiRectUnit mRectUnit) {
        this.mCurrentRectUnit = mRectUnit;
        CropImage.activity().setGuidelines(CropImageView.Guidelines.ON).setCropShape(CropImageView.CropShape.RECTANGLE).setCropMenuCropButtonTitle("Done").setRequestedSize(400, 400).setImageCallback(new CropImage.ImageCallback() { // from class: com.mohen.practice.activity.PracticeMainActivity.5
            @Override // com.mohen.practice.crop.CropImage.ImageCallback
            public void setImage(Bitmap image) {
                PracticeMainActivity.cropImage = image;
            }
        }).start(this, 0);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        if (requestCode == 203 && resultCode == -1) {
            String answerPhotoPath = PracticeHelper.getAnswerPhotoPath(MyApplication.getUserId(), this.mCurrentRectUnit.getTiId(), this.mCurrentRectUnit.getRectId(), this.mCurrentRectUnit.getSid(), this.practiceInfo);
            Bitmap bitmap = cropImage;
            if (bitmap != null) {
                BitmapUtil.savePracticeBitmap(answerPhotoPath, bitmap, this.mCurrentRectUnit.getWidth(), 800);
                achieveCapturePhoto();
                if (cropImage.isRecycled()) {
                    return;
                }
                cropImage.recycle();
                return;
            }
            return;
        }
        if (requestCode == 11) {
            List<BatchPhotoHistory> list = this.batchHistroys;
            if (list != null) {
                list.clear();
            }
            loadBatchResource();
            return;
        }
        if (requestCode == 0) {
            cropImageUri();
            return;
        }
        if (requestCode == 1) {
            achieveCapturePhoto();
            return;
        }
        if (requestCode != 100) {
            if (requestCode == 101) {
                achieveCapturePhoto();
            }
        } else {
            Intent intent = new Intent(this, (Class<?>) SingleCropImageActivity.class);
            intent.putExtra("path", PracticeHelper.getLocalTempPhotoPath(this.tempUUID));
            intent.putExtra("savePath", PracticeHelper.getAnswerPhotoPath(MyApplication.getUserId(), this.mCurrentRectUnit.getTiId(), this.mCurrentRectUnit.getRectId(), this.mCurrentRectUnit.getSid(), this.practiceInfo));
            startActivityForResult(intent, 101);
        }
    }

    protected void loadBatchResource() {
        this.rlRightArea.setVisibility(0);
        File file = new File(PracticeHelper.BATCH_METE);
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles.length == 0) {
                this.rlRightArea.setVisibility(8);
                return;
            }
            this.dataSourceList.clear();
            for (int i = 0; i < fileArrListFiles.length; i++) {
                HashMap<String, Object> map = new HashMap<>();
                map.put("item_image", new GridItem(fileArrListFiles[i].getPath()));
                map.put("item_text", Integer.toString(i));
                this.dataSourceList.add(map);
            }
            DragAdapter dragAdapter = this.mDragAdapter;
            if (dragAdapter == null) {
                DragAdapter dragAdapter2 = new DragAdapter(this, this.dataSourceList);
                this.mDragAdapter = dragAdapter2;
                this.mDragGridView.setAdapter((ListAdapter) dragAdapter2);
                this.mDragGridView.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.mohen.practice.activity.PracticeMainActivity.6
                    @Override // android.widget.AdapterView.OnItemClickListener
                    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                    }
                });
                return;
            }
            dragAdapter.updateData(this.dataSourceList);
        }
    }

    private void achieveCapturePhoto() {
        File file = new File(PracticeHelper.TEMP_PHOTO_METE);
        if (file.listFiles().length != 0) {
            for (File file2 : file.listFiles()) {
                file2.delete();
            }
        }
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    int tiId = answerRectSubjectiveView.getmRectUnit().getTiId();
                    int rectId = answerRectSubjectiveView.getmRectUnit().getRectId();
                    int sid = answerRectSubjectiveView.getmRectUnit().getSid();
                    if (this.mCurrentRectUnit.getTiId() == tiId && this.mCurrentRectUnit.getRectId() == rectId && this.mCurrentRectUnit.getSid() == sid) {
                        if (answerRectSubjectiveView.getmRectUnit().getCost() == 0) {
                            answerRectSubjectiveView.getmRectUnit().setCost(PracticeHelper.rectSpendTime());
                        }
                        answerRectSubjectiveView.setPhotoThrumb(PracticeHelper.getAnswerPhotoPath(MyApplication.getUserId(), this.mCurrentRectUnit.getTiId(), this.mCurrentRectUnit.getRectId(), this.mCurrentRectUnit.getSid(), this.practiceInfo));
                        answerRectSubjectiveView.requestFocus();
                        SubjectiveAnswerFileUtil.checkKeepPhoto(MyApplication.getUserId(), this.mCurrentRectUnit, this.practiceInfo);
                    }
                }
            }
        }
    }

    public void achieveInputLocus(PrintTiRectUnit mRectUnit, int width, int height) {
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    int tiId = answerRectSubjectiveView.getmRectUnit().getTiId();
                    int rectId = answerRectSubjectiveView.getmRectUnit().getRectId();
                    int sid = answerRectSubjectiveView.getmRectUnit().getSid();
                    if (mRectUnit.getTiId() == tiId && mRectUnit.getRectId() == rectId && mRectUnit.getSid() == sid) {
                        if (SubjectiveAnswerFileUtil.isExistAnswer(MyApplication.getUserId(), mRectUnit, this.practiceInfo)) {
                            int answerFileType = SubjectiveAnswerFileUtil.getAnswerFileType(this, MyApplication.getUserId(), mRectUnit, this.practiceInfo);
                            if (answerFileType == 3) {
                                if (answerRectSubjectiveView.getmRectUnit().getCost() == 0) {
                                    answerRectSubjectiveView.getmRectUnit().setCost(PracticeHelper.rectSpendTime());
                                }
                                answerRectSubjectiveView.setRecordSign(PracticeHelper.getAnswerAudioPath(MyApplication.getUserId(), mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), this.practiceInfo));
                            } else if (answerFileType == 2) {
                                if (answerRectSubjectiveView.getmRectUnit().getCost() == 0) {
                                    answerRectSubjectiveView.getmRectUnit().setCost(PracticeHelper.rectSpendTime());
                                }
                                answerRectSubjectiveView.setSurfaceThrumb(PracticeHelper.getAnswerExpandLocusThrumb(MyApplication.getUserId(), mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), this.practiceInfo));
                                answerRectSubjectiveView.requestLayout();
                            }
                        } else {
                            answerRectSubjectiveView.clearSurfaceThrumb();
                        }
                    }
                }
            }
        }
        closeInputIfExist();
    }

    public void setFocus(PrintTiRectUnit mRectUnit) {
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    int tiId = answerRectSubjectiveView.getmRectUnit().getTiId();
                    int rectId = answerRectSubjectiveView.getmRectUnit().getRectId();
                    int sid = answerRectSubjectiveView.getmRectUnit().getSid();
                    if (mRectUnit.getTiId() == tiId && mRectUnit.getRectId() == rectId && mRectUnit.getSid() == sid) {
                        answerRectSubjectiveView.setFocusable(true);
                        answerRectSubjectiveView.setFocusableInTouchMode(true);
                        answerRectSubjectiveView.requestFocus();
                    }
                }
            }
        }
    }

    public void updateAttachView(int progress, int tiId, int index) {
        for (int i = 0; i < this.attachViews.size(); i++) {
            if (index == this.attachViews.get(i).getCurEntity().getId() && tiId == this.attachViews.get(i).getCurEntity().getTiId()) {
                this.attachViews.get(i).updateAudioProgress(progress);
            } else {
                this.attachViews.get(i).restore();
            }
        }
        this.dplAttachAreaLayout.invalidate();
    }

    protected void setCorrectImageViewResource(ImageView view, PaperCorrectRectUnit mCorrectRectUnit) {
        if (judgeCorrectResult(mCorrectRectUnit) == 0) {
            if (MyApplication.getUiMode() == 0) {
                view.setImageResource(R.drawable.new_practice_judge_right);
                return;
            } else {
                if (MyApplication.getUiMode() == 1) {
                    view.setImageResource(R.drawable.new_practice_judge_right_eyes);
                    return;
                }
                return;
            }
        }
        if (judgeCorrectResult(mCorrectRectUnit) == 1) {
            if (MyApplication.getUiMode() == 0) {
                view.setImageResource(R.drawable.new_practice_judge_half_right);
                return;
            } else {
                if (MyApplication.getUiMode() == 1) {
                    view.setImageResource(R.drawable.new_practice_judge_half_right_eyes);
                    return;
                }
                return;
            }
        }
        if (judgeCorrectResult(mCorrectRectUnit) == 2) {
            if (MyApplication.getUiMode() == 0) {
                view.setImageResource(R.drawable.new_practice_judge_wrong);
                return;
            } else {
                if (MyApplication.getUiMode() == 1) {
                    view.setImageResource(R.drawable.new_practice_judge_wrong_eyes);
                    return;
                }
                return;
            }
        }
        if (judgeCorrectResult(mCorrectRectUnit) == -1) {
            return;
        }
        judgeCorrectResult(mCorrectRectUnit);
    }

    protected int judgeCorrectResult(PaperCorrectRectUnit unit) {
        int i = this.practiceStatus;
        if (i == 0 || i == 1) {
            if (unit.getRightAnswer().equals("")) {
                return -2;
            }
        } else if (unit.getScore() == -1.0d) {
            return -1;
        }
        if (unit.getType() == 1) {
            String answer = unit.getAnswer();
            String rightAnswer = unit.getRightAnswer();
            if (rightAnswer.equals("") || answer.equals("")) {
                double score = unit.getScore();
                if (score == unit.getSetScore()) {
                    return 0;
                }
                return score <= 0.0d ? 2 : 1;
            }
            if (answer.equalsIgnoreCase(rightAnswer)) {
                return 0;
            }
            char[] charArray = answer.toCharArray();
            if (answer != null && answer.equals("")) {
                return 2;
            }
            for (int i2 = 0; i2 < answer.length(); i2++) {
                if (!rightAnswer.toUpperCase().contains(String.valueOf(charArray[i2]).toUpperCase())) {
                    return 2;
                }
            }
            return 1;
        }
        if (unit.getType() != 2 || unit.getScore() >= unit.getSetScore()) {
            return 0;
        }
        return unit.getScore() == 0.0d ? 2 : 1;
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        unregisterReceiver(this.receiver);
        exit();
        MyApplication myApplication = MyApplication.self;
        MyApplication.getUserId().equalsIgnoreCase("");
    }

    protected boolean isExistSubjectiveAnswerFile() {
        List<PaperCorrectQuestionUnit> list = PracticeHelper.parserSupportRightAnswer(this.practiceInfo, "");
        for (int i = 0; i < list.size(); i++) {
            List<PaperCorrectRectUnit> list2 = list.get(i).getmRectUnits();
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (!list2.get(i2).getFid().equals("") && !list2.get(i2).getFid().contains("000000000000000000000000")) {
                    return true;
                }
            }
        }
        return false;
    }

    public void closeInputIfExist() {
        if (AnswerRectClickAuth.mInputView.getMediaHelper() != null) {
            AnswerRectClickAuth.mInputView.getMediaHelper().release();
        }
        if (AnswerRectClickAuth.isOpenStatus()) {
            AnswerRectClickAuth.remove();
        }
    }

    public void forbidScroll() {
        if (this.realScrollView != null) {
            Log.d("johnson", "forbid scroll");
            this.realScrollView.requestDisallowInterceptTouchEvent(true);
        }
    }

    public void allowScroll() {
        if (this.realScrollView != null) {
            Log.d("johnson", "allow scroll");
            this.realScrollView.requestDisallowInterceptTouchEvent(false);
        }
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode != 100 || Build.VERSION.SDK_INT < 23) {
            return;
        }
        if (grantResults[0] != 0) {
            if (!shouldShowRequestPermissionRationale(permissions[0])) {
                Toast.makeText(this, "需要开启权限", 0).show();
                return;
            } else {
                finish();
                return;
            }
        }
        Toast.makeText(this, "权限获取成功", 0).show();
        LatexUtil.init(this, this.path);
    }

    protected void changeMode(Mode mode) {
        if (mode == Mode.PEN) {
            this.selectMode = Mode.PEN;
            setIconNormal(this.ivEraser, this.ivExpand, this.ivInput, this.ivRecord, this.ivPhoto);
            this.ivPen.setImageResource(R.drawable.status_pen_sel);
        } else if (mode == Mode.ERASER) {
            this.selectMode = Mode.ERASER;
            setIconNormal(this.ivPen, this.ivExpand, this.ivInput, this.ivRecord, this.ivPhoto);
            this.ivEraser.setImageResource(R.drawable.status_eraser_sel);
        } else if (mode == Mode.EXPAND) {
            this.selectMode = Mode.EXPAND;
            setIconNormal(this.ivPen, this.ivEraser, this.ivInput, this.ivRecord, this.ivPhoto);
            this.ivExpand.setImageResource(R.drawable.status_expand_sel);
        } else if (mode == Mode.INPUT) {
            this.selectMode = Mode.INPUT;
            setIconNormal(this.ivPen, this.ivEraser, this.ivExpand, this.ivRecord, this.ivPhoto);
            this.ivInput.setImageResource(R.drawable.status_input_sel);
        } else if (mode == Mode.RECORD) {
            this.selectMode = Mode.RECORD;
            setIconNormal(this.ivPen, this.ivEraser, this.ivExpand, this.ivInput, this.ivPhoto);
            this.ivRecord.setImageResource(R.drawable.status_recorder_sel);
        } else if (mode == Mode.PHOTO) {
            this.selectMode = Mode.PHOTO;
            setIconNormal(this.ivPen, this.ivEraser, this.ivExpand, this.ivInput, this.ivRecord);
            this.ivPhoto.setImageResource(R.drawable.status_photo_sel);
        }
        notifySubjectiveModeChanged(mode);
    }

    private void setIconNormal(View... views) {
        for (View view : views) {
            if (view.getId() == R.id.ivPen) {
                this.ivPen.setImageResource(R.drawable.status_pen_nor);
            } else if (view.getId() == R.id.ivEraser) {
                this.ivEraser.setImageResource(R.drawable.status_eraser_nor);
            } else if (view.getId() == R.id.ivExpand) {
                this.ivExpand.setImageResource(R.drawable.status_expand_nor);
            } else if (view.getId() == R.id.ivInput) {
                this.ivInput.setImageResource(R.drawable.status_input_nor);
            } else if (view.getId() == R.id.ivRecord) {
                this.ivRecord.setImageResource(R.drawable.status_recorder_nor);
            } else if (view.getId() == R.id.ivPhoto) {
                this.ivPhoto.setImageResource(R.drawable.status_photo_nor);
            }
        }
    }

    private void notifySubjectiveModeChanged(Mode mode) {
        Log.d("johnson", "notifySubjectiveModeChanged");
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    Log.d("johnson", "begin notify mode change");
                    ((AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2)).notifyModeChanged(mode);
                    Log.d("johnson", "end notify mode change");
                }
            }
        }
    }

    protected boolean isExistBatch() {
        File file = new File(PracticeHelper.BATCH_METE);
        return file.exists() && file.listFiles().length != 0;
    }

    protected void clearBatch() {
        File file = new File(PracticeHelper.BATCH_METE);
        if (file.exists()) {
            for (File file2 : file.listFiles()) {
                file2.delete();
            }
        }
    }

    public void saveTempAnswer() {
        if (this.practiceStatus == 0) {
            saveObjectiveAnswer();
        }
    }
}
