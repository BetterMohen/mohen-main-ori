package p030rx.internal.schedulers;

import java.util.concurrent.ThreadFactory;
import p030rx.Scheduler;

/* JADX INFO: loaded from: classes3.dex */
public final class NewThreadScheduler extends Scheduler {
    private final ThreadFactory threadFactory;

    public NewThreadScheduler(ThreadFactory threadFactory) {
        this.threadFactory = threadFactory;
    }

    @Override // p030rx.Scheduler
    public Scheduler.Worker createWorker() {
        return new NewThreadWorker(this.threadFactory);
    }
}
