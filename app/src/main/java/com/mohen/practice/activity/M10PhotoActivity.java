package com.mohen.practice.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.mohen.edu.main.response.JSONDataFlag;
import com.mohen.practice.R;
import com.mohen.practice.utils.UriUtils;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class M10PhotoActivity extends BaseAppcompatActivity {
    String fileName = null;
    int requestCode = -1;

    @Override // com.mohen.practice.activity.BaseAppcompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Log.d("johnson", "~~~~~~~~~~~~~~~~~~~~~~~~~M10 take photo");
        setContentView(R.layout.activity_m_single_photo);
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
        intent.putExtra("output", UriUtils.getUri(getApplicationContext(), intent, file));
        startActivityForResult(intent, this.requestCode);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        Log.d("johnson", "photo m10 onActivityResult");
        setResult(-1);
        finish();
    }
}
