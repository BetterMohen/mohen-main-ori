package org.mozilla.gecko;

import android.content.Context;
import android.hardware.input.InputManager;
import android.util.SparseArray;
import android.view.InputDevice;
import android.view.KeyEvent;
import android.view.MotionEvent;
import androidx.core.view.InputDeviceCompat;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Timer;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.ThreadUtils;

/* JADX INFO: loaded from: classes3.dex */
public class AndroidGamepadManager {
    private static final int FIRST_DPAD_BUTTON = 12;
    private static final long POLL_TIMER_PERIOD = 1000;
    private static final float TRIGGER_PRESSED_THRESHOLD = 0.25f;
    private static InputManager.InputDeviceListener sListener;
    private static Timer sPollTimer;
    private static boolean sStarted;
    private static final SparseArray<Gamepad> sGamepads = new SparseArray<>();
    private static final SparseArray<List<KeyEvent>> sPendingGamepads = new SparseArray<>();
    private static float sDeadZoneThresholdOverride = 0.01f;

    @WrapForJNI(calledFrom = "ui")
    private static native byte[] nativeAddGamepad();

    @WrapForJNI(calledFrom = "ui")
    private static native void nativeRemoveGamepad(byte[] bArr);

    @WrapForJNI(calledFrom = "ui")
    private static native void onAxisChange(byte[] bArr, boolean[] zArr, float[] fArr);

    @WrapForJNI(calledFrom = "ui")
    private static native void onButtonChange(byte[] bArr, int i, boolean z, float f);

    private enum Axis {
        X(0),
        Y(1),
        Z(11),
        RZ(14);

        public final int axis;

        Axis(int i) {
            this.axis = i;
        }
    }

    private enum Trigger {
        Left(6),
        Right(7);

        public final int button;

        Trigger(int i) {
            this.button = i;
        }
    }

    private enum DpadAxis {
        UpDown(16, 0, 1),
        LeftRight(15, 2, 3);

        public final int axis;
        public final int negativeButton;
        public final int positiveButton;

        DpadAxis(int i, int i2, int i3) {
            this.axis = i;
            this.negativeButton = i2;
            this.positiveButton = i3;
        }
    }

    private enum Button {
        A(96),
        B(97),
        X(99),
        Y(100),
        L1(102),
        R1(103),
        L2(104),
        R2(105),
        SELECT(109),
        START(108),
        THUMBL(106),
        THUMBR(107),
        DPAD_UP(19),
        DPAD_DOWN(20),
        DPAD_LEFT(21),
        DPAD_RIGHT(22);

        public final int button;

        Button(int i) {
            this.button = i;
        }
    }

    private static class Gamepad {
        public byte[] handle;
        public int[] triggerAxes;
        public float[] axes = new float[Axis.values().length];
        public boolean[] dpad = new boolean[4];
        public float[] triggers = new float[2];

        public Gamepad(byte[] bArr, int i) {
            this.handle = bArr;
            InputDevice device = InputDevice.getDevice(i);
            if (device != null) {
                if (device.getMotionRange(17) != null && device.getMotionRange(18) != null) {
                    this.triggerAxes = new int[]{17, 18};
                } else if (device.getMotionRange(23) == null || device.getMotionRange(22) == null) {
                    this.triggerAxes = null;
                } else {
                    this.triggerAxes = new int[]{23, 22};
                }
            }
        }
    }

    private AndroidGamepadManager() {
    }

    @WrapForJNI
    private static void start(final Context context) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.gecko.AndroidGamepadManager.1
            @Override // java.lang.Runnable
            public void run() {
                AndroidGamepadManager.doStart(context);
            }
        });
    }

    static void doStart(Context context) {
        ThreadUtils.assertOnUiThread();
        if (sStarted) {
            return;
        }
        scanForGamepads();
        addDeviceListener(context);
        sStarted = true;
    }

    @WrapForJNI
    private static void stop(final Context context) {
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.gecko.AndroidGamepadManager.2
            @Override // java.lang.Runnable
            public void run() {
                AndroidGamepadManager.doStop(context);
            }
        });
    }

    static void doStop(Context context) {
        ThreadUtils.assertOnUiThread();
        if (sStarted) {
            removeDeviceListener(context);
            sPendingGamepads.clear();
            sGamepads.clear();
            sStarted = false;
        }
    }

    static void handleGamepadAdded(int i, byte[] bArr) {
        ThreadUtils.assertOnUiThread();
        if (sStarted) {
            SparseArray<List<KeyEvent>> sparseArray = sPendingGamepads;
            List<KeyEvent> list = sparseArray.get(i);
            if (list == null) {
                removeGamepad(i);
                return;
            }
            sparseArray.remove(i);
            sGamepads.put(i, new Gamepad(bArr, i));
            Iterator<KeyEvent> it = list.iterator();
            while (it.hasNext()) {
                handleKeyEvent(it.next());
            }
        }
    }

    private static boolean isValueInDeadZone(MotionEvent motionEvent, int i) {
        float fuzz = sDeadZoneThresholdOverride;
        if (fuzz < 0.0f) {
            InputDevice.MotionRange motionRange = motionEvent.getDevice().getMotionRange(i);
            fuzz = motionRange.getFuzz() + motionRange.getFlat();
        }
        return Math.abs(motionEvent.getAxisValue(i)) < fuzz;
    }

    private static float deadZone(MotionEvent motionEvent, int i) {
        if (isValueInDeadZone(motionEvent, i)) {
            return 0.0f;
        }
        return motionEvent.getAxisValue(i);
    }

    private static void mapDpadAxis(Gamepad gamepad, boolean z, float f, int i) {
        if (z != gamepad.dpad[i]) {
            gamepad.dpad[i] = z;
            onButtonChange(gamepad.handle, i + 12, z, Math.abs(f));
        }
    }

    public static boolean handleMotionEvent(MotionEvent motionEvent) {
        Gamepad gamepad;
        ThreadUtils.assertOnUiThread();
        if (!sStarted || (gamepad = sGamepads.get(motionEvent.getDeviceId())) == null) {
            return false;
        }
        boolean[] zArr = new boolean[Axis.values().length];
        float[] fArr = new float[Axis.values().length];
        boolean z = false;
        for (Axis axis : Axis.values()) {
            float fDeadZone = deadZone(motionEvent, axis.axis);
            int iOrdinal = axis.ordinal();
            if (fDeadZone != gamepad.axes[iOrdinal]) {
                fArr[iOrdinal] = fDeadZone;
                gamepad.axes[iOrdinal] = fDeadZone;
                zArr[iOrdinal] = true;
                z = true;
            }
        }
        if (z) {
            onAxisChange(gamepad.handle, zArr, fArr);
        }
        if (gamepad.triggerAxes != null) {
            for (Trigger trigger : Trigger.values()) {
                int iOrdinal2 = trigger.ordinal();
                float fDeadZone2 = deadZone(motionEvent, gamepad.triggerAxes[iOrdinal2]);
                if (fDeadZone2 != gamepad.triggers[iOrdinal2]) {
                    gamepad.triggers[iOrdinal2] = fDeadZone2;
                    onButtonChange(gamepad.handle, trigger.button, fDeadZone2 > TRIGGER_PRESSED_THRESHOLD, fDeadZone2);
                }
            }
        }
        for (DpadAxis dpadAxis : DpadAxis.values()) {
            float fDeadZone3 = deadZone(motionEvent, dpadAxis.axis);
            mapDpadAxis(gamepad, fDeadZone3 < 0.0f, fDeadZone3, dpadAxis.negativeButton);
            mapDpadAxis(gamepad, fDeadZone3 > 0.0f, fDeadZone3, dpadAxis.positiveButton);
        }
        return true;
    }

    public static boolean handleKeyEvent(KeyEvent keyEvent) {
        int iOrdinal;
        ThreadUtils.assertOnUiThread();
        if (!sStarted) {
            return false;
        }
        int deviceId = keyEvent.getDeviceId();
        SparseArray<List<KeyEvent>> sparseArray = sPendingGamepads;
        List<KeyEvent> list = sparseArray.get(deviceId);
        if (list != null) {
            list.add(keyEvent);
            return true;
        }
        if (sGamepads.get(deviceId) == null) {
            InputDevice device = keyEvent.getDevice();
            if (device == null || (device.getSources() & InputDeviceCompat.SOURCE_GAMEPAD) != 1025) {
                return false;
            }
            addGamepad(device);
            sparseArray.get(deviceId).add(keyEvent);
            return true;
        }
        Button[] buttonArrValues = Button.values();
        int length = buttonArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                iOrdinal = -1;
                break;
            }
            Button button = buttonArrValues[i];
            if (button.button == keyEvent.getKeyCode()) {
                iOrdinal = button.ordinal();
                break;
            }
            i++;
        }
        if (iOrdinal == -1) {
            return false;
        }
        if (keyEvent.getRepeatCount() > 0) {
            return true;
        }
        Gamepad gamepad = sGamepads.get(deviceId);
        boolean z = keyEvent.getAction() == 0;
        onButtonChange(gamepad.handle, iOrdinal, z, z ? 1.0f : 0.0f);
        return true;
    }

    private static void scanForGamepads() {
        int[] deviceIds = InputDevice.getDeviceIds();
        if (deviceIds == null) {
            return;
        }
        for (int i : deviceIds) {
            InputDevice device = InputDevice.getDevice(i);
            if (device != null && (device.getSources() & InputDeviceCompat.SOURCE_GAMEPAD) == 1025) {
                addGamepad(device);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void addGamepad(final InputDevice inputDevice) {
        sPendingGamepads.put(inputDevice.getId(), new ArrayList());
        final byte[] bArrNativeAddGamepad = nativeAddGamepad();
        ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.gecko.AndroidGamepadManager.3
            @Override // java.lang.Runnable
            public void run() {
                AndroidGamepadManager.handleGamepadAdded(inputDevice.getId(), bArrNativeAddGamepad);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void removeGamepad(int i) {
        SparseArray<Gamepad> sparseArray = sGamepads;
        nativeRemoveGamepad(sparseArray.get(i).handle);
        sparseArray.remove(i);
    }

    private static void addDeviceListener(Context context) {
        sListener = new InputManager.InputDeviceListener() { // from class: org.mozilla.gecko.AndroidGamepadManager.4
            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceChanged(int i) {
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceAdded(int i) {
                InputDevice device = InputDevice.getDevice(i);
                if (device != null && (device.getSources() & InputDeviceCompat.SOURCE_GAMEPAD) == 1025) {
                    AndroidGamepadManager.addGamepad(device);
                }
            }

            @Override // android.hardware.input.InputManager.InputDeviceListener
            public void onInputDeviceRemoved(int i) {
                if (AndroidGamepadManager.sPendingGamepads.get(i) != null) {
                    AndroidGamepadManager.sPendingGamepads.remove(i);
                } else if (AndroidGamepadManager.sGamepads.get(i) != null) {
                    AndroidGamepadManager.removeGamepad(i);
                }
            }
        };
        ((InputManager) context.getSystemService("input")).registerInputDeviceListener(sListener, ThreadUtils.getUiHandler());
    }

    private static void removeDeviceListener(Context context) {
        ((InputManager) context.getSystemService("input")).unregisterInputDeviceListener(sListener);
        sListener = null;
    }
}
