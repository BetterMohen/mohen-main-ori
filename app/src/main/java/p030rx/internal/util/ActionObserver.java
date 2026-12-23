package p030rx.internal.util;

import p030rx.Observer;
import p030rx.functions.Action0;
import p030rx.functions.Action1;

/* JADX INFO: loaded from: classes3.dex */
public final class ActionObserver<T> implements Observer<T> {
    final Action0 onCompleted;
    final Action1<? super Throwable> onError;
    final Action1<? super T> onNext;

    public ActionObserver(Action1<? super T> action1, Action1<? super Throwable> action2, Action0 action0) {
        this.onNext = action1;
        this.onError = action2;
        this.onCompleted = action0;
    }

    @Override // p030rx.Observer
    public void onNext(T t) {
        this.onNext.call(t);
    }

    @Override // p030rx.Observer
    public void onError(Throwable th) {
        this.onError.call(th);
    }

    @Override // p030rx.Observer
    public void onCompleted() {
        this.onCompleted.call();
    }
}
