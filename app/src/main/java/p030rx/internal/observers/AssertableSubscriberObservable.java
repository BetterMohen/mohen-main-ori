package p030rx.internal.observers;

import java.util.List;
import java.util.concurrent.TimeUnit;
import p030rx.Producer;
import p030rx.Subscriber;
import p030rx.functions.Action0;
import p030rx.observers.AssertableSubscriber;
import p030rx.observers.TestSubscriber;

/* JADX INFO: loaded from: classes3.dex */
public class AssertableSubscriberObservable<T> extends Subscriber<T> implements AssertableSubscriber<T> {

    /* JADX INFO: renamed from: ts */
    private final TestSubscriber<T> f1844ts;

    public AssertableSubscriberObservable(TestSubscriber<T> testSubscriber) {
        this.f1844ts = testSubscriber;
    }

    public static <T> AssertableSubscriberObservable<T> create(long j) {
        TestSubscriber testSubscriber = new TestSubscriber(j);
        AssertableSubscriberObservable<T> assertableSubscriberObservable = new AssertableSubscriberObservable<>(testSubscriber);
        assertableSubscriberObservable.add(testSubscriber);
        return assertableSubscriberObservable;
    }

    @Override // p030rx.Subscriber, p030rx.observers.AssertableSubscriber
    public void onStart() {
        this.f1844ts.onStart();
    }

    @Override // p030rx.Observer
    public void onCompleted() {
        this.f1844ts.onCompleted();
    }

    @Override // p030rx.Subscriber, p030rx.observers.AssertableSubscriber
    public void setProducer(Producer producer) {
        this.f1844ts.setProducer(producer);
    }

    @Override // p030rx.observers.AssertableSubscriber
    public final int getCompletions() {
        return this.f1844ts.getCompletions();
    }

    @Override // p030rx.Observer
    public void onError(Throwable th) {
        this.f1844ts.onError(th);
    }

    @Override // p030rx.observers.AssertableSubscriber
    public List<Throwable> getOnErrorEvents() {
        return this.f1844ts.getOnErrorEvents();
    }

    @Override // p030rx.Observer
    public void onNext(T t) {
        this.f1844ts.onNext(t);
    }

    @Override // p030rx.observers.AssertableSubscriber
    public final int getValueCount() {
        return this.f1844ts.getValueCount();
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> requestMore(long j) {
        this.f1844ts.requestMore(j);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public List<T> getOnNextEvents() {
        return this.f1844ts.getOnNextEvents();
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertReceivedOnNext(List<T> list) {
        this.f1844ts.assertReceivedOnNext(list);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> awaitValueCount(int i, long j, TimeUnit timeUnit) {
        if (this.f1844ts.awaitValueCount(i, j, timeUnit)) {
            return this;
        }
        throw new AssertionError("Did not receive enough values in time. Expected: " + i + ", Actual: " + this.f1844ts.getValueCount());
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertTerminalEvent() {
        this.f1844ts.assertTerminalEvent();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertUnsubscribed() {
        this.f1844ts.assertUnsubscribed();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertNoErrors() {
        this.f1844ts.assertNoErrors();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> awaitTerminalEvent() {
        this.f1844ts.awaitTerminalEvent();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> awaitTerminalEvent(long j, TimeUnit timeUnit) {
        this.f1844ts.awaitTerminalEvent(j, timeUnit);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> awaitTerminalEventAndUnsubscribeOnTimeout(long j, TimeUnit timeUnit) {
        this.f1844ts.awaitTerminalEventAndUnsubscribeOnTimeout(j, timeUnit);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public Thread getLastSeenThread() {
        return this.f1844ts.getLastSeenThread();
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertCompleted() {
        this.f1844ts.assertCompleted();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertNotCompleted() {
        this.f1844ts.assertNotCompleted();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertError(Class<? extends Throwable> cls) {
        this.f1844ts.assertError(cls);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertError(Throwable th) {
        this.f1844ts.assertError(th);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertNoTerminalEvent() {
        this.f1844ts.assertNoTerminalEvent();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertNoValues() {
        this.f1844ts.assertNoValues();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertValueCount(int i) {
        this.f1844ts.assertValueCount(i);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertValues(T... tArr) {
        this.f1844ts.assertValues(tArr);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public AssertableSubscriber<T> assertValue(T t) {
        this.f1844ts.assertValue(t);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> assertValuesAndClear(T t, T... tArr) {
        this.f1844ts.assertValuesAndClear(t, tArr);
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> perform(Action0 action0) {
        action0.call();
        return this;
    }

    public String toString() {
        return this.f1844ts.toString();
    }

    @Override // p030rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> assertResult(T... tArr) {
        this.f1844ts.assertValues(tArr);
        this.f1844ts.assertNoErrors();
        this.f1844ts.assertCompleted();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> assertFailure(Class<? extends Throwable> cls, T... tArr) {
        this.f1844ts.assertValues(tArr);
        this.f1844ts.assertError(cls);
        this.f1844ts.assertNotCompleted();
        return this;
    }

    @Override // p030rx.observers.AssertableSubscriber
    public final AssertableSubscriber<T> assertFailureAndMessage(Class<? extends Throwable> cls, String str, T... tArr) {
        this.f1844ts.assertValues(tArr);
        this.f1844ts.assertError(cls);
        this.f1844ts.assertNotCompleted();
        String message = this.f1844ts.getOnErrorEvents().get(0).getMessage();
        if (message == str || (str != null && str.equals(message))) {
            return this;
        }
        throw new AssertionError("Error message differs. Expected: '" + str + "', Received: '" + message + "'");
    }
}
