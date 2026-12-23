package com.mohen.practice.view;

import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.mohen.ink.InkView;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.activity.AnswerPictureShowActivity;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.entity.PrintTiRectUnit;
import com.mohen.practice.listener.AnswerRectClickListener;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.PracticePenUtils;
import com.mohen.practice.utils.SubjectiveAnswerFileUtil;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class DynamicLinearLayout extends LinearLayout {
    private String answerPath;
    private int answerType;
    private byte[] correctLocus;
    private boolean hasAddImage;
    private ImageView image;
    private AnswerRectClickListener mAnswerRectClickListener;
    private Context mContext;
    private PrintTiRectUnit mRectUnit;
    private String practiceInfo;
    private int practiceStatus;
    private ImageView supportImage;
    private InkView surface;
    private String uid;

    public DynamicLinearLayout(Context context) {
        super(context);
        this.hasAddImage = false;
        this.answerType = 1;
        this.practiceStatus = 0;
        init(context);
    }

    public DynamicLinearLayout(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.hasAddImage = false;
        this.answerType = 1;
        this.practiceStatus = 0;
        init(context);
    }

    public DynamicLinearLayout(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.hasAddImage = false;
        this.answerType = 1;
        this.practiceStatus = 0;
        init(context);
    }

    public DynamicLinearLayout(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.hasAddImage = false;
        this.answerType = 1;
        this.practiceStatus = 0;
        init(context);
    }

    private void init(Context context) {
        this.mContext = context;
        setOrientation(0);
        MyApplication myApplication = MyApplication.self;
        this.uid = MyApplication.getUserId();
        init();
    }

    public void setAnswerRectDescribe(PrintTiRectUnit mRectUnit, int practiceStatus, String practiceInfo) {
        this.mRectUnit = mRectUnit;
        this.practiceStatus = practiceStatus;
        this.practiceInfo = practiceInfo;
        if (!practiceInfo.equals("")) {
            loadTempImage();
            if (new File(PracticeHelper.getPrepareAnswerFilePath(mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)).exists()) {
                this.supportImage.setImageBitmap(BitmapUtil.convertToBitmap(PracticeHelper.getPrepareAnswerFilePath(mRectUnit.getTiId(), mRectUnit.getRectId(), mRectUnit.getSid(), practiceInfo)));
            }
            this.image.setOnClickListener(new MyClickListener(SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, mRectUnit, practiceInfo)));
        }
        InkView inkView = new InkView(this.mContext);
        this.surface = inkView;
        inkView.setUserId(this.uid);
        PracticePenUtils.setPenStrokeSize(this.surface);
        this.surface.setAllowEdit(true);
        this.surface.setLayoutParams(new RelativeLayout.LayoutParams(mRectUnit.getWidth(), mRectUnit.getHeight()));
        this.surface.setVisibility(8);
        addView(this.surface);
    }

    public void setMeClickListener(AnswerRectClickListener mListener) {
        this.mAnswerRectClickListener = mListener;
        setOnClickListener(mListener);
        this.mRectUnit.setAnswerType(getAnswerType());
    }

    private void init() {
        ImageView imageView = new ImageView(this.mContext);
        this.image = imageView;
        imageView.setLayoutParams(new LinearLayout.LayoutParams(10, 10));
        ImageView imageView2 = new ImageView(this.mContext);
        this.supportImage = imageView2;
        imageView2.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
        this.supportImage.setVisibility(8);
        addView(this.image);
        addView(this.supportImage);
    }

    public void setImageViewResource(int type, String path) {
        if (type == 1) {
            this.image.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.image.setImageBitmap(BitmapUtil.convertToBitmap(path));
            setAddImage(true);
        } else if (type == 3) {
            setImageViewParams(this.image);
            this.image.setImageResource(R.drawable.audio_thrumb_sign);
            setAddImage(true);
        } else if (type == 4) {
            setImageViewParams(this.image);
            this.image.setImageResource(R.drawable.photo_thrumb_sign);
            setAddImage(true);
        }
        invalidate();
    }

    private void loadTempImage() {
        int answerFileType = SubjectiveAnswerFileUtil.getAnswerFileType(this.mContext, this.uid, this.mRectUnit, this.practiceInfo);
        if (answerFileType == 1) {
            this.image.setLayoutParams(new LinearLayout.LayoutParams(-2, -2));
            this.image.setOnClickListener(new MyClickListener(1));
            if (new File(PracticeHelper.getLocusThrumbPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo)).exists()) {
                this.image.setImageBitmap(BitmapUtil.convertToBitmap(PracticeHelper.getLocusThrumbPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo)));
                setAddImage(true);
                invalidate();
                setAnswerInfo(PracticeHelper.getAnswerLocusPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo), 1);
                return;
            }
            return;
        }
        if (answerFileType == 3) {
            setImageViewParams(this.image);
            this.image.setImageResource(R.drawable.audio_thrumb_sign);
            setAddImage(true);
            invalidate();
            setAnswerInfo(PracticeHelper.getAnswerAudioPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo), 3);
            return;
        }
        if (answerFileType == 4) {
            setImageViewParams(this.image);
            this.image.setImageResource(R.drawable.photo_thrumb_sign);
            setAddImage(true);
            invalidate();
            setAnswerInfo(PracticeHelper.getAnswerPhotoPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo), 4);
        }
    }

    private class MyClickListener implements View.OnClickListener {
        private int type;

        public MyClickListener(int type) {
            this.type = type;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View arg0) {
            if (DynamicLinearLayout.this.mRectUnit.getAnswerType() == 4) {
                DynamicLinearLayout.this.lookPicture();
            } else {
                DynamicLinearLayout.this.mAnswerRectClickListener.open();
            }
        }
    }

    public void showLocusThrumb(boolean show) {
        if (!show && new File(PracticeHelper.getPrepareAnswerFilePath(this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo)).exists()) {
            this.image.setVisibility(8);
            this.supportImage.setVisibility(0);
        } else {
            this.image.setVisibility(0);
            this.supportImage.setVisibility(8);
        }
        invalidate();
    }

    public PrintTiRectUnit getPrintTiRectUnit() {
        return this.mRectUnit;
    }

    public AnswerRectClickListener getDoubleClickListener() {
        return this.mAnswerRectClickListener;
    }

    public void setCorrectLocus(byte[] buffer) {
        this.correctLocus = buffer;
    }

    public byte[] getCorrectLocus() {
        return this.correctLocus;
    }

    public void setAddImage(boolean hasAddImage) {
        this.hasAddImage = hasAddImage;
    }

    public boolean hasAddImage() {
        return this.hasAddImage;
    }

    public String getAnswerFilePath() {
        return this.answerPath;
    }

    public void setAnswerInfo(String answerPath, int type) {
        this.answerPath = answerPath;
        this.answerType = type;
        if (this.mAnswerRectClickListener != null) {
            this.mRectUnit.setAnswerType(type);
        }
    }

    public int getAnswerType() {
        return this.answerType;
    }

    public void showWriteSurface() {
        this.surface.setVisibility(0);
        invalidate();
    }

    private void setImageViewParams(ImageView view) {
        int iMin;
        float f = 26;
        float width = this.mRectUnit.getWidth() / f;
        float height = this.mRectUnit.getHeight() / f;
        int i = 39;
        if (width < 1.0d || height < 1.0d) {
            int iMin2 = (int) (Math.min(width, height) * 39.0f);
            iMin = (int) (Math.min(width, height) * 39.0f);
            i = iMin2;
        } else {
            iMin = 39;
        }
        view.setLayoutParams(new LinearLayout.LayoutParams(i, iMin));
        view.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lookPicture() {
        String locusThrumbPath = PracticeHelper.getLocusThrumbPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo);
        String answerPictureCorrectPath = PracticeHelper.getAnswerPictureCorrectPath(this.uid, this.mRectUnit.getTiId(), this.mRectUnit.getRectId(), this.mRectUnit.getSid(), this.practiceInfo);
        Intent intent = new Intent();
        intent.putExtra(AnswerPictureShowActivity.PICTURE_PATH_KEY, locusThrumbPath);
        intent.putExtra(AnswerPictureShowActivity.PICTURE_CORRECT_KEY, answerPictureCorrectPath);
        intent.setClass(this.mContext, AnswerPictureShowActivity.class);
        this.mContext.startActivity(intent);
    }
}
