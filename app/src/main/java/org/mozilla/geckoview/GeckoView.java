package org.mozilla.geckoview;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.os.Build;
import android.os.Handler;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.Log;
import android.util.SparseArray;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.autofill.AutofillManager;
import android.view.autofill.AutofillValue;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import org.mozilla.gecko.AndroidGamepadManager;
import org.mozilla.gecko.EventDispatcher;
import org.mozilla.gecko.InputMethods;
import org.mozilla.gecko.SurfaceViewWrapper;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoView extends FrameLayout {
    public static final int BACKEND_SURFACE_VIEW = 1;
    public static final int BACKEND_TEXTURE_VIEW = 2;
    private static final boolean DEBUG = false;
    static final int DEFAULT_DARK_COLOR = -14013906;
    private static final String LOGTAG = "GeckoView";
    private Autofill.Delegate mAutofillDelegate;
    private boolean mAutofillEnabled;
    protected final Display mDisplay;
    private boolean mIsResettingFocus;
    private Integer mLastCoverColor;
    private GeckoSession.SelectionActionDelegate mSelectionActionDelegate;
    protected GeckoSession mSession;
    private boolean mStateSaved;
    private SurfaceViewWrapper mSurfaceWrapper;

    private class Display implements SurfaceViewWrapper.Listener {
        private int mClippingHeight;
        private GeckoDisplay mDisplay;
        private int mDynamicToolbarMaxHeight;
        private final int[] mOrigin;
        private boolean mValid;

        private Display() {
            this.mOrigin = new int[2];
        }

        public void acquire(GeckoDisplay geckoDisplay) {
            this.mDisplay = geckoDisplay;
            if (this.mValid) {
                setVerticalClipping(this.mClippingHeight);
                onGlobalLayout();
                if (GeckoView.this.mSurfaceWrapper != null) {
                    SurfaceViewWrapper surfaceViewWrapper = GeckoView.this.mSurfaceWrapper;
                    this.mDisplay.surfaceChanged(surfaceViewWrapper.getSurface(), surfaceViewWrapper.getWidth(), surfaceViewWrapper.getHeight());
                    this.mDisplay.setDynamicToolbarMaxHeight(this.mDynamicToolbarMaxHeight);
                    GeckoView.this.setActive(true);
                }
            }
        }

        public GeckoDisplay release() {
            if (this.mValid) {
                GeckoDisplay geckoDisplay = this.mDisplay;
                if (geckoDisplay != null) {
                    geckoDisplay.surfaceDestroyed();
                }
                GeckoView.this.setActive(false);
            }
            GeckoDisplay geckoDisplay2 = this.mDisplay;
            this.mDisplay = null;
            return geckoDisplay2;
        }

        @Override // org.mozilla.gecko.SurfaceViewWrapper.Listener
        public void onSurfaceChanged(Surface surface, int i, int i2) {
            GeckoDisplay geckoDisplay = this.mDisplay;
            if (geckoDisplay != null) {
                geckoDisplay.surfaceChanged(surface, i, i2);
                this.mDisplay.setDynamicToolbarMaxHeight(this.mDynamicToolbarMaxHeight);
                if (!this.mValid) {
                    GeckoView.this.setActive(true);
                }
            }
            this.mValid = true;
        }

        @Override // org.mozilla.gecko.SurfaceViewWrapper.Listener
        public void onSurfaceDestroyed() {
            GeckoDisplay geckoDisplay = this.mDisplay;
            if (geckoDisplay != null) {
                geckoDisplay.surfaceDestroyed();
                GeckoView.this.setActive(false);
            }
            this.mValid = false;
        }

        public void onGlobalLayout() {
            DisplayCutout displayCutout;
            if (this.mDisplay == null || GeckoView.this.mSurfaceWrapper == null) {
                return;
            }
            GeckoView.this.mSurfaceWrapper.getView().getLocationOnScreen(this.mOrigin);
            GeckoDisplay geckoDisplay = this.mDisplay;
            int[] iArr = this.mOrigin;
            geckoDisplay.screenOriginChanged(iArr[0], iArr[1]);
            if (Build.VERSION.SDK_INT < 28 || (displayCutout = GeckoView.this.mSurfaceWrapper.getView().getRootWindowInsets().getDisplayCutout()) == null) {
                return;
            }
            this.mDisplay.safeAreaInsetsChanged(displayCutout.getSafeInsetTop(), displayCutout.getSafeInsetRight(), displayCutout.getSafeInsetBottom(), displayCutout.getSafeInsetLeft());
        }

        public boolean shouldPinOnScreen() {
            GeckoDisplay geckoDisplay = this.mDisplay;
            if (geckoDisplay != null) {
                return geckoDisplay.shouldPinOnScreen();
            }
            return false;
        }

        public void setVerticalClipping(int i) {
            this.mClippingHeight = i;
            GeckoDisplay geckoDisplay = this.mDisplay;
            if (geckoDisplay != null) {
                geckoDisplay.setVerticalClipping(i);
            }
        }

        public void setDynamicToolbarMaxHeight(int i) {
            this.mDynamicToolbarMaxHeight = i;
            setVerticalClipping(0);
            GeckoDisplay geckoDisplay = this.mDisplay;
            if (geckoDisplay != null) {
                geckoDisplay.setDynamicToolbarMaxHeight(i);
            }
        }

        GeckoResult<Bitmap> capturePixels() {
            GeckoDisplay geckoDisplay = this.mDisplay;
            if (geckoDisplay == null) {
                return GeckoResult.fromException(new IllegalStateException("Display must be created before pixels can be captured"));
            }
            return geckoDisplay.capturePixels();
        }
    }

    public GeckoView(Context context) {
        super(context);
        this.mDisplay = new Display();
        this.mAutofillEnabled = true;
        init();
    }

    public GeckoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mDisplay = new Display();
        this.mAutofillEnabled = true;
        init();
    }

    private static Activity getActivityFromContext(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    private void init() {
        setFocusable(true);
        setFocusableInTouchMode(true);
        setImportantForAccessibility(1);
        setDescendantFocusability(393216);
        setWillNotCacheDrawing(false);
        SurfaceViewWrapper surfaceViewWrapper = new SurfaceViewWrapper(getContext());
        this.mSurfaceWrapper = surfaceViewWrapper;
        surfaceViewWrapper.setBackgroundColor(-1);
        addView(this.mSurfaceWrapper.getView(), new ViewGroup.LayoutParams(-1, -1));
        this.mSurfaceWrapper.setListener(this.mDisplay);
        Activity activityFromContext = getActivityFromContext(getContext());
        if (activityFromContext != null) {
            this.mSelectionActionDelegate = new BasicSelectionActionDelegate(activityFromContext);
        }
        this.mAutofillDelegate = new AndroidAutofillDelegate();
    }

    public void coverUntilFirstPaint(int i) {
        this.mLastCoverColor = Integer.valueOf(i);
        GeckoSession geckoSession = this.mSession;
        if (geckoSession != null) {
            geckoSession.getCompositorController().setClearColor(i);
        }
        coverUntilFirstPaintInternal(i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void uncover() {
        coverUntilFirstPaintInternal(0);
    }

    private void coverUntilFirstPaintInternal(int i) {
        ThreadUtils.assertOnUiThread();
        SurfaceViewWrapper surfaceViewWrapper = this.mSurfaceWrapper;
        if (surfaceViewWrapper != null) {
            surfaceViewWrapper.setBackgroundColor(i);
        }
    }

    public void setViewBackend(int i) {
        removeView(this.mSurfaceWrapper.getView());
        if (i == 1) {
            this.mSurfaceWrapper.useSurfaceView(getContext());
        } else if (i == 2) {
            this.mSurfaceWrapper.useTextureView(getContext());
        }
        addView(this.mSurfaceWrapper.getView());
    }

    public boolean shouldPinOnScreen() {
        ThreadUtils.assertOnUiThread();
        return this.mDisplay.shouldPinOnScreen();
    }

    public void setVerticalClipping(int i) {
        ThreadUtils.assertOnUiThread();
        this.mDisplay.setVerticalClipping(i);
    }

    public void setDynamicToolbarMaxHeight(int i) {
        this.mDisplay.setDynamicToolbarMaxHeight(i);
    }

    void setActive(boolean z) {
        GeckoSession geckoSession = this.mSession;
        if (geckoSession != null) {
            geckoSession.setActive(z);
        }
    }

    private int defaultColor() {
        Integer num = this.mLastCoverColor;
        if (num != null) {
            return num.intValue();
        }
        GeckoSession geckoSession = this.mSession;
        if (geckoSession != null && geckoSession.isOpen() && this.mSession.getRuntime().usesDarkTheme()) {
            return DEFAULT_DARK_COLOR;
        }
        return -1;
    }

    public GeckoSession releaseSession() {
        ThreadUtils.assertOnUiThread();
        GeckoSession geckoSession = this.mSession;
        if (geckoSession == null) {
            return null;
        }
        geckoSession.releaseDisplay(this.mDisplay.release());
        this.mSession.getOverscrollEdgeEffect().setInvalidationCallback(null);
        this.mSession.getCompositorController().setFirstPaintCallback(null);
        if (this.mSession.getAccessibility().getView() == this) {
            this.mSession.getAccessibility().setView(null);
        }
        if (this.mSession.getTextInput().getView() == this) {
            this.mSession.getTextInput().setView(null);
        }
        if (this.mSession.getSelectionActionDelegate() == this.mSelectionActionDelegate) {
            this.mSession.setSelectionActionDelegate(null);
        }
        if (this.mSession.getAutofillDelegate() == this.mAutofillDelegate) {
            this.mSession.setAutofillDelegate(null);
        }
        if (isFocused()) {
            this.mSession.setFocused(false);
        }
        this.mSession = null;
        return geckoSession;
    }

    public void setSession(GeckoSession geckoSession) {
        GeckoSession.SelectionActionDelegate selectionActionDelegate;
        ThreadUtils.assertOnUiThread();
        GeckoSession geckoSession2 = this.mSession;
        if (geckoSession2 != null && geckoSession2.isOpen()) {
            throw new IllegalStateException("Current session is open");
        }
        releaseSession();
        this.mSession = geckoSession;
        geckoSession.getCompositorController().setClearColor(defaultColor());
        if (ViewCompat.isAttachedToWindow(this)) {
            this.mDisplay.acquire(geckoSession.acquireDisplay());
        }
        Context context = getContext();
        geckoSession.getOverscrollEdgeEffect().setTheme(context);
        geckoSession.getOverscrollEdgeEffect().setInvalidationCallback(new Runnable() { // from class: org.mozilla.geckoview.GeckoView.1
            @Override // java.lang.Runnable
            public void run() {
                if (Build.VERSION.SDK_INT >= 16) {
                    GeckoView.this.postInvalidateOnAnimation();
                } else {
                    GeckoView.this.postInvalidateDelayed(10L);
                }
            }
        });
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(R.attr.listPreferredItemHeight, typedValue, true)) {
            geckoSession.getPanZoomController().setScrollFactor(typedValue.getDimension(displayMetrics));
        } else {
            geckoSession.getPanZoomController().setScrollFactor(displayMetrics.densityDpi * 0.075f);
        }
        geckoSession.getCompositorController().setFirstPaintCallback(new Runnable() { // from class: org.mozilla.geckoview.GeckoView$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.uncover();
            }
        });
        if (geckoSession.getTextInput().getView() == null) {
            geckoSession.getTextInput().setView(this);
        }
        if (geckoSession.getAccessibility().getView() == null) {
            geckoSession.getAccessibility().setView(this);
        }
        if (geckoSession.getSelectionActionDelegate() == null && (selectionActionDelegate = this.mSelectionActionDelegate) != null) {
            geckoSession.setSelectionActionDelegate(selectionActionDelegate);
        }
        if (this.mAutofillEnabled) {
            geckoSession.setAutofillDelegate(this.mAutofillDelegate);
        }
        if (isFocused()) {
            geckoSession.setFocused(true);
        }
    }

    public GeckoSession getSession() {
        return this.mSession;
    }

    EventDispatcher getEventDispatcher() {
        return this.mSession.getEventDispatcher();
    }

    public PanZoomController getPanZoomController() {
        ThreadUtils.assertOnUiThread();
        return this.mSession.getPanZoomController();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        GeckoRuntime runtime;
        GeckoSession geckoSession = this.mSession;
        if (geckoSession != null && (runtime = geckoSession.getRuntime()) != null) {
            runtime.orientationChanged();
        }
        GeckoSession geckoSession2 = this.mSession;
        if (geckoSession2 != null) {
            this.mDisplay.acquire(geckoSession2.acquireDisplay());
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        GeckoSession geckoSession = this.mSession;
        if (geckoSession == null) {
            return;
        }
        geckoSession.releaseDisplay(this.mDisplay.release());
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration configuration) {
        GeckoRuntime runtime;
        super.onConfigurationChanged(configuration);
        GeckoSession geckoSession = this.mSession;
        if (geckoSession == null || (runtime = geckoSession.getRuntime()) == null) {
            return;
        }
        runtime.orientationChanged(configuration.orientation);
        runtime.configurationChanged(configuration);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean gatherTransparentRegion(Region region) {
        if (this.mSurfaceWrapper != null) {
            this.mDisplay.onGlobalLayout();
        }
        return super.gatherTransparentRegion(region);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.mSession != null && z && isFocused()) {
            this.mSession.setFocused(true);
        }
    }

    @Override // android.view.View
    protected void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        if (this.mSession == null || i == 0 || hasWindowFocus()) {
            return;
        }
        this.mSession.setFocused(false);
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (this.mIsResettingFocus) {
            return;
        }
        GeckoSession geckoSession = this.mSession;
        if (geckoSession != null) {
            geckoSession.setFocused(z);
        }
        if (z) {
            post(new Runnable() { // from class: org.mozilla.geckoview.GeckoView.2
                @Override // java.lang.Runnable
                public void run() {
                    if (GeckoView.this.isFocused() && !InputMethods.getInputMethodManager(GeckoView.this.getContext()).isActive(GeckoView.this)) {
                        GeckoView.this.mIsResettingFocus = true;
                        GeckoView.this.clearFocus();
                        GeckoView.this.requestFocus();
                        GeckoView.this.mIsResettingFocus = false;
                    }
                }
            });
        }
    }

    @Override // android.view.View
    public Handler getHandler() {
        GeckoSession geckoSession;
        if (Build.VERSION.SDK_INT >= 24 || (geckoSession = this.mSession) == null) {
            return super.getHandler();
        }
        return geckoSession.getTextInput().getHandler(super.getHandler());
    }

    @Override // android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        GeckoSession geckoSession = this.mSession;
        if (geckoSession == null) {
            return null;
        }
        return geckoSession.getTextInput().onCreateInputConnection(editorInfo);
    }

    @Override // android.view.View
    public boolean onKeyPreIme(int i, KeyEvent keyEvent) {
        if (super.onKeyPreIme(i, keyEvent)) {
            return true;
        }
        GeckoSession geckoSession = this.mSession;
        return geckoSession != null && geckoSession.getTextInput().onKeyPreIme(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (super.onKeyUp(i, keyEvent)) {
            return true;
        }
        GeckoSession geckoSession = this.mSession;
        return geckoSession != null && geckoSession.getTextInput().onKeyUp(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (super.onKeyDown(i, keyEvent)) {
            return true;
        }
        GeckoSession geckoSession = this.mSession;
        return geckoSession != null && geckoSession.getTextInput().onKeyDown(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        if (super.onKeyLongPress(i, keyEvent)) {
            return true;
        }
        GeckoSession geckoSession = this.mSession;
        return geckoSession != null && geckoSession.getTextInput().onKeyLongPress(i, keyEvent);
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        if (super.onKeyMultiple(i, i2, keyEvent)) {
            return true;
        }
        GeckoSession geckoSession = this.mSession;
        return geckoSession != null && geckoSession.getTextInput().onKeyMultiple(i, i2, keyEvent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        GeckoSession geckoSession = this.mSession;
        if (geckoSession != null) {
            geckoSession.getOverscrollEdgeEffect().draw(canvas);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            requestFocus();
        }
        GeckoSession geckoSession = this.mSession;
        if (geckoSession == null) {
            return false;
        }
        geckoSession.getPanZoomController().onTouchEvent(motionEvent);
        return true;
    }

    public GeckoResult<PanZoomController.InputResultDetail> onTouchEventForDetailResult(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() == 0) {
            requestFocus();
        }
        GeckoSession geckoSession = this.mSession;
        if (geckoSession == null) {
            return GeckoResult.fromValue(new PanZoomController.InputResultDetail(0, 0, 0));
        }
        return geckoSession.getPanZoomController().onTouchEventForDetailResult(motionEvent);
    }

    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        GeckoSession geckoSession;
        if (AndroidGamepadManager.handleMotionEvent(motionEvent) || (geckoSession = this.mSession) == null || geckoSession.getAccessibility().onMotionEvent(motionEvent)) {
            return true;
        }
        this.mSession.getPanZoomController().onMotionEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public void onProvideAutofillVirtualStructure(ViewStructure viewStructure, int i) {
        super.onProvideAutofillVirtualStructure(viewStructure, i);
        GeckoSession geckoSession = this.mSession;
        if (geckoSession == null) {
            return;
        }
        geckoSession.getAutofillSession().fillViewStructure(this, viewStructure, i);
    }

    @Override // android.view.View
    public void autofill(SparseArray<AutofillValue> sparseArray) {
        super.autofill(sparseArray);
        if (this.mSession == null) {
            return;
        }
        SparseArray<CharSequence> sparseArray2 = new SparseArray<>(sparseArray.size());
        for (int i = 0; i < sparseArray.size(); i++) {
            AutofillValue autofillValueValueAt = sparseArray.valueAt(i);
            if (autofillValueValueAt.isText()) {
                sparseArray2.put(sparseArray.keyAt(i), autofillValueValueAt.getTextValue());
            }
        }
        this.mSession.autofill(sparseArray2);
    }

    public GeckoResult<Bitmap> capturePixels() {
        return this.mDisplay.capturePixels();
    }

    public void setAutofillEnabled(boolean z) {
        this.mAutofillEnabled = z;
        GeckoSession geckoSession = this.mSession;
        if (geckoSession != null) {
            if (!z && geckoSession.getAutofillDelegate() == this.mAutofillDelegate) {
                this.mSession.setAutofillDelegate(null);
            } else if (z) {
                this.mSession.setAutofillDelegate(this.mAutofillDelegate);
            }
        }
    }

    public boolean getAutofillEnabled() {
        return this.mAutofillEnabled;
    }

    private class AndroidAutofillDelegate implements Autofill.Delegate {
        private AndroidAutofillDelegate() {
        }

        private Rect displayRectForId(GeckoSession geckoSession, Autofill.Node node) {
            if (node == null) {
                return new Rect(0, 0, 0, 0);
            }
            Matrix matrix = new Matrix();
            RectF rectF = new RectF(node.getDimensions());
            geckoSession.getPageToScreenMatrix(matrix);
            matrix.mapRect(rectF);
            Rect rect = new Rect();
            rectF.roundOut(rect);
            return rect;
        }

        /* JADX WARN: Code duplicated, block: B:24:0x005b A[Catch: SecurityException -> 0x005f, TRY_LEAVE, TryCatch #0 {SecurityException -> 0x005f, blocks: (B:20:0x002d, B:21:0x0037, B:22:0x0045, B:23:0x0057, B:24:0x005b), top: B:30:0x001b }] */
        @Override // org.mozilla.geckoview.Autofill.Delegate
        public void onAutofill(GeckoSession geckoSession, int i, Autofill.Node node) {
            AutofillManager autofillManager;
            ThreadUtils.assertOnUiThread();
            if (Build.VERSION.SDK_INT >= 26 && (autofillManager = (AutofillManager) GeckoView.this.getContext().getSystemService(AutofillManager.class)) != null) {
                try {
                    if (i == 0) {
                        autofillManager.cancel();
                    } else if (i == 1) {
                        autofillManager.commit();
                    } else if (i == 2) {
                        autofillManager.cancel();
                    } else if (i == 5) {
                        autofillManager.notifyValueChanged(GeckoView.this, node.getId(), AutofillValue.forText(node.getValue()));
                    } else if (i == 6) {
                        autofillManager.notifyViewEntered(GeckoView.this, node.getId(), displayRectForId(geckoSession, node));
                    } else if (i != 7) {
                    } else {
                        autofillManager.notifyViewExited(GeckoView.this, node.getId());
                    }
                } catch (SecurityException e) {
                    Log.e(GeckoView.LOGTAG, "Failed to call Autofill Manager API: ", e);
                }
            }
        }
    }
}
