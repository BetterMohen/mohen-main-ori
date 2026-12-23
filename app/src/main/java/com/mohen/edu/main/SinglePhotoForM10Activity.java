package com.mohen.edu.main;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.edu.main.util.UriUtils;
import java.io.File;

/* JADX INFO: loaded from: classes.dex */
public class SinglePhotoForM10Activity extends BaseActivity {
    String fileName = null;
    int requestCode = -1;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("johnson", "~~~~~~~~~~~~~~~~~~~~~~~~~M10 take photo");
        setContentView(R.layout.activity_single_photo_for_layout);
        init();
    }

    private void init() {
        this.fileName = getIntent().getStringExtra(JSONDataFlag.JSON_FLAG_FILENAME);
        this.requestCode = getIntent().getIntExtra("requestCode", 0);
        Intent intent = new Intent();
        intent.setAction("android.media.action.IMAGE_CAPTURE");
        intent.addCategory("android.intent.category.DEFAULT");
        File file = new File(this.fileName);
        Log.d("johnson", "photo temp file is " + file.getPath());
        if (!file.exists()) {
            file.delete();
        }
        intent.putExtra("output", UriUtils.getUri(this.mContext, intent, file));
        startActivityForResult(intent, this.requestCode);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int i, int i2, Intent intent) {
        Log.d("johnson", "photo m10 onActivityResult");
        setResult(-1);
        finish();
    }
}
