package org.mozilla.gecko.util;

import android.media.MediaCodec;
import android.media.MediaCodecInfo;
import android.media.MediaCodecList;
import android.os.Build;
import android.util.Log;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Locale;
import org.mozilla.gecko.annotation.WrapForJNI;

/* JADX INFO: loaded from: classes3.dex */
public final class HardwareCodecCapabilityUtils {
    private static final String H264_MIME_TYPE = "video/avc";
    private static final String LOGTAG = "HardwareCodecCapability";
    private static final String VP8_MIME_TYPE = "video/x-vnd.on2.vp8";
    private static final String VP9_MIME_TYPE = "video/x-vnd.on2.vp9";
    private static final String[] supportedVp8HwEncCodecPrefixes = {"OMX.qcom.", "OMX.Intel."};
    private static final String[] supportedVp8HwDecCodecPrefixes = {"OMX.qcom.", "OMX.Nvidia.", "OMX.Exynos.", "OMX.Intel."};
    private static final String[] supportedVp9HwCodecPrefixes = {"OMX.qcom.", "OMX.Exynos."};
    private static final String[] supportedH264HwCodecPrefixes = {"OMX.qcom.", "OMX.Intel.", "OMX.Exynos.", "OMX.Nvidia", "OMX.SEC.", "OMX.IMG.", "OMX.k3.", "OMX.hisi.", "OMX.TI.", "OMX.MTK."};
    private static final int COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m = 2141391876;
    private static final int[] supportedColorList = {19, 21, 2141391872, COLOR_QCOM_FORMATYUV420PackedSemiPlanar32m};
    private static final String[] adaptivePlaybackBlacklist = {"GT-I9300", "SCH-I535", "SGH-T999", "SAMSUNG-SGH-T999", "SGH-M919", "GT-I9505", "GT-I9515", "SCH-R970", "SGH-I337", "SPH-L720", "SAMSUNG-SGH-I337", "GT-I9195", "300E5EV/300E4EV/270E5EV/270E4EV/2470EV/2470EE", "LG-D605"};

    private static MediaCodecInfo[] getCodecListWithOldAPI() {
        try {
            int codecCount = MediaCodecList.getCodecCount();
            MediaCodecInfo[] mediaCodecInfoArr = new MediaCodecInfo[codecCount];
            for (int i = 0; i < codecCount; i++) {
                mediaCodecInfoArr[i] = MediaCodecList.getCodecInfoAt(i);
            }
            return mediaCodecInfoArr;
        } catch (RuntimeException e) {
            Log.e(LOGTAG, "Failed to retrieve media codec count", e);
            return new MediaCodecInfo[0];
        }
    }

    @WrapForJNI
    public static String[] getDecoderSupportedMimeTypes() {
        MediaCodecInfo[] codecInfos;
        if (Build.VERSION.SDK_INT < 21) {
            codecInfos = getCodecListWithOldAPI();
        } else {
            codecInfos = new MediaCodecList(0).getCodecInfos();
        }
        HashSet hashSet = new HashSet();
        for (MediaCodecInfo mediaCodecInfo : codecInfos) {
            if (!mediaCodecInfo.isEncoder()) {
                hashSet.addAll(Arrays.asList(mediaCodecInfo.getSupportedTypes()));
            }
        }
        return (String[]) hashSet.toArray(new String[0]);
    }

    @WrapForJNI
    public static boolean checkSupportsAdaptivePlayback(MediaCodec mediaCodec, String str) {
        if (Build.VERSION.SDK_INT >= 19 && !isAdaptivePlaybackBlacklisted(str)) {
            try {
                MediaCodecInfo.CodecCapabilities capabilitiesForType = mediaCodec.getCodecInfo().getCapabilitiesForType(str);
                return capabilitiesForType != null && capabilitiesForType.isFeatureSupported("adaptive-playback");
            } catch (IllegalArgumentException e) {
                Log.e(LOGTAG, "Retrieve codec information failed", e);
            }
        }
        return false;
    }

    private static boolean isAdaptivePlaybackBlacklisted(String str) {
        Log.d(LOGTAG, "The device ModelID is " + Build.MODEL);
        if ((!str.equals("video/avc") && !str.equals("video/avc1")) || !Build.MANUFACTURER.toLowerCase(Locale.ROOT).equals("samsung")) {
            return false;
        }
        for (String str2 : adaptivePlaybackBlacklist) {
            if (Build.MODEL.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static boolean getHWCodecCapability(String str, boolean z) {
        boolean z2;
        if (Build.VERSION.SDK_INT < 20) {
            return false;
        }
        for (int i = 0; i < MediaCodecList.getCodecCount(); i++) {
            MediaCodecInfo codecInfoAt = MediaCodecList.getCodecInfoAt(i);
            if (codecInfoAt.isEncoder() == z) {
                String name = null;
                for (String str2 : codecInfoAt.getSupportedTypes()) {
                    if (str2.equals(str)) {
                        name = codecInfoAt.getName();
                        break;
                    }
                }
                if (name == null) {
                    continue;
                } else {
                    Log.d(LOGTAG, "Found candidate" + (z ? " encoder " : " decoder ") + name);
                    String[] supportedHWCodecPrefixes = getSupportedHWCodecPrefixes(str, z);
                    if (supportedHWCodecPrefixes == null) {
                        continue;
                    } else {
                        int length = supportedHWCodecPrefixes.length;
                        int i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                z2 = false;
                                break;
                            }
                            if (name.startsWith(supportedHWCodecPrefixes[i2])) {
                                z2 = true;
                                break;
                            }
                            i2++;
                        }
                        if (z2) {
                            MediaCodecInfo.CodecCapabilities capabilitiesForType = codecInfoAt.getCapabilitiesForType(str);
                            for (int i3 : capabilitiesForType.colorFormats) {
                                Log.v(LOGTAG, "   Color: 0x" + Integer.toHexString(i3));
                            }
                            for (int i4 : supportedColorList) {
                                for (int i5 : capabilitiesForType.colorFormats) {
                                    if (i5 == i4) {
                                        Log.d(LOGTAG, "Found target" + (z ? " encoder " : " decoder ") + name + ". Color: 0x" + Integer.toHexString(i5));
                                        return true;
                                    }
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
        return false;
    }

    private static String[] getSupportedHWCodecPrefixes(String str, boolean z) {
        if (str.equals("video/avc")) {
            return supportedH264HwCodecPrefixes;
        }
        if (str.equals("video/x-vnd.on2.vp9")) {
            return supportedVp9HwCodecPrefixes;
        }
        if (str.equals("video/x-vnd.on2.vp8")) {
            return z ? supportedVp8HwEncCodecPrefixes : supportedVp8HwDecCodecPrefixes;
        }
        return null;
    }

    public static boolean hasHWVP8(boolean z) {
        return getHWCodecCapability("video/x-vnd.on2.vp8", z);
    }

    @WrapForJNI
    public static boolean hasHWVP9(boolean z) {
        return getHWCodecCapability("video/x-vnd.on2.vp9", z);
    }

    @WrapForJNI(calledFrom = "gecko")
    public static boolean hasHWH264() {
        return getHWCodecCapability("video/avc", true) && getHWCodecCapability("video/avc", false);
    }
}
