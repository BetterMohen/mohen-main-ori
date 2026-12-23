package org.mozilla.gecko;

import android.util.Log;
import java.io.IOException;
import java.lang.reflect.Array;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateEncodingException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.Enumeration;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public class EnterpriseRoots {
    private static final String LOGTAG = "EnterpriseRoots";

    @WrapForJNI
    private static byte[][] gatherEnterpriseRoots() {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
            try {
                keyStore.load(null);
                try {
                    Enumeration<String> enumerationAliases = keyStore.aliases();
                    ArrayList arrayList = new ArrayList();
                    while (enumerationAliases.hasMoreElements()) {
                        String strNextElement = enumerationAliases.nextElement();
                        try {
                            if (keyStore.isCertificateEntry(strNextElement) && strNextElement.startsWith("user:")) {
                                try {
                                    try {
                                        arrayList.add(keyStore.getCertificate(strNextElement).getEncoded());
                                    } catch (CertificateEncodingException e) {
                                        Log.e(LOGTAG, "getEncoded() failed", e);
                                    }
                                } catch (KeyStoreException e2) {
                                    Log.e(LOGTAG, "getCertificate() failed", e2);
                                }
                            }
                        } catch (KeyStoreException e3) {
                            Log.e(LOGTAG, "isCertificateEntry() failed", e3);
                        }
                    }
                    Log.d(LOGTAG, "found " + arrayList.size() + " enterprise roots");
                    return (byte[][]) arrayList.toArray((byte[][]) Array.newInstance((Class<?>) byte.class, 0, 0));
                } catch (KeyStoreException e4) {
                    Log.e(LOGTAG, "aliases() failed", e4);
                    return (byte[][]) Array.newInstance((Class<?>) byte.class, 0, 0);
                }
            } catch (IOException e5) {
                Log.e(LOGTAG, "load() failed", e5);
                return (byte[][]) Array.newInstance((Class<?>) byte.class, 0, 0);
            } catch (NoSuchAlgorithmException e6) {
                Log.e(LOGTAG, "load() failed", e6);
                return (byte[][]) Array.newInstance((Class<?>) byte.class, 0, 0);
            } catch (CertificateException e7) {
                Log.e(LOGTAG, "load() failed", e7);
                return (byte[][]) Array.newInstance((Class<?>) byte.class, 0, 0);
            }
        } catch (KeyStoreException e8) {
            Log.e(LOGTAG, "getInstance() failed", e8);
            return (byte[][]) Array.newInstance((Class<?>) byte.class, 0, 0);
        }
    }
}
