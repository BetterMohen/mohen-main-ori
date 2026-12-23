package com.mohen.edu.main.sync.write;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.mohen.edu.main.R;
import com.mohen.edu.main.util.FileUtil;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PaintView extends View {
    public static final String LogName = "/sdcard/info.txt";
    private static final String TAG = "MyView";
    private float _DISTANCE;
    private int color;
    private String[] deviceNames;
    private boolean isClear;
    private boolean isWriteable;
    private boolean mHasMove;
    private Paint mPaint;
    private Path mPath;
    private PathInfo mPathInfo;
    private List<PathAndPaint> mPaths;
    private float mX;
    private float mY;
    private OnDrawListener onDrawListener;
    private int stroke;
    private boolean switchWrite;

    public interface OnDrawListener {
        void end();

        void move();
    }

    private void init() {
        Log.i(TAG, "init()");
        this.mPaint.setAntiAlias(true);
        this.mPaint.setColor(this.color);
        this.mPaint.setStyle(Paint.Style.STROKE);
        this.mPaint.setStrokeWidth(this.stroke);
        this.deviceNames = getResources().getStringArray(R.array.support_devices);
    }

    public PaintView(Context context) {
        super(context);
        this.mPaths = new ArrayList();
        this.mPath = new Path();
        this.mPaint = new Paint();
        this._DISTANCE = 5.0f;
        this.color = -16777216;
        this.stroke = 2;
        this.isWriteable = true;
        this.switchWrite = true;
        this.isClear = false;
        this.mHasMove = false;
        init();
    }

    public PaintView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mPaths = new ArrayList();
        this.mPath = new Path();
        this.mPaint = new Paint();
        this._DISTANCE = 5.0f;
        this.color = -16777216;
        this.stroke = 2;
        this.isWriteable = true;
        this.switchWrite = true;
        this.isClear = false;
        this.mHasMove = false;
        init();
    }

    public PaintView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mPaths = new ArrayList();
        this.mPath = new Path();
        this.mPaint = new Paint();
        this._DISTANCE = 5.0f;
        this.color = -16777216;
        this.stroke = 2;
        this.isWriteable = true;
        this.switchWrite = true;
        this.isClear = false;
        this.mHasMove = false;
        init();
    }

    public void setOnDrawListener(OnDrawListener onDrawListener) {
        this.onDrawListener = onDrawListener;
    }

    public void setPathInfo(PathInfo pathInfo) {
        this.mPath = new Path();
        this.mPathInfo = pathInfo;
        this.mPaths = pathInfo.transfer();
        invalidate();
    }

    public void updateView(List<PathInfo.SerPath> list) {
        this.mPathInfo.updatePath(list);
        this.mPaths = this.mPathInfo.transfer();
        invalidate();
    }

    public void setColor(int i) {
        this.color = i;
    }

    public void setStroke(int i) {
        this.stroke = i;
    }

    public boolean isSwitchWrite() {
        return this.switchWrite;
    }

    public void setSwitchWrite(boolean z) {
        this.switchWrite = z;
    }

    public void clear() {
        List<PathAndPaint> list = this.mPaths;
        if (list != null) {
            list.clear();
        }
        PathInfo pathInfo = this.mPathInfo;
        if (pathInfo != null && pathInfo.mSerPaths != null) {
            this.mPathInfo.mSerPaths.clear();
        }
        this.mPath.rewind();
        invalidate();
    }

    public void write() {
        setSwitchWrite(true);
        setClear(false);
        invalidate();
    }

    public void reback() {
        int size = this.mPaths.size();
        if (size > 0) {
            int i = size - 1;
            this.mPaths.remove(i);
            PathInfo pathInfo = this.mPathInfo;
            if (pathInfo != null && pathInfo.mSerPaths != null) {
                this.mPathInfo.mSerPaths.remove(i);
            }
            this.mPath.rewind();
            invalidate();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.isWriteable) {
            return false;
        }
        String name = motionEvent.getDevice().getName();
        boolean z = false;
        for (String str : this.deviceNames) {
            if (str.equals(name)) {
                z = true;
            }
        }
        if (!z) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            Log.d("johnson", "action down");
            if (this.switchWrite) {
                this.mHasMove = false;
                this.mX = motionEvent.getX();
                this.mY = motionEvent.getY();
                this.mPaint.setColor(this.color);
                this.mPaint.setStrokeWidth(this.stroke);
                this.mPath.reset();
                this.mPath.moveTo(this.mX, this.mY);
                PathInfo pathInfo = this.mPathInfo;
                if (pathInfo != null) {
                    pathInfo.lineStart(this.mX, this.mY);
                }
                invalidate();
                return true;
            }
            this.mHasMove = false;
            return true;
        }
        if (action == 1) {
            Log.d("johnson", "action up");
            if (!this.switchWrite) {
                return true;
            }
            this.mX = motionEvent.getX();
            float y = motionEvent.getY();
            this.mY = y;
            this.mPath.lineTo(this.mX, y);
            PathInfo pathInfo2 = this.mPathInfo;
            if (pathInfo2 != null && this.mHasMove) {
                pathInfo2.lineEnd(this.mX, this.mY, this.mPaint.getColor(), (int) this.mPaint.getStrokeWidth());
            }
            this.mPaths.add(new PathAndPaint(new Path(this.mPath), new Paint(this.mPaint)));
            invalidate();
            try {
                FileUtil.writeLogToFile("/sdcard/info.txt", "action up \n");
            } catch (IOException e) {
                e.printStackTrace();
            }
            OnDrawListener onDrawListener = this.onDrawListener;
            if (onDrawListener == null) {
                return true;
            }
            onDrawListener.end();
            return true;
        }
        if (action == 2) {
            Log.d("johnson", "action move");
            if (this.switchWrite) {
                this.mHasMove = true;
                float x = motionEvent.getX();
                float y2 = motionEvent.getY();
                Path path = this.mPath;
                float f = this.mX;
                float f2 = this.mY;
                path.quadTo(f, f2, (f + x) / 2.0f, (f2 + y2) / 2.0f);
                PathInfo pathInfo3 = this.mPathInfo;
                if (pathInfo3 != null) {
                    pathInfo3.lineMove(x, y2);
                }
                this.mX = x;
                this.mY = y2;
                invalidate();
                OnDrawListener onDrawListener2 = this.onDrawListener;
                if (onDrawListener2 == null) {
                    return true;
                }
                onDrawListener2.move();
                return true;
            }
            this.mHasMove = true;
            executeEraser(motionEvent.getX(), motionEvent.getY(), this.mPathInfo);
            return true;
        }
        return super.onTouchEvent(motionEvent);
    }

    private void executeEraser(float f, float f2, PathInfo pathInfo) {
        try {
            int size = pathInfo.mSerPaths.size();
            boolean z = false;
            for (int i = 0; i < size; i++) {
                int size2 = pathInfo.mSerPaths.get(i).getmPoints().size();
                for (int i2 = 0; i2 < size2; i2++) {
                    boolean z2 = Math.abs(pathInfo.mSerPaths.get(i).getmPoints().get(i2).getX() - f) < this._DISTANCE;
                    boolean z3 = Math.abs(pathInfo.mSerPaths.get(i).getmPoints().get(i2).getY() - f2) < this._DISTANCE;
                    if (z2 && z3) {
                        pathInfo.mSerPaths.remove(i);
                        this.mPaths.remove(i);
                        size = pathInfo.mSerPaths.size();
                        z = true;
                        break;
                    }
                    if (z) {
                        break;
                    }
                }
            }
            clear();
            setClear(false);
            invalidate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.isClear) {
            canvas.drawText("", 0.0f, 0.0f, this.mPaint);
            return;
        }
        for (PathAndPaint pathAndPaint : this.mPaths) {
            canvas.drawPath(pathAndPaint.getPath(), pathAndPaint.getPaint());
        }
        if (this.switchWrite) {
            canvas.drawPath(this.mPath, this.mPaint);
        }
    }

    public void setWriteable(boolean z) {
        this.isWriteable = z;
    }

    public void setClear(boolean z) {
        this.isClear = z;
    }
}
