package org.apache.commons.lang3;

import java.util.List;
import java.util.function.BiConsumer;

/* JADX INFO: compiled from: D8$$SyntheticClass */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class Streams$ArrayCollector$$ExternalSyntheticLambda0 implements BiConsumer {
    public static final /* synthetic */ Streams$ArrayCollector$$ExternalSyntheticLambda0 INSTANCE = new Streams$ArrayCollector$$ExternalSyntheticLambda0();

    private /* synthetic */ Streams$ArrayCollector$$ExternalSyntheticLambda0() {
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ((List) obj).add(obj2);
    }
}
