package com.mohen.practice.activity;

import android.os.Bundle;
import android.widget.ImageView;
import com.mohen.practice.R;
import com.nostra13.universalimageloader.core.ImageLoader;

/* JADX INFO: loaded from: classes2.dex */
public class AnswerPictureShowActivity extends BaseAppcompatActivity {
    public static final String PICTURE_CORRECT_KEY = "picture_correct";
    public static final String PICTURE_PATH_KEY = "picture_path";
    private ImageView ivAnswerCorrect;
    private ImageView ivAnswerPicture;
    private String pictureCorrectPath;
    private String picturePath;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_answer_picture_show);
        initView();
        init();
    }

    private void initView() {
        this.ivAnswerPicture = (ImageView) findViewById(R.id.ivAnswerPicture);
        this.ivAnswerCorrect = (ImageView) findViewById(R.id.ivAnswerCorrect);
    }

    private void init() {
        this.picturePath = getIntent().getStringExtra(PICTURE_PATH_KEY);
        this.pictureCorrectPath = getIntent().getStringExtra(PICTURE_CORRECT_KEY);
        if (!this.picturePath.equals("")) {
            ImageLoader.getInstance().displayImage("file://" + this.picturePath, this.ivAnswerPicture);
        }
        if (this.pictureCorrectPath.equals("")) {
            return;
        }
        ImageLoader.getInstance().displayImage("file://" + this.pictureCorrectPath, this.ivAnswerCorrect);
    }
}
