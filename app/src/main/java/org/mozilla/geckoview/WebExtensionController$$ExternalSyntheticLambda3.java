package org.mozilla.geckoview;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class WebExtensionController$$ExternalSyntheticLambda3 implements GeckoResult.OnValueMapper {
    public final /* synthetic */ WebExtensionController f$0;

    public /* synthetic */ WebExtensionController$$ExternalSyntheticLambda3(WebExtensionController webExtensionController) {
        this.f$0 = webExtensionController;
    }

    @Override // org.mozilla.geckoview.GeckoResult.OnValueMapper
    public final Object onValue(Object obj) {
        return this.f$0.registerWebExtension((WebExtension) obj);
    }
}
