package org.mozilla.geckoview;

import android.util.Log;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.GeckoThread;
import org.mozilla.gecko.util.BundleEventListener;
import org.mozilla.gecko.util.EventCallback;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public class WebPushController {
    private static final String LOGTAG = "WebPushController";
    private WebPushDelegate mDelegate;
    private BundleEventListener mEventListener = new EventListener();

    WebPushController() {
        EventDispatcher.getInstance().registerUiThreadListener(this.mEventListener, "GeckoView:PushSubscribe", "GeckoView:PushUnsubscribe", "GeckoView:PushGetSubscription");
    }

    public void setDelegate(WebPushDelegate webPushDelegate) {
        ThreadUtils.assertOnUiThread();
        this.mDelegate = webPushDelegate;
    }

    public void onPushEvent(String str) {
        ThreadUtils.assertOnUiThread();
        onPushEvent(str, null);
    }

    public void onPushEvent(final String str, final byte[] bArr) {
        ThreadUtils.assertOnUiThread();
        GeckoThread.waitForState(GeckoThread.State.JNI_READY).accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebPushController$$ExternalSyntheticLambda0
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                WebPushController.lambda$onPushEvent$0(str, bArr, (Void) obj);
            }
        }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebPushController$$ExternalSyntheticLambda1
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                Log.e(WebPushController.LOGTAG, "Unable to deliver Web Push message", (Throwable) obj);
            }
        });
    }

    static /* synthetic */ void lambda$onPushEvent$0(String str, byte[] bArr, Void r3) {
        GeckoBundle geckoBundle = new GeckoBundle(2);
        geckoBundle.putString("scope", str);
        geckoBundle.putString("data", Base64Utils.encode(bArr));
        EventDispatcher.getInstance().dispatch("GeckoView:PushEvent", geckoBundle);
    }

    public void onSubscriptionChanged(String str) {
        ThreadUtils.assertOnUiThread();
        GeckoBundle geckoBundle = new GeckoBundle(1);
        geckoBundle.putString("scope", str);
        EventDispatcher.getInstance().dispatch("GeckoView:PushSubscriptionChanged", geckoBundle);
    }

    /* JADX INFO: Access modifiers changed from: private */
    class EventListener implements BundleEventListener {
        static /* synthetic */ Object lambda$handleMessage$2(Void r0) throws Throwable {
            return null;
        }

        private EventListener() {
        }

        @Override // org.mozilla.gecko.util.BundleEventListener
        public void handleMessage(String str, GeckoBundle geckoBundle, final EventCallback eventCallback) {
            if (WebPushController.this.mDelegate == null) {
                eventCallback.sendError("Not allowed");
            }
            str.hashCode();
            switch (str) {
                case "GeckoView:PushUnsubscribe":
                    GeckoResult<Void> geckoResultOnUnsubscribe = WebPushController.this.mDelegate.onUnsubscribe(geckoBundle.getString("scope"));
                    if (geckoResultOnUnsubscribe == null) {
                        eventCallback.sendSuccess(null);
                        break;
                    } else {
                        eventCallback.resolveTo(geckoResultOnUnsubscribe.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebPushController$EventListener$$ExternalSyntheticLambda2
                            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                            public final Object onValue(Object obj) {
                                return WebPushController.EventListener.lambda$handleMessage$2((Void) obj);
                            }
                        }));
                        break;
                    }
                    break;
                case "GeckoView:PushSubscribe":
                    GeckoResult<WebPushSubscription> geckoResultOnSubscribe = WebPushController.this.mDelegate.onSubscribe(geckoBundle.getString("scope"), geckoBundle.containsKey("appServerKey") ? Base64Utils.decode(geckoBundle.getString("appServerKey")) : null);
                    if (geckoResultOnSubscribe == null) {
                        eventCallback.sendSuccess(null);
                        break;
                    } else {
                        geckoResultOnSubscribe.accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebPushController$EventListener$$ExternalSyntheticLambda1
                            @Override // org.mozilla.geckoview.GeckoResult.Consumer
                            public final void accept(Object obj) {
                                WebPushSubscription webPushSubscription = (WebPushSubscription) obj;
                                eventCallback.sendSuccess(webPushSubscription != null ? webPushSubscription.toBundle() : null);
                            }
                        }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebPushController$EventListener$$ExternalSyntheticLambda0
                            @Override // org.mozilla.geckoview.GeckoResult.Consumer
                            public final void accept(Object obj) {
                                eventCallback.sendSuccess(null);
                            }
                        });
                        break;
                    }
                    break;
                case "GeckoView:PushGetSubscription":
                    GeckoResult<WebPushSubscription> geckoResultOnGetSubscription = WebPushController.this.mDelegate.onGetSubscription(geckoBundle.getString("scope"));
                    if (geckoResultOnGetSubscription == null) {
                        eventCallback.sendSuccess(null);
                        break;
                    } else {
                        eventCallback.resolveTo(geckoResultOnGetSubscription.map(new GeckoResult.OnValueMapper() { // from class: org.mozilla.geckoview.WebPushController$EventListener$$ExternalSyntheticLambda3
                            @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
                            public final Object onValue(Object obj) {
                                return WebPushController.EventListener.lambda$handleMessage$3((WebPushSubscription) obj);
                            }
                        }));
                        break;
                    }
                    break;
            }
        }

        static /* synthetic */ GeckoBundle lambda$handleMessage$3(WebPushSubscription webPushSubscription) throws Throwable {
            if (webPushSubscription != null) {
                return webPushSubscription.toBundle();
            }
            return null;
        }
    }
}
