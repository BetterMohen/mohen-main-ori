package org.webrtc.videoengine;

import android.content.Context;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.ArrayList;
import java.util.List;
import org.mozilla.gecko.GeckoAppShell;
import org.webrtc.Camera1Enumerator;
import org.webrtc.Camera2Enumerator;
import org.webrtc.CameraEnumerationAndroid;
import org.webrtc.CameraEnumerator;

/* JADX INFO: loaded from: classes3.dex */
public class VideoCaptureDeviceInfoAndroid {
    private static final String TAG = "WEBRTC-JC";

    private static CaptureCapabilityAndroid[] getDeviceInfo() {
        Context applicationContext = GeckoAppShell.getApplicationContext();
        if (Camera2Enumerator.isSupported(applicationContext)) {
            return createDeviceList(new Camera2Enumerator(applicationContext));
        }
        return createDeviceList(new Camera1Enumerator());
    }

    private static CaptureCapabilityAndroid[] createDeviceList(CameraEnumerator cameraEnumerator) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (String str : cameraEnumerator.getDeviceNames()) {
            List<CameraEnumerationAndroid.CaptureFormat> supportedFormats = cameraEnumerator.getSupportedFormats(str);
            int size = supportedFormats.size();
            if (size > 0) {
                CaptureCapabilityAndroid captureCapabilityAndroid = new CaptureCapabilityAndroid();
                captureCapabilityAndroid.name = "Facing " + (cameraEnumerator.isFrontFacing(str) ? "front" : "back") + LatexConstant.Colon + str;
                boolean zIsInfrared = cameraEnumerator.isInfrared(str);
                captureCapabilityAndroid.infrared = zIsInfrared;
                if (zIsInfrared) {
                    captureCapabilityAndroid.name += " (infrared)";
                }
                captureCapabilityAndroid.orientation = 0;
                captureCapabilityAndroid.width = new int[size];
                captureCapabilityAndroid.height = new int[size];
                captureCapabilityAndroid.minMilliFPS = supportedFormats.get(0).framerate.min;
                captureCapabilityAndroid.maxMilliFPS = supportedFormats.get(0).framerate.max;
                int i = 0;
                for (CameraEnumerationAndroid.CaptureFormat captureFormat : supportedFormats) {
                    captureCapabilityAndroid.width[i] = captureFormat.width;
                    captureCapabilityAndroid.height[i] = captureFormat.height;
                    if (captureFormat.framerate.min < captureCapabilityAndroid.minMilliFPS) {
                        captureCapabilityAndroid.minMilliFPS = captureFormat.framerate.min;
                    }
                    if (captureFormat.framerate.max > captureCapabilityAndroid.maxMilliFPS) {
                        captureCapabilityAndroid.maxMilliFPS = captureFormat.framerate.max;
                    }
                    i++;
                }
                captureCapabilityAndroid.frontFacing = cameraEnumerator.isFrontFacing(str);
                if (!captureCapabilityAndroid.infrared) {
                    if (captureCapabilityAndroid.frontFacing) {
                        arrayList.add(0, captureCapabilityAndroid);
                    } else {
                        arrayList.add(captureCapabilityAndroid);
                    }
                } else if (captureCapabilityAndroid.frontFacing) {
                    arrayList2.add(0, captureCapabilityAndroid);
                } else {
                    arrayList2.add(captureCapabilityAndroid);
                }
            }
        }
        arrayList.addAll(arrayList2);
        return (CaptureCapabilityAndroid[]) arrayList.toArray(new CaptureCapabilityAndroid[0]);
    }
}
