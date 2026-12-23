package org.mozilla.gecko.util;

import android.text.TextUtils;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.URI;
import java.net.URLConnection;
import java.util.List;
import org.apache.http.HttpHost;

/* JADX INFO: loaded from: classes3.dex */
public class ProxySelector {
    public static URLConnection openConnectionWithProxy(URI uri) throws IOException {
        List<Proxy> listSelect;
        java.net.ProxySelector proxySelector = java.net.ProxySelector.getDefault();
        Proxy proxy = Proxy.NO_PROXY;
        if (proxySelector != null && (listSelect = proxySelector.select(uri)) != null && !listSelect.isEmpty()) {
            proxy = listSelect.get(0);
        }
        return uri.toURL().openConnection(proxy);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0064 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0065  */
    /* JADX WARN: Code duplicated, block: B:28:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:29:0x0083  */
    public Proxy select(String str, String str2) {
        Proxy proxy;
        Proxy proxyLookupProxy;
        String str3;
        Proxy proxyLookupProxy2;
        Proxy proxyLookupProxy3;
        int i = 80;
        String str4 = null;
        boolean z = true;
        if (HttpHost.DEFAULT_SCHEME_NAME.equalsIgnoreCase(str)) {
            proxyLookupProxy = lookupProxy("http.proxyHost", "http.proxyPort", Proxy.Type.HTTP, 80);
            str3 = "http.nonProxyHosts";
        } else if ("https".equalsIgnoreCase(str)) {
            i = 443;
            proxyLookupProxy = lookupProxy("https.proxyHost", "https.proxyPort", Proxy.Type.HTTP, 443);
            str3 = "https.nonProxyHosts";
        } else {
            if ("ftp".equalsIgnoreCase(str)) {
                proxyLookupProxy = lookupProxy("ftp.proxyHost", "ftp.proxyPort", Proxy.Type.HTTP, 80);
                str3 = "ftp.nonProxyHosts";
            } else {
                if (!"socket".equalsIgnoreCase(str)) {
                    return Proxy.NO_PROXY;
                }
                z = false;
                i = -1;
                proxy = null;
            }
            if (str4 == null && isNonProxyHost(str2, System.getProperty(str4))) {
                return Proxy.NO_PROXY;
            }
            if (proxy != null) {
                return proxy;
            }
            if (!z && (proxyLookupProxy3 = lookupProxy("proxyHost", "proxyPort", Proxy.Type.HTTP, i)) != null) {
                return proxyLookupProxy3;
            }
            proxyLookupProxy2 = lookupProxy("socksProxyHost", "socksProxyPort", Proxy.Type.SOCKS, 1080);
            if (proxyLookupProxy2 != null) {
                return proxyLookupProxy2;
            }
            return Proxy.NO_PROXY;
        }
        Proxy proxy2 = proxyLookupProxy;
        str4 = str3;
        proxy = proxy2;
        if (str4 == null) {
        }
        if (proxy != null) {
            return proxy;
        }
        if (!z) {
        }
        proxyLookupProxy2 = lookupProxy("socksProxyHost", "socksProxyPort", Proxy.Type.SOCKS, 1080);
        if (proxyLookupProxy2 != null) {
            return proxyLookupProxy2;
        }
        return Proxy.NO_PROXY;
    }

    private Proxy lookupProxy(String str, String str2, Proxy.Type type, int i) {
        int systemPropertyInt;
        String property = System.getProperty(str);
        if (TextUtils.isEmpty(property) || (systemPropertyInt = getSystemPropertyInt(str2, i)) == -1) {
            return null;
        }
        return new Proxy(type, InetSocketAddress.createUnresolved(property, systemPropertyInt));
    }

    private int getSystemPropertyInt(String str, int i) {
        String property = System.getProperty(str);
        if (property != null) {
            try {
                return Integer.parseInt(property);
            } catch (NumberFormatException unused) {
            }
        }
        return i;
    }

    private boolean isNonProxyHost(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < str2.length(); i++) {
            char cCharAt = str2.charAt(i);
            if (cCharAt == '*') {
                sb.append(".*");
            } else if (cCharAt == '.') {
                sb.append("\\.");
            } else {
                sb.append(cCharAt);
            }
        }
        return str.matches(sb.toString());
    }
}
