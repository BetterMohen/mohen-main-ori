package com.google.android.gms.dtdi.analytics;

import com.tianshaokai.mathkeyboard.manager.LatexConstant;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\n\u0010\f\u001a\u00020\u0005H\u0096\u0080\u0004J\u0014\u0010\r\u001a\u00020\u00032\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0082\u0004J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\nJ$\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\n\u0010\u0013\u001a\u00020\u0014HÖ\u0081\u0004R\u0014\u0010\u0002\u001a\u00020\u0003X\u0086\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\bR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, m96d2 = {"Lcom/google/android/gms/dtdi/analytics/LoggingConfiguration;", "", "isLoggingAllowed", "", "cookieBucketId", "", "<init>", "(ZLjava/lang/Integer;)V", "()Z", "getCookieBucketId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "hashCode", "equals", "other", "component1", "component2", "copy", "(ZLjava/lang/Integer;)Lcom/google/android/gms/dtdi/analytics/LoggingConfiguration;", "toString", "", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final /* data */ class LoggingConfiguration {

    /* JADX INFO: renamed from: zza, reason: from toString */
    private final boolean isLoggingAllowed;

    /* JADX INFO: renamed from: zzb, reason: from toString */
    private final Integer cookieBucketId;

    public LoggingConfiguration(boolean z, Integer num) {
        this.isLoggingAllowed = z;
        this.cookieBucketId = num;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getIsLoggingAllowed() {
        return this.isLoggingAllowed;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCookieBucketId() {
        return this.cookieBucketId;
    }

    public final LoggingConfiguration copy(boolean isLoggingAllowed, Integer cookieBucketId) {
        return new LoggingConfiguration(isLoggingAllowed, cookieBucketId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LoggingConfiguration)) {
            return false;
        }
        LoggingConfiguration loggingConfiguration = (LoggingConfiguration) other;
        return this.isLoggingAllowed == loggingConfiguration.isLoggingAllowed && Intrinsics.areEqual(this.cookieBucketId, loggingConfiguration.cookieBucketId);
    }

    public final Integer getCookieBucketId() {
        return this.cookieBucketId;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(this.isLoggingAllowed), this.cookieBucketId);
    }

    public final boolean isLoggingAllowed() {
        return this.isLoggingAllowed;
    }

    public String toString() {
        boolean z = this.isLoggingAllowed;
        int length = String.valueOf(z).length();
        Integer num = this.cookieBucketId;
        StringBuilder sb = new StringBuilder(length + 55 + String.valueOf(num).length() + 1);
        sb.append("LoggingConfiguration(isLoggingAllowed=");
        sb.append(z);
        sb.append(", cookieBucketId=");
        sb.append(num);
        sb.append(LatexConstant.Parenthesis_Right);
        return sb.toString();
    }
}
