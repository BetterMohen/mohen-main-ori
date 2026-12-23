package org.mozilla.geckoview;

import android.app.PendingIntent;
import android.content.Intent;
import android.net.Uri;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.fido.Fido;
import com.google.android.gms.fido.common.Transport;
import com.google.android.gms.fido.fido2.api.common.Algorithm;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.AttestationConveyancePreference;
import com.google.android.gms.fido.fido2.api.common.AuthenticationExtensions;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAssertionResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorAttestationResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorErrorResponse;
import com.google.android.gms.fido.fido2.api.common.AuthenticatorSelectionCriteria;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.BrowserPublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.EC2Algorithm;
import com.google.android.gms.fido.fido2.api.common.FidoAppIdExtension;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialCreationOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialDescriptor;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialParameters;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRequestOptions;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialRpEntity;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialType;
import com.google.android.gms.fido.fido2.api.common.PublicKeyCredentialUserEntity;
import com.google.android.gms.fido.fido2.api.common.RSAAlgorithm;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.thirdparty.com.google.android.exoplayer2.text.ttml.TtmlNode;

/* JADX INFO: loaded from: classes3.dex */
class WebAuthnTokenManager {
    private static final byte AUTHENTICATOR_TRANSPORT_BLE = 4;
    private static final byte AUTHENTICATOR_TRANSPORT_NFC = 2;
    private static final byte AUTHENTICATOR_TRANSPORT_USB = 1;
    private static final String LOGTAG = "WebAuthnTokenManager";
    private static final Algorithm[] SUPPORTED_ALGORITHMS = {EC2Algorithm.ES256, EC2Algorithm.ES384, EC2Algorithm.ES512, EC2Algorithm.ED256, EC2Algorithm.ED512, RSAAlgorithm.PS256, RSAAlgorithm.PS384, RSAAlgorithm.PS512, RSAAlgorithm.RS256, RSAAlgorithm.RS384, RSAAlgorithm.RS512};

    public enum AttestationPreference {
        NONE,
        INDIRECT,
        DIRECT
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void webAuthnGetAssertionFinish(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5);

    /* JADX INFO: Access modifiers changed from: package-private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void webAuthnGetAssertionReturnError(String str);

    /* JADX INFO: Access modifiers changed from: package-private */
    @WrapForJNI(dispatchTo = "gecko")
    public static native void webAuthnMakeCredentialFinish(byte[] bArr, byte[] bArr2, byte[] bArr3);

    @WrapForJNI(dispatchTo = "gecko")
    static native void webAuthnMakeCredentialReturnError(String str);

    WebAuthnTokenManager() {
    }

    private static List<Transport> getTransportsForByte(byte b) {
        ArrayList arrayList = new ArrayList();
        if ((b & 1) == 1) {
            arrayList.add(Transport.USB);
        }
        if ((b & 2) == 2) {
            arrayList.add(Transport.NFC);
        }
        if ((b & 4) == 4) {
            arrayList.add(Transport.BLUETOOTH_LOW_ENERGY);
        }
        return arrayList;
    }

    public static class WebAuthnPublicCredential {

        /* JADX INFO: renamed from: id */
        public final byte[] f1789id;
        public final byte transports;

        public WebAuthnPublicCredential(byte[] bArr, byte b) {
            this.f1789id = bArr;
            this.transports = b;
        }

        static ArrayList<WebAuthnPublicCredential> CombineBuffers(Object[] objArr, ByteBuffer byteBuffer) {
            if (objArr.length != byteBuffer.remaining()) {
                throw new RuntimeException("Couldn't extract allowed list!");
            }
            ArrayList<WebAuthnPublicCredential> arrayList = new ArrayList<>();
            byte[] bArr = new byte[byteBuffer.remaining()];
            byteBuffer.get(bArr);
            for (int i = 0; i < objArr.length; i++) {
                ByteBuffer byteBuffer2 = (ByteBuffer) objArr[i];
                byte[] bArr2 = new byte[byteBuffer2.remaining()];
                byteBuffer2.get(bArr2);
                arrayList.add(new WebAuthnPublicCredential(bArr2, bArr[i]));
            }
            return arrayList;
        }
    }

    public static class MakeCredentialResponse {
        public final byte[] attestationObject;
        public final byte[] clientDataJson;
        public final byte[] keyHandle;

        public MakeCredentialResponse(byte[] bArr, byte[] bArr2, byte[] bArr3) {
            this.clientDataJson = bArr;
            this.keyHandle = bArr2;
            this.attestationObject = bArr3;
        }
    }

    public static class Exception extends RuntimeException {
        public Exception(String str) {
            super(str);
        }
    }

    public static GeckoResult<MakeCredentialResponse> makeCredential(GeckoBundle geckoBundle, byte[] bArr, byte[] bArr2, WebAuthnPublicCredential[] webAuthnPublicCredentialArr, GeckoBundle geckoBundle2, GeckoBundle geckoBundle3) {
        if (!geckoBundle.containsKey("isWebAuthn")) {
            return GeckoResult.fromException(new Exception("NOT_SUPPORTED_ERR"));
        }
        PublicKeyCredentialCreationOptions.Builder builder = new PublicKeyCredentialCreationOptions.Builder();
        ArrayList arrayList = new ArrayList();
        for (Algorithm algorithm : SUPPORTED_ALGORITHMS) {
            arrayList.add(new PublicKeyCredentialParameters(PublicKeyCredentialType.PUBLIC_KEY.toString(), algorithm.getAlgoValue()));
        }
        PublicKeyCredentialUserEntity publicKeyCredentialUserEntity = new PublicKeyCredentialUserEntity(bArr, geckoBundle.getString("userName", ""), geckoBundle.getString("userIcon", ""), geckoBundle.getString("userDisplayName", ""));
        AttestationConveyancePreference attestationConveyancePreference = AttestationConveyancePreference.NONE;
        String string = geckoBundle2.getString("attestationPreference", "NONE");
        if (string.equalsIgnoreCase(AttestationConveyancePreference.DIRECT.name())) {
            attestationConveyancePreference = AttestationConveyancePreference.DIRECT;
        } else if (string.equalsIgnoreCase(AttestationConveyancePreference.INDIRECT.name())) {
            attestationConveyancePreference = AttestationConveyancePreference.INDIRECT;
        }
        AuthenticatorSelectionCriteria.Builder builder2 = new AuthenticatorSelectionCriteria.Builder();
        if (geckoBundle2.getInt("requirePlatformAttachment", 0) == 1) {
            builder2.setAttachment(Attachment.PLATFORM);
        }
        if (geckoBundle2.getInt("requireCrossPlatformAttachment", 0) == 1) {
            builder2.setAttachment(Attachment.CROSS_PLATFORM);
        }
        AuthenticatorSelectionCriteria authenticatorSelectionCriteriaBuild = builder2.build();
        AuthenticationExtensions.Builder builder3 = new AuthenticationExtensions.Builder();
        if (geckoBundle3.containsKey("fidoAppId")) {
            builder3.setFido2Extension(new FidoAppIdExtension(geckoBundle3.getString("fidoAppId")));
        }
        AuthenticationExtensions authenticationExtensionsBuild = builder3.build();
        ArrayList arrayList2 = new ArrayList();
        for (WebAuthnPublicCredential webAuthnPublicCredential : webAuthnPublicCredentialArr) {
            arrayList2.add(new PublicKeyCredentialDescriptor(PublicKeyCredentialType.PUBLIC_KEY.toString(), webAuthnPublicCredential.f1789id, getTransportsForByte(webAuthnPublicCredential.transports)));
        }
        Task registerPendingIntent = Fido.getFido2PrivilegedApiClient(GeckoAppShell.getApplicationContext()).getRegisterPendingIntent(new BrowserPublicKeyCredentialCreationOptions.Builder().setPublicKeyCredentialCreationOptions(builder.setUser(publicKeyCredentialUserEntity).setAttestationConveyancePreference(attestationConveyancePreference).setAuthenticatorSelection(authenticatorSelectionCriteriaBuild).setAuthenticationExtensions(authenticationExtensionsBuild).setChallenge(bArr2).setRp(new PublicKeyCredentialRpEntity(geckoBundle.getString("rpId"), geckoBundle.getString("rpName", ""), geckoBundle.getString("rpIcon", ""))).setParameters(arrayList).setTimeoutSeconds(Double.valueOf(geckoBundle.getLong("timeoutMS") / 1000.0d)).setExcludeList(arrayList2).build()).setOrigin(Uri.parse(geckoBundle.getString(TtmlNode.ATTR_TTS_ORIGIN))).build());
        final GeckoResult<MakeCredentialResponse> geckoResult = new GeckoResult<>();
        registerPendingIntent.addOnSuccessListener(new OnSuccessListener() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda6
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                GeckoResult geckoResult2 = geckoResult;
                GeckoRuntime.getInstance().startActivityForResult((PendingIntent) obj).accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda8
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj2) {
                        WebAuthnTokenManager.lambda$null$0(geckoResult2, (Intent) obj2);
                    }
                }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda10
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj2) {
                        WebAuthnTokenManager.lambda$null$1(geckoResult2, (Throwable) obj2);
                    }
                });
            }
        });
        registerPendingIntent.addOnFailureListener(new OnFailureListener() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda0
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                WebAuthnTokenManager.lambda$makeCredential$3(geckoResult, exc);
            }
        });
        return geckoResult;
    }

    static /* synthetic */ void lambda$null$0(GeckoResult geckoResult, Intent intent) {
        Exception errorIntent = parseErrorIntent(intent);
        if (errorIntent != null) {
            geckoResult.completeExceptionally(errorIntent);
            return;
        }
        byte[] byteArrayExtra = intent.getByteArrayExtra("FIDO2_RESPONSE_EXTRA");
        if (byteArrayExtra != null) {
            AuthenticatorAttestationResponse authenticatorAttestationResponseDeserializeFromBytes = AuthenticatorAttestationResponse.deserializeFromBytes(byteArrayExtra);
            Log.d(LOGTAG, "key handle: " + Base64.encodeToString(authenticatorAttestationResponseDeserializeFromBytes.getKeyHandle(), 0));
            Log.d(LOGTAG, "clientDataJSON: " + Base64.encodeToString(authenticatorAttestationResponseDeserializeFromBytes.getClientDataJSON(), 0));
            Log.d(LOGTAG, "attestation Object: " + Base64.encodeToString(authenticatorAttestationResponseDeserializeFromBytes.getAttestationObject(), 0));
            geckoResult.complete(new MakeCredentialResponse(authenticatorAttestationResponseDeserializeFromBytes.getClientDataJSON(), authenticatorAttestationResponseDeserializeFromBytes.getKeyHandle(), authenticatorAttestationResponseDeserializeFromBytes.getAttestationObject()));
        }
    }

    static /* synthetic */ void lambda$null$1(GeckoResult geckoResult, Throwable th) {
        Log.w(LOGTAG, "Failed to launch activity: ", th);
        Log.w(LOGTAG, "Failed to launch activity: ", th);
        geckoResult.completeExceptionally(new Exception("ABORT_ERR"));
    }

    static /* synthetic */ void lambda$makeCredential$3(GeckoResult geckoResult, java.lang.Exception exc) {
        Log.w(LOGTAG, "Failed to get FIDO intent", exc);
        geckoResult.completeExceptionally(new Exception("ABORT_ERR"));
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void webAuthnMakeCredential(GeckoBundle geckoBundle, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, Object[] objArr, ByteBuffer byteBuffer3, GeckoBundle geckoBundle2, GeckoBundle geckoBundle3) {
        byte[] bArr = new byte[byteBuffer2.remaining()];
        byte[] bArr2 = new byte[byteBuffer.remaining()];
        try {
            byteBuffer2.get(bArr);
            byteBuffer.get(bArr2);
            try {
                makeCredential(geckoBundle, bArr2, bArr, (WebAuthnPublicCredential[]) WebAuthnPublicCredential.CombineBuffers(objArr, byteBuffer3).toArray(new WebAuthnPublicCredential[0]), geckoBundle2, geckoBundle3).accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda3
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        WebAuthnTokenManager.MakeCredentialResponse makeCredentialResponse = (WebAuthnTokenManager.MakeCredentialResponse) obj;
                        WebAuthnTokenManager.webAuthnMakeCredentialFinish(makeCredentialResponse.clientDataJson, makeCredentialResponse.keyHandle, makeCredentialResponse.attestationObject);
                    }
                }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda1
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        WebAuthnTokenManager.webAuthnGetAssertionReturnError(((Throwable) obj).getMessage());
                    }
                });
            } catch (Exception e) {
                Log.w(LOGTAG, "Couldn't make credential", e);
                webAuthnMakeCredentialReturnError("UNKNOWN_ERR");
            }
        } catch (RuntimeException e2) {
            Log.w(LOGTAG, "Couldn't extract nio byte arrays!", e2);
            webAuthnMakeCredentialReturnError("UNKNOWN_ERR");
        }
    }

    public static class GetAssertionResponse {
        public final byte[] authData;
        public final byte[] clientDataJson;
        public final byte[] keyHandle;
        public final byte[] signature;
        public final byte[] userHandle;

        public GetAssertionResponse(byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
            this.clientDataJson = bArr;
            this.keyHandle = bArr2;
            this.authData = bArr3;
            this.signature = bArr4;
            this.userHandle = bArr5;
        }
    }

    private static Exception parseErrorIntent(Intent intent) {
        if (!intent.hasExtra("FIDO2_ERROR_EXTRA")) {
            return null;
        }
        AuthenticatorErrorResponse authenticatorErrorResponseDeserializeFromBytes = AuthenticatorErrorResponse.deserializeFromBytes(intent.getByteArrayExtra("FIDO2_ERROR_EXTRA"));
        Log.e(LOGTAG, "errorCode.name: " + authenticatorErrorResponseDeserializeFromBytes.getErrorCode());
        Log.e(LOGTAG, "errorMessage: " + authenticatorErrorResponseDeserializeFromBytes.getErrorMessage());
        return new Exception(authenticatorErrorResponseDeserializeFromBytes.getErrorCode().name());
    }

    public static GeckoResult<GetAssertionResponse> getAssertion(byte[] bArr, WebAuthnPublicCredential[] webAuthnPublicCredentialArr, GeckoBundle geckoBundle, GeckoBundle geckoBundle2) {
        if (!geckoBundle.containsKey("isWebAuthn")) {
            return GeckoResult.fromException(new Exception("NOT_SUPPORTED_ERR"));
        }
        ArrayList arrayList = new ArrayList();
        for (WebAuthnPublicCredential webAuthnPublicCredential : webAuthnPublicCredentialArr) {
            arrayList.add(new PublicKeyCredentialDescriptor(PublicKeyCredentialType.PUBLIC_KEY.toString(), webAuthnPublicCredential.f1789id, getTransportsForByte(webAuthnPublicCredential.transports)));
        }
        AuthenticationExtensions.Builder builder = new AuthenticationExtensions.Builder();
        if (geckoBundle2.containsKey("fidoAppId")) {
            builder.setFido2Extension(new FidoAppIdExtension(geckoBundle2.getString("fidoAppId")));
        }
        Task signPendingIntent = Fido.getFido2PrivilegedApiClient(GeckoAppShell.getApplicationContext()).getSignPendingIntent(new BrowserPublicKeyCredentialRequestOptions.Builder().setPublicKeyCredentialRequestOptions(new PublicKeyCredentialRequestOptions.Builder().setChallenge(bArr).setAllowList(arrayList).setTimeoutSeconds(Double.valueOf(geckoBundle.getLong("timeoutMS") / 1000.0d)).setRpId(geckoBundle.getString("rpId")).setAuthenticationExtensions(builder.build()).build()).setOrigin(Uri.parse(geckoBundle.getString(TtmlNode.ATTR_TTS_ORIGIN))).build());
        final GeckoResult<GetAssertionResponse> geckoResult = new GeckoResult<>();
        signPendingIntent.addOnSuccessListener(new OnSuccessListener() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda5
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                GeckoResult geckoResult2 = geckoResult;
                GeckoRuntime.getInstance().startActivityForResult((PendingIntent) obj).accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda9
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj2) {
                        WebAuthnTokenManager.lambda$null$6(geckoResult2, (Intent) obj2);
                    }
                }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda11
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj2) {
                        WebAuthnTokenManager.lambda$null$7(geckoResult2, (Throwable) obj2);
                    }
                });
            }
        });
        return geckoResult;
    }

    static /* synthetic */ void lambda$null$6(GeckoResult geckoResult, Intent intent) {
        Exception errorIntent = parseErrorIntent(intent);
        if (errorIntent != null) {
            geckoResult.completeExceptionally(errorIntent);
            return;
        }
        if (intent.hasExtra("FIDO2_RESPONSE_EXTRA")) {
            AuthenticatorAssertionResponse authenticatorAssertionResponseDeserializeFromBytes = AuthenticatorAssertionResponse.deserializeFromBytes(intent.getByteArrayExtra("FIDO2_RESPONSE_EXTRA"));
            Log.d(LOGTAG, "key handle: " + Base64.encodeToString(authenticatorAssertionResponseDeserializeFromBytes.getKeyHandle(), 0));
            Log.d(LOGTAG, "clientDataJSON: " + Base64.encodeToString(authenticatorAssertionResponseDeserializeFromBytes.getClientDataJSON(), 0));
            Log.d(LOGTAG, "auth data: " + Base64.encodeToString(authenticatorAssertionResponseDeserializeFromBytes.getAuthenticatorData(), 0));
            Log.d(LOGTAG, "signature: " + Base64.encodeToString(authenticatorAssertionResponseDeserializeFromBytes.getSignature(), 0));
            byte[] userHandle = authenticatorAssertionResponseDeserializeFromBytes.getUserHandle();
            if (userHandle == null) {
                userHandle = new byte[0];
            }
            geckoResult.complete(new GetAssertionResponse(authenticatorAssertionResponseDeserializeFromBytes.getClientDataJSON(), authenticatorAssertionResponseDeserializeFromBytes.getKeyHandle(), authenticatorAssertionResponseDeserializeFromBytes.getAuthenticatorData(), authenticatorAssertionResponseDeserializeFromBytes.getSignature(), userHandle));
        }
    }

    static /* synthetic */ void lambda$null$7(GeckoResult geckoResult, Throwable th) {
        Log.w(LOGTAG, "Failed to get FIDO intent", th);
        geckoResult.completeExceptionally(new Exception("UNKNOWN_ERR"));
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void webAuthnGetAssertion(ByteBuffer byteBuffer, Object[] objArr, ByteBuffer byteBuffer2, GeckoBundle geckoBundle, GeckoBundle geckoBundle2) {
        byte[] bArr = new byte[byteBuffer.remaining()];
        try {
            byteBuffer.get(bArr);
            try {
                getAssertion(bArr, (WebAuthnPublicCredential[]) WebAuthnPublicCredential.CombineBuffers(objArr, byteBuffer2).toArray(new WebAuthnPublicCredential[0]), geckoBundle, geckoBundle2).accept(new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda2
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        WebAuthnTokenManager.GetAssertionResponse getAssertionResponse = (WebAuthnTokenManager.GetAssertionResponse) obj;
                        WebAuthnTokenManager.webAuthnGetAssertionFinish(getAssertionResponse.clientDataJson, getAssertionResponse.keyHandle, getAssertionResponse.authData, getAssertionResponse.signature, getAssertionResponse.userHandle);
                    }
                }, new GeckoResult.Consumer() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda12
                    @Override // org.mozilla.geckoview.GeckoResult.Consumer
                    public final void accept(Object obj) {
                        WebAuthnTokenManager.webAuthnGetAssertionReturnError(((Throwable) obj).getMessage());
                    }
                });
            } catch (java.lang.Exception e) {
                Log.w(LOGTAG, "Couldn't get assertion", e);
                webAuthnGetAssertionReturnError("UNKNOWN_ERR");
            }
        } catch (RuntimeException e2) {
            Log.w(LOGTAG, "Couldn't extract nio byte arrays!", e2);
            webAuthnGetAssertionReturnError("UNKNOWN_ERR");
        }
    }

    @WrapForJNI(calledFrom = "gecko")
    private static GeckoResult<Boolean> webAuthnIsUserVerifyingPlatformAuthenticatorAvailable() {
        Task taskIsUserVerifyingPlatformAuthenticatorAvailable = Fido.getFido2PrivilegedApiClient(GeckoAppShell.getApplicationContext()).isUserVerifyingPlatformAuthenticatorAvailable();
        final GeckoResult<Boolean> geckoResult = new GeckoResult<>();
        taskIsUserVerifyingPlatformAuthenticatorAvailable.addOnSuccessListener(new OnSuccessListener() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda7
            @Override // com.google.android.gms.tasks.OnSuccessListener
            public final void onSuccess(Object obj) {
                geckoResult.complete((Boolean) obj);
            }
        });
        taskIsUserVerifyingPlatformAuthenticatorAvailable.addOnFailureListener(new OnFailureListener() { // from class: org.mozilla.geckoview.WebAuthnTokenManager$$ExternalSyntheticLambda4
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
                WebAuthnTokenManager.lambda$webAuthnIsUserVerifyingPlatformAuthenticatorAvailable$12(geckoResult, exc);
            }
        });
        return geckoResult;
    }

    static /* synthetic */ void lambda$webAuthnIsUserVerifyingPlatformAuthenticatorAvailable$12(GeckoResult geckoResult, java.lang.Exception exc) {
        Log.w(LOGTAG, "isUserVerifyingPlatformAuthenticatorAvailable is failed", exc);
        geckoResult.complete(false);
    }
}
