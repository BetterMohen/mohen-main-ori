package com.google.android.gms.dtdi;

import com.google.android.gms.common.api.CommonStatusCodes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001J\u000e\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0005R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m96d2 = {"Lcom/google/android/gms/dtdi/DtdiStatusCodes;", "", "<init>", "()V", "SUCCESS", "", "INTERNAL_ERROR", "DEVELOPER_ERROR", "ERROR", "TIMEOUT", "CANCELED", "DEAD_CLIENT", "API_CALL_THROTTLED", "OUT_OF_ORDER_API_CALL", "getStatusCodeString", "", "statusCode", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public final class DtdiStatusCodes {
    public static final int API_CALL_THROTTLED = 54000;
    public static final int CANCELED = 16;
    public static final int DEAD_CLIENT = 18;
    public static final int DEVELOPER_ERROR = 10;
    public static final int ERROR = 13;
    public static final DtdiStatusCodes INSTANCE = new DtdiStatusCodes();
    public static final int INTERNAL_ERROR = 8;
    public static final int OUT_OF_ORDER_API_CALL = 54001;
    public static final int SUCCESS = 0;
    public static final int TIMEOUT = 15;

    private DtdiStatusCodes() {
    }

    public final String getStatusCodeString(int statusCode) {
        switch (statusCode) {
            case API_CALL_THROTTLED /* 54000 */:
                return "API_CALL_THROTTLED";
            case OUT_OF_ORDER_API_CALL /* 54001 */:
                return "OUT_OF_ORDER_API_CALL";
            default:
                String statusCodeString = CommonStatusCodes.getStatusCodeString(statusCode);
                Intrinsics.checkNotNullExpressionValue(statusCodeString, "getStatusCodeString(...)");
                return statusCodeString;
        }
    }
}
