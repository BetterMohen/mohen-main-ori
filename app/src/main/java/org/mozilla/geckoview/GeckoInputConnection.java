package org.mozilla.geckoview;

import android.R;
import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.text.Editable;
import android.text.Selection;
import android.text.SpannableString;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.CursorAnchorInfo;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.ExtractedText;
import android.view.inputmethod.ExtractedTextRequest;
import android.view.inputmethod.InputConnection;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import org.apache.http.message.TokenParser;
import org.mozilla.gecko.Clipboard;
import org.mozilla.gecko.InputMethods;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
final class GeckoInputConnection extends BaseInputConnection implements SessionTextInput.InputConnectionClient, SessionTextInput.EditableListener {
    private static final String CUSTOM_HANDLER_TEST_CLASS = "org.mozilla.gecko.tests.components.GeckoViewComponent$TextInput";
    private static final String CUSTOM_HANDLER_TEST_METHOD = "testInputConnection";
    private static final boolean DEBUG = false;
    private static final int INLINE_IME_MIN_DISPLAY_SIZE = 480;
    protected static final String LOGTAG = "GeckoInputConnection";
    private static Handler sBackgroundHandler;
    protected int mBatchEditCount;
    private String mCurrentInputMethod;
    private CursorAnchorInfo.Builder mCursorAnchorInfoBuilder;
    private final SessionTextInput.EditableClient mEditableClient;
    private String mIMEActionHint;
    private int mIMEState;
    private final InputConnection mKeyInputConnection;
    private int mLastSelectionEnd;
    private int mLastSelectionStart;
    private final GeckoSession mSession;
    private ExtractedTextRequest mUpdateRequest;
    private final View mView;

    public static SessionTextInput.InputConnectionClient create(GeckoSession geckoSession, View view, SessionTextInput.EditableClient editableClient) {
        return new GeckoInputConnection(geckoSession, view, editableClient);
    }

    private static SessionTextInput.InputConnectionClient wrapForDebug(final SessionTextInput.InputConnectionClient inputConnectionClient) {
        return (SessionTextInput.InputConnectionClient) Proxy.newProxyInstance(GeckoInputConnection.class.getClassLoader(), new Class[]{InputConnection.class, SessionTextInput.InputConnectionClient.class, SessionTextInput.EditableListener.class}, new InvocationHandler() { // from class: org.mozilla.geckoview.GeckoInputConnection.1
            private final StringBuilder mCallLevel = new StringBuilder();

            @Override // java.lang.reflect.InvocationHandler
            public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
                StringBuilder sb = new StringBuilder(this.mCallLevel);
                sb.append("> ").append(method.getName()).append(LatexConstant.Parenthesis_Left);
                if (objArr != null) {
                    for (int i = 0; i < objArr.length; i++) {
                        Object obj2 = objArr[i];
                        if ("notifyIME".equals(method.getName()) && i == 0) {
                            sb.append(GeckoEditable.getConstantName(SessionTextInput.EditableListener.class, "NOTIFY_IME_", obj2));
                        } else if ("notifyIMEContext".equals(method.getName()) && i == 0) {
                            sb.append(GeckoEditable.getConstantName(SessionTextInput.EditableListener.class, "IME_STATE_", obj2));
                        } else {
                            GeckoEditable.debugAppend(sb, obj2);
                        }
                        sb.append(", ");
                    }
                    if (objArr.length > 0) {
                        sb.setLength(sb.length() - 2);
                    }
                }
                sb.append(LatexConstant.Parenthesis_Right);
                Log.d(GeckoInputConnection.LOGTAG, sb.toString());
                this.mCallLevel.append(TokenParser.f809SP);
                Object objInvoke = method.invoke(inputConnectionClient, objArr);
                if (objInvoke != inputConnectionClient) {
                    obj = objInvoke;
                }
                StringBuilder sb2 = this.mCallLevel;
                sb2.setLength(Math.max(0, sb2.length() - 1));
                sb.setLength(this.mCallLevel.length());
                sb.append("< ").append(method.getName());
                if (!method.getReturnType().equals(Void.TYPE)) {
                    GeckoEditable.debugAppend(sb.append(": "), obj);
                }
                Log.d(GeckoInputConnection.LOGTAG, sb.toString());
                return obj;
            }
        });
    }

    protected GeckoInputConnection(GeckoSession geckoSession, View view, SessionTextInput.EditableClient editableClient) {
        super(view, true);
        this.mIMEActionHint = "";
        this.mCurrentInputMethod = "";
        this.mSession = geckoSession;
        this.mView = view;
        this.mEditableClient = editableClient;
        this.mIMEState = 0;
        this.mKeyInputConnection = new BaseInputConnection(view, false);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public synchronized boolean beginBatchEdit() {
        int i = this.mBatchEditCount + 1;
        this.mBatchEditCount = i;
        if (i == 1) {
            this.mEditableClient.setBatchMode(true);
        }
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public synchronized boolean endBatchEdit() {
        int i = this.mBatchEditCount;
        if (i <= 0) {
            Log.w(LOGTAG, "endBatchEdit() called, but mBatchEditCount <= 0?!");
            return true;
        }
        int i2 = i - 1;
        this.mBatchEditCount = i2;
        if (i2 != 0) {
            return true;
        }
        this.mEditableClient.setBatchMode(false);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection
    public Editable getEditable() {
        return this.mEditableClient.getEditable();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performContextMenuAction(int i) {
        View view = getView();
        Editable editable = getEditable();
        if (view == null || editable == null) {
            return false;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        switch (i) {
            case R.id.selectAll:
                setSelection(0, editable.length());
                return true;
            case R.id.cut:
                if (selectionStart == selectionEnd) {
                    Clipboard.setText(view.getContext(), editable);
                    editable.clear();
                } else {
                    Clipboard.setText(view.getContext(), editable.subSequence(Math.min(selectionStart, selectionEnd), Math.max(selectionStart, selectionEnd)));
                    editable.delete(selectionStart, selectionEnd);
                }
                return true;
            case R.id.copy:
                Clipboard.setText(view.getContext(), selectionStart == selectionEnd ? "" : editable.toString().substring(Math.min(selectionStart, selectionEnd), Math.max(selectionStart, selectionEnd)));
                return true;
            case R.id.paste:
                String text = Clipboard.getText(view.getContext());
                if (text != null) {
                    commitText(text, 1);
                }
                return true;
            default:
                return true;
        }
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean performEditorAction(int i) {
        if (i == 7 && !this.mIMEActionHint.equals("previous")) {
            getView().post(new Runnable() { // from class: org.mozilla.geckoview.GeckoInputConnection.2
                @Override // java.lang.Runnable
                public void run() {
                    GeckoInputConnection.this.getInputDelegate().hideSoftInput(GeckoInputConnection.this.mSession);
                }
            });
            return true;
        }
        return super.performEditorAction(i);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public ExtractedText getExtractedText(ExtractedTextRequest extractedTextRequest, int i) {
        if (extractedTextRequest == null) {
            return null;
        }
        if ((i & 1) != 0) {
            this.mUpdateRequest = extractedTextRequest;
        }
        Editable editable = getEditable();
        if (editable == null) {
            return null;
        }
        int selectionStart = Selection.getSelectionStart(editable);
        int selectionEnd = Selection.getSelectionEnd(editable);
        ExtractedText extractedText = new ExtractedText();
        extractedText.flags = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        extractedText.selectionStart = selectionStart;
        extractedText.selectionEnd = selectionEnd;
        extractedText.startOffset = 0;
        if ((extractedTextRequest.flags & 1) != 0) {
            extractedText.text = new SpannableString(editable);
        } else {
            extractedText.text = editable.toString();
        }
        return extractedText;
    }

    @Override // org.mozilla.geckoview.SessionTextInput.InputConnectionClient
    public View getView() {
        return this.mView;
    }

    GeckoSession.TextInputDelegate getInputDelegate() {
        return this.mSession.getTextInput().getDelegate();
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableListener
    public void onTextChange() {
        Editable editable = getEditable();
        final ExtractedTextRequest extractedTextRequest = this.mUpdateRequest;
        if (extractedTextRequest == null || editable == null) {
            return;
        }
        final ExtractedText extractedText = new ExtractedText();
        extractedText.flags = 0;
        extractedText.partialStartOffset = -1;
        extractedText.partialEndOffset = -1;
        extractedText.selectionStart = Selection.getSelectionStart(editable);
        extractedText.selectionEnd = Selection.getSelectionEnd(editable);
        extractedText.startOffset = 0;
        if ((extractedTextRequest.flags & 1) != 0) {
            extractedText.text = new SpannableString(editable);
        } else {
            extractedText.text = editable.toString();
        }
        getView().post(new Runnable() { // from class: org.mozilla.geckoview.GeckoInputConnection.3
            @Override // java.lang.Runnable
            public void run() {
                GeckoInputConnection.this.getInputDelegate().updateExtractedText(GeckoInputConnection.this.mSession, extractedTextRequest, extractedText);
            }
        });
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableListener
    public void onSelectionChange() {
        Editable editable = getEditable();
        if (editable != null) {
            this.mLastSelectionStart = Selection.getSelectionStart(editable);
            int selectionEnd = Selection.getSelectionEnd(editable);
            this.mLastSelectionEnd = selectionEnd;
            notifySelectionChange(this.mLastSelectionStart, selectionEnd);
        }
    }

    private void notifySelectionChange(final int i, final int i2) {
        Editable editable = getEditable();
        if (editable == null) {
            return;
        }
        final int composingSpanStart = getComposingSpanStart(editable);
        final int composingSpanEnd = getComposingSpanEnd(editable);
        getView().post(new Runnable() { // from class: org.mozilla.geckoview.GeckoInputConnection.4
            @Override // java.lang.Runnable
            public void run() {
                GeckoInputConnection.this.getInputDelegate().updateSelection(GeckoInputConnection.this.mSession, i, i2, composingSpanStart, composingSpanEnd);
            }
        });
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableListener
    public void onDiscardComposition() {
        View view = getView();
        if (view != null && InputMethods.needsRestartInput(InputMethods.getCurrentInputMethod(view.getContext()))) {
            view.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoInputConnection.5
                @Override // java.lang.Runnable
                public void run() {
                    GeckoInputConnection.this.getInputDelegate().restartInput(GeckoInputConnection.this.mSession, 2);
                }
            });
        }
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableListener
    public void updateCompositionRects(final RectF[] rectFArr) {
        final View view;
        Editable editable;
        if (Build.VERSION.SDK_INT < 21 || (view = getView()) == null || (editable = getEditable()) == null) {
            return;
        }
        int composingSpanStart = getComposingSpanStart(editable);
        int composingSpanEnd = getComposingSpanEnd(editable);
        if (composingSpanStart < 0 || composingSpanEnd < 0) {
            return;
        }
        final CharSequence charSequenceSubSequence = editable.subSequence(composingSpanStart, composingSpanEnd);
        view.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoInputConnection.6
            @Override // java.lang.Runnable
            public void run() {
                GeckoInputConnection.this.updateCompositionRectsOnUi(view, rectFArr, charSequenceSubSequence);
            }
        });
    }

    void updateCompositionRectsOnUi(View view, RectF[] rectFArr, CharSequence charSequence) {
        if (this.mCursorAnchorInfoBuilder == null) {
            this.mCursorAnchorInfoBuilder = new CursorAnchorInfo.Builder();
        }
        this.mCursorAnchorInfoBuilder.reset();
        Matrix matrix = new Matrix();
        this.mSession.getClientToScreenMatrix(matrix);
        this.mCursorAnchorInfoBuilder.setMatrix(matrix);
        for (int i = 0; i < rectFArr.length; i++) {
            this.mCursorAnchorInfoBuilder.addCharacterBounds(i, rectFArr[i].left, rectFArr[i].top, rectFArr[i].right, rectFArr[i].bottom, 1);
        }
        this.mCursorAnchorInfoBuilder.setComposingText(0, charSequence);
        final CursorAnchorInfo cursorAnchorInfoBuild = this.mCursorAnchorInfoBuilder.build();
        getView().post(new Runnable() { // from class: org.mozilla.geckoview.GeckoInputConnection.7
            @Override // java.lang.Runnable
            public void run() {
                GeckoInputConnection.this.getInputDelegate().updateCursorAnchorInfo(GeckoInputConnection.this.mSession, cursorAnchorInfoBuild);
            }
        });
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean requestCursorUpdates(int i) {
        if ((i & 1) != 0) {
            this.mEditableClient.requestCursorUpdates(1);
        }
        if ((i & 2) != 0) {
            this.mEditableClient.requestCursorUpdates(2);
        } else {
            this.mEditableClient.requestCursorUpdates(3);
        }
        return true;
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableListener
    public void onDefaultKeyEvent(final KeyEvent keyEvent) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoInputConnection.8
            @Override // java.lang.Runnable
            public void run() {
                GeckoInputConnection.this.performDefaultKeyAction(keyEvent);
            }
        });
    }

    private static synchronized Handler getBackgroundHandler() {
        Handler handler = sBackgroundHandler;
        if (handler != null) {
            return handler;
        }
        Thread thread = new Thread(new Runnable() { // from class: org.mozilla.geckoview.GeckoInputConnection.9
            @Override // java.lang.Runnable
            public void run() {
                Looper.prepare();
                synchronized (GeckoInputConnection.class) {
                    Handler unused = GeckoInputConnection.sBackgroundHandler = new Handler();
                    GeckoInputConnection.class.notify();
                }
                Looper.loop();
                throw new IllegalThreadStateException("unreachable code");
            }
        }, LOGTAG);
        thread.setDaemon(true);
        thread.start();
        while (true) {
            Handler handler2 = sBackgroundHandler;
            if (handler2 != null) {
                return handler2;
            }
            try {
                GeckoInputConnection.class.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    private synchronized boolean canReturnCustomHandler() {
        if (this.mIMEState == 0) {
            return false;
        }
        for (StackTraceElement stackTraceElement : Thread.currentThread().getStackTrace()) {
            if ("startInputInner".equals(stackTraceElement.getMethodName()) && "android.view.inputmethod.InputMethodManager".equals(stackTraceElement.getClassName())) {
                return Build.VERSION.SDK_INT < 24;
            }
            if (CUSTOM_HANDLER_TEST_METHOD.equals(stackTraceElement.getMethodName()) && CUSTOM_HANDLER_TEST_CLASS.equals(stackTraceElement.getClassName())) {
                return true;
            }
        }
        return false;
    }

    private boolean isPhysicalKeyboardPresent() {
        View view = getView();
        return (view == null || view.getContext().getResources().getConfiguration().keyboard == 1) ? false : true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public Handler getHandler() {
        Handler backgroundHandler;
        if (isPhysicalKeyboardPresent()) {
            backgroundHandler = ThreadUtils.getUiHandler();
        } else {
            backgroundHandler = getBackgroundHandler();
        }
        return this.mEditableClient.setInputConnectionHandler(backgroundHandler);
    }

    @Override // org.mozilla.geckoview.SessionTextInput.InputConnectionClient
    public Handler getHandler(Handler handler) {
        return !canReturnCustomHandler() ? handler : getHandler();
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public void closeConnection() {
        if (this.mBatchEditCount != 0) {
            this.mBatchEditCount = 0;
            this.mEditableClient.setBatchMode(false);
        }
        super.closeConnection();
    }

    @Override // org.mozilla.geckoview.SessionTextInput.InputConnectionClient
    public synchronized InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        if (this.mIMEState == 0) {
            return null;
        }
        Context context = getView().getContext();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels) > 480) {
            editorInfo.imeOptions |= 301989888;
        }
        this.mCurrentInputMethod = InputMethods.getCurrentInputMethod(context);
        editorInfo.initialSelStart = this.mLastSelectionStart;
        editorInfo.initialSelEnd = this.mLastSelectionEnd;
        return this;
    }

    private boolean replaceComposingSpanWithSelection() {
        Editable editable = getEditable();
        if (editable == null) {
            return false;
        }
        int composingSpanStart = getComposingSpanStart(editable);
        int composingSpanEnd = getComposingSpanEnd(editable);
        if (composingSpanStart == -1 || composingSpanEnd == -1) {
            return true;
        }
        removeComposingSpans(editable);
        Selection.setSelection(editable, composingSpanStart, composingSpanEnd);
        return true;
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean commitText(CharSequence charSequence, int i) {
        if (InputMethods.shouldCommitCharAsKey(this.mCurrentInputMethod) && charSequence.length() == 1 && i > 0) {
            return replaceComposingSpanWithSelection() && this.mKeyInputConnection.commitText(charSequence, i);
        }
        return super.commitText(charSequence, i);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean setSelection(int i, int i2) {
        if (i < 0 || i2 < 0) {
            return true;
        }
        return super.setSelection(i, i2);
    }

    @Override // android.view.inputmethod.BaseInputConnection, android.view.inputmethod.InputConnection
    public boolean sendKeyEvent(KeyEvent keyEvent) {
        this.mEditableClient.sendKeyEvent(getView(), keyEvent.getAction(), translateKey(keyEvent.getKeyCode(), keyEvent));
        return false;
    }

    private KeyEvent translateKey(int i, KeyEvent keyEvent) {
        return (i == 66 && (keyEvent.getFlags() & 16) != 0 && this.mIMEActionHint.equals("maybenext")) ? new KeyEvent(keyEvent.getDownTime(), keyEvent.getEventTime(), keyEvent.getAction(), 61, 0) : keyEvent;
    }

    /*  JADX ERROR: UnsupportedOperationException in pass: RegionMakerVisitor
        java.lang.UnsupportedOperationException
        	at java.base/java.util.Collections$UnmodifiableCollection.add(Collections.java:1068)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker$1.leaveRegion(SwitchRegionMaker.java:419)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:31)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaksForCase(SwitchRegionMaker.java:399)
        	at jadx.core.dex.visitors.regions.maker.SwitchRegionMaker.insertBreaks(SwitchRegionMaker.java:89)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.leaveRegion(PostProcessRegions.java:31)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseInternal(DepthRegionTraversal.java:91)
        	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverse(DepthRegionTraversal.java:27)
        	at jadx.core.dex.visitors.regions.PostProcessRegions.process(PostProcessRegions.java:21)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:31)
        */
    void performDefaultKeyAction(android.view.KeyEvent r3) {
        /*
            r2 = this;
            int r0 = r3.getKeyCode()
            r1 = 79
            if (r0 == r1) goto L13
            r1 = 222(0xde, float:3.11E-43)
            if (r0 == r1) goto L13
            switch(r0) {
                case 85: goto L13;
                case 86: goto L13;
                case 87: goto L13;
                case 88: goto L13;
                case 89: goto L13;
                case 90: goto L13;
                case 91: goto L13;
                default: goto Lf;
            }
        Lf:
            switch(r0) {
                case 126: goto L13;
                case 127: goto L13;
                case 128: goto L13;
                case 129: goto L13;
                case 130: goto L13;
                default: goto L12;
            }
        L12:
            goto L2c
        L13:
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 19
            if (r0 < r1) goto L2c
            android.view.View r0 = r2.getView()
            android.content.Context r0 = r0.getContext()
            java.lang.String r1 = "audio"
            java.lang.Object r0 = r0.getSystemService(r1)
            android.media.AudioManager r0 = (android.media.AudioManager) r0
            r0.dispatchMediaKeyEvent(r3)
        L2c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: org.mozilla.geckoview.GeckoInputConnection.performDefaultKeyAction(android.view.KeyEvent):void");
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableListener
    public void notifyIME(int i) {
        if (i == 1 && this.mBatchEditCount != 0) {
            Log.w(LOGTAG, "resetting with mBatchEditCount = " + this.mBatchEditCount);
            this.mBatchEditCount = 0;
        }
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableListener
    public synchronized void notifyIMEContext(int i, String str, String str2, String str3, int i2) {
        this.mIMEState = i;
        if (str3 == null) {
            str3 = "";
        }
        this.mIMEActionHint = str3;
        this.mUpdateRequest = null;
        this.mCurrentInputMethod = "";
    }
}
