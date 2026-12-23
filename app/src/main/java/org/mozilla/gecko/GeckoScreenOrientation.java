package org.mozilla.gecko;

import android.content.Context;
import android.util.Log;
import android.view.WindowManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public class GeckoScreenOrientation {
    private static final int DEFAULT_ROTATION = 0;
    private static final String LOGTAG = "GeckoScreenOrientation";
    private static GeckoScreenOrientation sInstance;
    private ScreenOrientation mScreenOrientation = ScreenOrientation.PORTRAIT_PRIMARY;
    private boolean mShouldNotify = true;
    private final List<OrientationChangeListener> mListeners = new ArrayList();

    public interface OrientationChangeListener {
        void onScreenOrientationChanged(ScreenOrientation screenOrientation);
    }

    @WrapForJNI(dispatchTo = "gecko")
    private static native void onOrientationChange(short s, short s2);

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'PORTRAIT' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:485)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:422)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:351)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:284)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:153)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static final class ScreenOrientation {
        private static final /* synthetic */ ScreenOrientation[] $VALUES;
        public static final ScreenOrientation DEFAULT;
        public static final ScreenOrientation LANDSCAPE;
        public static final ScreenOrientation LANDSCAPE_PRIMARY;
        public static final ScreenOrientation LANDSCAPE_SECONDARY;
        public static final ScreenOrientation NONE;
        public static final ScreenOrientation PORTRAIT;
        public static final ScreenOrientation PORTRAIT_PRIMARY;
        public static final ScreenOrientation PORTRAIT_SECONDARY;
        private static final ScreenOrientation[] sValues;
        public final short value;

        public static ScreenOrientation valueOf(String str) {
            return (ScreenOrientation) Enum.valueOf(ScreenOrientation.class, str);
        }

        public static ScreenOrientation[] values() {
            return (ScreenOrientation[]) $VALUES.clone();
        }

        static {
            ScreenOrientation screenOrientation = new ScreenOrientation("NONE", 0, 0);
            NONE = screenOrientation;
            ScreenOrientation screenOrientation2 = new ScreenOrientation("PORTRAIT_PRIMARY", 1, 1);
            PORTRAIT_PRIMARY = screenOrientation2;
            ScreenOrientation screenOrientation3 = new ScreenOrientation("PORTRAIT_SECONDARY", 2, 2);
            PORTRAIT_SECONDARY = screenOrientation3;
            ScreenOrientation screenOrientation4 = new ScreenOrientation("PORTRAIT", 3, screenOrientation2.value | screenOrientation3.value);
            PORTRAIT = screenOrientation4;
            ScreenOrientation screenOrientation5 = new ScreenOrientation("LANDSCAPE_PRIMARY", 4, 4);
            LANDSCAPE_PRIMARY = screenOrientation5;
            ScreenOrientation screenOrientation6 = new ScreenOrientation("LANDSCAPE_SECONDARY", 5, 8);
            LANDSCAPE_SECONDARY = screenOrientation6;
            ScreenOrientation screenOrientation7 = new ScreenOrientation("LANDSCAPE", 6, screenOrientation5.value | screenOrientation6.value);
            LANDSCAPE = screenOrientation7;
            ScreenOrientation screenOrientation8 = new ScreenOrientation("DEFAULT", 7, 16);
            DEFAULT = screenOrientation8;
            $VALUES = new ScreenOrientation[]{screenOrientation, screenOrientation2, screenOrientation3, screenOrientation4, screenOrientation5, screenOrientation6, screenOrientation7, screenOrientation8};
            sValues = values();
        }

        private ScreenOrientation(String str, int i, int i2) {
            super(str, i);
            this.value = (short) i2;
        }

        public static ScreenOrientation get(int i) {
            for (ScreenOrientation screenOrientation : sValues) {
                if (screenOrientation.value == i) {
                    return screenOrientation;
                }
            }
            return NONE;
        }
    }

    public static GeckoScreenOrientation getInstance() {
        if (sInstance == null) {
            sInstance = new GeckoScreenOrientation();
        }
        return sInstance;
    }

    private GeckoScreenOrientation() {
        update();
    }

    public void addListener(OrientationChangeListener orientationChangeListener) {
        ThreadUtils.assertOnUiThread();
        this.mListeners.add(orientationChangeListener);
    }

    public void removeListener(OrientationChangeListener orientationChangeListener) {
        ThreadUtils.assertOnUiThread();
        this.mListeners.remove(orientationChangeListener);
    }

    public void enableNotifications() {
        update();
        this.mShouldNotify = true;
    }

    public void disableNotifications() {
        this.mShouldNotify = false;
    }

    public boolean update() {
        Context applicationContext = GeckoAppShell.getApplicationContext();
        if (applicationContext == null) {
            return false;
        }
        return update(applicationContext.getResources().getConfiguration().orientation);
    }

    public boolean update(int i) {
        return update(getScreenOrientation(i, getRotation()));
    }

    public synchronized boolean update(ScreenOrientation screenOrientation) {
        ScreenOrientation screenOrientation2;
        if ((screenOrientation.value & ScreenOrientation.PORTRAIT_PRIMARY.value) != 0) {
            screenOrientation2 = ScreenOrientation.PORTRAIT_PRIMARY;
        } else if ((screenOrientation.value & ScreenOrientation.PORTRAIT_SECONDARY.value) != 0) {
            screenOrientation2 = ScreenOrientation.PORTRAIT_SECONDARY;
        } else if ((screenOrientation.value & ScreenOrientation.LANDSCAPE_PRIMARY.value) != 0) {
            screenOrientation2 = ScreenOrientation.LANDSCAPE_PRIMARY;
        } else if ((screenOrientation.value & ScreenOrientation.LANDSCAPE_SECONDARY.value) != 0) {
            screenOrientation2 = ScreenOrientation.LANDSCAPE_SECONDARY;
        } else {
            screenOrientation2 = ScreenOrientation.PORTRAIT_PRIMARY;
        }
        if (this.mScreenOrientation == screenOrientation2) {
            return false;
        }
        this.mScreenOrientation = screenOrientation2;
        Log.d(LOGTAG, "updating to new orientation " + this.mScreenOrientation);
        notifyListeners(this.mScreenOrientation);
        if (this.mShouldNotify) {
            if (screenOrientation == ScreenOrientation.NONE) {
                return false;
            }
            if (GeckoThread.isRunning()) {
                onOrientationChange(screenOrientation2.value, getAngle());
            } else {
                GeckoThread.queueNativeCall((Class<?>) GeckoScreenOrientation.class, "onOrientationChange", Short.valueOf(screenOrientation2.value), Short.valueOf(getAngle()));
            }
        }
        ScreenManagerHelper.refreshScreenInfo();
        return true;
    }

    private void notifyListeners(final ScreenOrientation screenOrientation) {
        Runnable runnable = new Runnable() { // from class: org.mozilla.gecko.GeckoScreenOrientation.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = GeckoScreenOrientation.this.mListeners.iterator();
                while (it.hasNext()) {
                    ((OrientationChangeListener) it.next()).onScreenOrientationChanged(screenOrientation);
                }
            }
        };
        if (ThreadUtils.isOnUiThread()) {
            runnable.run();
        } else {
            ThreadUtils.runOnUiThread(runnable);
        }
    }

    public ScreenOrientation getScreenOrientation() {
        return this.mScreenOrientation;
    }

    private ScreenOrientation getScreenOrientation(int i, int i2) {
        boolean z = i2 == 0 || i2 == 1;
        if (i == 1) {
            if (z) {
                return ScreenOrientation.PORTRAIT_PRIMARY;
            }
            return ScreenOrientation.PORTRAIT_SECONDARY;
        }
        if (i != 2) {
            return ScreenOrientation.NONE;
        }
        if (z) {
            return ScreenOrientation.LANDSCAPE_PRIMARY;
        }
        return ScreenOrientation.LANDSCAPE_SECONDARY;
    }

    public short getAngle() {
        int rotation = getRotation();
        if (rotation == 0) {
            return (short) 0;
        }
        if (rotation == 1) {
            return (short) 90;
        }
        if (rotation == 2) {
            return (short) 180;
        }
        if (rotation == 3) {
            return (short) 270;
        }
        Log.w(LOGTAG, "getAngle: unexpected rotation value");
        return (short) 0;
    }

    private int getRotation() {
        Context applicationContext = GeckoAppShell.getApplicationContext();
        if (applicationContext == null) {
            return 0;
        }
        return ((WindowManager) applicationContext.getSystemService("window")).getDefaultDisplay().getRotation();
    }
}
