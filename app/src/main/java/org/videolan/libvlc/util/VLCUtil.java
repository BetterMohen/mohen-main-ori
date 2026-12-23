package org.videolan.libvlc.util;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.net.Uri;
import android.os.Build;
import android.util.Log;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Locale;
import kotlin.jvm.internal.ByteCompanionObject;
import org.videolan.libvlc.LibVLC;
import org.videolan.libvlc.Media;

/* JADX INFO: loaded from: classes3.dex */
public class VLCUtil {
    private static final String[] CPU_archs = {"*Pre-v4", "*v4", "*v4T", "v5T", "v5TE", "v5TEJ", "v6", "v6KZ", "v6T2", "v6K", "v7", "*v6-M", "*v6S-M", "*v7E-M", "*v8"};
    private static final int ELF_HEADER_SIZE = 52;
    private static final int EM_386 = 3;
    private static final int EM_AARCH64 = 183;
    private static final int EM_ARM = 40;
    private static final int EM_MIPS = 8;
    private static final int EM_X86_64 = 62;
    private static final int SECTION_HEADER_SIZE = 40;
    private static final int SHT_ARM_ATTRIBUTES = 1879048195;
    public static final String TAG = "VLC/LibVLC/Util";
    private static final String URI_AUTHORIZED_CHARS = "!'()*";
    private static String errorMsg = null;
    private static boolean isCompatible = false;
    private static MachineSpecs machineSpecs;

    public static class MachineSpecs {
        public float bogoMIPS;
        public float frequency;
        public boolean hasArmV6;
        public boolean hasArmV7;
        public boolean hasFpu;
        public boolean hasMips;
        public boolean hasNeon;
        public boolean hasX86;
        public boolean is64bits;
        public int processors;
    }

    private static native byte[] nativeGetThumbnail(Media media, int i, int i2);

    public static String getErrorMsg() {
        return errorMsg;
    }

    public static String[] getABIList21() {
        String[] strArr = Build.SUPPORTED_ABIS;
        return (strArr == null || strArr.length == 0) ? getABIList() : strArr;
    }

    public static String[] getABIList() {
        return new String[]{Build.CPU_ABI, Build.CPU_ABI2};
    }

    /* JADX WARN: Code duplicated, block: B:102:0x018c  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:112:0x01af A[Catch: all -> 0x01dd, IOException -> 0x0203, TryCatch #23 {IOException -> 0x0203, all -> 0x01dd, blocks: (B:70:0x011d, B:72:0x0123, B:98:0x017c, B:100:0x0184, B:103:0x018d, B:105:0x0195, B:107:0x019d, B:110:0x01a7, B:112:0x01af, B:115:0x01b6, B:117:0x01c4, B:119:0x01cb, B:75:0x012e, B:78:0x0137, B:81:0x0141, B:84:0x014b, B:87:0x0154, B:90:0x015f, B:92:0x0167, B:95:0x0172), top: B:277:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0215  */
    /* JADX WARN: Code duplicated, block: B:144:0x0217  */
    /* JADX WARN: Code duplicated, block: B:147:0x021e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0220 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:153:0x0235  */
    /* JADX WARN: Code duplicated, block: B:155:0x0238 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:158:0x0242 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x024b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:161:0x024d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:165:0x025b  */
    /* JADX WARN: Code duplicated, block: B:171:0x0274  */
    /* JADX WARN: Code duplicated, block: B:173:0x027e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:175:0x0288  */
    /* JADX WARN: Code duplicated, block: B:177:0x028d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:179:0x0296  */
    /* JADX WARN: Code duplicated, block: B:181:0x0299 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:188:0x02b5 A[Catch: NumberFormatException -> 0x02d1, IOException -> 0x02f9, all -> 0x036e, TRY_LEAVE, TryCatch #12 {all -> 0x036e, blocks: (B:186:0x02af, B:188:0x02b5, B:200:0x02d1, B:208:0x02f9), top: B:254:0x02a3 }] */
    /* JADX WARN: Code duplicated, block: B:190:0x02bd  */
    /* JADX WARN: Code duplicated, block: B:248:0x01f1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:250:0x02ee A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x01ec A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x01d9 A[EDGE_INSN: B:255:0x01d9->B:121:0x01d9 BREAK  A[LOOP:1: B:69:0x011b->B:225:0x011b, LOOP_LABEL: LOOP:1: B:69:0x011b->B:225:0x011b], EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:257:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x02f3 A[EXC_TOP_SPLITTER, PHI: r10
      0x02f3: PHI (r10v9 java.io.FileReader) = (r10v8 java.io.FileReader), (r10v10 java.io.FileReader) binds: [B:203:0x02f1, B:211:0x0303] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:263:0x0300 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:294:? A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x0123 A[Catch: all -> 0x01dd, IOException -> 0x0203, TryCatch #23 {IOException -> 0x0203, all -> 0x01dd, blocks: (B:70:0x011d, B:72:0x0123, B:98:0x017c, B:100:0x0184, B:103:0x018d, B:105:0x0195, B:107:0x019d, B:110:0x01a7, B:112:0x01af, B:115:0x01b6, B:117:0x01c4, B:119:0x01cb, B:75:0x012e, B:78:0x0137, B:81:0x0141, B:84:0x014b, B:87:0x0154, B:90:0x015f, B:92:0x0167, B:95:0x0172), top: B:277:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:74:0x012b  */
    /* JADX WARN: Code duplicated, block: B:80:0x013f  */
    /* JADX WARN: Code duplicated, block: B:81:0x0141 A[Catch: all -> 0x01dd, IOException -> 0x0203, TryCatch #23 {IOException -> 0x0203, all -> 0x01dd, blocks: (B:70:0x011d, B:72:0x0123, B:98:0x017c, B:100:0x0184, B:103:0x018d, B:105:0x0195, B:107:0x019d, B:110:0x01a7, B:112:0x01af, B:115:0x01b6, B:117:0x01c4, B:119:0x01cb, B:75:0x012e, B:78:0x0137, B:81:0x0141, B:84:0x014b, B:87:0x0154, B:90:0x015f, B:92:0x0167, B:95:0x0172), top: B:277:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:83:0x0149  */
    /* JADX WARN: Code duplicated, block: B:89:0x015c  */
    /* JADX WARN: Code duplicated, block: B:90:0x015f A[Catch: all -> 0x01dd, IOException -> 0x0203, TryCatch #23 {IOException -> 0x0203, all -> 0x01dd, blocks: (B:70:0x011d, B:72:0x0123, B:98:0x017c, B:100:0x0184, B:103:0x018d, B:105:0x0195, B:107:0x019d, B:110:0x01a7, B:112:0x01af, B:115:0x01b6, B:117:0x01c4, B:119:0x01cb, B:75:0x012e, B:78:0x0137, B:81:0x0141, B:84:0x014b, B:87:0x0154, B:90:0x015f, B:92:0x0167, B:95:0x0172), top: B:277:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:95:0x0172 A[Catch: all -> 0x01dd, IOException -> 0x0203, TryCatch #23 {IOException -> 0x0203, all -> 0x01dd, blocks: (B:70:0x011d, B:72:0x0123, B:98:0x017c, B:100:0x0184, B:103:0x018d, B:105:0x0195, B:107:0x019d, B:110:0x01a7, B:112:0x01af, B:115:0x01b6, B:117:0x01c4, B:119:0x01cb, B:75:0x012e, B:78:0x0137, B:81:0x0141, B:84:0x014b, B:87:0x0154, B:90:0x015f, B:92:0x0167, B:95:0x0172), top: B:277:0x011d }] */
    /* JADX WARN: Code duplicated, block: B:97:0x017a  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v44 */
    /* JADX WARN: Type inference failed for: r10v45 */
    /* JADX WARN: Type inference failed for: r10v5, types: [java.io.FileReader] */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v26 */
    /* JADX WARN: Type inference failed for: r12v27 */
    /* JADX WARN: Type inference failed for: r12v28 */
    /* JADX WARN: Type inference failed for: r12v29 */
    /* JADX WARN: Type inference failed for: r12v30 */
    /* JADX WARN: Type inference failed for: r3v10, types: [java.io.BufferedReader] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static boolean hasCompatibleCPU(Context context) throws Throwable {
        String str;
        ElfData lib;
        ?? r12;
        boolean z;
        boolean z2;
        boolean z3;
        Throwable th;
        FileReader fileReader;
        FileReader fileReader2;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        boolean z4;
        boolean z5;
        boolean z6;
        int i;
        boolean z7;
        float f;
        int i2;
        boolean z8;
        ?? r3;
        ?? r10;
        FileReader fileReader3;
        BufferedReader bufferedReader3;
        float f2;
        String line;
        boolean z9;
        String str2;
        String line2;
        if (errorMsg != null || isCompatible) {
            return isCompatible;
        }
        String[] aBIList21 = Build.VERSION.SDK_INT >= 21 ? getABIList21() : getABIList();
        int length = aBIList21.length;
        int i3 = 0;
        boolean z10 = false;
        boolean z11 = false;
        boolean z12 = false;
        boolean z13 = false;
        boolean z14 = false;
        while (true) {
            str = "x86";
            if (i3 >= length) {
                break;
            }
            String str3 = aBIList21[i3];
            if (str3.equals("x86")) {
                z13 = true;
            } else {
                if (str3.equals("x86_64")) {
                    z13 = true;
                } else if (str3.equals("armeabi-v7a")) {
                    z11 = true;
                    z12 = true;
                } else if (str3.equals("armeabi")) {
                    z11 = true;
                } else if (str3.equals("arm64-v8a")) {
                    z10 = true;
                    z11 = true;
                    z12 = true;
                }
                z14 = true;
            }
            i3++;
        }
        File fileSearchLibrary = searchLibrary(context.getApplicationInfo());
        try {
            try {
                try {
                    try {
                        try {
                            try {
                                try {
                                    try {
                                        try {
                                            if (fileSearchLibrary != null) {
                                                lib = readLib(fileSearchLibrary);
                                                if (lib != null) {
                                                    boolean z15 = lib.e_machine == 3 || lib.e_machine == 62;
                                                    z = lib.e_machine == 40 || lib.e_machine == 183;
                                                    z2 = lib.e_machine == 8;
                                                    z3 = lib.is64bits;
                                                    StringBuilder sbAppend = new StringBuilder().append("ELF ABI = ");
                                                    if (z) {
                                                        str = "arm";
                                                    } else if (!z15) {
                                                        str = "mips";
                                                    }
                                                    Log.i(TAG, sbAppend.append(str).append(", ").append(z3 ? "64bits" : "32bits").toString());
                                                    Log.i(TAG, "ELF arch = " + lib.att_arch);
                                                    Log.i(TAG, "ELF fpu = " + lib.att_fpu);
                                                    r12 = z15;
                                                }
                                                fileReader2 = new FileReader("/proc/cpuinfo");
                                                bufferedReader2 = new BufferedReader(fileReader2);
                                                z4 = false;
                                                z5 = false;
                                                z6 = false;
                                                i = 0;
                                                z7 = false;
                                                loop1: while (true) {
                                                    f = -1.0f;
                                                    while (true) {
                                                        try {
                                                            line2 = bufferedReader2.readLine();
                                                            if (line2 == null) {
                                                                if (!line2.contains("AArch64") || line2.contains("ARMv7")) {
                                                                    z11 = true;
                                                                    z12 = true;
                                                                } else if (line2.contains("ARMv6")) {
                                                                    z11 = true;
                                                                } else if (!line2.contains("clflush size") || line2.contains("GenuineIntel")) {
                                                                    z13 = true;
                                                                } else if (line2.contains("placeholder")) {
                                                                    z4 = true;
                                                                } else if (!line2.contains("CPU implementer") && line2.contains("0x69")) {
                                                                    z6 = true;
                                                                } else if (line2.contains("microsecond timers")) {
                                                                    z5 = true;
                                                                }
                                                                if (line2.contains("neon") || line2.contains("asimd")) {
                                                                    z10 = true;
                                                                }
                                                                if (line2.contains("vfp") || (line2.contains("Features") && line2.contains("fp"))) {
                                                                    z7 = true;
                                                                }
                                                                if (line2.startsWith("processor")) {
                                                                    i++;
                                                                }
                                                                if (f >= 0.0f && line2.toLowerCase(Locale.ENGLISH).contains("bogomips")) {
                                                                    try {
                                                                        f = Float.parseFloat(line2.split(LatexConstant.Colon)[1].trim());
                                                                    } catch (NumberFormatException unused) {
                                                                    }
                                                                }
                                                            } else {
                                                                try {
                                                                    break loop1;
                                                                } catch (IOException unused2) {
                                                                }
                                                            }
                                                        } catch (IOException unused3) {
                                                            if (bufferedReader2 != null) {
                                                                try {
                                                                    bufferedReader2.close();
                                                                } catch (IOException unused4) {
                                                                }
                                                            }
                                                            if (fileReader2 != null) {
                                                            }
                                                            boolean z16 = z5;
                                                            boolean z17 = z7;
                                                            float f3 = f;
                                                            if (i == 0) {
                                                                i2 = 1;
                                                            } else {
                                                                i2 = i;
                                                            }
                                                            z8 = true;
                                                            isCompatible = true;
                                                            if (lib != null) {
                                                                if (r12 != 0) {
                                                                    z9 = false;
                                                                    if (z) {
                                                                        errorMsg = "ARM build on non ARM device";
                                                                        isCompatible = false;
                                                                    }
                                                                } else {
                                                                    z9 = false;
                                                                    if (z) {
                                                                        errorMsg = "ARM build on non ARM device";
                                                                        isCompatible = false;
                                                                    }
                                                                }
                                                                if (!z2) {
                                                                    if (z) {
                                                                        errorMsg = "ARM build on MIPS device";
                                                                        isCompatible = z9;
                                                                    }
                                                                } else if (z) {
                                                                    errorMsg = "ARM build on MIPS device";
                                                                    isCompatible = z9;
                                                                }
                                                                if (lib.e_machine == 40) {
                                                                    errorMsg = "ARMv7 build on non-ARMv7 device";
                                                                    isCompatible = false;
                                                                }
                                                                r12 = 40;
                                                                if (lib.e_machine == 40) {
                                                                    str2 = "v6";
                                                                    if (lib.att_arch.startsWith("v6")) {
                                                                        z8 = false;
                                                                        z8 = false;
                                                                        z8 = false;
                                                                        r12 = str2;
                                                                        r12 = str2;
                                                                        if (lib.att_fpu) {
                                                                            errorMsg = "FPU-enabled build on non-FPU device";
                                                                            isCompatible = false;
                                                                            r12 = str2;
                                                                        }
                                                                    } else {
                                                                        z8 = false;
                                                                        z8 = false;
                                                                        z8 = false;
                                                                        r12 = str2;
                                                                        r12 = str2;
                                                                        if (lib.att_fpu) {
                                                                            errorMsg = "FPU-enabled build on non-FPU device";
                                                                            isCompatible = false;
                                                                            r12 = str2;
                                                                        }
                                                                    }
                                                                } else {
                                                                    z8 = false;
                                                                }
                                                                if (z3) {
                                                                    errorMsg = "64bits build on 32bits device";
                                                                    isCompatible = z8;
                                                                }
                                                            }
                                                            fileReader3 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
                                                            bufferedReader3 = new BufferedReader(fileReader3);
                                                            line = bufferedReader3.readLine();
                                                            if (line != null) {
                                                                f2 = Float.parseFloat(line) / 1000.0f;
                                                            } else {
                                                                f2 = -1.0f;
                                                            }
                                                            bufferedReader3.close();
                                                            fileReader3.close();
                                                            machineSpecs = new MachineSpecs();
                                                            Log.d(TAG, "machineSpecs: hasArmV6: " + z11 + ", hasArmV7: " + z12 + ", hasX86: " + z13 + ", is64bits: " + z14);
                                                            machineSpecs.hasArmV6 = z11;
                                                            machineSpecs.hasArmV7 = z12;
                                                            machineSpecs.hasFpu = z17;
                                                            machineSpecs.hasMips = z16;
                                                            machineSpecs.hasNeon = z10;
                                                            machineSpecs.hasX86 = z13;
                                                            machineSpecs.is64bits = z14;
                                                            machineSpecs.bogoMIPS = f3;
                                                            machineSpecs.processors = i2;
                                                            machineSpecs.frequency = f2;
                                                            return isCompatible;
                                                        } catch (Throwable th2) {
                                                            th = th2;
                                                            fileReader = fileReader2;
                                                            bufferedReader = bufferedReader2;
                                                            if (bufferedReader != null) {
                                                                try {
                                                                    bufferedReader.close();
                                                                } catch (IOException unused5) {
                                                                }
                                                            }
                                                            if (fileReader != null) {
                                                                throw th;
                                                            }
                                                            try {
                                                                fileReader.close();
                                                                throw th;
                                                            } catch (IOException unused6) {
                                                                throw th;
                                                            }
                                                        }
                                                    }
                                                }
                                                bufferedReader2.close();
                                                fileReader2.close();
                                                boolean z18 = z5;
                                                boolean z19 = z7;
                                                float f4 = f;
                                                if (i == 0) {
                                                    i2 = 1;
                                                } else {
                                                    i2 = i;
                                                }
                                                z8 = true;
                                                isCompatible = true;
                                                if (lib != null) {
                                                    if (r12 != 0 || z13) {
                                                        z9 = false;
                                                        if (z && !z11) {
                                                            errorMsg = "ARM build on non ARM device";
                                                            isCompatible = false;
                                                        }
                                                    } else if (z4 && z6) {
                                                        Log.d(TAG, "Emulated armv7 detected, trying to launch x86 libraries");
                                                        z9 = false;
                                                    } else {
                                                        errorMsg = "x86 build on non-x86 device";
                                                        z9 = false;
                                                        isCompatible = false;
                                                    }
                                                    if (!z2 && !z18) {
                                                        errorMsg = "MIPS build on non-MIPS device";
                                                        isCompatible = z9;
                                                    } else if (z && z18) {
                                                        errorMsg = "ARM build on MIPS device";
                                                        isCompatible = z9;
                                                    }
                                                    if (lib.e_machine == 40 && lib.att_arch.startsWith("v7") && !z12) {
                                                        errorMsg = "ARMv7 build on non-ARMv7 device";
                                                        isCompatible = false;
                                                    }
                                                    r12 = 40;
                                                    if (lib.e_machine == 40) {
                                                        str2 = "v6";
                                                        if (lib.att_arch.startsWith("v6") || z11) {
                                                            z8 = false;
                                                            z8 = false;
                                                            z8 = false;
                                                            r12 = str2;
                                                            r12 = str2;
                                                            if (lib.att_fpu && !z19) {
                                                                errorMsg = "FPU-enabled build on non-FPU device";
                                                                isCompatible = false;
                                                                r12 = str2;
                                                            }
                                                        } else {
                                                            errorMsg = "ARMv6 build on non-ARMv6 device";
                                                            z8 = false;
                                                            isCompatible = false;
                                                            r12 = str2;
                                                        }
                                                    } else {
                                                        z8 = false;
                                                    }
                                                    if (z3 && !z14) {
                                                        errorMsg = "64bits build on 32bits device";
                                                        isCompatible = z8;
                                                    }
                                                }
                                                fileReader3 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
                                                bufferedReader3 = new BufferedReader(fileReader3);
                                                line = bufferedReader3.readLine();
                                                if (line != null) {
                                                    f2 = Float.parseFloat(line) / 1000.0f;
                                                } else {
                                                    f2 = -1.0f;
                                                }
                                                bufferedReader3.close();
                                                fileReader3.close();
                                                machineSpecs = new MachineSpecs();
                                                Log.d(TAG, "machineSpecs: hasArmV6: " + z11 + ", hasArmV7: " + z12 + ", hasX86: " + z13 + ", is64bits: " + z14);
                                                machineSpecs.hasArmV6 = z11;
                                                machineSpecs.hasArmV7 = z12;
                                                machineSpecs.hasFpu = z19;
                                                machineSpecs.hasMips = z18;
                                                machineSpecs.hasNeon = z10;
                                                machineSpecs.hasX86 = z13;
                                                machineSpecs.is64bits = z14;
                                                machineSpecs.bogoMIPS = f4;
                                                machineSpecs.processors = i2;
                                                machineSpecs.frequency = f2;
                                                return isCompatible;
                                            }
                                            lib = null;
                                            fileReader3.close();
                                        } catch (IOException unused7) {
                                        }
                                        bufferedReader3.close();
                                    } catch (IOException unused8) {
                                    }
                                    line = bufferedReader3.readLine();
                                    if (line != null) {
                                        f2 = Float.parseFloat(line) / 1000.0f;
                                    } else {
                                        f2 = -1.0f;
                                    }
                                } catch (IOException unused9) {
                                    Log.w(TAG, "Could not find maximum CPU frequency!");
                                    if (bufferedReader3 != null) {
                                        try {
                                            bufferedReader3.close();
                                        } catch (IOException unused10) {
                                        }
                                    }
                                    if (fileReader3 != null) {
                                        try {
                                            fileReader3.close();
                                        } catch (IOException unused11) {
                                        }
                                    }
                                    f2 = -1.0f;
                                } catch (NumberFormatException unused12) {
                                    Log.w(TAG, "Could not parse maximum CPU frequency!");
                                    Log.w(TAG, "Failed to parse: ");
                                    if (bufferedReader3 != null) {
                                        try {
                                            bufferedReader3.close();
                                        } catch (IOException unused13) {
                                        }
                                    }
                                    if (fileReader3 != null) {
                                        fileReader3.close();
                                    }
                                    f2 = -1.0f;
                                }
                                bufferedReader3 = new BufferedReader(fileReader3);
                            } catch (IOException unused14) {
                                bufferedReader3 = null;
                                Log.w(TAG, "Could not find maximum CPU frequency!");
                                if (bufferedReader3 != null) {
                                    bufferedReader3.close();
                                }
                                if (fileReader3 != null) {
                                    fileReader3.close();
                                }
                                f2 = -1.0f;
                                machineSpecs = new MachineSpecs();
                                Log.d(TAG, "machineSpecs: hasArmV6: " + z11 + ", hasArmV7: " + z12 + ", hasX86: " + z13 + ", is64bits: " + z14);
                                machineSpecs.hasArmV6 = z11;
                                machineSpecs.hasArmV7 = z12;
                                machineSpecs.hasFpu = z19;
                                machineSpecs.hasMips = z18;
                                machineSpecs.hasNeon = z10;
                                machineSpecs.hasX86 = z13;
                                machineSpecs.is64bits = z14;
                                machineSpecs.bogoMIPS = f4;
                                machineSpecs.processors = i2;
                                machineSpecs.frequency = f2;
                                return isCompatible;
                            } catch (NumberFormatException unused15) {
                                bufferedReader3 = null;
                                Log.w(TAG, "Could not parse maximum CPU frequency!");
                                Log.w(TAG, "Failed to parse: ");
                                if (bufferedReader3 != null) {
                                    bufferedReader3.close();
                                }
                                if (fileReader3 != null) {
                                    fileReader3.close();
                                }
                                f2 = -1.0f;
                                machineSpecs = new MachineSpecs();
                                Log.d(TAG, "machineSpecs: hasArmV6: " + z11 + ", hasArmV7: " + z12 + ", hasX86: " + z13 + ", is64bits: " + z14);
                                machineSpecs.hasArmV6 = z11;
                                machineSpecs.hasArmV7 = z12;
                                machineSpecs.hasFpu = z19;
                                machineSpecs.hasMips = z18;
                                machineSpecs.hasNeon = z10;
                                machineSpecs.hasX86 = z13;
                                machineSpecs.is64bits = z14;
                                machineSpecs.bogoMIPS = f4;
                                machineSpecs.processors = i2;
                                machineSpecs.frequency = f2;
                                return isCompatible;
                            } catch (Throwable th3) {
                                th = th3;
                                r3 = 0;
                                r10 = fileReader3;
                                if (r3 != 0) {
                                    try {
                                        r3.close();
                                    } catch (IOException unused16) {
                                    }
                                }
                                if (r10 == 0) {
                                    throw th;
                                }
                                try {
                                    r10.close();
                                    throw th;
                                } catch (IOException unused17) {
                                    throw th;
                                }
                            }
                            fileReader3 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
                        } catch (IOException unused18) {
                            fileReader3 = null;
                        } catch (NumberFormatException unused19) {
                            fileReader3 = null;
                        } catch (Throwable th4) {
                            th = th4;
                            r3 = 0;
                            r10 = 0;
                        }
                        machineSpecs = new MachineSpecs();
                        Log.d(TAG, "machineSpecs: hasArmV6: " + z11 + ", hasArmV7: " + z12 + ", hasX86: " + z13 + ", is64bits: " + z14);
                        machineSpecs.hasArmV6 = z11;
                        machineSpecs.hasArmV7 = z12;
                        machineSpecs.hasFpu = z19;
                        machineSpecs.hasMips = z18;
                        machineSpecs.hasNeon = z10;
                        machineSpecs.hasX86 = z13;
                        machineSpecs.is64bits = z14;
                        machineSpecs.bogoMIPS = f4;
                        machineSpecs.processors = i2;
                        machineSpecs.frequency = f2;
                        return isCompatible;
                    } catch (Throwable th5) {
                        th = th5;
                        r3 = r12;
                        r10 = z8;
                    }
                    fileReader2.close();
                } catch (IOException unused20) {
                }
                bufferedReader2 = new BufferedReader(fileReader2);
                z4 = false;
                z5 = false;
                z6 = false;
                i = 0;
                z7 = false;
                loop1: while (true) {
                    f = -1.0f;
                    while (true) {
                        line2 = bufferedReader2.readLine();
                        if (line2 == null) {
                            break loop1;
                            break loop1;
                        }
                        if (!line2.contains("AArch64")) {
                            z11 = true;
                            z12 = true;
                        } else if (line2.contains("ARMv6")) {
                            z11 = true;
                        } else if (!line2.contains("clflush size")) {
                            z13 = true;
                        } else if (line2.contains("placeholder")) {
                            z4 = true;
                        } else if (!line2.contains("CPU implementer")) {
                            if (line2.contains("microsecond timers")) {
                                z5 = true;
                            }
                        } else if (line2.contains("microsecond timers")) {
                            z5 = true;
                        }
                        if (line2.contains("neon")) {
                            z10 = true;
                        } else {
                            z10 = true;
                        }
                        if (line2.contains("vfp")) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (line2.startsWith("processor")) {
                            i++;
                        }
                        if (f >= 0.0f) {
                        }
                    }
                }
                bufferedReader2.close();
            } catch (IOException unused21) {
                bufferedReader2 = null;
                z4 = false;
                z5 = false;
                z6 = false;
                i = 0;
                z7 = false;
                f = -1.0f;
                if (bufferedReader2 != null) {
                    bufferedReader2.close();
                }
                if (fileReader2 != null) {
                    fileReader2.close();
                }
                boolean z110 = z5;
                boolean z111 = z7;
                float f5 = f;
                if (i == 0) {
                    i2 = 1;
                } else {
                    i2 = i;
                }
                z8 = true;
                isCompatible = true;
                if (lib != null) {
                    if (r12 != 0) {
                        z9 = false;
                        if (z) {
                            errorMsg = "ARM build on non ARM device";
                            isCompatible = false;
                        }
                    } else {
                        z9 = false;
                        if (z) {
                            errorMsg = "ARM build on non ARM device";
                            isCompatible = false;
                        }
                    }
                    if (!z2) {
                        if (z) {
                            errorMsg = "ARM build on MIPS device";
                            isCompatible = z9;
                        }
                    } else if (z) {
                        errorMsg = "ARM build on MIPS device";
                        isCompatible = z9;
                    }
                    if (lib.e_machine == 40) {
                        errorMsg = "ARMv7 build on non-ARMv7 device";
                        isCompatible = false;
                    }
                    r12 = 40;
                    if (lib.e_machine == 40) {
                        str2 = "v6";
                        if (lib.att_arch.startsWith("v6")) {
                            z8 = false;
                            z8 = false;
                            z8 = false;
                            r12 = str2;
                            r12 = str2;
                            if (lib.att_fpu) {
                                errorMsg = "FPU-enabled build on non-FPU device";
                                isCompatible = false;
                                r12 = str2;
                            }
                        } else {
                            z8 = false;
                            z8 = false;
                            z8 = false;
                            r12 = str2;
                            r12 = str2;
                            if (lib.att_fpu) {
                                errorMsg = "FPU-enabled build on non-FPU device";
                                isCompatible = false;
                                r12 = str2;
                            }
                        }
                    } else {
                        z8 = false;
                    }
                    if (z3) {
                        errorMsg = "64bits build on 32bits device";
                        isCompatible = z8;
                    }
                }
                fileReader3 = new FileReader("/sys/devices/system/cpu/cpu0/cpufreq/cpuinfo_max_freq");
                bufferedReader3 = new BufferedReader(fileReader3);
                line = bufferedReader3.readLine();
                if (line != null) {
                    f2 = Float.parseFloat(line) / 1000.0f;
                } else {
                    f2 = -1.0f;
                }
                bufferedReader3.close();
                fileReader3.close();
                machineSpecs = new MachineSpecs();
                Log.d(TAG, "machineSpecs: hasArmV6: " + z11 + ", hasArmV7: " + z12 + ", hasX86: " + z13 + ", is64bits: " + z14);
                machineSpecs.hasArmV6 = z11;
                machineSpecs.hasArmV7 = z12;
                machineSpecs.hasFpu = z111;
                machineSpecs.hasMips = z110;
                machineSpecs.hasNeon = z10;
                machineSpecs.hasX86 = z13;
                machineSpecs.is64bits = z14;
                machineSpecs.bogoMIPS = f5;
                machineSpecs.processors = i2;
                machineSpecs.frequency = f2;
                return isCompatible;
            } catch (Throwable th6) {
                th = th6;
                fileReader = fileReader2;
                bufferedReader = null;
                if (bufferedReader != null) {
                    bufferedReader.close();
                }
                if (fileReader != null) {
                    throw th;
                }
                fileReader.close();
                throw th;
            }
            fileReader2 = new FileReader("/proc/cpuinfo");
        } catch (IOException unused22) {
            fileReader2 = null;
        } catch (Throwable th7) {
            th = th7;
            fileReader = null;
        }
        Log.w(TAG, "WARNING: Unable to read libvlcjni.so; cannot check device ABI!");
        r12 = 0;
        z = false;
        z2 = false;
        z3 = false;
        boolean z112 = z5;
        boolean z113 = z7;
        float f6 = f;
        if (i == 0) {
            i2 = 1;
        } else {
            i2 = i;
        }
        z8 = true;
        isCompatible = true;
        if (lib != null) {
            if (r12 != 0) {
                z9 = false;
                if (z) {
                    errorMsg = "ARM build on non ARM device";
                    isCompatible = false;
                }
            } else {
                z9 = false;
                if (z) {
                    errorMsg = "ARM build on non ARM device";
                    isCompatible = false;
                }
            }
            if (!z2) {
                if (z) {
                    errorMsg = "ARM build on MIPS device";
                    isCompatible = z9;
                }
            } else if (z) {
                errorMsg = "ARM build on MIPS device";
                isCompatible = z9;
            }
            if (lib.e_machine == 40) {
                errorMsg = "ARMv7 build on non-ARMv7 device";
                isCompatible = false;
            }
            r12 = 40;
            if (lib.e_machine == 40) {
                str2 = "v6";
                if (lib.att_arch.startsWith("v6")) {
                    z8 = false;
                    z8 = false;
                    z8 = false;
                    r12 = str2;
                    r12 = str2;
                    if (lib.att_fpu) {
                        errorMsg = "FPU-enabled build on non-FPU device";
                        isCompatible = false;
                        r12 = str2;
                    }
                } else {
                    z8 = false;
                    z8 = false;
                    z8 = false;
                    r12 = str2;
                    r12 = str2;
                    if (lib.att_fpu) {
                        errorMsg = "FPU-enabled build on non-FPU device";
                        isCompatible = false;
                        r12 = str2;
                    }
                }
            } else {
                z8 = false;
            }
            if (z3) {
                errorMsg = "64bits build on 32bits device";
                isCompatible = z8;
            }
        }
    }

    public static MachineSpecs getMachineSpecs() {
        return machineSpecs;
    }

    private static class ElfData {
        String att_arch;
        boolean att_fpu;
        int e_machine;
        int e_shnum;
        int e_shoff;
        boolean is64bits;
        ByteOrder order;
        int sh_offset;
        int sh_size;

        private ElfData() {
        }
    }

    private static File searchLibrary(ApplicationInfo applicationInfo) {
        String[] strArrSplit = (applicationInfo.flags & 1) != 0 ? System.getProperty("java.library.path").split(LatexConstant.Colon) : new String[]{applicationInfo.nativeLibraryDir};
        if (strArrSplit[0] == null) {
            Log.e(TAG, "can't find library path");
            return null;
        }
        for (String str : strArrSplit) {
            File file = new File(str, "libvlcjni.so");
            if (file.exists() && file.canRead()) {
                return file;
            }
        }
        Log.e(TAG, "WARNING: Can't find shared library");
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0072 A[EXC_TOP_SPLITTER, PHI: r2
      0x0072: PHI (r2v4 java.io.RandomAccessFile) = (r2v3 java.io.RandomAccessFile), (r2v5 java.io.RandomAccessFile) binds: [B:50:0x0070, B:56:0x007b] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0080: MOVE (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:60:0x0080 */
    private static ElfData readLib(File file) throws Throwable {
        RandomAccessFile randomAccessFile;
        RandomAccessFile randomAccessFile2;
        RandomAccessFile randomAccessFile3 = null;
        byte b = 0;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
                try {
                    ElfData elfData = new ElfData();
                    if (!readHeader(randomAccessFile, elfData)) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException unused) {
                        }
                        return null;
                    }
                    int i = elfData.e_machine;
                    if (i != 3 && i != 8) {
                        if (i == 40) {
                            randomAccessFile.close();
                            RandomAccessFile randomAccessFile4 = new RandomAccessFile(file, "r");
                            try {
                                if (!readSection(randomAccessFile4, elfData)) {
                                    try {
                                        randomAccessFile4.close();
                                    } catch (IOException unused2) {
                                    }
                                    return null;
                                }
                                randomAccessFile4.close();
                                randomAccessFile = new RandomAccessFile(file, "r");
                                if (readArmAttributes(randomAccessFile, elfData)) {
                                    try {
                                        randomAccessFile.close();
                                    } catch (IOException unused3) {
                                    }
                                    return elfData;
                                }
                                try {
                                    randomAccessFile.close();
                                } catch (IOException unused4) {
                                }
                                return null;
                            } catch (FileNotFoundException e) {
                                e = e;
                                randomAccessFile = randomAccessFile4;
                            } catch (IOException e2) {
                                e = e2;
                                randomAccessFile = randomAccessFile4;
                                e.printStackTrace();
                                if (randomAccessFile != null) {
                                    try {
                                        randomAccessFile.close();
                                    } catch (IOException unused5) {
                                    }
                                }
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                randomAccessFile3 = randomAccessFile4;
                                if (randomAccessFile3 != null) {
                                    try {
                                        randomAccessFile3.close();
                                    } catch (IOException unused6) {
                                    }
                                }
                                throw th;
                            }
                        } else if (i != 62 && i != 183) {
                            try {
                                randomAccessFile.close();
                            } catch (IOException unused7) {
                            }
                            return null;
                        }
                    }
                    try {
                        randomAccessFile.close();
                    } catch (IOException unused8) {
                    }
                    return elfData;
                } catch (FileNotFoundException e3) {
                    e = e3;
                } catch (IOException e4) {
                    e = e4;
                }
            } catch (FileNotFoundException e5) {
                e = e5;
                randomAccessFile = null;
            } catch (IOException e6) {
                e = e6;
                randomAccessFile = null;
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            randomAccessFile3 = randomAccessFile2;
        }
        e.printStackTrace();
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        return null;
    }

    private static boolean readHeader(RandomAccessFile randomAccessFile, ElfData elfData) throws IOException {
        byte[] bArr = new byte[52];
        randomAccessFile.readFully(bArr);
        if (bArr[0] != 127 || bArr[1] != 69 || bArr[2] != 76 || bArr[3] != 70 || (bArr[4] != 1 && bArr[4] != 2)) {
            Log.e(TAG, "ELF header invalid");
            return false;
        }
        elfData.is64bits = bArr[4] == 2;
        elfData.order = bArr[5] == 1 ? ByteOrder.LITTLE_ENDIAN : ByteOrder.BIG_ENDIAN;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(elfData.order);
        elfData.e_machine = byteBufferWrap.getShort(18);
        elfData.e_shoff = byteBufferWrap.getInt(32);
        elfData.e_shnum = byteBufferWrap.getShort(48);
        return true;
    }

    private static boolean readSection(RandomAccessFile randomAccessFile, ElfData elfData) throws IOException {
        byte[] bArr = new byte[40];
        randomAccessFile.seek(elfData.e_shoff);
        for (int i = 0; i < elfData.e_shnum; i++) {
            randomAccessFile.readFully(bArr);
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            byteBufferWrap.order(elfData.order);
            if (byteBufferWrap.getInt(4) == SHT_ARM_ATTRIBUTES) {
                elfData.sh_offset = byteBufferWrap.getInt(16);
                elfData.sh_size = byteBufferWrap.getInt(20);
                return true;
            }
        }
        return false;
    }

    private static boolean readArmAttributes(RandomAccessFile randomAccessFile, ElfData elfData) throws IOException {
        byte[] bArr = new byte[elfData.sh_size];
        randomAccessFile.seek(elfData.sh_offset);
        randomAccessFile.readFully(bArr);
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
        byteBufferWrap.order(elfData.order);
        if (byteBufferWrap.get() != 65) {
            return false;
        }
        while (byteBufferWrap.remaining() > 0) {
            int iPosition = byteBufferWrap.position();
            int i = byteBufferWrap.getInt();
            if (getString(byteBufferWrap).equals("aeabi")) {
                while (byteBufferWrap.position() < iPosition + i) {
                    int iPosition2 = byteBufferWrap.position();
                    byte b = byteBufferWrap.get();
                    int i2 = byteBufferWrap.getInt();
                    if (b != 1) {
                        byteBufferWrap.position(iPosition2 + i2);
                    } else {
                        while (byteBufferWrap.position() < iPosition2 + i2) {
                            int uleb128 = getUleb128(byteBufferWrap);
                            if (uleb128 == 6) {
                                elfData.att_arch = CPU_archs[getUleb128(byteBufferWrap)];
                            } else if (uleb128 == 27) {
                                getUleb128(byteBufferWrap);
                                elfData.att_fpu = true;
                            } else {
                                int i3 = uleb128 % 128;
                                if (i3 == 4 || i3 == 5 || i3 == 32 || (i3 > 32 && (i3 & 1) != 0)) {
                                    getString(byteBufferWrap);
                                } else {
                                    getUleb128(byteBufferWrap);
                                }
                            }
                        }
                    }
                }
                break;
            }
        }
        return true;
    }

    private static String getString(ByteBuffer byteBuffer) {
        char c;
        StringBuilder sb = new StringBuilder(byteBuffer.limit());
        while (byteBuffer.remaining() > 0 && (c = (char) byteBuffer.get()) != 0) {
            sb.append(c);
        }
        return sb.toString();
    }

    private static int getUleb128(ByteBuffer byteBuffer) {
        byte b;
        int i = 0;
        do {
            b = byteBuffer.get();
            i = (i << 7) | (b & ByteCompanionObject.MAX_VALUE);
        } while ((b & ByteCompanionObject.MIN_VALUE) > 0);
        return i;
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0038  */
    public static Uri UriFromMrl(String str) {
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder(charArray.length * 2);
        int i = 0;
        while (i < charArray.length) {
            char c = charArray[i];
            if (c == '%' && charArray.length - i >= 3) {
                try {
                    int i2 = Integer.parseInt(new String(charArray, i + 1, 2), 16);
                    if (URI_AUTHORIZED_CHARS.indexOf(i2) != -1) {
                        sb.append((char) i2);
                        i += 2;
                    } else {
                        sb.append(c);
                    }
                } catch (NumberFormatException unused) {
                }
            } else {
                sb.append(c);
            }
            i++;
        }
        return Uri.parse(sb.toString());
    }

    public static String encodeVLCUri(Uri uri) {
        return encodeVLCString(uri.toString());
    }

    public static String encodeVLCString(String str) {
        char[] charArray = str.toCharArray();
        StringBuilder sb = new StringBuilder(charArray.length * 2);
        for (char c : charArray) {
            if (URI_AUTHORIZED_CHARS.indexOf(c) != -1) {
                sb.append("%").append(Integer.toHexString(c));
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    public static byte[] getThumbnail(LibVLC libVLC, Uri uri, int i, int i2) {
        if (uri.getLastPathSegment().endsWith(".iso")) {
            uri = Uri.parse("dvdsimple://" + uri.getEncodedPath());
        }
        Media media = new Media(libVLC, uri);
        byte[] thumbnail = getThumbnail(media, i, i2);
        media.release();
        return thumbnail;
    }

    public static byte[] getThumbnail(Media media, int i, int i2) {
        media.addOption(":no-audio");
        media.addOption(":no-spu");
        media.addOption(":no-osd");
        media.addOption(":input-fast-seek");
        return nativeGetThumbnail(media, i, i2);
    }
}
