package org.mozilla.geckoview;

import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.net.Uri;
import android.os.Binder;
import android.os.Build;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Log;
import android.util.SparseArray;
import android.view.Surface;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import androidx.core.app.NotificationCompat;
import com.itextpdf.text.html.HtmlTags;
import com.itextpdf.text.pdf.BidiOrder;
import com.mohen.edu.main.CommonWebViewActivity;
import com.mohen.edu.main.core.Configure;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.AbstractSequentialList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import org.apache.commons.lang3.concurrent.AbstractCircuitBreaker;
import org.apache.http.protocol.HTTP;
import org.bouncycastle.jcajce.util.AnnotatedPrivateKey;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.GeckoThread;
import org.mozilla.gecko.IGeckoEditableParent;
import org.mozilla.gecko.NativeQueue;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;
import org.mozilla.gecko.util.BundleEventListener;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.gecko.util.IntentUtils;
import org.mozilla.gecko.util.ThreadUtils;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoSession {
    static final int COMPOSITOR_CONTROLLER_OPEN = 2;
    private static final int DATA_URI_MAX_LENGTH = 2097152;
    private static final boolean DEBUG = false;
    public static final int FINDER_DISPLAY_DIM_PAGE = 2;
    public static final int FINDER_DISPLAY_DRAW_LINK_OUTLINE = 4;
    public static final int FINDER_DISPLAY_HIGHLIGHT_ALL = 1;
    public static final int FINDER_FIND_BACKWARDS = 1;
    public static final int FINDER_FIND_LINKS_ONLY = 8;
    public static final int FINDER_FIND_MATCH_CASE = 2;
    public static final int FINDER_FIND_WHOLE_WORD = 4;
    static final int FIRST_PAINT = 0;
    public static final int HEADER_FILTER_CORS_SAFELISTED = 1;
    public static final int HEADER_FILTER_UNRESTRICTED_UNSAFE = 2;
    static final int IS_COMPOSITOR_CONTROLLER_OPEN = 3;
    static final int LAYERS_UPDATED = 1;
    public static final int LOAD_FLAGS_ALLOW_POPUPS = 8;
    public static final int LOAD_FLAGS_BYPASS_CACHE = 1;
    public static final int LOAD_FLAGS_BYPASS_CLASSIFIER = 16;
    public static final int LOAD_FLAGS_BYPASS_PROXY = 2;
    public static final int LOAD_FLAGS_EXTERNAL = 4;
    public static final int LOAD_FLAGS_FORCE_ALLOW_DATA_URI = 32;
    public static final int LOAD_FLAGS_NONE = 0;
    public static final int LOAD_FLAGS_REPLACE_HISTORY = 64;
    private static final String LOGTAG = "GeckoSession";
    private static final int WINDOW_CLOSE = 0;
    private static final int WINDOW_OPEN = 1;
    private static final int WINDOW_TRANSFER_IN = 3;
    private static final int WINDOW_TRANSFER_OUT = 2;
    int handlersCount;
    private SessionAccessibility mAccessibility;
    private boolean mAttachedCompositor;
    private Autofill.Support mAutofillSupport;
    private int mClientHeight;
    private int mClientTop;
    final Compositor mCompositor;
    private boolean mCompositorReady;
    private final GeckoSessionHandler<ContentBlocking.Delegate> mContentBlockingHandler;
    private final GeckoSessionHandler<ContentDelegate> mContentHandler;
    private CompositorController mController;
    private GeckoDisplay mDisplay;
    private int mDynamicToolbarMaxHeight;
    private final EventDispatcher mEventDispatcher;
    private SessionFinder mFinder;
    private int mFixedBottomOffset;
    private int mHeight;
    private final GeckoSessionHandler<HistoryDelegate> mHistoryHandler;
    private String mId;
    private int mLeft;
    private final Listener mListener;
    private final GeckoSessionHandler<MediaDelegate> mMediaHandler;
    private final MediaSession.Handler mMediaSessionHandler;
    private final NativeQueue mNativeQueue;
    private final GeckoSessionHandler<NavigationDelegate> mNavigationHandler;
    private int mOffsetX;
    private int mOffsetY;
    private OverscrollEdgeEffect mOverscroll;
    private PanZoomController mPanZoomController;
    private final GeckoSessionHandler<PermissionDelegate> mPermissionHandler;
    private final GeckoSessionHandler<ContentDelegate> mProcessHangHandler;
    private final GeckoSessionHandler<ProgressDelegate> mProgressHandler;
    private PromptDelegate mPromptDelegate;
    private final GeckoSessionHandler<ScrollDelegate> mScrollHandler;
    private final GeckoSessionHandler<SelectionActionDelegate> mSelectionActionDelegate;
    private final GeckoSessionHandler<?>[] mSessionHandlers;
    private GeckoSessionSettings mSettings;
    private boolean mShouldPinOnScreen;
    private SessionState mStateCache;
    private Surface mSurface;
    private final SessionTextInput mTextInput;
    private int mTop;
    private float mViewportLeft;
    private float mViewportTop;
    private float mViewportZoom;
    private final WebExtension.SessionController mWebExtensionController;
    private int mWidth;
    protected Window mWindow;

    public interface ScrollDelegate {
        default void onScrollChanged(GeckoSession geckoSession, int i, int i2) {
        }
    }

    public interface TextInputDelegate {
        public static final int RESTART_REASON_BLUR = 1;
        public static final int RESTART_REASON_CONTENT_CHANGE = 2;
        public static final int RESTART_REASON_FOCUS = 0;

        default void hideSoftInput(GeckoSession geckoSession) {
        }

        default void restartInput(GeckoSession geckoSession, int i) {
        }

        default void showSoftInput(GeckoSession geckoSession) {
        }

        default void updateCursorAnchorInfo(GeckoSession geckoSession, CursorAnchorInfo cursorAnchorInfo) {
        }

        default void updateExtractedText(GeckoSession geckoSession, ExtractedTextRequest extractedTextRequest, ExtractedText extractedText) {
        }

        default void updateSelection(GeckoSession geckoSession, int i, int i2, int i3, int i4) {
        }
    }

    private enum State implements NativeQueue.State {
        INITIAL(0),
        READY(1);

        private final int mRank;

        @Override // org.mozilla.gecko.NativeQueue.State
        /* JADX INFO: renamed from: is */
        public boolean mo305is(NativeQueue.State state) {
            return this == state;
        }

        State(int i) {
            this.mRank = i;
        }

        @Override // org.mozilla.gecko.NativeQueue.State
        public boolean isAtLeast(NativeQueue.State state) {
            return (state instanceof State) && this.mRank >= ((State) state).mRank;
        }
    }

    String getId() {
        return this.mId;
    }

    class Compositor extends JNIObject {
        @WrapForJNI(calledFrom = "ui", dispatchTo = "gecko")
        public native void attachNPZC(PanZoomController.NativeProvider nativeProvider);

        @Override // org.mozilla.gecko.mozglue.JNIObject
        @WrapForJNI(dispatchTo = "gecko")
        protected native void disposeNative();

        @WrapForJNI(calledFrom = "ui", dispatchTo = "current")
        public native void enableLayerUpdateNotifications(boolean z);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "gecko")
        public native void onBoundsChanged(int i, int i2, int i3, int i4);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "gecko")
        public native void onSafeAreaInsetsChanged(int i, int i2, int i3, int i4);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "current")
        native void requestScreenPixels(GeckoResult<Bitmap> geckoResult, Bitmap bitmap, int i, int i2, int i3, int i4, int i5, int i6);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "current")
        public native void sendToolbarAnimatorMessage(int i);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "current")
        public native void setDefaultClearColor(int i);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "gecko")
        public native void setDynamicToolbarMaxHeight(int i);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "gecko")
        public native void setFixedBottomOffset(int i);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "current")
        public native void setMaxToolbarHeight(int i);

        @WrapForJNI(calledFrom = "ui", dispatchTo = "current")
        public native void syncPauseCompositor();

        @WrapForJNI(calledFrom = "ui", dispatchTo = "current")
        public native void syncResumeResizeCompositor(int i, int i2, int i3, int i4, Object obj);

        Compositor() {
        }

        public boolean isReady() {
            return GeckoSession.this.isCompositorReady();
        }

        @WrapForJNI(calledFrom = "ui")
        private void onCompositorAttached() {
            GeckoSession.this.onCompositorAttached();
        }

        @WrapForJNI(calledFrom = "ui")
        private void onCompositorDetached() {
            GeckoSession.this.onCompositorDetached();
        }

        @WrapForJNI(calledFrom = "ui")
        private void recvToolbarAnimatorMessage(int i) {
            GeckoSession.this.handleCompositorMessage(i);
        }

        @WrapForJNI(calledFrom = "ui")
        private void updateRootFrameMetrics(float f, float f2, float f3) {
            GeckoSession.this.onMetricsChanged(f, f2, f3);
        }

        @WrapForJNI(calledFrom = "ui")
        private void updateOverscrollVelocity(float f, float f2) {
            GeckoSession.this.updateOverscrollVelocity(f, f2);
        }

        @WrapForJNI(calledFrom = "ui")
        private void updateOverscrollOffset(float f, float f2) {
            GeckoSession.this.updateOverscrollOffset(f, f2);
        }

        protected void finalize() throws Throwable {
            disposeNative();
        }
    }

    @WrapForJNI(calledFrom = "ui", stubName = "GetCompositor")
    private Object getCompositorFromNative() {
        if (this.mCompositorReady) {
            return this.mCompositor;
        }
        return null;
    }

    /* JADX INFO: renamed from: org.mozilla.geckoview.GeckoSession$1 */
    class C23951 extends GeckoSessionHandler<HistoryDelegate> {
        C23951(String str, GeckoSession geckoSession, String[] strArr) {
            super(str, geckoSession, strArr);
        }

        @Override // org.mozilla.geckoview.GeckoSessionHandler
        public void handleMessage(HistoryDelegate historyDelegate, String str, GeckoBundle geckoBundle, final EventCallback eventCallback) {
            GeckoBundle bundle;
            if ("GeckoView:OnVisited".equals(str)) {
                GeckoResult<Boolean> geckoResultOnVisited = historyDelegate.onVisited(GeckoSession.this, geckoBundle.getString("url"), geckoBundle.getString("lastVisitedURL"), geckoBundle.getInt("flags"));
                if (geckoResultOnVisited == null) {
                    eventCallback.sendSuccess(false);
                    return;
                } else {
                    geckoResultOnVisited.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$1$$ExternalSyntheticLambda0
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendSuccess(Boolean.valueOf(((Boolean) obj).booleanValue()));
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$1$$ExternalSyntheticLambda1
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendSuccess(false);
                        }
                    });
                    return;
                }
            }
            if ("GeckoView:GetVisited".equals(str)) {
                GeckoResult<boolean[]> visited = historyDelegate.getVisited(GeckoSession.this, geckoBundle.getStringArray("urls"));
                if (visited == null) {
                    eventCallback.sendSuccess(null);
                    return;
                } else {
                    visited.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$1$$ExternalSyntheticLambda3
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendSuccess((boolean[]) obj);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$1$$ExternalSyntheticLambda2
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to fetch visited statuses for URIs");
                        }
                    });
                    return;
                }
            }
            if (!"GeckoView:StateUpdated".equals(str) || (bundle = geckoBundle.getBundle("data")) == null) {
                return;
            }
            int size = GeckoSession.this.mStateCache.size();
            GeckoSession.this.mStateCache.updateSessionState(bundle);
            ProgressDelegate progressDelegate = GeckoSession.this.getProgressDelegate();
            if (progressDelegate != null) {
                SessionState sessionState = new SessionState(GeckoSession.this.mStateCache);
                if (!sessionState.isEmpty()) {
                    progressDelegate.onSessionStateChange(GeckoSession.this, sessionState);
                }
            }
            if (bundle.getBundle("historychange") != null) {
                SessionState sessionState2 = new SessionState(GeckoSession.this.mStateCache);
                historyDelegate.onHistoryStateChange(GeckoSession.this, sessionState2);
                if (size <= 1 || sessionState2.size() != 1 || GeckoSession.this.mNavigationHandler.getDelegate() == null) {
                    return;
                }
                ((NavigationDelegate) GeckoSession.this.mNavigationHandler.getDelegate()).onCanGoForward(GeckoSession.this, false);
                ((NavigationDelegate) GeckoSession.this.mNavigationHandler.getDelegate()).onCanGoBack(GeckoSession.this, false);
            }
        }
    }

    /* JADX INFO: renamed from: org.mozilla.geckoview.GeckoSession$3 */
    class C23993 extends GeckoSessionHandler<NavigationDelegate> {
        private int convertGeckoTarget(int i) {
            return (i == 0 || i == 1) ? 1 : 2;
        }

        C23993(String str, GeckoSession geckoSession, String[] strArr, String[] strArr2) {
            super(str, geckoSession, strArr, strArr2);
        }

        @Override // org.mozilla.geckoview.GeckoSessionHandler
        public void handleDefaultMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            if ("GeckoView:OnLoadRequest".equals(str)) {
                eventCallback.sendSuccess(false);
            } else if ("GeckoView:OnLoadError".equals(str)) {
                eventCallback.sendSuccess(null);
            } else {
                super.handleDefaultMessage(str, geckoBundle, eventCallback);
            }
        }

        @Override // org.mozilla.geckoview.GeckoSessionHandler
        public void handleMessage(NavigationDelegate navigationDelegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            Log.d(GeckoSession.LOGTAG, "handleMessage " + str + " uri=" + geckoBundle.getString("uri"));
            if ("GeckoView:LocationChange".equals(str)) {
                if (geckoBundle.getBoolean("isTopLevel")) {
                    navigationDelegate.onLocationChange(GeckoSession.this, geckoBundle.getString("uri"), PermissionDelegate.ContentPermission.fromBundleArray(geckoBundle.getBundleArray("permissions")));
                }
                navigationDelegate.onCanGoBack(GeckoSession.this, geckoBundle.getBoolean("canGoBack"));
                navigationDelegate.onCanGoForward(GeckoSession.this, geckoBundle.getBoolean("canGoForward"));
                return;
            }
            if ("GeckoView:OnLoadRequest".equals(str)) {
                NavigationDelegate.LoadRequest loadRequest = new NavigationDelegate.LoadRequest(geckoBundle.getString("uri"), geckoBundle.getString("triggerUri"), geckoBundle.getInt("where"), geckoBundle.getInt("flags"), geckoBundle.getBoolean("hasUserGesture"), false);
                if (!IntentUtils.isUriSafeForScheme(loadRequest.uri)) {
                    eventCallback.sendError("Blocked unsafe intent URI");
                    navigationDelegate.onLoadError(GeckoSession.this, loadRequest.uri, new WebRequestError(53, 5, null));
                    return;
                }
                GeckoResult<AllowOrDeny> geckoResultOnLoadRequest = navigationDelegate.onLoadRequest(GeckoSession.this, loadRequest);
                if (geckoResultOnLoadRequest == null) {
                    eventCallback.sendSuccess(null);
                    return;
                } else {
                    eventCallback.resolveTo(geckoResultOnLoadRequest.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.GeckoSession$3$$ExternalSyntheticLambda2
                        @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                        public final Object onValue(Object obj) {
                            return GeckoSession.C23993.lambda$handleMessage$0((AllowOrDeny) obj);
                        }
                    }));
                    return;
                }
            }
            if ("GeckoView:OnLoadError".equals(str)) {
                GeckoResult<String> geckoResultOnLoadError = navigationDelegate.onLoadError(GeckoSession.this, geckoBundle.getString("uri"), WebRequestError.fromGeckoError(geckoBundle.getLong("error"), geckoBundle.getInt("errorModule"), geckoBundle.getInt("errorClass"), null));
                if (geckoResultOnLoadError == null) {
                    eventCallback.sendError("abort");
                    return;
                } else {
                    eventCallback.resolveTo(geckoResultOnLoadError.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.GeckoSession$3$$ExternalSyntheticLambda1
                        @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                        public final Object onValue(Object obj) {
                            return GeckoSession.C23993.lambda$handleMessage$1((String) obj);
                        }
                    }));
                    return;
                }
            }
            if ("GeckoView:OnNewSession".equals(str)) {
                GeckoResult<GeckoSession> geckoResultOnNewSession = navigationDelegate.onNewSession(GeckoSession.this, geckoBundle.getString("uri"));
                if (geckoResultOnNewSession == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    eventCallback.resolveTo(geckoResultOnNewSession.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.GeckoSession$3$$ExternalSyntheticLambda0
                        @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                        public final Object onValue(Object obj) {
                            return this.f$0.m2231lambda$handleMessage$2$orgmozillageckoviewGeckoSession$3((GeckoSession) obj);
                        }
                    }));
                }
            }
        }

        static /* synthetic */ Boolean lambda$handleMessage$0(AllowOrDeny allowOrDeny) throws Throwable {
            ThreadUtils.assertOnUiThread();
            if (allowOrDeny == AllowOrDeny.ALLOW) {
                return false;
            }
            if (allowOrDeny == AllowOrDeny.DENY) {
                return true;
            }
            throw new IllegalArgumentException("Invalid response");
        }

        static /* synthetic */ String lambda$handleMessage$1(String str) throws Throwable {
            if (str != null) {
                return str;
            }
            throw new IllegalArgumentException("abort");
        }

        /* JADX INFO: renamed from: lambda$handleMessage$2$org-mozilla-geckoview-GeckoSession$3, reason: not valid java name */
        /* synthetic */ String m2231lambda$handleMessage$2$orgmozillageckoviewGeckoSession$3(GeckoSession geckoSession) throws Throwable {
            ThreadUtils.assertOnUiThread();
            if (geckoSession == null) {
                return null;
            }
            if (geckoSession.isOpen()) {
                throw new AssertionError("Must use an unopened GeckoSession instance");
            }
            if (GeckoSession.this.mWindow == null) {
                throw new IllegalArgumentException("Session is not attached to a window");
            }
            geckoSession.open(GeckoSession.this.mWindow.runtime);
            return geckoSession.getId();
        }
    }

    /* JADX INFO: renamed from: org.mozilla.geckoview.GeckoSession$4 */
    class C24004 extends GeckoSessionHandler<ContentDelegate> {
        C24004(String str, GeckoSession geckoSession, String[] strArr) {
            super(str, geckoSession, strArr);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // org.mozilla.geckoview.GeckoSessionHandler
        public void handleMessage(ContentDelegate contentDelegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            Log.d(GeckoSession.LOGTAG, "handleMessage " + str + " uri=" + geckoBundle.getString("uri"));
            GeckoResult<SlowScriptResponse> geckoResultOnSlowScript = contentDelegate.onSlowScript(GeckoSession.this, geckoBundle.getString("scriptFileName"));
            if (geckoResultOnSlowScript != null) {
                final int i = geckoBundle.getInt("hangId");
                geckoResultOnSlowScript.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$4$$ExternalSyntheticLambda0
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        this.f$0.m2232lambda$handleMessage$0$orgmozillageckoviewGeckoSession$4(i, (SlowScriptResponse) obj);
                    }
                });
            } else {
                GeckoBundle geckoBundle2 = new GeckoBundle();
                geckoBundle2.putInt("hangId", geckoBundle.getInt("hangId"));
                GeckoSession.this.mEventDispatcher.dispatch("GeckoView:HangReportStop", geckoBundle2);
            }
        }

        /* JADX INFO: renamed from: lambda$handleMessage$0$org-mozilla-geckoview-GeckoSession$4, reason: not valid java name */
        /* synthetic */ void m2232lambda$handleMessage$0$orgmozillageckoviewGeckoSession$4(int i, SlowScriptResponse slowScriptResponse) {
            if (slowScriptResponse != null) {
                GeckoBundle geckoBundle = new GeckoBundle();
                geckoBundle.putInt("hangId", i);
                int i2 = C239711.$SwitchMap$org$mozilla$geckoview$SlowScriptResponse[slowScriptResponse.ordinal()];
                if (i2 == 1) {
                    GeckoSession.this.mEventDispatcher.dispatch("GeckoView:HangReportStop", geckoBundle);
                } else {
                    if (i2 != 2) {
                        return;
                    }
                    GeckoSession.this.mEventDispatcher.dispatch("GeckoView:HangReportWait", geckoBundle);
                }
            }
        }
    }

    /* JADX INFO: renamed from: org.mozilla.geckoview.GeckoSession$11 */
    static /* synthetic */ class C239711 {
        static final /* synthetic */ int[] $SwitchMap$org$mozilla$geckoview$SlowScriptResponse;

        static {
            int[] iArr = new int[SlowScriptResponse.values().length];
            $SwitchMap$org$mozilla$geckoview$SlowScriptResponse = iArr;
            try {
                iArr[SlowScriptResponse.STOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$org$mozilla$geckoview$SlowScriptResponse[SlowScriptResponse.CONTINUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private static class PermissionCallback implements PermissionDelegate.Callback, PermissionDelegate.MediaCallback {
        private EventCallback mCallback;
        private final String mType;

        public PermissionCallback(String str, EventCallback eventCallback) {
            this.mType = str;
            this.mCallback = eventCallback;
        }

        private void submit(Object obj) {
            EventCallback eventCallback = this.mCallback;
            if (eventCallback != null) {
                eventCallback.sendSuccess(obj);
                this.mCallback = null;
            }
        }

        @Override // org.mozilla.geckoview.GeckoSession.PermissionDelegate.Callback
        public void grant() {
            if ("media".equals(this.mType)) {
                throw new UnsupportedOperationException();
            }
            submit(true);
        }

        @Override // org.mozilla.geckoview.GeckoSession.PermissionDelegate.Callback, org.mozilla.geckoview.GeckoSession.PermissionDelegate.MediaCallback
        public void reject() {
            submit(false);
        }

        @Override // org.mozilla.geckoview.GeckoSession.PermissionDelegate.MediaCallback
        public void grant(String str, String str2) {
            if (!"media".equals(this.mType)) {
                throw new UnsupportedOperationException();
            }
            GeckoBundle geckoBundle = new GeckoBundle(2);
            geckoBundle.putString("video", str);
            geckoBundle.putString("audio", str2);
            submit(geckoBundle);
        }

        @Override // org.mozilla.geckoview.GeckoSession.PermissionDelegate.MediaCallback
        public void grant(PermissionDelegate.MediaSource mediaSource, PermissionDelegate.MediaSource mediaSource2) {
            grant(mediaSource != null ? mediaSource.f1785id : null, mediaSource2 != null ? mediaSource2.f1785id : null);
        }
    }

    public GeckoResult<String> getUserAgent() {
        return this.mEventDispatcher.queryString("GeckoView:GetUserAgent");
    }

    public static String getDefaultUserAgent() {
        return BuildConfig.USER_AGENT_GECKOVIEW_MOBILE;
    }

    public PermissionDelegate getPermissionDelegate() {
        ThreadUtils.assertOnUiThread();
        return this.mPermissionHandler.getDelegate();
    }

    public void setPermissionDelegate(PermissionDelegate permissionDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mPermissionHandler.setDelegate(permissionDelegate, this);
    }

    static final class Window extends JNIObject implements IInterface {
        private Binder mBinder;
        private NativeQueue mNativeQueue;
        private WeakReference<GeckoSession> mOwner;
        public final GeckoRuntime runtime;

        @WrapForJNI(dispatchTo = "proxy", stubName = HTTP.CONN_CLOSE)
        private native void nativeClose();

        @WrapForJNI(dispatchTo = "proxy", stubName = "DisposeNative")
        private native void nativeDisposeNative();

        @WrapForJNI(dispatchTo = "proxy", stubName = "Transfer")
        private native void nativeTransfer(NativeQueue nativeQueue, Compositor compositor, EventDispatcher eventDispatcher, SessionAccessibility.NativeProvider nativeProvider, GeckoBundle geckoBundle);

        @WrapForJNI(dispatchTo = "proxy")
        public static native void open(Window window, NativeQueue nativeQueue, Compositor compositor, EventDispatcher eventDispatcher, SessionAccessibility.NativeProvider nativeProvider, GeckoBundle geckoBundle, String str, String str2, int i, boolean z);

        @WrapForJNI(dispatchTo = "proxy")
        public native void attachAccessibility(SessionAccessibility.NativeProvider nativeProvider);

        @WrapForJNI(dispatchTo = "proxy")
        public native void attachEditable(IGeckoEditableParent iGeckoEditableParent);

        public Window(GeckoRuntime geckoRuntime, GeckoSession geckoSession, NativeQueue nativeQueue) {
            this.runtime = geckoRuntime;
            this.mOwner = new WeakReference<>(geckoSession);
            this.mNativeQueue = nativeQueue;
        }

        @Override // android.os.IInterface
        public Binder asBinder() {
            if (this.mBinder == null) {
                Binder binder = new Binder();
                this.mBinder = binder;
                binder.attachInterface(this, Window.class.getName());
            }
            return this.mBinder;
        }

        @Override // org.mozilla.gecko.mozglue.JNIObject
        public void disposeNative() {
            if (GeckoThread.isStateAtLeast(GeckoThread.State.PROFILE_READY)) {
                nativeDisposeNative();
            } else {
                GeckoThread.queueNativeCallUntil(GeckoThread.State.PROFILE_READY, this, "nativeDisposeNative", new Object[0]);
            }
        }

        public void close() {
            synchronized (this) {
                NativeQueue nativeQueue = this.mNativeQueue;
                if (nativeQueue == null) {
                    return;
                }
                nativeQueue.reset(State.INITIAL);
                this.mNativeQueue = null;
                this.mOwner = new WeakReference<>(null);
                asBinder().attachInterface(null, Window.class.getName());
                if (GeckoThread.isStateAtLeast(GeckoThread.State.PROFILE_READY)) {
                    nativeClose();
                } else {
                    GeckoThread.queueNativeCallUntil(GeckoThread.State.PROFILE_READY, this, "nativeClose", new Object[0]);
                }
            }
        }

        @WrapForJNI(calledFrom = "gecko")
        private synchronized void onReady(NativeQueue nativeQueue) {
            if (nativeQueue == null) {
                try {
                    if (this.mNativeQueue != null) {
                        if (nativeQueue != null || this.mNativeQueue == nativeQueue) {
                            if (this.mNativeQueue.checkAndSetState(State.INITIAL, State.READY) && nativeQueue == null) {
                                Log.i(GeckoSession.LOGTAG, "zerdatime " + SystemClock.elapsedRealtime() + " - chrome startup finished");
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                if (nativeQueue != null) {
                }
                if (this.mNativeQueue.checkAndSetState(State.INITIAL, State.READY)) {
                    Log.i(GeckoSession.LOGTAG, "zerdatime " + SystemClock.elapsedRealtime() + " - chrome startup finished");
                }
            }
        }

        protected void finalize() throws Throwable {
            close();
            disposeNative();
        }

        @WrapForJNI(calledFrom = "gecko")
        private GeckoResult<Boolean> onLoadRequest(String str, int i, int i2, String str2, boolean z, boolean z2) {
            GeckoSession geckoSession = this.mOwner.get();
            if (geckoSession == null) {
                return GeckoResult.fromValue(false);
            }
            GeckoResult<Boolean> geckoResult = new GeckoResult<>();
            ThreadUtils.postToUiThread(new RunnableC24071(geckoSession, geckoResult, str2, str, i, i2, z, z2));
            return geckoResult;
        }

        /* JADX INFO: renamed from: org.mozilla.geckoview.GeckoSession$Window$1 */
        class RunnableC24071 implements Runnable {
            final /* synthetic */ int val$flags;
            final /* synthetic */ boolean val$hasUserGesture;
            final /* synthetic */ boolean val$isTopLevel;
            final /* synthetic */ GeckoResult val$res;
            final /* synthetic */ GeckoSession val$session;
            final /* synthetic */ String val$triggeringUri;
            final /* synthetic */ String val$uri;
            final /* synthetic */ int val$windowType;

            RunnableC24071(GeckoSession geckoSession, GeckoResult geckoResult, String str, String str2, int i, int i2, boolean z, boolean z2) {
                this.val$session = geckoSession;
                this.val$res = geckoResult;
                this.val$triggeringUri = str;
                this.val$uri = str2;
                this.val$windowType = i;
                this.val$flags = i2;
                this.val$hasUserGesture = z;
                this.val$isTopLevel = z2;
            }

            @Override // java.lang.Runnable
            public void run() {
                GeckoResult<AllowOrDeny> geckoResultOnSubframeLoadRequest;
                NavigationDelegate navigationDelegate = this.val$session.getNavigationDelegate();
                if (navigationDelegate == null) {
                    this.val$res.complete(false);
                    return;
                }
                NavigationDelegate.LoadRequest loadRequest = new NavigationDelegate.LoadRequest(this.val$uri, TextUtils.isEmpty(this.val$triggeringUri) ? null : this.val$triggeringUri, this.val$windowType, this.val$flags, this.val$hasUserGesture, false);
                if (this.val$isTopLevel) {
                    geckoResultOnSubframeLoadRequest = navigationDelegate.onLoadRequest(this.val$session, loadRequest);
                } else {
                    geckoResultOnSubframeLoadRequest = navigationDelegate.onSubframeLoadRequest(this.val$session, loadRequest);
                }
                if (geckoResultOnSubframeLoadRequest == null) {
                    this.val$res.complete(false);
                    return;
                }
                final GeckoResult geckoResult = this.val$res;
                GeckoResult.Consumer<AllowOrDeny> consumer = new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$Window$1$$ExternalSyntheticLambda1
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        GeckoSession.Window.RunnableC24071.lambda$run$0(geckoResult, (AllowOrDeny) obj);
                    }
                };
                final GeckoResult geckoResult2 = this.val$res;
                geckoResultOnSubframeLoadRequest.accept(consumer, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$Window$1$$ExternalSyntheticLambda0
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        geckoResult2.complete(false);
                    }
                });
            }

            static /* synthetic */ void lambda$run$0(GeckoResult geckoResult, AllowOrDeny allowOrDeny) {
                if (allowOrDeny == AllowOrDeny.DENY) {
                    geckoResult.complete(true);
                } else {
                    geckoResult.complete(false);
                }
            }
        }

        @WrapForJNI(calledFrom = "ui")
        private void passExternalWebResponse(WebResponse webResponse) {
            ContentDelegate contentDelegate;
            GeckoSession geckoSession = this.mOwner.get();
            if (geckoSession == null || (contentDelegate = geckoSession.getContentDelegate()) == null) {
                return;
            }
            contentDelegate.onExternalResponse(geckoSession, webResponse);
        }

        @WrapForJNI(calledFrom = "gecko")
        private void onShowDynamicToolbar() {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoSession$Window$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    GeckoSession.Window.lambda$onShowDynamicToolbar$0(this.f$0);
                }
            });
        }

        static /* synthetic */ void lambda$onShowDynamicToolbar$0(Window window) {
            ContentDelegate contentDelegate;
            GeckoSession geckoSession = window.mOwner.get();
            if (geckoSession == null || (contentDelegate = geckoSession.getContentDelegate()) == null) {
                return;
            }
            contentDelegate.onShowDynamicToolbar(geckoSession);
        }
    }

    private class Listener implements BundleEventListener {
        private Listener() {
        }

        /* synthetic */ Listener(GeckoSession geckoSession, C23951 c23951) {
            this();
        }

        void registerListeners() {
            GeckoSession.this.getEventDispatcher().registerUiThreadListener(this, "GeckoView:PinOnScreen", "GeckoView:Prompt", null);
        }

        @Override // org.mozilla.gecko.util.BundleEventListener
        public void handleMessage(String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
            if ("GeckoView:PinOnScreen".equals(str)) {
                GeckoSession.this.setShouldPinOnScreen(geckoBundle.getBoolean("pinned"));
            } else if ("GeckoView:Prompt".equals(str)) {
                GeckoSession.handlePromptEvent(GeckoSession.this, geckoBundle, eventCallback);
            }
        }
    }

    public GeckoSession() {
        this(null);
    }

    public GeckoSession(GeckoSessionSettings geckoSessionSettings) {
        NativeQueue nativeQueue = new NativeQueue(State.INITIAL, State.READY);
        this.mNativeQueue = nativeQueue;
        this.mEventDispatcher = new EventDispatcher(nativeQueue);
        this.mTextInput = new SessionTextInput(this, nativeQueue);
        this.mId = UUID.randomUUID().toString().replace(LatexConstant.MINUS, "");
        this.mPanZoomController = new PanZoomController(this);
        this.mFixedBottomOffset = 0;
        this.mDynamicToolbarMaxHeight = 0;
        this.mViewportZoom = 1.0f;
        this.mCompositor = new Compositor();
        C23951 c23951 = new C23951("GeckoViewHistory", this, new String[]{"GeckoView:OnVisited", "GeckoView:GetVisited", "GeckoView:StateUpdated"});
        this.mHistoryHandler = c23951;
        GeckoSessionHandler<ContentDelegate> geckoSessionHandler = new GeckoSessionHandler<ContentDelegate>("GeckoViewContent", this, new String[]{"GeckoView:ContentCrash", "GeckoView:ContentKill", "GeckoView:ContextMenu", "GeckoView:DOMMetaViewportFit", "GeckoView:PageTitleChanged", "GeckoView:DOMWindowClose", "GeckoView:ExternalResponse", "GeckoView:FocusRequest", "GeckoView:FullScreenEnter", "GeckoView:FullScreenExit", "GeckoView:WebAppManifest", "GeckoView:FirstContentfulPaint", "GeckoView:PaintStatusReset"}) { // from class: org.mozilla.geckoview.GeckoSession.2
            @Override // org.mozilla.geckoview.GeckoSessionHandler
            public void handleMessage(ContentDelegate contentDelegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                if ("GeckoView:ContentCrash".equals(str)) {
                    GeckoSession.this.close();
                    contentDelegate.onCrash(GeckoSession.this);
                    return;
                }
                if ("GeckoView:ContentKill".equals(str)) {
                    GeckoSession.this.close();
                    contentDelegate.onKill(GeckoSession.this);
                    return;
                }
                if ("GeckoView:ContextMenu".equals(str)) {
                    contentDelegate.onContextMenu(GeckoSession.this, geckoBundle.getInt("screenX"), geckoBundle.getInt("screenY"), new ContentDelegate.ContextElement(geckoBundle.getString("baseUri"), geckoBundle.getString("uri"), geckoBundle.getString("title"), geckoBundle.getString("alt"), geckoBundle.getString("elementType"), geckoBundle.getString("elementSrc")));
                    return;
                }
                if ("GeckoView:DOMMetaViewportFit".equals(str)) {
                    contentDelegate.onMetaViewportFitChange(GeckoSession.this, geckoBundle.getString("viewportfit"));
                    return;
                }
                if ("GeckoView:PageTitleChanged".equals(str)) {
                    contentDelegate.onTitleChange(GeckoSession.this, geckoBundle.getString("title"));
                    return;
                }
                if ("GeckoView:FocusRequest".equals(str)) {
                    contentDelegate.onFocusRequest(GeckoSession.this);
                    return;
                }
                if ("GeckoView:DOMWindowClose".equals(str)) {
                    contentDelegate.onCloseRequest(GeckoSession.this);
                    return;
                }
                if ("GeckoView:FullScreenEnter".equals(str)) {
                    contentDelegate.onFullScreen(GeckoSession.this, true);
                    return;
                }
                if ("GeckoView:FullScreenExit".equals(str)) {
                    contentDelegate.onFullScreen(GeckoSession.this, false);
                    return;
                }
                if ("GeckoView:WebAppManifest".equals(str)) {
                    GeckoBundle bundle = geckoBundle.getBundle("manifest");
                    if (bundle == null) {
                        return;
                    }
                    try {
                        contentDelegate.onWebAppManifest(GeckoSession.this, GeckoSession.fixupWebAppManifest(bundle.toJSONObject()));
                        return;
                    } catch (JSONException e) {
                        Log.e(GeckoSession.LOGTAG, "Failed to convert web app manifest to JSON", e);
                        return;
                    }
                }
                if ("GeckoView:FirstContentfulPaint".equals(str)) {
                    contentDelegate.onFirstContentfulPaint(GeckoSession.this);
                } else if ("GeckoView:PaintStatusReset".equals(str)) {
                    contentDelegate.onPaintStatusReset(GeckoSession.this);
                }
            }
        };
        this.mContentHandler = geckoSessionHandler;
        C23993 c23993 = new C23993("GeckoViewNavigation", this, new String[]{"GeckoView:LocationChange", "GeckoView:OnNewSession"}, new String[]{"GeckoView:OnLoadError", "GeckoView:OnLoadRequest"});
        this.mNavigationHandler = c23993;
        C24004 c24004 = new C24004("GeckoViewProcessHangMonitor", this, new String[]{"GeckoView:HangReport"});
        this.mProcessHangHandler = c24004;
        GeckoSessionHandler<ProgressDelegate> geckoSessionHandler2 = new GeckoSessionHandler<ProgressDelegate>("GeckoViewProgress", this, new String[]{"GeckoView:PageStart", "GeckoView:PageStop", "GeckoView:ProgressChanged", "GeckoView:SecurityChanged", "GeckoView:StateUpdated"}) { // from class: org.mozilla.geckoview.GeckoSession.5
            @Override // org.mozilla.geckoview.GeckoSessionHandler
            public void handleMessage(ProgressDelegate progressDelegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                GeckoBundle bundle;
                Log.d(GeckoSession.LOGTAG, "handleMessage " + str + " uri=" + geckoBundle.getString("uri"));
                if ("GeckoView:PageStart".equals(str)) {
                    progressDelegate.onPageStart(GeckoSession.this, geckoBundle.getString("uri"));
                    return;
                }
                if ("GeckoView:PageStop".equals(str)) {
                    progressDelegate.onPageStop(GeckoSession.this, geckoBundle.getBoolean("success"));
                    return;
                }
                if ("GeckoView:ProgressChanged".equals(str)) {
                    progressDelegate.onProgressChange(GeckoSession.this, geckoBundle.getInt(NotificationCompat.CATEGORY_PROGRESS));
                    return;
                }
                if ("GeckoView:SecurityChanged".equals(str)) {
                    progressDelegate.onSecurityChange(GeckoSession.this, new ProgressDelegate.SecurityInformation(geckoBundle.getBundle(HTTP.IDENTITY_CODING)));
                    return;
                }
                if ("GeckoView:StateUpdated".equals(str) && (bundle = geckoBundle.getBundle("data")) != null && GeckoSession.this.getHistoryDelegate() == null) {
                    GeckoSession.this.mStateCache.updateSessionState(bundle);
                    SessionState sessionState = new SessionState(GeckoSession.this.mStateCache);
                    if (sessionState.isEmpty()) {
                        return;
                    }
                    progressDelegate.onSessionStateChange(GeckoSession.this, sessionState);
                }
            }
        };
        this.mProgressHandler = geckoSessionHandler2;
        GeckoSessionHandler<ScrollDelegate> geckoSessionHandler3 = new GeckoSessionHandler<ScrollDelegate>("GeckoViewScroll", this, new String[]{"GeckoView:ScrollChanged"}) { // from class: org.mozilla.geckoview.GeckoSession.6
            @Override // org.mozilla.geckoview.GeckoSessionHandler
            public void handleMessage(ScrollDelegate scrollDelegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                if ("GeckoView:ScrollChanged".equals(str)) {
                    scrollDelegate.onScrollChanged(GeckoSession.this, geckoBundle.getInt("scrollX"), geckoBundle.getInt("scrollY"));
                }
            }
        };
        this.mScrollHandler = geckoSessionHandler3;
        GeckoSessionHandler<ContentBlocking.Delegate> geckoSessionHandler4 = new GeckoSessionHandler<ContentBlocking.Delegate>("GeckoViewContentBlocking", this, new String[]{"GeckoView:ContentBlockingEvent"}) { // from class: org.mozilla.geckoview.GeckoSession.7
            @Override // org.mozilla.geckoview.GeckoSessionHandler
            public void handleMessage(ContentBlocking.Delegate delegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                if ("GeckoView:ContentBlockingEvent".equals(str)) {
                    ContentBlocking.BlockEvent blockEventFromBundle = ContentBlocking.BlockEvent.fromBundle(geckoBundle);
                    if (blockEventFromBundle.isBlocking()) {
                        delegate.onContentBlocked(GeckoSession.this, blockEventFromBundle);
                    } else {
                        delegate.onContentLoaded(GeckoSession.this, blockEventFromBundle);
                    }
                }
            }
        };
        this.mContentBlockingHandler = geckoSessionHandler4;
        GeckoSessionHandler<PermissionDelegate> geckoSessionHandler5 = new GeckoSessionHandler<PermissionDelegate>("GeckoViewPermission", this, new String[]{"GeckoView:AndroidPermission", "GeckoView:ContentPermission", "GeckoView:MediaPermission"}) { // from class: org.mozilla.geckoview.GeckoSession.8
            @Override // org.mozilla.geckoview.GeckoSessionHandler
            public void handleMessage(PermissionDelegate permissionDelegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                PermissionDelegate.MediaSource[] mediaSourceArr;
                if (permissionDelegate == null) {
                    eventCallback.sendSuccess(false);
                    return;
                }
                if ("GeckoView:AndroidPermission".equals(str)) {
                    permissionDelegate.onAndroidPermissionsRequest(GeckoSession.this, geckoBundle.getStringArray("perms"), new PermissionCallback("android", eventCallback));
                    return;
                }
                PermissionDelegate.MediaSource[] mediaSourceArr2 = null;
                if ("GeckoView:ContentPermission".equals(str)) {
                    GeckoResult<Integer> geckoResultOnContentPermissionRequest = permissionDelegate.onContentPermissionRequest(GeckoSession.this, new PermissionDelegate.ContentPermission(geckoBundle, 0 == true ? 1 : 0));
                    if (geckoResultOnContentPermissionRequest == null) {
                        eventCallback.sendSuccess(3);
                        return;
                    } else {
                        eventCallback.resolveTo(geckoResultOnContentPermissionRequest);
                        return;
                    }
                }
                if ("GeckoView:MediaPermission".equals(str)) {
                    GeckoBundle[] bundleArray = geckoBundle.getBundleArray("video");
                    GeckoBundle[] bundleArray2 = geckoBundle.getBundleArray("audio");
                    if (bundleArray != null) {
                        PermissionDelegate.MediaSource[] mediaSourceArr3 = new PermissionDelegate.MediaSource[bundleArray.length];
                        for (int i = 0; i < bundleArray.length; i++) {
                            mediaSourceArr3[i] = new PermissionDelegate.MediaSource(bundleArray[i]);
                        }
                        mediaSourceArr = mediaSourceArr3;
                    } else {
                        mediaSourceArr = null;
                    }
                    if (bundleArray2 != null) {
                        mediaSourceArr2 = new PermissionDelegate.MediaSource[bundleArray2.length];
                        for (int i2 = 0; i2 < bundleArray2.length; i2++) {
                            mediaSourceArr2[i2] = new PermissionDelegate.MediaSource(bundleArray2[i2]);
                        }
                    }
                    permissionDelegate.onMediaPermissionRequest(GeckoSession.this, geckoBundle.getString("uri"), mediaSourceArr, mediaSourceArr2, new PermissionCallback("media", eventCallback));
                }
            }
        };
        this.mPermissionHandler = geckoSessionHandler5;
        GeckoSessionHandler<SelectionActionDelegate> geckoSessionHandler6 = new GeckoSessionHandler<SelectionActionDelegate>("GeckoViewSelectionAction", this, new String[]{"GeckoView:HideSelectionAction", "GeckoView:ShowSelectionAction"}) { // from class: org.mozilla.geckoview.GeckoSession.9
            @Override // org.mozilla.geckoview.GeckoSessionHandler
            public void handleMessage(SelectionActionDelegate selectionActionDelegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                int i;
                if ("GeckoView:ShowSelectionAction".equals(str)) {
                    selectionActionDelegate.onShowActionRequest(GeckoSession.this, new SelectionActionDelegate.Selection(geckoBundle, new HashSet(Arrays.asList(geckoBundle.getStringArray("actions"))), eventCallback));
                    return;
                }
                if ("GeckoView:HideSelectionAction".equals(str)) {
                    String string = geckoBundle.getString("reason");
                    if ("invisibleselection".equals(string)) {
                        i = 1;
                    } else if ("presscaret".equals(string)) {
                        i = 2;
                    } else if ("scroll".equals(string)) {
                        i = 3;
                    } else {
                        if (!"visibilitychange".equals(string)) {
                            throw new IllegalArgumentException();
                        }
                        i = 0;
                    }
                    selectionActionDelegate.onHideAction(GeckoSession.this, i);
                }
            }
        };
        this.mSelectionActionDelegate = geckoSessionHandler6;
        GeckoSessionHandler<MediaDelegate> geckoSessionHandler7 = new GeckoSessionHandler<MediaDelegate>("GeckoViewMedia", this, new String[]{"GeckoView:MediaRecordingStatusChanged"}) { // from class: org.mozilla.geckoview.GeckoSession.10
            @Override // org.mozilla.geckoview.GeckoSessionHandler
            public void handleMessage(MediaDelegate mediaDelegate, String str, GeckoBundle geckoBundle, EventCallback eventCallback) {
                if ("GeckoView:MediaRecordingStatusChanged".equals(str)) {
                    GeckoBundle[] bundleArray = geckoBundle.getBundleArray("devices");
                    MediaDelegate.RecordingDevice[] recordingDeviceArr = new MediaDelegate.RecordingDevice[bundleArray.length];
                    for (int i = 0; i < bundleArray.length; i++) {
                        recordingDeviceArr[i] = new MediaDelegate.RecordingDevice(bundleArray[i]);
                    }
                    mediaDelegate.onRecordingStatusChanged(GeckoSession.this, recordingDeviceArr);
                }
            }
        };
        this.mMediaHandler = geckoSessionHandler7;
        MediaSession.Handler handler = new MediaSession.Handler(this);
        this.mMediaSessionHandler = handler;
        GeckoSessionHandler<?>[] geckoSessionHandlerArr = {geckoSessionHandler, c23951, geckoSessionHandler7, c23993, geckoSessionHandler5, c24004, geckoSessionHandler2, geckoSessionHandler3, geckoSessionHandler6, geckoSessionHandler4, handler};
        this.mSessionHandlers = geckoSessionHandlerArr;
        C23951 c23952 = null;
        Listener listener = new Listener(this, c23952);
        this.mListener = listener;
        this.mStateCache = new SessionState(c23952);
        this.mSettings = new GeckoSessionSettings(geckoSessionSettings, this);
        listener.registerListeners();
        this.mWebExtensionController = new WebExtension.SessionController(this);
        Autofill.Support support = new Autofill.Support(this);
        this.mAutofillSupport = support;
        support.registerListeners();
        if (BuildConfig.DEBUG && this.handlersCount != geckoSessionHandlerArr.length) {
            throw new AssertionError("Add new handler to handlers list");
        }
    }

    GeckoRuntime getRuntime() {
        Window window = this.mWindow;
        if (window == null) {
            return null;
        }
        return window.runtime;
    }

    synchronized void abandonWindow() {
        if (this.mWindow == null) {
            return;
        }
        onWindowChanged(2, true);
        this.mWindow = null;
        onWindowChanged(2, false);
    }

    boolean equalsId(GeckoSession geckoSession) {
        if (geckoSession == null) {
            return false;
        }
        return this.mId.equals(geckoSession.mId);
    }

    public boolean isOpen() {
        return this.mWindow != null;
    }

    boolean isReady() {
        return this.mNativeQueue.isReady();
    }

    private GeckoBundle createInitData() {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putBundle("settings", this.mSettings.toBundle());
        GeckoBundle geckoBundle2 = new GeckoBundle(this.mSessionHandlers.length);
        for (GeckoSessionHandler<?> geckoSessionHandler : this.mSessionHandlers) {
            geckoBundle2.putBoolean(geckoSessionHandler.getName(), geckoSessionHandler.isEnabled());
        }
        geckoBundle.putBundle("modules", geckoBundle2);
        return geckoBundle;
    }

    public void open(GeckoRuntime geckoRuntime) {
        ThreadUtils.assertOnUiThread();
        if (isOpen()) {
            throw new IllegalStateException("Session is open");
        }
        String chromeUri = this.mSettings.getChromeUri();
        int screenId = this.mSettings.getScreenId();
        boolean usePrivateMode = this.mSettings.getUsePrivateMode();
        this.mWindow = new Window(geckoRuntime, this, this.mNativeQueue);
        this.mWebExtensionController.setRuntime(geckoRuntime);
        onWindowChanged(1, true);
        if (GeckoThread.isStateAtLeast(GeckoThread.State.PROFILE_READY)) {
            Window window = this.mWindow;
            NativeQueue nativeQueue = this.mNativeQueue;
            Compositor compositor = this.mCompositor;
            EventDispatcher eventDispatcher = this.mEventDispatcher;
            SessionAccessibility sessionAccessibility = this.mAccessibility;
            Window.open(window, nativeQueue, compositor, eventDispatcher, sessionAccessibility != null ? sessionAccessibility.nativeProvider : null, createInitData(), this.mId, chromeUri, screenId, usePrivateMode);
        } else {
            GeckoThread.State state = GeckoThread.State.PROFILE_READY;
            Object[] objArr = new Object[18];
            objArr[0] = Window.class;
            objArr[1] = this.mWindow;
            objArr[2] = NativeQueue.class;
            objArr[3] = this.mNativeQueue;
            objArr[4] = Compositor.class;
            objArr[5] = this.mCompositor;
            objArr[6] = EventDispatcher.class;
            objArr[7] = this.mEventDispatcher;
            objArr[8] = SessionAccessibility.NativeProvider.class;
            SessionAccessibility sessionAccessibility2 = this.mAccessibility;
            objArr[9] = sessionAccessibility2 != null ? sessionAccessibility2.nativeProvider : null;
            objArr[10] = GeckoBundle.class;
            objArr[11] = createInitData();
            objArr[12] = String.class;
            objArr[13] = this.mId;
            objArr[14] = String.class;
            objArr[15] = chromeUri;
            objArr[16] = Integer.valueOf(screenId);
            objArr[17] = Boolean.valueOf(usePrivateMode);
            GeckoThread.queueNativeCallUntil(state, (Class<?>) Window.class, AbstractCircuitBreaker.PROPERTY_NAME, objArr);
        }
        onWindowChanged(1, false);
    }

    public void close() {
        ThreadUtils.assertOnUiThread();
        if (!isOpen()) {
            Log.w(LOGTAG, "Attempted to close a GeckoSession that was already closed.");
            return;
        }
        onWindowChanged(0, true);
        onSurfaceDestroyed();
        this.mWindow.close();
        this.mWindow.disposeNative();
        this.mCompositorReady = false;
        this.mWindow = null;
        onWindowChanged(0, false);
    }

    private void onWindowChanged(int i, boolean z) {
        if ((i == 1 || i == 3) && !z) {
            this.mTextInput.onWindowChanged(this.mWindow);
        }
        if ((i == 0 || i == 2) && !z) {
            getAutofillSupport().clear();
        }
    }

    public SessionTextInput getTextInput() {
        return this.mTextInput;
    }

    public SessionAccessibility getAccessibility() {
        ThreadUtils.assertOnUiThread();
        SessionAccessibility sessionAccessibility = this.mAccessibility;
        if (sessionAccessibility != null) {
            return sessionAccessibility;
        }
        this.mAccessibility = new SessionAccessibility(this);
        if (this.mWindow != null) {
            if (GeckoThread.isStateAtLeast(GeckoThread.State.PROFILE_READY)) {
                this.mWindow.attachAccessibility(this.mAccessibility.nativeProvider);
            } else {
                GeckoThread.queueNativeCallUntil(GeckoThread.State.PROFILE_READY, this.mWindow, "attachAccessibility", SessionAccessibility.NativeProvider.class, this.mAccessibility.nativeProvider);
            }
        }
        return this.mAccessibility;
    }

    public static class Loader {
        private GeckoBundle mHeaders;
        private boolean mIsDataUri;
        private GeckoSession mReferrerSession;
        private String mReferrerUri;
        private String mUri;
        private int mLoadFlags = 0;
        private int mHeaderFilter = 1;

        private static String createDataUri(byte[] bArr, String str) {
            Object[] objArr = new Object[2];
            if (str == null) {
                str = "";
            }
            objArr[0] = str;
            objArr[1] = Base64.encodeToString(bArr, 2);
            return String.format("data:%s;base64,%s", objArr);
        }

        private static String createDataUri(String str, String str2) {
            Object[] objArr = new Object[2];
            if (str2 == null) {
                str2 = "";
            }
            objArr[0] = str2;
            objArr[1] = str;
            return String.format("data:%s,%s", objArr);
        }

        public int hashCode() {
            return Arrays.hashCode(new Object[]{this.mUri, this.mReferrerSession, this.mReferrerUri, this.mHeaders, Integer.valueOf(this.mLoadFlags), Boolean.valueOf(this.mIsDataUri), Integer.valueOf(this.mHeaderFilter)});
        }

        private static boolean equals(Object obj, Object obj2) {
            if (Build.VERSION.SDK_INT >= 19) {
                return Objects.equals(obj, obj2);
            }
            return obj == obj2 || (obj != null && obj.equals(obj2));
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof Loader)) {
                return false;
            }
            Loader loader = (Loader) obj;
            return equals(this.mUri, loader.mUri) && equals(this.mReferrerSession, loader.mReferrerSession) && equals(this.mReferrerUri, loader.mReferrerUri) && equals(this.mHeaders, loader.mHeaders) && equals(Integer.valueOf(this.mLoadFlags), Integer.valueOf(loader.mLoadFlags)) && equals(Boolean.valueOf(this.mIsDataUri), Boolean.valueOf(loader.mIsDataUri)) && equals(Integer.valueOf(this.mHeaderFilter), Integer.valueOf(loader.mHeaderFilter));
        }

        public Loader uri(String str) {
            this.mUri = str;
            this.mIsDataUri = false;
            return this;
        }

        public Loader uri(Uri uri) {
            this.mUri = uri.toString();
            this.mIsDataUri = false;
            return this;
        }

        public Loader data(byte[] bArr, String str) {
            this.mUri = createDataUri(bArr, str);
            this.mIsDataUri = true;
            return this;
        }

        public Loader data(String str, String str2) {
            this.mUri = createDataUri(str, str2);
            this.mIsDataUri = true;
            return this;
        }

        public Loader referrer(GeckoSession geckoSession) {
            this.mReferrerSession = geckoSession;
            return this;
        }

        public Loader referrer(Uri uri) {
            this.mReferrerUri = uri != null ? uri.toString() : null;
            return this;
        }

        public Loader referrer(String str) {
            this.mReferrerUri = str;
            return this;
        }

        public Loader additionalHeaders(Map<String, String> map) {
            GeckoBundle geckoBundle = new GeckoBundle(map.size());
            for (Map.Entry<String, String> entry : map.entrySet()) {
                if (entry.getKey() != null) {
                    geckoBundle.putString(entry.getKey(), entry.getValue());
                }
            }
            this.mHeaders = geckoBundle;
            return this;
        }

        public Loader headerFilter(int i) {
            this.mHeaderFilter = i;
            return this;
        }

        public Loader flags(int i) {
            this.mLoadFlags = i;
            return this;
        }
    }

    public void load(final Loader loader) {
        if (loader.mUri != null) {
            if (loader.mReferrerUri != null && loader.mReferrerSession != null) {
                throw new IllegalArgumentException("Cannot specify both a referrer session and a referrer URI.");
            }
            final NavigationDelegate delegate = this.mNavigationHandler.getDelegate();
            final boolean z = !maybeCheckDataUriLength(loader);
            if (delegate != null || !z) {
                final int i = loader.mIsDataUri ? loader.mLoadFlags | 32 : loader.mLoadFlags;
                shouldLoadUri(new NavigationDelegate.LoadRequest(loader.mUri, null, 1, 0, false, true)).getOrAccept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda8
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        this.f$0.m2227lambda$load$1$orgmozillageckoviewGeckoSession(z, delegate, loader, i, (AllowOrDeny) obj);
                    }
                });
                return;
            }
            throw new IllegalArgumentException("data URI is too long");
        }
        throw new IllegalArgumentException("You need to specify at least one between `uri` and `data`.");
    }

    /* JADX INFO: renamed from: lambda$load$1$org-mozilla-geckoview-GeckoSession, reason: not valid java name */
    /* synthetic */ void m2227lambda$load$1$orgmozillageckoviewGeckoSession(boolean z, final NavigationDelegate navigationDelegate, final Loader loader, int i, AllowOrDeny allowOrDeny) {
        if (allowOrDeny == AllowOrDeny.DENY) {
            return;
        }
        if (z) {
            ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m2228lambda$null$0$orgmozillageckoviewGeckoSession(navigationDelegate, loader);
                }
            });
            return;
        }
        GeckoBundle geckoBundle = new GeckoBundle();
        geckoBundle.putString("uri", loader.mUri);
        geckoBundle.putInt("flags", i);
        geckoBundle.putInt("headerFilter", loader.mHeaderFilter);
        if (loader.mReferrerUri != null) {
            geckoBundle.putString("referrerUri", loader.mReferrerUri);
        }
        if (loader.mReferrerSession != null) {
            geckoBundle.putString("referrerSessionId", loader.mReferrerSession.mId);
        }
        if (loader.mHeaders != null) {
            geckoBundle.putBundle("headers", loader.mHeaders);
        }
        this.mEventDispatcher.dispatch("GeckoView:LoadUri", geckoBundle);
    }

    /* JADX INFO: renamed from: lambda$null$0$org-mozilla-geckoview-GeckoSession, reason: not valid java name */
    /* synthetic */ void m2228lambda$null$0$orgmozillageckoviewGeckoSession(NavigationDelegate navigationDelegate, Loader loader) {
        navigationDelegate.onLoadError(this, loader.mUri, new WebRequestError(117, 5, null));
    }

    public void loadUri(String str) {
        load(new Loader().uri(str));
    }

    private GeckoResult<AllowOrDeny> shouldLoadUri(final NavigationDelegate.LoadRequest loadRequest) {
        final NavigationDelegate delegate = this.mNavigationHandler.getDelegate();
        if (delegate == null) {
            return GeckoResult.allow();
        }
        final GeckoResult<AllowOrDeny> geckoResult = new GeckoResult<>();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2230lambda$shouldLoadUri$4$orgmozillageckoviewGeckoSession(delegate, loadRequest, geckoResult);
            }
        });
        return geckoResult;
    }

    /* JADX INFO: renamed from: lambda$shouldLoadUri$4$org-mozilla-geckoview-GeckoSession, reason: not valid java name */
    /* synthetic */ void m2230lambda$shouldLoadUri$4$orgmozillageckoviewGeckoSession(NavigationDelegate navigationDelegate, NavigationDelegate.LoadRequest loadRequest, final GeckoResult geckoResult) {
        GeckoResult<AllowOrDeny> geckoResultOnLoadRequest = navigationDelegate.onLoadRequest(this, loadRequest);
        if (geckoResultOnLoadRequest == null) {
            geckoResult.complete(AllowOrDeny.ALLOW);
        } else {
            geckoResultOnLoadRequest.getOrAccept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda7
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    geckoResult.complete((AllowOrDeny) obj);
                }
            }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda6
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    geckoResult.completeExceptionally((Throwable) obj);
                }
            });
        }
    }

    public void reload() {
        reload(0);
    }

    public void reload(int i) {
        GeckoBundle geckoBundle = new GeckoBundle();
        geckoBundle.putInt("flags", i);
        this.mEventDispatcher.dispatch("GeckoView:Reload", geckoBundle);
    }

    public void stop() {
        this.mEventDispatcher.dispatch("GeckoView:Stop", null);
    }

    public void goBack() {
        this.mEventDispatcher.dispatch("GeckoView:GoBack", null);
    }

    public void goForward() {
        this.mEventDispatcher.dispatch("GeckoView:GoForward", null);
    }

    public void gotoHistoryIndex(int i) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putInt("index", i);
        this.mEventDispatcher.dispatch("GeckoView:GotoHistoryIndex", geckoBundle);
    }

    public WebExtension.SessionController getWebExtensionController() {
        return this.mWebExtensionController;
    }

    public void purgeHistory() {
        this.mEventDispatcher.dispatch("GeckoView:PurgeHistory", null);
    }

    public static class FinderResult {
        public final RectF clientRect;
        public final int current;
        public final int flags;
        public final boolean found;
        public final String linkUri;
        public final String searchString;
        public final int total;
        public final boolean wrapped;

        FinderResult(GeckoBundle geckoBundle) {
            this.found = geckoBundle.getBoolean("found");
            this.wrapped = geckoBundle.getBoolean("wrapped");
            this.current = geckoBundle.getInt("current", 0);
            this.total = geckoBundle.getInt("total", -1);
            this.searchString = geckoBundle.getString("searchString");
            this.flags = SessionFinder.getFlagsFromBundle(geckoBundle.getBundle("flags"));
            this.linkUri = geckoBundle.getString("linkURL");
            GeckoBundle bundle = geckoBundle.getBundle("clientRect");
            if (bundle == null) {
                this.clientRect = null;
            } else {
                this.clientRect = new RectF((float) bundle.getDouble("left"), (float) bundle.getDouble("top"), (float) bundle.getDouble("right"), (float) bundle.getDouble(HtmlTags.ALIGN_BOTTOM));
            }
        }

        protected FinderResult() {
            this.found = false;
            this.wrapped = false;
            this.current = 0;
            this.total = 0;
            this.flags = 0;
            this.searchString = "";
            this.linkUri = "";
            this.clientRect = null;
        }
    }

    public SessionFinder getFinder() {
        if (this.mFinder == null) {
            this.mFinder = new SessionFinder(getEventDispatcher());
        }
        return this.mFinder;
    }

    public void setActive(final boolean z) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putBoolean("active", z);
        this.mEventDispatcher.dispatch("GeckoView:SetActive", geckoBundle);
        if (!z) {
            this.mEventDispatcher.dispatch("GeckoView:FlushSessionState", null);
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2229lambda$setActive$5$orgmozillageckoviewGeckoSession(z);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$setActive$5$org-mozilla-geckoview-GeckoSession, reason: not valid java name */
    /* synthetic */ void m2229lambda$setActive$5$orgmozillageckoviewGeckoSession(boolean z) {
        getAutofillSupport().onActiveChanged(z);
    }

    public void setFocused(boolean z) {
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putBoolean("focused", z);
        this.mEventDispatcher.dispatch("GeckoView:SetFocused", geckoBundle);
    }

    public static class SessionState extends AbstractSequentialList<HistoryDelegate.HistoryItem> implements HistoryDelegate.HistoryList, Parcelable {
        public static final Parcelable.Creator<SessionState> CREATOR = new Parcelable.Creator<SessionState>() { // from class: org.mozilla.geckoview.GeckoSession.SessionState.1
            @Override // android.os.Parcelable.Creator
            public SessionState createFromParcel(Parcel parcel) {
                GeckoBundle geckoBundleFromJSONObject;
                if (parcel.readString() == null) {
                    Log.w(GeckoSession.LOGTAG, "Can't create session state from Parcel");
                }
                C23951 c23951 = null;
                try {
                    geckoBundleFromJSONObject = GeckoBundle.fromJSONObject(new JSONObject(parcel.readString()));
                } catch (JSONException unused) {
                    Log.e(GeckoSession.LOGTAG, "Could not convert parcel to session state.");
                    geckoBundleFromJSONObject = null;
                }
                return new SessionState(geckoBundleFromJSONObject, c23951);
            }

            @Override // android.os.Parcelable.Creator
            public SessionState[] newArray(int i) {
                return new SessionState[i];
            }
        };
        private GeckoBundle mState;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* synthetic */ SessionState(GeckoBundle geckoBundle, C23951 c23951) {
            this(geckoBundle);
        }

        /* synthetic */ SessionState(C23951 c23951) {
            this();
        }

        private class SessionStateItem implements HistoryDelegate.HistoryItem {
            private final GeckoBundle mItem;

            /* synthetic */ SessionStateItem(SessionState sessionState, GeckoBundle geckoBundle, C23951 c23951) {
                this(geckoBundle);
            }

            private SessionStateItem(GeckoBundle geckoBundle) {
                this.mItem = geckoBundle;
            }

            @Override // org.mozilla.geckoview.GeckoSession.HistoryDelegate.HistoryItem
            public String getUri() {
                return this.mItem.getString("url");
            }

            @Override // org.mozilla.geckoview.GeckoSession.HistoryDelegate.HistoryItem
            public String getTitle() {
                return this.mItem.getString("title");
            }
        }

        private class SessionStateIterator implements ListIterator<HistoryDelegate.HistoryItem> {
            private int mIndex;
            private final SessionState mState;

            /* synthetic */ SessionStateIterator(SessionState sessionState, SessionState sessionState2, int i, C23951 c23951) {
                this(sessionState2, i);
            }

            private SessionStateIterator(SessionState sessionState, SessionState sessionState2) {
                this(sessionState2, 0);
            }

            private SessionStateIterator(SessionState sessionState, int i) {
                this.mIndex = i;
                this.mState = sessionState;
            }

            @Override // java.util.ListIterator
            public void add(HistoryDelegate.HistoryItem historyItem) {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public boolean hasNext() {
                if (this.mState.getHistoryEntries() != null) {
                    return this.mIndex < this.mState.getHistoryEntries().length;
                }
                Log.w(GeckoSession.LOGTAG, "No history entries found.");
                return false;
            }

            @Override // java.util.ListIterator
            public boolean hasPrevious() {
                return this.mIndex > 0;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public HistoryDelegate.HistoryItem next() {
                if (hasNext()) {
                    this.mIndex++;
                    return new SessionStateItem(SessionState.this, this.mState.getHistoryEntries()[this.mIndex - 1], null);
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public int nextIndex() {
                return this.mIndex;
            }

            @Override // java.util.ListIterator
            public HistoryDelegate.HistoryItem previous() {
                if (hasPrevious()) {
                    this.mIndex--;
                    return new SessionStateItem(SessionState.this, this.mState.getHistoryEntries()[this.mIndex], null);
                }
                throw new NoSuchElementException();
            }

            @Override // java.util.ListIterator
            public int previousIndex() {
                return this.mIndex - 1;
            }

            @Override // java.util.ListIterator, java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override // java.util.ListIterator
            public void set(HistoryDelegate.HistoryItem historyItem) {
                throw new UnsupportedOperationException();
            }
        }

        private SessionState() {
            this.mState = new GeckoBundle(3);
        }

        private SessionState(GeckoBundle geckoBundle) {
            this.mState = new GeckoBundle(geckoBundle);
        }

        public SessionState(SessionState sessionState) {
            this.mState = new GeckoBundle(sessionState.mState);
        }

        void updateSessionState(GeckoBundle geckoBundle) {
            if (geckoBundle == null) {
                Log.w(GeckoSession.LOGTAG, "Session state update has no data field.");
                return;
            }
            GeckoBundle bundle = geckoBundle.getBundle("historychange");
            GeckoBundle bundle2 = geckoBundle.getBundle("scroll");
            GeckoBundle bundle3 = geckoBundle.getBundle("formdata");
            if (bundle != null) {
                this.mState.putBundle("history", bundle);
            }
            if (bundle2 != null) {
                this.mState.putBundle("scrolldata", bundle2);
            }
            if (bundle3 != null) {
                this.mState.putBundle("formdata", bundle3);
            }
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public int hashCode() {
            return this.mState.hashCode();
        }

        @Override // java.util.AbstractList, java.util.Collection, java.util.List
        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof SessionState)) {
                return false;
            }
            return this.mState.equals(((SessionState) obj).mState);
        }

        public static SessionState fromString(String str) {
            try {
                GeckoBundle geckoBundleFromJSONObject = GeckoBundle.fromJSONObject(new JSONObject(str));
                if (geckoBundleFromJSONObject == null) {
                    return null;
                }
                return new SessionState(geckoBundleFromJSONObject);
            } catch (Exception unused) {
                Log.e(GeckoSession.LOGTAG, "String does not represent valid session state.");
                return null;
            }
        }

        @Override // java.util.AbstractCollection
        public String toString() {
            GeckoBundle geckoBundle = this.mState;
            if (geckoBundle == null) {
                Log.w(GeckoSession.LOGTAG, "Can't convert SessionState with null state to string");
                return null;
            }
            try {
                return geckoBundle.toJSONObject().toString();
            } catch (JSONException unused) {
                Log.e(GeckoSession.LOGTAG, "Could not convert session state to string.");
                return null;
            }
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(toString());
        }

        public void readFromParcel(Parcel parcel) {
            if (parcel.readString() == null) {
                Log.w(GeckoSession.LOGTAG, "Can't reproduce session state from Parcel");
            }
            try {
                this.mState = GeckoBundle.fromJSONObject(new JSONObject(parcel.readString()));
            } catch (JSONException unused) {
                Log.e(GeckoSession.LOGTAG, "Could not convert string to session state.");
                this.mState = null;
            }
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public HistoryDelegate.HistoryItem get(int i) {
            GeckoBundle[] historyEntries = getHistoryEntries();
            if (historyEntries == null || i < 0 || i >= historyEntries.length) {
                throw new NoSuchElementException();
            }
            return new SessionStateItem(this, historyEntries[i], null);
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
        public Iterator<HistoryDelegate.HistoryItem> iterator() {
            return listIterator(0);
        }

        @Override // java.util.AbstractSequentialList, java.util.AbstractList, java.util.List
        public ListIterator<HistoryDelegate.HistoryItem> listIterator(int i) {
            return new SessionStateIterator(this, this, i, null);
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            GeckoBundle[] historyEntries = getHistoryEntries();
            if (historyEntries == null) {
                Log.w(GeckoSession.LOGTAG, "No history entries found.");
                return 0;
            }
            return historyEntries.length;
        }

        @Override // org.mozilla.geckoview.GeckoSession.HistoryDelegate.HistoryList
        public int getCurrentIndex() {
            GeckoBundle history = getHistory();
            if (history == null) {
                throw new IllegalStateException("No history state exists.");
            }
            return history.getInt("index") + history.getInt("fromIdx");
        }

        private GeckoBundle getHistory() {
            GeckoBundle geckoBundle = this.mState;
            if (geckoBundle == null) {
                return null;
            }
            return geckoBundle.getBundle("history");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public GeckoBundle[] getHistoryEntries() {
            GeckoBundle history = getHistory();
            if (history == null) {
                return null;
            }
            return history.getBundleArray("entries");
        }
    }

    public void restoreState(SessionState sessionState) {
        this.mEventDispatcher.dispatch("GeckoView:RestoreState", sessionState.mState);
    }

    GeckoDisplay getDisplay() {
        return this.mDisplay;
    }

    public GeckoDisplay acquireDisplay() {
        ThreadUtils.assertOnUiThread();
        if (this.mDisplay != null) {
            throw new IllegalStateException("Display already acquired");
        }
        GeckoDisplay geckoDisplay = new GeckoDisplay(this);
        this.mDisplay = geckoDisplay;
        return geckoDisplay;
    }

    public void releaseDisplay(GeckoDisplay geckoDisplay) {
        ThreadUtils.assertOnUiThread();
        if (geckoDisplay != this.mDisplay) {
            throw new IllegalArgumentException("Display not attached");
        }
        this.mDisplay = null;
    }

    public GeckoSessionSettings getSettings() {
        return this.mSettings;
    }

    public void exitFullScreen() {
        this.mEventDispatcher.dispatch("GeckoViewContent:ExitFullScreen", null);
    }

    public void setContentDelegate(ContentDelegate contentDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mContentHandler.setDelegate(contentDelegate, this);
        this.mProcessHangHandler.setDelegate(contentDelegate, this);
    }

    public ContentDelegate getContentDelegate() {
        ThreadUtils.assertOnUiThread();
        return this.mContentHandler.getDelegate();
    }

    public void setProgressDelegate(ProgressDelegate progressDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mProgressHandler.setDelegate(progressDelegate, this);
    }

    public ProgressDelegate getProgressDelegate() {
        ThreadUtils.assertOnUiThread();
        return this.mProgressHandler.getDelegate();
    }

    public void setNavigationDelegate(NavigationDelegate navigationDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mNavigationHandler.setDelegate(navigationDelegate, this);
    }

    public NavigationDelegate getNavigationDelegate() {
        ThreadUtils.assertOnUiThread();
        return this.mNavigationHandler.getDelegate();
    }

    public void setScrollDelegate(ScrollDelegate scrollDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mScrollHandler.setDelegate(scrollDelegate, this);
    }

    public ScrollDelegate getScrollDelegate() {
        ThreadUtils.assertOnUiThread();
        return this.mScrollHandler.getDelegate();
    }

    public void setHistoryDelegate(HistoryDelegate historyDelegate) {
        this.mHistoryHandler.setDelegate(historyDelegate, this);
    }

    public HistoryDelegate getHistoryDelegate() {
        return this.mHistoryHandler.getDelegate();
    }

    public void setContentBlockingDelegate(ContentBlocking.Delegate delegate) {
        this.mContentBlockingHandler.setDelegate(delegate, this);
    }

    public ContentBlocking.Delegate getContentBlockingDelegate() {
        return this.mContentBlockingHandler.getDelegate();
    }

    public void setPromptDelegate(PromptDelegate promptDelegate) {
        this.mPromptDelegate = promptDelegate;
    }

    public PromptDelegate getPromptDelegate() {
        return this.mPromptDelegate;
    }

    public void setSelectionActionDelegate(SelectionActionDelegate selectionActionDelegate) {
        ThreadUtils.assertOnUiThread();
        if (getSelectionActionDelegate() != null) {
            getSelectionActionDelegate().onHideAction(this, 0);
        }
        this.mSelectionActionDelegate.setDelegate(selectionActionDelegate, this);
    }

    public void setMediaDelegate(MediaDelegate mediaDelegate) {
        this.mMediaHandler.setDelegate(mediaDelegate, this);
    }

    public MediaDelegate getMediaDelegate() {
        return this.mMediaHandler.getDelegate();
    }

    public void setMediaSessionDelegate(MediaSession.Delegate delegate) {
        this.mMediaSessionHandler.setDelegate(delegate, this);
    }

    public MediaSession.Delegate getMediaSessionDelegate() {
        return this.mMediaSessionHandler.getDelegate();
    }

    public SelectionActionDelegate getSelectionActionDelegate() {
        return this.mSelectionActionDelegate.getDelegate();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:170:0x0310  */
    /* JADX WARN: Code duplicated, block: B:176:0x0333  */
    /* JADX WARN: Code duplicated, block: B:177:0x0337  */
    /* JADX WARN: Code duplicated, block: B:8:0x0038  */
    static void handlePromptEvent(GeckoSession geckoSession, GeckoBundle geckoBundle, final EventCallback eventCallback) {
        byte b;
        byte b2;
        GeckoResult<PromptDelegate.PromptResponse> geckoResultOnLoginSave;
        int i;
        PromptDelegate.ChoicePrompt.Choice[] choiceArr;
        int i2;
        int i3;
        PromptDelegate promptDelegate = geckoSession.getPromptDelegate();
        if (promptDelegate == null) {
            eventCallback.sendSuccess(null);
        }
        String string = geckoBundle.getString("type");
        String string2 = geckoBundle.getString("mode");
        String string3 = geckoBundle.getString("title");
        String string4 = geckoBundle.getString("msg");
        string.hashCode();
        int i4 = 0;
        switch (string.hashCode()) {
            case -1450457634:
                if (!string.equals("Autocomplete:Save:Login")) {
                    b = -1;
                } else {
                    b = 0;
                }
                break;
            case -1377687758:
                if (!string.equals("button")) {
                    b = -1;
                } else {
                    b = 1;
                }
                break;
            case -1361224287:
                if (!string.equals("choice")) {
                    b = -1;
                } else {
                    b = 2;
                }
                break;
            case -934521517:
                if (!string.equals("repost")) {
                    b = -1;
                } else {
                    b = 3;
                }
                break;
            case -914034275:
                if (!string.equals("Autocomplete:Select:Login")) {
                    b = -1;
                } else {
                    b = 4;
                }
                break;
            case 3005864:
                if (!string.equals("auth")) {
                    b = -1;
                } else {
                    b = 5;
                }
                break;
            case 3143036:
                if (!string.equals("file")) {
                    b = -1;
                } else {
                    b2 = 6;
                    b = b2;
                }
                break;
            case 3556653:
                if (!string.equals("text")) {
                    b = -1;
                } else {
                    b2 = 7;
                    b = b2;
                }
                break;
            case 92899676:
                if (!string.equals("alert")) {
                    b = -1;
                } else {
                    b2 = 8;
                    b = b2;
                }
                break;
            case 94842723:
                if (!string.equals("color")) {
                    b = -1;
                } else {
                    b2 = 9;
                    b = b2;
                }
                break;
            case 106852524:
                if (!string.equals("popup")) {
                    b = -1;
                } else {
                    b2 = 10;
                    b = b2;
                }
                break;
            case 109400031:
                if (!string.equals("share")) {
                    b = -1;
                } else {
                    b2 = BidiOrder.f257AN;
                    b = b2;
                }
                break;
            case 127086430:
                if (!string.equals("beforeUnload")) {
                    b = -1;
                } else {
                    b2 = BidiOrder.f260CS;
                    b = b2;
                }
                break;
            case 484550953:
                if (!string.equals("Autocomplete:Save:Address")) {
                    b = -1;
                } else {
                    b2 = BidiOrder.NSM;
                    b = b2;
                }
                break;
            case 549696501:
                if (!string.equals("Autocomplete:Select:CreditCard")) {
                    b = -1;
                } else {
                    b2 = BidiOrder.f259BN;
                    b = b2;
                }
                break;
            case 591323432:
                if (!string.equals("Autocomplete:Select:Address")) {
                    b = -1;
                } else {
                    b2 = BidiOrder.f258B;
                    b = b2;
                }
                break;
            case 1793702779:
                if (!string.equals("datetime")) {
                    b = -1;
                } else {
                    b2 = 16;
                    b = b2;
                }
                break;
            default:
                b = -1;
                break;
        }
        switch (b) {
            case 0:
                int i5 = geckoBundle.getInt("hint");
                GeckoBundle[] bundleArray = geckoBundle.getBundleArray("logins");
                if (bundleArray == null) {
                    geckoResultOnLoginSave = null;
                } else {
                    int length = bundleArray.length;
                    Autocomplete.LoginSaveOption[] loginSaveOptionArr = new Autocomplete.LoginSaveOption[length];
                    while (i4 < length) {
                        loginSaveOptionArr[i4] = new Autocomplete.LoginSaveOption(new Autocomplete.LoginEntry(bundleArray[i4]), i5);
                        i4++;
                    }
                    geckoResultOnLoginSave = promptDelegate.onLoginSave(geckoSession, new PromptDelegate.AutocompleteRequest<>(loginSaveOptionArr));
                }
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 1:
                geckoResultOnLoginSave = promptDelegate.onButtonPrompt(geckoSession, new PromptDelegate.ButtonPrompt(string3, string4));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 2:
                if ("menu".equals(string2)) {
                    i = 1;
                } else if ("single".equals(string2)) {
                    i = 2;
                } else if (!"multiple".equals(string2)) {
                    eventCallback.sendError("Invalid mode");
                } else {
                    i = 3;
                }
                GeckoBundle[] bundleArray2 = geckoBundle.getBundleArray("choices");
                if (bundleArray2 == null || bundleArray2.length == 0) {
                    choiceArr = new PromptDelegate.ChoicePrompt.Choice[0];
                } else {
                    choiceArr = new PromptDelegate.ChoicePrompt.Choice[bundleArray2.length];
                    while (i4 < bundleArray2.length) {
                        choiceArr[i4] = new PromptDelegate.ChoicePrompt.Choice(bundleArray2[i4]);
                        i4++;
                    }
                }
                geckoResultOnLoginSave = promptDelegate.onChoicePrompt(geckoSession, new PromptDelegate.ChoicePrompt(string3, string4, i, choiceArr));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 3:
                geckoResultOnLoginSave = promptDelegate.onRepostConfirmPrompt(geckoSession, new PromptDelegate.RepostConfirmPrompt());
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 4:
                GeckoBundle[] bundleArray3 = geckoBundle.getBundleArray("options");
                if (bundleArray3 == null) {
                    geckoResultOnLoginSave = null;
                } else {
                    int length2 = bundleArray3.length;
                    Autocomplete.LoginSelectOption[] loginSelectOptionArr = new Autocomplete.LoginSelectOption[length2];
                    while (i4 < length2) {
                        loginSelectOptionArr[i4] = Autocomplete.LoginSelectOption.fromBundle(bundleArray3[i4]);
                        i4++;
                    }
                    geckoResultOnLoginSave = promptDelegate.onLoginSelect(geckoSession, new PromptDelegate.AutocompleteRequest<>(loginSelectOptionArr));
                }
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 5:
                geckoResultOnLoginSave = promptDelegate.onAuthPrompt(geckoSession, new PromptDelegate.AuthPrompt(string3, string4, new PromptDelegate.AuthPrompt.AuthOptions(geckoBundle.getBundle("options"))));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 6:
                if ("single".equals(string2)) {
                    i2 = 1;
                } else if (!"multiple".equals(string2)) {
                    eventCallback.sendError("Invalid mode");
                } else {
                    i2 = 2;
                }
                geckoResultOnLoginSave = promptDelegate.onFilePrompt(geckoSession, new PromptDelegate.FilePrompt(string3, i2, geckoBundle.getInt("capture"), geckoBundle.getStringArray("mimeTypes")));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 7:
                geckoResultOnLoginSave = promptDelegate.onTextPrompt(geckoSession, new PromptDelegate.TextPrompt(string3, string4, geckoBundle.getString("value")));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 8:
                geckoResultOnLoginSave = promptDelegate.onAlertPrompt(geckoSession, new PromptDelegate.AlertPrompt(string3, string4));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 9:
                geckoResultOnLoginSave = promptDelegate.onColorPrompt(geckoSession, new PromptDelegate.ColorPrompt(string3, geckoBundle.getString("value")));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 10:
                geckoResultOnLoginSave = promptDelegate.onPopupPrompt(geckoSession, new PromptDelegate.PopupPrompt(geckoBundle.getString("targetUri")));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 11:
                geckoResultOnLoginSave = promptDelegate.onSharePrompt(geckoSession, new PromptDelegate.SharePrompt(string3, geckoBundle.getString("text"), geckoBundle.getString("uri")));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 12:
                geckoResultOnLoginSave = promptDelegate.onBeforeUnloadPrompt(geckoSession, new PromptDelegate.BeforeUnloadPrompt());
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 13:
                int i6 = geckoBundle.getInt("hint");
                GeckoBundle[] bundleArray4 = geckoBundle.getBundleArray("addresses");
                if (bundleArray4 == null) {
                    geckoResultOnLoginSave = null;
                } else {
                    int length3 = bundleArray4.length;
                    Autocomplete.AddressSaveOption[] addressSaveOptionArr = new Autocomplete.AddressSaveOption[length3];
                    while (i4 < length3) {
                        addressSaveOptionArr[i4] = new Autocomplete.AddressSaveOption(new Autocomplete.Address(bundleArray4[i4]), i6);
                        i4++;
                    }
                    geckoResultOnLoginSave = promptDelegate.onAddressSave(geckoSession, new PromptDelegate.AutocompleteRequest<>(addressSaveOptionArr));
                }
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 14:
                GeckoBundle[] bundleArray5 = geckoBundle.getBundleArray("options");
                if (bundleArray5 == null) {
                    geckoResultOnLoginSave = null;
                } else {
                    int length4 = bundleArray5.length;
                    Autocomplete.CreditCardSelectOption[] creditCardSelectOptionArr = new Autocomplete.CreditCardSelectOption[length4];
                    while (i4 < length4) {
                        creditCardSelectOptionArr[i4] = Autocomplete.CreditCardSelectOption.fromBundle(bundleArray5[i4]);
                        i4++;
                    }
                    geckoResultOnLoginSave = promptDelegate.onCreditCardSelect(geckoSession, new PromptDelegate.AutocompleteRequest<>(creditCardSelectOptionArr));
                }
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 15:
                GeckoBundle[] bundleArray6 = geckoBundle.getBundleArray("options");
                if (bundleArray6 == null) {
                    geckoResultOnLoginSave = null;
                } else {
                    int length5 = bundleArray6.length;
                    Autocomplete.AddressSelectOption[] addressSelectOptionArr = new Autocomplete.AddressSelectOption[length5];
                    while (i4 < length5) {
                        addressSelectOptionArr[i4] = Autocomplete.AddressSelectOption.fromBundle(bundleArray6[i4]);
                        i4++;
                    }
                    geckoResultOnLoginSave = promptDelegate.onAddressSelect(geckoSession, new PromptDelegate.AutocompleteRequest<>(addressSelectOptionArr));
                }
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            case 16:
                if ("date".equals(string2)) {
                    i3 = 1;
                } else if ("month".equals(string2)) {
                    i3 = 2;
                } else if ("week".equals(string2)) {
                    i3 = 3;
                } else if ("time".equals(string2)) {
                    i3 = 4;
                } else if (!"datetime-local".equals(string2)) {
                    eventCallback.sendError("Invalid mode");
                } else {
                    i3 = 5;
                }
                geckoResultOnLoginSave = promptDelegate.onDateTimePrompt(geckoSession, new PromptDelegate.DateTimePrompt(string3, i3, geckoBundle.getString("value"), geckoBundle.getString("min"), geckoBundle.getString("max")));
                if (geckoResultOnLoginSave == null) {
                    eventCallback.sendSuccess(null);
                } else {
                    geckoResultOnLoginSave.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda5
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            ((GeckoSession.PromptDelegate.PromptResponse) obj).dispatch(eventCallback);
                        }
                    }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda4
                        @Override // org.mozilla.geckoview.GeckoResult.Consumer
                        public final void accept(Object obj) {
                            eventCallback.sendError("Failed to get prompt response.");
                        }
                    });
                }
                break;
            default:
                eventCallback.sendError("Invalid type");
                break;
        }
    }

    protected void setShouldPinOnScreen(boolean z) {
        this.mShouldPinOnScreen = z;
    }

    boolean shouldPinOnScreen() {
        ThreadUtils.assertOnUiThread();
        return this.mShouldPinOnScreen;
    }

    EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    public interface ProgressDelegate {
        default void onPageStart(GeckoSession geckoSession, String str) {
        }

        default void onPageStop(GeckoSession geckoSession, boolean z) {
        }

        default void onProgressChange(GeckoSession geckoSession, int i) {
        }

        default void onSecurityChange(GeckoSession geckoSession, SecurityInformation securityInformation) {
        }

        default void onSessionStateChange(GeckoSession geckoSession, SessionState sessionState) {
        }

        public static class SecurityInformation {
            public static final int CONTENT_BLOCKED = 1;
            public static final int CONTENT_LOADED = 2;
            public static final int CONTENT_UNKNOWN = 0;
            public static final int SECURITY_MODE_IDENTIFIED = 1;
            public static final int SECURITY_MODE_UNKNOWN = 0;
            public static final int SECURITY_MODE_VERIFIED = 2;
            public final X509Certificate certificate;
            public final String host;
            public final boolean isException;
            public final boolean isSecure;
            public final int mixedModeActive;
            public final int mixedModePassive;
            public final String origin;
            public final int securityMode;

            SecurityInformation(GeckoBundle geckoBundle) {
                GeckoBundle bundle = geckoBundle.getBundle("mode");
                this.mixedModePassive = bundle.getInt("mixed_display");
                this.mixedModeActive = bundle.getInt("mixed_active");
                this.securityMode = bundle.getInt(HTTP.IDENTITY_CODING);
                this.isSecure = geckoBundle.getBoolean("secure");
                this.isException = geckoBundle.getBoolean("securityException");
                this.origin = geckoBundle.getString(TtmlNode.ATTR_TTS_ORIGIN);
                this.host = geckoBundle.getString("host");
                X509Certificate x509Certificate = null;
                try {
                    CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                    String string = geckoBundle.getString("certificate");
                    if (string != null) {
                        x509Certificate = (X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(Base64.decode(string, 2)));
                    }
                } catch (CertificateException e) {
                    Log.e(GeckoSession.LOGTAG, "Failed to decode certificate", e);
                }
                this.certificate = x509Certificate;
            }

            protected SecurityInformation() {
                this.mixedModePassive = 0;
                this.mixedModeActive = 0;
                this.securityMode = 0;
                this.isSecure = false;
                this.isException = false;
                this.origin = "";
                this.host = "";
                this.certificate = null;
            }
        }
    }

    public static class WebResponseInfo {
        public final long contentLength;
        public final String contentType;
        public final String filename;
        public final String uri;

        WebResponseInfo(GeckoBundle geckoBundle) {
            String string = geckoBundle.getString("uri");
            this.uri = string;
            if (string == null) {
                throw new IllegalArgumentException("URI cannot be null");
            }
            this.contentType = geckoBundle.getString("contentType");
            this.contentLength = geckoBundle.getLong("contentLength");
            this.filename = geckoBundle.getString("filename");
        }

        protected WebResponseInfo() {
            this.uri = "";
            this.contentType = "";
            this.contentLength = 0L;
            this.filename = "";
        }
    }

    public interface ContentDelegate {
        default void onCloseRequest(GeckoSession geckoSession) {
        }

        default void onContextMenu(GeckoSession geckoSession, int i, int i2, ContextElement contextElement) {
        }

        default void onCrash(GeckoSession geckoSession) {
        }

        default void onExternalResponse(GeckoSession geckoSession, WebResponse webResponse) {
        }

        default void onFirstComposite(GeckoSession geckoSession) {
        }

        default void onFirstContentfulPaint(GeckoSession geckoSession) {
        }

        default void onFocusRequest(GeckoSession geckoSession) {
        }

        default void onFullScreen(GeckoSession geckoSession, boolean z) {
        }

        default void onKill(GeckoSession geckoSession) {
        }

        default void onMetaViewportFitChange(GeckoSession geckoSession, String str) {
        }

        default void onPaintStatusReset(GeckoSession geckoSession) {
        }

        default void onShowDynamicToolbar(GeckoSession geckoSession) {
        }

        default GeckoResult<SlowScriptResponse> onSlowScript(GeckoSession geckoSession, String str) {
            return null;
        }

        default void onTitleChange(GeckoSession geckoSession, String str) {
        }

        default void onWebAppManifest(GeckoSession geckoSession, JSONObject jSONObject) {
        }

        public static class ContextElement {
            public static final int TYPE_AUDIO = 3;
            public static final int TYPE_IMAGE = 1;
            public static final int TYPE_NONE = 0;
            public static final int TYPE_VIDEO = 2;
            public final String altText;
            public final String baseUri;
            final List<WebExtension.Menu> extensionMenus = null;
            public final String linkUri;
            public final String srcUri;
            public final String title;
            public final int type;

            protected ContextElement(String str, String str2, String str3, String str4, String str5, String str6) {
                this.baseUri = str;
                this.linkUri = str2;
                this.title = str3;
                this.altText = str4;
                this.type = getType(str5);
                this.srcUri = str6;
            }

            private static int getType(String str) {
                if ("HTMLImageElement".equals(str)) {
                    return 1;
                }
                if ("HTMLVideoElement".equals(str)) {
                    return 2;
                }
                return "HTMLAudioElement".equals(str) ? 3 : 0;
            }
        }
    }

    public interface SelectionActionDelegate {
        public static final String ACTION_COLLAPSE_TO_END = "org.mozilla.geckoview.COLLAPSE_TO_END";
        public static final String ACTION_COLLAPSE_TO_START = "org.mozilla.geckoview.COLLAPSE_TO_START";
        public static final String ACTION_COPY = "org.mozilla.geckoview.COPY";
        public static final String ACTION_CUT = "org.mozilla.geckoview.CUT";
        public static final String ACTION_DELETE = "org.mozilla.geckoview.DELETE";
        public static final String ACTION_HIDE = "org.mozilla.geckoview.HIDE";
        public static final String ACTION_PASTE = "org.mozilla.geckoview.PASTE";
        public static final String ACTION_SELECT_ALL = "org.mozilla.geckoview.SELECT_ALL";
        public static final String ACTION_UNSELECT = "org.mozilla.geckoview.UNSELECT";
        public static final int FLAG_IS_COLLAPSED = 1;
        public static final int FLAG_IS_EDITABLE = 2;
        public static final int FLAG_IS_PASSWORD = 4;
        public static final int HIDE_REASON_ACTIVE_SCROLL = 3;
        public static final int HIDE_REASON_ACTIVE_SELECTION = 2;
        public static final int HIDE_REASON_INVISIBLE_SELECTION = 1;
        public static final int HIDE_REASON_NO_SELECTION = 0;

        default void onHideAction(GeckoSession geckoSession, int i) {
        }

        default void onShowActionRequest(GeckoSession geckoSession, Selection selection) {
        }

        public static class Selection {
            public final Collection<String> availableActions;
            public final RectF clientRect;
            public final int flags;
            private final EventCallback mEventCallback;
            private final int mSeqNo;
            public final String text;

            Selection(GeckoBundle geckoBundle, Set<String> set, EventCallback eventCallback) {
                this.flags = (geckoBundle.getBoolean("collapsed") ? 1 : 0) | (geckoBundle.getBoolean("editable") ? 2 : 0) | (geckoBundle.getBoolean(Configure.SharedPreferencesKeys.PASSWORD) ? 4 : 0);
                this.text = geckoBundle.getString("selection");
                GeckoBundle bundle = geckoBundle.getBundle("clientRect");
                if (bundle == null) {
                    this.clientRect = null;
                } else {
                    this.clientRect = new RectF((float) bundle.getDouble("left"), (float) bundle.getDouble("top"), (float) bundle.getDouble("right"), (float) bundle.getDouble(HtmlTags.ALIGN_BOTTOM));
                }
                this.availableActions = set;
                this.mSeqNo = geckoBundle.getInt("seqNo");
                this.mEventCallback = eventCallback;
            }

            protected Selection() {
                this.flags = 0;
                this.text = "";
                this.clientRect = null;
                this.availableActions = new HashSet();
                this.mSeqNo = 0;
                this.mEventCallback = null;
            }

            public boolean isActionAvailable(String str) {
                return this.availableActions.contains(str);
            }

            public void execute(String str) {
                if (!isActionAvailable(str)) {
                    throw new IllegalStateException("Action not available");
                }
                GeckoBundle geckoBundle = new GeckoBundle(2);
                geckoBundle.putString("id", str);
                geckoBundle.putInt("seqNo", this.mSeqNo);
                this.mEventCallback.sendSuccess(geckoBundle);
            }

            public void hide() {
                execute(SelectionActionDelegate.ACTION_HIDE);
            }

            public void cut() {
                execute(SelectionActionDelegate.ACTION_CUT);
            }

            public void copy() {
                execute(SelectionActionDelegate.ACTION_COPY);
            }

            public void delete() {
                execute(SelectionActionDelegate.ACTION_DELETE);
            }

            public void paste() {
                execute(SelectionActionDelegate.ACTION_PASTE);
            }

            public void selectAll() {
                execute(SelectionActionDelegate.ACTION_SELECT_ALL);
            }

            public void unselect() {
                execute(SelectionActionDelegate.ACTION_UNSELECT);
            }

            public void collapseToStart() {
                execute(SelectionActionDelegate.ACTION_COLLAPSE_TO_START);
            }

            public void collapseToEnd() {
                execute(SelectionActionDelegate.ACTION_COLLAPSE_TO_END);
            }
        }
    }

    public interface NavigationDelegate {
        public static final int LOAD_REQUEST_IS_REDIRECT = 8388608;
        public static final int TARGET_WINDOW_CURRENT = 1;
        public static final int TARGET_WINDOW_NEW = 2;
        public static final int TARGET_WINDOW_NONE = 0;

        default void onCanGoBack(GeckoSession geckoSession, boolean z) {
        }

        default void onCanGoForward(GeckoSession geckoSession, boolean z) {
        }

        default GeckoResult<String> onLoadError(GeckoSession geckoSession, String str, WebRequestError webRequestError) {
            return null;
        }

        default GeckoResult<AllowOrDeny> onLoadRequest(GeckoSession geckoSession, LoadRequest loadRequest) {
            return null;
        }

        @DeprecationSchedule(m318id = "location-permissions", version = 92)
        default void onLocationChange(GeckoSession geckoSession, String str) {
        }

        default GeckoResult<GeckoSession> onNewSession(GeckoSession geckoSession, String str) {
            return null;
        }

        default GeckoResult<AllowOrDeny> onSubframeLoadRequest(GeckoSession geckoSession, LoadRequest loadRequest) {
            return null;
        }

        default void onLocationChange(GeckoSession geckoSession, String str, List<PermissionDelegate.ContentPermission> list) {
            geckoSession.getNavigationDelegate().onLocationChange(geckoSession, str);
        }

        public static class LoadRequest {
            public final boolean hasUserGesture;
            public final boolean isDirectNavigation;
            public final boolean isRedirect;
            public final int target;
            public final String triggerUri;
            public final String uri;

            private int convertGeckoTarget(int i) {
                return (i == 0 || i == 1) ? 1 : 2;
            }

            LoadRequest(String str, String str2, int i, int i2, boolean z, boolean z2) {
                this.uri = str;
                this.triggerUri = str2;
                this.target = convertGeckoTarget(i);
                this.isRedirect = (8388608 & i2) != 0;
                this.hasUserGesture = z;
                this.isDirectNavigation = z2;
            }

            protected LoadRequest() {
                this.uri = "";
                this.triggerUri = null;
                this.target = 0;
                this.isRedirect = false;
                this.hasUserGesture = false;
                this.isDirectNavigation = false;
            }

            public String toString() {
                StringBuilder sb = new StringBuilder("LoadRequest { ");
                sb.append("uri: " + this.uri).append(", triggerUri: " + this.triggerUri).append(", target: " + this.target).append(", isRedirect: " + this.isRedirect).append(", hasUserGesture: " + this.hasUserGesture).append(", fromLoadUri: " + this.hasUserGesture).append(" }");
                return sb.toString();
            }
        }
    }

    public interface PromptDelegate {
        default GeckoResult<PromptResponse> onAddressSave(GeckoSession geckoSession, AutocompleteRequest<Autocomplete.AddressSaveOption> autocompleteRequest) {
            return null;
        }

        default GeckoResult<PromptResponse> onAddressSelect(GeckoSession geckoSession, AutocompleteRequest<Autocomplete.AddressSelectOption> autocompleteRequest) {
            return null;
        }

        default GeckoResult<PromptResponse> onAlertPrompt(GeckoSession geckoSession, AlertPrompt alertPrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onAuthPrompt(GeckoSession geckoSession, AuthPrompt authPrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onBeforeUnloadPrompt(GeckoSession geckoSession, BeforeUnloadPrompt beforeUnloadPrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onButtonPrompt(GeckoSession geckoSession, ButtonPrompt buttonPrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onChoicePrompt(GeckoSession geckoSession, ChoicePrompt choicePrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onColorPrompt(GeckoSession geckoSession, ColorPrompt colorPrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onCreditCardSelect(GeckoSession geckoSession, AutocompleteRequest<Autocomplete.CreditCardSelectOption> autocompleteRequest) {
            return null;
        }

        default GeckoResult<PromptResponse> onDateTimePrompt(GeckoSession geckoSession, DateTimePrompt dateTimePrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onFilePrompt(GeckoSession geckoSession, FilePrompt filePrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onLoginSave(GeckoSession geckoSession, AutocompleteRequest<Autocomplete.LoginSaveOption> autocompleteRequest) {
            return null;
        }

        default GeckoResult<PromptResponse> onLoginSelect(GeckoSession geckoSession, AutocompleteRequest<Autocomplete.LoginSelectOption> autocompleteRequest) {
            return null;
        }

        default GeckoResult<PromptResponse> onPopupPrompt(GeckoSession geckoSession, PopupPrompt popupPrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onRepostConfirmPrompt(GeckoSession geckoSession, RepostConfirmPrompt repostConfirmPrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onSharePrompt(GeckoSession geckoSession, SharePrompt sharePrompt) {
            return null;
        }

        default GeckoResult<PromptResponse> onTextPrompt(GeckoSession geckoSession, TextPrompt textPrompt) {
            return null;
        }

        public static class PromptResponse {
            private final BasePrompt mPrompt;

            PromptResponse(BasePrompt basePrompt) {
                this.mPrompt = basePrompt;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public void dispatch(EventCallback eventCallback) {
                BasePrompt basePrompt = this.mPrompt;
                if (basePrompt == null) {
                    throw new RuntimeException("Trying to confirm/dismiss a null prompt.");
                }
                basePrompt.dispatch(eventCallback);
            }
        }

        public static class BasePrompt {
            private boolean mIsCompleted;
            private boolean mIsConfirmed;
            private GeckoBundle mResult;
            public final String title;

            /* synthetic */ BasePrompt(String str, C23951 c23951) {
                this(str);
            }

            private BasePrompt(String str) {
                this.title = str;
                this.mIsConfirmed = false;
                this.mIsCompleted = false;
            }

            protected PromptResponse confirm() {
                if (this.mIsCompleted) {
                    throw new RuntimeException("Cannot confirm/dismiss a Prompt twice.");
                }
                this.mIsCompleted = true;
                this.mIsConfirmed = true;
                return new PromptResponse(this);
            }

            public PromptResponse dismiss() {
                if (this.mIsCompleted) {
                    throw new RuntimeException("Cannot confirm/dismiss a Prompt twice.");
                }
                this.mIsCompleted = true;
                return new PromptResponse(this);
            }

            GeckoBundle ensureResult() {
                if (this.mResult == null) {
                    this.mResult = new GeckoBundle(2);
                }
                return this.mResult;
            }

            public boolean isComplete() {
                return this.mIsCompleted;
            }

            void dispatch(EventCallback eventCallback) {
                if (!this.mIsCompleted) {
                    throw new RuntimeException("Trying to dispatch an incomplete prompt.");
                }
                if (!this.mIsConfirmed) {
                    eventCallback.sendSuccess(null);
                } else {
                    eventCallback.sendSuccess(this.mResult);
                }
            }
        }

        public static class BeforeUnloadPrompt extends BasePrompt {
            protected BeforeUnloadPrompt() {
                super(null, 0 == true ? 1 : 0);
            }

            public PromptResponse confirm(AllowOrDeny allowOrDeny) {
                ensureResult().putBoolean(CommonWebViewActivity.KEY_ALLOW, allowOrDeny != AllowOrDeny.DENY);
                return super.confirm();
            }
        }

        public static class RepostConfirmPrompt extends BasePrompt {
            protected RepostConfirmPrompt() {
                super(null, 0 == true ? 1 : 0);
            }

            public PromptResponse confirm(AllowOrDeny allowOrDeny) {
                ensureResult().putBoolean(CommonWebViewActivity.KEY_ALLOW, allowOrDeny != AllowOrDeny.DENY);
                return super.confirm();
            }
        }

        public static class AlertPrompt extends BasePrompt {
            public final String message;

            protected AlertPrompt(String str, String str2) {
                super(str, null);
                this.message = str2;
            }
        }

        public static class ButtonPrompt extends BasePrompt {
            public final String message;

            public static class Type {
                public static final int NEGATIVE = 2;
                public static final int POSITIVE = 0;

                protected Type() {
                }
            }

            protected ButtonPrompt(String str, String str2) {
                super(str, null);
                this.message = str2;
            }

            public PromptResponse confirm(int i) {
                ensureResult().putInt("button", i);
                return super.confirm();
            }
        }

        public static class TextPrompt extends BasePrompt {
            public final String defaultValue;
            public final String message;

            protected TextPrompt(String str, String str2, String str3) {
                super(str, null);
                this.message = str2;
                this.defaultValue = str3;
            }

            public PromptResponse confirm(String str) {
                ensureResult().putString("text", str);
                return super.confirm();
            }
        }

        public static class AuthPrompt extends BasePrompt {
            public final AuthOptions authOptions;
            public final String message;

            public static class AuthOptions {
                public final int flags;
                public final int level;
                public final String password;
                public final String uri;
                public final String username;

                public static class Flags {
                    public static final int CROSS_ORIGIN_SUB_RESOURCE = 32;
                    public static final int HOST = 1;
                    public static final int ONLY_PASSWORD = 8;
                    public static final int PREVIOUS_FAILED = 16;
                    public static final int PROXY = 2;

                    protected Flags() {
                    }
                }

                public static class Level {
                    public static final int NONE = 0;
                    public static final int PW_ENCRYPTED = 1;
                    public static final int SECURE = 2;

                    protected Level() {
                    }
                }

                AuthOptions(GeckoBundle geckoBundle) {
                    this.flags = geckoBundle.getInt("flags");
                    this.uri = geckoBundle.getString("uri");
                    this.level = geckoBundle.getInt("level");
                    this.username = geckoBundle.getString("username");
                    this.password = geckoBundle.getString(Configure.SharedPreferencesKeys.PASSWORD);
                }

                protected AuthOptions() {
                    this.flags = 0;
                    this.uri = "";
                    this.level = 0;
                    this.username = "";
                    this.password = "";
                }
            }

            protected AuthPrompt(String str, String str2, AuthOptions authOptions) {
                super(str, null);
                this.message = str2;
                this.authOptions = authOptions;
            }

            public PromptResponse confirm(String str) {
                ensureResult().putString(Configure.SharedPreferencesKeys.PASSWORD, str);
                return super.confirm();
            }

            public PromptResponse confirm(String str, String str2) {
                ensureResult().putString("username", str);
                ensureResult().putString(Configure.SharedPreferencesKeys.PASSWORD, str2);
                return super.confirm();
            }
        }

        public static class ChoicePrompt extends BasePrompt {
            public final Choice[] choices;
            public final String message;
            public final int type;

            public static class Choice {
                public final boolean disabled;
                public final String icon;

                /* JADX INFO: renamed from: id */
                public final String f1786id;
                public final Choice[] items;
                public final String label;
                public final boolean selected;
                public final boolean separator;

                Choice(GeckoBundle geckoBundle) {
                    this.disabled = geckoBundle.getBoolean("disabled");
                    this.icon = geckoBundle.getString("icon");
                    this.f1786id = geckoBundle.getString("id");
                    this.label = geckoBundle.getString(AnnotatedPrivateKey.LABEL);
                    this.selected = geckoBundle.getBoolean("selected");
                    this.separator = geckoBundle.getBoolean("separator");
                    GeckoBundle[] bundleArray = geckoBundle.getBundleArray("items");
                    if (bundleArray == null) {
                        this.items = null;
                        return;
                    }
                    this.items = new Choice[bundleArray.length];
                    for (int i = 0; i < bundleArray.length; i++) {
                        this.items[i] = new Choice(bundleArray[i]);
                    }
                }

                protected Choice() {
                    this.disabled = false;
                    this.icon = "";
                    this.f1786id = "";
                    this.label = "";
                    this.selected = false;
                    this.separator = false;
                    this.items = null;
                }
            }

            public static class Type {
                public static final int MENU = 1;
                public static final int MULTIPLE = 3;
                public static final int SINGLE = 2;

                protected Type() {
                }
            }

            protected ChoicePrompt(String str, String str2, int i, Choice[] choiceArr) {
                super(str, null);
                this.message = str2;
                this.type = i;
                this.choices = choiceArr;
            }

            public PromptResponse confirm(String str) {
                return confirm(new String[]{str});
            }

            public PromptResponse confirm(String[] strArr) {
                int i = this.type;
                if ((1 == i || 2 == i) && (strArr == null || strArr.length != 1)) {
                    throw new IllegalArgumentException();
                }
                ensureResult().putStringArray("choices", strArr);
                return super.confirm();
            }

            public PromptResponse confirm(Choice choice) {
                return confirm(choice == null ? null : choice.f1786id);
            }

            public PromptResponse confirm(Choice[] choiceArr) {
                int i = this.type;
                if ((1 == i || 2 == i) && (choiceArr == null || choiceArr.length != 1)) {
                    throw new IllegalArgumentException();
                }
                if (choiceArr == null) {
                    return confirm((String[]) null);
                }
                int length = choiceArr.length;
                String[] strArr = new String[length];
                for (int i2 = 0; i2 < length; i2++) {
                    strArr[i2] = choiceArr[i2] == null ? null : choiceArr[i2].f1786id;
                }
                return confirm(strArr);
            }
        }

        public static class ColorPrompt extends BasePrompt {
            public final String defaultValue;

            protected ColorPrompt(String str, String str2) {
                super(str, null);
                this.defaultValue = str2;
            }

            public PromptResponse confirm(String str) {
                ensureResult().putString("color", str);
                return super.confirm();
            }
        }

        public static class DateTimePrompt extends BasePrompt {
            public final String defaultValue;
            public final String maxValue;
            public final String minValue;
            public final int type;

            public static class Type {
                public static final int DATE = 1;
                public static final int DATETIME_LOCAL = 5;
                public static final int MONTH = 2;
                public static final int TIME = 4;
                public static final int WEEK = 3;

                protected Type() {
                }
            }

            protected DateTimePrompt(String str, int i, String str2, String str3, String str4) {
                super(str, null);
                this.type = i;
                this.defaultValue = str2;
                this.minValue = str3;
                this.maxValue = str4;
            }

            public PromptResponse confirm(String str) {
                ensureResult().putString("datetime", str);
                return super.confirm();
            }
        }

        public static class FilePrompt extends BasePrompt {
            public final int capture;
            public final String[] mimeTypes;
            public final int type;

            public static class Type {
                public static final int MULTIPLE = 2;
                public static final int SINGLE = 1;

                protected Type() {
                }
            }

            public static class Capture {
                public static final int ANY = 1;
                public static final int ENVIRONMENT = 3;
                public static final int NONE = 0;
                public static final int USER = 2;

                protected Capture() {
                }
            }

            protected FilePrompt(String str, int i, int i2, String[] strArr) {
                super(str, null);
                this.type = i;
                this.capture = i2;
                this.mimeTypes = strArr;
            }

            public PromptResponse confirm(Context context, Uri uri) {
                return confirm(context, new Uri[]{uri});
            }

            public PromptResponse confirm(Context context, Uri[] uriArr) {
                if (1 == this.type && (uriArr == null || uriArr.length != 1)) {
                    throw new IllegalArgumentException();
                }
                int length = uriArr != null ? uriArr.length : 0;
                String[] strArr = new String[length];
                for (int i = 0; i < length; i++) {
                    strArr[i] = getFile(context, uriArr[i]);
                    if (strArr[i] == null) {
                        Log.e(GeckoSession.LOGTAG, "Only file URIs are supported: " + uriArr[i]);
                    }
                }
                ensureResult().putStringArray("files", strArr);
                return super.confirm();
            }

            private static String getFile(Context context, Uri uri) {
                if (uri == null) {
                    return null;
                }
                if ("file".equals(uri.getScheme())) {
                    return uri.getPath();
                }
                Cursor cursorQuery = context.getContentResolver().query(uri, new String[]{"_data"}, null, null, null);
                if (cursorQuery == null) {
                    return null;
                }
                try {
                    int columnIndex = cursorQuery.getColumnIndex("_data");
                    if (columnIndex < 0 || !cursorQuery.moveToFirst()) {
                        return null;
                    }
                    do {
                        try {
                            String string = cursorQuery.getString(columnIndex);
                            if (string != null && !string.isEmpty()) {
                                return string;
                            }
                        } catch (Exception unused) {
                        }
                    } while (cursorQuery.moveToNext());
                    return null;
                } finally {
                    cursorQuery.close();
                }
            }
        }

        public static class PopupPrompt extends BasePrompt {
            public final String targetUri;

            protected PopupPrompt(String str) {
                super(null, 0 == true ? 1 : 0);
                this.targetUri = str;
            }

            public PromptResponse confirm(AllowOrDeny allowOrDeny) {
                ensureResult().putBoolean("response", AllowOrDeny.ALLOW == allowOrDeny);
                return super.confirm();
            }
        }

        public static class SharePrompt extends BasePrompt {
            public final String text;
            public final String uri;

            public static class Result {
                public static final int ABORT = 2;
                public static final int FAILURE = 1;
                public static final int SUCCESS = 0;

                protected Result() {
                }
            }

            protected SharePrompt(String str, String str2, String str3) {
                super(str, null);
                this.text = str2;
                this.uri = str3;
            }

            public PromptResponse confirm(int i) {
                ensureResult().putInt("response", i);
                return super.confirm();
            }

            @Override // org.mozilla.geckoview.GeckoSession.PromptDelegate.BasePrompt
            public PromptResponse dismiss() {
                ensureResult().putInt("response", 2);
                return super.dismiss();
            }
        }

        public static class AutocompleteRequest<T extends Autocomplete.Option<?>> extends BasePrompt {
            public final T[] options;

            protected AutocompleteRequest(T[] tArr) {
                super(null, 0 == true ? 1 : 0);
                this.options = tArr;
            }

            public PromptResponse confirm(Autocomplete.Option<?> option) {
                ensureResult().putBundle("selection", option.toBundle());
                return super.confirm();
            }

            @Override // org.mozilla.geckoview.GeckoSession.PromptDelegate.BasePrompt
            public PromptResponse dismiss() {
                return super.dismiss();
            }
        }
    }

    public PanZoomController getPanZoomController() {
        ThreadUtils.assertOnUiThread();
        return this.mPanZoomController;
    }

    public OverscrollEdgeEffect getOverscrollEdgeEffect() {
        ThreadUtils.assertOnUiThread();
        if (this.mOverscroll == null) {
            this.mOverscroll = new OverscrollEdgeEffect(this);
        }
        return this.mOverscroll;
    }

    public CompositorController getCompositorController() {
        ThreadUtils.assertOnUiThread();
        if (this.mController == null) {
            CompositorController compositorController = new CompositorController(this);
            this.mController = compositorController;
            if (this.mCompositorReady) {
                compositorController.onCompositorReady();
            }
        }
        return this.mController;
    }

    public void getClientToSurfaceMatrix(Matrix matrix) {
        ThreadUtils.assertOnUiThread();
        float f = this.mViewportZoom;
        matrix.setScale(f, f);
        int i = this.mClientTop;
        int i2 = this.mTop;
        if (i != i2) {
            matrix.postTranslate(0.0f, i - i2);
        }
    }

    public void getClientToScreenMatrix(Matrix matrix) {
        ThreadUtils.assertOnUiThread();
        getClientToSurfaceMatrix(matrix);
        matrix.postTranslate(this.mLeft, this.mTop);
    }

    public void getPageToScreenMatrix(Matrix matrix) {
        ThreadUtils.assertOnUiThread();
        getPageToSurfaceMatrix(matrix);
        matrix.postTranslate(this.mLeft, this.mTop);
    }

    public void getPageToSurfaceMatrix(Matrix matrix) {
        ThreadUtils.assertOnUiThread();
        getClientToSurfaceMatrix(matrix);
        matrix.postTranslate(-this.mViewportLeft, -this.mViewportTop);
    }

    public void getClientBounds(RectF rectF) {
        ThreadUtils.assertOnUiThread();
        float f = this.mWidth;
        float f2 = this.mViewportZoom;
        rectF.set(0.0f, 0.0f, f / f2, this.mClientHeight / f2);
    }

    public void getSurfaceBounds(Rect rect) {
        ThreadUtils.assertOnUiThread();
        rect.set(0, this.mClientTop - this.mTop, this.mWidth, this.mHeight);
    }

    public interface PermissionDelegate {
        public static final int PERMISSION_AUTOPLAY_AUDIBLE = 5;
        public static final int PERMISSION_AUTOPLAY_INAUDIBLE = 4;
        public static final int PERMISSION_DESKTOP_NOTIFICATION = 1;
        public static final int PERMISSION_GEOLOCATION = 0;
        public static final int PERMISSION_MEDIA_KEY_SYSTEM_ACCESS = 6;
        public static final int PERMISSION_PERSISTENT_STORAGE = 2;
        public static final int PERMISSION_STORAGE_ACCESS = 8;
        public static final int PERMISSION_TRACKING = 7;
        public static final int PERMISSION_XR = 3;

        public interface Callback {
            default void grant() {
            }

            default void reject() {
            }
        }

        public interface MediaCallback {
            default void grant(String str, String str2) {
            }

            default void grant(MediaSource mediaSource, MediaSource mediaSource2) {
            }

            default void reject() {
            }
        }

        public static class ContentPermission {
            public static final int VALUE_ALLOW = 1;
            public static final int VALUE_DENY = 2;
            public static final int VALUE_PROMPT = 3;
            public final String contextId;
            private final String mPrincipal;
            public final int permission;
            public final boolean privateMode;
            public final String thirdPartyOrigin;
            public final String uri;
            public final int value;

            static String convertType(int i, boolean z) {
                switch (i) {
                    case 0:
                        return "geolocation";
                    case 1:
                        return "desktop-notification";
                    case 2:
                        return "persistent-storage";
                    case 3:
                        return "xr";
                    case 4:
                        return "autoplay-media-inaudible";
                    case 5:
                        return "autoplay-media-audible";
                    case 6:
                        return "media-key-system-access";
                    case 7:
                        return z ? "trackingprotection-pb" : "trackingprotection";
                    case 8:
                        return "storage-access";
                    default:
                        return "";
                }
            }

            /* synthetic */ ContentPermission(GeckoBundle geckoBundle, C23951 c23951) {
                this(geckoBundle);
            }

            protected ContentPermission() {
                this.uri = "";
                this.thirdPartyOrigin = null;
                this.privateMode = false;
                this.permission = 0;
                this.value = 1;
                this.mPrincipal = "";
                this.contextId = null;
            }

            private ContentPermission(GeckoBundle geckoBundle) {
                this.uri = geckoBundle.getString("uri");
                this.mPrincipal = geckoBundle.getString("principal");
                this.privateMode = geckoBundle.getBoolean("privateMode");
                String string = geckoBundle.getString("perm");
                this.permission = convertType(string);
                if (string.startsWith("3rdPartyStorage^")) {
                    this.thirdPartyOrigin = string.substring(16);
                } else {
                    this.thirdPartyOrigin = geckoBundle.getString("thirdPartyOrigin");
                }
                this.value = geckoBundle.getInt("value");
                this.contextId = StorageController.retrieveUnsafeSessionContextId(geckoBundle.getString("contextId"));
            }

            public static ContentPermission fromJson(JSONObject jSONObject) {
                try {
                    return new ContentPermission(GeckoBundle.fromJSONObject(jSONObject));
                } catch (JSONException e) {
                    Log.w(GeckoSession.LOGTAG, "Failed to create ContentPermission; invalid JSONObject.", e);
                    return null;
                }
            }

            public JSONObject toJson() throws JSONException {
                return toGeckoBundle().toJSONObject();
            }

            private static int convertType(String str) {
                if ("geolocation".equals(str)) {
                    return 0;
                }
                if ("desktop-notification".equals(str)) {
                    return 1;
                }
                if ("persistent-storage".equals(str)) {
                    return 2;
                }
                if ("xr".equals(str)) {
                    return 3;
                }
                if ("autoplay-media-inaudible".equals(str)) {
                    return 4;
                }
                if ("autoplay-media-audible".equals(str)) {
                    return 5;
                }
                if ("media-key-system-access".equals(str)) {
                    return 6;
                }
                if ("trackingprotection".equals(str) || "trackingprotection-pb".equals(str)) {
                    return 7;
                }
                return ("storage-access".equals(str) || str.startsWith("3rdPartyStorage^")) ? 8 : -1;
            }

            /* JADX INFO: Access modifiers changed from: package-private */
            public static ArrayList<ContentPermission> fromBundleArray(GeckoBundle[] geckoBundleArr) {
                int i;
                ArrayList<ContentPermission> arrayList = new ArrayList<>();
                if (geckoBundleArr == null) {
                    return arrayList;
                }
                for (GeckoBundle geckoBundle : geckoBundleArr) {
                    ContentPermission contentPermission = new ContentPermission(geckoBundle);
                    if (contentPermission.permission != -1 && (i = contentPermission.value) >= 1 && i <= 3) {
                        arrayList.add(contentPermission);
                    }
                }
                return arrayList;
            }

            GeckoBundle toGeckoBundle() {
                GeckoBundle geckoBundle = new GeckoBundle(7);
                geckoBundle.putString("uri", this.uri);
                geckoBundle.putString("thirdPartyOrigin", this.thirdPartyOrigin);
                geckoBundle.putString("principal", this.mPrincipal);
                geckoBundle.putBoolean("privateMode", this.privateMode);
                geckoBundle.putString("perm", convertType(this.permission, this.privateMode));
                geckoBundle.putInt("value", this.value);
                geckoBundle.putString("contextId", this.contextId);
                return geckoBundle;
            }
        }

        default void onAndroidPermissionsRequest(GeckoSession geckoSession, String[] strArr, Callback callback) {
            callback.reject();
        }

        default GeckoResult<Integer> onContentPermissionRequest(GeckoSession geckoSession, ContentPermission contentPermission) {
            return GeckoResult.fromValue(3);
        }

        public static class MediaSource {
            public static final int SOURCE_AUDIOCAPTURE = 3;
            public static final int SOURCE_CAMERA = 0;
            public static final int SOURCE_MICROPHONE = 2;
            public static final int SOURCE_OTHER = 4;
            public static final int SOURCE_SCREEN = 1;
            public static final int TYPE_AUDIO = 1;
            public static final int TYPE_VIDEO = 0;

            /* JADX INFO: renamed from: id */
            public final String f1785id;
            public final String name;
            public final String rawId;
            public final int source;
            public final int type;

            private static int getSourceFromString(String str) {
                if ("camera".equals(str)) {
                    return 0;
                }
                if ("screen".equals(str) || "window".equals(str) || "browser".equals(str)) {
                    return 1;
                }
                if ("microphone".equals(str)) {
                    return 2;
                }
                if ("audioCapture".equals(str)) {
                    return 3;
                }
                if ("other".equals(str) || "application".equals(str)) {
                    return 4;
                }
                throw new IllegalArgumentException("String: " + str + " is not a valid media source string");
            }

            private static int getTypeFromString(String str) {
                if ("videoinput".equals(str)) {
                    return 0;
                }
                if ("audioinput".equals(str)) {
                    return 1;
                }
                throw new IllegalArgumentException("String: " + str + " is not a valid media type string");
            }

            MediaSource(GeckoBundle geckoBundle) {
                this.f1785id = geckoBundle.getString("id");
                this.rawId = geckoBundle.getString("rawId");
                this.name = geckoBundle.getString("name");
                this.source = getSourceFromString(geckoBundle.getString("mediaSource"));
                this.type = getTypeFromString(geckoBundle.getString("type"));
            }

            protected MediaSource() {
                this.f1785id = null;
                this.rawId = null;
                this.name = null;
                this.source = 0;
                this.type = 0;
            }
        }

        default void onMediaPermissionRequest(GeckoSession geckoSession, String str, MediaSource[] mediaSourceArr, MediaSource[] mediaSourceArr2, MediaCallback mediaCallback) {
            mediaCallback.reject();
        }
    }

    void onSurfaceChanged(Surface surface, int i, int i2, int i3, int i4) {
        ThreadUtils.assertOnUiThread();
        this.mOffsetX = i;
        this.mOffsetY = i2;
        this.mWidth = i3;
        this.mHeight = i4;
        if (this.mCompositorReady) {
            this.mCompositor.syncResumeResizeCompositor(i, i2, i3, i4, surface);
            onWindowBoundsChanged();
        } else {
            this.mSurface = surface;
            onWindowBoundsChanged();
        }
    }

    void onSurfaceDestroyed() {
        ThreadUtils.assertOnUiThread();
        if (this.mCompositorReady) {
            this.mCompositor.syncPauseCompositor();
        } else {
            this.mSurface = null;
        }
    }

    void onScreenOriginChanged(int i, int i2) {
        ThreadUtils.assertOnUiThread();
        if (this.mLeft == i && this.mTop == i2) {
            return;
        }
        this.mLeft = i;
        this.mTop = i2;
        onWindowBoundsChanged();
    }

    void setDynamicToolbarMaxHeight(int i) {
        if (this.mDynamicToolbarMaxHeight == i) {
            return;
        }
        int i2 = this.mHeight;
        if (i2 != 0 && i != 0 && i2 < i) {
            Log.w(LOGTAG, new AssertionError("The maximum height of the dynamic toolbar (" + i + ") should be smaller than GeckoView height (" + this.mHeight + LatexConstant.Parenthesis_Right));
        }
        this.mDynamicToolbarMaxHeight = i;
        if (this.mAttachedCompositor) {
            this.mCompositor.setDynamicToolbarMaxHeight(i);
        }
    }

    void setFixedBottomOffset(int i) {
        if (this.mFixedBottomOffset == i) {
            return;
        }
        this.mFixedBottomOffset = i;
        if (this.mCompositorReady) {
            this.mCompositor.setFixedBottomOffset(i);
        }
    }

    void onCompositorAttached() {
        this.mAttachedCompositor = true;
        this.mCompositor.attachNPZC(this.mPanZoomController.mNative);
        Surface surface = this.mSurface;
        if (surface != null) {
            onSurfaceChanged(surface, this.mOffsetX, this.mOffsetY, this.mWidth, this.mHeight);
        }
        this.mCompositor.sendToolbarAnimatorMessage(3);
        this.mCompositor.setDynamicToolbarMaxHeight(this.mDynamicToolbarMaxHeight);
    }

    void onCompositorDetached() {
        CompositorController compositorController = this.mController;
        if (compositorController != null) {
            compositorController.onCompositorDetached();
        }
        this.mAttachedCompositor = false;
        this.mCompositorReady = false;
    }

    void handleCompositorMessage(int i) {
        if (i == 0) {
            CompositorController compositorController = this.mController;
            if (compositorController != null) {
                compositorController.onFirstPaint();
            }
            ContentDelegate delegate = this.mContentHandler.getDelegate();
            if (delegate != null) {
                delegate.onFirstComposite(this);
                return;
            }
            return;
        }
        if (i == 1) {
            CompositorController compositorController2 = this.mController;
            if (compositorController2 != null) {
                compositorController2.notifyDrawCallbacks();
                return;
            }
            return;
        }
        if (i == 2) {
            if (isCompositorReady()) {
                return;
            }
            ThreadUtils.postToUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoSession$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.onCompositorReady();
                }
            });
            return;
        }
        Log.w(LOGTAG, "Unexpected message: " + i);
    }

    boolean isCompositorReady() {
        return this.mCompositorReady;
    }

    void onCompositorReady() {
        if (this.mAttachedCompositor) {
            this.mCompositorReady = true;
            CompositorController compositorController = this.mController;
            if (compositorController != null) {
                compositorController.onCompositorReady();
            }
            Surface surface = this.mSurface;
            if (surface != null) {
                onSurfaceChanged(surface, this.mOffsetX, this.mOffsetY, this.mWidth, this.mHeight);
                this.mSurface = null;
            }
            int i = this.mFixedBottomOffset;
            if (i != 0) {
                this.mCompositor.setFixedBottomOffset(i);
            }
        }
    }

    void updateOverscrollVelocity(float f, float f2) {
        OverscrollEdgeEffect overscrollEdgeEffect = this.mOverscroll;
        if (overscrollEdgeEffect == null) {
            return;
        }
        overscrollEdgeEffect.setVelocity(f * 1000.0f, 0);
        this.mOverscroll.setVelocity(f2 * 1000.0f, 1);
    }

    void updateOverscrollOffset(float f, float f2) {
        OverscrollEdgeEffect overscrollEdgeEffect = this.mOverscroll;
        if (overscrollEdgeEffect == null) {
            return;
        }
        overscrollEdgeEffect.setDistance(f, 0);
        this.mOverscroll.setDistance(f2, 1);
    }

    void onMetricsChanged(float f, float f2, float f3) {
        this.mViewportLeft = f;
        this.mViewportTop = f2;
        this.mViewportZoom = f3;
    }

    void onWindowBoundsChanged() {
        int i;
        int i2 = this.mHeight;
        if (i2 != 0 && (i = this.mDynamicToolbarMaxHeight) != 0 && i2 < i) {
            Log.w(LOGTAG, new AssertionError("The maximum height of the dynamic toolbar (" + this.mDynamicToolbarMaxHeight + ") should be smaller than GeckoView height (" + this.mHeight + LatexConstant.Parenthesis_Right));
        }
        this.mClientTop = this.mTop + 0;
        int iMax = Math.max(this.mHeight - 0, 0);
        this.mClientHeight = iMax;
        if (this.mAttachedCompositor) {
            this.mCompositor.onBoundsChanged(this.mLeft, this.mClientTop, this.mWidth, iMax);
        }
        OverscrollEdgeEffect overscrollEdgeEffect = this.mOverscroll;
        if (overscrollEdgeEffect != null) {
            overscrollEdgeEffect.setSize(this.mWidth, this.mClientHeight);
        }
    }

    void onSafeAreaInsetsChanged(int i, int i2, int i3, int i4) {
        ThreadUtils.assertOnUiThread();
        if (this.mAttachedCompositor) {
            this.mCompositor.onSafeAreaInsetsChanged(i, i2, i3, i4);
        }
    }

    public interface MediaDelegate {
        default void onRecordingStatusChanged(GeckoSession geckoSession, RecordingDevice[] recordingDeviceArr) {
        }

        public static class RecordingDevice {
            public final long status;
            public final long type;

            public static class Status {
                public static final long INACTIVE = 1;
                public static final long RECORDING = 0;

                protected Status() {
                }
            }

            public static class Type {
                public static final long CAMERA = 0;
                public static final long MICROPHONE = 1;

                protected Type() {
                }
            }

            private static long getTypeFromString(String str) {
                if ("microphone".equals(str)) {
                    return 1L;
                }
                if ("camera".equals(str)) {
                    return 0L;
                }
                throw new IllegalArgumentException("String: " + str + " is not a valid recording device string");
            }

            private static long getStatusFromString(String str) {
                return "recording".equals(str) ? 0L : 1L;
            }

            RecordingDevice(GeckoBundle geckoBundle) {
                this.status = getStatusFromString(geckoBundle.getString("status"));
                this.type = getTypeFromString(geckoBundle.getString("type"));
            }

            protected RecordingDevice() {
                this.status = 1L;
                this.type = 0L;
            }
        }
    }

    public interface HistoryDelegate {
        public static final int VISIT_REDIRECT_PERMANENT = 4;
        public static final int VISIT_REDIRECT_SOURCE = 8;
        public static final int VISIT_REDIRECT_SOURCE_PERMANENT = 16;
        public static final int VISIT_REDIRECT_TEMPORARY = 2;
        public static final int VISIT_TOP_LEVEL = 1;
        public static final int VISIT_UNRECOVERABLE_ERROR = 32;

        default GeckoResult<boolean[]> getVisited(GeckoSession geckoSession, String[] strArr) {
            return null;
        }

        default void onHistoryStateChange(GeckoSession geckoSession, HistoryList historyList) {
        }

        default GeckoResult<Boolean> onVisited(GeckoSession geckoSession, String str, String str2, int i) {
            return null;
        }

        public interface HistoryItem {
            default String getUri() {
                throw new UnsupportedOperationException("HistoryItem.getUri() called on invalid object.");
            }

            default String getTitle() {
                throw new UnsupportedOperationException("HistoryItem.getString() called on invalid object.");
            }
        }

        public interface HistoryList extends List<HistoryItem> {
            default int getCurrentIndex() {
                throw new UnsupportedOperationException("HistoryList.getCurrentIndex() called on invalid object.");
            }
        }
    }

    private Autofill.Support getAutofillSupport() {
        return this.mAutofillSupport;
    }

    public void setAutofillDelegate(Autofill.Delegate delegate) {
        getAutofillSupport().setDelegate(delegate);
    }

    public Autofill.Delegate getAutofillDelegate() {
        return getAutofillSupport().getDelegate();
    }

    public void autofill(SparseArray<CharSequence> sparseArray) {
        getAutofillSupport().autofill(sparseArray);
    }

    public Autofill.Session getAutofillSession() {
        return getAutofillSupport().getAutofillSession();
    }

    private static String rgbaToArgb(String str) {
        if (str.length() != 9 || !str.startsWith("#")) {
            throw new IllegalArgumentException("Invalid color format");
        }
        return "#" + str.substring(7) + str.substring(1, 7);
    }

    private static void fixupManifestColor(JSONObject jSONObject, String str) throws JSONException {
        if (jSONObject.isNull(str)) {
            return;
        }
        jSONObject.put(str, rgbaToArgb(jSONObject.getString(str)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject fixupWebAppManifest(JSONObject jSONObject) {
        try {
            fixupManifestColor(jSONObject, "theme_color");
            fixupManifestColor(jSONObject, "background_color");
        } catch (JSONException e) {
            Log.w(LOGTAG, "Failed to fixup web app manifest", e);
        }
        return jSONObject;
    }

    private static boolean maybeCheckDataUriLength(Loader loader) {
        return !loader.mIsDataUri || loader.mUri.length() <= 2097152;
    }
}
