package com.mohen.practice.view;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.mohen.practice.MyApplication;
import com.mohen.practice.R;
import com.mohen.practice.activity.PracticeMainActivity;
import com.mohen.practice.cfg.MediaHelper;
import com.mohen.practice.cfg.PracticeHelper;
import com.mohen.practice.entity.AttachEntity;
import com.mohen.practice.utils.BitmapUtil;
import com.mohen.practice.utils.FileOpenUtil;
import com.mohen.practice.utils.FileType;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class AttachView extends RelativeLayout implements View.OnClickListener {
    public static final int ID_IMAGE = 1;
    public static final int ID_PLAY = 3;
    public static final int ID_PROGRESS = 2;
    private AttachEntity curEntity;
    private ImageView image;
    private ImageView imagePlay;
    private Context mContext;
    private PracticeMainActivity mInstance;
    private MediaHelper mMediaHelper;
    private CircularProgressView mProgressView;
    private String playSign;
    private String practiceInfo;
    private int width;

    public AttachView(Context context, AttributeSet attrs, int defStyleAttr, int defStyleRes) {
        super(context, attrs, defStyleAttr, defStyleRes);
        this.playSign = null;
        init(context);
    }

    public AttachView(Context context, AttributeSet attrs, int defStyleAttr) {
        super(context, attrs, defStyleAttr);
        this.playSign = null;
        init(context);
    }

    public AttachView(Context context, AttributeSet attrs) {
        super(context, attrs);
        this.playSign = null;
        init(context);
    }

    public AttachView(Context mContext, AttachEntity entity, int width, String practiceInfo, PracticeMainActivity mInstance, MediaHelper mMediaHelper) {
        super(mContext, null);
        this.playSign = null;
        init(mContext);
        this.curEntity = entity;
        this.width = width;
        this.practiceInfo = practiceInfo;
        this.mInstance = mInstance;
        this.mMediaHelper = mMediaHelper;
        this.playSign = MediaHelper.makePlaySignString(MyApplication.getUserId(), 0, this.curEntity.getTiId(), this.curEntity.getId(), 0, practiceInfo);
        addView();
    }

    private void init(Context context) {
        this.mContext = context;
        setWillNotDraw(false);
    }

    private void addView() {
        CircularProgressView circularProgressView = new CircularProgressView(this.mContext);
        this.mProgressView = circularProgressView;
        circularProgressView.setId(2);
        this.mProgressView.setBackWidth(5);
        this.mProgressView.setProgWidth(6);
        this.mProgressView.setBackColor(R.color.blue);
        this.mProgressView.setProgColor(R.color.white);
        this.mProgressView.setLayoutParams(new RelativeLayout.LayoutParams((int) ((this.curEntity.getWidth() * MyApplication.getPracticeScale()) + 40.0f), (int) ((this.curEntity.getHeight() * MyApplication.getPracticeScale()) + 40.0f)));
        this.mProgressView.setVisibility(8);
        addView(this.mProgressView);
        ImageView imageView = new ImageView(this.mContext);
        this.image = imageView;
        imageView.setId(1);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams((int) (this.curEntity.getWidth() * MyApplication.getPracticeScale()), (int) (this.curEntity.getHeight() * MyApplication.getPracticeScale()));
        if (FileType.isAudioFileType(this.curEntity.getName())) {
            layoutParams.leftMargin = 20;
            layoutParams.topMargin = 20;
        }
        this.image.setLayoutParams(layoutParams);
        this.image.setImageBitmap(BitmapUtil.stringToBitmap(this.curEntity.getIcon()));
        this.image.setOnClickListener(this);
        addView(this.image);
        ImageView imageView2 = new ImageView(this.mContext);
        this.imagePlay = imageView2;
        imageView2.setId(3);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) (this.curEntity.getWidth() * MyApplication.getPracticeScale()), (int) (this.curEntity.getHeight() * MyApplication.getPracticeScale()));
        if (FileType.isAudioFileType(this.curEntity.getName())) {
            layoutParams2.leftMargin = 20;
            layoutParams2.topMargin = 20;
        }
        this.imagePlay.setLayoutParams(layoutParams2);
        this.imagePlay.setImageResource(R.drawable.audio_play);
        this.imagePlay.setVisibility(8);
        this.imagePlay.setOnClickListener(this);
        addView(this.imagePlay);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v) {
        if (v.getId() == 1) {
            String str = PracticeHelper.SHEET_METE + PracticeHelper.getPracticeAttachName(MyApplication.getUserId(), this.practiceInfo, this.curEntity.getTiId(), this.curEntity.getId(), this.curEntity.getName());
            if (FileType.isVideoFileType(str)) {
                try {
                    ComponentName componentName = new ComponentName("com.mohen.edu.videoplayer", "com.mohen.edu.videoplayer.MainActivity");
                    Intent intent = new Intent();
                    intent.setComponent(componentName);
                    intent.setFlags(268435456);
                    intent.putExtra("videoPath", str);
                    this.mContext.startActivity(intent);
                    return;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            }
            if (FileType.isAudioFileType(str)) {
                if (this.mMediaHelper.getPlaySignString() == null) {
                    this.mMediaHelper.setPlaySignString(this.playSign);
                    this.mMediaHelper.play(str, this.curEntity.getTiId(), this.curEntity.getId());
                    showAudioPlayProgress();
                    this.mMediaHelper.keepUpdate();
                    return;
                }
                if (this.mMediaHelper.getPlaySignString().equalsIgnoreCase(this.playSign)) {
                    if (this.mMediaHelper.isPlaying()) {
                        this.mMediaHelper.pause();
                        showAudioPause();
                        this.mMediaHelper.pauseUpdate();
                        return;
                    } else {
                        this.mMediaHelper.restart();
                        this.mMediaHelper.keepUpdate();
                        return;
                    }
                }
                if (this.mMediaHelper.isPlaying()) {
                    this.mMediaHelper.stop();
                } else {
                    this.mMediaHelper.reset();
                }
                this.mMediaHelper.setPlaySignString(this.playSign);
                this.mMediaHelper.play(str, this.curEntity.getTiId(), this.curEntity.getId());
                showAudioPlayProgress();
                this.mMediaHelper.keepUpdate();
                return;
            }
            FileOpenUtil.openFile(str, new File(str), this.mContext);
            return;
        }
        if (v.getId() == 3) {
            this.mMediaHelper.restart();
            this.mMediaHelper.keepUpdate();
            hideAudioPause();
        }
    }

    private void showAudioPlayProgress() {
        this.mProgressView.setVisibility(0);
        invalidate();
    }

    private void hideAudioPlayProgress() {
        this.mProgressView.setVisibility(8);
        invalidate();
    }

    private void showAudioPause() {
        this.imagePlay.setVisibility(0);
        invalidate();
    }

    private void hideAudioPause() {
        this.imagePlay.setVisibility(8);
        invalidate();
    }

    public void updateAudioProgress(int progress) {
        this.mProgressView.setProgress(progress);
    }

    public void restore() {
        hideAudioPlayProgress();
        hideAudioPause();
    }

    public AttachEntity getCurEntity() {
        return this.curEntity;
    }
}
