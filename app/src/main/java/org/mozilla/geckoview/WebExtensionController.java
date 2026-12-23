package org.mozilla.geckoview;

import android.os.Build;
import android.util.Log;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.mohen.edu.main.CommonWebViewActivity;
import com.mohen.edu.main.application.MoHenApplication;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import org.json.JSONException;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.MultiMap;
import org.mozilla.gecko.util.BundleEventListener;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;

/* JADX INFO: loaded from: classes3.dex */
public class WebExtensionController {
    private static final String LOGTAG = "WebExtension";
    private DebuggerDelegate mDebuggerDelegate;
    private final HashMap<Integer, WebExtension.Download> mDownloads;
    private ExtensionStore mExtensions;
    private Internals mInternals;
    private final WebExtension.Listener<WebExtension.TabDelegate> mListener;
    private PromptDelegate mPromptDelegate;
    final WebExtension.DelegateControllerProvider mDelegateControllerProvider = new WebExtension.DelegateControllerProvider() { // from class: org.mozilla.geckoview.WebExtensionController.1
        @Override // org.mozilla.geckoview.WebExtension.DelegateControllerProvider
        public WebExtension.DelegateController controllerFor(WebExtension webExtension) {
            return WebExtensionController.this.new DelegateController(webExtension);
        }
    };
    private final MultiMap<MessageRecipient, Message> mPendingMessages = new MultiMap<>();
    private final MultiMap<String, Message> mPendingNewTab = new MultiMap<>();
    private final MultiMap<String, Message> mPendingBrowsingData = new MultiMap<>();
    private final MultiMap<String, Message> mPendingDownload = new MultiMap<>();

    public interface DebuggerDelegate {
        default void onExtensionListUpdated() {
        }
    }

    public interface PromptDelegate {
        default GeckoResult<AllowOrDeny> onInstallPrompt(WebExtension webExtension) {
            return null;
        }

        default GeckoResult<AllowOrDeny> onUpdatePrompt(WebExtension webExtension, WebExtension webExtension2, String[] strArr, String[] strArr2) {
            return null;
        }
    }

    static GeckoResult<List<WebExtension.Menu>> getMenu(GeckoBundle geckoBundle) {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class Message {
        final GeckoBundle bundle;
        final EventCallback callback;
        final String event;
        final GeckoSession session;

        public Message(String str, GeckoBundle geckoBundle, EventCallback eventCallback, GeckoSession geckoSession) {
            this.bundle = geckoBundle;
            this.callback = eventCallback;
            this.event = str;
            this.session = geckoSession;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class ExtensionStore {
        private final Map<String, WebExtension> mData;
        private Observer mObserver;

        interface Observer {
            WebExtension onNewExtension(GeckoBundle geckoBundle);
        }

        private ExtensionStore() {
            this.mData = new HashMap();
        }

        public GeckoResult<WebExtension> get(String str) {
            WebExtension webExtension = this.mData.get(str);
            if (webExtension != null) {
                return GeckoResult.fromValue(webExtension);
            }
            GeckoBundle geckoBundle = new GeckoBundle(1);
            geckoBundle.putString("extensionId", str);
            return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:Get", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$ExtensionStore$$ExternalSyntheticLambda0
                @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                public final Object onValue(Object obj) {
                    return this.f$0.m324xbbd22c3b((GeckoBundle) obj);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$get$0$org-mozilla-geckoview-WebExtensionController$ExtensionStore */
        /* synthetic */ WebExtension m324xbbd22c3b(GeckoBundle geckoBundle) throws Throwable {
            WebExtension webExtensionOnNewExtension = this.mObserver.onNewExtension(geckoBundle);
            this.mData.put(webExtensionOnNewExtension.f1790id, webExtensionOnNewExtension);
            return webExtensionOnNewExtension;
        }

        public void setObserver(Observer observer) {
            this.mObserver = observer;
        }

        public void remove(String str) {
            this.mData.remove(str);
        }

        public void update(String str, WebExtension webExtension) {
            this.mData.put(str, webExtension);
        }
    }

    private class Internals implements BundleEventListener, ExtensionStore.Observer {
        private Internals() {
        }

        @Override // org.mozilla.gecko.util.BundleEventListener
        public void handleMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            WebExtensionController.this.handleMessage(str, geckoBundle, eventCallback, null);
        }

        @Override // org.mozilla.geckoview.WebExtensionController.ExtensionStore.Observer
        public WebExtension onNewExtension(GeckoBundle geckoBundle) {
            return WebExtension.fromBundle(WebExtensionController.this.mDelegateControllerProvider, geckoBundle);
        }
    }

    void releasePendingMessages(WebExtension webExtension, String str, GeckoSession geckoSession) {
        Log.i(LOGTAG, "releasePendingMessages: extension=" + webExtension.f1790id + " nativeApp=" + str + " session=" + geckoSession);
        List<Message> listRemove = this.mPendingMessages.remove(new MessageRecipient(str, webExtension.f1790id, geckoSession));
        if (listRemove == null) {
            return;
        }
        for (Message message : listRemove) {
            handleMessage(message.event, message.bundle, message.callback, message.session);
        }
    }

    private class DelegateController implements WebExtension.DelegateController {
        private final WebExtension mExtension;

        public DelegateController(WebExtension webExtension) {
            this.mExtension = webExtension;
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public void onMessageDelegate(String str, WebExtension.MessageDelegate messageDelegate) {
            WebExtensionController.this.mListener.setMessageDelegate(this.mExtension, messageDelegate, str);
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public void onActionDelegate(WebExtension.ActionDelegate actionDelegate) {
            WebExtensionController.this.mListener.setActionDelegate(this.mExtension, actionDelegate);
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public WebExtension.ActionDelegate getActionDelegate() {
            return WebExtensionController.this.mListener.getActionDelegate(this.mExtension);
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public void onBrowsingDataDelegate(WebExtension.BrowsingDataDelegate browsingDataDelegate) {
            WebExtensionController.this.mListener.setBrowsingDataDelegate(this.mExtension, browsingDataDelegate);
            for (Message message : WebExtensionController.this.mPendingBrowsingData.get(this.mExtension.f1790id)) {
                WebExtensionController.this.handleMessage(message.event, message.bundle, message.callback, message.session);
            }
            WebExtensionController.this.mPendingBrowsingData.remove(this.mExtension.f1790id);
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public WebExtension.BrowsingDataDelegate getBrowsingDataDelegate() {
            return WebExtensionController.this.mListener.getBrowsingDataDelegate(this.mExtension);
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public void onTabDelegate(WebExtension.TabDelegate tabDelegate) {
            WebExtensionController.this.mListener.setTabDelegate(this.mExtension, tabDelegate);
            for (Message message : WebExtensionController.this.mPendingNewTab.get(this.mExtension.f1790id)) {
                WebExtensionController.this.handleMessage(message.event, message.bundle, message.callback, message.session);
            }
            WebExtensionController.this.mPendingNewTab.remove(this.mExtension.f1790id);
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public WebExtension.TabDelegate getTabDelegate() {
            return (WebExtension.TabDelegate) WebExtensionController.this.mListener.getTabDelegate(this.mExtension);
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public void onDownloadDelegate(WebExtension.DownloadDelegate downloadDelegate) {
            WebExtensionController.this.mListener.setDownloadDelegate(this.mExtension, downloadDelegate);
            for (Message message : WebExtensionController.this.mPendingDownload.get(this.mExtension.f1790id)) {
                WebExtensionController.this.handleMessage(message.event, message.bundle, message.callback, message.session);
            }
            WebExtensionController.this.mPendingDownload.remove(this.mExtension.f1790id);
        }

        @Override // org.mozilla.geckoview.WebExtension.DelegateController
        public WebExtension.DownloadDelegate getDownloadDelegate() {
            return WebExtensionController.this.mListener.getDownloadDelegate(this.mExtension);
        }
    }

    public PromptDelegate getPromptDelegate() {
        return this.mPromptDelegate;
    }

    public void setPromptDelegate(PromptDelegate promptDelegate) {
        if (promptDelegate == null && this.mPromptDelegate != null) {
            EventDispatcher.getInstance().unregisterUiThreadListener(this.mInternals, "GeckoView:WebExtension:InstallPrompt", "GeckoView:WebExtension:UpdatePrompt", "GeckoView:WebExtension:OptionalPrompt");
        } else if (promptDelegate != null && this.mPromptDelegate == null) {
            EventDispatcher.getInstance().registerUiThreadListener(this.mInternals, "GeckoView:WebExtension:InstallPrompt", "GeckoView:WebExtension:UpdatePrompt", "GeckoView:WebExtension:OptionalPrompt");
        }
        this.mPromptDelegate = promptDelegate;
    }

    public void setDebuggerDelegate(DebuggerDelegate debuggerDelegate) {
        if (debuggerDelegate == null && this.mDebuggerDelegate != null) {
            EventDispatcher.getInstance().unregisterUiThreadListener(this.mInternals, "GeckoView:WebExtension:DebuggerListUpdated");
        } else if (debuggerDelegate != null && this.mDebuggerDelegate == null) {
            EventDispatcher.getInstance().registerUiThreadListener(this.mInternals, "GeckoView:WebExtension:DebuggerListUpdated");
        }
        this.mDebuggerDelegate = debuggerDelegate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class InstallCanceller implements GeckoResult.CancellationDelegate {
        public final String installId = UUID.randomUUID().toString();

        @Override // org.mozilla.geckoview.GeckoResult.CancellationDelegate
        public GeckoResult<Boolean> cancel() {
            GeckoBundle geckoBundle = new GeckoBundle(1);
            geckoBundle.putString("installId", this.installId);
            return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:CancelInstall", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$InstallCanceller$$ExternalSyntheticLambda0
                @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                public final Object onValue(Object obj) {
                    return Boolean.valueOf(((GeckoBundle) obj).getBoolean("cancelled"));
                }
            });
        }
    }

    public GeckoResult<WebExtension> install(String str) {
        InstallCanceller installCanceller = new InstallCanceller();
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("locationUri", str);
        geckoBundle.putString("installId", installCanceller.installId);
        GeckoResult<WebExtension> map = EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:Install", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda15
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.m2236lambda$install$0$orgmozillageckoviewWebExtensionController((GeckoBundle) obj);
            }
        }, WebExtensionController$$ExternalSyntheticLambda11.INSTANCE).map(new WebExtensionController$$ExternalSyntheticLambda3(this));
        map.setCancellationDelegate(installCanceller);
        return map;
    }

    /* JADX INFO: renamed from: lambda$install$0$org-mozilla-geckoview-WebExtensionController, reason: not valid java name */
    /* synthetic */ WebExtension m2236lambda$install$0$orgmozillageckoviewWebExtensionController(GeckoBundle geckoBundle) throws Throwable {
        return WebExtension.fromBundle(this.mDelegateControllerProvider, geckoBundle);
    }

    public GeckoResult<WebExtension> setAllowedInPrivateBrowsing(WebExtension webExtension, boolean z) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("extensionId", webExtension.f1790id);
        geckoBundle.putBoolean("allowed", z);
        return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:SetPBAllowed", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda17
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.m323xf5b0b721((GeckoBundle) obj);
            }
        }).map(new WebExtensionController$$ExternalSyntheticLambda3(this));
    }

    /* JADX INFO: renamed from: lambda$setAllowedInPrivateBrowsing$1$org-mozilla-geckoview-WebExtensionController */
    /* synthetic */ WebExtension m323xf5b0b721(GeckoBundle geckoBundle) throws Throwable {
        return WebExtension.fromBundle(this.mDelegateControllerProvider, geckoBundle);
    }

    public GeckoResult<WebExtension> installBuiltIn(String str) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("locationUri", str);
        return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:InstallBuiltIn", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda16
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.m322x20f94b9d((GeckoBundle) obj);
            }
        }, WebExtensionController$$ExternalSyntheticLambda11.INSTANCE).map(new WebExtensionController$$ExternalSyntheticLambda3(this));
    }

    /* JADX INFO: renamed from: lambda$installBuiltIn$2$org-mozilla-geckoview-WebExtensionController */
    /* synthetic */ WebExtension m322x20f94b9d(GeckoBundle geckoBundle) throws Throwable {
        return WebExtension.fromBundle(this.mDelegateControllerProvider, geckoBundle);
    }

    public GeckoResult<WebExtension> ensureBuiltIn(String str, String str2) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("locationUri", str);
        geckoBundle.putString("webExtensionId", str2);
        return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:EnsureBuiltIn", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda14
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.m320x585f6779((GeckoBundle) obj);
            }
        }, WebExtensionController$$ExternalSyntheticLambda11.INSTANCE).map(new WebExtensionController$$ExternalSyntheticLambda3(this));
    }

    /* JADX INFO: renamed from: lambda$ensureBuiltIn$3$org-mozilla-geckoview-WebExtensionController */
    /* synthetic */ WebExtension m320x585f6779(GeckoBundle geckoBundle) throws Throwable {
        return WebExtension.fromBundle(this.mDelegateControllerProvider, geckoBundle);
    }

    public GeckoResult<Void> uninstall(final WebExtension webExtension) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("webExtensionId", webExtension.f1790id);
        return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:Uninstall", geckoBundle).accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda10
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                this.f$0.m2238lambda$uninstall$4$orgmozillageckoviewWebExtensionController(webExtension, (GeckoBundle) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$uninstall$4$org-mozilla-geckoview-WebExtensionController, reason: not valid java name */
    /* synthetic */ void m2238lambda$uninstall$4$orgmozillageckoviewWebExtensionController(WebExtension webExtension, GeckoBundle geckoBundle) {
        unregisterWebExtension(webExtension);
    }

    public static class EnableSource {
        public static final int APP = 2;
        public static final int USER = 1;

        static String toString(int i) {
            if (i == 1) {
                return "user";
            }
            if (i == 2) {
                return "app";
            }
            throw new IllegalArgumentException("Value provided in flags is not valid.");
        }
    }

    public GeckoResult<WebExtension> enable(WebExtension webExtension, int i) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("webExtensionId", webExtension.f1790id);
        geckoBundle.putString(DublinCoreProperties.SOURCE, EnableSource.toString(i));
        return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:Enable", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda13
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.m2235lambda$enable$5$orgmozillageckoviewWebExtensionController((GeckoBundle) obj);
            }
        }).map(new WebExtensionController$$ExternalSyntheticLambda3(this));
    }

    /* JADX INFO: renamed from: lambda$enable$5$org-mozilla-geckoview-WebExtensionController, reason: not valid java name */
    /* synthetic */ WebExtension m2235lambda$enable$5$orgmozillageckoviewWebExtensionController(GeckoBundle geckoBundle) throws Throwable {
        return WebExtension.fromBundle(this.mDelegateControllerProvider, geckoBundle);
    }

    public GeckoResult<WebExtension> disable(WebExtension webExtension, int i) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("webExtensionId", webExtension.f1790id);
        geckoBundle.putString(DublinCoreProperties.SOURCE, EnableSource.toString(i));
        return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:Disable", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda12
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.m2234lambda$disable$6$orgmozillageckoviewWebExtensionController((GeckoBundle) obj);
            }
        }).map(new WebExtensionController$$ExternalSyntheticLambda3(this));
    }

    /* JADX INFO: renamed from: lambda$disable$6$org-mozilla-geckoview-WebExtensionController, reason: not valid java name */
    /* synthetic */ WebExtension m2234lambda$disable$6$orgmozillageckoviewWebExtensionController(GeckoBundle geckoBundle) throws Throwable {
        return WebExtension.fromBundle(this.mDelegateControllerProvider, geckoBundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<WebExtension> listFromBundle(GeckoBundle geckoBundle) {
        GeckoBundle[] bundleArray = geckoBundle.getBundleArray("extensions");
        ArrayList arrayList = new ArrayList(bundleArray.length);
        for (GeckoBundle geckoBundle2 : bundleArray) {
            arrayList.add(registerWebExtension(new WebExtension(this.mDelegateControllerProvider, geckoBundle2)));
        }
        return arrayList;
    }

    public GeckoResult<List<WebExtension>> list() {
        return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:List").map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda1
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.listFromBundle((GeckoBundle) obj);
            }
        });
    }

    public GeckoResult<WebExtension> update(WebExtension webExtension) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("webExtensionId", webExtension.f1790id);
        return EventDispatcher.getInstance().queryBundle("GeckoView:WebExtension:Update", geckoBundle).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda18
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return this.f$0.m2239lambda$update$7$orgmozillageckoviewWebExtensionController((GeckoBundle) obj);
            }
        }, WebExtensionController$$ExternalSyntheticLambda11.INSTANCE).map(new WebExtensionController$$ExternalSyntheticLambda3(this));
    }

    /* JADX INFO: renamed from: lambda$update$7$org-mozilla-geckoview-WebExtensionController, reason: not valid java name */
    /* synthetic */ WebExtension m2239lambda$update$7$orgmozillageckoviewWebExtensionController(GeckoBundle geckoBundle) throws Throwable {
        return WebExtension.fromBundle(this.mDelegateControllerProvider, geckoBundle);
    }

    WebExtensionController(GeckoRuntime geckoRuntime) {
        this.mExtensions = new ExtensionStore();
        this.mInternals = new Internals();
        this.mListener = new WebExtension.Listener<>(geckoRuntime);
        this.mExtensions.setObserver(this.mInternals);
        this.mDownloads = new HashMap<>();
    }

    WebExtension registerWebExtension(WebExtension webExtension) {
        if (webExtension != null) {
            this.mExtensions.update(webExtension.f1790id, webExtension);
        }
        return webExtension;
    }

    void handleMessage(final String str, final GeckoBundle geckoBundle, final EventCallback eventCallback, final GeckoSession geckoSession) {
        final Message message = new Message(str, geckoBundle, eventCallback, geckoSession);
        Log.d(LOGTAG, "handleMessage " + str);
        if ("GeckoView:WebExtension:InstallPrompt".equals(str)) {
            installPrompt(geckoBundle, eventCallback);
            return;
        }
        if ("GeckoView:WebExtension:UpdatePrompt".equals(str)) {
            updatePrompt(geckoBundle, eventCallback);
            return;
        }
        if ("GeckoView:WebExtension:DebuggerListUpdated".equals(str)) {
            DebuggerDelegate debuggerDelegate = this.mDebuggerDelegate;
            if (debuggerDelegate != null) {
                debuggerDelegate.onExtensionListUpdated();
                return;
            }
            return;
        }
        final GeckoBundle bundle = ("GeckoView:WebExtension:Connect".equals(str) || "GeckoView:WebExtension:Message".equals(str)) ? geckoBundle.getBundle("sender") : geckoBundle;
        extensionFromBundle(bundle).accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda0
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                this.f$0.m321xd2f961ba(str, message, geckoBundle, eventCallback, bundle, geckoSession, (WebExtension) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$handleMessage$8$org-mozilla-geckoview-WebExtensionController */
    /* synthetic */ void m321xd2f961ba(String str, Message message, GeckoBundle geckoBundle, EventCallback eventCallback, GeckoBundle geckoBundle2, GeckoSession geckoSession, WebExtension webExtension) {
        if ("GeckoView:WebExtension:NewTab".equals(str)) {
            newTab(message, webExtension);
            return;
        }
        if ("GeckoView:WebExtension:UpdateTab".equals(str)) {
            updateTab(message, webExtension);
            return;
        }
        if ("GeckoView:WebExtension:CloseTab".equals(str)) {
            closeTab(message, webExtension);
            return;
        }
        if ("GeckoView:BrowserAction:Update".equals(str)) {
            actionUpdate(message, webExtension, 1);
            return;
        }
        if ("GeckoView:PageAction:Update".equals(str)) {
            actionUpdate(message, webExtension, 2);
            return;
        }
        if ("GeckoView:BrowserAction:OpenPopup".equals(str)) {
            openPopup(message, webExtension, 1);
            return;
        }
        if ("GeckoView:PageAction:OpenPopup".equals(str)) {
            openPopup(message, webExtension, 2);
            return;
        }
        if ("GeckoView:WebExtension:OpenOptionsPage".equals(str)) {
            openOptionsPage(message, webExtension);
            return;
        }
        if ("GeckoView:BrowsingData:GetSettings".equals(str)) {
            getSettings(message, webExtension);
            return;
        }
        if ("GeckoView:BrowsingData:Clear".equals(str)) {
            browsingDataClear(message, webExtension);
            return;
        }
        if ("GeckoView:WebExtension:Download".equals(str)) {
            download(message, webExtension);
            return;
        }
        String string = geckoBundle.getString("nativeApp");
        if (string == null) {
            if (BuildConfig.DEBUG) {
                throw new RuntimeException("Missing required nativeApp message parameter.");
            }
            eventCallback.sendError("Missing nativeApp parameter.");
            return;
        }
        WebExtension.MessageSender messageSenderFromBundle = fromBundle(webExtension, geckoBundle2, geckoSession);
        if (messageSenderFromBundle == null) {
            if (eventCallback != null) {
                if (BuildConfig.DEBUG) {
                    try {
                        Log.e(LOGTAG, "Could not find recipient for message: " + geckoBundle.toJSONObject());
                    } catch (JSONException unused) {
                    }
                }
                eventCallback.sendError("Could not find recipient for " + geckoBundle.getBundle("sender"));
                return;
            }
            return;
        }
        if ("GeckoView:WebExtension:Connect".equals(str)) {
            connect(string, geckoBundle.getLong("portId", -1L), message, messageSenderFromBundle);
        } else if ("GeckoView:WebExtension:Message".equals(str)) {
            message(string, message, messageSenderFromBundle);
        }
    }

    private void installPrompt(GeckoBundle geckoBundle, EventCallback eventCallback) {
        GeckoBundle bundle = geckoBundle.getBundle("extension");
        if (bundle == null || !bundle.containsKey("webExtensionId") || !bundle.containsKey("locationURI")) {
            if (BuildConfig.DEBUG) {
                throw new RuntimeException("Missing webExtensionId or locationURI");
            }
            Log.e(LOGTAG, "Missing webExtensionId or locationURI");
            return;
        }
        WebExtension webExtension = new WebExtension(this.mDelegateControllerProvider, bundle);
        PromptDelegate promptDelegate = this.mPromptDelegate;
        if (promptDelegate == null) {
            Log.e(LOGTAG, "Tried to install extension " + webExtension.f1790id + " but no delegate is registered");
            return;
        }
        GeckoResult<AllowOrDeny> geckoResultOnInstallPrompt = promptDelegate.onInstallPrompt(webExtension);
        if (geckoResultOnInstallPrompt == null) {
            return;
        }
        eventCallback.resolveTo(geckoResultOnInstallPrompt.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda5
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return WebExtensionController.lambda$installPrompt$9((AllowOrDeny) obj);
            }
        }));
    }

    static /* synthetic */ GeckoBundle lambda$installPrompt$9(AllowOrDeny allowOrDeny) throws Throwable {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putBoolean(CommonWebViewActivity.KEY_ALLOW, AllowOrDeny.ALLOW.equals(allowOrDeny));
        return geckoBundle;
    }

    private void updatePrompt(GeckoBundle geckoBundle, EventCallback eventCallback) {
        GeckoBundle bundle = geckoBundle.getBundle("currentlyInstalled");
        GeckoBundle bundle2 = geckoBundle.getBundle("updatedExtension");
        String[] stringArray = geckoBundle.getStringArray("newPermissions");
        String[] stringArray2 = geckoBundle.getStringArray("newOrigins");
        if (bundle == null || bundle2 == null) {
            if (BuildConfig.DEBUG) {
                throw new RuntimeException("Missing bundle");
            }
            Log.e(LOGTAG, "Missing bundle");
            return;
        }
        WebExtension webExtension = new WebExtension(this.mDelegateControllerProvider, bundle);
        WebExtension webExtension2 = new WebExtension(this.mDelegateControllerProvider, bundle2);
        PromptDelegate promptDelegate = this.mPromptDelegate;
        if (promptDelegate == null) {
            Log.e(LOGTAG, "Tried to update extension " + webExtension.f1790id + " but no delegate is registered");
            return;
        }
        GeckoResult<AllowOrDeny> geckoResultOnUpdatePrompt = promptDelegate.onUpdatePrompt(webExtension, webExtension2, stringArray, stringArray2);
        if (geckoResultOnUpdatePrompt == null) {
            return;
        }
        eventCallback.resolveTo(geckoResultOnUpdatePrompt.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda6
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return WebExtensionController.lambda$updatePrompt$10((AllowOrDeny) obj);
            }
        }));
    }

    static /* synthetic */ GeckoBundle lambda$updatePrompt$10(AllowOrDeny allowOrDeny) throws Throwable {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putBoolean(CommonWebViewActivity.KEY_ALLOW, AllowOrDeny.ALLOW.equals(allowOrDeny));
        return geckoBundle;
    }

    private void getSettings(Message message, WebExtension webExtension) {
        WebExtension.BrowsingDataDelegate browsingDataDelegate = this.mListener.getBrowsingDataDelegate(webExtension);
        if (browsingDataDelegate == null) {
            this.mPendingBrowsingData.add(webExtension.f1790id, message);
            return;
        }
        GeckoResult<WebExtension.BrowsingDataDelegate.Settings> geckoResultOnGetSettings = browsingDataDelegate.onGetSettings();
        if (geckoResultOnGetSettings == null) {
            message.callback.sendError("browsingData.settings is not supported");
        } else {
            message.callback.resolveTo(geckoResultOnGetSettings.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda8
                @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                public final Object onValue(Object obj) {
                    return ((WebExtension.BrowsingDataDelegate.Settings) obj).toGeckoBundle();
                }
            }));
        }
    }

    private void browsingDataClear(Message message, WebExtension webExtension) {
        GeckoResult<Void> geckoResultOnClearPasswords;
        WebExtension.BrowsingDataDelegate browsingDataDelegate = this.mListener.getBrowsingDataDelegate(webExtension);
        if (browsingDataDelegate == null) {
            this.mPendingBrowsingData.add(webExtension.f1790id, message);
            return;
        }
        long j = message.bundle.getLong("since");
        String string = message.bundle.getString("dataType");
        if ("downloads".equals(string)) {
            geckoResultOnClearPasswords = browsingDataDelegate.onClearDownloads(j);
        } else if ("formData".equals(string)) {
            geckoResultOnClearPasswords = browsingDataDelegate.onClearFormData(j);
        } else if ("history".equals(string)) {
            geckoResultOnClearPasswords = browsingDataDelegate.onClearHistory(j);
        } else if ("passwords".equals(string)) {
            geckoResultOnClearPasswords = browsingDataDelegate.onClearPasswords(j);
        } else {
            throw new IllegalStateException("Illegal clear data type: " + string);
        }
        message.callback.resolveTo(geckoResultOnClearPasswords);
    }

    void download(Message message, WebExtension webExtension) {
        WebExtension.DownloadDelegate downloadDelegate = this.mListener.getDownloadDelegate(webExtension);
        if (downloadDelegate == null) {
            this.mPendingDownload.add(webExtension.f1790id, message);
            return;
        }
        GeckoResult<WebExtension.DownloadInitData> geckoResultOnDownload = downloadDelegate.onDownload(webExtension, WebExtension.DownloadRequest.fromBundle(message.bundle.getBundle("options")));
        if (geckoResultOnDownload == null) {
            message.callback.sendError("downloads.download is not supported");
        } else {
            message.callback.resolveTo(geckoResultOnDownload.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda9
                @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                public final Object onValue(Object obj) {
                    return WebExtensionController.lambda$download$12((WebExtension.DownloadInitData) obj);
                }
            }));
        }
    }

    static /* synthetic */ GeckoBundle lambda$download$12(WebExtension.DownloadInitData downloadInitData) throws Throwable {
        if (downloadInitData == null) {
            Log.e(LOGTAG, "onDownload returned invalid null value");
            throw new IllegalArgumentException("downloads.download is not supported");
        }
        GeckoBundle geckoBundleDownloadInfoToBundle = WebExtension.Download.downloadInfoToBundle(downloadInitData.initData);
        geckoBundleDownloadInfoToBundle.putInt("id", downloadInitData.download.f1791id);
        return geckoBundleDownloadInfoToBundle;
    }

    void openOptionsPage(Message message, WebExtension webExtension) {
        GeckoBundle geckoBundle = message.bundle;
        WebExtension.TabDelegate tabDelegate = this.mListener.getTabDelegate(webExtension);
        if (tabDelegate != null) {
            tabDelegate.onOpenOptionsPage(webExtension);
        } else {
            message.callback.sendError("runtime.openOptionsPage is not supported");
        }
        message.callback.sendSuccess(null);
    }

    void newTab(Message message, WebExtension webExtension) {
        GeckoBundle geckoBundle = message.bundle;
        WebExtension.TabDelegate tabDelegate = this.mListener.getTabDelegate(webExtension);
        WebExtension.CreateTabDetails createTabDetails = new WebExtension.CreateTabDetails(geckoBundle.getBundle("createProperties"));
        if (tabDelegate != null) {
            GeckoResult<GeckoSession> geckoResultOnNewTab = tabDelegate.onNewTab(webExtension, createTabDetails);
            if (geckoResultOnNewTab == null) {
                message.callback.sendSuccess(null);
                return;
            } else {
                message.callback.resolveTo(geckoResultOnNewTab.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda2
                    @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                    public final Object onValue(Object obj) {
                        return this.f$0.m2237lambda$newTab$13$orgmozillageckoviewWebExtensionController((GeckoSession) obj);
                    }
                }));
                return;
            }
        }
        this.mPendingNewTab.add(webExtension.f1790id, message);
    }

    /* JADX INFO: renamed from: lambda$newTab$13$org-mozilla-geckoview-WebExtensionController, reason: not valid java name */
    /* synthetic */ String m2237lambda$newTab$13$orgmozillageckoviewWebExtensionController(GeckoSession geckoSession) throws Throwable {
        if (geckoSession == null) {
            return null;
        }
        if (geckoSession.isOpen()) {
            throw new IllegalArgumentException("Must use an unopened GeckoSession instance");
        }
        geckoSession.open(this.mListener.runtime);
        return geckoSession.getId();
    }

    void updateTab(Message message, WebExtension webExtension) {
        WebExtension.SessionTabDelegate tabDelegate = message.session.getWebExtensionController().getTabDelegate(webExtension);
        EventCallback eventCallback = message.callback;
        if (tabDelegate == null) {
            eventCallback.sendError("tabs.update is not supported");
        } else {
            eventCallback.resolveTo(tabDelegate.onUpdateTab(webExtension, message.session, new WebExtension.UpdateTabDetails(message.bundle.getBundle("updateProperties"))).map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda7
                @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                public final Object onValue(Object obj) {
                    return WebExtensionController.lambda$updateTab$14((AllowOrDeny) obj);
                }
            }));
        }
    }

    static /* synthetic */ Object lambda$updateTab$14(AllowOrDeny allowOrDeny) throws Exception {
        if (allowOrDeny == AllowOrDeny.ALLOW) {
            return null;
        }
        throw new Exception("tabs.update is not supported");
    }

    void closeTab(Message message, WebExtension webExtension) {
        GeckoResult<AllowOrDeny> geckoResultFromValue;
        WebExtension.SessionTabDelegate tabDelegate = message.session.getWebExtensionController().getTabDelegate(webExtension);
        if (tabDelegate != null) {
            geckoResultFromValue = tabDelegate.onCloseTab(webExtension, message.session);
        } else {
            geckoResultFromValue = GeckoResult.fromValue(AllowOrDeny.DENY);
        }
        message.callback.resolveTo(geckoResultFromValue.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebExtensionController$$ExternalSyntheticLambda4
            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
            public final Object onValue(Object obj) {
                return WebExtensionController.lambda$closeTab$15((AllowOrDeny) obj);
            }
        }));
    }

    static /* synthetic */ Object lambda$closeTab$15(AllowOrDeny allowOrDeny) throws Exception {
        if (allowOrDeny == AllowOrDeny.ALLOW) {
            return null;
        }
        throw new Exception("tabs.remove is not supported");
    }

    public void setTabActive(GeckoSession geckoSession, boolean z) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putBoolean("active", z);
        geckoSession.getEventDispatcher().dispatch("GeckoView:WebExtension:SetTabActive", geckoBundle);
    }

    void unregisterWebExtension(WebExtension webExtension) {
        this.mExtensions.remove(webExtension.f1790id);
        this.mListener.unregisterWebExtension(webExtension);
    }

    private WebExtension.MessageSender fromBundle(WebExtension webExtension, GeckoBundle geckoBundle, GeckoSession geckoSession) {
        int i;
        boolean z;
        if (webExtension == null) {
            return null;
        }
        String string = geckoBundle.getString("envType");
        if ("content_child".equals(string)) {
            i = 2;
        } else {
            i = "addon_child".equals(string) ? 1 : 0;
        }
        if (i == 0) {
            if (BuildConfig.DEBUG) {
                throw new RuntimeException("Missing or unknown envType.");
            }
            return null;
        }
        String string2 = geckoBundle.getString("url");
        if (geckoSession == null) {
            z = true;
        } else {
            if (!geckoBundle.containsKey("frameId") || !geckoBundle.containsKey("url") || geckoBundle.getInt("frameId", -1) == -1) {
                if (BuildConfig.DEBUG) {
                    throw new RuntimeException("Missing sender information.");
                }
                return null;
            }
            z = geckoBundle.getInt("frameId", -1) == 0;
        }
        return new WebExtension.MessageSender(webExtension, geckoSession, string2, i, z);
    }

    private WebExtension.MessageDelegate getDelegate(String str, WebExtension.MessageSender messageSender, EventCallback eventCallback) {
        if ((messageSender.webExtension.flags & 1) == 0 && messageSender.environmentType == 2) {
            eventCallback.sendError("This NativeApp can't receive messages from Content Scripts.");
            return null;
        }
        if (messageSender.session != null) {
            return messageSender.session.getWebExtensionController().getMessageDelegate(messageSender.webExtension, str);
        }
        if (messageSender.environmentType == 1) {
            return this.mListener.getMessageDelegate(messageSender.webExtension, str);
        }
        return null;
    }

    private static class MessageRecipient {
        public final String nativeApp;
        public final GeckoSession session;
        public final String webExtensionId;

        public MessageRecipient(String str, String str2, GeckoSession geckoSession) {
            this.webExtensionId = str;
            this.nativeApp = str2;
            this.session = geckoSession;
        }

        private static boolean equals(Object obj, Object obj2) {
            if (Build.VERSION.SDK_INT >= 19) {
                return Objects.equals(obj, obj2);
            }
            return obj == obj2 || (obj != null && obj.equals(obj2));
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof MessageRecipient)) {
                return false;
            }
            MessageRecipient messageRecipient = (MessageRecipient) obj;
            return equals(this.webExtensionId, messageRecipient.webExtensionId) && equals(this.nativeApp, messageRecipient.nativeApp) && equals(this.session, messageRecipient.session);
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.webExtensionId, this.nativeApp, this.session});
        }
    }

    private void connect(String str, long j, Message message, WebExtension.MessageSender messageSender) {
        if (j == -1) {
            message.callback.sendError("Missing portId.");
            return;
        }
        WebExtension.Port port = new WebExtension.Port(str, j, messageSender);
        WebExtension.MessageDelegate delegate = getDelegate(str, messageSender, message.callback);
        if (delegate == null) {
            this.mPendingMessages.add(new MessageRecipient(str, messageSender.webExtension.f1790id, messageSender.session), message);
        } else {
            delegate.onConnect(port);
            message.callback.sendSuccess(true);
        }
    }

    private void message(String str, Message message, WebExtension.MessageSender messageSender) {
        EventCallback eventCallback = message.callback;
        try {
            Object obj = message.bundle.toJSONObject().get("data");
            WebExtension.MessageDelegate delegate = getDelegate(str, messageSender, eventCallback);
            if (delegate == null) {
                this.mPendingMessages.add(new MessageRecipient(str, messageSender.webExtension.f1790id, messageSender.session), message);
                return;
            }
            GeckoResult<Object> geckoResultOnMessage = delegate.onMessage(str, obj, messageSender);
            if (geckoResultOnMessage == null) {
                eventCallback.sendSuccess(null);
            } else {
                eventCallback.resolveTo(geckoResultOnMessage);
            }
        } catch (JSONException e) {
            eventCallback.sendError(e.getMessage());
        }
    }

    private GeckoResult<WebExtension> extensionFromBundle(GeckoBundle geckoBundle) {
        return this.mExtensions.get(geckoBundle.getString("extensionId"));
    }

    private void openPopup(Message message, WebExtension webExtension, int i) {
        if (webExtension == null) {
            return;
        }
        WebExtension.Action action = new WebExtension.Action(i, message.bundle.getBundle(MoHenApplication.USER_BROADCAST_KEY_ACTION), webExtension);
        String string = message.bundle.getString("popupUri");
        WebExtension.ActionDelegate actionDelegateActionDelegateFor = actionDelegateFor(webExtension, message.session);
        if (actionDelegateActionDelegateFor == null) {
            return;
        }
        action.openPopup(actionDelegateActionDelegateFor.onOpenPopup(webExtension, action), string);
    }

    private WebExtension.ActionDelegate actionDelegateFor(WebExtension webExtension, GeckoSession geckoSession) {
        if (geckoSession == null) {
            return this.mListener.getActionDelegate(webExtension);
        }
        return geckoSession.getWebExtensionController().getActionDelegate(webExtension);
    }

    private void actionUpdate(Message message, WebExtension webExtension, int i) {
        WebExtension.ActionDelegate actionDelegateActionDelegateFor;
        if (webExtension == null || (actionDelegateActionDelegateFor = actionDelegateFor(webExtension, message.session)) == null) {
            return;
        }
        WebExtension.Action action = new WebExtension.Action(i, message.bundle.getBundle(MoHenApplication.USER_BROADCAST_KEY_ACTION), webExtension);
        if (i == 1) {
            actionDelegateActionDelegateFor.onBrowserAction(webExtension, message.session, action);
        } else if (i == 2) {
            actionDelegateActionDelegateFor.onPageAction(webExtension, message.session, action);
        }
    }

    public WebExtension.Download createDownload(int i) {
        if (this.mDownloads.containsKey(Integer.valueOf(i))) {
            throw new IllegalArgumentException("Download with this id already exists");
        }
        WebExtension.Download download = new WebExtension.Download(i);
        this.mDownloads.put(Integer.valueOf(i), download);
        return download;
    }
}
