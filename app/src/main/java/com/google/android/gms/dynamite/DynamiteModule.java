package com.google.android.gms.dynamite;

import android.content.ContentProviderClient;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.database.Cursor;
import android.database.MatrixCursor;
import android.net.Uri;
import android.os.Build;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.CrashUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import dalvik.system.DelegateLastClassLoader;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
/* JADX INFO: loaded from: classes.dex */
public final class DynamiteModule {
    public static final int LOCAL = -1;
    public static final int NONE = 0;
    public static final int NO_SELECTION = 0;
    public static final int REMOTE = 1;
    private static Boolean zzc = null;
    private static String zzd = null;
    private static boolean zze = false;
    private static int zzf = -1;
    private static Boolean zzg;
    private static zzp zzl;
    private static zzq zzm;
    private final Context zzk;
    private static final ThreadLocal zzh = new ThreadLocal();
    private static final ThreadLocal zzi = new zze();
    private static final VersionPolicy.IVersions zzj = new zzf();
    public static final VersionPolicy PREFER_REMOTE = new zzg();
    public static final VersionPolicy PREFER_LOCAL = new zzh();
    public static final VersionPolicy PREFER_REMOTE_VERSION_NO_FORCE_STAGING = new zzi();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION = new zzj();
    public static final VersionPolicy PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING = new zzk();
    public static final VersionPolicy PREFER_HIGHEST_OR_REMOTE_VERSION = new zzl();
    public static final VersionPolicy zza = new zzm();
    public static final VersionPolicy zzb = new zzc();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static class DynamiteLoaderClassLoader {
        public static ClassLoader sClassLoader;
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public static class LoadingException extends Exception {
        /* synthetic */ LoadingException(String str, Throwable th, byte[] bArr) {
            super(str, th);
        }

        /* synthetic */ LoadingException(String str, byte[] bArr) {
            super(str);
        }
    }

    /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
    public interface VersionPolicy {

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
        public interface IVersions {
            int zza(Context context, String str, boolean z) throws LoadingException;

            int zzb(Context context, String str);
        }

        /* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.9.0 */
        public static class SelectionResult {
            public int localVersion = 0;
            public int remoteVersion = 0;
            public int selection = 0;
        }

        SelectionResult selectModule(Context context, String str, IVersions iVersions) throws LoadingException;
    }

    private DynamiteModule(Context context) {
        Preconditions.checkNotNull(context);
        this.zzk = context;
    }

    public static int getLocalVersion(Context context, String str) {
        try {
            ClassLoader classLoader = context.getApplicationContext().getClassLoader();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 61);
            sb.append("com.google.android.gms.dynamite.descriptors.");
            sb.append(str);
            sb.append(".ModuleDescriptor");
            Class<?> clsLoadClass = classLoader.loadClass(sb.toString());
            Field declaredField = clsLoadClass.getDeclaredField("MODULE_ID");
            Field declaredField2 = clsLoadClass.getDeclaredField("MODULE_VERSION");
            if (Objects.equal(declaredField.get(null), str)) {
                return declaredField2.getInt(null);
            }
            String strValueOf = String.valueOf(declaredField.get(null));
            StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 50 + String.valueOf(str).length() + 1);
            sb2.append("Module descriptor id '");
            sb2.append(strValueOf);
            sb2.append("' didn't match expected id '");
            sb2.append(str);
            sb2.append("'");
            Log.e("DynamiteModule", sb2.toString());
            return 0;
        } catch (ClassNotFoundException unused) {
            StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 45);
            sb3.append("Local module descriptor class for ");
            sb3.append(str);
            sb3.append(" not found.");
            Log.w("DynamiteModule", sb3.toString());
            return 0;
        } catch (Exception e) {
            String message = e.getMessage();
            String.valueOf(message);
            Log.e("DynamiteModule", "Failed to load module descriptor class: ".concat(String.valueOf(message)));
            return 0;
        }
    }

    public static int getRemoteVersion(Context context, String str) {
        return zza(context, str, false);
    }

    /* JADX WARN: Code duplicated, block: B:122:0x02d0  */
    /* JADX WARN: Code duplicated, block: B:123:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:126:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:131:0x02f5 A[Catch: all -> 0x0368, TryCatch #6 {all -> 0x0368, blocks: (B:5:0x0045, B:9:0x00bc, B:14:0x00c4, B:17:0x00ca, B:30:0x00ec, B:103:0x0270, B:104:0x027b, B:115:0x0291, B:117:0x02b9, B:119:0x02c8, B:129:0x02ec, B:130:0x02f4, B:107:0x027f, B:109:0x0281, B:110:0x028b, B:131:0x02f5, B:132:0x0316, B:133:0x0317, B:134:0x0367), top: B:153:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:151:0x0133 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:154:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:17:0x00ca A[Catch: all -> 0x0368, TRY_LEAVE, TryCatch #6 {all -> 0x0368, blocks: (B:5:0x0045, B:9:0x00bc, B:14:0x00c4, B:17:0x00ca, B:30:0x00ec, B:103:0x0270, B:104:0x027b, B:115:0x0291, B:117:0x02b9, B:119:0x02c8, B:129:0x02ec, B:130:0x02f4, B:107:0x027f, B:109:0x0281, B:110:0x028b, B:131:0x02f5, B:132:0x0316, B:133:0x0317, B:134:0x0367), top: B:153:0x0045 }] */
    /* JADX WARN: Code duplicated, block: B:20:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:21:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:24:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:27:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:29:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:34:0x00f5 A[Catch: all -> 0x026a, TryCatch #7 {, blocks: (B:32:0x00ef, B:34:0x00f5, B:35:0x00f7, B:96:0x0261, B:97:0x0269), top: B:154:0x00ef }] */
    /* JADX WARN: Code duplicated, block: B:37:0x00fa A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:39:0x0101 A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:44:0x0138 A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TRY_ENTER, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:70:0x01ac A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:75:0x01b8 A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01ef A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:79:0x01f6 A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:81:0x01fe A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:82:0x020d A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:84:0x0216 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0218 A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:86:0x0228 A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:89:0x023d A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0246 A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:92:0x024f A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:94:0x0258 A[Catch: all -> 0x026d, LoadingException -> 0x027c, RemoteException -> 0x0280, TryCatch #8 {RemoteException -> 0x0280, LoadingException -> 0x027c, all -> 0x026d, blocks: (B:31:0x00ee, B:37:0x00fa, B:39:0x0101, B:40:0x0132, B:44:0x0138, B:46:0x0140, B:48:0x0144, B:49:0x014e, B:56:0x015b, B:58:0x0161, B:60:0x0188, B:62:0x0190, B:63:0x0197, B:64:0x019f, B:59:0x0175, B:67:0x01a2, B:68:0x01a3, B:69:0x01ab, B:70:0x01ac, B:71:0x01b4, B:74:0x01b7, B:75:0x01b8, B:77:0x01ef, B:79:0x01f6, B:81:0x01fe, B:87:0x0237, B:89:0x023d, B:90:0x0246, B:91:0x024e, B:82:0x020d, B:83:0x0215, B:85:0x0218, B:86:0x0228, B:92:0x024f, B:93:0x0257, B:94:0x0258, B:95:0x0260, B:100:0x026c), top: B:155:0x00ee }] */
    /* JADX WARN: Code duplicated, block: B:96:0x0261 A[Catch: all -> 0x026a, TRY_ENTER, TryCatch #7 {, blocks: (B:32:0x00ef, B:34:0x00f5, B:35:0x00f7, B:96:0x0261, B:97:0x0269), top: B:154:0x00ef }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r29v0, types: [com.google.android.gms.dynamite.DynamiteModule$VersionPolicy] */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.lang.Class<com.google.android.gms.dynamite.DynamiteModule>] */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v9, types: [android.content.Context] */
    public static DynamiteModule load(Context context, VersionPolicy versionPolicy, String str) throws LoadingException {
        int i;
        DynamiteModule dynamiteModuleZze;
        Cursor cursor;
        int i2;
        Boolean bool;
        zzp zzpVarZzg;
        int iZzi;
        IObjectWrapper iObjectWrapperZze;
        Object objUnwrap;
        zzn zznVar;
        zzq zzqVar;
        zzn zznVar2;
        Boolean boolValueOf;
        IObjectWrapper iObjectWrapperZze2;
        Cursor cursor2;
        ?? r4 = DynamiteModule.class;
        Context applicationContext = context.getApplicationContext();
        if (applicationContext == null) {
            throw new LoadingException("null application Context", null);
        }
        ThreadLocal threadLocal = zzh;
        zzn zznVar3 = (zzn) threadLocal.get();
        zzn zznVar4 = new zzn(null);
        threadLocal.set(zznVar4);
        ThreadLocal threadLocal2 = zzi;
        long jLongValue = ((Long) threadLocal2.get()).longValue();
        try {
            threadLocal2.set(Long.valueOf(SystemClock.uptimeMillis()));
            VersionPolicy.SelectionResult selectionResultSelectModule = versionPolicy.selectModule(context, str, zzj);
            int i3 = selectionResultSelectModule.localVersion;
            int i4 = selectionResultSelectModule.remoteVersion;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 26 + String.valueOf(i3).length() + 19 + String.valueOf(str).length() + 1 + String.valueOf(i4).length());
            sb.append("Considering local module ");
            sb.append(str);
            sb.append(LatexConstant.Colon);
            sb.append(i3);
            sb.append(" and remote module ");
            sb.append(str);
            sb.append(LatexConstant.Colon);
            sb.append(i4);
            Log.i("DynamiteModule", sb.toString());
            int i5 = selectionResultSelectModule.selection;
            if (i5 != 0) {
                if (i5 != -1) {
                    if (i5 == 1 || selectionResultSelectModule.remoteVersion != 0) {
                        if (i5 == -1) {
                            DynamiteModule dynamiteModuleZze2 = zze(applicationContext, str);
                            if (jLongValue == 0) {
                                threadLocal2.remove();
                            } else {
                                threadLocal2.set(Long.valueOf(jLongValue));
                            }
                            cursor2 = zznVar4.zza;
                            if (cursor2 != null) {
                                cursor2.close();
                            }
                            threadLocal.set(zznVar3);
                            return dynamiteModuleZze2;
                        }
                        if (i5 == 1) {
                            StringBuilder sb2 = new StringBuilder(String.valueOf(i5).length() + 36);
                            sb2.append("VersionPolicy returned invalid code:");
                            sb2.append(i5);
                            throw new LoadingException(sb2.toString(), null);
                        }
                        try {
                            try {
                                i2 = selectionResultSelectModule.remoteVersion;
                                try {
                                    synchronized (r4) {
                                        if (zzb(context)) {
                                            throw new LoadingException("Remote loading disabled", null);
                                        }
                                        bool = zzc;
                                    }
                                    if (bool != null) {
                                        throw new LoadingException("Failed to determine which loading route to use.", null);
                                    }
                                    if (bool.booleanValue()) {
                                        StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                                        sb3.append("Selected remote version of ");
                                        sb3.append(str);
                                        sb3.append(", version >= ");
                                        sb3.append(i2);
                                        Log.i("DynamiteModule", sb3.toString());
                                        synchronized (r4) {
                                            zzqVar = zzm;
                                        }
                                        if (zzqVar != null) {
                                            throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                        }
                                        zznVar2 = (zzn) threadLocal.get();
                                        if (zznVar2 != null || zznVar2.zza == null) {
                                            throw new LoadingException("No result cursor", null);
                                        }
                                        Context applicationContext2 = context.getApplicationContext();
                                        Cursor cursor3 = zznVar2.zza;
                                        ObjectWrapper.wrap(null);
                                        synchronized (r4) {
                                            boolValueOf = Boolean.valueOf(zzf >= 2);
                                        }
                                        if (boolValueOf.booleanValue()) {
                                            Log.v("DynamiteModule", "Dynamite loader version >= 2, using loadModule2NoCrashUtils");
                                            iObjectWrapperZze2 = zzqVar.zzf(ObjectWrapper.wrap(applicationContext2), str, i2, ObjectWrapper.wrap(cursor3));
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to loadModule2");
                                            iObjectWrapperZze2 = zzqVar.zze(ObjectWrapper.wrap(applicationContext2), str, i2, ObjectWrapper.wrap(cursor3));
                                        }
                                        Context context2 = (Context) ObjectWrapper.unwrap(iObjectWrapperZze2);
                                        if (context2 == null) {
                                            throw new LoadingException("Failed to get module context", null);
                                        }
                                        dynamiteModuleZze = new DynamiteModule(context2);
                                    } else {
                                        StringBuilder sb4 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                                        sb4.append("Selected remote version of ");
                                        sb4.append(str);
                                        sb4.append(", version >= ");
                                        sb4.append(i2);
                                        Log.i("DynamiteModule", sb4.toString());
                                        zzpVarZzg = zzg(context);
                                        if (zzpVarZzg != null) {
                                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                                        }
                                        iZzi = zzpVarZzg.zzi();
                                        if (iZzi >= 3) {
                                            zznVar = (zzn) threadLocal.get();
                                            if (zznVar != null) {
                                                throw new LoadingException("No cached result cursor holder", null);
                                            }
                                            iObjectWrapperZze = zzpVarZzg.zzk(ObjectWrapper.wrap(context), str, i2, ObjectWrapper.wrap(zznVar.zza));
                                        } else if (iZzi == 2) {
                                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                                            iObjectWrapperZze = zzpVarZzg.zzg(ObjectWrapper.wrap(context), str, i2);
                                        } else {
                                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                                            iObjectWrapperZze = zzpVarZzg.zze(ObjectWrapper.wrap(context), str, i2);
                                        }
                                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                                        if (objUnwrap != null) {
                                            throw new LoadingException("Failed to load remote module.", null);
                                        }
                                        dynamiteModuleZze = new DynamiteModule((Context) objUnwrap);
                                    }
                                    if (jLongValue == 0) {
                                        zzi.remove();
                                    } else {
                                        zzi.set(Long.valueOf(jLongValue));
                                    }
                                    cursor = zznVar4.zza;
                                    if (cursor != null) {
                                        cursor.close();
                                    }
                                    zzh.set(zznVar3);
                                    return dynamiteModuleZze;
                                } catch (RemoteException e) {
                                    throw new LoadingException("Failed to load remote module.", e, null);
                                } catch (LoadingException e2) {
                                    throw e2;
                                } catch (Throwable th) {
                                    CrashUtils.addDynamiteErrorToDropBox(context, th);
                                    throw new LoadingException("Failed to load remote module.", th, null);
                                }
                            } catch (LoadingException e3) {
                                e = e3;
                                String message = e.getMessage();
                                StringBuilder sb5 = new StringBuilder(String.valueOf(message).length() + 30);
                                sb5.append("Failed to load remote module: ");
                                sb5.append(message);
                                Log.w("DynamiteModule", sb5.toString());
                                i = selectionResultSelectModule.localVersion;
                                if (i != 0) {
                                }
                                throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                            }
                        } catch (LoadingException e4) {
                            e = e4;
                            r4 = context;
                            String message2 = e.getMessage();
                            StringBuilder sb6 = new StringBuilder(String.valueOf(message2).length() + 30);
                            sb6.append("Failed to load remote module: ");
                            sb6.append(message2);
                            Log.w("DynamiteModule", sb6.toString());
                            i = selectionResultSelectModule.localVersion;
                            if (i != 0 || versionPolicy.selectModule(r4, str, new zzo(i, 0)).selection != -1) {
                                throw new LoadingException("Remote load failed. No local fallback found.", e, null);
                            }
                            dynamiteModuleZze = zze(applicationContext, str);
                        }
                    }
                } else if (selectionResultSelectModule.localVersion != 0) {
                    i5 = -1;
                    if (i5 == 1) {
                    }
                    if (i5 == -1) {
                        DynamiteModule dynamiteModuleZze3 = zze(applicationContext, str);
                        if (jLongValue == 0) {
                            threadLocal2.remove();
                        } else {
                            threadLocal2.set(Long.valueOf(jLongValue));
                        }
                        cursor2 = zznVar4.zza;
                        if (cursor2 != null) {
                            cursor2.close();
                        }
                        threadLocal.set(zznVar3);
                        return dynamiteModuleZze3;
                    }
                    if (i5 == 1) {
                        StringBuilder sb7 = new StringBuilder(String.valueOf(i5).length() + 36);
                        sb7.append("VersionPolicy returned invalid code:");
                        sb7.append(i5);
                        throw new LoadingException(sb7.toString(), null);
                    }
                    i2 = selectionResultSelectModule.remoteVersion;
                    synchronized (r4) {
                        if (zzb(context)) {
                            throw new LoadingException("Remote loading disabled", null);
                        }
                        bool = zzc;
                        if (bool != null) {
                            throw new LoadingException("Failed to determine which loading route to use.", null);
                        }
                        if (bool.booleanValue()) {
                            StringBuilder sb8 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                            sb8.append("Selected remote version of ");
                            sb8.append(str);
                            sb8.append(", version >= ");
                            sb8.append(i2);
                            Log.i("DynamiteModule", sb8.toString());
                            synchronized (r4) {
                                zzqVar = zzm;
                                if (zzqVar != null) {
                                    throw new LoadingException("DynamiteLoaderV2 was not cached.", null);
                                }
                                zznVar2 = (zzn) threadLocal.get();
                                if (zznVar2 != null) {
                                }
                                throw new LoadingException("No result cursor", null);
                            }
                        }
                        StringBuilder sb9 = new StringBuilder(String.valueOf(str).length() + 40 + String.valueOf(i2).length());
                        sb9.append("Selected remote version of ");
                        sb9.append(str);
                        sb9.append(", version >= ");
                        sb9.append(i2);
                        Log.i("DynamiteModule", sb9.toString());
                        zzpVarZzg = zzg(context);
                        if (zzpVarZzg != null) {
                            throw new LoadingException("Failed to create IDynamiteLoader.", null);
                        }
                        iZzi = zzpVarZzg.zzi();
                        if (iZzi >= 3) {
                            zznVar = (zzn) threadLocal.get();
                            if (zznVar != null) {
                                throw new LoadingException("No cached result cursor holder", null);
                            }
                            iObjectWrapperZze = zzpVarZzg.zzk(ObjectWrapper.wrap(context), str, i2, ObjectWrapper.wrap(zznVar.zza));
                        } else if (iZzi == 2) {
                            Log.w("DynamiteModule", "IDynamite loader version = 2");
                            iObjectWrapperZze = zzpVarZzg.zzg(ObjectWrapper.wrap(context), str, i2);
                        } else {
                            Log.w("DynamiteModule", "Dynamite loader version < 2, falling back to createModuleContext");
                            iObjectWrapperZze = zzpVarZzg.zze(ObjectWrapper.wrap(context), str, i2);
                        }
                        objUnwrap = ObjectWrapper.unwrap(iObjectWrapperZze);
                        if (objUnwrap != null) {
                            throw new LoadingException("Failed to load remote module.", null);
                        }
                        dynamiteModuleZze = new DynamiteModule((Context) objUnwrap);
                        if (jLongValue == 0) {
                            zzi.remove();
                        } else {
                            zzi.set(Long.valueOf(jLongValue));
                        }
                        cursor = zznVar4.zza;
                        if (cursor != null) {
                            cursor.close();
                        }
                        zzh.set(zznVar3);
                        return dynamiteModuleZze;
                    }
                }
            }
            int i6 = selectionResultSelectModule.localVersion;
            int i7 = selectionResultSelectModule.remoteVersion;
            StringBuilder sb10 = new StringBuilder(String.valueOf(str).length() + 46 + String.valueOf(i6).length() + 23 + String.valueOf(i7).length() + 1);
            sb10.append("No acceptable module ");
            sb10.append(str);
            sb10.append(" found. Local version is ");
            sb10.append(i6);
            sb10.append(" and remote version is ");
            sb10.append(i7);
            sb10.append(LatexConstant.DECIMAL_POINT);
            throw new LoadingException(sb10.toString(), null);
        } catch (Throwable th2) {
            if (jLongValue == 0) {
                zzi.remove();
            } else {
                zzi.set(Long.valueOf(jLongValue));
            }
            Cursor cursor4 = zznVar4.zza;
            if (cursor4 != null) {
                cursor4.close();
            }
            zzh.set(zznVar3);
            throw th2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:89:0x0170 A[PHI: r0
      0x0170: PHI (r0v5 ??) = (r0v16 ??), (r0v17 ??) binds: [B:85:0x0167, B:87:0x016d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:95:0x0181 A[Catch: all -> 0x01e5, TRY_ENTER, TRY_LEAVE, TryCatch #3 {all -> 0x01e5, blocks: (B:4:0x0006, B:62:0x00ea, B:64:0x00f0, B:69:0x0119, B:91:0x0173, B:95:0x0181, B:116:0x01de, B:117:0x01e1, B:111:0x01d6, B:67:0x00f6, B:120:0x01e4, B:5:0x0007, B:8:0x000d, B:9:0x0029, B:60:0x00e7, B:20:0x004a, B:42:0x00a4, B:45:0x00a7, B:53:0x00c0, B:61:0x00e9, B:59:0x00c6), top: B:126:0x0006, inners: #1, #6 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.lang.StringBuilder] */
    public static int zza(Context context, String str, boolean z) {
        Throwable th;
        RemoteException e;
        ?? r0;
        ?? r1;
        Cursor cursor;
        try {
            synchronized (DynamiteModule.class) {
                Boolean bool = zzc;
                Cursor cursor2 = null;
                int iZzf = 0;
                if (bool == null) {
                    try {
                        Field declaredField = context.getApplicationContext().getClassLoader().loadClass(DynamiteLoaderClassLoader.class.getName()).getDeclaredField("sClassLoader");
                        synchronized (declaredField.getDeclaringClass()) {
                            ClassLoader classLoader = (ClassLoader) declaredField.get(null);
                            if (classLoader == ClassLoader.getSystemClassLoader()) {
                                bool = Boolean.FALSE;
                            } else if (classLoader != null) {
                                try {
                                    zzf(classLoader);
                                } catch (LoadingException unused) {
                                }
                                bool = Boolean.TRUE;
                            } else {
                                if (!zzb(context)) {
                                    return 0;
                                }
                                if (zze || Boolean.TRUE.equals(null)) {
                                    declaredField.set(null, ClassLoader.getSystemClassLoader());
                                    bool = Boolean.FALSE;
                                } else {
                                    try {
                                        int iZzc = zzc(context, str, z, true);
                                        String str2 = zzd;
                                        if (str2 != null && !str2.isEmpty()) {
                                            ClassLoader classLoaderZza = zzb.zza();
                                            if (classLoaderZza == null) {
                                                if (Build.VERSION.SDK_INT >= 29) {
                                                    String str3 = zzd;
                                                    Preconditions.checkNotNull(str3);
                                                    classLoaderZza = new DelegateLastClassLoader(str3, ClassLoader.getSystemClassLoader());
                                                } else {
                                                    String str4 = zzd;
                                                    Preconditions.checkNotNull(str4);
                                                    classLoaderZza = new zzd(str4, ClassLoader.getSystemClassLoader());
                                                }
                                            }
                                            zzf(classLoaderZza);
                                            declaredField.set(null, classLoaderZza);
                                            zzc = Boolean.TRUE;
                                            return iZzc;
                                        }
                                        return iZzc;
                                    } catch (LoadingException unused2) {
                                        declaredField.set(null, ClassLoader.getSystemClassLoader());
                                        bool = Boolean.FALSE;
                                    }
                                }
                            }
                            zzc = bool;
                        }
                    } catch (ClassNotFoundException | IllegalAccessException | NoSuchFieldException e2) {
                        String string = e2.toString();
                        StringBuilder sb = new StringBuilder(string.length() + 30);
                        sb.append("Failed to load module via V2: ");
                        sb.append(string);
                        Log.w("DynamiteModule", sb.toString());
                        bool = Boolean.FALSE;
                    }
                }
                if (bool.booleanValue()) {
                    try {
                        return zzc(context, str, z, false);
                    } catch (LoadingException e3) {
                        String message = e3.getMessage();
                        StringBuilder sb2 = new StringBuilder(String.valueOf(message).length() + 42);
                        sb2.append("Failed to retrieve remote module version: ");
                        sb2.append(message);
                        Log.w("DynamiteModule", sb2.toString());
                        return 0;
                    }
                }
                ?? r2 = "Failed to retrieve remote module version: ";
                zzp zzpVarZzg = zzg(context);
                if (zzpVarZzg != null) {
                    try {
                        try {
                            int iZzi = zzpVarZzg.zzi();
                            if (iZzi >= 3) {
                                zzn zznVar = (zzn) zzh.get();
                                if (zznVar == null || (cursor = zznVar.zza) == null) {
                                    Cursor cursor3 = (Cursor) ObjectWrapper.unwrap(zzpVarZzg.zzj(ObjectWrapper.wrap(context), str, z, ((Long) zzi.get()).longValue()));
                                    if (cursor3 != null) {
                                        try {
                                            if (cursor3.moveToFirst()) {
                                                int i = cursor3.getInt(0);
                                                ?? r3 = r2;
                                                if (i > 0) {
                                                    boolean zZzd = zzd(cursor3);
                                                    r1 = zZzd;
                                                    r3 = zZzd;
                                                    if (!zZzd) {
                                                        cursor2 = cursor3;
                                                        r1 = r3;
                                                    }
                                                } else {
                                                    cursor2 = cursor3;
                                                    r1 = r3;
                                                }
                                                if (cursor2 != null) {
                                                    cursor2.close();
                                                }
                                                iZzf = i;
                                                r2 = r1;
                                            } else {
                                                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                                r2 = r2;
                                                if (cursor3 != null) {
                                                    cursor3.close();
                                                    r2 = r2;
                                                }
                                            }
                                        } catch (RemoteException e4) {
                                            e = e4;
                                            cursor2 = cursor3;
                                            r0 = r2;
                                            String message2 = e.getMessage();
                                            ?? sb3 = new StringBuilder(String.valueOf(message2).length() + 42);
                                            sb3.append(r0);
                                            sb3.append(message2);
                                            Log.w("DynamiteModule", sb3.toString());
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            cursor2 = cursor3;
                                            if (cursor2 != null) {
                                                cursor2.close();
                                            }
                                            throw th;
                                        }
                                    } else {
                                        Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                                        r2 = r2;
                                        if (cursor3 != null) {
                                            cursor3.close();
                                            r2 = r2;
                                        }
                                    }
                                } else {
                                    iZzf = cursor.getInt(0);
                                    r2 = r2;
                                }
                            } else if (iZzi == 2) {
                                Log.w("DynamiteModule", "IDynamite loader version = 2, no high precision latency measurement.");
                                iZzf = zzpVarZzg.zzh(ObjectWrapper.wrap(context), str, z);
                                r2 = r2;
                            } else {
                                Log.w("DynamiteModule", "IDynamite loader version < 2, falling back to getModuleVersion2");
                                iZzf = zzpVarZzg.zzf(ObjectWrapper.wrap(context), str, z);
                                r2 = r2;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                    } catch (RemoteException e5) {
                        e = e5;
                        r0 = r2;
                    }
                }
                return iZzf;
            }
        } catch (Throwable th4) {
            CrashUtils.addDynamiteErrorToDropBox(context, th4);
            throw th4;
        }
    }

    private static boolean zzb(Context context) {
        if (Boolean.TRUE.equals(null) || Boolean.TRUE.equals(zzg)) {
            return true;
        }
        boolean zBooleanValue = false;
        if (zzg == null) {
            ProviderInfo providerInfoResolveContentProvider = context.getPackageManager().resolveContentProvider("com.google.android.gms.chimera", true != PlatformVersion.isAtLeastQ() ? 0 : 268435456);
            if (GoogleApiAvailabilityLight.getInstance().isGooglePlayServicesAvailable(context, 10000000) == 0 && providerInfoResolveContentProvider != null && "com.google.android.gms".equals(providerInfoResolveContentProvider.packageName)) {
                zBooleanValue = true;
            }
            Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
            zzg = boolValueOf;
            zBooleanValue = boolValueOf.booleanValue();
            if (zBooleanValue && providerInfoResolveContentProvider.applicationInfo != null && (providerInfoResolveContentProvider.applicationInfo.flags & 129) == 0) {
                Log.i("DynamiteModule", "Non-system-image GmsCore APK, forcing V1");
                zze = true;
            }
        }
        if (!zBooleanValue) {
            Log.e("DynamiteModule", "Invalid GmsCore APK, remote loading disabled.");
        }
        return zBooleanValue;
    }

    /* JADX WARN: Code duplicated, block: B:102:0x017e  */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x017b: MOVE (r2 I:??[OBJECT, ARRAY]) = (r9 I:??[OBJECT, ARRAY]), block:B:100:0x017b */
    private static int zzc(Context context, String str, boolean z, boolean z2) throws Throwable {
        Cursor cursor;
        MatrixCursor matrixCursor;
        Cursor cursor2 = null;
        byte b = 0;
        byte b2 = 0;
        byte b3 = 0;
        try {
            try {
                boolean z3 = true;
                Uri uriBuild = new Uri.Builder().scheme("content").authority("com.google.android.gms.chimera").path(true != z ? "api" : "api_force_staging").appendPath(str).appendQueryParameter("requestStartUptime", String.valueOf(((Long) zzi.get()).longValue())).build();
                ContentProviderClient contentProviderClientAcquireUnstableContentProviderClient = context.getContentResolver().acquireUnstableContentProviderClient(uriBuild);
                boolean z4 = false;
                if (contentProviderClientAcquireUnstableContentProviderClient == null) {
                    matrixCursor = null;
                } else {
                    try {
                        Cursor cursorQuery = contentProviderClientAcquireUnstableContentProviderClient.query(uriBuild, null, null, null, null);
                        if (cursorQuery == null) {
                            contentProviderClientAcquireUnstableContentProviderClient.release();
                            matrixCursor = null;
                        } else {
                            try {
                                int count = cursorQuery.getCount();
                                int columnCount = cursorQuery.getColumnCount();
                                matrixCursor = new MatrixCursor(cursorQuery.getColumnNames(), count);
                                for (int i = 0; i < count; i++) {
                                    if (!cursorQuery.moveToPosition(i)) {
                                        throw new RemoteException("Cursor read incomplete (ContentProvider dead?)");
                                    }
                                    Object[] objArr = new Object[columnCount];
                                    for (int i2 = 0; i2 < columnCount; i2++) {
                                        int type = cursorQuery.getType(i2);
                                        if (type == 0) {
                                            objArr[i2] = null;
                                        } else if (type == 1) {
                                            objArr[i2] = Long.valueOf(cursorQuery.getLong(i2));
                                        } else if (type == 2) {
                                            objArr[i2] = Double.valueOf(cursorQuery.getDouble(i2));
                                        } else if (type == 3) {
                                            objArr[i2] = cursorQuery.getString(i2);
                                        } else {
                                            if (type != 4) {
                                                throw new RemoteException("Unknown column type");
                                            }
                                            objArr[i2] = cursorQuery.getBlob(i2);
                                        }
                                    }
                                    matrixCursor.addRow(objArr);
                                }
                                cursorQuery.close();
                                contentProviderClientAcquireUnstableContentProviderClient.release();
                            } catch (Throwable th) {
                                try {
                                    cursorQuery.close();
                                    throw th;
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                    throw th;
                                }
                            }
                        }
                    } catch (RemoteException unused) {
                    } catch (Throwable th3) {
                        contentProviderClientAcquireUnstableContentProviderClient.release();
                        throw th3;
                    }
                }
                if (matrixCursor != null) {
                    try {
                        if (matrixCursor.moveToFirst()) {
                            int i3 = matrixCursor.getInt(0);
                            if (i3 > 0) {
                                synchronized (DynamiteModule.class) {
                                    zzd = matrixCursor.getString(2);
                                    int columnIndex = matrixCursor.getColumnIndex("loaderVersion");
                                    if (columnIndex >= 0) {
                                        zzf = matrixCursor.getInt(columnIndex);
                                    }
                                    int columnIndex2 = matrixCursor.getColumnIndex("disableStandaloneDynamiteLoader2");
                                    if (columnIndex2 >= 0) {
                                        if (matrixCursor.getInt(columnIndex2) == 0) {
                                            z3 = false;
                                        }
                                        zze = z3;
                                        z4 = z3;
                                    }
                                }
                                if (zzd(matrixCursor)) {
                                    matrixCursor = null;
                                }
                            }
                            if (z2 && z4) {
                                throw new LoadingException("forcing fallback to container DynamiteLoader impl", b2 == true ? 1 : 0);
                            }
                            if (matrixCursor != null) {
                                matrixCursor.close();
                            }
                            return i3;
                        }
                    } catch (Exception e) {
                        e = e;
                        if (e instanceof LoadingException) {
                            throw e;
                        }
                        String message = e.getMessage();
                        StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 25);
                        sb.append("V2 version check failed: ");
                        sb.append(message);
                        throw new LoadingException(sb.toString(), e, b == true ? 1 : 0);
                    }
                }
                Log.w("DynamiteModule", "Failed to retrieve remote module version.");
                throw new LoadingException("Failed to connect to dynamite module ContentResolver.", b3 == true ? 1 : 0);
            } catch (Exception e2) {
                e = e2;
            } catch (Throwable th4) {
                th = th4;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (Throwable th5) {
            th = th5;
            cursor2 = cursor;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    private static boolean zzd(Cursor cursor) {
        zzn zznVar = (zzn) zzh.get();
        if (zznVar == null || zznVar.zza != null) {
            return false;
        }
        zznVar.zza = cursor;
        return true;
    }

    private static DynamiteModule zze(Context context, String str) {
        String.valueOf(str);
        Log.i("DynamiteModule", "Selected local version of ".concat(String.valueOf(str)));
        return new DynamiteModule(context);
    }

    private static void zzf(ClassLoader classLoader) throws LoadingException {
        zzq zzqVar;
        byte[] bArr = null;
        try {
            IBinder iBinder = (IBinder) classLoader.loadClass("com.google.android.gms.dynamiteloader.DynamiteLoaderV2").getConstructor(new Class[0]).newInstance(new Object[0]);
            if (iBinder == null) {
                zzqVar = null;
            } else {
                IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoaderV2");
                zzqVar = iInterfaceQueryLocalInterface instanceof zzq ? (zzq) iInterfaceQueryLocalInterface : new zzq(iBinder);
            }
            zzm = zzqVar;
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException | NoSuchMethodException | InvocationTargetException e) {
            throw new LoadingException("Failed to instantiate dynamite loader", e, bArr);
        }
    }

    private static zzp zzg(Context context) {
        zzp zzpVar;
        synchronized (DynamiteModule.class) {
            zzp zzpVar2 = zzl;
            if (zzpVar2 != null) {
                return zzpVar2;
            }
            try {
                IBinder iBinder = (IBinder) context.createPackageContext("com.google.android.gms", 3).getClassLoader().loadClass("com.google.android.gms.chimera.container.DynamiteLoaderImpl").newInstance();
                if (iBinder == null) {
                    zzpVar = null;
                } else {
                    IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamite.IDynamiteLoader");
                    zzpVar = iInterfaceQueryLocalInterface instanceof zzp ? (zzp) iInterfaceQueryLocalInterface : new zzp(iBinder);
                }
                if (zzpVar != null) {
                    zzl = zzpVar;
                    return zzpVar;
                }
            } catch (Exception e) {
                String message = e.getMessage();
                StringBuilder sb = new StringBuilder(String.valueOf(message).length() + 45);
                sb.append("Failed to load IDynamiteLoader from GmsCore: ");
                sb.append(message);
                Log.e("DynamiteModule", sb.toString());
            }
            return null;
        }
    }

    public Context getModuleContext() {
        return this.zzk;
    }

    public IBinder instantiate(String str) throws LoadingException {
        try {
            return (IBinder) this.zzk.getClassLoader().loadClass(str).newInstance();
        } catch (ClassNotFoundException | IllegalAccessException | InstantiationException e) {
            String.valueOf(str);
            throw new LoadingException("Failed to instantiate module class: ".concat(String.valueOf(str)), e, null);
        }
    }
}
