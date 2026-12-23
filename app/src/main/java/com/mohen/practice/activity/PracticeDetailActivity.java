package com.mohen.practice.activity;

import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.TranslateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListAdapter;
import android.widget.Toast;
import com.loopj.android.http.AsyncHttpResponseHandler;
import com.loopj.android.http.RequestParams;
import com.mohen.edu.main.core.ServerConfigInfo;
import com.mohen.practice.MoHenPractice;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.adapter.ScoreInfoAdapter;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.common.AnswerRectClickAuth;
import com.mohen.practice.entity.AnswerRectBean;
import com.mohen.practice.entity.AttachEntity;
import com.mohen.practice.entity.BatchPhotoHistory;
import com.mohen.practice.entity.GridItem;
import com.mohen.practice.entity.PaperCorrectQuestionUnit;
import com.mohen.practice.entity.PaperCorrectRectUnit;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.entity.PrintTiUnit;
import com.mohen.practice.entity.SubmitUnit;
import com.mohen.practice.http.MoHenHttpClient;
import com.mohen.practice.rich.NewRichFile;
import com.mohen.practice.utils.DebugUtils;
import com.mohen.practice.utils.FileUtil;
import com.mohen.practice.utils.JsonUtil;
import com.mohen.practice.utils.TimeUtils;
import com.mohen.practice.utils.ViewUtil;
import com.mohen.practice.view.AnswerRectObjectiveView;
import com.mohen.practice.view.AnswerRectSubjectiveView;
import com.mohen.practice.view.AttachView;
import com.mohen.practice.view.ChoiceAlertDialog;
import com.mohen.practice.view.SmallCommonDialog;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.http.Header;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.thirdparty.com.google.android.exoplayer2.DefaultRenderersFactory;

/* JADX INFO: loaded from: classes2.dex */
public class PracticeDetailActivity extends PracticeMainActivity {
    public static final int MSG_AUTO_BATCH_PHOTO = 11;
    public static final int MSG_BEGIN_SHOW_SUBMIT_DIALOG = 7;
    public static final int MSG_IMPORTANT_TEST_SUBMIT_FAIL = 28;
    public static final int MSG_IMPORTANT_TEST_SUBMIT_PROGRESS = 29;
    public static final int MSG_IMPORTANT_TEST_SUBMIT_SUCCESS = 30;
    public static final int MSG_REFRESH_ANSWER_LAYOUT = 2;
    public static final int MSG_REFRESH_ANSWER_RECT = 27;
    public static final int MSG_REFRESH_ATTACH = 26;
    public static final int MSG_REFRESH_BACKGROUND = 25;
    public static final int MSG_REFRESH_CORRECT_LAYOUT = 1;
    public static final int MSG_SHOW_ANSWER_FILE = 23;
    public static final int MSG_SHOW_ANSWER_RECT = 22;
    public static final int MSG_SHOW_ATTACH_FILE = 21;
    public static final int MSG_SHOW_BACKGROUND = 20;
    public static final int MSG_SHOW_CORRECT_INFO = 24;
    public static final int MSG_SUBMIT_DIALOG_FAIL = 10;
    public static final int MSG_SUBMIT_DIALOG_PROGRESS = 8;
    public static final int MSG_SUBMIT_DIALOG_SUCCESS = 9;
    public static final int MSG_SUBMIT_SUCCESS = 5;
    public static final int MSG_SWITCH_BATCH_PHOTO_OPERATION = 12;
    private Handler mHandler = new Handler() { // from class: com.mohen.practice.activity.PracticeDetailActivity.1
        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            super.handleMessage(msg);
            if (msg.what == 1) {
                if (PracticeDetailActivity.this.dplCorrectLayout != null) {
                    PracticeDetailActivity.this.dplCorrectLayout.setVisibility(8);
                    PracticeDetailActivity.this.dplCorrectLayout.setVisibility(0);
                    PracticeDetailActivity.this.dplCorrectLayout.invalidate();
                    return;
                }
                return;
            }
            if (msg.what == 2) {
                PracticeDetailActivity.this.dplMultiLayout.requestLayout();
                PracticeDetailActivity.this.dplAnswerAreaLayout.requestLayout();
                return;
            }
            if (msg.what == 5) {
                PracticeDetailActivity.this.tvRemindTime.setVisibility(8);
                return;
            }
            if (msg.what == 7) {
                if (PracticeDetailActivity.this.mSubmitDialog != null) {
                    PracticeDetailActivity.this.mSubmitDialog.show();
                    return;
                }
                return;
            }
            if (msg.what == 8) {
                if (PracticeDetailActivity.this.mSubmitDialog != null) {
                    PracticeDetailActivity.this.mSubmitDialog.setMessage("正在提交答案...，已完成" + msg.arg1 + "%");
                    PracticeDetailActivity.this.mSubmitDialog.refreshView();
                    return;
                }
                return;
            }
            if (msg.what == 9) {
                if (PracticeDetailActivity.this.mSubmitDialog != null) {
                    PracticeDetailActivity.this.isSubmiting = false;
                    PracticeDetailActivity.this.mSubmitDialog.dismiss();
                    return;
                }
                return;
            }
            if (msg.what == 10) {
                if (PracticeDetailActivity.this.mSubmitDialog != null) {
                    PracticeDetailActivity.this.isSubmiting = false;
                    PracticeDetailActivity.this.mSubmitDialog.dismiss();
                    return;
                }
                return;
            }
            if (msg.what == 11) {
                PracticeDetailActivity.this.autoSetBatchPhoto();
                return;
            }
            if (msg.what == 12) {
                PracticeDetailActivity.this.showBatchPhotoOperation();
                return;
            }
            if (msg.what == 20) {
                PracticeDetailActivity.this.loadPractice();
                return;
            }
            if (msg.what == 25) {
                if (PracticeDetailActivity.this.dplMultiLayout != null) {
                    PracticeDetailActivity.this.dplMultiLayout.requestLayout();
                }
                sendEmptyMessage(21);
                return;
            }
            if (msg.what == 21) {
                PracticeDetailActivity.this.addAttachLayout();
                return;
            }
            if (msg.what == 26) {
                if (PracticeDetailActivity.this.dplAttachAreaLayout != null) {
                    PracticeDetailActivity.this.dplAttachAreaLayout.requestLayout();
                }
                sendEmptyMessage(22);
            } else {
                if (msg.what == 22) {
                    PracticeDetailActivity.this.addUnitView(true);
                    return;
                }
                if (msg.what == 23) {
                    if (PracticeDetailActivity.this.dplAnswerAreaLayout != null) {
                        PracticeDetailActivity.this.dplAnswerAreaLayout.requestLayout();
                        PracticeDetailActivity.this.initAnswerStatus();
                        return;
                    }
                    return;
                }
                if (msg.what == 24) {
                    PracticeDetailActivity.this.initOther();
                }
            }
        }
    };

    public static String getPracticeUrl(String key, String id) {
        return "";
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity, com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("johnson", "PracticeDetailActivity onCreate~");
        MoHenPractice.setIsOpen(true);
        MoHenPractice.setCurPractice(this);
        if (this.practiceStatus == 0) {
            PracticeHelper.practiceStart();
        }
        this.mHandler.sendEmptyMessageDelayed(20, 100L);
    }

    private void checkLimitTime() {
        Log.d("johnson", "checkLimitTime");
        this.mTimeUtils = new TimeUtils();
        final String setLimitTime = this.mTimeUtils.getSetLimitTime(this.practiceInfo);
        if (setLimitTime.equalsIgnoreCase("")) {
            return;
        }
        this.mTimeUtils.setSyncTimeCallback(new TimeUtils.SyncTimeCallback() { // from class: com.mohen.practice.activity.PracticeDetailActivity.2
            @Override // com.mohen.practice.utils.TimeUtils.SyncTimeCallback
            public void syncFail(String reason) {
            }

            @Override // com.mohen.practice.utils.TimeUtils.SyncTimeCallback
            public void syncSuccess(String time) {
                if (PracticeDetailActivity.this.mTimeUtils.isExceedTime(time, setLimitTime)) {
                    PracticeDetailActivity.this.lockAllAnswer();
                } else {
                    PracticeDetailActivity.this.mTimeUtils.circleTime(time, setLimitTime);
                }
            }
        });
        this.mTimeUtils.setTimeCircleCallback(new TimeUtils.TimeCircleCallback() { // from class: com.mohen.practice.activity.PracticeDetailActivity.3
            @Override // com.mohen.practice.utils.TimeUtils.TimeCircleCallback
            public void timeEnd() {
                Toast.makeText(PracticeDetailActivity.this, "时间到，禁止修改答案", 1).show();
                PracticeDetailActivity.this.lockAllAnswer();
            }

            @Override // com.mohen.practice.utils.TimeUtils.TimeCircleCallback
            public void timeCircleInfo(String now, String end) {
                PracticeDetailActivity.this.tvRemindTime.setVisibility(0);
                PracticeDetailActivity.this.tvRemindTime.setText("Now:" + now + "   End:" + end);
            }
        });
        this.mTimeUtils.syncTime();
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity, com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Log.d("johnson", "onAttachedToWindow");
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean hasFocus) {
        super.onWindowFocusChanged(hasFocus);
        Log.d("johnson", "onWindowFocusChanged hasFocus is " + hasFocus + ", hasInitAnswerLocation is " + this.hasInitAnswerLocation + ", allAnswerRectList size is " + this.allAnswerRectList.size());
        if (this.hasInitAnswerLocation) {
            return;
        }
        this.answerRectAreas.clear();
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    AnswerRectBean answerRectBean = new AnswerRectBean();
                    answerRectBean.setTiId(answerRectSubjectiveView.getmRectUnit().getTiId());
                    answerRectBean.setPosition(answerRectSubjectiveView.getmRectUnit().getRectId());
                    answerRectBean.setSid(answerRectSubjectiveView.getmRectUnit().getSid());
                    answerRectBean.setRect(ViewUtil.getViewRectOnScreen(answerRectSubjectiveView));
                    Log.d("johnson", "window focus add answer rect " + answerRectBean.getRect().width() + LatexConstant.COMMA + answerRectBean.getRect().height());
                    this.answerRectAreas.add(answerRectBean);
                }
            }
        }
        this.hasInitAnswerLocation = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void refreshAnswerRects() {
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectObjectiveView) {
                    AnswerRectObjectiveView answerRectObjectiveView = (AnswerRectObjectiveView) this.allAnswerRectList.get(i).get(i2);
                    Log.d("johnson", "objective answer rect " + i + LatexConstant.COMMA + i2 + " width = " + answerRectObjectiveView.getmRectUnit().getWidth() + LatexConstant.COMMA + answerRectObjectiveView.getmRectUnit().getHeight());
                } else {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    Log.d("johnson", "subjetive answer rect " + i + LatexConstant.COMMA + i2 + " width = " + answerRectSubjectiveView.getmRectUnit().getWidth() + LatexConstant.COMMA + answerRectSubjectiveView.getmRectUnit().getHeight());
                }
            }
        }
        this.answerRectAreas.clear();
        for (int i3 = 0; i3 < this.allAnswerRectList.size(); i3++) {
            for (int i4 = 0; i4 < this.allAnswerRectList.get(i3).size(); i4++) {
                if (this.allAnswerRectList.get(i3).get(i4) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView2 = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i3).get(i4);
                    AnswerRectBean answerRectBean = new AnswerRectBean();
                    answerRectBean.setTiId(answerRectSubjectiveView2.getmRectUnit().getTiId());
                    answerRectBean.setPosition(answerRectSubjectiveView2.getmRectUnit().getRectId());
                    answerRectBean.setSid(answerRectSubjectiveView2.getmRectUnit().getSid());
                    answerRectBean.setRect(ViewUtil.getViewRectOnScreen(answerRectSubjectiveView2));
                    Log.d("johnson", "refreshAnswerRects " + i3 + LatexConstant.COMMA + i4 + " add answer rect " + answerRectBean.getRect().width() + LatexConstant.COMMA + answerRectBean.getRect().height());
                    this.answerRectAreas.add(answerRectBean);
                }
            }
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity, com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        saveAnswer();
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void loadPractice() {
        Log.d("johnson", "loadPractice begin~");
        this.dplMultiLayout.removeAllViews();
        this.dplMultiLayout.updateData(this.units);
        for (int i = 0; i < this.units.size(); i++) {
            ImageView imageView = new ImageView(this);
            imageView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
            imageView.setScaleType(ImageView.ScaleType.FIT_START);
            imageView.setImageBitmap(this.units.get(i).getContent());
            this.dplMultiLayout.addView(imageView);
        }
        refreshScrollBar();
        this.mvgScrollView.setScrollChangeListener(this);
        this.mHandler.sendEmptyMessageDelayed(25, 50L);
        Log.d("johnson", "loadPractice begin end~");
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void addUnitView(boolean showBySource) {
        List<PrintTiUnit> list;
        List<PaperCorrectQuestionUnit> list2;
        int i;
        AnswerRectSubjectiveView answerRectSubjectiveView;
        Log.d("johnson", "addUnitView begin");
        this.dplPhotoAnswerLayout.setVisibility(8);
        this.allAnswerRectList.clear();
        this.dplAnswerAreaLayout.removeAllViews();
        if (new File(PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo)).exists()) {
            this.answerFileCfg = new NewRichFile().newDecodeFile(PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo), PracticeHelper.PRACTICE_METE);
        }
        List<PrintTiUnit> list3 = MoHenPractice.parserTiInfo(MoHenPractice.getmExam(), this.answerFileCfg);
        List<PaperCorrectQuestionUnit> list4 = PracticeHelper.parserPaperCorrectResult(this.practiceInfo);
        this.dplAnswerAreaLayout.updateData(list3, this.dplMultiLayout.getTotalHeight());
        for (int i2 = 0; i2 < list3.size(); i2++) {
            List<PrintTiRectUnit> rectUnits = list3.get(i2).getRectUnits();
            ArrayList arrayList = new ArrayList();
            int i3 = 0;
            while (i3 < rectUnits.size()) {
                PaperCorrectRectUnit curPaperCorrectRectUnit = this.practiceStatus == 2 ? getCurPaperCorrectRectUnit(list4, list3.get(i2).getRectUnits().get(i3).getTiId(), list3.get(i2).getRectUnits().get(i3).getRectId(), list3.get(i2).getRectUnits().get(i3).getSid()) : null;
                if (rectUnits.get(i3).getType() == 1) {
                    ChoiceAlertDialog choiceAlertDialog = this.mChoiceDialog;
                    MyApplication myApplication = MyApplication.self;
                    list = list3;
                    list2 = list4;
                    i = i3;
                    AnswerRectObjectiveView answerRectObjectiveView = new AnswerRectObjectiveView(this, choiceAlertDialog, MyApplication.getUserId(), this.practiceInfo, MoHenPractice.getBitmaps().get(i2), rectUnits.get(i3), this);
                    answerRectObjectiveView.setLayoutParams(new LinearLayout.LayoutParams((int) (AnswerRectObjectiveView.getObjectiveWidth() * MyApplication.getPracticeScale()), (int) (AnswerRectObjectiveView.getObjectiveHeight() * MyApplication.getPracticeScale())));
                    answerRectObjectiveView.addView();
                    answerRectObjectiveView.iShouldDo(this.practiceStatus, this.answerFileCfg, curPaperCorrectRectUnit);
                    arrayList.add(answerRectObjectiveView);
                    if (showBySource) {
                        this.dplAnswerAreaLayout.addView(answerRectObjectiveView);
                    }
                } else {
                    list = list3;
                    list2 = list4;
                    i = i3;
                    if (rectUnits.get(i).getType() == 2) {
                        if (this.practiceStatus == 2) {
                            answerRectSubjectiveView = new AnswerRectSubjectiveView(this, MyApplication.getUserId(), MoHenPractice.getBitmaps().get(i2), rectUnits.get(i), this.practiceInfo, this, -1, curPaperCorrectRectUnit.getCorrectLocus());
                        } else {
                            answerRectSubjectiveView = new AnswerRectSubjectiveView(this, MyApplication.getUserId(), MoHenPractice.getBitmaps().get(i2), rectUnits.get(i), this.practiceInfo, this, -1, null);
                        }
                        answerRectSubjectiveView.setLayoutParams(new LinearLayout.LayoutParams((int) (rectUnits.get(i).getWidth() * MyApplication.getPracticeScale()), (int) (rectUnits.get(i).getHeight() * MyApplication.getPracticeScale())));
                        arrayList.add(answerRectSubjectiveView);
                        if (showBySource) {
                            this.dplAnswerAreaLayout.addView(answerRectSubjectiveView);
                        }
                        answerRectSubjectiveView.addAllView();
                        answerRectSubjectiveView.iShouldDo(this.selectMode, this.answerFileCfg);
                    }
                    i3 = i + 1;
                    arrayList = arrayList;
                    list3 = list;
                    list4 = list2;
                }
                arrayList = arrayList;
                i3 = i + 1;
                arrayList = arrayList;
                list3 = list;
                list4 = list2;
            }
            this.allAnswerRectList.add(arrayList);
        }
        this.mHandler.sendEmptyMessageDelayed(23, 100L);
        Log.d("johnson", "addUnitView end ");
        this.dplAnswerAreaLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.practice.activity.PracticeDetailActivity.4
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                PracticeDetailActivity.this.refreshAnswerRects();
            }
        });
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void addAttachLayout() {
        Log.d("johnson", "addAttachLayout begin");
        this.attachViews = new ArrayList();
        List<PrintTiUnit> list = MoHenPractice.parserTiInfo(MoHenPractice.getmExam(), this.answerFileCfg);
        this.dplAttachAreaLayout.updateData(list, this.dplMultiLayout.getTotalHeight());
        for (int i = 0; i < list.size(); i++) {
            List<AttachEntity> attachList = list.get(i).getAttachList();
            for (int i2 = 0; i2 < attachList.size(); i2++) {
                AttachView attachView = new AttachView(this, attachList.get(i2), MoHenPractice.getBitmaps().get(i).getWidth(), this.practiceInfo, this, this.mMediaHelper);
                this.attachViews.add(attachView);
                this.dplAttachAreaLayout.addView(attachView);
            }
        }
        this.mHandler.sendEmptyMessageDelayed(26, 50L);
        Log.d("johnson", "addAttachLayout end");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initAnswerStatus() {
        if (this.practiceStatus != 0) {
            lockAllAnswer();
        }
        if (this.practiceStatus == 2) {
            this.ivScoreInfo.setVisibility(0);
            this.rlScoreInfoArea.setVisibility(0);
            loadScoreInfo();
            addCorrectLayout();
            this.ivAnswerSwitch.setVisibility(0);
        } else if (this.practiceStatus != 1 && this.practiceStatus == 0) {
            this.ivScoreInfo.setVisibility(8);
            this.rlScoreInfoArea.setVisibility(8);
        }
        this.mHandler.sendEmptyMessageDelayed(24, 100L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void initOther() {
        if (this.practiceStatus == 0) {
            if (Config.isPad(this)) {
                if (Config.closeWrite) {
                    changeMode(PracticeMainActivity.Mode.EXPAND);
                } else {
                    changeMode(PracticeMainActivity.Mode.PEN);
                }
            } else {
                this.ivPen.setVisibility(8);
                this.ivEraser.setVisibility(8);
                this.ivExpand.setVisibility(8);
                changeMode(PracticeMainActivity.Mode.INPUT);
            }
            if (isExistBatch()) {
                loadBatchResource();
            }
            checkLimitTime();
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void submit() {
        if (this.isSubmiting) {
            Toast.makeText(this, "正在提交答案，请勿重复提交...", 0).show();
            return;
        }
        if (AnswerRectClickAuth.isOpenStatus()) {
            AnswerRectClickAuth.remove();
        }
        saveAnswer();
        initDialog();
        this.isSubmiting = true;
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void exit() {
        try {
            if (AnswerRectClickAuth.isOpenStatus()) {
                AnswerRectClickAuth.remove();
            }
            if (this.mMediaHelper != null) {
                this.mMediaHelper.release();
            }
            if (this.practiceStatus == 0) {
                saveAnswer();
            }
            if (this.mTimeUtils != null) {
                this.mTimeUtils.removeCircle();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    protected void saveAnswer() {
        try {
            if (MyApplication.getUserId().equals("")) {
                return;
            }
            List<PrintTiUnit> list = MoHenPractice.parserTiInfo(MoHenPractice.getmExam(), this.allAnswerRectList);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                int size = list.get(i).getRectUnits().size();
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < size; i2++) {
                    SubmitUnit submitUnit = new SubmitUnit();
                    submitUnit.setId(list.get(i).getTiId());
                    submitUnit.setIndex(list.get(i).getRectUnits().get(i2).getRectId());
                    submitUnit.setSid(list.get(i).getRectUnits().get(i2).getSid());
                    submitUnit.setType(0);
                    submitUnit.setOffsetX(list.get(i).getRectUnits().get(i2).getOffsetX());
                    submitUnit.setOffsetY(list.get(i).getRectUnits().get(i2).getOffsetY());
                    submitUnit.setWidth(list.get(i).getRectUnits().get(i2).getWidth());
                    submitUnit.setHeight(list.get(i).getRectUnits().get(i2).getHeight());
                    submitUnit.setCost(list.get(i).getRectUnits().get(i2).getCost());
                    submitUnit.setBackStyle(list.get(i).getRectUnits().get(i2).getBackStyle());
                    submitUnit.setScale(MyApplication.getPracticeScale());
                    arrayList2.add(submitUnit);
                }
                arrayList.add(arrayList2);
            }
            NewRichFile newRichFile = new NewRichFile();
            newRichFile.addBuf(0, PracticeHelper.SUBMIT_LOCUS_KEY, null, PracticeHelper.SUBMIT_TYPE_SIGN);
            if (isExistTempSpendTime()) {
                newRichFile.addBuf(0, (PracticeHelper.practiceSpendTime() + getTempSpendTime()) + "", null, PracticeHelper.SUBMIT_COST_SIGN);
            } else {
                newRichFile.addBuf(0, PracticeHelper.practiceSpendTime() + "", null, PracticeHelper.SUBMIT_COST_SIGN);
            }
            for (int i3 = 0; i3 < this.allAnswerRectList.size(); i3++) {
                for (int i4 = 0; i4 < this.allAnswerRectList.get(i3).size(); i4++) {
                    if (this.allAnswerRectList.get(i3).get(i4) instanceof AnswerRectObjectiveView) {
                        String answer = ((AnswerRectObjectiveView) this.allAnswerRectList.get(i3).get(i4)).getAnswer();
                        ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setType(0);
                        ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setAnswer(answer);
                        newRichFile.addBuf(0, JsonUtil.editJsonMessageConfig(((List) arrayList.get(i3)).get(i4)), null, PracticeHelper.SUBMIT_LOCUS_SIGN);
                    } else if (this.allAnswerRectList.get(i3).get(i4) instanceof AnswerRectSubjectiveView) {
                        AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i3).get(i4);
                        if (answerRectSubjectiveView.getSetAnswerType() == 6) {
                            PrintTiRectUnit printTiRectUnit = list.get(i3).getRectUnits().get(i4);
                            MyApplication myApplication = MyApplication.self;
                            String answerInputPath = PracticeHelper.getAnswerInputPath(MyApplication.getUserId(), printTiRectUnit.getTiId(), printTiRectUnit.getRectId(), printTiRectUnit.getSid(), this.practiceInfo);
                            if (answerInputPath != null && !answerInputPath.equalsIgnoreCase("") && new File(answerInputPath).exists()) {
                                ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setAnswer(answerRectSubjectiveView.getInputContent());
                                ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setType(answerRectSubjectiveView.getSetAnswerType());
                                ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setName(answerInputPath);
                                newRichFile.addFile(((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).getType(), JsonUtil.editJsonMessageConfig(((List) arrayList.get(i3)).get(i4)), answerInputPath, PracticeHelper.SUBMIT_LOCUS_SIGN);
                            }
                        } else {
                            String setAnswerPath = answerRectSubjectiveView.getSetAnswerPath();
                            if (setAnswerPath != null && !setAnswerPath.equals("") && new File(setAnswerPath).exists()) {
                                ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setType(answerRectSubjectiveView.getSetAnswerType());
                                ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setName(setAnswerPath);
                                newRichFile.addFile(((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).getType(), JsonUtil.editJsonMessageConfig(((List) arrayList.get(i3)).get(i4)), setAnswerPath, PracticeHelper.SUBMIT_LOCUS_SIGN);
                            }
                        }
                    }
                }
            }
            newRichFile.outPut(PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    protected void saveObjectiveAnswer() {
        try {
            if (MyApplication.getUserId().equals("")) {
                return;
            }
            List<PrintTiUnit> list = MoHenPractice.parserTiInfo(MoHenPractice.getmExam(), this.allAnswerRectList);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                int size = list.get(i).getRectUnits().size();
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < size; i2++) {
                    SubmitUnit submitUnit = new SubmitUnit();
                    submitUnit.setId(list.get(i).getTiId());
                    submitUnit.setIndex(list.get(i).getRectUnits().get(i2).getRectId());
                    submitUnit.setSid(list.get(i).getRectUnits().get(i2).getSid());
                    submitUnit.setType(0);
                    submitUnit.setOffsetX(list.get(i).getRectUnits().get(i2).getOffsetX());
                    submitUnit.setOffsetY(list.get(i).getRectUnits().get(i2).getOffsetY());
                    submitUnit.setWidth(list.get(i).getRectUnits().get(i2).getWidth());
                    submitUnit.setHeight(list.get(i).getRectUnits().get(i2).getHeight());
                    submitUnit.setCost(list.get(i).getRectUnits().get(i2).getCost());
                    submitUnit.setBackStyle(list.get(i).getRectUnits().get(i2).getBackStyle());
                    submitUnit.setScale(MyApplication.getPracticeScale());
                    arrayList2.add(submitUnit);
                }
                arrayList.add(arrayList2);
            }
            NewRichFile newRichFile = new NewRichFile();
            newRichFile.addBuf(0, PracticeHelper.SUBMIT_LOCUS_KEY, null, PracticeHelper.SUBMIT_TYPE_SIGN);
            if (isExistTempSpendTime()) {
                newRichFile.addBuf(0, (PracticeHelper.practiceSpendTime() + getTempSpendTime()) + "", null, PracticeHelper.SUBMIT_COST_SIGN);
            } else {
                newRichFile.addBuf(0, PracticeHelper.practiceSpendTime() + "", null, PracticeHelper.SUBMIT_COST_SIGN);
            }
            for (int i3 = 0; i3 < this.allAnswerRectList.size(); i3++) {
                for (int i4 = 0; i4 < this.allAnswerRectList.get(i3).size(); i4++) {
                    if (this.allAnswerRectList.get(i3).get(i4) instanceof AnswerRectObjectiveView) {
                        String answer = ((AnswerRectObjectiveView) this.allAnswerRectList.get(i3).get(i4)).getAnswer();
                        ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setType(0);
                        ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setAnswer(answer);
                        newRichFile.addBuf(0, JsonUtil.editJsonMessageConfig(((List) arrayList.get(i3)).get(i4)), null, PracticeHelper.SUBMIT_LOCUS_SIGN);
                    }
                }
            }
            newRichFile.outPut(PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    protected void debugSaveAnswer() {
        try {
            List<PrintTiUnit> list = MoHenPractice.parserTiInfo(MoHenPractice.getmExam(), this.allAnswerRectList);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < list.size(); i++) {
                int size = list.get(i).getRectUnits().size();
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < size; i2++) {
                    SubmitUnit submitUnit = new SubmitUnit();
                    submitUnit.setId(list.get(i).getTiId());
                    submitUnit.setIndex(list.get(i).getRectUnits().get(i2).getRectId());
                    submitUnit.setSid(list.get(i).getRectUnits().get(i2).getSid());
                    submitUnit.setType(0);
                    submitUnit.setOffsetX(list.get(i).getRectUnits().get(i2).getOffsetX());
                    submitUnit.setOffsetY(list.get(i).getRectUnits().get(i2).getOffsetY());
                    submitUnit.setWidth(list.get(i).getRectUnits().get(i2).getWidth());
                    submitUnit.setHeight(list.get(i).getRectUnits().get(i2).getHeight());
                    submitUnit.setCost(list.get(i).getRectUnits().get(i2).getCost());
                    submitUnit.setBackStyle(list.get(i).getRectUnits().get(i2).getBackStyle());
                    submitUnit.setScale(MyApplication.getPracticeScale());
                    arrayList2.add(submitUnit);
                }
                arrayList.add(arrayList2);
            }
            NewRichFile newRichFile = new NewRichFile();
            newRichFile.addBuf(0, PracticeHelper.SUBMIT_LOCUS_KEY, null, PracticeHelper.SUBMIT_TYPE_SIGN);
            newRichFile.addBuf(0, LatexConstant.Num_0, null, PracticeHelper.SUBMIT_COST_SIGN);
            for (int i3 = 0; i3 < this.allAnswerRectList.size(); i3++) {
                for (int i4 = 0; i4 < this.allAnswerRectList.get(i3).size(); i4++) {
                    if (this.allAnswerRectList.get(i3).get(i4) instanceof AnswerRectObjectiveView) {
                        String randomChoice = DebugUtils.getRandomChoice();
                        ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setType(0);
                        ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setAnswer(randomChoice);
                        newRichFile.addBuf(0, JsonUtil.editJsonMessageConfig(((List) arrayList.get(i3)).get(i4)), null, PracticeHelper.SUBMIT_LOCUS_SIGN);
                    } else if (this.allAnswerRectList.get(i3).get(i4) instanceof AnswerRectSubjectiveView) {
                        String str = "/sdcard/mohen/practice/" + DebugUtils.getRandomAnswer(this);
                        int i5 = str.endsWith("pho") ? 4 : 1;
                        if (str != null && !str.equals("") && new File(str).exists()) {
                            ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setType(i5);
                            ((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).setName(str);
                            newRichFile.addFile(((SubmitUnit) ((List) arrayList.get(i3)).get(i4)).getType(), JsonUtil.editJsonMessageConfig(((List) arrayList.get(i3)).get(i4)), str, PracticeHelper.SUBMIT_LOCUS_SIGN);
                        }
                    }
                }
            }
            newRichFile.outPut(PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo));
            String str2 = this.practiceInfo;
            MyApplication myApplication = MyApplication.self;
            submitAnswer(str2, PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private boolean isExistTempSpendTime() {
        return (this.answerFileCfg == null || this.answerFileCfg.equals("")) ? false : true;
    }

    private int getTempSpendTime() {
        int i = 0;
        if (this.answerFileCfg == null || this.answerFileCfg.equals("")) {
            return 0;
        }
        try {
            JSONArray jSONArray = new JSONArray(this.answerFileCfg);
            int i2 = 0;
            while (i < jSONArray.length()) {
                try {
                    if (jSONArray.getJSONObject(i).getString("name").equals(PracticeHelper.SUBMIT_COST_SIGN)) {
                        i2 = Integer.parseInt(jSONArray.getJSONObject(i).getString("cfg"));
                    }
                    i++;
                } catch (JSONException e) {
                    e = e;
                    i = i2;
                    e.printStackTrace();
                    return i;
                }
            }
            return i2;
        } catch (JSONException e2) {
            e = e2;
        }
    }

    private void submitAnswer(String practiceInfo, String path) {
        RequestParams requestParams = new RequestParams();
        if (MyApplication.getFrom() == 0) {
            requestParams.add("cmd", "ClassSpace");
        } else {
            requestParams.add("cmd", "Space");
        }
        requestParams.add("mode", "subAnswer");
        MyApplication myApplication = MyApplication.self;
        requestParams.add("key", MyApplication.getUserKey());
        requestParams.add("rid", Config.getRandomString());
        requestParams.add("id", PracticeHelper.getPracticeId(practiceInfo));
        requestParams.add("type", LatexConstant.Num_0);
        RequestParams requestParams2 = new RequestParams();
        requestParams2.put("file", (InputStream) new ByteArrayInputStream(FileUtil.getBytesFromFile(path)));
        MoHenHttpClient.post(MyApplication.getUrlHeader() + "?" + requestParams.toString(), requestParams2, new AsyncHttpResponseHandler() { // from class: com.mohen.practice.activity.PracticeDetailActivity.5
            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFailure(int arg0, Header[] arg1, byte[] arg2, Throwable arg3) {
                super.onFailure(arg0, arg1, arg2, arg3);
                PracticeDetailActivity.this.mHandler.sendEmptyMessage(10);
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onFinish() {
                super.onFinish();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onProgress(int bytesWritten, int totalSize) {
                super.onProgress(bytesWritten, totalSize);
                int i = (bytesWritten * 100) / totalSize;
                if (i == 100) {
                    PracticeDetailActivity.this.mHandler.removeMessages(8);
                    return;
                }
                Message message = new Message();
                message.what = 8;
                message.arg1 = i;
                PracticeDetailActivity.this.mHandler.sendMessage(message);
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onStart() {
                super.onStart();
            }

            @Override // com.loopj.android.http.AsyncHttpResponseHandler
            public void onSuccess(int arg0, Header[] arg1, byte[] arg2) {
                String string;
                super.onSuccess(arg0, arg1, arg2);
                String str = new String(arg2);
                try {
                    string = new JSONObject(str).getString("data");
                } catch (Exception e) {
                    e.printStackTrace();
                    string = null;
                }
                Log.d("johnson", "result is " + str);
                PracticeDetailActivity.this.mHandler.sendEmptyMessage(9);
                PracticeDetailActivity practiceDetailActivity = PracticeDetailActivity.this;
                Toast.makeText(practiceDetailActivity, practiceDetailActivity.getString(R.string.submit_practice_success), 0).show();
                PracticeDetailActivity.this.tvRemindTime.setVisibility(8);
                PracticeDetailActivity.this.submitSuccess(string);
            }
        });
    }

    private void initDialog() {
        String string;
        String strCheckAllPracticeAchieve = checkAllPracticeAchieve();
        if (strCheckAllPracticeAchieve.equals("over")) {
            string = getString(R.string.practice_submit_title);
        } else if (strCheckAllPracticeAchieve.contains("@")) {
            String[] strArrSplit = strCheckAllPracticeAchieve.split("@");
            if (strArrSplit.length == 2) {
                string = getString(R.string.submit_practice_hint1, new Object[]{strCheckAllPracticeAchieve.split("@")[0], strCheckAllPracticeAchieve.split("@")[1]});
            } else {
                string = strArrSplit.length == 3 ? getString(R.string.submit_practice_hint3, new Object[]{strArrSplit[0], strArrSplit[1], strArrSplit[2]}) : "";
            }
        } else {
            string = getString(R.string.submit_practice_hint2, new Object[]{strCheckAllPracticeAchieve});
        }
        this.dialog = new SmallCommonDialog(this, 0);
        this.dialog.setTitle(getString(R.string.practice_submit_title));
        this.dialog.setMessage(string);
        this.dialog.setPositive(getString(R.string.yes));
        this.dialog.setNegtive(getString(R.string.no));
        this.dialog.setOnClickBottomListener(new SmallCommonDialog.OnClickBottomListener() { // from class: com.mohen.practice.activity.PracticeDetailActivity.6
            @Override // com.mohen.practice.view.SmallCommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                PracticeDetailActivity.this.submitDetail();
                PracticeDetailActivity.this.dialog.dismiss();
                PracticeDetailActivity.this.showAllScreen();
            }

            @Override // com.mohen.practice.view.SmallCommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                PracticeDetailActivity.this.isSubmiting = false;
                PracticeDetailActivity.this.dialog.dismiss();
                PracticeDetailActivity.this.showAllScreen();
            }
        });
        this.dialog.show();
    }

    private String checkAllPracticeAchieve() {
        List<PrintTiUnit> list = MoHenPractice.parserTiInfo(MoHenPractice.getmExam(), this.allAnswerRectList);
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectObjectiveView) {
                    String answer = ((AnswerRectObjectiveView) this.allAnswerRectList.get(i).get(i2)).getAnswer();
                    if (answer == null || answer.equals("")) {
                        if (this.allAnswerRectList.get(i).size() == 1) {
                            return list.get(i).getTiId() + "";
                        }
                        if (list.get(i).getRectUnits().get(i2).getSid() == 0) {
                            return list.get(i).getTiId() + "@" + list.get(i).getRectUnits().get(i2).getRectId();
                        }
                        return list.get(i).getTiId() + "@" + list.get(i).getRectUnits().get(i2).getRectId() + "@" + list.get(i).getRectUnits().get(i2).getSid();
                    }
                } else if ((this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) && !((AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2)).isExistAnswerFile()) {
                    if (this.allAnswerRectList.get(i).size() == 1) {
                        return list.get(i).getTiId() + "";
                    }
                    if (list.get(i).getRectUnits().get(i2).getSid() == 0) {
                        return list.get(i).getTiId() + "@" + list.get(i).getRectUnits().get(i2).getRectId();
                    }
                    return list.get(i).getTiId() + "@" + list.get(i).getRectUnits().get(i2).getRectId() + "@" + list.get(i).getRectUnits().get(i2).getSid();
                }
            }
        }
        return "over";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitDetail() {
        try {
            this.mHandler.sendEmptyMessage(7);
            saveAnswer();
            String str = this.practiceInfo;
            MyApplication myApplication = MyApplication.self;
            submitAnswer(str, PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void submitSuccess(String comment) {
        this.practiceStatus = 1;
        this.btnSubmit.setEnabled(false);
        if (MyApplication.getUiMode() == 0) {
            this.btnSubmit.setImageResource(R.drawable.test_manager_submited);
        } else if (MyApplication.getUiMode() == 1) {
            this.btnSubmit.setImageResource(R.drawable.test_manager_submited_eyes);
        }
        Toast.makeText(this, getString(R.string.submit_practice_success), 0).show();
        lockAllAnswer();
        this.ivPhoto.setVisibility(8);
        Log.d("johnson", "read hideCorrect is " + MyApplication.isHideCorrect());
        if (!MyApplication.isHideCorrect() && this.practiceStatus != 0) {
            loadObjectiveInfoIfSupport();
            if (isExistSubjectiveAnswerFile()) {
                this.ivAnswerSwitch.setVisibility(0);
            }
        }
        this.mHandler.sendEmptyMessage(5);
        Intent intent = new Intent(PracticeMainActivity.BROADCAST_SUBMIT_SUCCESS_ACTION);
        intent.putExtra("id", PracticeHelper.getPracticeId(this.practiceInfo));
        intent.putExtra(ServerConfigInfo.CONFIG_DESC, comment);
        sendBroadcast(intent);
        clearBatch();
    }

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        if (this.allAnswerRectList != null) {
            this.allAnswerRectList.clear();
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void loadScoreInfo() {
        List<PaperCorrectQuestionUnit> list = PracticeHelper.parserPaperCorrectResult(this.practiceInfo);
        this.correctRectUnits.clear();
        for (int i = 0; i < list.size(); i++) {
            List<PaperCorrectRectUnit> list2 = list.get(i).getmRectUnits();
            for (int i2 = 0; i2 < list2.size(); i2++) {
                this.correctRectUnits.add(list2.get(i2));
            }
        }
        double score = 0.0d;
        double setScore = 0.0d;
        for (int i3 = 0; i3 < this.correctRectUnits.size(); i3++) {
            setScore += this.correctRectUnits.get(i3).getSetScore();
            if (this.correctRectUnits.get(i3).getScore() != -1.0d) {
                score += this.correctRectUnits.get(i3).getScore();
            }
        }
        this.tvTotalScore.setText(getString(R.string.total_set_score, new Object[]{setScore + ""}));
        this.tvGetScore.setText(getString(R.string.total_get_score, new Object[]{score + ""}));
        this.tvScorePercent.setText(getString(R.string.total_get_score_percent, new Object[]{((int) ((score / setScore) * 100.0d)) + "%"}));
        this.mScoreInfoAdapter = new ScoreInfoAdapter(this, list);
        this.lvScoreInfo.setAdapter((ListAdapter) this.mScoreInfoAdapter);
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void loadObjectiveInfoIfSupport() {
        if (this.practiceStyle == 1) {
            return;
        }
        if (this.answerFileCfg == null || this.answerFileCfg.equals("")) {
            this.answerFileCfg = new NewRichFile().newDecodeFile(PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo), PracticeHelper.PRACTICE_METE);
        }
        if (MoHenPractice.isExistRightAnswer() || PracticeHelper.isPracticeExistRightAnswer(this.practiceInfo)) {
            showScoreInfo();
        }
    }

    private void showScoreInfo() {
        this.ivScoreInfo.setVisibility(0);
        this.rlScoreInfoArea.setVisibility(0);
        List<PaperCorrectQuestionUnit> list = MoHenPractice.parserSupportAnswerInfo(this.answerFileCfg);
        this.correctRectUnits.clear();
        for (int i = 0; i < list.size(); i++) {
            List<PaperCorrectRectUnit> list2 = list.get(i).getmRectUnits();
            for (int i2 = 0; i2 < list2.size(); i2++) {
                if (this.practiceStatus == 1) {
                    if (list2.get(i2).getAnswer().equalsIgnoreCase(list2.get(i2).getRightAnswer())) {
                        PaperCorrectRectUnit paperCorrectRectUnit = list2.get(i2);
                        paperCorrectRectUnit.setScore(paperCorrectRectUnit.getSetScore());
                        this.correctRectUnits.add(paperCorrectRectUnit);
                    } else {
                        this.correctRectUnits.add(list2.get(i2));
                    }
                } else if (this.practiceStatus == 2) {
                    this.correctRectUnits.add(list2.get(i2));
                }
            }
        }
        double tempGetScore = getTempGetScore(this.correctRectUnits) / getTempTotalScore(this.correctRectUnits);
        this.tvTotalScore.setText(getString(R.string.total_set_score, new Object[]{getTempTotalScore(this.correctRectUnits) + ""}));
        this.tvGetScore.setText(getString(R.string.total_get_score, new Object[]{getTempGetScore(this.correctRectUnits) + ""}));
        this.tvScorePercent.setText(getString(R.string.total_get_score_percent, new Object[]{((int) (tempGetScore * 100.0d)) + "%"}));
        this.mScoreInfoAdapter = new ScoreInfoAdapter(this, list);
        this.lvScoreInfo.setAdapter((ListAdapter) this.mScoreInfoAdapter);
        addCorrectLayout();
    }

    private double getTempTotalScore(List<PaperCorrectRectUnit> curRects) {
        double setScore = 0.0d;
        for (int i = 0; i < curRects.size(); i++) {
            setScore += curRects.get(i).getSetScore();
        }
        return setScore;
    }

    private double getTempGetScore(List<PaperCorrectRectUnit> curRects) {
        double setScore = 0.0d;
        for (int i = 0; i < curRects.size(); i++) {
            if (curRects.get(i).getType() == 1 && curRects.get(i).getAnswer().equalsIgnoreCase(curRects.get(i).getRightAnswer())) {
                setScore += curRects.get(i).getSetScore();
            }
        }
        return setScore;
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void addCorrectLayout() {
        List<PaperCorrectQuestionUnit> list;
        this.dplCorrectLayout.setVisibility(0);
        if (new File(PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo)).exists()) {
            this.answerFileCfg = new NewRichFile().newDecodeFile(PracticeHelper.getPracticeTotalLocusWholePath(MyApplication.getUserId(), this.practiceInfo), PracticeHelper.PRACTICE_METE);
        }
        if (this.practiceStatus == 2) {
            list = PracticeHelper.parserPaperCorrectResult(this.practiceInfo);
        } else {
            list = MoHenPractice.parserSupportAnswerInfo(this.answerFileCfg);
        }
        List<PrintTiUnit> list2 = MoHenPractice.parserTiInfo(MoHenPractice.getmExam(), this.allAnswerRectList);
        if (this.practiceStatus != 0) {
            for (int i = 0; i < list2.size(); i++) {
                list2.get(i);
                List<PrintTiRectUnit> rectUnits = list2.get(i).getRectUnits();
                List<PaperCorrectRectUnit> list3 = list.get(i).getmRectUnits();
                for (int i2 = 0; i2 < rectUnits.size(); i2++) {
                    ImageView imageView = new ImageView(this);
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.practice.activity.PracticeDetailActivity.7
                        @Override // android.view.View.OnClickListener
                        public void onClick(View v) {
                        }
                    });
                    setCorrectImageViewResource(imageView, list3.get(i2));
                    this.dplCorrectLayout.addView(imageView);
                }
            }
            this.dplCorrectLayout.updateData(list2, this.dplMultiLayout.getTotalHeight());
            this.mHandler.sendEmptyMessageDelayed(1, 1000L);
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void forceCommit() {
        if (AnswerRectClickAuth.isOpenStatus()) {
            AnswerRectClickAuth.remove();
        }
        try {
            saveAnswer();
            submitDetail();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void lockAllAnswer() {
        hideDoPracticeOperation();
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectObjectiveView) {
                    ((AnswerRectObjectiveView) this.allAnswerRectList.get(i).get(i2)).cancelEdit();
                } else if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    if (AnswerRectClickAuth.mInputView != null) {
                        AnswerRectClickAuth.mInputView.updatePracticeStatus(1);
                        AnswerRectClickAuth.mInputView.forbiddenInputAnswer();
                    }
                    ((AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2)).cancelEdit();
                }
            }
        }
    }

    @Override // com.mohen.practice.view.DragGridView.GridViewCallback
    public void onItemLongClick() {
        this.rlBox.setVisibility(0);
        this.llOperationLayout.setVisibility(8);
        this.rlRightArea.setClipChildren(false);
        this.rlBox.post(new Runnable() { // from class: com.mohen.practice.activity.PracticeDetailActivity.8
            @Override // java.lang.Runnable
            public void run() {
                PracticeDetailActivity practiceDetailActivity = PracticeDetailActivity.this;
                practiceDetailActivity.deleteRect = ViewUtil.getViewRectOnScreen(practiceDetailActivity.rlBox);
            }
        });
    }

    @Override // com.mohen.practice.view.DragGridView.GridViewCallback
    public void onTouchActionUp(final int position, int x, int y) {
        Log.d("johnson", "onTouchActionUp positon = " + position + ",x = " + x + ",y = " + y);
        this.llOperationLayout.setVisibility(0);
        this.rlBox.setVisibility(8);
        this.rlRightArea.setClipChildren(true);
        if (isMoveToDelete(x, y)) {
            this.mDragAdapter.removeItem(position);
            showRightArea(false);
            return;
        }
        if (this.rightAreaShowStatus) {
            return;
        }
        AnswerRectBean moveInAnswerRect = getMoveInAnswerRect(x, y);
        Log.d("johnson", "judge rectBean is " + moveInAnswerRect);
        if (moveInAnswerRect == null) {
            showRightArea(false);
            return;
        }
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    if (moveInAnswerRect.getTiId() == answerRectSubjectiveView.getmRectUnit().getTiId() && moveInAnswerRect.getPosition() == answerRectSubjectiveView.getmRectUnit().getRectId() && moveInAnswerRect.getSid() == answerRectSubjectiveView.getmRectUnit().getSid()) {
                        final String path = ((GridItem) this.mDragAdapter.getData().get(position).get("item_image")).getPath();
                        answerRectSubjectiveView.setCallback(new AnswerRectSubjectiveView.BatchPictureCallback() { // from class: com.mohen.practice.activity.PracticeDetailActivity.9
                            @Override // com.mohen.practice.view.AnswerRectSubjectiveView.BatchPictureCallback
                            public void switchAnswerOk(String toFile) {
                                PracticeDetailActivity.this.mDragAdapter.removeItem(position);
                                PracticeDetailActivity.this.showRightArea(false);
                                PracticeDetailActivity.this.batchHistroys.add(new BatchPhotoHistory(path, toFile, position));
                            }

                            @Override // com.mohen.practice.view.AnswerRectSubjectiveView.BatchPictureCallback
                            public void switchAnswerCancel() {
                                PracticeDetailActivity.this.showRightArea(false);
                            }
                        });
                        answerRectSubjectiveView.setBatchPictureAnswer(path);
                        break;
                    }
                }
            }
        }
    }

    @Override // com.mohen.practice.view.DragGridView.GridViewCallback
    public void onTouchMove(int x, int y) {
        if (!this.rightAreaShowStatus || x >= ViewUtil.getViewRectOnScreen(this.rlRightArea).left) {
            return;
        }
        hideRightArea(false);
    }

    private boolean isMoveToDelete(int x, int y) {
        float f = x;
        if (f < this.deleteRect.left || f > this.deleteRect.left + this.deleteRect.width()) {
            return false;
        }
        float f2 = y;
        return f2 >= this.deleteRect.top && f2 <= this.deleteRect.top + this.deleteRect.height();
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void hideRightArea(boolean manual) {
        this.rightAreaShowStatus = false;
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, ViewUtil.getViewRectOnScreen(this.rlRightArea).width(), 0.0f, 0.0f);
        translateAnimation.setDuration(500L);
        translateAnimation.setFillEnabled(true);
        translateAnimation.setFillAfter(true);
        this.rlRightArea.startAnimation(translateAnimation);
        if (manual) {
            translateAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.mohen.practice.activity.PracticeDetailActivity.10
                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    PracticeDetailActivity.this.rlRightArea.setVisibility(8);
                    if (PracticeDetailActivity.this.mDragGridView != null) {
                        PracticeDetailActivity.this.mDragGridView.setParentVisible(false);
                    }
                    PracticeDetailActivity.this.rlRightMirrorArea.setVisibility(0);
                }
            });
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void showRightArea(boolean manual) {
        this.rightAreaShowStatus = true;
        this.rlRightArea.clearAnimation();
        if (manual) {
            this.rlRightArea.setVisibility(0);
            if (this.mDragGridView != null) {
                this.mDragGridView.setParentVisible(true);
            }
            this.rlRightMirrorArea.setVisibility(8);
        }
    }

    private AnswerRectBean getMoveInAnswerRect(int x, int y) {
        Log.d("johnson", "getMoveInAnswerRect answerRectAreas size is " + this.answerRectAreas.size());
        for (int i = 0; i < this.answerRectAreas.size(); i++) {
            RectF rect = this.answerRectAreas.get(i).getRect();
            Log.d("johnson", "rect " + i + " x = " + rect.left + ", y = " + rect.top + ", width = " + rect.width() + ", height = " + rect.height());
            float f = x;
            if (f >= rect.left && f <= rect.left + rect.width()) {
                float f2 = y;
                if (f2 >= rect.top - this.curScreenScroll && f2 <= (rect.top + rect.height()) - this.curScreenScroll) {
                    return this.answerRectAreas.get(i);
                }
            }
        }
        return null;
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void autoSetBatchPhoto() {
        if (this.mDragAdapter.getData().size() <= 0) {
            Toast.makeText(this, getString(R.string.has_no_set_batch_picture), 0).show();
        } else {
            setOneBatchPhoto();
        }
    }

    private void setOneBatchPhoto() {
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    if (!answerRectSubjectiveView.isExistAnswerFile() && this.mDragAdapter.getData().size() > 0) {
                        final String path = ((GridItem) this.mDragAdapter.getData().get(0).get("item_image")).getPath();
                        final int i3 = Integer.parseInt((String) this.mDragAdapter.getData().get(0).get("item_text"));
                        answerRectSubjectiveView.setCallback(new AnswerRectSubjectiveView.BatchPictureCallback() { // from class: com.mohen.practice.activity.PracticeDetailActivity.11
                            @Override // com.mohen.practice.view.AnswerRectSubjectiveView.BatchPictureCallback
                            public void switchAnswerCancel() {
                            }

                            @Override // com.mohen.practice.view.AnswerRectSubjectiveView.BatchPictureCallback
                            public void switchAnswerOk(String toFile) {
                                PracticeDetailActivity.this.mDragAdapter.removeItem(0);
                                PracticeDetailActivity.this.batchHistroys.add(new BatchPhotoHistory(path, toFile, i3));
                                PracticeDetailActivity.this.mHandler.sendEmptyMessageDelayed(11, 200L);
                            }
                        });
                        answerRectSubjectiveView.setBatchPictureAnswer(path);
                        return;
                    }
                }
            }
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void rebackBatchPhoto() {
        if (this.batchHistroys.size() != 0) {
            final BatchPhotoHistory batchPhotoHistory = this.batchHistroys.get(this.batchHistroys.size() - 1);
            for (int i = 0; i < this.allAnswerRectList.size(); i++) {
                for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                    if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                        AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                        if (batchPhotoHistory.getTo().contains(answerRectSubjectiveView.getPhotoAnswerNameString())) {
                            answerRectSubjectiveView.setRebackCallback(new AnswerRectSubjectiveView.BatchPictureRebackCallback() { // from class: com.mohen.practice.activity.PracticeDetailActivity.12
                                @Override // com.mohen.practice.view.AnswerRectSubjectiveView.BatchPictureRebackCallback
                                public void rebackAnswerOk(String toFile) {
                                    HashMap<String, Object> map = new HashMap<>();
                                    map.put("item_image", new GridItem(toFile));
                                    map.put("item_text", Integer.toString(batchPhotoHistory.getPosition()));
                                    PracticeDetailActivity.this.mDragAdapter.addItem(batchPhotoHistory.getPosition(), map);
                                    PracticeDetailActivity.this.batchHistroys.remove(batchPhotoHistory);
                                }
                            });
                            answerRectSubjectiveView.setBatchPictureRebackAnswer(batchPhotoHistory.getFrom());
                            break;
                        }
                    }
                }
            }
            return;
        }
        Toast.makeText(this, getString(R.string.has_no_reback_answer), 0).show();
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void clearBatchPhoto() {
        if (this.mDragAdapter != null) {
            if (this.mDragAdapter.getData().size() == 0) {
                Toast.makeText(this, getString(R.string.batch_photo_is_null), 0).show();
            } else {
                this.mDragAdapter.clear();
            }
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void forcePictureAnswerDown() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    if (!answerRectSubjectiveView.isExistAnswerFile() || answerRectSubjectiveView.getSetAnswerType() == 4) {
                        arrayList.add(answerRectSubjectiveView);
                    }
                }
            }
        }
        if (((AnswerRectSubjectiveView) arrayList.get(arrayList.size() - 1)).isExistAnswerFile()) {
            Toast.makeText(this, "无法将图片答案整体向下移动", 0).show();
            return;
        }
        for (int size = arrayList.size() - 2; size >= 0; size--) {
            if (((AnswerRectSubjectiveView) arrayList.get(size)).isExistAnswerFile()) {
                ((AnswerRectSubjectiveView) arrayList.get(size + 1)).setMovePictureAnswer(((AnswerRectSubjectiveView) arrayList.get(size)).getSetAnswerPath());
                ((AnswerRectSubjectiveView) arrayList.get(size)).clearPictureMark();
            }
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void forcePictureAnswerUp() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.allAnswerRectList.size(); i++) {
            for (int i2 = 0; i2 < this.allAnswerRectList.get(i).size(); i2++) {
                if (this.allAnswerRectList.get(i).get(i2) instanceof AnswerRectSubjectiveView) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = (AnswerRectSubjectiveView) this.allAnswerRectList.get(i).get(i2);
                    if (!answerRectSubjectiveView.isExistAnswerFile() || answerRectSubjectiveView.getSetAnswerType() == 4) {
                        arrayList.add(answerRectSubjectiveView);
                    }
                }
            }
        }
        if (((AnswerRectSubjectiveView) arrayList.get(0)).isExistAnswerFile()) {
            Toast.makeText(this, "无法将图片答案整体向上移动", 0).show();
            return;
        }
        for (int i3 = 1; i3 < arrayList.size(); i3++) {
            if (((AnswerRectSubjectiveView) arrayList.get(i3)).isExistAnswerFile()) {
                ((AnswerRectSubjectiveView) arrayList.get(i3 - 1)).setMovePictureAnswer(((AnswerRectSubjectiveView) arrayList.get(i3)).getSetAnswerPath());
                ((AnswerRectSubjectiveView) arrayList.get(i3)).clearPictureMark();
            }
        }
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity
    void swtichViewMode(boolean sourceMode) {
        Log.d("johnson", "switchViewMode " + sourceMode);
        this.hasInitAnswerLocation = false;
        saveAnswer();
        if (sourceMode) {
            addUnitView(true);
            this.dplMultiLayout.setVisibility(0);
            this.dplAnswerAreaLayout.setVisibility(0);
            this.dplAnswerAreaLayout.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.mohen.practice.activity.PracticeDetailActivity.13
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public void onGlobalLayout() {
                    if (PracticeDetailActivity.this.hasInitAnswerLocation) {
                        return;
                    }
                    PracticeDetailActivity.this.refreshAnswerRects();
                    PracticeDetailActivity.this.hasInitAnswerLocation = true;
                }
            });
            return;
        }
        addUnitView(false);
        this.dplMultiLayout.setVisibility(8);
        this.dplAnswerAreaLayout.setVisibility(8);
    }

    public void showBatchDownUp() {
        this.llBatchPhotoOperation.setVisibility(8);
        this.llBatchDownUp.setVisibility(0);
        this.mHandler.sendEmptyMessageDelayed(12, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    public void showBatchPhotoOperation() {
        this.llBatchPhotoOperation.setVisibility(0);
        this.llBatchDownUp.setVisibility(8);
    }

    public void setLongClickSubjective(AnswerRectSubjectiveView mSubjective) {
        this.curLongClickSubjective = mSubjective;
    }

    @Override // com.mohen.practice.activity.PracticeMainActivity, com.mohen.practice.activity.BaseAppcompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, androidx.core.app.ActivityCompat.OnRequestPermissionsResultCallback
    public void onRequestPermissionsResult(int requestCode, String[] permissions, int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == 10001) {
            if (grantResults[0] == -1 && grantResults[1] == -1) {
                Toast.makeText(this, "用户未授权", 0).show();
                return;
            }
            if (grantResults[0] == 0 && grantResults[1] == -1) {
                Toast.makeText(this, "用户未授予读写存在空间权限", 0).show();
                return;
            }
            if (grantResults[0] == -1 && grantResults[1] == 0) {
                Toast.makeText(this, "用户未授予拍照权限", 0).show();
            } else if (grantResults[0] == 0 && grantResults[1] == 0) {
                execuetTakePhoto();
            }
        }
    }
}
