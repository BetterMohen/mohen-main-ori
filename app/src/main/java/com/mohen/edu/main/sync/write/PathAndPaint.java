package com.mohen.edu.main.sync.write;

import android.graphics.Paint;
import android.graphics.Path;

/* JADX INFO: loaded from: classes2.dex */
public class PathAndPaint {
    private Paint mPaint;
    private Path mPath;

    public PathAndPaint(Path path, Paint paint) {
        this.mPath = path;
        this.mPaint = paint;
    }

    public Path getPath() {
        return this.mPath;
    }

    public Paint getPaint() {
        return this.mPaint;
    }
}
