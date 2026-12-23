package com.google.android.gms.internal.dtdi;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
final class zzg implements zzkl {
    static final zzkl zza = new zzg();

    private zzg() {
    }

    @Override // com.google.android.gms.internal.dtdi.zzkl
    public final boolean zza(int i) {
        zzh zzhVar;
        switch (i) {
            case 0:
                zzhVar = zzh.ERROR_CODE_UNKNOWN;
                break;
            case 1:
                zzhVar = zzh.ERROR_CODE_MEDIA_TRANSFER_NO_ROUTE;
                break;
            case 2:
                zzhVar = zzh.ERROR_CODE_MEDIA_TRANSFER_NULL_MEDIA_ROUTER;
                break;
            case 3:
                zzhVar = zzh.ERROR_CODE_MEDIA_TRANSFER_NO_ELIGIBLE_MEDIA_CONTROLLER;
                break;
            case 4:
                zzhVar = zzh.ERROR_CODE_WAKEUP_FEATURE_UNAVAILABLE;
                break;
            case 5:
                zzhVar = zzh.ERROR_CODE_WAKEUP_BAD_SIGNATURE;
                break;
            case 6:
                zzhVar = zzh.ERROR_CODE_WAKEUP_NO_MATCH;
                break;
            case 7:
                zzhVar = zzh.ERROR_CODE_WAKEUP_AMBIGUOUS_MATCH;
                break;
            case 8:
                zzhVar = zzh.ERROR_CODE_WAKEUP_NEEDS_CONFIRMATION;
                break;
            case 9:
                zzhVar = zzh.ERROR_CODE_WAKEUP_UNRECOGNIZED;
                break;
            case 10:
                zzhVar = zzh.ERROR_CODE_SESSIONS_INTERNAL_ERROR;
                break;
            case 11:
                zzhVar = zzh.ERROR_CODE_SESSIONS_INVALID_SESSION;
                break;
            case 12:
                zzhVar = zzh.ERROR_CODE_SESSIONS_OPERATION_NOT_ALLOWED;
                break;
            case 13:
                zzhVar = zzh.ERROR_CODE_SESSIONS_INVALID_PARTICIPANT;
                break;
            case 14:
                zzhVar = zzh.ERROR_CODE_SESSIONS_INTERNAL_CONNECTION_CLOSED;
                break;
            case 15:
                zzhVar = zzh.ERROR_CODE_SESSIONS_CONNECTION_FAILURE;
                break;
            case 16:
                zzhVar = zzh.ERROR_CODE_SESSIONS_UNEXPECTED_STATE;
                break;
            case 17:
                zzhVar = zzh.ERROR_CODE_SESSIONS_ACTION_CANCELLED;
                break;
            case 18:
                zzhVar = zzh.ERROR_CODE_SESSIONS_NO_DEVICES_SELECTED;
                break;
            case 19:
                zzhVar = zzh.ERROR_CODE_SESSIONS_HANDLE_INVALIDATED;
                break;
            case 20:
                zzhVar = zzh.ERROR_CODE_SESSIONS_INVALID_START_COMPONENT_REQUEST;
                break;
            case 21:
                zzhVar = zzh.ERROR_CODE_SESSIONS_NOT_INITIALIZED;
                break;
            case 22:
                zzhVar = zzh.ERROR_CODE_SESSIONS_INVALID_CHANNEL_NAME;
                break;
            case 23:
                zzhVar = zzh.ERROR_CODE_SESSIONS_DEVICE_DISCOVERY_NOT_FINISHED;
                break;
            case 24:
                zzhVar = zzh.ERROR_CODE_MEDIA_TRANSFER_UNAVAILABLE_PACKAGE_NAME;
                break;
            case 25:
                zzhVar = zzh.ERROR_CODE_WAKEUP_NO_MATCH_ALT;
                break;
            case 26:
                zzhVar = zzh.ERROR_CODE_WAKEUP_BAD_SIGNATURE_ALT;
                break;
            case 27:
                zzhVar = zzh.ERROR_CODE_WAKEUP_AMBIGUOUS_MATCH_ALT;
                break;
            case 28:
                zzhVar = zzh.ERROR_CODE_WAKEUP_SETTING_DISABLED;
                break;
            case 29:
                zzhVar = zzh.ERROR_CODE_DISCOVERY_SETTING_DISABLED;
                break;
            case 30:
                zzhVar = zzh.ERROR_CODE_RADIO_ERROR;
                break;
            case 31:
                zzhVar = zzh.ERROR_CODE_CALL_CAST_SETTING_DISABLED;
                break;
            case 32:
                zzhVar = zzh.ERROR_CODE_MEDIA_TRANSFER_NO_SELECTED_ROUTES;
                break;
            case 33:
                zzhVar = zzh.ERROR_CODE_MEDIA_TRANSFER_NO_MATCHING_DEVICE;
                break;
            case 34:
                zzhVar = zzh.ERROR_CODE_MEDIA_TRANSFER_NO_CAST_ID;
                break;
            case 35:
                zzhVar = zzh.ERROR_CODE_WAKEUP_REQUEST_TIMEOUT;
                break;
            case 36:
                zzhVar = zzh.ERROR_CODE_APP_CAPABILITIES_NEGOTIATION_FAILED;
                break;
            default:
                zzhVar = null;
                break;
        }
        return zzhVar != null;
    }
}
