package com.ebensz.util;

import android.graphics.Path;
import android.graphics.Stroke;

/* JADX INFO: loaded from: classes.dex */
public class StrokeTool {
    public static final int PEN_TIP_BALLPOINT = 1;
    public static final int PEN_TIP_FOUNTAIN = 0;
    public static final int kClose_Verb = 4;
    public static final int kCubic_Verb = 3;
    public static final int kLine_Verb = 1;
    public static final int kMove_Verb = 0;
    public static final int kQuad_Verb = 2;
    private Stroke mStroke;

    public StrokeTool() {
        this.mStroke = new Stroke();
    }

    public StrokeTool(float f) {
        this.mStroke = new Stroke(f);
    }

    public void setWidth(float f) {
        this.mStroke.setWidth(f);
    }

    public void setPentip(int i) {
        this.mStroke.setPentip(i);
    }

    public void moveTo(float f, float f2, float f3) {
        this.mStroke.moveTo(f, f2, f3);
    }

    public void lineTo(float f, float f2, float f3) {
        this.mStroke.lineTo(f, f2, f3);
    }

    public void reset() {
        this.mStroke.reset();
    }

    public void rewind() {
        this.mStroke.rewind();
    }

    public boolean isEmpty() {
        return this.mStroke.isEmpty();
    }

    public void getPath(Path path) {
        this.mStroke.getPath(path);
    }

    public int getStrokeData() {
        return this.mStroke.getStrokeData();
    }

    public void setStrokeData(int i) {
        this.mStroke.setStrokeData(i);
    }

    public int getPointCount() {
        return this.mStroke.getPointCount();
    }

    public float[] getPoints() {
        return this.mStroke.getPoints();
    }

    public float[] getPressure() {
        return this.mStroke.getPressure();
    }

    public static int newPathData() {
        return Stroke.newPathData();
    }

    public static void releasePathData(int i) {
        Stroke.releasePathData(i);
    }

    public static void clearPathData(int i) {
        Stroke.clearPathData(i);
    }

    public static void getPathData(Path path, int i) {
        Stroke.getPathData(path, i);
    }

    public static void setPathData(Path path, int i) {
        Stroke.setPathData(path, i);
    }

    public static float[] getPathPoints(Path path) {
        return Stroke.getPathPoints(path);
    }

    public static int getPathPointsCount(Path path) {
        return Stroke.getPathPointsCount(path);
    }

    public static float[] getPathPoints(Path path, float[] fArr) {
        return Stroke.getPathPoints(path, fArr);
    }

    public static byte[] getPathVerbs(Path path) {
        return Stroke.getPathVerbs(path);
    }

    public static int getPathVerbsCount(Path path) {
        return Stroke.getPathVerbsCount(path);
    }

    public static byte[] getPathVerbs(Path path, byte[] bArr) {
        return Stroke.getPathVerbs(path, bArr);
    }

    public static Path createPath(float[] fArr, byte[] bArr) {
        return Stroke.createPath(fArr, bArr);
    }

    public static Path createPath(float[] fArr, int i, int i2, byte[] bArr, int i3, int i4) {
        return Stroke.createPath(fArr, i, i2, bArr, i3, i4);
    }
}
