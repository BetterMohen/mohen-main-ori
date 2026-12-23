package org.apache.commons.text.lookup;

import java.net.InetAddress;
import java.net.UnknownHostException;

/* JADX INFO: loaded from: classes2.dex */
final class LocalHostStringLookup extends AbstractStringLookup {
    static final LocalHostStringLookup INSTANCE = new LocalHostStringLookup();

    private LocalHostStringLookup() {
    }

    @Override // org.apache.commons.text.lookup.StringLookup
    public String lookup(String str) {
        if (str == null) {
            return null;
        }
        byte b = -1;
        try {
            int iHashCode = str.hashCode();
            if (iHashCode != -1147692044) {
                if (iHashCode != 3373707) {
                    if (iHashCode == 1339224004 && str.equals("canonical-name")) {
                        b = 1;
                    }
                } else if (str.equals("name")) {
                    b = 0;
                }
            } else if (str.equals("address")) {
                b = 2;
            }
            if (b == 0) {
                return InetAddress.getLocalHost().getHostName();
            }
            if (b == 1) {
                return InetAddress.getLocalHost().getCanonicalHostName();
            }
            if (b == 2) {
                return InetAddress.getLocalHost().getHostAddress();
            }
            throw new IllegalArgumentException(str);
        } catch (UnknownHostException unused) {
            return null;
        }
    }
}
