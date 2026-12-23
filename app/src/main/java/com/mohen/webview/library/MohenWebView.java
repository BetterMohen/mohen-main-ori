package com.mohen.webview.library;

import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.mohen.edu.main.util.UpgradeConfig;
import java.util.List;
import org.mozilla.geckoview.AllowOrDeny;
import org.mozilla.geckoview.GeckoResult;
import org.mozilla.geckoview.GeckoRuntime;
import org.mozilla.geckoview.GeckoSession;
import org.mozilla.geckoview.GeckoSessionSettings;
import org.mozilla.geckoview.GeckoView;
import org.mozilla.geckoview.WebExtension;
import org.mozilla.geckoview.WebRequestError;

/* JADX INFO: loaded from: classes2.dex */
public class MohenWebView extends FrameLayout {
    private static final String BRIDGE_SCHEME = "mohenbridge://";
    private static final String EXTENSION_ID = "geckobridge@mohen.local";
    private static final String EXTENSION_LOCATION = "resource://android/assets/geckobridge/";
    private static final String TAG = "MohenWebView";
    private BridgeListener mBridgeListener;
    private boolean mCanGoBack;
    private String mCurrentUrl;
    private boolean mExtensionReady;
    private GeckoView mGeckoView;
    private String mPendingUrl;
    private ProgressBar mProgressBar;
    private TextView mProgressHint;
    private GeckoSession mSession;

    public interface BridgeListener {
        void onBridgeMessage(String json);
    }

    public MohenWebView(Context context) {
        this(context, null);
    }

    public MohenWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        init(context);
    }

    private void init(Context context) {
        GeckoRuntime geckoRuntime = GeckoRuntimeHolder.get(context);
        GeckoSession geckoSession = new GeckoSession(new GeckoSessionSettings.Builder().userAgentMode(0).viewportMode(0).userAgentOverride("Mozilla/5.0 (Linux; Android 10; wv) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/114.0.5735.131 Mobile Safari/537.36").build());
        this.mSession = geckoSession;
        geckoSession.setProgressDelegate(new GeckoSession.ProgressDelegate() { // from class: com.mohen.webview.library.MohenWebView.1
            @Override // org.mozilla.geckoview.GeckoSession.ProgressDelegate
            public void onSecurityChange(GeckoSession session, GeckoSession.ProgressDelegate.SecurityInformation securityInfo) {
            }

            @Override // org.mozilla.geckoview.GeckoSession.ProgressDelegate
            public void onSessionStateChange(GeckoSession session, GeckoSession.SessionState sessionState) {
            }

            @Override // org.mozilla.geckoview.GeckoSession.ProgressDelegate
            public void onPageStart(GeckoSession session, String url) {
                Log.i(MohenWebView.TAG, "onPageStart: " + url);
            }

            @Override // org.mozilla.geckoview.GeckoSession.ProgressDelegate
            public void onProgressChange(GeckoSession session, int progress) {
                if (progress >= 100) {
                    MohenWebView.this.hideLoading();
                } else {
                    MohenWebView.this.showLoading(progress);
                }
            }

            @Override // org.mozilla.geckoview.GeckoSession.ProgressDelegate
            public void onPageStop(GeckoSession session, boolean success) {
                MohenWebView.this.hideLoading();
            }
        });
        this.mSession.setNavigationDelegate(new GeckoSession.NavigationDelegate() { // from class: com.mohen.webview.library.MohenWebView.2
            @Override // org.mozilla.geckoview.GeckoSession.NavigationDelegate
            public void onCanGoForward(GeckoSession session, boolean value) {
            }

            @Override // org.mozilla.geckoview.GeckoSession.NavigationDelegate
            public void onLocationChange(GeckoSession session, String url) {
                MohenWebView.this.mCurrentUrl = url;
            }

            @Override // org.mozilla.geckoview.GeckoSession.NavigationDelegate
            public void onLocationChange(GeckoSession session, String url, List<GeckoSession.PermissionDelegate.ContentPermission> perms) {
                MohenWebView.this.mCurrentUrl = url;
            }

            @Override // org.mozilla.geckoview.GeckoSession.NavigationDelegate
            public void onCanGoBack(GeckoSession session, boolean value) {
                MohenWebView.this.mCanGoBack = value;
            }

            @Override // org.mozilla.geckoview.GeckoSession.NavigationDelegate
            public GeckoResult<AllowOrDeny> onLoadRequest(GeckoSession session, GeckoSession.NavigationDelegate.LoadRequest request) {
                String str = request.uri;
                if (str == null) {
                    return GeckoResult.deny();
                }
                if (str.startsWith(MohenWebView.BRIDGE_SCHEME)) {
                    MohenWebView.this.dispatchBridge(str);
                    return GeckoResult.deny();
                }
                if (str.startsWith("http://") || str.startsWith("https://") || str.startsWith("file://") || str.startsWith("about:") || str.startsWith("resource://")) {
                    return GeckoResult.allow();
                }
                try {
                    Intent intent = new Intent(UpgradeConfig._INSTALL_ACTION, Uri.parse(str));
                    intent.addFlags(268435456);
                    MohenWebView.this.getContext().startActivity(intent);
                } catch (Exception e) {
                    Log.e(MohenWebView.TAG, "无法打开外部链接: " + str, e);
                }
                return GeckoResult.deny();
            }

            @Override // org.mozilla.geckoview.GeckoSession.NavigationDelegate
            public GeckoResult<AllowOrDeny> onSubframeLoadRequest(GeckoSession session, GeckoSession.NavigationDelegate.LoadRequest request) {
                String str = request.uri;
                if (str != null && str.startsWith(MohenWebView.BRIDGE_SCHEME)) {
                    MohenWebView.this.dispatchBridge(str);
                    return GeckoResult.deny();
                }
                return GeckoResult.allow();
            }

            @Override // org.mozilla.geckoview.GeckoSession.NavigationDelegate
            public GeckoResult<GeckoSession> onNewSession(GeckoSession session, String uri) {
                return GeckoResult.fromValue(null);
            }

            @Override // org.mozilla.geckoview.GeckoSession.NavigationDelegate
            public GeckoResult<String> onLoadError(GeckoSession session, String uri, WebRequestError error) {
                Log.e(MohenWebView.TAG, "onLoadError: uri=" + uri + ", code=" + error.code + ", category=" + error.category);
                return GeckoResult.fromValue(null);
            }
        });
        this.mSession.open(geckoRuntime);
        GeckoView geckoView = new GeckoView(context);
        this.mGeckoView = geckoView;
        addView(geckoView, new FrameLayout.LayoutParams(-1, -1));
        this.mGeckoView.setSession(this.mSession);
        initLoadingView(context);
        installBridgeExtension(geckoRuntime);
    }

    private void initLoadingView(Context context) {
        this.mProgressBar = new ProgressBar(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dp(40), dp(40));
        layoutParams.gravity = 1;
        this.mProgressBar.setLayoutParams(layoutParams);
        this.mProgressHint = new TextView(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 17;
        layoutParams2.topMargin = dp(60);
        this.mProgressHint.setLayoutParams(layoutParams2);
        this.mProgressHint.setTextColor(Color.parseColor("#4A90E2"));
        this.mProgressHint.setTextSize(16.0f);
        addView(this.mProgressBar);
        addView(this.mProgressHint);
        hideLoading();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void showLoading(int progress) {
        this.mProgressBar.setVisibility(0);
        this.mProgressHint.setVisibility(0);
        this.mProgressHint.setText("正在加载" + progress + "%，请稍后...");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void hideLoading() {
        this.mProgressBar.setVisibility(8);
        this.mProgressHint.setVisibility(8);
    }

    private void installBridgeExtension(GeckoRuntime runtime) {
        runtime.getWebExtensionController().ensureBuiltIn(EXTENSION_LOCATION, EXTENSION_ID).accept(new GeckoResult.Consumer<WebExtension>() { // from class: com.mohen.webview.library.MohenWebView.3
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public void accept(WebExtension extension) {
                MohenWebView.this.mExtensionReady = true;
                Log.i(MohenWebView.TAG, "桥接扩展已就绪: " + (extension != null ? extension.id : "null"));
                if (MohenWebView.this.mPendingUrl != null) {
                    MohenWebView.this.mSession.loadUri(MohenWebView.this.mPendingUrl);
                }
            }
        }, null);
    }

    public void loadUrl(String url) {
        this.mPendingUrl = url;
        if (this.mExtensionReady) {
            this.mSession.loadUri(url);
        }
    }

    public boolean goBack() {
        GeckoSession geckoSession = this.mSession;
        if (geckoSession == null || !this.mCanGoBack) {
            return false;
        }
        geckoSession.goBack();
        return true;
    }

    public String getCurrentUrl() {
        return this.mCurrentUrl;
    }

    public void setBridgeListener(BridgeListener listener) {
        this.mBridgeListener = listener;
    }

    public void destroy() {
        GeckoSession geckoSession = this.mSession;
        if (geckoSession != null) {
            geckoSession.close();
            this.mSession = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dispatchBridge(String uri) {
        if (this.mBridgeListener == null) {
            return;
        }
        try {
            final String queryParameter = Uri.parse(uri).getQueryParameter("data");
            if (queryParameter == null) {
                return;
            }
            post(new Runnable() { // from class: com.mohen.webview.library.MohenWebView.4
                @Override // java.lang.Runnable
                public void run() {
                    if (MohenWebView.this.mBridgeListener != null) {
                        MohenWebView.this.mBridgeListener.onBridgeMessage(queryParameter);
                    }
                }
            });
        } catch (Exception e) {
            Log.e(TAG, "解析桥接请求失败: " + uri, e);
        }
    }

    private int dp(int value) {
        return Math.round(getResources().getDisplayMetrics().density * value);
    }
}
