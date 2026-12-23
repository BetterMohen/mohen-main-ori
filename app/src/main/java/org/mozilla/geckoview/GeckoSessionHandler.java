package org.mozilla.geckoview;

import org.mozilla.gecko.util.BundleEventListener;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;

/* JADX INFO: loaded from: classes3.dex */
abstract class GeckoSessionHandler<Delegate> implements BundleEventListener {
    private static final boolean DEBUG = false;
    private static final String LOGTAG = "GeckoSessionHandler";
    private Delegate mDelegate;
    private final String[] mEvents;
    private final String mModuleName;
    private boolean mRegisteredListeners;

    protected abstract void handleMessage(Delegate delegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback);

    GeckoSessionHandler(String str, GeckoSession geckoSession, String[] strArr) {
        this(str, geckoSession, strArr, new String[0]);
    }

    GeckoSessionHandler(String str, GeckoSession geckoSession, String[] strArr, String[] strArr2) {
        geckoSession.handlersCount++;
        this.mModuleName = str;
        this.mEvents = strArr;
        geckoSession.getEventDispatcher().registerUiThreadListener(this, strArr2);
    }

    public Delegate getDelegate() {
        return this.mDelegate;
    }

    public void setDelegate(Delegate delegate, GeckoSession geckoSession) {
        if (this.mDelegate == delegate) {
            return;
        }
        this.mDelegate = delegate;
        if (!this.mRegisteredListeners && delegate != null) {
            geckoSession.getEventDispatcher().registerUiThreadListener(this, this.mEvents);
            this.mRegisteredListeners = true;
        }
        if (geckoSession.isOpen()) {
            GeckoBundle geckoBundle = new GeckoBundle(2);
            geckoBundle.putString("module", this.mModuleName);
            geckoBundle.putBoolean("enabled", isEnabled());
            geckoSession.getEventDispatcher().dispatch("GeckoView:UpdateModuleState", geckoBundle);
        }
    }

    public String getName() {
        return this.mModuleName;
    }

    public boolean isEnabled() {
        return this.mDelegate != null;
    }

    @Override // org.mozilla.gecko.util.BundleEventListener
    public void handleMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
        Delegate delegate = this.mDelegate;
        if (delegate != null) {
            handleMessage(delegate, str, geckoBundle, eventCallback);
        } else {
            handleDefaultMessage(str, geckoBundle, eventCallback);
        }
    }

    protected void handleDefaultMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
        if (eventCallback != null) {
            eventCallback.sendError("No delegate registered");
        }
    }
}
