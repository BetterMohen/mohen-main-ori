package p030rx.observers;

import p030rx.Observer;
import p030rx.Subscriber;

/* JADX INFO: loaded from: classes3.dex */
public class SerializedSubscriber<T> extends Subscriber<T> {

    /* JADX INFO: renamed from: s */
    private final Observer<T> f1883s;

    public SerializedSubscriber(Subscriber<? super T> subscriber) {
        this(subscriber, true);
    }

    public SerializedSubscriber(Subscriber<? super T> subscriber, boolean z) {
        super(subscriber, z);
        this.f1883s = new SerializedObserver(subscriber);
    }

    @Override // p030rx.Observer
    public void onCompleted() {
        this.f1883s.onCompleted();
    }

    @Override // p030rx.Observer
    public void onError(Throwable th) {
        this.f1883s.onError(th);
    }

    @Override // p030rx.Observer
    public void onNext(T t) {
        this.f1883s.onNext(t);
    }
}
