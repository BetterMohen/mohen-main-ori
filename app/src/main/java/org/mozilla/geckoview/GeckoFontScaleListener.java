package org.mozilla.geckoview;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.provider.Settings;
import android.util.Log;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
final class GeckoFontScaleListener extends ContentObserver {
    private static final float DEFAULT_FONT_SCALE = 1.0f;
    private static final String LOGTAG = "GeckoFontScaleListener";
    private static final GeckoFontScaleListener sInstance = new GeckoFontScaleListener();
    private Context mApplicationContext;
    private boolean mAttached;
    private boolean mEnabled;
    private float mPrevGeckoFontScale;
    private boolean mRunning;
    private GeckoRuntimeSettings mSettings;

    public static GeckoFontScaleListener getInstance() {
        return sInstance;
    }

    private GeckoFontScaleListener() {
        super(ThreadUtils.getUiHandler());
    }

    public void attachToContext(Context context, GeckoRuntimeSettings geckoRuntimeSettings) {
        ThreadUtils.assertOnUiThread();
        if (this.mAttached) {
            Log.w(LOGTAG, "Already attached!");
            return;
        }
        this.mAttached = true;
        this.mSettings = geckoRuntimeSettings;
        this.mApplicationContext = context.getApplicationContext();
        onEnabledChange();
    }

    public void detachFromContext() {
        ThreadUtils.assertOnUiThread();
        if (!this.mAttached) {
            Log.w(LOGTAG, "Already detached!");
            return;
        }
        stop();
        this.mApplicationContext = null;
        this.mSettings = null;
        this.mAttached = false;
    }

    public void setEnabled(boolean z) {
        ThreadUtils.assertOnUiThread();
        this.mEnabled = z;
        onEnabledChange();
    }

    public boolean getEnabled() {
        return this.mEnabled;
    }

    private void onEnabledChange() {
        if (this.mAttached) {
            if (this.mEnabled) {
                start();
            } else {
                stop();
            }
        }
    }

    private void start() {
        if (this.mRunning) {
            return;
        }
        this.mPrevGeckoFontScale = this.mSettings.getFontSizeFactor();
        ContentResolver contentResolver = this.mApplicationContext.getContentResolver();
        contentResolver.registerContentObserver(Settings.System.getUriFor("font_scale"), false, this);
        onSystemFontScaleChange(contentResolver, false);
        this.mRunning = true;
    }

    private void stop() {
        if (this.mRunning) {
            ContentResolver contentResolver = this.mApplicationContext.getContentResolver();
            contentResolver.unregisterContentObserver(this);
            onSystemFontScaleChange(contentResolver, true);
            this.mRunning = false;
        }
    }

    private void onSystemFontScaleChange(ContentResolver contentResolver, boolean z) {
        float f = 1.0f;
        if (!z) {
            float f2 = Settings.System.getFloat(contentResolver, "font_scale", 1.0f);
            if (f2 >= 0.0f) {
                f = f2;
            }
        } else {
            f = this.mPrevGeckoFontScale;
        }
        this.mSettings.setFontSizeFactorInternal(f);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        onSystemFontScaleChange(this.mApplicationContext.getContentResolver(), false);
    }
}
