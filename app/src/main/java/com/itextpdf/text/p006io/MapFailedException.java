package com.itextpdf.text.p006io;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public class MapFailedException extends IOException {
    public MapFailedException(IOException iOException) {
        super(iOException.getMessage());
        initCause(iOException);
    }
}
