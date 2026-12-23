package org.mozilla.geckoview;

import android.graphics.Color;
import android.util.Log;
import com.itextpdf.text.Annotation;
import com.itextpdf.text.pdf.codec.wmf.MetaDo;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import com.mohen.edu.main.ClassGroupActivity;
import com.mohen.edu.main.action.SysInfo;
import com.mohen.edu.main.response.JSONDataFlag;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.util.BundleEventListener;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;

/* JADX INFO: loaded from: classes3.dex */
public class WebExtension {
    private static final String LOGTAG = "WebExtension";
    public final long flags;

    /* JADX INFO: renamed from: id */
    public final String f1790id;
    public final boolean isBuiltIn;
    public final String location;
    private final DelegateController mDelegateController;
    public final MetaData metaData;

    public interface ActionDelegate {
        default void onBrowserAction(WebExtension webExtension, GeckoSession geckoSession, Action action) {
        }

        default GeckoResult<GeckoSession> onOpenPopup(WebExtension webExtension, Action action) {
            return null;
        }

        default void onPageAction(WebExtension webExtension, GeckoSession geckoSession, Action action) {
        }

        default GeckoResult<GeckoSession> onTogglePopup(WebExtension webExtension, Action action) {
            return null;
        }
    }

    public static class BlocklistStateFlags {
        public static final int BLOCKED = 2;
        public static final int NOT_BLOCKED = 0;
        public static final int OUTDATED = 3;
        public static final int SOFTBLOCKED = 1;
        public static final int VULNERABLE_NO_UPDATE = 5;
        public static final int VULNERABLE_UPDATE_AVAILABLE = 4;
    }

    interface DelegateController {
        ActionDelegate getActionDelegate();

        BrowsingDataDelegate getBrowsingDataDelegate();

        DownloadDelegate getDownloadDelegate();

        TabDelegate getTabDelegate();

        void onActionDelegate(ActionDelegate actionDelegate);

        void onBrowsingDataDelegate(BrowsingDataDelegate browsingDataDelegate);

        void onDownloadDelegate(DownloadDelegate downloadDelegate);

        void onMessageDelegate(String str, MessageDelegate messageDelegate);

        void onTabDelegate(TabDelegate tabDelegate);
    }

    interface DelegateControllerProvider {
        DelegateController controllerFor(WebExtension webExtension);
    }

    public static class DisabledFlags {
        public static final int APP = 8;
        public static final int BLOCKLIST = 4;
        public static final int USER = 2;
    }

    public interface DownloadDelegate {
        default GeckoResult<DownloadInitData> onDownload(WebExtension webExtension, DownloadRequest downloadRequest) {
            return null;
        }
    }

    public interface MessageDelegate {
        default void onConnect(Port port) {
        }

        default GeckoResult<Object> onMessage(String str, Object obj, MessageSender messageSender) {
            return null;
        }
    }

    public interface PortDelegate {
        default void onDisconnect(Port port) {
        }

        default void onPortMessage(Object obj, Port port) {
        }
    }

    public static class SignedStateFlags {
        static final int LAST = 4;
        public static final int MISSING = 0;
        public static final int PRELIMINARY = 1;
        public static final int PRIVILEGED = 4;
        public static final int SIGNED = 2;
        public static final int SYSTEM = 3;
        public static final int UNKNOWN = -1;
    }

    public interface TabDelegate {
        default GeckoResult<GeckoSession> onNewTab(WebExtension webExtension, CreateTabDetails createTabDetails) {
            return null;
        }

        default void onOpenOptionsPage(WebExtension webExtension) {
        }
    }

    public String toString() {
        return "WebExtension {location=" + this.location + ", id=" + this.f1790id + ", flags=" + this.flags + "}";
    }

    public static class Flags {
        public static final long ALLOW_CONTENT_MESSAGING = 1;
        public static final long NONE = 0;

        protected Flags() {
        }
    }

    WebExtension(DelegateControllerProvider delegateControllerProvider, GeckoBundle geckoBundle) {
        this.location = geckoBundle.getString("locationURI");
        this.f1790id = geckoBundle.getString("webExtensionId");
        this.flags = geckoBundle.getInt("webExtensionFlags", 0);
        this.isBuiltIn = geckoBundle.getBoolean("isBuiltIn", false);
        if (geckoBundle.containsKey("metaData")) {
            this.metaData = new MetaData(geckoBundle.getBundle("metaData"));
        } else {
            this.metaData = null;
        }
        this.mDelegateController = delegateControllerProvider.controllerFor(this);
    }

    public void setMessageDelegate(MessageDelegate messageDelegate, String str) {
        this.mDelegateController.onMessageDelegate(str, messageDelegate);
    }

    public interface BrowsingDataDelegate {
        default GeckoResult<Void> onClearDownloads(long j) {
            return null;
        }

        default GeckoResult<Void> onClearFormData(long j) {
            return null;
        }

        default GeckoResult<Void> onClearHistory(long j) {
            return null;
        }

        default GeckoResult<Void> onClearPasswords(long j) {
            return null;
        }

        default GeckoResult<Settings> onGetSettings() {
            return null;
        }

        public static class Settings {
            public final long selectedTypes;
            public final int sinceUnixTimestamp;
            public final long toggleableTypes;

            public Settings(int i, long j, long j2) {
                this.toggleableTypes = j;
                this.selectedTypes = j2;
                this.sinceUnixTimestamp = i;
            }

            private GeckoBundle fromBrowsingDataType(long j) {
                GeckoBundle geckoBundle = new GeckoBundle(7);
                geckoBundle.putBoolean("cache", (1 & j) != 0);
                geckoBundle.putBoolean("cookies", (2 & j) != 0);
                geckoBundle.putBoolean("downloads", (4 & j) != 0);
                geckoBundle.putBoolean("formData", (8 & j) != 0);
                geckoBundle.putBoolean("history", (16 & j) != 0);
                geckoBundle.putBoolean("localStorage", (32 & j) != 0);
                geckoBundle.putBoolean("passwords", (j & 64) != 0);
                return geckoBundle;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public GeckoBundle toGeckoBundle() {
                GeckoBundle geckoBundle = new GeckoBundle(1);
                geckoBundle.putLong("since", this.sinceUnixTimestamp);
                GeckoBundle geckoBundle2 = new GeckoBundle(3);
                geckoBundle2.putBundle("options", geckoBundle);
                geckoBundle2.putBundle("dataToRemove", fromBrowsingDataType(this.selectedTypes));
                geckoBundle2.putBundle("dataRemovalPermitted", fromBrowsingDataType(this.toggleableTypes));
                return geckoBundle2;
            }
        }

        public static class Type {
            public static final long CACHE = 1;
            public static final long COOKIES = 2;
            public static final long DOWNLOADS = 4;
            public static final long FORM_DATA = 8;
            public static final long HISTORY = 16;
            public static final long LOCAL_STORAGE = 32;
            public static final long PASSWORDS = 64;

            protected Type() {
            }
        }
    }

    public static class Port {
        PortDelegate delegate;
        boolean disconnected;

        /* JADX INFO: renamed from: id */
        final long f1793id;
        final EventDispatcher mEventDispatcher;
        private BundleEventListener mEventListener;
        boolean mListenersRegistered;
        public final String name;
        public final MessageSender sender;

        protected Port() {
            this.disconnected = false;
            this.mListenersRegistered = false;
            this.mEventListener = new BundleEventListener() { // from class: org.mozilla.geckoview.WebExtension.Port.1
                @Override // org.mozilla.gecko.util.BundleEventListener
                public void handleMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                    if ("GeckoView:WebExtension:Disconnect".equals(str)) {
                        Port.this.disconnectFromExtension(eventCallback);
                    } else if ("GeckoView:WebExtension:PortMessage".equals(str)) {
                        Port.this.portMessage(geckoBundle, eventCallback);
                    }
                }
            };
            this.f1793id = -1L;
            this.delegate = null;
            this.sender = null;
            this.name = null;
            this.mEventDispatcher = null;
        }

        Port(String str, long j, MessageSender messageSender) {
            this.disconnected = false;
            this.mListenersRegistered = false;
            this.mEventListener = new BundleEventListener() { // from class: org.mozilla.geckoview.WebExtension.Port.1
                @Override // org.mozilla.gecko.util.BundleEventListener
                public void handleMessage(String str2, GeckoBundle geckoBundle, EventCallback eventCallback) {
                    if ("GeckoView:WebExtension:Disconnect".equals(str2)) {
                        Port.this.disconnectFromExtension(eventCallback);
                    } else if ("GeckoView:WebExtension:PortMessage".equals(str2)) {
                        Port.this.portMessage(geckoBundle, eventCallback);
                    }
                }
            };
            this.f1793id = j;
            this.delegate = null;
            this.sender = messageSender;
            this.name = str;
            this.mEventDispatcher = EventDispatcher.byName("port:" + j);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void disconnectFromExtension(EventCallback eventCallback) {
            this.delegate.onDisconnect(this);
            disconnected();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void portMessage(GeckoBundle geckoBundle, EventCallback eventCallback) {
            try {
                this.delegate.onPortMessage(geckoBundle.toJSONObject().get("data"), this);
            } catch (JSONException e) {
                eventCallback.sendError(e);
            }
        }

        public void postMessage(JSONObject jSONObject) {
            GeckoBundle geckoBundle = new GeckoBundle(1);
            try {
                geckoBundle.putBundle(JSONDataFlag.JSON_FLAG_MESSAGE, GeckoBundle.fromJSONObject(jSONObject));
                this.mEventDispatcher.dispatch("GeckoView:WebExtension:PortMessageFromApp", geckoBundle);
            } catch (JSONException e) {
                throw new RuntimeException(e);
            }
        }

        public void disconnect() {
            if (this.disconnected) {
                return;
            }
            GeckoBundle geckoBundle = new GeckoBundle(1);
            geckoBundle.putLong("portId", this.f1793id);
            this.mEventDispatcher.dispatch("GeckoView:WebExtension:PortDisconnect", geckoBundle);
            disconnected();
        }

        private void disconnected() {
            unregisterListeners();
            this.mEventDispatcher.shutdown();
            this.disconnected = true;
        }

        public void setDelegate(PortDelegate portDelegate) {
            this.delegate = portDelegate;
            if (portDelegate != null) {
                registerListeners();
            } else {
                unregisterListeners();
            }
        }

        private void unregisterListeners() {
            if (this.mListenersRegistered) {
                this.mEventDispatcher.unregisterUiThreadListener(this.mEventListener, "GeckoView:WebExtension:Disconnect", "GeckoView:WebExtension:PortMessage");
                this.mListenersRegistered = false;
            }
        }

        private void registerListeners() {
            if (this.mListenersRegistered) {
                return;
            }
            this.mEventDispatcher.registerUiThreadListener(this.mEventListener, "GeckoView:WebExtension:Disconnect", "GeckoView:WebExtension:PortMessage");
            this.mListenersRegistered = true;
        }
    }

    public interface SessionTabDelegate {
        default GeckoResult<AllowOrDeny> onCloseTab(WebExtension webExtension, GeckoSession geckoSession) {
            return GeckoResult.deny();
        }

        default GeckoResult<AllowOrDeny> onUpdateTab(WebExtension webExtension, GeckoSession geckoSession, UpdateTabDetails updateTabDetails) {
            return GeckoResult.deny();
        }
    }

    public static class UpdateTabDetails {
        public final Boolean active;
        public final Boolean autoDiscardable;
        public final Boolean highlighted;
        public final Boolean muted;
        public final Boolean pinned;
        public final String url;

        protected UpdateTabDetails() {
            this.active = null;
            this.autoDiscardable = null;
            this.highlighted = null;
            this.muted = null;
            this.pinned = null;
            this.url = null;
        }

        UpdateTabDetails(GeckoBundle geckoBundle) {
            this.active = geckoBundle.getBooleanObject("active");
            this.autoDiscardable = geckoBundle.getBooleanObject("autoDiscardable");
            this.highlighted = geckoBundle.getBooleanObject("highlighted");
            this.muted = geckoBundle.getBooleanObject("muted");
            this.pinned = geckoBundle.getBooleanObject("pinned");
            this.url = geckoBundle.getString("url");
        }
    }

    public static class CreateTabDetails {
        public final Boolean active;
        public final String cookieStoreId;
        public final Boolean discarded;
        public final Integer index;
        public final Boolean openInReaderMode;
        public final Boolean pinned;
        public final String url;

        protected CreateTabDetails() {
            this.active = null;
            this.cookieStoreId = null;
            this.discarded = null;
            this.index = null;
            this.openInReaderMode = null;
            this.pinned = null;
            this.url = null;
        }

        CreateTabDetails(GeckoBundle geckoBundle) {
            this.active = geckoBundle.getBooleanObject("active");
            this.cookieStoreId = geckoBundle.getString("cookieStoreId");
            this.discarded = geckoBundle.getBooleanObject("discarded");
            this.index = geckoBundle.getInteger("index");
            this.openInReaderMode = geckoBundle.getBooleanObject("openInReaderMode");
            this.pinned = geckoBundle.getBooleanObject("pinned");
            this.url = geckoBundle.getString("url");
        }
    }

    public TabDelegate getTabDelegate() {
        return this.mDelegateController.getTabDelegate();
    }

    public void setTabDelegate(TabDelegate tabDelegate) {
        this.mDelegateController.onTabDelegate(tabDelegate);
    }

    public BrowsingDataDelegate getBrowsingDataDelegate() {
        return this.mDelegateController.getBrowsingDataDelegate();
    }

    public void setBrowsingDataDelegate(BrowsingDataDelegate browsingDataDelegate) {
        this.mDelegateController.onBrowsingDataDelegate(browsingDataDelegate);
    }

    private static class Sender {
        public String nativeApp;
        public String webExtensionId;

        public Sender(String str, String str2) {
            this.webExtensionId = str;
            this.nativeApp = str2;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Sender)) {
                return false;
            }
            Sender sender = (Sender) obj;
            return this.webExtensionId.equals(sender.webExtensionId) && this.nativeApp.equals(sender.nativeApp);
        }

        public int hashCode() {
            String str = this.webExtensionId;
            int iHashCode = (MetaDo.META_OFFSETWINDOWORG + (str != null ? str.hashCode() : 0)) * 31;
            String str2 = this.nativeApp;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }
    }

    public static class SessionController {
        private final Listener<SessionTabDelegate> mListener;

        void setRuntime(GeckoRuntime geckoRuntime) {
            this.mListener.runtime = geckoRuntime;
        }

        SessionController(GeckoSession geckoSession) {
            this.mListener = new Listener<>(geckoSession);
        }

        public void setMessageDelegate(WebExtension webExtension, MessageDelegate messageDelegate, String str) {
            this.mListener.setMessageDelegate(webExtension, messageDelegate, str);
        }

        public MessageDelegate getMessageDelegate(WebExtension webExtension, String str) {
            return this.mListener.getMessageDelegate(webExtension, str);
        }

        public void setActionDelegate(WebExtension webExtension, ActionDelegate actionDelegate) {
            this.mListener.setActionDelegate(webExtension, actionDelegate);
        }

        public ActionDelegate getActionDelegate(WebExtension webExtension) {
            return this.mListener.getActionDelegate(webExtension);
        }

        public void setTabDelegate(WebExtension webExtension, SessionTabDelegate sessionTabDelegate) {
            this.mListener.setTabDelegate(webExtension, sessionTabDelegate);
        }

        public SessionTabDelegate getTabDelegate(WebExtension webExtension) {
            return this.mListener.getTabDelegate(webExtension);
        }
    }

    static final class Listener<TabDelegate> implements BundleEventListener {
        private boolean mActionDelegateRegistered;
        private final HashMap<String, ActionDelegate> mActionDelegates;
        private boolean mBrowsingDataDelegateRegistered;
        private final HashMap<String, BrowsingDataDelegate> mBrowsingDataDelegates;
        private final HashMap<String, DownloadDelegate> mDownloadDelegates;
        private final EventDispatcher mEventDispatcher;
        private final HashMap<Sender, MessageDelegate> mMessageDelegates;
        private final GeckoSession mSession;
        private boolean mTabDelegateRegistered;
        private final HashMap<String, TabDelegate> mTabDelegates;
        public GeckoRuntime runtime;

        public Listener(GeckoRuntime geckoRuntime) {
            this(null, geckoRuntime);
        }

        public Listener(GeckoSession geckoSession) {
            this(geckoSession, null);
            this.mEventDispatcher.registerUiThreadListener(this, "GeckoView:WebExtension:NewTab", "GeckoView:WebExtension:UpdateTab", "GeckoView:WebExtension:CloseTab", "GeckoView:WebExtension:OpenOptionsPage");
            this.mTabDelegateRegistered = true;
        }

        private Listener(GeckoSession geckoSession, GeckoRuntime geckoRuntime) {
            EventDispatcher eventDispatcher;
            this.mActionDelegateRegistered = false;
            this.mBrowsingDataDelegateRegistered = false;
            this.mTabDelegateRegistered = false;
            this.mMessageDelegates = new HashMap<>();
            this.mActionDelegates = new HashMap<>();
            this.mBrowsingDataDelegates = new HashMap<>();
            this.mTabDelegates = new HashMap<>();
            this.mDownloadDelegates = new HashMap<>();
            if (geckoSession != null) {
                eventDispatcher = geckoSession.getEventDispatcher();
            } else {
                eventDispatcher = EventDispatcher.getInstance();
            }
            this.mEventDispatcher = eventDispatcher;
            this.mSession = geckoSession;
            this.runtime = geckoRuntime;
            eventDispatcher.registerUiThreadListener(this, "GeckoView:WebExtension:Message", "GeckoView:WebExtension:PortMessage", "GeckoView:WebExtension:Connect", "GeckoView:WebExtension:Disconnect", "GeckoView:BrowsingData:GetSettings", "GeckoView:BrowsingData:Clear", "GeckoView:WebExtension:Download");
        }

        public void unregisterWebExtension(WebExtension webExtension) {
            this.mMessageDelegates.remove(webExtension.f1790id);
            this.mActionDelegates.remove(webExtension.f1790id);
            this.mBrowsingDataDelegates.remove(webExtension.f1790id);
            this.mTabDelegates.remove(webExtension.f1790id);
            this.mDownloadDelegates.remove(webExtension.f1790id);
        }

        public void setTabDelegate(WebExtension webExtension, TabDelegate tabdelegate) {
            if (!this.mTabDelegateRegistered && tabdelegate != null) {
                this.mEventDispatcher.registerUiThreadListener(this, "GeckoView:WebExtension:NewTab", "GeckoView:WebExtension:UpdateTab", "GeckoView:WebExtension:CloseTab", "GeckoView:WebExtension:OpenOptionsPage");
                this.mTabDelegateRegistered = true;
            }
            this.mTabDelegates.put(webExtension.f1790id, tabdelegate);
        }

        public TabDelegate getTabDelegate(WebExtension webExtension) {
            return this.mTabDelegates.get(webExtension.f1790id);
        }

        public void setBrowsingDataDelegate(WebExtension webExtension, BrowsingDataDelegate browsingDataDelegate) {
            this.mBrowsingDataDelegates.put(webExtension.f1790id, browsingDataDelegate);
        }

        public BrowsingDataDelegate getBrowsingDataDelegate(WebExtension webExtension) {
            return this.mBrowsingDataDelegates.get(webExtension.f1790id);
        }

        public void setActionDelegate(WebExtension webExtension, ActionDelegate actionDelegate) {
            if (!this.mActionDelegateRegistered && actionDelegate != null) {
                this.mEventDispatcher.registerUiThreadListener(this, "GeckoView:BrowserAction:Update", "GeckoView:BrowserAction:OpenPopup", "GeckoView:PageAction:Update", "GeckoView:PageAction:OpenPopup");
                this.mActionDelegateRegistered = true;
            }
            this.mActionDelegates.put(webExtension.f1790id, actionDelegate);
        }

        public ActionDelegate getActionDelegate(WebExtension webExtension) {
            return this.mActionDelegates.get(webExtension.f1790id);
        }

        public void setMessageDelegate(WebExtension webExtension, MessageDelegate messageDelegate, String str) {
            this.mMessageDelegates.put(new Sender(webExtension.f1790id, str), messageDelegate);
            GeckoRuntime geckoRuntime = this.runtime;
            if (geckoRuntime == null || messageDelegate == null) {
                return;
            }
            geckoRuntime.getWebExtensionController().releasePendingMessages(webExtension, str, this.mSession);
        }

        public MessageDelegate getMessageDelegate(WebExtension webExtension, String str) {
            return this.mMessageDelegates.get(new Sender(webExtension.f1790id, str));
        }

        @Override // org.mozilla.gecko.util.BundleEventListener
        public void handleMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            GeckoRuntime geckoRuntime = this.runtime;
            if (geckoRuntime == null) {
                return;
            }
            geckoRuntime.getWebExtensionController().handleMessage(str, geckoBundle, eventCallback, this.mSession);
        }

        public void setDownloadDelegate(WebExtension webExtension, DownloadDelegate downloadDelegate) {
            this.mDownloadDelegates.put(webExtension.f1790id, downloadDelegate);
        }

        public DownloadDelegate getDownloadDelegate(WebExtension webExtension) {
            return this.mDownloadDelegates.get(webExtension.f1790id);
        }
    }

    public static class MessageSender {
        public static final int ENV_TYPE_CONTENT_SCRIPT = 2;
        public static final int ENV_TYPE_EXTENSION = 1;
        static final int ENV_TYPE_UNKNOWN = 0;
        public final int environmentType;
        final boolean isTopLevel;
        public final GeckoSession session;
        public final String url;
        public final WebExtension webExtension;

        MessageSender(WebExtension webExtension, GeckoSession geckoSession, String str, int i, boolean z) {
            this.webExtension = webExtension;
            this.session = geckoSession;
            this.isTopLevel = z;
            this.url = str;
            this.environmentType = i;
        }

        protected MessageSender() {
            this.webExtension = null;
            this.session = null;
            this.isTopLevel = false;
            this.url = null;
            this.environmentType = 0;
        }

        public boolean isTopLevel() {
            return this.isTopLevel;
        }
    }

    static WebExtension fromBundle(DelegateControllerProvider delegateControllerProvider, GeckoBundle geckoBundle) {
        if (geckoBundle == null) {
            return null;
        }
        return new WebExtension(delegateControllerProvider, geckoBundle.getBundle("extension"));
    }

    public static class Action {
        static final int TYPE_BROWSER_ACTION = 1;
        static final int TYPE_PAGE_ACTION = 2;
        public final Integer badgeBackgroundColor;
        public final String badgeText;
        public final Integer badgeTextColor;
        public final Boolean enabled;
        public final Image icon;
        private final WebExtension mExtension;
        public final String title;
        final int type;

        Action(int i, GeckoBundle geckoBundle, WebExtension webExtension) {
            this.mExtension = webExtension;
            this.type = i;
            this.title = geckoBundle.getString("title");
            this.badgeText = geckoBundle.getString("badgeText");
            this.badgeBackgroundColor = colorFromRgbaArray(geckoBundle.getDoubleArray("badgeBackgroundColor"));
            this.badgeTextColor = colorFromRgbaArray(geckoBundle.getDoubleArray("badgeTextColor"));
            if (geckoBundle.containsKey("icon")) {
                this.icon = Image.fromSizeSrcBundle(geckoBundle.getBundle("icon"));
            } else {
                this.icon = null;
            }
            if (geckoBundle.getBoolean("patternMatching", false)) {
                this.enabled = true;
            } else if (geckoBundle.containsKey("enabled")) {
                this.enabled = Boolean.valueOf(geckoBundle.getBoolean("enabled"));
            } else {
                this.enabled = null;
            }
        }

        private Integer colorFromRgbaArray(double[] dArr) {
            if (dArr == null) {
                return null;
            }
            return Integer.valueOf(Color.argb((int) dArr[3], (int) dArr[0], (int) dArr[1], (int) dArr[2]));
        }

        public String toString() {
            return "Action {\n\ttitle: " + this.title + ",\n\ticon: " + this.icon + ",\n\tenabled: " + this.enabled + ",\n\tbadgeText: " + this.badgeText + ",\n\tbadgeTextColor: " + this.badgeTextColor + ",\n\tbadgeBackgroundColor: " + this.badgeBackgroundColor + ",\n}";
        }

        protected Action() {
            this.type = 1;
            this.mExtension = null;
            this.title = null;
            this.icon = null;
            this.enabled = null;
            this.badgeText = null;
            this.badgeTextColor = null;
            this.badgeBackgroundColor = null;
        }

        public Action withDefault(Action action) {
            return new Action(this, action);
        }

        private Action(Action action, Action action2) {
            int i = action.type;
            if (i != action2.type) {
                throw new IllegalArgumentException("defaultValue must be of the same type.");
            }
            this.type = i;
            this.mExtension = action.mExtension;
            String str = action.title;
            this.title = str == null ? action2.title : str;
            Image image = action.icon;
            this.icon = image == null ? action2.icon : image;
            Boolean bool = action.enabled;
            this.enabled = bool == null ? action2.enabled : bool;
            String str2 = action.badgeText;
            this.badgeText = str2 == null ? action2.badgeText : str2;
            Integer num = action.badgeTextColor;
            this.badgeTextColor = num == null ? action2.badgeTextColor : num;
            Integer num2 = action.badgeBackgroundColor;
            this.badgeBackgroundColor = num2 == null ? action2.badgeBackgroundColor : num2;
        }

        public void click() {
            GeckoResult<String> geckoResultQueryString;
            GeckoBundle geckoBundle = new GeckoBundle(1);
            geckoBundle.putString("extensionId", this.mExtension.f1790id);
            int i = this.type;
            if (i == 1) {
                geckoResultQueryString = EventDispatcher.getInstance().queryString("GeckoView:BrowserAction:Click", geckoBundle);
            } else if (i == 2) {
                geckoResultQueryString = EventDispatcher.getInstance().queryString("GeckoView:PageAction:Click", geckoBundle);
            } else {
                throw new IllegalStateException("Unknown Action type");
            }
            geckoResultQueryString.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebExtension$Action$$ExternalSyntheticLambda1
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    this.f$0.m2233lambda$click$0$orgmozillageckoviewWebExtension$Action((String) obj);
                }
            });
        }

        /* JADX INFO: renamed from: lambda$click$0$org-mozilla-geckoview-WebExtension$Action, reason: not valid java name */
        /* synthetic */ void m2233lambda$click$0$orgmozillageckoviewWebExtension$Action(String str) {
            ActionDelegate actionDelegate;
            if (str == null || str.isEmpty() || (actionDelegate = this.mExtension.mDelegateController.getActionDelegate()) == null) {
                return;
            }
            openPopup(actionDelegate.onTogglePopup(this.mExtension, this), str);
        }

        void openPopup(GeckoResult<GeckoSession> geckoResult, final String str) {
            if (geckoResult == null) {
                return;
            }
            geckoResult.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebExtension$Action$$ExternalSyntheticLambda0
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    WebExtension.Action.lambda$openPopup$1(str, (GeckoSession) obj);
                }
            });
        }

        static /* synthetic */ void lambda$openPopup$1(String str, GeckoSession geckoSession) {
            if (geckoSession == null) {
                return;
            }
            geckoSession.getSettings().setIsPopup(true);
            geckoSession.loadUri(str);
        }
    }

    public static class InstallException extends Exception {
        public final int code;

        public static class ErrorCodes {
            public static final int ERROR_CORRUPT_FILE = -3;
            public static final int ERROR_FILE_ACCESS = -4;
            public static final int ERROR_INCORRECT_HASH = -2;
            public static final int ERROR_INCORRECT_ID = -7;
            public static final int ERROR_NETWORK_FAILURE = -1;
            public static final int ERROR_POSTPONED = -101;
            public static final int ERROR_SIGNEDSTATE_REQUIRED = -5;
            public static final int ERROR_UNEXPECTED_ADDON_TYPE = -6;
            public static final int ERROR_USER_CANCELED = -100;

            protected ErrorCodes() {
            }
        }

        private static class StateCodes {
            public static final int STATE_CANCELED = 12;
            public static final int STATE_POSTPONED = 7;

            private StateCodes() {
            }
        }

        static Throwable fromQueryException(Throwable th) {
            Object obj = ((EventDispatcher.QueryException) th).data;
            if (obj instanceof GeckoBundle) {
                GeckoBundle geckoBundle = (GeckoBundle) obj;
                if (geckoBundle.containsKey("installError")) {
                    int i = geckoBundle.getInt("installError");
                    int i2 = geckoBundle.getInt(ClassGroupActivity.KEY_SATUS);
                    if (i == 0 && i2 == 12) {
                        i = -100;
                    } else if (i == 0 && i2 == 7) {
                        i = ErrorCodes.ERROR_POSTPONED;
                    }
                    return new InstallException(i);
                }
            }
            return new Exception(obj.toString());
        }

        protected InstallException() {
            this.code = -1;
        }

        @Override // java.lang.Throwable
        public String toString() {
            return "InstallException: " + this.code;
        }

        InstallException(int i) {
            this.code = i;
        }
    }

    public void setActionDelegate(ActionDelegate actionDelegate) {
        this.mDelegateController.onActionDelegate(actionDelegate);
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("extensionId", this.f1790id);
        if (actionDelegate != null) {
            EventDispatcher.getInstance().dispatch("GeckoView:ActionDelegate:Attached", geckoBundle);
        }
    }

    public class MetaData {
        public final boolean allowedInPrivateBrowsing;
        public final String baseUrl;
        public final int blocklistState;
        public final String creatorName;
        public final String creatorUrl;
        public final String description;
        public final int disabledFlags;
        public final boolean enabled;
        public final String homepageUrl;
        public final Image icon;
        public final boolean isRecommended;
        public final String name;
        public final boolean openOptionsPageInTab;
        public final String optionsPageUrl;
        public final String[] origins;
        public final String[] permissions;
        public final int signedState;
        public final boolean temporary;
        public final String version;

        protected MetaData() {
            this.icon = null;
            this.permissions = null;
            this.origins = null;
            this.name = null;
            this.description = null;
            this.version = null;
            this.creatorName = null;
            this.creatorUrl = null;
            this.homepageUrl = null;
            this.optionsPageUrl = null;
            this.openOptionsPageInTab = false;
            this.isRecommended = false;
            this.blocklistState = 0;
            this.signedState = -1;
            this.disabledFlags = 0;
            this.enabled = true;
            this.temporary = false;
            this.baseUrl = null;
            this.allowedInPrivateBrowsing = false;
        }

        MetaData(GeckoBundle geckoBundle) {
            this.permissions = geckoBundle.getStringArray("promptPermissions");
            this.origins = geckoBundle.getStringArray("origins");
            this.description = geckoBundle.getString(DublinCoreProperties.DESCRIPTION);
            this.version = geckoBundle.getString(SysInfo._NAME_LAUNCHER_VERSION);
            this.creatorName = geckoBundle.getString("creatorName");
            this.creatorUrl = geckoBundle.getString("creatorURL");
            this.homepageUrl = geckoBundle.getString("homepageURL");
            this.name = geckoBundle.getString("name");
            this.optionsPageUrl = geckoBundle.getString("optionsPageURL");
            this.openOptionsPageInTab = geckoBundle.getBoolean("openOptionsPageInTab");
            this.isRecommended = geckoBundle.getBoolean("isRecommended");
            this.blocklistState = geckoBundle.getInt("blocklistState", 0);
            this.enabled = geckoBundle.getBoolean("enabled", false);
            this.temporary = geckoBundle.getBoolean("temporary", false);
            this.baseUrl = geckoBundle.getString("baseURL");
            this.allowedInPrivateBrowsing = geckoBundle.getBoolean("privateBrowsingAllowed", false);
            int i = geckoBundle.getInt("signedState", -1);
            if (i <= 4) {
                this.signedState = i;
            } else {
                Log.e(WebExtension.LOGTAG, "Unrecognized signed state: " + i);
                this.signedState = -1;
            }
            int i2 = 0;
            for (String str : geckoBundle.getStringArray("disabledFlags")) {
                if (str.equals("userDisabled")) {
                    i2 |= 2;
                } else if (str.equals("blocklistDisabled")) {
                    i2 |= 4;
                } else if (str.equals("appDisabled")) {
                    i2 |= 8;
                } else {
                    Log.e(WebExtension.LOGTAG, "Unrecognized disabledFlag state: " + str);
                }
            }
            this.disabledFlags = i2;
            if (geckoBundle.containsKey("icons")) {
                this.icon = Image.fromSizeSrcBundle(geckoBundle.getBundle("icons"));
            } else {
                this.icon = null;
            }
        }
    }

    static class Context {
        static final int BOOKMARK = 2;
        static final int BROWSER_ACTION = 4;
        static final int NONE = 0;
        static final int PAGE_ACTION = 8;
        static final int TAB = 16;
        static final int TOOLS_MENU = 32;

        Context() {
        }
    }

    static class Menu {
        final WebExtension extension;
        final Image icon;
        final List<MenuItem> items;
        final String title;

        Menu(WebExtension webExtension, GeckoBundle geckoBundle) {
            this.extension = webExtension;
            this.title = geckoBundle.getString("title", "");
            GeckoBundle[] bundleArray = geckoBundle.getBundleArray("items");
            this.items = new ArrayList();
            if (bundleArray != null) {
                for (GeckoBundle geckoBundle2 : bundleArray) {
                    this.items.add(new MenuItem(this.extension, geckoBundle2));
                }
            }
            if (geckoBundle.containsKey("icon")) {
                this.icon = Image.fromSizeSrcBundle(geckoBundle.getBundle("icon"));
            } else {
                this.icon = null;
            }
        }

        void show() {
            GeckoBundle geckoBundle = new GeckoBundle(1);
            geckoBundle.putString("extensionId", this.extension.f1790id);
            EventDispatcher.getInstance().dispatch("GeckoView:WebExtension:MenuShow", geckoBundle);
        }

        void hide() {
            GeckoBundle geckoBundle = new GeckoBundle(1);
            geckoBundle.putString("extensionId", this.extension.f1790id);
            EventDispatcher.getInstance().dispatch("GeckoView:WebExtension:MenuHide", geckoBundle);
        }
    }

    static class MenuItem {
        final boolean checked;
        final List<MenuItem> children = new ArrayList();
        final int contexts;
        final Image icon;

        /* JADX INFO: renamed from: id */
        final String f1792id;
        final WebExtension mExtension;
        final String title;
        final int type;
        final boolean visible;

        static class MenuType {
            static final int CHECKBOX = 1;
            static final int NORMAL = 0;
            static final int RADIO = 2;
            static final int SEPARATOR = 3;

            MenuType() {
            }
        }

        MenuItem(WebExtension webExtension, GeckoBundle geckoBundle) {
            this.title = geckoBundle.getString("title");
            this.mExtension = webExtension;
            this.checked = geckoBundle.getBoolean("checked", false);
            this.visible = geckoBundle.getBoolean("visible", true);
            this.f1792id = geckoBundle.getString("id");
            this.contexts = geckoBundle.getInt("contexts");
            this.type = geckoBundle.getInt("type");
            if (geckoBundle.containsKey("icon")) {
                this.icon = Image.fromSizeSrcBundle(geckoBundle.getBundle("icon"));
            } else {
                this.icon = null;
            }
        }

        void click() {
            GeckoBundle geckoBundle = new GeckoBundle(2);
            geckoBundle.putString("menuId", this.f1792id);
            geckoBundle.putString("extensionId", this.mExtension.f1790id);
            EventDispatcher.getInstance().dispatch("GeckoView:WebExtension:MenuClick", geckoBundle);
        }
    }

    public void setDownloadDelegate(DownloadDelegate downloadDelegate) {
        this.mDelegateController.onDownloadDelegate(downloadDelegate);
    }

    public DownloadDelegate getDownloadDelegate() {
        return this.mDelegateController.getDownloadDelegate();
    }

    public static class Download {
        public static final int INTERRUPT_REASON_CRASH = 24;
        public static final int INTERRUPT_REASON_FILE_ACCESS_DENIED = 2;
        public static final int INTERRUPT_REASON_FILE_BLOCKED = 8;
        public static final int INTERRUPT_REASON_FILE_FAILED = 1;
        public static final int INTERRUPT_REASON_FILE_NAME_TOO_LONG = 4;
        public static final int INTERRUPT_REASON_FILE_NO_SPACE = 3;
        public static final int INTERRUPT_REASON_FILE_SECURITY_CHECK_FAILED = 9;
        public static final int INTERRUPT_REASON_FILE_TOO_LARGE = 5;
        public static final int INTERRUPT_REASON_FILE_TOO_SHORT = 10;
        public static final int INTERRUPT_REASON_FILE_TRANSIENT_ERROR = 7;
        public static final int INTERRUPT_REASON_FILE_VIRUS_INFECTED = 6;
        public static final int INTERRUPT_REASON_NETWORK_DISCONNECTED = 13;
        public static final int INTERRUPT_REASON_NETWORK_FAILED = 11;
        public static final int INTERRUPT_REASON_NETWORK_INVALID_REQUEST = 15;
        public static final int INTERRUPT_REASON_NETWORK_SERVER_DOWN = 14;
        public static final int INTERRUPT_REASON_NETWORK_TIMEOUT = 12;
        public static final int INTERRUPT_REASON_NO_INTERRUPT = 0;
        public static final int INTERRUPT_REASON_SERVER_BAD_CONTENT = 18;
        public static final int INTERRUPT_REASON_SERVER_CERT_PROBLEM = 20;
        public static final int INTERRUPT_REASON_SERVER_FAILED = 16;
        public static final int INTERRUPT_REASON_SERVER_FORBIDDEN = 21;
        public static final int INTERRUPT_REASON_SERVER_NO_RANGE = 17;
        public static final int INTERRUPT_REASON_SERVER_UNAUTHORIZED = 19;
        public static final int INTERRUPT_REASON_USER_CANCELED = 22;
        public static final int INTERRUPT_REASON_USER_SHUTDOWN = 23;
        public static final int STATE_COMPLETE = 2;
        public static final int STATE_INTERRUPTED = 1;
        public static final int STATE_IN_PROGRESS = 0;

        /* JADX INFO: renamed from: id */
        public final int f1791id;

        interface Delegate {
            default GeckoResult<Void> onCancel(WebExtension webExtension, Download download) {
                return null;
            }

            default GeckoResult<Void> onErase(WebExtension webExtension, Download download) {
                return null;
            }

            default GeckoResult<Void> onOpen(WebExtension webExtension, Download download) {
                return null;
            }

            default GeckoResult<Void> onPause(WebExtension webExtension, Download download) {
                return null;
            }

            default GeckoResult<Void> onRemoveFile(WebExtension webExtension, Download download) {
                return null;
            }

            default GeckoResult<Void> onResume(WebExtension webExtension, Download download) {
                return null;
            }
        }

        public @interface DownloadInterruptReason {
        }

        public @interface DownloadState {
        }

        public interface Info {
            default long bytesReceived() {
                return 0L;
            }

            default boolean canResume() {
                return false;
            }

            default Long endTime() {
                return null;
            }

            default Integer error() {
                return null;
            }

            default Long estimatedEndTime() {
                return null;
            }

            default boolean fileExists() {
                return false;
            }

            default long fileSize() {
                return -1L;
            }

            default String filename() {
                return "";
            }

            default String mime() {
                return "";
            }

            default boolean paused() {
                return false;
            }

            default String referrer() {
                return "";
            }

            default long startTime() {
                return -1L;
            }

            default int state() {
                return 0;
            }

            default long totalBytes() {
                return -1L;
            }
        }

        void setDelegate(Delegate delegate) {
        }

        protected Download(int i) {
            this.f1791id = i;
        }

        public GeckoResult<Void> update(Info info) {
            GeckoBundle geckoBundle = new GeckoBundle(12);
            geckoBundle.putInt("downloadItemId", this.f1791id);
            geckoBundle.putString("filename", info.filename());
            geckoBundle.putString(Annotation.MIMETYPE, info.mime());
            geckoBundle.putString("startTime", String.valueOf(info.startTime()));
            geckoBundle.putString("endTime", info.endTime() == null ? null : String.valueOf(info.endTime()));
            geckoBundle.putInt(ClassGroupActivity.KEY_SATUS, info.state());
            geckoBundle.putBoolean("canResume", info.canResume());
            geckoBundle.putBoolean("paused", info.paused());
            Integer numError = info.error();
            if (numError != null) {
                geckoBundle.putInt("error", numError.intValue());
            }
            geckoBundle.putLong("totalBytes", info.totalBytes());
            geckoBundle.putLong("fileSize", info.fileSize());
            geckoBundle.putBoolean("exists", info.fileExists());
            return EventDispatcher.getInstance().queryVoid("GeckoView:WebExtension:DownloadChanged", geckoBundle).map(null, new GeckoResult.OnExceptionMapper() { // from class: org.mozilla.geckoview.WebExtension$Download$$ExternalSyntheticLambda0
                @Override // org.mozilla.geckoview.GeckoResult.OnExceptionMapper
                public final Throwable onException(Throwable th) {
                    return WebExtension.Download.lambda$update$0(th);
                }
            });
        }

        static /* synthetic */ Throwable lambda$update$0(Throwable th) throws Throwable {
            if (!(th instanceof EventDispatcher.QueryException)) {
                return th;
            }
            EventDispatcher.QueryException queryException = (EventDispatcher.QueryException) th;
            return queryException.data instanceof String ? new IllegalArgumentException((String) queryException.data) : th;
        }

        static GeckoBundle downloadInfoToBundle(Info info) {
            GeckoBundle geckoBundle = new GeckoBundle();
            geckoBundle.putLong("bytesReceived", info.bytesReceived());
            geckoBundle.putBoolean("canResume", info.canResume());
            geckoBundle.putBoolean("exists", info.fileExists());
            geckoBundle.putString("filename", info.filename());
            geckoBundle.putLong("fileSize", info.fileSize());
            geckoBundle.putString(Annotation.MIMETYPE, info.mime());
            geckoBundle.putBoolean("paused", info.paused());
            geckoBundle.putString("referrer", info.referrer());
            geckoBundle.putString("startTime", String.valueOf(info.startTime()));
            geckoBundle.putInt(ClassGroupActivity.KEY_SATUS, info.state());
            geckoBundle.putLong("totalBytes", info.totalBytes());
            Long lEndTime = info.endTime();
            if (lEndTime != null) {
                geckoBundle.putString("endTime", lEndTime.toString());
            }
            Integer numError = info.error();
            if (numError != null) {
                geckoBundle.putInt("error", numError.intValue());
            }
            Long lEstimatedEndTime = info.estimatedEndTime();
            if (lEstimatedEndTime != null) {
                geckoBundle.putString("estimatedEndTime", lEstimatedEndTime.toString());
            }
            return geckoBundle;
        }
    }

    public static class DownloadRequest {
        public static final int CONFLICT_ACTION_OVERWRITE = 1;
        public static final int CONFLICT_ACTION_PROMPT = 2;
        public static final int CONFLICT_ACTION_UNIQUIFY = 0;
        public final boolean allowHttpErrors;
        public final int conflictActionFlag;
        public final int downloadFlags;
        public final String filename;
        public final WebRequest request;
        public final boolean saveAs;

        protected DownloadRequest(Builder builder) {
            this.request = builder.mRequest;
            this.downloadFlags = builder.mDownloadFlags;
            this.filename = builder.mFilename;
            this.conflictActionFlag = builder.mConflictActionFlag;
            this.saveAs = builder.mSaveAs;
            this.allowHttpErrors = builder.mAllowHttpErrors;
        }

        static DownloadRequest fromBundle(GeckoBundle geckoBundle) {
            WebRequest.Builder builder = new WebRequest.Builder(geckoBundle.getString("url"));
            String string = geckoBundle.getString("method");
            if (string != null) {
                builder.method(string);
                if (string.equals("POST")) {
                    builder.body(geckoBundle.getString("body"));
                }
            }
            GeckoBundle[] bundleArray = geckoBundle.getBundleArray("headers");
            int i = 0;
            if (bundleArray != null) {
                for (GeckoBundle geckoBundle2 : bundleArray) {
                    String string2 = geckoBundle2.getString("value");
                    if (string2 == null) {
                        string2 = geckoBundle2.getString("binaryValue");
                    }
                    builder.addHeader(geckoBundle2.getString("name"), string2);
                }
            }
            WebRequest webRequestBuild = builder.build();
            int i2 = geckoBundle.getBoolean("incognito") ? 8 : 0;
            boolean z = geckoBundle.getBoolean("allowHttpErrors");
            String string3 = geckoBundle.getString("conflictAction");
            if (string3 != null) {
                String lowerCase = string3.toLowerCase(Locale.ROOT);
                lowerCase.hashCode();
                if (lowerCase.equals("prompt")) {
                    i = 2;
                } else if (lowerCase.equals("overwrite")) {
                    i = 1;
                }
            }
            return new Builder(webRequestBuild).filename(geckoBundle.getString("filename")).downloadFlags(i2).conflictAction(i).saveAs(geckoBundle.getBoolean("saveAs")).allowHttpErrors(z).build();
        }

        static class Builder {
            private final WebRequest mRequest;
            private int mDownloadFlags = 0;
            private String mFilename = null;
            private int mConflictActionFlag = 0;
            private boolean mSaveAs = false;
            private boolean mAllowHttpErrors = false;

            Builder(WebRequest webRequest) {
                this.mRequest = webRequest;
            }

            Builder downloadFlags(int i) {
                this.mDownloadFlags = i;
                return this;
            }

            Builder filename(String str) {
                this.mFilename = str;
                return this;
            }

            Builder conflictAction(int i) {
                this.mConflictActionFlag = i;
                return this;
            }

            Builder saveAs(boolean z) {
                this.mSaveAs = z;
                return this;
            }

            Builder allowHttpErrors(boolean z) {
                this.mAllowHttpErrors = z;
                return this;
            }

            DownloadRequest build() {
                return new DownloadRequest(this);
            }
        }
    }

    public static class DownloadInitData {
        public final Download download;
        public final Download.Info initData;

        public DownloadInitData(Download download, Download.Info info) {
            this.download = download;
            this.initData = info;
        }
    }
}
