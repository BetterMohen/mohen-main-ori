package com.mohen.edu.main;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.Bundle;
import android.provider.Settings;
import android.util.Log;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.SeekBar;
import org.apache.commons.lang.time.DateUtils;

/* JADX INFO: loaded from: classes.dex */
public class SystemInfoActivity extends BaseActivity {
    private LinearLayout llScreenTimeLayout;
    private RadioButton rb30;
    private RadioButton rb300;
    private RadioButton rb60;
    private RadioButton rb600;
    private SeekBar sbBrightness;

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_system_info);
        initView();
    }

    private void initView() {
        SeekBar seekBar = (SeekBar) findViewById(R.id.sbBrightness);
        this.sbBrightness = seekBar;
        seekBar.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() { // from class: com.mohen.edu.main.SystemInfoActivity.1
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStartTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onStopTrackingTouch(SeekBar seekBar2) {
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public void onProgressChanged(SeekBar seekBar2, int i, boolean z) {
                SystemInfoActivity.this.setBrightnessProgress(i);
            }
        });
        this.llScreenTimeLayout = (LinearLayout) findViewById(R.id.llScreenTimeLayout);
        this.rb30 = (RadioButton) findViewById(R.id.rb30);
        this.rb60 = (RadioButton) findViewById(R.id.rb60);
        this.rb300 = (RadioButton) findViewById(R.id.rb300);
        this.rb600 = (RadioButton) findViewById(R.id.rb600);
        this.rb30.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb60.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb300.setOnCheckedChangeListener(new MyOnCheckChangedListener());
        this.rb600.setOnCheckedChangeListener(new MyOnCheckChangedListener());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setBrightnessProgress(int i) {
        ContentResolver contentResolver = getContentResolver();
        Uri uriFor = Settings.System.getUriFor("screen_brightness");
        Settings.System.putInt(contentResolver, "screen_brightness", i);
        contentResolver.notifyChange(uriFor, null);
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        super.onResume();
        try {
            int i = Settings.System.getInt(getContentResolver(), "screen_off_timeout");
            Log.d("johnson", "current timeout is " + i);
            if (i == 30000) {
                this.rb30.setChecked(true);
            } else if (i == 60000) {
                this.rb60.setChecked(true);
            } else if (i == 300000) {
                this.rb300.setChecked(true);
            } else if (i == 600000) {
                this.rb600.setChecked(true);
            }
        } catch (Settings.SettingNotFoundException e) {
            e.printStackTrace();
        }
    }

    private class MyOnCheckChangedListener implements CompoundButton.OnCheckedChangeListener {
        private MyOnCheckChangedListener() {
        }

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (compoundButton.getId() == R.id.rb30) {
                if (z) {
                    Settings.System.putInt(SystemInfoActivity.this.getContentResolver(), "screen_off_timeout", 30000);
                }
            } else if (compoundButton.getId() == R.id.rb60) {
                if (z) {
                    Settings.System.putInt(SystemInfoActivity.this.getContentResolver(), "screen_off_timeout", DateUtils.MILLIS_IN_MINUTE);
                }
            } else if (compoundButton.getId() == R.id.rb300) {
                if (z) {
                    Settings.System.putInt(SystemInfoActivity.this.getContentResolver(), "screen_off_timeout", 300000);
                }
            } else if (compoundButton.getId() == R.id.rb600 && z) {
                Settings.System.putInt(SystemInfoActivity.this.getContentResolver(), "screen_off_timeout", 600000);
            }
        }
    }
}
