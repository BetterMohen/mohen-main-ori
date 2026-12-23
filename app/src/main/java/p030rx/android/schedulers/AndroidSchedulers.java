package p030rx.android.schedulers;

import android.os.Looper;
import java.util.Objects;
import p030rx.Scheduler;
import p030rx.android.plugins.RxAndroidPlugins;

/* JADX INFO: loaded from: classes3.dex */
public final class AndroidSchedulers {
    private static final AndroidSchedulers INSTANCE = new AndroidSchedulers();
    private final Scheduler mainThreadScheduler;

    private AndroidSchedulers() {
        Scheduler mainThreadScheduler = RxAndroidPlugins.getInstance().getSchedulersHook().getMainThreadScheduler();
        if (mainThreadScheduler != null) {
            this.mainThreadScheduler = mainThreadScheduler;
        } else {
            this.mainThreadScheduler = new LooperScheduler(Looper.getMainLooper());
        }
    }

    public static Scheduler mainThread() {
        return INSTANCE.mainThreadScheduler;
    }

    public static Scheduler from(Looper looper) {
        Objects.requireNonNull(looper, "looper == null");
        return new LooperScheduler(looper);
    }
}
