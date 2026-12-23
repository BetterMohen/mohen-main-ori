package org.mozilla.geckoview;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class WebExtensionController$$ExternalSyntheticLambda11 implements GeckoResult.OnExceptionMapper {
    public static final /* synthetic */ WebExtensionController$$ExternalSyntheticLambda11 INSTANCE = new WebExtensionController$$ExternalSyntheticLambda11();

    private /* synthetic */ WebExtensionController$$ExternalSyntheticLambda11() {
    }

    @Override // org.mozilla.geckoview.GeckoResult.OnExceptionMapper
    public final Throwable onException(Throwable th) {
        return WebExtension.InstallException.fromQueryException(th);
    }
}
