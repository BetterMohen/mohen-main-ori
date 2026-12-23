package org.mozilla.gecko.util;

import android.content.Context;
import android.util.Log;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class HardwareUtils {
    private static final int ELF_MACHINE_AARCH64 = 183;
    private static final int ELF_MACHINE_ARM = 40;
    private static final int ELF_MACHINE_UNKNOWN = 0;
    private static final int ELF_MACHINE_X86 = 3;
    private static final int ELF_MACHINE_X86_64 = 62;
    private static final String LOGTAG = "GeckoHardwareUtils";
    private static volatile boolean sInited = false;
    private static volatile boolean sIsLargeTablet = false;
    private static volatile boolean sIsSmallTablet = false;
    private static volatile File sLibDir = null;
    private static volatile int sMachineType = -1;

    private HardwareUtils() {
    }

    public static void init(Context context) {
        if (sInited) {
            return;
        }
        int i = context.getResources().getConfiguration().screenLayout & 15;
        if (i == 4) {
            sIsLargeTablet = true;
        } else if (i == 3) {
            sIsSmallTablet = true;
        }
        sLibDir = new File(context.getApplicationInfo().nativeLibraryDir);
        sInited = true;
    }

    public static boolean isTablet() {
        return sIsLargeTablet || sIsSmallTablet;
    }

    private static int readElfMachineType(File file) {
        try {
            FileInputStream fileInputStream = new FileInputStream(file);
            try {
                byte[] bArr = new byte[19];
                for (int i = 0; i != 19; i += fileInputStream.read(bArr, i, 19 - i)) {
                }
                int i2 = bArr[18];
                if (i2 < 0) {
                    i2 += 256;
                }
                fileInputStream.close();
                return i2;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (FileNotFoundException unused) {
            Log.w(LOGTAG, String.format("Failed to open %s", file.getAbsolutePath()));
            return 0;
        } catch (IOException e) {
            Log.w(LOGTAG, "Failed to read library", e);
            return 0;
        }
    }

    private static String machineTypeToString(int i) {
        if (i == 3) {
            return "x86";
        }
        if (i == 40) {
            return "arm";
        }
        if (i != 62) {
            return i != 183 ? String.format("unknown (0x%x)", Integer.valueOf(i)) : "aarch64";
        }
        return "x86_64";
    }

    private static void initMachineType() {
        if (sMachineType >= 0) {
            return;
        }
        sMachineType = readElfMachineType(new File(sLibDir, System.mapLibraryName("mozglue")));
    }

    public static String getLibrariesABI() {
        initMachineType();
        return machineTypeToString(sMachineType);
    }
}
