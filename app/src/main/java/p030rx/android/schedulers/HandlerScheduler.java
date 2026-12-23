package p030rx.android.schedulers;

import android.os.Handler;
import java.util.Objects;
import p030rx.Scheduler;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public final class HandlerScheduler extends LooperScheduler {
    @Override // p030rx.android.schedulers.LooperScheduler, p030rx.Scheduler
    public /* bridge */ /* synthetic */ Scheduler.Worker createWorker() {
        return super.createWorker();
    }

    @Deprecated
    public static HandlerScheduler from(Handler handler) {
        Objects.requireNonNull(handler, "handler == null");
        return new HandlerScheduler(handler);
    }

    private HandlerScheduler(Handler handler) {
        super(handler);
    }
}
