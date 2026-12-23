package com.google.android.gms.dtdi.analytics;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.common.util.Hex;
import com.google.android.gms.common.wrappers.Wrappers;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B3\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0002\u001a\u00020\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0014\u0010\u0005\u001a\u00020\u0006X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0016\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u0013"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/ClientInfo;", "", "originatingPackageName", "", "clientPackageVersion", "clientPackageBuildType", "", "dtdiSdkVersionCode", "receivingPackageHash", "<init>", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getOriginatingPackageName", "()Ljava/lang/String;", "getClientPackageVersion", "getClientPackageBuildType", "()I", "getDtdiSdkVersionCode", "getReceivingPackageHash", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class ClientInfo {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String zza;
    private final String zzb;
    private final int zzc;
    private final String zzd;
    private final String zze;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J\u001a\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J$\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u00052\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J \u0010\u0011\u001a\u0004\u0018\u00010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0013\u001a\u00020\u0005¨\u0006\u001c"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/ClientInfo$Companion;", "", "<init>", "()V", "TAG", "", "METADATA_CROSS_DEVICE_SDK_VERSION", "MAX_PUBLIC_VERSION_LENGTH", "", "MAX_SDK_VERSION_LENGTH", "NUM_ALT_PACKAGE_HASH_BYTES", "fromPackageName", "Lcom/google/android/gms/dtdi/analytics/ClientInfo;", "context", "Landroid/content/Context;", "packageName", "onBehalfOf", "fromAltPackageName", "originatingPackage", "altPackage", "toSha256StringFirstByte", "input", "getPackageInfo", "Landroid/content/pm/PackageInfo;", "buildType", "Lcom/google/ambient/dtdi/logs/proto/ClientLogEnums$BuildType;", "getBuildType", "(Landroid/content/pm/PackageInfo;)Lcom/google/ambient/dtdi/logs/proto/ClientLogEnums$BuildType;", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        private Companion() {
            throw null;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
        }

        private static final PackageInfo zza(Context context, String str) {
            try {
                return Wrappers.packageManager(context).getPackageInfo(str, 128);
            } catch (PackageManager.NameNotFoundException unused) {
                StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 40);
                sb.append("unable to get client info for package \"");
                sb.append(str);
                sb.append("\"");
                Log.d("ClientInfo", sb.toString());
                return null;
            }
        }

        private static final String zzb(String str) {
            MessageDigest messageDigest;
            byte[] bArrDigest = null;
            try {
                messageDigest = MessageDigest.getInstance("SHA-256");
            } catch (NoSuchAlgorithmException unused) {
                Log.w("ClientInfo", "Hashing algorithm cannot be found");
                messageDigest = null;
            }
            if (messageDigest != null) {
                byte[] bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                bArrDigest = messageDigest.digest(bytes);
            }
            String strBytesToStringLowercase = Hex.bytesToStringLowercase(bArrDigest);
            Intrinsics.checkNotNullExpressionValue(strBytesToStringLowercase, "bytesToStringLowercase(...)");
            String strSubstring = strBytesToStringLowercase.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }

        private static final int zzc(PackageInfo packageInfo) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            return (applicationInfo == null || (applicationInfo.flags & 2) != 2) ? 3 : 2;
        }

        public final ClientInfo fromAltPackageName(Context context, String originatingPackage, String altPackage) {
            String strTake;
            String string;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(originatingPackage, "originatingPackage");
            Intrinsics.checkNotNullParameter(altPackage, "altPackage");
            if (Intrinsics.areEqual(originatingPackage, altPackage)) {
                StringBuilder sb = new StringBuilder(String.valueOf(originatingPackage).length() + 64);
                sb.append("Alt package name and originating package name can't be equal: \"");
                sb.append(originatingPackage);
                sb.append("\"");
                Log.w("ClientInfo", sb.toString());
                return null;
            }
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            PackageInfo packageInfoZza = zza(applicationContext, altPackage);
            if (packageInfoZza == null) {
                return null;
            }
            ApplicationInfo applicationInfo = packageInfoZza.applicationInfo;
            Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
            int iZzc = zzc(packageInfoZza) - 1;
            if (bundle == null || (string = bundle.getString("com.google.ambient.crossdevice.SDK_VERSION_NAME")) == null || (strTake = StringsKt.take(string, 14)) == null) {
                strTake = "";
            }
            return new ClientInfo(originatingPackage, "", iZzc, strTake, zzb(altPackage));
        }

        public final ClientInfo fromPackageName(Context context, String packageName) {
            Intrinsics.checkNotNullParameter(context, "context");
            return fromPackageName(context, packageName, null);
        }

        public final ClientInfo fromPackageName(Context context, String packageName, String onBehalfOf) {
            String string;
            String strTake;
            String strTake2;
            Intrinsics.checkNotNullParameter(context, "context");
            if (packageName != null) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                PackageInfo packageInfoZza = zza(applicationContext, packageName);
                if (packageInfoZza != null) {
                    ApplicationInfo applicationInfo = packageInfoZza.applicationInfo;
                    Bundle bundle = applicationInfo != null ? applicationInfo.metaData : null;
                    if (onBehalfOf != null) {
                        StringBuilder sb = new StringBuilder(packageName.length() + 1 + onBehalfOf.length());
                        sb.append(packageName);
                        sb.append("#");
                        sb.append(onBehalfOf);
                        packageName = sb.toString();
                    }
                    String str = packageName;
                    String str2 = packageInfoZza.versionName;
                    return new ClientInfo(str, (str2 == null || (strTake2 = StringsKt.take(str2, 20)) == null) ? "" : strTake2, zzc(packageInfoZza) - 1, (bundle == null || (string = bundle.getString("com.google.ambient.crossdevice.SDK_VERSION_NAME")) == null || (strTake = StringsKt.take(string, 14)) == null) ? "" : strTake, null);
                }
            }
            return null;
        }
    }

    public ClientInfo(String originatingPackageName, String clientPackageVersion, int i, String dtdiSdkVersionCode, String str) {
        Intrinsics.checkNotNullParameter(originatingPackageName, "originatingPackageName");
        Intrinsics.checkNotNullParameter(clientPackageVersion, "clientPackageVersion");
        Intrinsics.checkNotNullParameter(dtdiSdkVersionCode, "dtdiSdkVersionCode");
        this.zza = originatingPackageName;
        this.zzb = clientPackageVersion;
        this.zzc = i;
        this.zzd = dtdiSdkVersionCode;
        this.zze = str;
    }

    /* JADX INFO: renamed from: getClientPackageBuildType, reason: from getter */
    public final int getZzc() {
        return this.zzc;
    }

    /* JADX INFO: renamed from: getClientPackageVersion, reason: from getter */
    public final String getZzb() {
        return this.zzb;
    }

    /* JADX INFO: renamed from: getDtdiSdkVersionCode, reason: from getter */
    public final String getZzd() {
        return this.zzd;
    }

    /* JADX INFO: renamed from: getOriginatingPackageName, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    /* JADX INFO: renamed from: getReceivingPackageHash, reason: from getter */
    public final String getZze() {
        return this.zze;
    }
}
