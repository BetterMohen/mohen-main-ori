package com.fasterxml.jackson.databind.util;

import java.util.Collection;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public interface Provider<T> {
    Collection<T> provide();
}
