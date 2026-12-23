package kotlin;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ArrayIntrinsics.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m95d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\u001a\u001d\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0006\b\u0000\u0010\u0002\u0018\u0001H\u0086\u0088\u0004¢\u0006\u0002\u0010\u0003¨\u0006\u0004"}, m96d2 = {"emptyArray", "", "T", "()[Ljava/lang/Object;", "kotlin-stdlib"}, m97k = 2, m98mv = {2, 4, 0}, m100xi = 48)
public final class ArrayIntrinsicsKt {
    public static final /* synthetic */ <T> T[] emptyArray() {
        Intrinsics.reifiedOperationMarker(0, "T?");
        return (T[]) new Object[0];
    }
}
