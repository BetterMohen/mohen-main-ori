package org.mozilla.geckoview;

import java.nio.ByteBuffer;
import java.util.Collections;
import java.util.Map;
import java.util.TreeMap;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
@WrapForJNI
public abstract class WebMessage {
    public final Map<String, String> headers;
    public final String uri;

    protected WebMessage(Builder builder) {
        this.uri = builder.mUri;
        this.headers = Collections.unmodifiableMap(builder.mHeaders);
    }

    private String[] getHeaderKeys() {
        String[] strArr = new String[this.headers.size()];
        this.headers.keySet().toArray(strArr);
        return strArr;
    }

    private String[] getHeaderValues() {
        String[] strArr = new String[this.headers.size()];
        this.headers.values().toArray(strArr);
        return strArr;
    }

    public static abstract class Builder {
        ByteBuffer mBody;
        Map<String, String> mHeaders = new TreeMap(String.CASE_INSENSITIVE_ORDER);
        String mUri;

        Builder(String str) {
            uri(str);
        }

        public Builder uri(String str) {
            this.mUri = str;
            return this;
        }

        public Builder header(String str, String str2) {
            this.mHeaders.put(str, str2);
            return this;
        }

        public Builder addHeader(String str, String str2) {
            String str3 = this.mHeaders.get(str);
            if (str3 != null) {
                this.mHeaders.put(str, str3 + ", " + str2);
            } else {
                this.mHeaders.put(str, str2);
            }
            return this;
        }
    }
}
