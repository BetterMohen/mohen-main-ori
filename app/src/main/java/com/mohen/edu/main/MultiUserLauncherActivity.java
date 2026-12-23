package com.mohen.edu.main;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.os.Environment;
import android.util.Log;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.TextView;
import android.widget.Toast;
import com.mohen.edu.main.application.MoHenApplication;
import com.mohen.edu.main.util.PasswordDialog;
import com.mohen.edu.main.util.VersionUtils;
import com.mohen.edu.main.view.CustomWebView;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes.dex */
public class MultiUserLauncherActivity extends BaseActivity {
    private int clickNumber = 0;
    private TextView tvVersion;
    private CustomWebView webview;

    static /* synthetic */ int access$008(MultiUserLauncherActivity multiUserLauncherActivity) {
        int i = multiUserLauncherActivity.clickNumber;
        multiUserLauncherActivity.clickNumber = i + 1;
        return i;
    }

    @Override // com.mohen.edu.main.BaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_multi_user_launcher);
        initView();
        initWebSettings();
        loadLocalWeb();
    }

    private void initView() {
        this.webview = (CustomWebView) findViewById(R.id.web_view);
        TextView textView = (TextView) findViewById(R.id.tvVersion);
        this.tvVersion = textView;
        textView.setText("© Education " + getString(R.string.version_big_describe) + VersionUtils.getVersionCode(this) + " © " + VersionUtils.getVersionName(this).replace("Foxconn", "Sign"));
        this.tvVersion.setOnClickListener(new View.OnClickListener() { // from class: com.mohen.edu.main.MultiUserLauncherActivity.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MultiUserLauncherActivity.access$008(MultiUserLauncherActivity.this);
                if (MultiUserLauncherActivity.this.clickNumber < 10) {
                    if (MultiUserLauncherActivity.this.clickNumber > 6) {
                        MoHenApplication.moHenSelf.showToast(MultiUserLauncherActivity.this.getString(R.string.login_you_have_click_number, new Object[]{MultiUserLauncherActivity.this.clickNumber + ""}));
                        return;
                    }
                    return;
                }
                new PasswordDialog(MultiUserLauncherActivity.this, new PasswordDialog.InputCallback() { // from class: com.mohen.edu.main.MultiUserLauncherActivity.1.1
                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void passwordWrong() {
                        Toast.makeText(MultiUserLauncherActivity.this, MultiUserLauncherActivity.this.getString(R.string.login_password_wrong), 1).show();
                        MultiUserLauncherActivity.this.clickNumber = 0;
                    }

                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void passwordRight() {
                        MultiUserLauncherActivity.this.clickNumber = 0;
                        MultiUserLauncherActivity.this.startActivity(new Intent(MultiUserLauncherActivity.this, (Class<?>) ControlVersionSettingsActivity.class));
                    }

                    @Override // com.mohen.edu.main.util.PasswordDialog.InputCallback
                    public void dialogCancel() {
                        MultiUserLauncherActivity.this.clickNumber = 0;
                    }
                }).createSettingDialog();
            }
        });
    }

    private void initWebSettings() {
        WebSettings settings = this.webview.getSettings();
        settings.setDomStorageEnabled(true);
        settings.setJavaScriptEnabled(true);
        settings.setPluginState(WebSettings.PluginState.ON);
        settings.setUseWideViewPort(true);
        settings.setAllowFileAccess(true);
        settings.setLoadWithOverviewMode(true);
        settings.setCacheMode(2);
        settings.setSupportZoom(false);
        settings.setBuiltInZoomControls(false);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.SINGLE_COLUMN);
        if (Build.VERSION.SDK_INT >= 21) {
            settings.setMixedContentMode(0);
        }
        settings.setUseWideViewPort(true);
        this.webview.clearCache(true);
        this.webview.clearHistory();
        this.webview.setWebChromeClient(new WebChromeClient() { // from class: com.mohen.edu.main.MultiUserLauncherActivity.2
            @Override // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
                Log.d("johnson", "newProgress is " + i);
            }
        });
        this.webview.setWebViewClient(new WebViewClient() { // from class: com.mohen.edu.main.MultiUserLauncherActivity.3
            @Override // android.webkit.WebViewClient
            public void onReceivedError(WebView webView, int i, String str, String str2) {
                super.onReceivedError(webView, i, str, str2);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
            }
        });
    }

    private void loadLocalWeb() {
        if (!new File("/sdcard/mohen/launcher/index.html").exists()) {
            copyAssetsWebToSdcard();
        }
        String str = "file://" + (Environment.getExternalStorageDirectory().getAbsolutePath() + "/mohen/launcher/") + "index.html";
        Log.d("johnson", "load web url is " + str);
        this.webview.loadUrl(str);
    }

    private void copyAssetsWebToSdcard() {
        try {
            File file = new File("/sdcard/mohen/launcher");
            if (!file.exists()) {
                file.mkdirs();
            }
            copyAssetsDir("dist", "/sdcard/mohen/launcher");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void copyAssetsDir(String str, String str2) {
        try {
            String[] list = getAssets().list(str);
            if (list != null && list.length > 0) {
                File file = new File(str2);
                if (!file.exists()) {
                    file.mkdirs();
                }
                for (String str3 : list) {
                    copyAssetsDir(str + "/" + str3, str2 + "/" + str3);
                }
                return;
            }
            InputStream inputStreamOpen = getAssets().open(str);
            File file2 = new File(str2);
            File parentFile = file2.getParentFile();
            if (parentFile != null && !parentFile.exists()) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            byte[] bArr = new byte[4096];
            while (true) {
                int i = inputStreamOpen.read(bArr);
                if (i != -1) {
                    fileOutputStream.write(bArr, 0, i);
                } else {
                    fileOutputStream.flush();
                    fileOutputStream.close();
                    inputStreamOpen.close();
                    return;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
