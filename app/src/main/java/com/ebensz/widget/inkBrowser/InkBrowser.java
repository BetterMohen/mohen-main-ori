package com.ebensz.widget.inkBrowser;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Stroke;
import android.os.SystemClock;
import android.util.Log;
import com.ebensz.util.Helper;
import com.ebensz.widget.inkBrowser.bridge.BridgeContext;
import com.ebensz.widget.inkBrowser.bridge.GVTBuilder;
import com.ebensz.widget.inkBrowser.bridge.InkBridgeExtension;
import com.ebensz.widget.inkBrowser.dom.Document;
import com.ebensz.widget.inkBrowser.dom.DocumentBuilder;
import com.ebensz.widget.inkBrowser.dom.Element;
import com.ebensz.widget.inkBrowser.dom.Node;
import com.ebensz.widget.inkBrowser.dom.Value;
import com.ebensz.widget.inkBrowser.gvt.GraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.RootGraphicsNode;
import com.ebensz.widget.inkBrowser.gvt.StrokeNode;
import com.ebensz.widget.inkBrowser.hand.HandDocumentBuilder;
import com.ebensz.widget.inkBrowser.hand.HandElementImpl;
import com.ebensz.widget.inkBrowser.isf.IsfDocumentBuilder;
import com.ebensz.widget.inkBrowser.isf.IsfElementImpl;
import com.ebensz.widget.inkBrowser.isf.Strokes;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Vector;
import org.xml.sax.SAXException;

/* JADX INFO: loaded from: classes.dex */
public class InkBrowser {
    protected static final int DIRTY_CANVAS = 4;
    protected static final int DIRTY_MASK = 7;
    protected static final int DIRTY_SCALE = 2;
    protected static final int DIRTY_TRANSFORM = 1;
    protected Bitmap mCacheBitmap;
    private Canvas mCacheCanvas;
    protected int mDirtyFlag;
    private DocumentBuilder mDocumentBuilder;
    protected RootGraphicsNode mGVTTree;
    private IsfDocumentBuilder mIsfDocumentBuilder;
    private int mTopSaveCount;
    protected GVTBuilder mBuilder = new GVTBuilder();
    protected BridgeContext mBridgeContext = new BridgeContext();
    protected int mCanvasLeft = 0;
    protected int mCanvasTop = 0;
    protected int mCanvasWidth = 0;
    protected int mCanvasHeight = 0;
    protected float mScaleX = 1.0f;
    protected float mScaleY = 1.0f;
    protected Matrix mViewTransform = new Matrix();
    protected Matrix mScreen2Doc = new Matrix();

    public int getHandwriting(RectF rectF, int[] iArr) {
        return 0;
    }

    public byte[] getPartPicture(Rect rect) {
        return null;
    }

    public boolean isOpaque() {
        return false;
    }

    public void init() {
        this.mBridgeContext.setReadOnly(false);
        this.mBridgeContext.setBridgeExtension(new InkBridgeExtension());
    }

    public void setStrokes(Strokes[] strokesArr) {
        Document documentNewDocument;
        IsfDocumentBuilder isfDocumentBuilder = getIsfDocumentBuilder();
        try {
            documentNewDocument = isfDocumentBuilder.parse(strokesArr);
        } catch (SAXException e) {
            e.printStackTrace();
            documentNewDocument = isfDocumentBuilder.newDocument();
        }
        RootGraphicsNode rootGraphicsNodeBuild = this.mBuilder.build(this.mBridgeContext, documentNewDocument);
        this.mGVTTree = rootGraphicsNodeBuild;
        rootGraphicsNodeBuild.getSVGNode().setCanvasRect(0.0f, 0.0f, this.mCanvasWidth, this.mCanvasHeight);
        this.mGVTTree.invalidate();
    }

    public StrokeNode parseStroke(Strokes strokes) {
        Element element;
        try {
            element = getIsfDocumentBuilder().parse(strokes);
        } catch (SAXException e) {
            e.printStackTrace();
            element = null;
        }
        return (StrokeNode) this.mBuilder.build(this.mBridgeContext, element);
    }

    public RootGraphicsNode getGVTTree() {
        return this.mGVTTree;
    }

    public Strokes serializeStroke(StrokeNode strokeNode) {
        IsfElementImpl isfElementImpl = (IsfElementImpl) this.mBridgeContext.getElement(strokeNode);
        if (isfElementImpl == null) {
            isfElementImpl = new IsfElementImpl(null, 33);
        }
        this.mBuilder.buildSingleElement(this.mBridgeContext, strokeNode, isfElementImpl);
        return isfElementImpl.getStrokes();
    }

    public Strokes[] getStrokes() {
        return getIsfDocumentBuilder().write(this.mBridgeContext.getDocument());
    }

    public List<float[]> getAllStrokePoints() {
        Document document = this.mBridgeContext.getDocument();
        Vector<float[]> vector = new Vector<>(200);
        getStrokePoint(document.getDocumentElement(), vector);
        return vector;
    }

    private void getStrokePoint(Node node, Vector<float[]> vector) {
        if (node instanceof HandElementImpl) {
            HandElementImpl handElementImpl = (HandElementImpl) node;
            if (handElementImpl.getLocalName() == 33) {
                for (Map.Entry<Integer, Value> entry : handElementImpl.getAttributes().entrySet()) {
                    if (entry.getKey().intValue() == 8) {
                        int intValue = entry.getValue().getIntValue();
                        Stroke stroke = new Stroke();
                        stroke.setStrokeData(intValue);
                        vector.add(stroke.getPoints());
                        return;
                    }
                }
            }
            for (Node firstChild = handElementImpl.getFirstChild(); firstChild != null; firstChild = firstChild.getNextSibling()) {
                getStrokePoint(firstChild, vector);
            }
        }
    }

    public void newDocument(float f, float f2) {
        RootGraphicsNode rootGraphicsNodeBuildBlank = this.mBuilder.buildBlank(this.mBridgeContext, getDocumentBuilder().newDocument(), f, f2);
        this.mGVTTree = rootGraphicsNodeBuildBlank;
        rootGraphicsNodeBuildBlank.invalidate();
        Log.i("xxxx", "newDocument.................");
    }

    public void parse(byte[] bArr) {
        Document documentNewDocument;
        Objects.requireNonNull(bArr);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        DocumentBuilder documentBuilder = getDocumentBuilder();
        try {
            documentNewDocument = documentBuilder.parse(bArr);
        } catch (SAXException e) {
            e.printStackTrace();
            documentNewDocument = documentBuilder.newDocument();
        }
        RootGraphicsNode rootGraphicsNodeBuild = this.mBuilder.build(this.mBridgeContext, documentNewDocument);
        this.mGVTTree = rootGraphicsNodeBuild;
        rootGraphicsNodeBuild.invalidate();
        Log.v("InkBrowser", "parse: " + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
    }

    public byte[] serialize() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        byte[] bArrWrite = getDocumentBuilder().write(this.mBridgeContext.getDocument());
        Log.v("SVGBrowser", "serialize:" + (SystemClock.elapsedRealtime() - jElapsedRealtime) + "ms");
        return bArrWrite;
    }

    public boolean isReady() {
        RootGraphicsNode rootGraphicsNode = this.mGVTTree;
        return (rootGraphicsNode == null || rootGraphicsNode.getSVGNode() == null) ? false : true;
    }

    public boolean isDocumentEmpty() {
        return this.mGVTTree.getSVGNode().isEmpty();
    }

    public void updateBitmap() {
        Canvas cacheCanvas = getCacheCanvas();
        RootGraphicsNode rootGraphicsNode = this.mGVTTree;
        if (rootGraphicsNode == null || cacheCanvas == null) {
            return;
        }
        rootGraphicsNode.paint(cacheCanvas);
    }

    public Bitmap getBitmap(Rect rect) {
        updateBitmap();
        if (rect == null) {
            rect = new Rect(0, 0, this.mCanvasWidth, this.mCanvasHeight);
        }
        return Bitmap.createBitmap(this.mCacheBitmap, rect.left, rect.top, rect.width(), rect.height());
    }

    public byte[] getThumbnail(int i, int i2) {
        updateBitmap();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        RectF documentRectF = getDocumentRectF();
        canvas.scale(i / documentRectF.width(), i2 / documentRectF.height());
        this.mGVTTree.invalidate();
        this.mGVTTree.paint(canvas);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmapCreateBitmap.compress(Bitmap.CompressFormat.PNG, 80, byteArrayOutputStream);
        bitmapCreateBitmap.recycle();
        return byteArrayOutputStream.toByteArray();
    }

    public RectF getContentBounds() {
        RectF globalBounds = this.mGVTTree.getGlobalBounds();
        if (globalBounds == null) {
            return new RectF();
        }
        globalBounds.intersect(getDocumentRectF());
        return globalBounds;
    }

    public DocumentBuilder getDocumentBuilder() {
        if (this.mDocumentBuilder == null) {
            this.mDocumentBuilder = new HandDocumentBuilder();
        }
        return this.mDocumentBuilder;
    }

    public IsfDocumentBuilder getIsfDocumentBuilder() {
        if (this.mIsfDocumentBuilder == null) {
            this.mIsfDocumentBuilder = new IsfDocumentBuilder();
        }
        return this.mIsfDocumentBuilder;
    }

    public void setDocumentBuilder(DocumentBuilder documentBuilder) {
        this.mDocumentBuilder = documentBuilder;
    }

    public void updateShapeNode(GraphicsNode graphicsNode) {
        int i = graphicsNode.mStatus;
        if (i == 1) {
            this.mGVTTree.getSVGNode().add(graphicsNode);
            this.mGVTTree.invalidateOnlyANode(graphicsNode);
            graphicsNode.mStatus = 0;
        } else if (i == 2) {
            graphicsNode.invalidate();
            graphicsNode.mStatus = 0;
        } else if (i == 3) {
            graphicsNode.invalidate();
            this.mGVTTree.getSVGNode().remove(graphicsNode);
            graphicsNode.mStatus = 4;
        } else {
            if (i != 5) {
                return;
            }
            this.mGVTTree.getSVGNode().moveToEnd(graphicsNode);
            graphicsNode.invalidate();
            graphicsNode.mStatus = 0;
        }
    }

    public void showShapeNode(GraphicsNode graphicsNode, boolean z) {
        graphicsNode.setVisible(z);
        graphicsNode.invalidate();
    }

    public GraphicsNode getShapeNode(PointF pointF) {
        PointF pointF2 = new PointF();
        Helper.transform(getScreen2DocTransform(), pointF, pointF2);
        return this.mGVTTree.getNode(pointF2);
    }

    public ArrayList<GraphicsNode> getShapeNodes(RectF rectF) {
        ArrayList<GraphicsNode> arrayList = new ArrayList<>();
        RectF rectF2 = new RectF(rectF);
        getScreen2DocTransform().mapRect(rectF2);
        if (arrayList.isEmpty()) {
            this.mGVTTree.getNodesMostlyInArea(rectF2, arrayList);
        }
        return arrayList;
    }

    public ArrayList<GraphicsNode> getIntersectingNodes(Path path, float f) {
        Path path2 = new Path();
        path.transform(getScreen2DocTransform(), path2);
        Paint paint = new Paint();
        paint.setStrokeWidth(f);
        paint.setStyle(Paint.Style.STROKE);
        Path path3 = new Path();
        paint.getFillPath(path2, path3);
        RectF canvasRect = this.mGVTTree.getSVGNode().getCanvasRect();
        Rect rect = new Rect();
        canvasRect.roundOut(rect);
        Region region = new Region(rect);
        region.setPath(path3, region);
        ArrayList<GraphicsNode> arrayList = new ArrayList<>();
        this.mGVTTree.getIntersectingNodes(region, arrayList);
        return arrayList;
    }

    public void dispose() {
        this.mCacheCanvas = null;
        Bitmap bitmap = this.mCacheBitmap;
        if (bitmap != null) {
            bitmap.recycle();
            this.mCacheBitmap = null;
        }
    }

    public void setCanvasSize(int i, int i2) {
        Bitmap.Config config;
        if (i == this.mCanvasWidth && i2 == this.mCanvasHeight) {
            return;
        }
        Bitmap bitmap = this.mCacheBitmap;
        if (bitmap != null) {
            bitmap.recycle();
        }
        if (isOpaque()) {
            config = Bitmap.Config.RGB_565;
        } else {
            config = Bitmap.Config.ARGB_8888;
        }
        this.mCacheBitmap = Bitmap.createBitmap(i, i2, config);
        Canvas canvas = new Canvas(this.mCacheBitmap);
        this.mCacheCanvas = canvas;
        this.mTopSaveCount = canvas.save();
        this.mCanvasWidth = i;
        this.mCanvasHeight = i2;
        this.mDirtyFlag |= 7;
        RootGraphicsNode rootGraphicsNode = this.mGVTTree;
        if (rootGraphicsNode != null) {
            rootGraphicsNode.getSVGNode().setCanvasRect(0.0f, 0.0f, i, i2);
            this.mGVTTree.invalidate();
        }
    }

    private Canvas getCacheCanvas() {
        Canvas canvas = this.mCacheCanvas;
        if (canvas != null && (this.mDirtyFlag & 4) != 0) {
            canvas.restoreToCount(this.mTopSaveCount);
            this.mTopSaveCount = canvas.save();
            computeScale();
            canvas.scale(this.mScaleX, this.mScaleY);
            this.mDirtyFlag &= -5;
        }
        return canvas;
    }

    public void draw(Canvas canvas) {
        if (this.mGVTTree == null || this.mCacheBitmap == null) {
            return;
        }
        updateBitmap();
        canvas.drawBitmap(this.mCacheBitmap, this.mCanvasLeft, this.mCanvasTop, (Paint) null);
    }

    public void setDocumentRectF(RectF rectF) {
        this.mGVTTree.getSVGNode().setCanvasRect(rectF);
        this.mGVTTree.invalidate();
        this.mDirtyFlag |= 7;
    }

    public RectF getDocumentRectF() {
        return this.mGVTTree.getSVGNode().getCanvasRect();
    }

    public RectF getCanvasRectF() {
        return new RectF(0.0f, 0.0f, this.mCanvasWidth, this.mCanvasHeight);
    }

    private void computeScale() {
        RootGraphicsNode rootGraphicsNode;
        if ((this.mDirtyFlag & 2) == 0 || (rootGraphicsNode = this.mGVTTree) == null) {
            return;
        }
        RectF canvasRect = rootGraphicsNode.getSVGNode().getCanvasRect();
        this.mScaleX = this.mCanvasWidth / canvasRect.width();
        this.mScaleY = this.mCanvasHeight / canvasRect.height();
        this.mDirtyFlag &= -3;
        Log.i("InkBrowser", "X=" + this.mScaleX + " Y=" + this.mScaleY + canvasRect);
    }

    public void copyScale(PointF pointF) {
        computeScale();
        pointF.x = this.mScaleX;
        pointF.y = this.mScaleY;
    }

    public void copyViewTransform(Matrix matrix) {
        matrix.set(getViewTransform());
    }

    public Matrix getViewTransform() {
        Matrix matrix = this.mViewTransform;
        if ((this.mDirtyFlag & 1) != 0 && this.mGVTTree != null) {
            matrix.setTranslate(-this.mCanvasLeft, -this.mCanvasTop);
            computeScale();
            matrix.postScale(this.mScaleX, this.mScaleY);
            matrix.invert(this.mScreen2Doc);
            this.mDirtyFlag &= -2;
        }
        return matrix;
    }

    public Matrix getScreen2DocTransform() {
        getViewTransform();
        return this.mScreen2Doc;
    }

    public void scrollTo(int i, int i2) {
        computeScale();
        int iRound = Math.round(i / this.mScaleX);
        int iRound2 = Math.round(i2 / this.mScaleY);
        if (iRound == this.mCanvasLeft && iRound2 == this.mCanvasTop) {
            return;
        }
        this.mCanvasLeft = iRound;
        this.mCanvasTop = iRound2;
        this.mDirtyFlag |= 1;
    }
}
