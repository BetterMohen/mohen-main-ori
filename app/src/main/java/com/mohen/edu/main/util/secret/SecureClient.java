package com.mohen.edu.main.util.secret;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import com.google.gson.Gson;
import java.nio.charset.StandardCharsets;
import java.security.KeyPair;
import java.security.PublicKey;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes2.dex */
public final class SecureClient {
    private static final String METHOD_FUNC = "func";
    private static final String METHOD_PUB = "getPub";
    private static final String PREF_FILE = "secure_client";
    private static final String PREF_FP = "sys_fp";
    private static final String PREF_PUB = "sys_pub";
    private final Context appCtx;
    private final AtomicReference<CacheEntry> memory = new AtomicReference<>();

    public SecureClient(Context context) {
        this.appCtx = context.getApplicationContext();
    }

    public Bundle callSys(Params params) throws Exception {
        PublicKey currentSysPub = getCurrentSysPub();
        byte[] bytes = new Gson().toJson(params).getBytes(StandardCharsets.UTF_8);
        CommonCrypto.HybridCipher hybridCipherEncrypt = CommonCrypto.encrypt(bytes, currentSysPub);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int iNextInt = new SecureRandom().nextInt();
        KeyPair keyPairGenerateRSA = CommonCrypto.generateRSA();
        byte[] bArrSign = CommonCrypto.sign(CommonCrypto.packForSign(jCurrentTimeMillis, iNextInt, bytes), keyPairGenerateRSA.getPrivate());
        Bundle bundle = new Bundle();
        bundle.putByteArray("aesKeyEnc", hybridCipherEncrypt.aesKeyEnc);
        bundle.putByteArray("iv", hybridCipherEncrypt.iv);
        bundle.putByteArray("cipher", hybridCipherEncrypt.cipher);
        bundle.putLong("ts", jCurrentTimeMillis);
        bundle.putInt("nonce", iNextInt);
        bundle.putByteArray("sign", bArrSign);
        bundle.putByteArray("clientPub", CommonCrypto.toBytes(keyPairGenerateRSA.getPublic()));
        return this.appCtx.getContentResolver().call(Uri.parse("content://com.mohen.edu.setting.provider"), params.function, (String) null, bundle);
    }

    private PublicKey getCurrentSysPub() throws Exception {
        CacheEntry cacheEntry = this.memory.get();
        if (cacheEntry != null && cacheEntry.fp.equals(getSysFpFromProvider())) {
            return cacheEntry.key;
        }
        SharedPreferences sharedPreferences = this.appCtx.getSharedPreferences(PREF_FILE, 0);
        String string = sharedPreferences.getString(PREF_FP, "");
        String string2 = sharedPreferences.getString(PREF_PUB, "");
        if (!string2.isEmpty() && string.equals(getSysFpFromProvider())) {
            PublicKey publicKeyRestorePub = CommonCrypto.restorePub(Base64.decode(string2, 2));
            this.memory.set(new CacheEntry(string, publicKeyRestorePub));
            return publicKeyRestorePub;
        }
        Bundle bundleCall = this.appCtx.getContentResolver().call(Uri.parse("content://com.mohen.edu.setting.provider"), METHOD_PUB, (String) null, (Bundle) null);
        if (bundleCall == null) {
            throw new RuntimeException("sys provider missing");
        }
        byte[] byteArray = bundleCall.getByteArray("pub");
        Log.d("johnson", "get pub key:" + Arrays.toString(byteArray));
        String string3 = bundleCall.getString("fp");
        Log.d("johnson", "get fp:" + string3);
        if (byteArray == null || string3 == null) {
            throw new RuntimeException("pub missing");
        }
        PublicKey publicKeyRestorePub2 = CommonCrypto.restorePub(byteArray);
        sharedPreferences.edit().putString(PREF_FP, string3).putString(PREF_PUB, Base64.encodeToString(byteArray, 2)).apply();
        this.memory.set(new CacheEntry(string3, publicKeyRestorePub2));
        return publicKeyRestorePub2;
    }

    private String getSysFpFromProvider() {
        try {
            Bundle bundleCall = this.appCtx.getContentResolver().call(Uri.parse("content://com.mohen.edu.setting.provider"), METHOD_PUB, "fp_only", (Bundle) null);
            return bundleCall != null ? bundleCall.getString("fp", "") : "";
        } catch (Exception unused) {
            return "";
        }
    }

    private static class CacheEntry {
        final String fp;
        final PublicKey key;

        CacheEntry(String str, PublicKey publicKey) {
            this.fp = str;
            this.key = publicKey;
        }
    }
}
