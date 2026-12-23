package org.mozilla.geckoview;

import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Selection;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.TextKeyListener;
import android.text.style.CharacterStyle;
import android.util.Log;
import android.view.InputDevice;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.View;
import android.view.inputmethod.EditorInfo;
import com.mohen.edu.main.core.Configure;
import java.lang.ref.WeakReference;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;
import org.mozilla.gecko.GeckoEditableChild;
import org.mozilla.gecko.IGeckoEditableChild;
import org.mozilla.gecko.IGeckoEditableParent;
import org.mozilla.gecko.util.GeckoBundle;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
final class GeckoEditable extends IGeckoEditableParent.Stub implements InvocationHandler, Editable, SessionTextInput.EditableClient {
    private static final boolean DEBUG = false;
    private static final int IME_RANGE_BACKCOLOR = 4;
    private static final int IME_RANGE_CARETPOSITION = 1;
    private static final int IME_RANGE_CONVERTEDTEXT = 4;
    private static final int IME_RANGE_FORECOLOR = 2;
    private static final int IME_RANGE_LINECOLOR = 8;
    private static final int IME_RANGE_LINE_DASHED = 3;
    private static final int IME_RANGE_LINE_DOTTED = 2;
    private static final int IME_RANGE_LINE_DOUBLE = 4;
    private static final int IME_RANGE_LINE_NONE = 0;
    private static final int IME_RANGE_LINE_SOLID = 1;
    private static final int IME_RANGE_LINE_WAVY = 5;
    private static final int IME_RANGE_RAWINPUT = 2;
    private static final int IME_RANGE_SELECTEDCONVERTEDTEXT = 5;
    private static final int IME_RANGE_SELECTEDRAWTEXT = 3;
    private static final int IME_RANGE_UNDERLINE = 1;
    private static final String LOGTAG = "GeckoEditable";
    private static final int SEND_COMPOSITION_KEEP_CURRENT = 4;
    private static final int SEND_COMPOSITION_NOTIFY_GECKO = 2;
    private static final int SEND_COMPOSITION_USE_ENTIRE_TEXT = 1;
    private static final int SONY_XPERIA_GAMEPAD_DEVICE_ID = 196611;
    IGeckoEditableChild mDefaultChild;
    private InputFilter[] mFilters;
    IGeckoEditableChild mFocusedChild;
    IBinder mFocusedToken;
    private int mIMEFlags;
    private Handler mIcPostHandler;
    private Handler mIcRunHandler;
    private boolean mIgnoreSelectionChange;
    boolean mInBatchMode;
    private KeyCharacterMap mKeyMap;
    private boolean mLastTextChangeReplacedSelection;
    SessionTextInput.EditableListener mListener;
    boolean mNeedSync;
    private boolean mNeedUpdateComposition;
    final WeakReference<GeckoSession> mSession;
    private boolean mSuppressKeyUp;
    private int mIMEState = 0;
    private String mIMETypeHint = "";
    private String mIMEModeHint = "";
    private String mIMEActionHint = "";
    private String mIMEAutocapitalize = "";
    private int mLastTextChangeStart = Integer.MAX_VALUE;
    private int mLastTextChangeOldEnd = -1;
    private int mLastTextChangeNewEnd = -1;
    final AtomicInteger mSoftInputReentrancyGuard = new AtomicInteger();
    private final AsyncText mText = new AsyncText();
    private final ConcurrentLinkedQueue<Action> mActions = new ConcurrentLinkedQueue<>();
    private final Editable mProxy = (Editable) Proxy.newProxyInstance(Editable.class.getClassLoader(), new Class[]{Editable.class}, this);

    private static boolean shouldProcessKey(int i, KeyEvent keyEvent) {
        return (i == 4 || i == 79 || i == 82 || i == 84 || i == 24 || i == 25) ? false : true;
    }

    public boolean onKeyLongPress(View view, int i, KeyEvent keyEvent) {
        return false;
    }

    public boolean onKeyPreIme(View view, int i, KeyEvent keyEvent) {
        return false;
    }

    private void onKeyEvent(IGeckoEditableChild iGeckoEditableChild, KeyEvent keyEvent, int i, int i2, boolean z) throws RemoteException {
        int i3;
        int metaState = keyEvent.getMetaState() | i2;
        int i4 = (-487475) & metaState;
        int unicodeChar = keyEvent.getUnicodeChar(metaState);
        int unicodeChar2 = keyEvent.getUnicodeChar(i4);
        if (unicodeChar >= 32) {
            i3 = unicodeChar;
        } else {
            i3 = i4 != metaState ? unicodeChar2 : 0;
        }
        int i5 = (unicodeChar < 32 || unicodeChar == unicodeChar2) ? metaState : i4;
        if (z) {
            metaState = i4 | i2;
        }
        iGeckoEditableChild.onKeyEvent(i, keyEvent.getKeyCode(), keyEvent.getScanCode(), metaState, i5, keyEvent.getEventTime(), i3, keyEvent.getRepeatCount(), keyEvent.getFlags(), z, keyEvent);
    }

    private final class AsyncText {
        private int mCurrentNewEnd;
        private int mCurrentOldEnd;
        private boolean mCurrentSelectionChanged;
        private int mCurrentStart;
        private final SpannableStringBuilder mCurrentText;
        private int mShadowNewEnd;
        private int mShadowOldEnd;
        private int mShadowStart;
        private final SpannableStringBuilder mShadowText;

        private AsyncText() {
            this.mCurrentText = new SpannableStringBuilder();
            this.mCurrentStart = Integer.MAX_VALUE;
            this.mShadowText = new SpannableStringBuilder();
            this.mShadowStart = Integer.MAX_VALUE;
        }

        private void addCurrentChangeLocked(int i, int i2, int i3) {
            this.mCurrentStart = Math.min(this.mCurrentStart, i);
            this.mCurrentOldEnd += Math.max(0, i2 - this.mCurrentNewEnd);
            this.mCurrentNewEnd = i3 + Math.max(0, this.mCurrentNewEnd - i2);
        }

        public synchronized void currentReplace(int i, int i2, CharSequence charSequence) {
            this.mCurrentText.replace(i, i2, charSequence);
            addCurrentChangeLocked(i, i2, charSequence.length() + i);
        }

        public synchronized void currentSetSelection(int i, int i2) {
            Selection.setSelection(this.mCurrentText, i, i2);
            this.mCurrentSelectionChanged = true;
        }

        public synchronized void currentSetSpan(Object obj, int i, int i2, int i3) {
            this.mCurrentText.setSpan(obj, i, i2, i3);
            addCurrentChangeLocked(i, i2, i2);
        }

        public synchronized void currentRemoveSpan(Object obj) {
            try {
                if (obj == null) {
                    this.mCurrentText.clearSpans();
                    addCurrentChangeLocked(0, this.mCurrentText.length(), this.mCurrentText.length());
                    return;
                }
                int spanStart = this.mCurrentText.getSpanStart(obj);
                int spanEnd = this.mCurrentText.getSpanEnd(obj);
                if (spanStart >= 0 && spanEnd >= 0) {
                    this.mCurrentText.removeSpan(obj);
                    addCurrentChangeLocked(spanStart, spanEnd, spanEnd);
                }
            } catch (Throwable th) {
                throw th;
            }
        }

        public Spanned getCurrentText() {
            return this.mCurrentText;
        }

        private void addShadowChange(int i, int i2, int i3) {
            this.mShadowStart = Math.min(this.mShadowStart, i);
            this.mShadowOldEnd += Math.max(0, i2 - this.mShadowNewEnd);
            this.mShadowNewEnd = i3 + Math.max(0, this.mShadowNewEnd - i2);
        }

        public void shadowReplace(int i, int i2, CharSequence charSequence) {
            this.mShadowText.replace(i, i2, charSequence);
            addShadowChange(i, i2, charSequence.length() + i);
        }

        public void shadowSetSpan(Object obj, int i, int i2, int i3) {
            this.mShadowText.setSpan(obj, i, i2, i3);
            addShadowChange(i, i2, i2);
        }

        public void shadowRemoveSpan(Object obj) {
            if (obj == null) {
                this.mShadowText.clearSpans();
                addShadowChange(0, this.mShadowText.length(), this.mShadowText.length());
                return;
            }
            int spanStart = this.mShadowText.getSpanStart(obj);
            int spanEnd = this.mShadowText.getSpanEnd(obj);
            if (spanStart < 0 || spanEnd < 0) {
                return;
            }
            this.mShadowText.removeSpan(obj);
            addShadowChange(spanStart, spanEnd, spanEnd);
        }

        public Spanned getShadowText() {
            return this.mShadowText;
        }

        private boolean isDiscardingComposition() {
            if (GeckoEditable.isComposing(this.mShadowText)) {
                return !GeckoEditable.isComposing(this.mCurrentText);
            }
            return false;
        }

        public synchronized void syncShadowText(SessionTextInput.EditableListener editableListener) {
            int i;
            if (this.mCurrentStart > this.mCurrentOldEnd && this.mShadowStart > this.mShadowOldEnd) {
                if (this.mCurrentSelectionChanged) {
                    Selection.setSelection(this.mShadowText, Selection.getSelectionStart(this.mCurrentText), Selection.getSelectionEnd(this.mCurrentText));
                    this.mCurrentSelectionChanged = false;
                    if (editableListener != null) {
                        editableListener.onSelectionChange();
                    }
                    return;
                }
                return;
            }
            if (isDiscardingComposition() && editableListener != null) {
                editableListener.onDiscardComposition();
            }
            int iMin = Math.min(this.mShadowStart, this.mCurrentStart);
            int iMax = this.mShadowNewEnd + Math.max(0, this.mCurrentOldEnd - this.mShadowOldEnd);
            int iMax2 = this.mCurrentNewEnd + Math.max(0, this.mShadowOldEnd - this.mCurrentOldEnd);
            for (Object obj : this.mShadowText.getSpans(iMin, iMax, Object.class)) {
                this.mShadowText.removeSpan(obj);
            }
            this.mShadowText.replace(iMin, iMax, (CharSequence) this.mCurrentText, iMin, iMax2);
            for (Object obj2 : this.mCurrentText.getSpans(Math.max(iMin - 1, 0), Math.min(iMax2 + 1, this.mCurrentText.length()), Object.class)) {
                if (obj2 != Selection.SELECTION_START && obj2 != Selection.SELECTION_END) {
                    this.mShadowText.setSpan(obj2, this.mCurrentText.getSpanStart(obj2), this.mCurrentText.getSpanEnd(obj2), this.mCurrentText.getSpanFlags(obj2));
                }
            }
            int selectionStart = Selection.getSelectionStart(this.mCurrentText);
            int selectionEnd = Selection.getSelectionEnd(this.mCurrentText);
            Selection.setSelection(this.mShadowText, selectionStart, selectionEnd);
            if (editableListener != null) {
                editableListener.onTextChange();
                if (this.mCurrentSelectionChanged || (this.mCurrentOldEnd != this.mCurrentNewEnd && (selectionStart >= (i = this.mCurrentStart) || selectionEnd >= i))) {
                    editableListener.onSelectionChange();
                }
            }
            this.mShadowStart = Integer.MAX_VALUE;
            this.mCurrentStart = Integer.MAX_VALUE;
            this.mShadowOldEnd = 0;
            this.mCurrentOldEnd = 0;
            this.mShadowNewEnd = 0;
            this.mCurrentNewEnd = 0;
            this.mCurrentSelectionChanged = false;
        }
    }

    private static boolean checkEqualText(Spanned spanned, Spanned spanned2) {
        if (!spanned.toString().equals(spanned2.toString())) {
            return false;
        }
        Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
        Object[] spans2 = spanned2.getSpans(0, spanned2.length(), Object.class);
        if (spans.length != spans2.length) {
            return false;
        }
        loop0: for (Object obj : spans) {
            for (Object obj2 : spans2) {
                if (obj == obj2) {
                    if (spanned.getSpanStart(obj) != spanned2.getSpanStart(obj2) || spanned.getSpanEnd(obj) != spanned2.getSpanEnd(obj2) || spanned.getSpanFlags(obj) != spanned2.getSpanFlags(obj2)) {
                        break loop0;
                    }
                }
            }
            return false;
        }
        return true;
    }

    private static final class Action {
        static final int TYPE_EVENT = 0;
        static final int TYPE_REMOVE_SPAN = 3;
        static final int TYPE_REPLACE_TEXT = 1;
        static final int TYPE_SET_HANDLER = 4;
        static final int TYPE_SET_SPAN = 2;
        int mEnd;
        Handler mHandler;
        CharSequence mSequence;
        int mSpanFlags;
        Object mSpanObject;
        int mStart;
        final int mType;

        Action(int i) {
            this.mType = i;
        }

        static Action newReplaceText(CharSequence charSequence, int i, int i2) {
            if (i < 0 || i > i2) {
                Log.e(GeckoEditable.LOGTAG, "invalid replace text offsets: " + i + " to " + i2);
                throw new IllegalArgumentException("invalid replace text offsets");
            }
            Action action = new Action(1);
            action.mSequence = charSequence;
            action.mStart = i;
            action.mEnd = i2;
            return action;
        }

        static Action newSetSpan(Object obj, int i, int i2, int i3) {
            if (i < 0 || i > i2) {
                Log.e(GeckoEditable.LOGTAG, "invalid span offsets: " + i + " to " + i2);
                throw new IllegalArgumentException("invalid span offsets");
            }
            Action action = new Action(2);
            action.mSpanObject = obj;
            action.mStart = i;
            action.mEnd = i2;
            action.mSpanFlags = i3;
            return action;
        }

        static Action newRemoveSpan(Object obj) {
            Action action = new Action(3);
            action.mSpanObject = obj;
            return action;
        }

        static Action newSetHandler(Handler handler) {
            Action action = new Action(4);
            action.mHandler = handler;
            return action;
        }
    }

    private void icOfferAction(Action action) {
        int i = action.mType;
        if (i != 0) {
            if (i == 1) {
                this.mText.shadowReplace(action.mStart, action.mEnd, action.mSequence);
            } else if (i == 2) {
                this.mText.shadowSetSpan(action.mSpanObject, action.mStart, action.mEnd, action.mSpanFlags);
            } else if (i == 3) {
                action.mSpanFlags = this.mText.getShadowText().getSpanFlags(action.mSpanObject);
                this.mText.shadowRemoveSpan(action.mSpanObject);
            } else if (i != 4) {
                throw new IllegalStateException("Action not processed");
            }
        }
        if (this.mFocusedChild == null || this.mListener == null) {
            return;
        }
        this.mActions.offer(action);
        try {
            icPerformAction(action);
        } catch (RemoteException e) {
            Log.e(LOGTAG, "Remote call failed", e);
            this.mActions.remove(action);
        }
    }

    private void icPerformAction(Action action) throws RemoteException {
        int i = action.mType;
        if (i != 0) {
            boolean z = true;
            if (i == 1) {
                this.mNeedSync = true;
                if (icMaybeSendComposition(action.mSequence, 1)) {
                    this.mFocusedChild.onImeReplaceText(action.mStart, action.mEnd, action.mSequence.toString());
                    return;
                }
                sendCharKeyEvents(action);
                int selectionStart = Selection.getSelectionStart(this.mText.getShadowText());
                int selectionEnd = Selection.getSelectionEnd(this.mText.getShadowText());
                int i2 = action.mStart;
                int i3 = action.mEnd;
                if (action.mStart == action.mEnd && selectionStart == selectionEnd && action.mStart == selectionStart + action.mSequence.toString().length()) {
                    i2 = -1;
                    i3 = -1;
                }
                this.mFocusedChild.onImeReplaceText(i2, i3, action.mSequence.toString());
                return;
            }
            if (i == 2) {
                if ((action.mSpanFlags & 512) != 0 || ((action.mSpanFlags & 256) == 0 && action.mSpanObject != Selection.SELECTION_START && action.mSpanObject != Selection.SELECTION_END)) {
                    z = false;
                }
                action.mSequence = TextUtils.substring(this.mText.getShadowText(), action.mStart, action.mEnd);
                this.mNeedUpdateComposition |= z;
                if (z) {
                    icMaybeSendComposition(this.mText.getShadowText(), 6);
                }
                this.mFocusedChild.onImeSynchronize();
                return;
            }
            if (i == 3) {
                z = (action.mSpanFlags & 512) == 0 && (action.mSpanFlags & 256) != 0;
                this.mNeedUpdateComposition |= z;
                if (z) {
                    icMaybeSendComposition(this.mText.getShadowText(), 6);
                }
                this.mFocusedChild.onImeSynchronize();
                return;
            }
            if (i != 4) {
                throw new IllegalStateException("Action not processed");
            }
        }
        this.mFocusedChild.onImeSynchronize();
    }

    private KeyEvent[] synthesizeKeyEvents(CharSequence charSequence) {
        try {
            if (this.mKeyMap == null) {
                this.mKeyMap = KeyCharacterMap.load(-1);
            }
            KeyEvent[] events = this.mKeyMap.getEvents(charSequence.toString().toCharArray());
            if (events == null || events.length == 0) {
                return null;
            }
            return events;
        } catch (Exception unused) {
        }
    }

    private void sendCharKeyEvents(Action action) throws RemoteException {
        KeyEvent[] keyEventArrSynthesizeKeyEvents;
        if (action.mSequence.length() == 1) {
            if ((!(action.mSequence instanceof Spannable) || ((Spannable) action.mSequence).nextSpanTransition(-1, Integer.MAX_VALUE, null) >= Integer.MAX_VALUE) && (keyEventArrSynthesizeKeyEvents = synthesizeKeyEvents(action.mSequence)) != null) {
                for (KeyEvent keyEvent : keyEventArrSynthesizeKeyEvents) {
                    if (!KeyEvent.isModifierKey(keyEvent.getKeyCode()) && (keyEvent.getAction() != 1 || !this.mSuppressKeyUp)) {
                        onKeyEvent(this.mFocusedChild, keyEvent, keyEvent.getAction(), 0, true);
                    }
                }
            }
        }
    }

    public GeckoEditable(GeckoSession geckoSession) {
        this.mSession = new WeakReference<>(geckoSession);
        Handler uiHandler = ThreadUtils.getUiHandler();
        this.mIcPostHandler = uiHandler;
        this.mIcRunHandler = uiHandler;
    }

    @Override // org.mozilla.gecko.IGeckoEditableParent
    public void setDefaultChild(IGeckoEditableChild iGeckoEditableChild) {
        this.mDefaultChild = iGeckoEditableChild;
    }

    public void setListener(final SessionTextInput.EditableListener editableListener) {
        this.mIcPostHandler.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.1
            @Override // java.lang.Runnable
            public void run() {
                GeckoEditable.this.mListener = editableListener;
            }
        });
    }

    private boolean onIcThread() {
        return this.mIcRunHandler.getLooper() == Looper.myLooper();
    }

    private void assertOnIcThread() {
        ThreadUtils.assertOnThread(this.mIcRunHandler.getLooper().getThread(), ThreadUtils.AssertBehavior.THROW);
    }

    private Object getField(Object obj, String str, Object obj2) {
        try {
            return obj.getClass().getField(str).get(obj);
        } catch (Exception unused) {
            return obj2;
        }
    }

    private boolean icMaybeSendComposition(CharSequence charSequence, int i) throws RemoteException {
        int i2;
        int i3;
        boolean z = (i & 1) != 0;
        boolean z2 = (i & 2) != 0;
        int i4 = (i & 4) != 0 ? 1 : 0;
        if (i4 == 0) {
            this.mNeedUpdateComposition = false;
        }
        int selectionStart = Selection.getSelectionStart(charSequence);
        int selectionEnd = Selection.getSelectionEnd(charSequence);
        if (charSequence instanceof Spanned) {
            Spanned spanned = (Spanned) charSequence;
            Object[] spans = spanned.getSpans(0, spanned.length(), Object.class);
            int i5 = z ? 0 : Integer.MAX_VALUE;
            int length = z ? spanned.length() : 0;
            boolean z3 = false;
            for (Object obj : spans) {
                if ((spanned.getSpanFlags(obj) & 256) != 0) {
                    if (z) {
                        z3 = true;
                        break;
                    }
                    int iMin = Math.min(i5, spanned.getSpanStart(obj));
                    z3 = true;
                    length = Math.max(length, spanned.getSpanEnd(obj));
                    i5 = iMin;
                }
            }
            if (!z || (selectionStart >= 0 && selectionEnd >= 0)) {
                i2 = selectionStart;
                i3 = selectionEnd;
            } else {
                i2 = length;
                i3 = i2;
            }
            if (z3 && i2 >= i5 && i3 <= length) {
                icSendComposition(spanned, i2, i3, i5, length);
                if (z2) {
                    this.mFocusedChild.onImeUpdateComposition(i5, length, i4);
                }
                return true;
            }
            selectionEnd = i3;
            selectionStart = i2;
        }
        if (!z2) {
            return false;
        }
        Spanned currentText = this.mText.getCurrentText();
        if (Selection.getSelectionStart(currentText) == selectionStart && Selection.getSelectionEnd(currentText) == selectionEnd) {
            return false;
        }
        this.mFocusedChild.onImeUpdateComposition(selectionStart, selectionEnd, i4);
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void icSendComposition(Spanned spanned, int i, int i2, int i3, int i4) throws RemoteException {
        int i5;
        int i6;
        int color;
        int i7;
        int i8;
        int i9;
        int i10;
        boolean z;
        int i11;
        int i12;
        if (i2 >= i3 && i2 <= i4) {
            int i13 = i2 - i3;
            this.mFocusedChild.onImeAddCompositionRange(i13, i13, 1, 0, 0, false, 0, 0, 0);
        }
        TextPaint textPaint = new TextPaint();
        TextPaint textPaint2 = new TextPaint();
        int i14 = 0;
        textPaint2.setColor(0);
        int i15 = i3;
        while (true) {
            int iNextSpanTransition = spanned.nextSpanTransition(i15, i4, Object.class);
            if (i > i15 && i < iNextSpanTransition) {
                iNextSpanTransition = i;
            } else if (i2 > i15 && i2 < iNextSpanTransition) {
                iNextSpanTransition = i2;
            }
            CharacterStyle[] characterStyleArr = (CharacterStyle[]) spanned.getSpans(i15, iNextSpanTransition, CharacterStyle.class);
            if (characterStyleArr.length == 0) {
                int i16 = (i == i15 && i2 == iNextSpanTransition) ? 3 : 2;
                i10 = i14;
                i9 = i10;
                int i17 = i9;
                i11 = i17 == true ? 1 : 0;
                i12 = i11 == true ? 1 : 0;
                i7 = i12 == true ? 1 : 0;
                i8 = i16;
                z = i17;
            } else {
                int i18 = (i == i15 && i2 == iNextSpanTransition) ? 5 : 4;
                textPaint.set(textPaint2);
                int length = characterStyleArr.length;
                for (int i19 = i14; i19 < length; i19++) {
                    characterStyleArr[i19].updateDrawState(textPaint);
                }
                int iIntValue = ((Integer) getField(textPaint, "underlineColor", Integer.valueOf(i14))).intValue();
                float fFloatValue = ((Float) getField(textPaint, "underlineThickness", Float.valueOf(0.0f))).floatValue();
                int i20 = 1;
                if (iIntValue != 0) {
                    i20 = 9;
                    if (fFloatValue <= 0.5f) {
                        i5 = 2;
                    } else if (fFloatValue >= 2.0f) {
                        i5 = 1;
                        i20 = 9;
                        i6 = 1;
                    } else {
                        i5 = 1;
                    }
                    i6 = i14;
                } else if (textPaint.isUnderlineText()) {
                    iIntValue = i14;
                    i6 = iIntValue;
                    i5 = 1;
                } else {
                    iIntValue = i14;
                    i5 = iIntValue;
                    i20 = i5;
                    i6 = i20;
                }
                if (textPaint.getColor() != 0) {
                    i20 |= 2;
                    color = textPaint.getColor();
                } else {
                    color = i14;
                }
                if (textPaint.bgColor != 0) {
                    i12 = textPaint.bgColor;
                    i7 = iIntValue;
                    i8 = i18;
                    i9 = i5;
                    i10 = i20 | 4;
                    z = i6;
                    i11 = color;
                } else {
                    i7 = iIntValue;
                    i8 = i18;
                    i9 = i5;
                    i10 = i20;
                    z = i6;
                    i11 = color;
                    i12 = 0;
                }
            }
            this.mFocusedChild.onImeAddCompositionRange(i15 - i3, iNextSpanTransition - i3, i8, i10, i9, z, i11, i12, i7);
            if (iNextSpanTransition >= i4) {
                return;
            }
            i15 = iNextSpanTransition;
            i14 = 0;
        }
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableClient
    public void sendKeyEvent(View view, int i, KeyEvent keyEvent) {
        boolean zOnKeyOther;
        Editable editable = this.mProxy;
        TextKeyListener textKeyListener = TextKeyListener.getInstance();
        KeyEvent keyEventTranslateKey = translateKey(keyEvent.getKeyCode(), keyEvent);
        if (!ThreadUtils.isOnUiThread()) {
            view = null;
        }
        int keyCode = keyEventTranslateKey.getKeyCode();
        if (shouldSkipKeyListener(keyCode, keyEventTranslateKey)) {
            zOnKeyOther = false;
        } else if (i == 0) {
            setSuppressKeyUp(true);
            zOnKeyOther = textKeyListener.onKeyDown(view, editable, keyCode, keyEventTranslateKey);
        } else if (i == 1) {
            zOnKeyOther = textKeyListener.onKeyUp(view, editable, keyCode, keyEventTranslateKey);
        } else {
            zOnKeyOther = textKeyListener.onKeyOther(view, editable, keyEventTranslateKey);
        }
        if (!zOnKeyOther) {
            sendKeyEvent(keyEventTranslateKey, i, TextKeyListener.getMetaState(editable));
        }
        if (i == 0) {
            if (!zOnKeyOther) {
                TextKeyListener.adjustMetaAfterKeypress(editable);
            }
            setSuppressKeyUp(false);
        }
    }

    private void sendKeyEvent(KeyEvent keyEvent, int i, int i2) {
        int selectionStart;
        int selectionEnd;
        try {
            if (this.mFocusedChild == null) {
                IGeckoEditableChild iGeckoEditableChild = this.mDefaultChild;
                if (iGeckoEditableChild == null) {
                    Log.w(LOGTAG, "Discarding key event");
                    return;
                } else {
                    onKeyEvent(iGeckoEditableChild, keyEvent, i, i2, false);
                    return;
                }
            }
            boolean z = i == 0;
            if (isComposing(this.mText.getShadowText()) && i == 0 && keyEvent.hasNoModifiers() && (selectionStart = Selection.getSelectionStart(this.mText.getShadowText())) == (selectionEnd = Selection.getSelectionEnd(this.mText.getShadowText()))) {
                int keyCode = keyEvent.getKeyCode();
                if (keyCode == 21) {
                    if (getComposingStart(this.mText.getShadowText()) < selectionStart) {
                        int i3 = selectionStart - 1;
                        Selection.setSelection(getEditable(), i3, i3);
                        this.mNeedUpdateComposition = true;
                    } else if (selectionStart == 0) {
                    }
                    z = false;
                } else if (keyCode == 22) {
                    if (getComposingEnd(this.mText.getShadowText()) > selectionEnd) {
                        int i4 = selectionStart + 1;
                        Selection.setSelection(getEditable(), i4, i4);
                        this.mNeedUpdateComposition = true;
                    } else if (selectionEnd == this.mText.getShadowText().length()) {
                    }
                    z = false;
                }
            }
            if (this.mNeedUpdateComposition) {
                icMaybeSendComposition(this.mText.getShadowText(), 2);
            }
            if (z) {
                this.mFocusedChild.onImeRequestCommit();
            }
            onKeyEvent(this.mFocusedChild, keyEvent, i, i2, false);
            icOfferAction(new Action(0));
        } catch (RemoteException e) {
            Log.e(LOGTAG, "Remote call failed", e);
        }
    }

    private boolean shouldSkipKeyListener(int i, KeyEvent keyEvent) {
        return this.mIMEState == 0 || i == 66 || i == 61 || i == 67 || i == 112;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0012  */
    private static KeyEvent translateSonyXperiaGamepadKeys(int i, KeyEvent keyEvent) {
        boolean zAreSonyXperiaGamepadKeysSwapped = areSonyXperiaGamepadKeysSwapped();
        int i2 = 96;
        if (i != 4) {
            if (i != 23) {
                return keyEvent;
            }
            if (zAreSonyXperiaGamepadKeysSwapped) {
                i2 = 97;
            }
        } else if (!zAreSonyXperiaGamepadKeysSwapped) {
            i2 = 97;
        }
        return new KeyEvent(keyEvent.getAction(), i2);
    }

    private static boolean isSonyXperiaGamepadKeyEvent(KeyEvent keyEvent) {
        return keyEvent.getDeviceId() == SONY_XPERIA_GAMEPAD_DEVICE_ID && "Sony Ericsson".equals(Build.MANUFACTURER) && ("R800".equals(Build.MODEL) || "R800i".equals(Build.MODEL));
    }

    private static boolean areSonyXperiaGamepadKeysSwapped() {
        int[] deviceIds = InputDevice.getDeviceIds();
        for (int i = 0; deviceIds != null && i < deviceIds.length; i++) {
            KeyCharacterMap keyCharacterMapLoad = KeyCharacterMap.load(deviceIds[i]);
            if (keyCharacterMapLoad != null && 9675 == keyCharacterMapLoad.getDisplayLabel(23)) {
                return true;
            }
        }
        return false;
    }

    private KeyEvent translateKey(int i, KeyEvent keyEvent) {
        return isSonyXperiaGamepadKeyEvent(keyEvent) ? translateSonyXperiaGamepadKeys(i, keyEvent) : keyEvent;
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableClient
    public Editable getEditable() {
        if (onIcThread() && this.mListener != null) {
            return this.mProxy;
        }
        return null;
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableClient
    public void setBatchMode(boolean z) {
        Editable editable;
        if (onIcThread()) {
            this.mInBatchMode = z;
            if (!z && this.mFocusedChild != null && (editable = getEditable()) != null && !isComposing(editable)) {
                try {
                    this.mFocusedChild.onImeRequestCommit();
                } catch (RemoteException e) {
                    Log.e(LOGTAG, "Remote call failed", e);
                }
            }
            if (z || !this.mNeedSync) {
                return;
            }
            icSyncShadowText();
        }
    }

    void icSyncShadowText() {
        if (this.mListener == null) {
            return;
        }
        if (this.mInBatchMode || !this.mActions.isEmpty()) {
            this.mNeedSync = true;
        } else {
            this.mNeedSync = false;
            this.mText.syncShadowText(this.mListener);
        }
    }

    private void setSuppressKeyUp(boolean z) {
        this.mSuppressKeyUp = z;
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableClient
    public Handler setInputConnectionHandler(final Handler handler) {
        Handler handler2 = this.mIcRunHandler;
        if (handler == handler2) {
            return handler2;
        }
        handler.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.2
            @Override // java.lang.Runnable
            public void run() {
                synchronized (handler) {
                    while (true) {
                        Handler handler3 = GeckoEditable.this.mIcRunHandler;
                        Handler handler4 = handler;
                        if (handler3 != handler4) {
                            try {
                                handler4.wait();
                            } catch (InterruptedException unused) {
                            }
                        }
                    }
                }
            }
        });
        icOfferAction(Action.newSetHandler(handler));
        return handler;
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableClient
    public void postToInputConnection(Runnable runnable) {
        this.mIcPostHandler.post(runnable);
    }

    @Override // org.mozilla.geckoview.SessionTextInput.EditableClient
    public void requestCursorUpdates(int i) {
        try {
            IGeckoEditableChild iGeckoEditableChild = this.mFocusedChild;
            if (iGeckoEditableChild != null) {
                iGeckoEditableChild.onImeRequestCursorUpdates(i);
            }
        } catch (RemoteException e) {
            Log.e(LOGTAG, "Remote call failed", e);
        }
    }

    private void geckoSetIcHandler(final Handler handler) {
        this.mIcPostHandler.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.3
            @Override // java.lang.Runnable
            public void run() {
                synchronized (handler) {
                    GeckoEditable.this.mIcRunHandler = handler;
                    handler.notify();
                }
            }
        });
        this.mIcPostHandler = handler;
    }

    private void geckoActionReply(Action action) {
        if (action == null) {
            Log.w(LOGTAG, "Mismatched reply");
            return;
        }
        int i = action.mType;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.mText.currentRemoveSpan(action.mSpanObject);
                    return;
                } else {
                    if (i != 4) {
                        return;
                    }
                    geckoSetIcHandler(action.mHandler);
                    return;
                }
            }
            int length = this.mText.getCurrentText().length();
            if (action.mStart > length || action.mEnd > length || !TextUtils.substring(this.mText.getCurrentText(), action.mStart, action.mEnd).equals(action.mSequence)) {
                return;
            }
            if ((action.mSpanObject == Selection.SELECTION_START || action.mSpanObject == Selection.SELECTION_END) && ((action.mStart < this.mLastTextChangeStart && action.mEnd < this.mLastTextChangeStart) || (action.mStart > this.mLastTextChangeOldEnd && action.mEnd > this.mLastTextChangeOldEnd))) {
                this.mLastTextChangeReplacedSelection = false;
            }
            this.mText.currentSetSpan(action.mSpanObject, action.mStart, action.mEnd, action.mSpanFlags);
            return;
        }
        Spanned currentText = this.mText.getCurrentText();
        int length2 = action.mStart + action.mSequence.length();
        int i2 = this.mLastTextChangeStart;
        int i3 = this.mLastTextChangeNewEnd;
        if (i2 > i3 || i3 > currentText.length() || action.mStart < this.mLastTextChangeStart || length2 > this.mLastTextChangeNewEnd) {
            return;
        }
        int iIndexOf = TextUtils.indexOf(currentText, action.mSequence, action.mStart, this.mLastTextChangeNewEnd);
        if (iIndexOf < 0) {
            int i4 = action.mStart;
            int i5 = this.mLastTextChangeStart;
            if (i4 != i5 && (iIndexOf = TextUtils.substring(currentText, i5, length2).lastIndexOf(action.mSequence.toString())) >= 0) {
                iIndexOf += this.mLastTextChangeStart;
            }
        }
        if (iIndexOf < 0) {
            return;
        }
        int selectionStart = Selection.getSelectionStart(currentText);
        int selectionEnd = Selection.getSelectionEnd(currentText);
        this.mText.currentReplace(iIndexOf, action.mSequence.length() + iIndexOf, action.mSequence);
        this.mText.currentSetSelection(selectionStart, selectionEnd);
        this.mIgnoreSelectionChange = !this.mLastTextChangeReplacedSelection;
    }

    private synchronized boolean binderCheckToken(IBinder iBinder, boolean z) {
        IBinder iBinder2 = this.mFocusedToken;
        if (iBinder2 != iBinder && (iBinder2 != null || !z)) {
            Log.w(LOGTAG, "Invalid token");
            return false;
        }
        return true;
    }

    @Override // org.mozilla.gecko.IGeckoEditableParent
    public void notifyIME(final IGeckoEditableChild iGeckoEditableChild, final int i) {
        IBinder iBinderAsBinder = iGeckoEditableChild.asBinder();
        if (i == -3) {
            synchronized (this) {
                IBinder iBinder = this.mFocusedToken;
                if (iBinder != null && iBinder != iBinderAsBinder && iBinder.pingBinder()) {
                    Log.w(LOGTAG, "Already focused");
                    return;
                } else {
                    this.mFocusedToken = iBinderAsBinder;
                    return;
                }
            }
        }
        if (i == -2) {
            ThreadUtils.assertOnGeckoThread();
        } else if (!binderCheckToken(iBinderAsBinder, false)) {
            return;
        }
        if (i == 2) {
            synchronized (this) {
                onTextChange(iBinderAsBinder, "", 0, Integer.MAX_VALUE);
                this.mActions.clear();
                this.mFocusedToken = null;
            }
        } else if (i == -1) {
            geckoActionReply(this.mActions.poll());
            if (!this.mActions.isEmpty()) {
                return;
            }
        }
        this.mIcPostHandler.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.4
            @Override // java.lang.Runnable
            public void run() {
                GeckoEditable.this.icNotifyIME(iGeckoEditableChild, i);
            }
        });
    }

    void icNotifyIME(IGeckoEditableChild iGeckoEditableChild, int i) {
        if (i == -1) {
            if (this.mNeedSync) {
                icSyncShadowText();
                return;
            }
            return;
        }
        if (i == -2) {
            toggleSoftInput(true, this.mIMEState);
            return;
        }
        if (i == 8) {
            if (isComposing(this.mText.getShadowText())) {
                return;
            }
            icRestartInput(2, false);
            return;
        }
        if (i == 1) {
            if (this.mFocusedChild != null) {
                icRestartInput(1, false);
            }
            this.mFocusedChild = iGeckoEditableChild;
            this.mNeedSync = false;
            this.mText.syncShadowText(null);
            if (this.mIMEState == 0) {
                this.mIMEState = -1;
            } else {
                icRestartInput(0, true);
            }
        } else if (i == 2) {
            if (this.mFocusedChild != null) {
                this.mFocusedChild = null;
                icRestartInput(1, true);
            }
        } else {
            throw new IllegalArgumentException("Invalid notifyIME type: " + i);
        }
        SessionTextInput.EditableListener editableListener = this.mListener;
        if (editableListener != null) {
            editableListener.notifyIME(i);
        }
    }

    @Override // org.mozilla.gecko.IGeckoEditableParent
    public void notifyIMEContext(IBinder iBinder, final int i, final String str, final String str2, final String str3, final String str4, final int i2) {
        if (iBinder == this.mDefaultChild.asBinder() || binderCheckToken(iBinder, false)) {
            this.mIcPostHandler.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.5
                @Override // java.lang.Runnable
                public void run() {
                    GeckoEditable.this.icNotifyIMEContext(i, str, str2, str3, str4, i2);
                }
            });
        }
    }

    void icNotifyIMEContext(int i, String str, String str2, String str3, String str4, int i2) {
        if ((str != null && (str.equalsIgnoreCase("date") || str.equalsIgnoreCase("time") || str.equalsIgnoreCase("month") || str.equalsIgnoreCase("week") || str.equalsIgnoreCase("datetime-local"))) || (str2 != null && str2.equals("none"))) {
            i = 0;
        }
        int i3 = this.mIMEState;
        this.mIMEState = i;
        this.mIMETypeHint = str == null ? "" : str;
        this.mIMEModeHint = str2 == null ? "" : str2;
        this.mIMEActionHint = str3 == null ? "" : str3;
        if (str4 == null) {
            str4 = "";
        }
        this.mIMEAutocapitalize = str4;
        this.mIMEFlags = i2;
        SessionTextInput.EditableListener editableListener = this.mListener;
        if (editableListener != null) {
            editableListener.notifyIMEContext(i, str, str2, str3, i2);
        }
        if (i == 0 || this.mFocusedChild == null) {
            return;
        }
        if (i3 == -1) {
            icRestartInput(0, true);
        } else if (i3 != 0) {
            icRestartInput(2, false);
        }
    }

    private void icRestartInput(final int i, final boolean z) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.6
            @Override // java.lang.Runnable
            public void run() {
                GeckoSession geckoSession = GeckoEditable.this.mSession.get();
                if (geckoSession != null) {
                    geckoSession.getTextInput().getDelegate().restartInput(geckoSession, i);
                }
                if (z) {
                    GeckoEditable.this.postToInputConnection(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.6.1
                        @Override // java.lang.Runnable
                        public void run() {
                            int i2 = GeckoEditable.this.mIMEState;
                            if (i == 1 && GeckoEditable.this.mFocusedChild == null) {
                                i2 = 0;
                            }
                            GeckoEditable.this.toggleSoftInput(false, i2);
                        }
                    });
                }
            }
        });
    }

    public void onCreateInputConnection(EditorInfo editorInfo) {
        int i;
        int i2 = this.mIMEState;
        String str = this.mIMETypeHint;
        String str2 = this.mIMEModeHint;
        String str3 = this.mIMEActionHint;
        String str4 = this.mIMEAutocapitalize;
        int i3 = this.mIMEFlags;
        editorInfo.imeOptions = 1;
        editorInfo.actionLabel = null;
        if (str2.equals("none")) {
            editorInfo.inputType = 0;
            toggleSoftInput(true, 0);
            return;
        }
        if (i2 == 0) {
            editorInfo.inputType = 0;
            toggleSoftInput(false, i2);
            return;
        }
        editorInfo.inputType = 1;
        if (i2 == 2 || Configure.SharedPreferencesKeys.PASSWORD.equalsIgnoreCase(str)) {
            editorInfo.inputType |= 128;
        } else if (str.equalsIgnoreCase("url") || str2.equals("mozAwesomebar")) {
            editorInfo.inputType |= 16;
        } else if (str.equalsIgnoreCase("email")) {
            editorInfo.inputType |= 32;
        } else if (str.equalsIgnoreCase("tel")) {
            editorInfo.inputType = 3;
        } else if (str.equalsIgnoreCase("number") || str.equalsIgnoreCase("range")) {
            editorInfo.inputType = 8194;
        } else if (str2.equals("tel")) {
            editorInfo.inputType = 3;
        } else if (str2.equals("url")) {
            editorInfo.inputType = 16;
        } else if (str2.equals("email")) {
            editorInfo.inputType |= 32;
        } else if (str2.equals("numeric")) {
            editorInfo.inputType = 2;
        } else if (str2.equals("decimal")) {
            editorInfo.inputType = 8194;
        } else {
            editorInfo.inputType |= 294912;
        }
        if (str4.equals("characters")) {
            editorInfo.inputType |= 4096;
        } else if (!str4.equals("none")) {
            if (str4.equals("sentences")) {
                editorInfo.inputType |= 16384;
            } else if (str4.equals("words")) {
                editorInfo.inputType |= 8192;
            } else if (str2.length() == 0 && (editorInfo.inputType & 262144) != 0 && !str.equalsIgnoreCase("text")) {
                editorInfo.inputType |= 16384;
            }
        }
        if (str3.equals("enter")) {
            editorInfo.imeOptions = 1;
            i = 1;
        } else {
            if (str3.equals("go")) {
                editorInfo.imeOptions = 2;
            } else if (str3.equals("done")) {
                editorInfo.imeOptions = 6;
            } else if (str3.equals("next") || str3.equals("maybenext")) {
                editorInfo.imeOptions = 5;
            } else if (str3.equals("previous")) {
                editorInfo.imeOptions = 7;
            } else if (str3.equals("search") || str.equals("search")) {
                editorInfo.imeOptions = 3;
            } else if (str3.equals("send")) {
                editorInfo.imeOptions = 4;
            } else if (str3.length() > 0) {
                editorInfo.actionLabel = str3;
            }
            i = 1;
        }
        if ((i & i3) != 0) {
            editorInfo.imeOptions |= 16777216;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Spanned currentText = this.mText.getCurrentText();
            editorInfo.initialSelStart = Selection.getSelectionStart(currentText);
            editorInfo.initialSelEnd = Selection.getSelectionEnd(currentText);
            editorInfo.setInitialSurroundingText(currentText);
        }
        toggleSoftInput(false, i2);
    }

    void toggleSoftInput(final boolean z, final int i) {
        final int i2 = this.mIMEFlags;
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.7
            @Override // java.lang.Runnable
            public void run() {
                try {
                    boolean z2 = GeckoEditable.this.mSoftInputReentrancyGuard.incrementAndGet() > 1;
                    GeckoSession geckoSession = GeckoEditable.this.mSession.get();
                    if (geckoSession != null) {
                        View view = geckoSession.getTextInput().getView();
                        boolean z3 = view == null || view.hasFocus();
                        boolean z4 = (i2 & 2) != 0;
                        if (z || (!z2 && z3 && z4)) {
                            if (i == 0) {
                                geckoSession.getTextInput().getDelegate().hideSoftInput(geckoSession);
                            } else {
                                GeckoBundle geckoBundle = new GeckoBundle();
                                geckoBundle.putBoolean("force", z ? false : true);
                                geckoSession.getEventDispatcher().dispatch("GeckoView:ZoomToInput", geckoBundle);
                                geckoSession.getTextInput().getDelegate().showSoftInput(geckoSession);
                            }
                        }
                    }
                } finally {
                    GeckoEditable.this.mSoftInputReentrancyGuard.decrementAndGet();
                }
            }
        });
    }

    @Override // org.mozilla.gecko.IGeckoEditableParent
    public void onSelectionChange(IBinder iBinder, int i, int i2, boolean z) {
        if (binderCheckToken(iBinder, false)) {
            if (this.mIgnoreSelectionChange) {
                this.mIgnoreSelectionChange = false;
            } else {
                this.mText.currentSetSelection(i, i2);
            }
            this.mLastTextChangeStart = Integer.MAX_VALUE;
            this.mLastTextChangeOldEnd = -1;
            this.mLastTextChangeNewEnd = -1;
            this.mLastTextChangeReplacedSelection = false;
            if (z) {
                return;
            }
            this.mIcPostHandler.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.8
                @Override // java.lang.Runnable
                public void run() {
                    GeckoEditable.this.icSyncShadowText();
                }
            });
        }
    }

    private boolean geckoIsSameText(int i, int i2, CharSequence charSequence) {
        int i3 = i2 - i;
        return i3 == charSequence.length() && TextUtils.regionMatches(this.mText.getCurrentText(), i, charSequence, 0, i3);
    }

    @Override // org.mozilla.gecko.IGeckoEditableParent
    public void onTextChange(IBinder iBinder, CharSequence charSequence, int i, int i2) {
        boolean z = false;
        if (binderCheckToken(iBinder, false)) {
            if (i2 >= 1073741823) {
                this.mActions.clear();
            }
            int length = this.mText.getCurrentText().length();
            int i3 = i2 > length ? length : i2;
            int length2 = charSequence.length() + i;
            if (i == 0 && i2 > length) {
                this.mText.currentReplace(0, length, "");
                this.mText.currentReplace(0, 0, charSequence);
                this.mIgnoreSelectionChange = false;
                this.mLastTextChangeStart = Integer.MAX_VALUE;
                this.mLastTextChangeOldEnd = -1;
                this.mLastTextChangeNewEnd = -1;
                this.mLastTextChangeReplacedSelection = false;
                return;
            }
            if (!geckoIsSameText(i, i3, charSequence)) {
                Spanned currentText = this.mText.getCurrentText();
                int selectionStart = Selection.getSelectionStart(currentText);
                int selectionEnd = Selection.getSelectionEnd(currentText);
                boolean z2 = this.mLastTextChangeReplacedSelection;
                if ((selectionStart >= i && selectionStart <= i3) || (selectionEnd >= i && selectionEnd <= i3)) {
                    z = true;
                }
                this.mLastTextChangeReplacedSelection = z2 | z;
                this.mText.currentReplace(i, i3, "");
                this.mText.currentReplace(i, i, charSequence);
                this.mLastTextChangeStart = Math.min(i, this.mLastTextChangeStart);
                this.mLastTextChangeOldEnd = Math.max(i3, this.mLastTextChangeOldEnd);
                this.mLastTextChangeNewEnd = Math.max(length2, this.mLastTextChangeNewEnd);
                return;
            }
            Action actionPeek = this.mActions.peek();
            if (this.mIgnoreSelectionChange || (actionPeek != null && (actionPeek.mType == 1 || actionPeek.mType == 2 || actionPeek.mType == 3))) {
                z = true;
            }
            this.mIgnoreSelectionChange = z;
            this.mLastTextChangeStart = Math.min(i, this.mLastTextChangeStart);
            this.mLastTextChangeOldEnd = Math.max(i3, this.mLastTextChangeOldEnd);
            this.mLastTextChangeNewEnd = Math.max(length2, this.mLastTextChangeNewEnd);
        }
    }

    @Override // org.mozilla.gecko.IGeckoEditableParent
    public void onDefaultKeyEvent(IBinder iBinder, final KeyEvent keyEvent) {
        if (binderCheckToken(iBinder, true)) {
            this.mIcPostHandler.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.9
                @Override // java.lang.Runnable
                public void run() {
                    if (GeckoEditable.this.mListener == null) {
                        return;
                    }
                    GeckoEditable.this.mListener.onDefaultKeyEvent(keyEvent);
                }
            });
        }
    }

    @Override // org.mozilla.gecko.IGeckoEditableParent
    public void updateCompositionRects(IBinder iBinder, final RectF[] rectFArr) {
        if (binderCheckToken(iBinder, false)) {
            this.mIcPostHandler.post(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.10
                @Override // java.lang.Runnable
                public void run() {
                    if (GeckoEditable.this.mListener == null) {
                        return;
                    }
                    GeckoEditable.this.mListener.updateCompositionRects(rectFArr);
                }
            });
        }
    }

    static String getConstantName(Class<?> cls, String str, Object obj) {
        Field[] declaredFields = cls.getDeclaredFields();
        int length = declaredFields.length;
        for (int i = 0; i < length; i++) {
            Field field = declaredFields[i];
            try {
                if (field.getName().startsWith(str) && field.get(null).equals(obj)) {
                    return field.getName();
                }
            } catch (IllegalAccessException unused) {
            }
        }
        return String.valueOf(obj);
    }

    private static String getPrintableChar(char c) {
        if (c < ' ' || c > '~') {
            return c == '\n' ? "↲" : String.format("\\u%04x", Integer.valueOf(c));
        }
        return String.valueOf(c);
    }

    static StringBuilder debugAppend(StringBuilder sb, Object obj) {
        if (obj == null) {
            sb.append("null");
        } else if (obj instanceof GeckoEditable) {
            sb.append(LOGTAG);
        } else if (obj instanceof GeckoEditableChild) {
            sb.append("GeckoEditableChild");
        } else if (Proxy.isProxyClass(obj.getClass())) {
            debugAppend(sb, Proxy.getInvocationHandler(obj));
        } else if (obj instanceof Character) {
            sb.append('\'').append(getPrintableChar(((Character) obj).charValue())).append('\'');
        } else if (obj instanceof CharSequence) {
            String string = obj.toString();
            sb.append('\"');
            for (int i = 0; i < string.length(); i++) {
                char cCharAt = string.charAt(i);
                if (cCharAt >= ' ' && cCharAt <= '~') {
                    sb.append(cCharAt);
                } else {
                    sb.append(getPrintableChar(cCharAt));
                }
            }
            sb.append('\"');
        } else if (obj.getClass().isArray()) {
            sb.append(obj.getClass().getComponentType().getSimpleName()).append('[').append(Array.getLength(obj)).append(']');
        } else {
            sb.append(obj);
        }
        return sb;
    }

    @Override // java.lang.reflect.InvocationHandler
    public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
        Class<?> declaringClass = method.getDeclaringClass();
        return method.invoke((declaringClass == Editable.class || declaringClass == Appendable.class || declaringClass == Spannable.class) ? this : this.mText.getShadowText(), objArr);
    }

    @Override // android.text.Spannable
    public void removeSpan(Object obj) {
        if (obj == null) {
            return;
        }
        if (obj == Selection.SELECTION_START || obj == Selection.SELECTION_END) {
            Log.w(LOGTAG, "selection removed with removeSpan()");
        }
        icOfferAction(Action.newRemoveSpan(obj));
    }

    @Override // android.text.Spannable
    public void setSpan(Object obj, int i, int i2, int i3) {
        icOfferAction(Action.newSetSpan(obj, i, i2, i3));
    }

    @Override // android.text.Editable, java.lang.Appendable
    public Editable append(CharSequence charSequence) {
        return replace(this.mProxy.length(), this.mProxy.length(), charSequence, 0, charSequence.length());
    }

    @Override // android.text.Editable, java.lang.Appendable
    public Editable append(CharSequence charSequence, int i, int i2) {
        return replace(this.mProxy.length(), this.mProxy.length(), charSequence, i, i2);
    }

    @Override // android.text.Editable, java.lang.Appendable
    public Editable append(char c) {
        return replace(this.mProxy.length(), this.mProxy.length(), String.valueOf(c), 0, 1);
    }

    @Override // android.text.Editable
    public InputFilter[] getFilters() {
        return this.mFilters;
    }

    @Override // android.text.Editable
    public void setFilters(InputFilter[] inputFilterArr) {
        this.mFilters = inputFilterArr;
    }

    @Override // android.text.Editable
    public void clearSpans() {
        Log.w(LOGTAG, "selection cleared with clearSpans()");
        icOfferAction(Action.newRemoveSpan(null));
    }

    @Override // android.text.Editable
    public Editable replace(int i, int i2, CharSequence charSequence, int i3, int i4) {
        if (i3 < 0 || i3 > i4 || i4 > charSequence.length()) {
            Log.e(LOGTAG, "invalid replace offsets: " + i3 + " to " + i4 + ", length: " + charSequence.length());
            throw new IllegalArgumentException("invalid replace offsets");
        }
        CharSequence charSequenceSubSequence = (i3 == 0 && i4 == charSequence.length()) ? charSequence : charSequence.subSequence(i3, i4);
        if (this.mFilters != null) {
            int i5 = 0;
            while (true) {
                InputFilter[] inputFilterArr = this.mFilters;
                if (i5 >= inputFilterArr.length) {
                    break;
                }
                CharSequence charSequenceFilter = inputFilterArr[i5].filter(charSequenceSubSequence, 0, charSequenceSubSequence.length(), this.mProxy, i, i2);
                if (charSequenceFilter != null) {
                    charSequenceSubSequence = charSequenceFilter;
                }
                i5++;
            }
        }
        if (charSequenceSubSequence == charSequence) {
            charSequenceSubSequence = new SpannableString(charSequence);
        }
        icOfferAction(Action.newReplaceText(charSequenceSubSequence, Math.min(i, i2), Math.max(i, i2)));
        return this.mProxy;
    }

    @Override // android.text.Editable
    public void clear() {
        replace(0, this.mProxy.length(), "", 0, 0);
    }

    @Override // android.text.Editable
    public Editable delete(int i, int i2) {
        return replace(i, i2, "", 0, 0);
    }

    @Override // android.text.Editable
    public Editable insert(int i, CharSequence charSequence, int i2, int i3) {
        return replace(i, i, charSequence, i2, i3);
    }

    @Override // android.text.Editable
    public Editable insert(int i, CharSequence charSequence) {
        return replace(i, i, charSequence, 0, charSequence.length());
    }

    @Override // android.text.Editable
    public Editable replace(int i, int i2, CharSequence charSequence) {
        return replace(i, i2, charSequence, 0, charSequence.length());
    }

    @Override // android.text.GetChars
    public void getChars(int i, int i2, char[] cArr, int i3) {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // android.text.Spanned
    public int getSpanEnd(Object obj) {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // android.text.Spanned
    public int getSpanFlags(Object obj) {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // android.text.Spanned
    public int getSpanStart(Object obj) {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // android.text.Spanned
    public <T> T[] getSpans(int i, int i2, Class<T> cls) {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // android.text.Spanned
    public int nextSpanTransition(int i, int i2, Class cls) {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // java.lang.CharSequence
    public char charAt(int i) {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // java.lang.CharSequence
    public int length() {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // java.lang.CharSequence
    public CharSequence subSequence(int i, int i2) {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    @Override // java.lang.CharSequence
    public String toString() {
        throw new UnsupportedOperationException("method must be called through mProxy");
    }

    public boolean onKeyDown(View view, int i, KeyEvent keyEvent) {
        return processKey(view, 0, i, keyEvent);
    }

    public boolean onKeyUp(View view, int i, KeyEvent keyEvent) {
        return processKey(view, 1, i, keyEvent);
    }

    public boolean onKeyMultiple(View view, int i, int i2, KeyEvent keyEvent) {
        if (i != 0) {
            for (int i3 = 0; i3 < i2; i3++) {
                if (!processKey(view, 0, i, keyEvent) || !processKey(view, 1, i, keyEvent)) {
                    return false;
                }
            }
            return true;
        }
        String characters = keyEvent.getCharacters();
        for (int i4 = 0; i4 < characters.length(); i4++) {
            KeyEvent charKeyEvent = getCharKeyEvent(characters.charAt(i4));
            if (!processKey(view, 0, 0, charKeyEvent) || !processKey(view, 1, 0, charKeyEvent)) {
                return false;
            }
        }
        return true;
    }

    private static KeyEvent getCharKeyEvent(final char c) {
        long jUptimeMillis = SystemClock.uptimeMillis();
        return new KeyEvent(jUptimeMillis, jUptimeMillis, 2, 0, 0) { // from class: org.mozilla.geckoview.GeckoEditable.11
            @Override // android.view.KeyEvent
            public int getUnicodeChar() {
                return c;
            }

            @Override // android.view.KeyEvent
            public int getUnicodeChar(int i) {
                return c;
            }
        };
    }

    private boolean processKey(final View view, final int i, int i2, final KeyEvent keyEvent) {
        if (i2 > KeyEvent.getMaxKeyCode() || !shouldProcessKey(i2, keyEvent)) {
            return false;
        }
        postToInputConnection(new Runnable() { // from class: org.mozilla.geckoview.GeckoEditable.12
            @Override // java.lang.Runnable
            public void run() {
                GeckoEditable.this.sendKeyEvent(view, i, keyEvent);
            }
        });
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isComposing(Spanned spanned) {
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            if ((spanned.getSpanFlags(obj) & 256) != 0) {
                return true;
            }
        }
        return false;
    }

    private static int getComposingStart(Spanned spanned) {
        int iMin = Integer.MAX_VALUE;
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            if ((spanned.getSpanFlags(obj) & 256) != 0) {
                iMin = Math.min(iMin, spanned.getSpanStart(obj));
            }
        }
        return iMin;
    }

    private static int getComposingEnd(Spanned spanned) {
        int iMax = -1;
        for (Object obj : spanned.getSpans(0, spanned.length(), Object.class)) {
            if ((spanned.getSpanFlags(obj) & 256) != 0) {
                iMax = Math.max(iMax, spanned.getSpanEnd(obj));
            }
        }
        return iMax;
    }
}
