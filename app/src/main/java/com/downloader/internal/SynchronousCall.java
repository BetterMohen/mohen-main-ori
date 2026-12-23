package com.downloader.internal;

import com.downloader.Response;
import com.downloader.request.DownloadRequest;

/* JADX INFO: loaded from: classes.dex */
public class SynchronousCall {
    public final DownloadRequest request;

    public SynchronousCall(DownloadRequest request) {
        this.request = request;
    }

    public Response execute() {
        return DownloadTask.create(this.request).run();
    }
}
