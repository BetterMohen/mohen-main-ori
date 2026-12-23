package com.downloader.core;

import com.downloader.Priority;
import com.downloader.internal.DownloadRunnable;
import java.util.concurrent.FutureTask;

/* JADX INFO: loaded from: classes.dex */
public class DownloadFutureTask extends FutureTask<DownloadRunnable> implements Comparable<DownloadFutureTask> {
    private final DownloadRunnable runnable;

    DownloadFutureTask(DownloadRunnable downloadRunnable) {
        super(downloadRunnable, null);
        this.runnable = downloadRunnable;
    }

    @Override // java.lang.Comparable
    public int compareTo(DownloadFutureTask other) {
        Priority priority = this.runnable.priority;
        Priority priority2 = other.runnable.priority;
        return priority == priority2 ? this.runnable.sequence - other.runnable.sequence : priority2.ordinal() - priority.ordinal();
    }
}
