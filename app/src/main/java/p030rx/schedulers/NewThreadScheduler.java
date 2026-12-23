package p030rx.schedulers;

import p030rx.Scheduler;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class NewThreadScheduler extends Scheduler {
    @Override // p030rx.Scheduler
    public Scheduler.Worker createWorker() {
        return null;
    }

    private NewThreadScheduler() {
        throw new IllegalStateException("No instances!");
    }
}
