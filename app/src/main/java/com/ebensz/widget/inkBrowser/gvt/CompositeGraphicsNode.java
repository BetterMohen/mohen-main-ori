package com.ebensz.widget.inkBrowser.gvt;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import com.ebensz.util.HaltingThread;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public class CompositeGraphicsNode extends GraphicsNode implements List {
    public static final boolean DEBUG = false;
    private static final int DIRTY_PRIMITIVE_BOUNDS = 65536;
    public static final String TAG = "CompositeGraphicsNode";
    protected GraphicsNode[] children;
    protected int count;
    private RectF mPrimitiveBounds;
    private Rect mTempRect;
    private RectF mTempRectF;
    protected int modCount;

    public List<GraphicsNode> getChildren() {
        return this;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getGeometryBounds() {
        return null;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public int getNodeType() {
        return 5;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public Path getOutline() {
        return null;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getTransformedGeometryBounds(Matrix matrix) {
        return null;
    }

    public void fireNodeAdditionEvent(GraphicsNode graphicsNode) {
        if (this.mEventListener != null) {
            MutationEvent mutationEvent = new MutationEvent();
            mutationEvent.initMutationEvent(this, 0, 0, graphicsNode);
            this.mEventListener.onMutation(mutationEvent);
        }
    }

    public void fireNodeRemovalEvent(GraphicsNode graphicsNode) {
        if (this.mEventListener != null) {
            MutationEvent mutationEvent = new MutationEvent();
            mutationEvent.initMutationEvent(this, 1, 0, graphicsNode);
            this.mEventListener.onMutation(mutationEvent);
        }
    }

    public void fireNodeModificationsEvent(GraphicsNode graphicsNode) {
        if (this.mEventListener != null) {
            MutationEvent mutationEvent = new MutationEvent();
            mutationEvent.initMutationEvent(this, 2, 0, graphicsNode);
            this.mEventListener.onMutation(mutationEvent);
        }
    }

    public final void invalidateChild(GraphicsNode graphicsNode, RectF rectF) {
        CompositeGraphicsNode compositeGraphicsNodeInvalidateChildInParent = this;
        do {
            compositeGraphicsNodeInvalidateChildInParent = compositeGraphicsNodeInvalidateChildInParent.invalidateChildInParent(rectF);
        } while (compositeGraphicsNodeInvalidateChildInParent != null);
    }

    public CompositeGraphicsNode invalidateChildInParent(RectF rectF) {
        if (!isVisible() || !rectF.intersect(getBounds())) {
            return null;
        }
        if (this.mTransform != null) {
            this.mTransform.mapRect(rectF);
        }
        return this.mParent;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public void primitivePaint(Canvas canvas) {
        if (this.count == 0) {
            return;
        }
        for (int i = 0; i < this.count && !HaltingThread.hasBeenHalted(); i++) {
            GraphicsNode graphicsNode = this.children[i];
            if (graphicsNode != null) {
                graphicsNode.paint(canvas);
            }
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void invalidateGeometryCache() {
        super.invalidateGeometryCache();
        this.mDirtyFlags |= 65536;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getPrimitiveBounds() {
        if (this.count == 0) {
            return null;
        }
        if ((this.mDirtyFlags & 65536) != 0) {
            if (this.mPrimitiveBounds == null) {
                this.mPrimitiveBounds = new RectF();
            }
            this.mDirtyFlags &= -65537;
            for (int i = 0; i < this.count; i++) {
                RectF transformedBounds = this.children[i].getTransformedBounds(null);
                if (transformedBounds != null) {
                    if ((this.mDirtyFlags & 65536) != 0) {
                        return null;
                    }
                    this.mPrimitiveBounds.union(transformedBounds);
                }
                if ((i & 15) == 0 && HaltingThread.hasBeenHalted()) {
                    break;
                }
            }
            if (HaltingThread.hasBeenHalted()) {
                invalidateGeometryCache();
                return null;
            }
        }
        return this.mPrimitiveBounds;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public RectF getTransformedPrimitiveBounds(Matrix matrix) {
        RectF tempRectF = getTempRectF();
        if (this.mTransform != null) {
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preConcat(this.mTransform);
            matrix = matrix2;
        }
        if (matrix != null && !matrix.rectStaysRect()) {
            for (int i = 0; i < this.count; i++) {
                RectF transformedBounds = this.children[i].getTransformedBounds(matrix);
                if (transformedBounds != null) {
                    tempRectF.union(transformedBounds);
                }
            }
        } else if (matrix == null) {
            tempRectF.set(getPrimitiveBounds());
        } else {
            matrix.mapRect(tempRectF, getPrimitiveBounds());
        }
        return tempRectF;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public GraphicsNode getNode(PointF pointF) {
        if (this.count <= 0 || !isVisible()) {
            return null;
        }
        Region region = getRegion();
        if (region != null && !region.contains((int) pointF.x, (int) pointF.y)) {
            return null;
        }
        for (int i = this.count - 1; i >= 0; i--) {
            GraphicsNode node = this.children[i].getNode(pointF);
            if (node != null) {
                return node;
            }
        }
        return null;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public void getNodesEntirelyInArea(RectF rectF, ArrayList<GraphicsNode> arrayList) {
        if (this.count <= 0) {
            return;
        }
        RectF globalBounds = getGlobalBounds();
        if (globalBounds != null) {
            if (!RectF.intersects(rectF, globalBounds)) {
                return;
            }
            if (rectF.contains(globalBounds)) {
                getAllNodes(arrayList);
                return;
            }
        }
        for (int i = 0; i < this.count; i++) {
            this.children[i].getNodesEntirelyInArea(rectF, arrayList);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public void getNodesMostlyInArea(RectF rectF, ArrayList<GraphicsNode> arrayList) {
        if (this.count <= 0) {
            return;
        }
        RectF globalBounds = getGlobalBounds();
        if (globalBounds != null) {
            if (!RectF.intersects(rectF, globalBounds)) {
                return;
            }
            if (rectF.contains(globalBounds)) {
                getAllNodes(arrayList);
                return;
            }
        }
        for (int i = 0; i < this.count; i++) {
            this.children[i].getNodesMostlyInArea(rectF, arrayList);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    public void getIntersectingNodes(Region region, ArrayList<GraphicsNode> arrayList) {
        if (this.count <= 0) {
            return;
        }
        RectF globalBounds = getGlobalBounds();
        if (globalBounds != null) {
            Rect tempRect = getTempRect();
            globalBounds.roundOut(tempRect);
            if (!region.op(tempRect, Region.Op.INTERSECT)) {
                return;
            }
            if (region.quickContains(tempRect)) {
                arrayList.addAll(Arrays.asList(this.children));
                return;
            }
        }
        for (int i = 0; i < this.count; i++) {
            this.children[i].getIntersectingNodes(region, arrayList);
        }
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void getAllNodes(ArrayList<GraphicsNode> arrayList) {
        for (int i = 0; i < this.count; i++) {
            this.children[i].getAllNodes(arrayList);
        }
    }

    private Rect getTempRect() {
        if (this.mTempRect == null) {
            this.mTempRect = new Rect();
        }
        return this.mTempRect;
    }

    private RectF getTempRectF() {
        if (this.mTempRectF == null) {
            this.mTempRectF = new RectF();
        }
        return this.mTempRectF;
    }

    @Override // com.ebensz.widget.inkBrowser.gvt.GraphicsNode
    protected void setRoot(RootGraphicsNode rootGraphicsNode) {
        super.setRoot(rootGraphicsNode);
        for (int i = 0; i < this.count; i++) {
            this.children[i].setRoot(rootGraphicsNode);
        }
    }

    @Override // java.util.List, java.util.Collection
    public int size() {
        return this.count;
    }

    @Override // java.util.List, java.util.Collection
    public boolean isEmpty() {
        return this.count == 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public Iterator iterator() {
        Itr itr = null;
        return new Itr(this, itr, itr);
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray() {
        int i = this.count;
        GraphicsNode[] graphicsNodeArr = new GraphicsNode[i];
        System.arraycopy(this.children, 0, graphicsNodeArr, 0, i);
        return graphicsNodeArr;
    }

    @Override // java.util.List, java.util.Collection
    public Object[] toArray(Object[] objArr) {
        int length = objArr.length;
        int i = this.count;
        if (length < i) {
            objArr = new GraphicsNode[i];
        }
        System.arraycopy(this.children, 0, objArr, 0, i);
        int length2 = objArr.length;
        int i2 = this.count;
        if (length2 > i2) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.List
    public Object get(int i) {
        checkRange(i);
        return this.children[i];
    }

    @Override // java.util.List
    public Object set(int i, Object obj) {
        if (!(obj instanceof GraphicsNode)) {
            throw new IllegalArgumentException(obj + " is not a GraphicsNode");
        }
        checkRange(i);
        GraphicsNode graphicsNode = (GraphicsNode) obj;
        if (graphicsNode.getParent() != null) {
            graphicsNode.getParent().getChildren().remove(graphicsNode);
        }
        GraphicsNode[] graphicsNodeArr = this.children;
        GraphicsNode graphicsNode2 = graphicsNodeArr[i];
        graphicsNodeArr[i] = graphicsNode;
        graphicsNode.setParent(this);
        graphicsNode2.setParent(null);
        graphicsNode.setRoot(getRoot());
        graphicsNode2.setRoot(null);
        invalidateGeometryCache();
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean add(Object obj) {
        if (!(obj instanceof GraphicsNode)) {
            throw new IllegalArgumentException(obj + " is not a GraphicsNode");
        }
        GraphicsNode graphicsNode = (GraphicsNode) obj;
        if (tryReplaceGraphicsNode(graphicsNode)) {
            return true;
        }
        if (graphicsNode.getParent() != null) {
            graphicsNode.getParent().getChildren().remove(graphicsNode);
        }
        ensureCapacity(this.count + 1);
        GraphicsNode[] graphicsNodeArr = this.children;
        int i = this.count;
        this.count = i + 1;
        graphicsNodeArr[i] = graphicsNode;
        graphicsNode.setParent(this);
        graphicsNode.setRoot(getRoot());
        invalidateGeometryCache();
        fireNodeAdditionEvent(graphicsNode);
        return true;
    }

    public void moveToEnd(GraphicsNode graphicsNode) {
        int i;
        if (graphicsNode.getParent() != this) {
            throw new IllegalArgumentException(graphicsNode + " is not a child GraphicsNode");
        }
        if (this.children != null && this.count > 0) {
            int i2 = 0;
            while (graphicsNode != this.children[i2] && i2 < this.count) {
                i2++;
            }
            if (i2 < this.count) {
                while (true) {
                    i2++;
                    i = this.count;
                    if (i2 >= i) {
                        break;
                    }
                    GraphicsNode[] graphicsNodeArr = this.children;
                    graphicsNodeArr[i2 - 1] = graphicsNodeArr[i2];
                }
                this.children[i - 1] = graphicsNode;
            }
        }
        fireNodeModificationsEvent(graphicsNode);
    }

    private boolean tryReplaceGraphicsNode(GraphicsNode graphicsNode) {
        if (this.children != null) {
            for (int i = 0; i < this.count; i++) {
                if (this.children[i] == graphicsNode) {
                    graphicsNode.setParent(this);
                    graphicsNode.setRoot(getRoot());
                    invalidateGeometryCache();
                    fireNodeModificationsEvent(graphicsNode);
                    return true;
                }
            }
        }
        return false;
    }

    @Override // java.util.List
    public void add(int i, Object obj) {
        if (!(obj instanceof GraphicsNode)) {
            throw new IllegalArgumentException(obj + " is not a GraphicsNode");
        }
        if (i > this.count || i < 0) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + this.count);
        }
        GraphicsNode graphicsNode = (GraphicsNode) obj;
        if (graphicsNode.getParent() != null) {
            graphicsNode.getParent().getChildren().remove(graphicsNode);
        }
        ensureCapacity(this.count + 1);
        GraphicsNode[] graphicsNodeArr = this.children;
        System.arraycopy(graphicsNodeArr, i, graphicsNodeArr, i + 1, this.count - i);
        this.children[i] = graphicsNode;
        this.count++;
        graphicsNode.setParent(this);
        graphicsNode.setRoot(getRoot());
        invalidateGeometryCache();
        fireNodeAdditionEvent(graphicsNode);
    }

    @Override // java.util.List, java.util.Collection
    public boolean addAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List
    public boolean addAll(int i, Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean remove(Object obj) {
        if (!(obj instanceof GraphicsNode)) {
            throw new IllegalArgumentException(obj + " is not a GraphicsNode");
        }
        GraphicsNode graphicsNode = (GraphicsNode) obj;
        int i = 0;
        if (graphicsNode.getParent() != this) {
            return false;
        }
        while (graphicsNode != this.children[i]) {
            i++;
        }
        remove(i);
        return true;
    }

    @Override // java.util.List
    public Object remove(int i) {
        checkRange(i);
        GraphicsNode[] graphicsNodeArr = this.children;
        GraphicsNode graphicsNode = graphicsNodeArr[i];
        this.modCount++;
        int i2 = (this.count - i) - 1;
        if (i2 > 0) {
            System.arraycopy(graphicsNodeArr, i + 1, graphicsNodeArr, i, i2);
        }
        GraphicsNode[] graphicsNodeArr2 = this.children;
        int i3 = this.count - 1;
        this.count = i3;
        graphicsNodeArr2[i3] = null;
        if (i3 == 0) {
            this.children = null;
        }
        graphicsNode.setParent(null);
        graphicsNode.setRoot(null);
        invalidateGeometryCache();
        fireNodeRemovalEvent(graphicsNode);
        return graphicsNode;
    }

    @Override // java.util.List, java.util.Collection
    public boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.List, java.util.Collection
    public void clear() {
        this.count = 0;
        this.modCount = 0;
    }

    @Override // java.util.List, java.util.Collection
    public boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public int indexOf(Object obj) {
        if (obj != null && (obj instanceof GraphicsNode) && ((GraphicsNode) obj).getParent() == this) {
            int i = this.count;
            GraphicsNode[] graphicsNodeArr = this.children;
            for (int i2 = 0; i2 < i; i2++) {
                if (obj == graphicsNodeArr[i2]) {
                    return i2;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public int lastIndexOf(Object obj) {
        if (obj != null && (obj instanceof GraphicsNode) && ((GraphicsNode) obj).getParent() == this) {
            for (int i = this.count - 1; i >= 0; i--) {
                if (obj == this.children[i]) {
                    return i;
                }
            }
        }
        return -1;
    }

    @Override // java.util.List
    public ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public ListIterator listIterator(int i) {
        if (i < 0 || i > this.count) {
            throw new IndexOutOfBoundsException("Index: " + i);
        }
        return new ListItr(i);
    }

    @Override // java.util.List
    public List subList(int i, int i2) {
        throw new UnsupportedOperationException();
    }

    private void checkRange(int i) {
        if (i >= this.count || i < 0) {
            throw new IndexOutOfBoundsException("Index: " + i + ", Size: " + this.count);
        }
    }

    public void ensureCapacity(int i) {
        if (this.children == null) {
            this.children = new GraphicsNode[4];
        }
        this.modCount++;
        GraphicsNode[] graphicsNodeArr = this.children;
        int length = graphicsNodeArr.length;
        if (i > length) {
            int i2 = length + (length / 2) + 1;
            if (i2 >= i) {
                i = i2;
            }
            GraphicsNode[] graphicsNodeArr2 = new GraphicsNode[i];
            this.children = graphicsNodeArr2;
            System.arraycopy(graphicsNodeArr, 0, graphicsNodeArr2, 0, this.count);
        }
    }

    private class Itr implements Iterator {
        int cursor;
        int expectedModCount;
        int lastRet;

        private Itr() {
            this.cursor = 0;
            this.lastRet = -1;
            this.expectedModCount = CompositeGraphicsNode.this.modCount;
        }

        /* synthetic */ Itr(CompositeGraphicsNode compositeGraphicsNode, Itr itr) {
            this();
        }

        /* synthetic */ Itr(CompositeGraphicsNode compositeGraphicsNode, Itr itr, Itr itr2) {
            this();
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.cursor != CompositeGraphicsNode.this.count;
        }

        @Override // java.util.Iterator
        public Object next() {
            try {
                Object obj = CompositeGraphicsNode.this.get(this.cursor);
                checkForComodification();
                int i = this.cursor;
                this.cursor = i + 1;
                this.lastRet = i;
                return obj;
            } catch (IndexOutOfBoundsException unused) {
                checkForComodification();
                throw new NoSuchElementException();
            }
        }

        @Override // java.util.Iterator
        public void remove() {
            if (this.lastRet == -1) {
                throw new IllegalStateException();
            }
            checkForComodification();
            try {
                CompositeGraphicsNode.this.remove(this.lastRet);
                int i = this.lastRet;
                int i2 = this.cursor;
                if (i < i2) {
                    this.cursor = i2 - 1;
                }
                this.lastRet = -1;
                this.expectedModCount = CompositeGraphicsNode.this.modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        final void checkForComodification() {
            if (CompositeGraphicsNode.this.modCount != this.expectedModCount) {
                throw new ConcurrentModificationException();
            }
        }
    }

    private class ListItr extends Itr implements ListIterator {
        ListItr(int i) {
            super(CompositeGraphicsNode.this, null);
            this.cursor = i;
        }

        @Override // java.util.ListIterator
        public boolean hasPrevious() {
            return this.cursor != 0;
        }

        @Override // java.util.ListIterator
        public Object previous() {
            try {
                CompositeGraphicsNode compositeGraphicsNode = CompositeGraphicsNode.this;
                int i = this.cursor - 1;
                this.cursor = i;
                Object obj = compositeGraphicsNode.get(i);
                checkForComodification();
                this.lastRet = this.cursor;
                return obj;
            } catch (IndexOutOfBoundsException unused) {
                checkForComodification();
                throw new NoSuchElementException();
            }
        }

        @Override // java.util.ListIterator
        public int nextIndex() {
            return this.cursor;
        }

        @Override // java.util.ListIterator
        public int previousIndex() {
            return this.cursor - 1;
        }

        @Override // java.util.ListIterator
        public void set(Object obj) {
            if (this.lastRet == -1) {
                throw new IllegalStateException();
            }
            checkForComodification();
            try {
                CompositeGraphicsNode.this.set(this.lastRet, obj);
                this.expectedModCount = CompositeGraphicsNode.this.modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }

        @Override // java.util.ListIterator
        public void add(Object obj) {
            checkForComodification();
            try {
                CompositeGraphicsNode compositeGraphicsNode = CompositeGraphicsNode.this;
                int i = this.cursor;
                this.cursor = i + 1;
                compositeGraphicsNode.add(i, obj);
                this.lastRet = -1;
                this.expectedModCount = CompositeGraphicsNode.this.modCount;
            } catch (IndexOutOfBoundsException unused) {
                throw new ConcurrentModificationException();
            }
        }
    }
}
