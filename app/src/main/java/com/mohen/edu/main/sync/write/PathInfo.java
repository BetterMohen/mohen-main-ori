package com.mohen.edu.main.sync.write;

import android.graphics.Paint;
import android.graphics.Path;
import android.util.Log;
import com.mohen.edu.main.util.FileUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.io.StreamCorruptedException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class PathInfo implements Serializable {
    private static final String TAG = "PathInfo";
    private static String mSavePath = "/sdcard/.pathinfo";
    private static final long serialVersionUID = -5568568529548959041L;
    private SerPath mCurPath;
    List<SerPath> mSerPaths = new ArrayList();

    class SerPoint implements Serializable {
        private static final long serialVersionUID = -2262755099592284491L;
        private float x;
        private float y;

        public SerPoint(float f, float f2) {
            this.x = f;
            this.y = f2;
        }

        public float getX() {
            return this.x;
        }

        public void setX(float f) {
            this.x = f;
        }

        public float getY() {
            return this.y;
        }

        public void setY(float f) {
            this.y = f;
        }
    }

    class SerPath implements Serializable {
        private static final long serialVersionUID = -900016536427010833L;
        private int mColor = -16777216;
        private int stroke = 3;
        private List<SerPoint> mPoints = new ArrayList();

        SerPath() {
        }

        public List<SerPoint> getmPoints() {
            return this.mPoints;
        }

        public void setmPoints(List<SerPoint> list) {
            this.mPoints = list;
        }
    }

    public void lineStart(float f, float f2) {
        SerPath serPath = new SerPath();
        this.mCurPath = serPath;
        serPath.mPoints.add(new SerPoint(f, f2));
    }

    public void lineMove(float f, float f2) {
        this.mCurPath.mPoints.add(new SerPoint(f, f2));
    }

    public void lineEnd(float f, float f2, int i, int i2) {
        this.mCurPath.mPoints.add(new SerPoint(f, f2));
        this.mCurPath.mColor = i;
        this.mCurPath.stroke = i2;
        this.mSerPaths.add(this.mCurPath);
    }

    public void updatePath(List<SerPath> list) {
        this.mSerPaths = list;
    }

    private PathInfo() {
    }

    private Paint transferPaint(SerPath serPath) {
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(serPath.stroke);
        paint.setColor(serPath.mColor);
        return paint;
    }

    private Path transferPath(SerPath serPath) {
        Path path = new Path();
        int size = serPath.mPoints.size();
        if (size < 3) {
            return path;
        }
        SerPoint serPoint = (SerPoint) serPath.mPoints.get(0);
        path.moveTo(serPoint.x, serPoint.y);
        float f = serPoint.x;
        float f2 = serPoint.y;
        int i = 1;
        while (true) {
            int i2 = size - 1;
            if (i < i2) {
                SerPoint serPoint2 = (SerPoint) serPath.mPoints.get(i);
                path.quadTo(f, f2, (serPoint2.x + f) / 2.0f, (serPoint2.y + f2) / 2.0f);
                f = serPoint2.x;
                f2 = serPoint2.y;
                i++;
            } else {
                SerPoint serPoint3 = (SerPoint) serPath.mPoints.get(i2);
                path.lineTo(serPoint3.x, serPoint3.y);
                return path;
            }
        }
    }

    public List<PathAndPaint> transfer() {
        ArrayList arrayList = new ArrayList();
        for (SerPath serPath : this.mSerPaths) {
            arrayList.add(new PathAndPaint(transferPath(serPath), transferPaint(serPath)));
        }
        return arrayList;
    }

    public static PathInfo load() throws Throwable {
        PathInfo pathInfo;
        Throwable th;
        ObjectInputStream objectInputStream;
        ClassNotFoundException e;
        IOException e2;
        StreamCorruptedException e3;
        FileNotFoundException e4;
        try {
            try {
                objectInputStream = new ObjectInputStream(new FileInputStream(mSavePath));
                try {
                    pathInfo = (PathInfo) objectInputStream.readObject();
                    try {
                        Log.i(TAG, "load ok, size = " + pathInfo.mSerPaths.size());
                        try {
                            objectInputStream.close();
                        } catch (IOException e5) {
                            e5.printStackTrace();
                        }
                        if (pathInfo == null) {
                            pathInfo = new PathInfo();
                        }
                    } catch (FileNotFoundException e6) {
                        e4 = e6;
                        e4.printStackTrace();
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        if (pathInfo == null) {
                            pathInfo = new PathInfo();
                        }
                    } catch (StreamCorruptedException e8) {
                        e3 = e8;
                        e3.printStackTrace();
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e9) {
                                e9.printStackTrace();
                            }
                        }
                        if (pathInfo == null) {
                            pathInfo = new PathInfo();
                        }
                    } catch (IOException e10) {
                        e2 = e10;
                        e2.printStackTrace();
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        if (pathInfo == null) {
                            pathInfo = new PathInfo();
                        }
                    } catch (ClassNotFoundException e12) {
                        e = e12;
                        e.printStackTrace();
                        if (objectInputStream != null) {
                            try {
                                objectInputStream.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (pathInfo == null) {
                            pathInfo = new PathInfo();
                        }
                    }
                } catch (FileNotFoundException e14) {
                    pathInfo = null;
                    e4 = e14;
                } catch (StreamCorruptedException e15) {
                    pathInfo = null;
                    e3 = e15;
                } catch (IOException e16) {
                    pathInfo = null;
                    e2 = e16;
                } catch (ClassNotFoundException e17) {
                    pathInfo = null;
                    e = e17;
                } catch (Throwable th2) {
                    pathInfo = null;
                    th = th2;
                    if (objectInputStream != null) {
                        try {
                            objectInputStream.close();
                        } catch (IOException e18) {
                            e18.printStackTrace();
                        }
                    }
                    if (pathInfo != null) {
                        throw th;
                    }
                    new PathInfo();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (FileNotFoundException e19) {
            pathInfo = null;
            e4 = e19;
            objectInputStream = null;
        } catch (StreamCorruptedException e20) {
            pathInfo = null;
            e3 = e20;
            objectInputStream = null;
        } catch (IOException e21) {
            pathInfo = null;
            e2 = e21;
            objectInputStream = null;
        } catch (ClassNotFoundException e22) {
            pathInfo = null;
            e = e22;
            objectInputStream = null;
        } catch (Throwable th4) {
            pathInfo = null;
            th = th4;
            objectInputStream = null;
        }
        return pathInfo;
    }

    public void save() throws Throwable {
        ObjectOutputStream objectOutputStream;
        IOException e;
        FileNotFoundException e2;
        try {
            try {
                try {
                    objectOutputStream = new ObjectOutputStream(new FileOutputStream(new File(mSavePath)));
                    try {
                        objectOutputStream.writeObject(this);
                        Log.i(TAG, "save ok, size = " + this.mSerPaths.size());
                        objectOutputStream.close();
                    } catch (FileNotFoundException e3) {
                        e2 = e3;
                        e2.printStackTrace();
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                    } catch (IOException e4) {
                        e = e4;
                        e.printStackTrace();
                        if (objectOutputStream != null) {
                            objectOutputStream.close();
                        }
                    }
                } catch (IOException e5) {
                    e5.printStackTrace();
                }
            } catch (FileNotFoundException e6) {
                objectOutputStream = null;
                e2 = e6;
            } catch (IOException e7) {
                objectOutputStream = null;
                e = e7;
            } catch (Throwable th) {
                objectOutputStream = null;
                th = th;
                if (objectOutputStream != null) {
                    try {
                        objectOutputStream.close();
                    } catch (IOException e8) {
                        e8.printStackTrace();
                    }
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public void save(byte[] bArr) {
        FileUtil.saveByteToFile(bArr, mSavePath);
    }

    public byte[] serialize() {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] byteArray = null;
        try {
            ObjectOutputStream objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            objectOutputStream.writeObject(this.mSerPaths);
            objectOutputStream.flush();
            byteArray = byteArrayOutputStream.toByteArray();
            objectOutputStream.close();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e) {
            e.printStackTrace();
            return byteArray;
        }
    }

    public List<SerPath> parser(byte[] bArr) {
        Object object;
        try {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream = new ObjectInputStream(byteArrayInputStream);
            object = objectInputStream.readObject();
            try {
                objectInputStream.close();
                byteArrayInputStream.close();
            } catch (IOException e) {
                e = e;
                e.printStackTrace();
            } catch (ClassNotFoundException e2) {
                e = e2;
                e.printStackTrace();
            } catch (Exception e3) {
                e = e3;
                e.printStackTrace();
            }
        } catch (IOException e4) {
            e = e4;
            object = null;
        } catch (ClassNotFoundException e5) {
            e = e5;
            object = null;
        } catch (Exception e6) {
            e = e6;
            object = null;
        }
        if (object instanceof List) {
            return (List) object;
        }
        return null;
    }

    public void clean() {
        File file = new File(mSavePath);
        if (file.exists()) {
            file.delete();
        }
        this.mSerPaths = new ArrayList();
    }
}
