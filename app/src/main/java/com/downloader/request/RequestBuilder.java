package com.downloader.request;

import com.downloader.Priority;

/* JADX INFO: loaded from: classes.dex */
public interface RequestBuilder {
    RequestBuilder setConnectTimeout(int connectTimeout);

    RequestBuilder setHeader(String name, String value);

    RequestBuilder setPriority(Priority priority);

    RequestBuilder setReadTimeout(int readTimeout);

    RequestBuilder setTag(Object tag);

    RequestBuilder setUserAgent(String userAgent);
}
