package com.mohen.practice.view;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.itextpdf.text.pdf.codec.TIFFConstants;
import com.mohen.ink.InkInputMode;
import com.mohen.ink.InkView;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.activity.PracticeDetailActivity;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.cfg.Config;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.common.AnswerRectClickAuth;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.utils.FileUtil;
import com.mohen.practice.utils.PracticePenUtils;
import com.mohen.practice.utils.SubjectiveAnswerFileUtil;
import com.nostra13.universalimageloader.core.ImageLoader;
import com.tianshaokai.mathkeyboard.KeyboardFragment;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import com.tianshaokai.mathkeyboard.utils.LatexUtil;
import com.tianshaokai.mathkeyboard.utils.RichText;
import java.io.File;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerRectSubjectiveView extends LinearLayout implements View.OnClickListener {
    public static final int INPUT_CAMERA_PHOTO = 1;
    public static final int INPUT_RECORD = 16;
    public static final int INPUT_TEXT = 256;
    public static final int INPUT_WRITE_ERASER = 4096;
    public static final int MSG_LOAD_ANSWER = 1;
    public static final int MSG_REFRESH_THRUMB = 0;
    public static final int VIEW_INPUT_TEXTVIEW_ID = 1230206;
    public static final int VIEW_LAYOUT_ID = 12302;
    public static final int VIEW_RECORD_SIGN_ID = 1230204;
    public static final int VIEW_SURFACE_ID = 1230201;
    public static final int VIEW_SURFACE_PARENT_ID = 1230200;
    public static final int VIEW_SURFACE_THRUMB_ID = 1230202;
    public static final int VIEW_THRUMB_ID = 1230203;
    public static final int VIEW_TRANSPARENT = 1230207;
    private String answerCfg;
    private Bitmap bitmap;
    private byte[] correctLocus;
    private PracticeMainActivity.Mode curMode;
    private String inputContent;
    private ImageView ivRecordSign;
    private ImageView ivThrumb;
    private BatchPictureCallback mCallback;
    private Context mContext;
    private SmallCommonDialog mDialog;
    private Handler mHandler;
    private PracticeDetailActivity mInstance;
    private BatchPictureRebackCallback mRebackCallback;
    private PrintTiRectUnit mRectUnit;
    private InkView mSurface;
    private CloseFingerWirte mSurfaceParent;
    private String practiceInfo;
    private RelativeLayout rlViewLayout;
    private PracticeMainActivity.Mode selectMode;
    private int supportInputType;
    private ImageView surfaceThrumb;
    private View transparentView;
    private TextView tvInput;
    private String uid;

    public interface BatchPictureCallback {
        void switchAnswerCancel();

        void switchAnswerOk(String toFile);
    }

    public interface BatchPictureRebackCallback {
        void rebackAnswerOk(String toFile);
    }

    public AnswerRectSubjectiveView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.supportInputType = 4369;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) throws Throwable {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    if (AnswerRectSubjectiveView.this.ivThrumb != null) {
                        ImageLoader.getInstance().displayImage("file://" + ((String) msg.obj), AnswerRectSubjectiveView.this.ivThrumb);
                        return;
                    }
                    return;
                }
                if (msg.what == 1) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = AnswerRectSubjectiveView.this;
                    answerRectSubjectiveView.notifyModeChanged(answerRectSubjectiveView.selectMode);
                    AnswerRectSubjectiveView answerRectSubjectiveView2 = AnswerRectSubjectiveView.this;
                    answerRectSubjectiveView2.loadAnswerCache(answerRectSubjectiveView2.answerCfg);
                }
            }
        };
        init(context);
    }

    public AnswerRectSubjectiveView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.supportInputType = 4369;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) throws Throwable {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    if (AnswerRectSubjectiveView.this.ivThrumb != null) {
                        ImageLoader.getInstance().displayImage("file://" + ((String) msg.obj), AnswerRectSubjectiveView.this.ivThrumb);
                        return;
                    }
                    return;
                }
                if (msg.what == 1) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = AnswerRectSubjectiveView.this;
                    answerRectSubjectiveView.notifyModeChanged(answerRectSubjectiveView.selectMode);
                    AnswerRectSubjectiveView answerRectSubjectiveView2 = AnswerRectSubjectiveView.this;
                    answerRectSubjectiveView2.loadAnswerCache(answerRectSubjectiveView2.answerCfg);
                }
            }
        };
        init(context);
    }

    public AnswerRectSubjectiveView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.supportInputType = 4369;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) throws Throwable {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    if (AnswerRectSubjectiveView.this.ivThrumb != null) {
                        ImageLoader.getInstance().displayImage("file://" + ((String) msg.obj), AnswerRectSubjectiveView.this.ivThrumb);
                        return;
                    }
                    return;
                }
                if (msg.what == 1) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = AnswerRectSubjectiveView.this;
                    answerRectSubjectiveView.notifyModeChanged(answerRectSubjectiveView.selectMode);
                    AnswerRectSubjectiveView answerRectSubjectiveView2 = AnswerRectSubjectiveView.this;
                    answerRectSubjectiveView2.loadAnswerCache(answerRectSubjectiveView2.answerCfg);
                }
            }
        };
        init(context);
    }

    public AnswerRectSubjectiveView(Context context, String uid, Bitmap bitmap, PrintTiRectUnit mRectUnit, String practiceInfo, PracticeDetailActivity mInstance, int needInputType, byte[] correctLocus) {
        super(context);
        this.supportInputType = 4369;
        this.mHandler = new Handler() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.1
            @Override // android.os.Handler
            public void handleMessage(Message msg) throws Throwable {
                super.handleMessage(msg);
                if (msg.what == 0) {
                    if (AnswerRectSubjectiveView.this.ivThrumb != null) {
                        ImageLoader.getInstance().displayImage("file://" + ((String) msg.obj), AnswerRectSubjectiveView.this.ivThrumb);
                        return;
                    }
                    return;
                }
                if (msg.what == 1) {
                    AnswerRectSubjectiveView answerRectSubjectiveView = AnswerRectSubjectiveView.this;
                    answerRectSubjectiveView.notifyModeChanged(answerRectSubjectiveView.selectMode);
                    AnswerRectSubjectiveView answerRectSubjectiveView2 = AnswerRectSubjectiveView.this;
                    answerRectSubjectiveView2.loadAnswerCache(answerRectSubjectiveView2.answerCfg);
                }
            }
        };
        this.mInstance = mInstance;
        this.uid = uid;
        this.bitmap = bitmap;
        this.mRectUnit = mRectUnit;
        this.correctLocus = correctLocus;
        this.practiceInfo = practiceInfo;
        init(context);
        if (needInputType != -1) {
            this.supportInputType = needInputType;
        }
        if (Config.isPad(context)) {
            this.supportInputType = 4369;
        } else {
            this.supportInputType = TIFFConstants.TIFFTAG_STRIPOFFSETS;
        }
        this.curMode = mInstance.selectMode;
    }

    private void init(Context context) {
        this.mContext = context;
        setOrientation(1);
        SmallCommonDialog smallCommonDialog = new SmallCommonDialog(context, 0);
        this.mDialog = smallCommonDialog;
        smallCommonDialog.setTitle(this.mContext.getString(R.string.optimize_practice_switch_write_title));
    }

    public void setCallback(BatchPictureCallback mCallback) {
        this.mCallback = mCallback;
    }

    public void setRebackCallback(BatchPictureRebackCallback mRebackCallback) {
        this.mRebackCallback = mRebackCallback;
    }

    public void iShouldDo(PracticeMainActivity.Mode selectMode, String answerCfg) {
        this.selectMode = selectMode;
        this.answerCfg = answerCfg;
        this.mHandler.sendEmptyMessageDelayed(1, 100L);
    }

    public void addAllView() {
        RelativeLayout relativeLayout = new RelativeLayout(this.mContext);
        this.rlViewLayout = relativeLayout;
        relativeLayout.setLayoutParams(new RelativeLayout.LayoutParams((int) (this.mRectUnit.getWidth() * MyApplication.getPracticeScale()), (int) (this.mRectUnit.getHeight() * MyApplication.getPracticeScale())));
        this.rlViewLayout.setId(VIEW_LAYOUT_ID);
        if (MyApplication.getUiMode() == 0) {
            this.rlViewLayout.setBackgroundResource(R.drawable.answer_background);
        } else if (MyApplication.getUiMode() == 1) {
            this.rlViewLayout.setBackgroundResource(R.drawable.answer_background_eyes);
        }
        this.rlViewLayout.setOnClickListener(this);
        Log.d("johnson", "mRect width is " + this.mRectUnit.getWidth() + ", height is " + this.mRectUnit.getHeight());
        addView(this.rlViewLayout);
        if (isSupportWriteEraser()) {
            if (!Config.closeWrite) {
                this.mSurfaceParent = new CloseFingerWirte(this.mContext);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) (this.mRectUnit.getWidth() * MyApplication.getPracticeScale()), (int) (this.mRectUnit.getHeight() * MyApplication.getPracticeScale()));
                this.mSurfaceParent.setId(VIEW_SURFACE_PARENT_ID);
                this.mSurfaceParent.setLayoutParams(layoutParams);
                this.rlViewLayout.addView(this.mSurfaceParent);
                this.mSurface = new InkView(this.mContext);
                RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (this.mRectUnit.getWidth() * MyApplication.getPracticeScale()), (int) (this.mRectUnit.getHeight() * MyApplication.getPracticeScale()));
                layoutParams2.addRule(11);
                this.mSurface.setLayoutParams(layoutParams2);
                this.mSurface.setId(VIEW_SURFACE_ID);
                this.mSurface.setUserId(MyApplication.getUserId());
                PracticePenUtils.setPenStrokeSize(this.mSurface);
                this.mSurface.setAllowEdit(true);
                this.mSurface.setStrokeColor(-16777216);
                InkView.setMode(InkInputMode.INKING);
                this.mSurface.setOnDrawListener(new InkView.OnDrawListener() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.2
                    @Override // com.mohen.ink.InkView.OnDrawListener
                    public void down() {
                        if (AnswerRectSubjectiveView.this.mInstance != null) {
                            AnswerRectSubjectiveView.this.mInstance.forbidScroll();
                        }
                    }

                    @Override // com.mohen.ink.InkView.OnDrawListener
                    public void move() {
                        Log.d("johnson", "move~");
                        if (AnswerRectSubjectiveView.this.mInstance != null) {
                            AnswerRectSubjectiveView.this.mInstance.forbidScroll();
                        }
                    }

                    @Override // com.mohen.ink.InkView.OnDrawListener
                    public void end(boolean b) {
                        Log.d("johnson", "end " + b);
                        try {
                            Thread.sleep(50L);
                            if (b) {
                                if (AnswerRectSubjectiveView.this.mSurface != null && !AnswerRectSubjectiveView.this.mSurface.isEmpty()) {
                                    SubjectiveAnswerFileUtil.checkKeepLocus(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit, AnswerRectSubjectiveView.this.practiceInfo);
                                    AnswerRectSubjectiveView.this.mSurface.save(PracticeHelper.getAnswerLocusPath(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit.getTiId(), AnswerRectSubjectiveView.this.mRectUnit.getRectId(), AnswerRectSubjectiveView.this.mRectUnit.getSid(), AnswerRectSubjectiveView.this.practiceInfo));
                                }
                            } else if (AnswerRectSubjectiveView.this.mSurface.isEmpty()) {
                                SubjectiveAnswerFileUtil.deleteLocus(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit, AnswerRectSubjectiveView.this.practiceInfo);
                            } else {
                                AnswerRectSubjectiveView.this.mSurface.save(PracticeHelper.getAnswerLocusPath(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit.getTiId(), AnswerRectSubjectiveView.this.mRectUnit.getRectId(), AnswerRectSubjectiveView.this.mRectUnit.getSid(), AnswerRectSubjectiveView.this.practiceInfo));
                            }
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                });
                this.mSurfaceParent.addView(this.mSurface);
            }
            if (!Config.closeWrite) {
                ImageView imageView = new ImageView(this.mContext);
                this.surfaceThrumb = imageView;
                imageView.setLayoutParams(new RelativeLayout.LayoutParams((int) (this.mRectUnit.getWidth() * MyApplication.getPracticeScale()), (int) (this.mRectUnit.getHeight() * MyApplication.getPracticeScale())));
                this.surfaceThrumb.setScaleType(ImageView.ScaleType.CENTER_INSIDE);
                this.surfaceThrumb.setId(VIEW_SURFACE_THRUMB_ID);
                this.surfaceThrumb.setOnClickListener(this);
                this.surfaceThrumb.setVisibility(8);
                this.rlViewLayout.addView(this.surfaceThrumb);
            }
        }
        if (isSupportText()) {
            TextView textView = new TextView(this.mContext);
            this.tvInput = textView;
            textView.setLayoutParams(new RelativeLayout.LayoutParams((int) (this.mRectUnit.getWidth() * MyApplication.getPracticeScale()), (int) (this.mRectUnit.getHeight() * MyApplication.getPracticeScale())));
            this.tvInput.setId(VIEW_INPUT_TEXTVIEW_ID);
            this.tvInput.setPadding(10, 0, 0, 0);
            this.tvInput.setBackground(null);
            this.tvInput.setOnClickListener(this);
            this.rlViewLayout.addView(this.tvInput);
        }
        if (isSupportRecord()) {
            ImageView imageView2 = new ImageView(this.mContext);
            this.ivRecordSign = imageView2;
            imageView2.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.ivRecordSign.setId(VIEW_RECORD_SIGN_ID);
            this.ivRecordSign.setOnClickListener(this);
            this.rlViewLayout.addView(this.ivRecordSign);
        }
        if (isSupportCameraPhoto()) {
            this.ivThrumb = new ImageView(this.mContext);
            this.ivThrumb.setLayoutParams(new RelativeLayout.LayoutParams(-2, -2));
            this.ivThrumb.setScaleType(ImageView.ScaleType.FIT_START);
            this.ivThrumb.setId(VIEW_THRUMB_ID);
            this.ivThrumb.setOnClickListener(this);
            this.ivThrumb.setOnLongClickListener(new View.OnLongClickListener() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.3
                @Override // android.view.View.OnLongClickListener
                public boolean onLongClick(View v) {
                    if (AnswerRectSubjectiveView.this.mInstance == null) {
                        return true;
                    }
                    AnswerRectSubjectiveView.this.mInstance.showBatchDownUp();
                    AnswerRectSubjectiveView.this.mInstance.setLongClickSubjective(AnswerRectSubjectiveView.this);
                    return true;
                }
            });
            this.rlViewLayout.addView(this.ivThrumb);
        }
        View view = new View(this.mContext);
        this.transparentView = view;
        view.setLayoutParams(new RelativeLayout.LayoutParams((int) (this.mRectUnit.getWidth() * MyApplication.getPracticeScale()), (int) (this.mRectUnit.getHeight() * MyApplication.getPracticeScale())));
        this.transparentView.setId(VIEW_TRANSPARENT);
        this.transparentView.setOnClickListener(this);
        this.transparentView.setVisibility(8);
        this.rlViewLayout.addView(this.transparentView);
    }

    public void loadAnswerCache(String cache) throws Throwable {
        byte[] bArr;
        Log.d("johnson", "loadAnswerCache cache is " + cache);
        try {
            if (SubjectiveAnswerFileUtil.isExistAnswer(this.uid, this.mRectUnit, this.practiceInfo)) {
                int answerFileType = SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, this.mRectUnit, this.practiceInfo);
                Log.d("johnson", "answer type is " + answerFileType);
                if (answerFileType == 1) {
                    switchViewByMode(PracticeMainActivity.Mode.PEN);
                    File file = new File(PracticeHelper.getAnswerLocusPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
                    if (PracticeHelper.getPracticeStatus(this.practiceInfo) == 2 && this.correctLocus != null) {
                        if (file.exists()) {
                            this.mSurface.load(PracticeHelper.getAnswerLocusPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo), this.correctLocus, MyApplication.getPracticeScale());
                            return;
                        } else {
                            this.mSurface.load(this.correctLocus, MyApplication.getPracticeScale());
                            return;
                        }
                    }
                    if (file.exists()) {
                        this.mSurface.load(PracticeHelper.getAnswerLocusPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
                        return;
                    }
                    return;
                }
                if (answerFileType == 2) {
                    switchViewByMode(PracticeMainActivity.Mode.EXPAND);
                    File file2 = new File(PracticeHelper.getAnswerExpandLocusPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
                    File file3 = new File(PracticeHelper.getAnswerExpandLocusThrumb(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
                    if (PracticeHelper.getPracticeStatus(this.practiceInfo) == 2 && (bArr = this.correctLocus) != null) {
                        InkView inkView = this.mSurface;
                        if (inkView != null) {
                            if (bArr.length < 5) {
                                if (file3.exists()) {
                                    ImageLoader.getInstance().displayImage("file://" + file3.getPath(), this.ivThrumb);
                                    return;
                                } else {
                                    this.mSurface.setOnMakeThrumbListener(new InkView.MakeThrumbListener() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.4
                                        @Override // com.mohen.ink.InkView.MakeThrumbListener
                                        public void end(String s) {
                                            Message message = new Message();
                                            message.what = 0;
                                            message.obj = s;
                                            AnswerRectSubjectiveView.this.mHandler.sendMessageDelayed(message, 1000L);
                                        }
                                    });
                                    this.mSurface.saveInkSizeThrumb(file2.getPath(), file3.getPath());
                                    return;
                                }
                            }
                            inkView.setOnMakeThrumbListener(new InkView.MakeThrumbListener() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.5
                                @Override // com.mohen.ink.InkView.MakeThrumbListener
                                public void end(String path) {
                                    Message message = new Message();
                                    message.what = 0;
                                    message.obj = path;
                                    AnswerRectSubjectiveView.this.mHandler.sendMessageDelayed(message, 1000L);
                                }
                            });
                            this.mSurface.saveInkSizeThrumb(file2.getPath(), this.correctLocus, MyApplication.getPracticeScale(), file3.getPath(), this.mRectUnit.getWidth(), this.mRectUnit.getHeight());
                            return;
                        }
                        return;
                    }
                    if (file3.exists()) {
                        ImageLoader.getInstance().displayImage("file://" + file3.getPath(), this.ivThrumb);
                        return;
                    }
                    InkView inkView2 = this.mSurface;
                    if (inkView2 != null) {
                        inkView2.setOnMakeThrumbListener(new InkView.MakeThrumbListener() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.6
                            @Override // com.mohen.ink.InkView.MakeThrumbListener
                            public void end(String s) {
                                Message message = new Message();
                                message.what = 0;
                                message.obj = s;
                                AnswerRectSubjectiveView.this.mHandler.sendMessageDelayed(message, 1000L);
                            }
                        });
                        this.mSurface.saveInkSizeThrumb(file2.getPath(), file3.getPath());
                        return;
                    }
                    return;
                }
                if (answerFileType != 6) {
                    if (answerFileType != 3) {
                        if (answerFileType == 4) {
                            switchViewByMode(PracticeMainActivity.Mode.PHOTO);
                            ImageLoader.getInstance().displayImage("file://" + PracticeHelper.getAnswerPhotoPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo), this.ivThrumb);
                            return;
                        }
                        return;
                    }
                    switchViewByMode(PracticeMainActivity.Mode.RECORD);
                    if (MyApplication.getUiMode() == 0) {
                        this.ivRecordSign.setImageResource(R.drawable.audio_thrumb_sign);
                        return;
                    } else {
                        if (MyApplication.getUiMode() == 1) {
                            this.ivRecordSign.setImageResource(R.drawable.audio_thrumb_sign_eyes);
                            return;
                        }
                        return;
                    }
                }
                switchViewByMode(PracticeMainActivity.Mode.INPUT);
                JSONArray jSONArray = new JSONArray(cache);
                for (int i = 0; i < jSONArray.length(); i++) {
                    if (jSONArray.getJSONObject(i).getString("name").equals(PracticeHelper.SUBMIT_LOCUS_SIGN)) {
                        JSONObject jSONObject = new JSONObject(jSONArray.getJSONObject(i).getString("cfg"));
                        if (this.mRectUnit.getTiId() == jSONObject.getInt("id") && this.mRectUnit.getRectId() == jSONObject.getInt("index") && this.mRectUnit.getSid() == jSONObject.getInt("sid")) {
                            String string = jSONObject.getString("answer");
                            Log.d("johnson", "answer content is " + string);
                            setInputContent(string);
                            TextView textView = this.tvInput;
                            if (textView != null) {
                                textView.setTag(string);
                                String strAnalysisLatex = LatexUtil.analysisLatex(this.mContext, string, 0);
                                Log.d("johnson", "content is " + strAnalysisLatex);
                                if (strAnalysisLatex != null && !strAnalysisLatex.equals("null")) {
                                    RichText.fromHtml(strAnalysisLatex).with(this.mContext).into(this.tvInput, null);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void loadCorrectFromTeacher(byte[] stroke, String hint) {
        boolean z = (stroke == null || stroke.length == 0) ? false : true;
        boolean z2 = (hint == null || hint.equalsIgnoreCase("null")) ? false : true;
        if (z && z2) {
            switchViewByMode(PracticeMainActivity.Mode.PHOTO);
            loadStroke(stroke);
        } else if (z2) {
            switchViewByMode(PracticeMainActivity.Mode.INPUT);
            this.tvInput.setText(hint);
        } else if (z) {
            switchViewByMode(PracticeMainActivity.Mode.PHOTO);
            loadStroke(stroke);
        }
    }

    private void loadStroke(byte[] stroke) {
        if (stroke == null && stroke.length == 0) {
            return;
        }
        this.mSurface.setOnMakeThrumbListener(new InkView.MakeThrumbListener() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.7
            @Override // com.mohen.ink.InkView.MakeThrumbListener
            public void end(String s) {
                ImageLoader.getInstance().displayImage("file://" + s, AnswerRectSubjectiveView.this.ivThrumb);
                AnswerRectSubjectiveView.this.ivThrumb.invalidate();
            }
        });
        this.mSurface.saveInkSizeThrumb(stroke, PracticeHelper.getAnswerPictureCorrectPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View arg0) {
        switch (arg0.getId()) {
            case VIEW_LAYOUT_ID /* 12302 */:
                executeOnClick();
                break;
            case VIEW_SURFACE_THRUMB_ID /* 1230202 */:
                executeOnClick();
                break;
            case VIEW_THRUMB_ID /* 1230203 */:
                executeOnClick();
                break;
            case VIEW_RECORD_SIGN_ID /* 1230204 */:
                if (!AnswerRectClickAuth.isOpenStatus()) {
                    openRecord();
                    break;
                }
                break;
            case VIEW_INPUT_TEXTVIEW_ID /* 1230206 */:
                executeOnClick();
                break;
            case VIEW_TRANSPARENT /* 1230207 */:
                executeOnClick();
                break;
        }
    }

    private void executeOnClick() {
        if (AnswerRectClickAuth.isOpenStatus()) {
            return;
        }
        if (SubjectiveAnswerFileUtil.isExistAnswer(this.uid, this.mRectUnit, this.practiceInfo)) {
            int answerFileType = SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, this.mRectUnit, this.practiceInfo);
            if (answerFileType == 2) {
                if (this.curMode == PracticeMainActivity.Mode.EXPAND) {
                    openExpand();
                    return;
                } else {
                    remindUserAnswerSwitch(false, "");
                    return;
                }
            }
            if (answerFileType == 6) {
                if (this.curMode == PracticeMainActivity.Mode.INPUT) {
                    openInput();
                    return;
                } else {
                    remindUserAnswerSwitch(false, "");
                    return;
                }
            }
            if (answerFileType == 3) {
                if (this.curMode == PracticeMainActivity.Mode.RECORD) {
                    openRecord();
                    return;
                } else {
                    remindUserAnswerSwitch(false, "");
                    return;
                }
            }
            if (answerFileType == 4) {
                if (this.curMode == PracticeMainActivity.Mode.PHOTO) {
                    openPhoto();
                    return;
                } else {
                    remindUserAnswerSwitch(false, "");
                    return;
                }
            }
            if (answerFileType != 1 || this.curMode == PracticeMainActivity.Mode.PEN || this.curMode == PracticeMainActivity.Mode.ERASER) {
                return;
            }
            remindUserAnswerSwitch(false, "");
            return;
        }
        if (this.curMode == PracticeMainActivity.Mode.EXPAND) {
            openExpand();
            return;
        }
        if (this.curMode == PracticeMainActivity.Mode.INPUT) {
            openInput();
            return;
        }
        if (this.curMode == PracticeMainActivity.Mode.RECORD) {
            openRecord();
        } else if (this.curMode == PracticeMainActivity.Mode.PHOTO) {
            openPhoto();
        } else if (this.curMode != PracticeMainActivity.Mode.PEN) {
            PracticeMainActivity.Mode mode = PracticeMainActivity.Mode.ERASER;
        }
    }

    public void setSurfaceThrumb(String file) {
        if (new File(file).exists()) {
            ImageLoader.getInstance().displayImage("file://" + file, this.ivThrumb);
        }
    }

    public void clearSurfaceThrumb() {
        ImageView imageView = this.ivThrumb;
        if (imageView != null) {
            imageView.setImageBitmap(null);
            invalidate();
        }
    }

    public void setPhotoThrumb(String file) {
        if (new File(file).exists()) {
            ImageLoader.getInstance().displayImage("file://" + file, this.ivThrumb);
        }
    }

    public void setRecordSign(String path) {
        if (new File(path).exists()) {
            if (MyApplication.getUiMode() == 0) {
                this.ivRecordSign.setImageResource(R.drawable.audio_thrumb_sign);
            } else if (MyApplication.getUiMode() == 1) {
                this.ivRecordSign.setImageResource(R.drawable.audio_thrumb_sign_eyes);
            }
        }
    }

    public PrintTiRectUnit getmRectUnit() {
        return this.mRectUnit;
    }

    public String getInputContent() {
        return this.inputContent;
    }

    public void setInputContent(String inputContent) {
        this.inputContent = inputContent;
    }

    public int getSetAnswerType() {
        return SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, this.mRectUnit, this.practiceInfo);
    }

    public String getSetAnswerPath() {
        int answerFileType = SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, this.mRectUnit, this.practiceInfo);
        if (answerFileType == 1) {
            return PracticeHelper.getAnswerLocusPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo);
        }
        if (answerFileType == 2) {
            return PracticeHelper.getAnswerExpandLocusPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo);
        }
        if (answerFileType == 3) {
            return PracticeHelper.getAnswerAudioPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo);
        }
        if (answerFileType == 4) {
            return PracticeHelper.getAnswerPhotoPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo);
        }
        return null;
    }

    public void setSupport(int support) {
        this.supportInputType = support;
        removeAllViews();
        addAllView();
    }

    public boolean isSupportCameraPhoto() {
        return ((this.supportInputType & 1) >> 0) == 1;
    }

    public boolean isSupportRecord() {
        return ((this.supportInputType & 16) >> 4) == 1;
    }

    public boolean isSupportText() {
        return ((this.supportInputType & 256) >> 8) == 1;
    }

    public boolean isSupportWriteEraser() {
        return ((this.supportInputType & 4096) >> 12) == 1;
    }

    public boolean isSupportMoreInputTypes() {
        int i = this.supportInputType;
        int i2 = 0;
        while (i != 0) {
            i &= i - 1;
            i2++;
        }
        return i2 > 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openExpand() {
        PracticeDetailActivity practiceDetailActivity = this.mInstance;
        if (practiceDetailActivity != null) {
            practiceDetailActivity.showAllScreen();
        }
        if (AnswerRectClickAuth.isOpenStatus()) {
            return;
        }
        AnswerRectClickAuth.addOrUpdate();
        AnswerRectClickAuth.mInputView.openLocusView(this.uid, this.mRectUnit, this.practiceInfo, this.bitmap.getWidth(), this.mInstance);
        this.mInstance.setFocus(this.mRectUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openInput() {
        openMathKeyboard(this.tvInput);
        PracticeDetailActivity practiceDetailActivity = this.mInstance;
        if (practiceDetailActivity != null) {
            practiceDetailActivity.showAllScreen();
        }
    }

    private void openMathKeyboard(TextView textView) {
        LatexUtil.setParams(this.uid, this.mRectUnit.getTiId() + "", this.mRectUnit.getRectId(), this.mRectUnit.getSid(), PracticeHelper.getPracticeId(this.practiceInfo));
        FragmentManager supportFragmentManager = this.mInstance.getSupportFragmentManager();
        Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("johnson");
        if (fragmentFindFragmentByTag != null) {
            supportFragmentManager.beginTransaction().remove(fragmentFindFragmentByTag).commit();
        }
        KeyboardFragment keyboardFragment = new KeyboardFragment();
        keyboardFragment.setOutSide(textView, MyApplication.isIsOld());
        keyboardFragment.setListener(new KeyboardFragment.FragmentListener() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.8
            @Override // com.tianshaokai.mathkeyboard.KeyboardFragment.FragmentListener
            public void onFragmentDismiss(String content) {
                Log.d("johnson", "fragment dismiss " + content);
                AnswerRectSubjectiveView.this.setInputContent(content);
            }
        });
        supportFragmentManager.beginTransaction().add(keyboardFragment, "johnson").commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openRecord() {
        PracticeDetailActivity practiceDetailActivity = this.mInstance;
        if (practiceDetailActivity != null) {
            practiceDetailActivity.showAllScreen();
        }
        if (AnswerRectClickAuth.isOpenStatus()) {
            return;
        }
        AnswerRectClickAuth.addOrUpdate();
        AnswerRectClickAuth.mInputView.openRecordView(this.uid, this.mRectUnit, this.practiceInfo, this.mInstance);
        this.mInstance.setFocus(this.mRectUnit);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void openPhoto() {
        PracticeDetailActivity practiceDetailActivity = this.mInstance;
        if (practiceDetailActivity != null) {
            practiceDetailActivity.showAllScreen();
        }
        PracticeDetailActivity practiceDetailActivity2 = this.mInstance;
        if (practiceDetailActivity2 != null) {
            practiceDetailActivity2.setFocus(this.mRectUnit);
            if (MyApplication.getDeviceStyle() == 5 || MyApplication.getDeviceStyle() == 9 || MyApplication.getDeviceStyle() == 6 || MyApplication.getDeviceStyle() == 7 || MyApplication.getDeviceStyle() == 8 || MyApplication.getDeviceStyle() == 11 || MyApplication.getDeviceStyle() == 16 || MyApplication.getDeviceStyle() == 17 || MyApplication.getDeviceStyle() == 18 || MyApplication.getDeviceStyle() == 19 || MyApplication.getDeviceStyle() == 20 || MyApplication.getDeviceStyle() == 21 || MyApplication.getDeviceStyle() == 22 || MyApplication.getDeviceStyle() == 23 || MyApplication.getDeviceStyle() == 24 || MyApplication.getDeviceStyle() == 25 || MyApplication.getDeviceStyle() == 26 || MyApplication.getDeviceStyle() == 27 || MyApplication.getDeviceStyle() == 28 || MyApplication.getDeviceStyle() == 29 || MyApplication.getDeviceStyle() == 30) {
                this.mInstance.callTakePicture(this.mRectUnit, false, "");
            } else {
                this.mInstance.callGetPicture(this.mRectUnit);
            }
        }
    }

    public void cancelEdit() {
        if (Config.isPad(this.mContext)) {
            if (!Config.closeWrite) {
                this.mSurface.setAllowEdit(false);
            }
            if (!Config.closeWrite) {
                this.surfaceThrumb.setOnClickListener(null);
            }
        }
        this.tvInput.setOnClickListener(null);
        this.ivThrumb.setOnClickListener(null);
        this.rlViewLayout.setOnClickListener(null);
    }

    public void notifyModeChanged(PracticeMainActivity.Mode mode) {
        Log.d("johnson", "AnswerRectSubjectiveView notifyModeChanged " + mode);
        this.curMode = mode;
        if (mode == PracticeMainActivity.Mode.PEN) {
            InkView.setMode(InkInputMode.INKING);
        } else if (mode == PracticeMainActivity.Mode.ERASER) {
            InkView.setMode(InkInputMode.ERASING);
        }
        if (mode == PracticeMainActivity.Mode.PEN || mode == PracticeMainActivity.Mode.ERASER) {
            this.transparentView.setVisibility(8);
        } else {
            addTransparentViewForWrite();
        }
        if (SubjectiveAnswerFileUtil.isExistAnswer(this.uid, this.mRectUnit, this.practiceInfo)) {
            return;
        }
        switchViewByMode(mode);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void switchViewByMode(PracticeMainActivity.Mode mode) {
        if (mode == PracticeMainActivity.Mode.PEN || mode == PracticeMainActivity.Mode.ERASER) {
            setAllInputTypeUnuse();
            this.mSurface.setVisibility(0);
            this.mSurfaceParent.setVisibility(0);
        } else if (mode == PracticeMainActivity.Mode.EXPAND) {
            setAllInputTypeUnuse();
            this.ivThrumb.setVisibility(0);
        } else if (mode == PracticeMainActivity.Mode.INPUT) {
            setAllInputTypeUnuse();
            this.tvInput.setVisibility(0);
        } else if (mode == PracticeMainActivity.Mode.RECORD) {
            setAllInputTypeUnuse();
            this.ivRecordSign.setVisibility(0);
        } else if (mode == PracticeMainActivity.Mode.PHOTO) {
            setAllInputTypeUnuse();
            this.ivThrumb.setVisibility(0);
        }
        Log.d("johnson", "end switchViewByMode");
    }

    private void addTransparentViewForWrite() {
        InkView inkView = this.mSurface;
        if (inkView == null || inkView.getVisibility() != 0 || this.mSurface.isEmpty()) {
            return;
        }
        this.transparentView.setVisibility(0);
    }

    private void remindUserAnswerSwitch(final boolean isBatchPhotoMove, final String path) {
        this.mDialog.setTitle(this.mContext.getString(R.string.optimize_practice_switch_write_title));
        this.mDialog.setMessage("是否切换为当前模式输入，切换后原输入答案将删除");
        this.mDialog.show();
        this.mDialog.setOnClickBottomListener(new SmallCommonDialog.OnClickBottomListener() { // from class: com.mohen.practice.view.AnswerRectSubjectiveView.9
            @Override // com.mohen.practice.view.SmallCommonDialog.OnClickBottomListener
            public void onPositiveClick() {
                AnswerRectSubjectiveView.this.mDialog.dismiss();
                Log.d("johnson", "onPosition isBatchPhotoMove is " + isBatchPhotoMove);
                if (isBatchPhotoMove) {
                    if (AnswerRectSubjectiveView.this.mCallback != null) {
                        FileUtil.transferFile(path, PracticeHelper.getAnswerPhotoPath(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit.getTiId(), AnswerRectSubjectiveView.this.mRectUnit.getRectId(), AnswerRectSubjectiveView.this.mRectUnit.getSid(), AnswerRectSubjectiveView.this.practiceInfo));
                        AnswerRectSubjectiveView.this.setAllInputTypeUnuse();
                        AnswerRectSubjectiveView.this.ivThrumb.setVisibility(0);
                        ImageLoader.getInstance().displayImage("file://" + path, AnswerRectSubjectiveView.this.ivThrumb);
                        SubjectiveAnswerFileUtil.checkKeepPhoto(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit, AnswerRectSubjectiveView.this.practiceInfo);
                        AnswerRectSubjectiveView.this.mCallback.switchAnswerOk(path);
                        return;
                    }
                    return;
                }
                if (AnswerRectSubjectiveView.this.mSurface != null) {
                    AnswerRectSubjectiveView.this.mSurface.clear();
                }
                AnswerRectSubjectiveView.this.transparentView.setVisibility(8);
                AnswerRectSubjectiveView answerRectSubjectiveView = AnswerRectSubjectiveView.this;
                answerRectSubjectiveView.switchViewByMode(answerRectSubjectiveView.curMode);
                Log.d("johnson", "else curMode is " + AnswerRectSubjectiveView.this.curMode);
                if (AnswerRectSubjectiveView.this.curMode == PracticeMainActivity.Mode.EXPAND) {
                    if (SubjectiveAnswerFileUtil.isExistLocus(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit, AnswerRectSubjectiveView.this.practiceInfo)) {
                        SubjectiveAnswerFileUtil.changeLocusToExpand(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit, AnswerRectSubjectiveView.this.practiceInfo);
                    }
                    AnswerRectSubjectiveView.this.openExpand();
                } else if (AnswerRectSubjectiveView.this.curMode == PracticeMainActivity.Mode.INPUT) {
                    AnswerRectSubjectiveView.this.openInput();
                    SubjectiveAnswerFileUtil.deleteAnswer(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit, AnswerRectSubjectiveView.this.practiceInfo);
                } else if (AnswerRectSubjectiveView.this.curMode == PracticeMainActivity.Mode.RECORD) {
                    AnswerRectSubjectiveView.this.openRecord();
                    SubjectiveAnswerFileUtil.deleteAnswer(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit, AnswerRectSubjectiveView.this.practiceInfo);
                } else if (AnswerRectSubjectiveView.this.curMode == PracticeMainActivity.Mode.PHOTO) {
                    AnswerRectSubjectiveView.this.openPhoto();
                    SubjectiveAnswerFileUtil.deleteAnswer(AnswerRectSubjectiveView.this.uid, AnswerRectSubjectiveView.this.mRectUnit, AnswerRectSubjectiveView.this.practiceInfo);
                }
            }

            @Override // com.mohen.practice.view.SmallCommonDialog.OnClickBottomListener
            public void onNegtiveClick() {
                AnswerRectSubjectiveView.this.mDialog.dismiss();
                if (AnswerRectSubjectiveView.this.mInstance != null) {
                    AnswerRectSubjectiveView.this.mInstance.showAllScreen();
                }
                if (!isBatchPhotoMove || AnswerRectSubjectiveView.this.mCallback == null) {
                    return;
                }
                AnswerRectSubjectiveView.this.mCallback.switchAnswerCancel();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setAllInputTypeUnuse() {
        if (Config.isPad(this.mContext)) {
            if (!Config.closeWrite) {
                this.mSurfaceParent.setVisibility(8);
                this.mSurface.setVisibility(8);
            }
            this.transparentView.setVisibility(8);
        }
        this.tvInput.setVisibility(8);
        this.ivRecordSign.setVisibility(8);
        this.ivThrumb.setVisibility(8);
    }

    public void setBatchPictureAnswer(String path) {
        String answerPhotoPath = PracticeHelper.getAnswerPhotoPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo);
        if (SubjectiveAnswerFileUtil.isExistAnswer(this.uid, this.mRectUnit, this.practiceInfo)) {
            if (SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, this.mRectUnit, this.practiceInfo) != 4) {
                remindUserAnswerSwitch(true, answerPhotoPath);
                return;
            }
            FileUtil.transferFile(path, answerPhotoPath);
            ImageLoader.getInstance().displayImage("file://" + answerPhotoPath, this.ivThrumb);
            BatchPictureCallback batchPictureCallback = this.mCallback;
            if (batchPictureCallback != null) {
                batchPictureCallback.switchAnswerOk(answerPhotoPath);
                return;
            }
            return;
        }
        FileUtil.transferFile(path, answerPhotoPath);
        setAllInputTypeUnuse();
        this.ivThrumb.setVisibility(0);
        ImageLoader.getInstance().displayImage("file://" + answerPhotoPath, this.ivThrumb);
        BatchPictureCallback batchPictureCallback2 = this.mCallback;
        if (batchPictureCallback2 != null) {
            batchPictureCallback2.switchAnswerOk(answerPhotoPath);
        }
    }

    public void setBatchPictureRebackAnswer(String path) {
        FileUtil.transferFile(PracticeHelper.getAnswerPhotoPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo), path);
        this.ivThrumb.setImageBitmap(null);
        BatchPictureRebackCallback batchPictureRebackCallback = this.mRebackCallback;
        if (batchPictureRebackCallback != null) {
            batchPictureRebackCallback.rebackAnswerOk(path);
        }
    }

    public void setMovePictureAnswer(String fromPath) {
        String answerPhotoPath = PracticeHelper.getAnswerPhotoPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo);
        FileUtil.transferFile(fromPath, answerPhotoPath);
        ImageLoader.getInstance().displayImage("file://" + answerPhotoPath, this.ivThrumb);
        invalidate();
    }

    public void clearPictureMark() {
        this.ivThrumb.setImageBitmap(null);
        invalidate();
    }

    public boolean isExistAnswerFile() {
        return SubjectiveAnswerFileUtil.isExistAnswer(this.uid, this.mRectUnit, this.practiceInfo);
    }

    public String getPhotoAnswerNameString() {
        File file = new File(PracticeHelper.getAnswerPhotoPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo));
        return file.getName().substring(0, file.getName().lastIndexOf(LatexConstant.DECIMAL_POINT));
    }
}
