package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m97k = 3, m98mv = {2, 0, 0}, m100xi = 48)
@DebugMetadata(m112c = "kotlinx.coroutines.channels.BufferedChannel", m113f = "BufferedChannel.kt", m114i = {0, 0, 0, 0}, m115l = {3117}, m116m = "receiveCatchingOnNoWaiterSuspend-GKJJFZk", m117n = {"this", "segment", "index", "r"}, m119s = {"L$0", "L$1", "I$0", "J$0"})
final class BufferedChannel$receiveCatchingOnNoWaiterSuspend$1 extends ContinuationImpl {
    int I$0;
    long J$0;
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ BufferedChannel<E> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BufferedChannel$receiveCatchingOnNoWaiterSuspend$1(BufferedChannel<E> bufferedChannel, Continuation<? super BufferedChannel$receiveCatchingOnNoWaiterSuspend$1> continuation) {
        super(continuation);
        this.this$0 = bufferedChannel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM1970receiveCatchingOnNoWaiterSuspendGKJJFZk = this.this$0.m1970receiveCatchingOnNoWaiterSuspendGKJJFZk(null, 0, 0L, this);
        return objM1970receiveCatchingOnNoWaiterSuspendGKJJFZk == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objM1970receiveCatchingOnNoWaiterSuspendGKJJFZk : ChannelResult.m1979boximpl(objM1970receiveCatchingOnNoWaiterSuspendGKJJFZk);
    }
}
