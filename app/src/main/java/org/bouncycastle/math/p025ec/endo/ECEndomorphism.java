package org.bouncycastle.math.p025ec.endo;

import org.bouncycastle.math.p025ec.ECPointMap;

/* JADX INFO: loaded from: classes2.dex */
public interface ECEndomorphism {
    ECPointMap getPointMap();

    boolean hasEfficientPointMap();
}
