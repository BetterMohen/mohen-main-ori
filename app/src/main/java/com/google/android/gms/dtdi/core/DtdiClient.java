package com.google.android.gms.dtdi.core;

import android.content.ComponentName;
import android.content.Intent;
import android.content.IntentSender;
import android.os.IBinder;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.HasApiKey;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.dtdi.analytics.CorrelationData;
import com.google.android.gms.tasks.Task;
import com.itextpdf.text.xml.xmp.DublinCoreProperties;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m95d1 = {"\u0000à\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u0000 Y2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001YJ@\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0010H&J6\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u000eH&J&\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018H&J&\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u001a\u001a\u00020\u001bH&J(\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH&J\u0016\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0015\u001a\u00020\u0016H&JD\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010*\u001a\u00020\u00102\u0006\u0010+\u001a\u00020,H'b\u0016\b-\u0012\u0012\b.\u0012\u000e\b\fJ\u0004\b\b(/J\u0004\b\b(0JN\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010*\u001a\u00020\u00102\b\u00101\u001a\u0004\u0018\u0001022\u0006\u0010+\u001a\u00020,H'b\u0016\b-\u0012\u0012\b.\u0012\u000e\b\fJ\u0004\b\b(/J\u0004\b\b(0J\u000e\u00103\u001a\b\u0012\u0004\u0012\u00020\u00120\u0004H&J\u0018\u00104\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\b\u00105\u001a\u0004\u0018\u000106H&J6\u00109\u001a\b\u0012\u0004\u0012\u00020\u00140\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010:\u001a\u00020\u001bH'b\u0016\b-\u0012\u0012\b.\u0012\u000e\b\fJ\u0004\b\b(;J\u0004\b\b(0J>\u00109\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010<\u001a\u00020=H'b\u0016\b-\u0012\u0012\b.\u0012\u000e\b\fJ\u0004\b\b(;J\u0004\b\b(0J\u000e\u0010>\u001a\b\u0012\u0004\u0012\u00020?0\u0004H&J:\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\u0006\u0010+\u001a\u00020A2\u0006\u0010*\u001a\u00020\u00102\n\b\u0002\u0010B\u001a\u0004\u0018\u00010CH&J\"\u0010D\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010+\u001a\u00020A2\n\b\u0002\u0010B\u001a\u0004\u0018\u00010CH&J&\u0010N\u001a\b\u0012\u0004\u0012\u00020\u00120\u00042\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010O\u001a\u00020P2\u0006\u0010+\u001a\u00020QH&ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006ZÀ\u0006\u0001"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DtdiClient;", "Lcom/google/android/gms/common/api/HasApiKey;", "Lcom/google/android/gms/common/api/Api$ApiOptions$NoOptions;", "createDevicePickerIntent", "Lcom/google/android/gms/tasks/Task;", "Landroid/content/IntentSender;", "deviceFilters", "", "Lcom/google/android/gms/dtdi/core/DeviceFilter;", "allowMultipleDeviceSelection", "", "wakeupRequest", "Lcom/google/android/gms/dtdi/core/WakeUpRequest;", "parentCorrelationData", "Lcom/google/android/gms/dtdi/analytics/CorrelationData;", "devicePickerTheme", "", "sendPayload", "Ljava/lang/Void;", "channelInfo", "Lcom/google/android/gms/dtdi/core/ChannelInfo;", "token", "Landroid/os/IBinder;", "bytes", "", "registerPayloadReceiver", "onPayloadReceivedCallback", "Lcom/google/android/gms/dtdi/core/OnPayloadReceivedCallback;", "closeConnection", "closeReason", "", "closeDevice", "getPackageConfiguration", "Lcom/google/android/gms/dtdi/core/PackageConfiguration;", "request", "Lcom/google/android/gms/dtdi/core/PackageConfigurationRequest;", "Lcom/google/android/gms/common/internal/Hide;", "setMediaTransferEnabled", "enabled", DublinCoreProperties.SOURCE, "getMediaTransferEnabled", "startOrUpdateDiscovery", "feature", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Lcom/google/android/gms/dtdi/core/OnScanResultListener;", "Landroidx/annotation/RequiresPermission;", "anyOf", "android.permission.BLUETOOTH_SCAN", "android.permission.ACCESS_FINE_LOCATION", "alternateEndpoints", "Lcom/google/android/gms/dtdi/core/AlternateEndpoints;", "stopDiscovery", "setRoutingInfo", "target", "Landroid/content/ComponentName;", "mediaId", "Lcom/google/android/gms/common/internal/ShowFirstParty;", "connect", "callback", "android.permission.BLUETOOTH_CONNECT", "wakeupCompletedListener", "Lcom/google/android/gms/dtdi/core/OnWakeupCompletedListener;", "getApiAvailability", "Lcom/google/android/gms/dtdi/core/ApiAvailability;", "startScanningForDeviceAvailability", "Lcom/google/android/gms/dtdi/core/DeviceAvailabilityListener;", "parentAnalyticsInfo", "Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "stopScanningForDeviceAvailability", "setAccountInfos", "accountInfos", "Lcom/google/android/gms/dtdi/core/AccountInfoBuilder;", "getMatchingAccountInfo", "Lcom/google/common/base/Optional;", "Lcom/google/android/gms/dtdi/core/AccountInfo;", "targetDevice", "accountInfo", "android.permission.BLUETOOTH_ADVERTISE", "requireConnectionCapabilitiesChangeOrDisconnect", "requiredConnectionCapabilities", "Lcom/google/android/gms/dtdi/core/ConnectionCapabilities;", "Lcom/google/android/gms/dtdi/core/OnConnectionCapabilitiesChangedListener;", "onConnectionCapabilitiesChangedListener", "onConnectionCapabilitiesZeroPartyChangedListener", "Lcom/google/android/gms/dtdi/core/OnConnectionCapabilitiesZeroPartyChangedListener;", "checkMediaDeduplicationIdMatched", "castId", "remoteDevice", "Lcom/google/android/gms/dtdi/core/RemoteDevice;", "Companion", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
public interface DtdiClient extends HasApiKey<Api.ApiOptions.NoOptions> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.zza;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
    @Metadata(m95d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001J(\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0016\b\u0001\u0010\u0012\u001a\u00020\u0013:\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\u0004\u0010\u00012\u0006\u0010\u0016\u001a\u00020\t¨\u0006\u0017"}, m96d2 = {"Lcom/google/android/gms/dtdi/core/DtdiClient$Companion;", "", "<init>", "()V", "SAFE_RESULT_DEVICES_KEY", "", "RESULT_DEVICES_KEY", "RESULT_UNAPPROVED_DEVICE_COUNT_KEY", "createResultData", "Landroid/content/Intent;", "devices", "", "Lcom/google/android/gms/dtdi/core/SelectedDevice;", "analyticsInfo", "Lcom/google/android/gms/dtdi/core/AnalyticsInfo;", "Lcom/google/android/gms/common/internal/Hide;", "getDevicesResultFromActivityResult", "Lcom/google/android/gms/dtdi/core/GetDevicesResult;", "resultCode", "", "Landroidx/annotation/IntRange;", "from", "resultData", "java.com.google.android.gmscore.integ.client.dtdi_dtdi"}, m97k = 1, m98mv = {2, 4, 0}, m100xi = 48)
    public static final class Companion {
        static final /* synthetic */ Companion zza = new Companion();

        private Companion() {
        }

        public final GetDevicesResult getDevicesResultFromActivityResult(int resultCode, Intent resultData) {
            Intrinsics.checkNotNullParameter(resultData, "resultData");
            if (resultCode != -1) {
                return null;
            }
            return resultData.hasExtra("com.google.android.gms.dtdi.discovery.SAFE_DEVICES") ? GetDevicesResultSerializer.deserialize(resultData, "com.google.android.gms.dtdi.discovery.SAFE_DEVICES") : (GetDevicesResult) resultData.getParcelableExtra("com.google.android.gms.dtdi.discovery.DEVICES");
        }
    }

    Task<Void> closeConnection(ChannelInfo channelInfo, IBinder token, String closeReason);

    Task<Void> closeDevice(IBinder token);

    Task<ChannelInfo> connect(IBinder token, OnPayloadReceivedCallback callback);

    Task<Void> connect(IBinder token, WakeUpRequest wakeupRequest, OnWakeupCompletedListener wakeupCompletedListener);

    Task<IntentSender> createDevicePickerIntent(List<DeviceFilter> deviceFilters, boolean allowMultipleDeviceSelection, WakeUpRequest wakeupRequest, CorrelationData parentCorrelationData);

    Task<IntentSender> createDevicePickerIntent(List<DeviceFilter> deviceFilters, boolean allowMultipleDeviceSelection, WakeUpRequest wakeupRequest, CorrelationData parentCorrelationData, int devicePickerTheme);

    Task<ApiAvailability> getApiAvailability();

    Task<Void> registerPayloadReceiver(ChannelInfo channelInfo, IBinder token, OnPayloadReceivedCallback onPayloadReceivedCallback);

    Task<Void> requireConnectionCapabilitiesChangeOrDisconnect(IBinder token, ConnectionCapabilities requiredConnectionCapabilities, OnConnectionCapabilitiesChangedListener listener);

    Task<Void> sendPayload(ChannelInfo channelInfo, IBinder token, byte[] bytes);

    Task<Void> setRoutingInfo(ComponentName target);

    Task<Void> startOrUpdateDiscovery(List<DeviceFilter> deviceFilters, int feature, AlternateEndpoints alternateEndpoints, OnScanResultListener listener);

    Task<Void> startOrUpdateDiscovery(List<DeviceFilter> deviceFilters, int feature, OnScanResultListener listener);

    Task<Void> startScanningForDeviceAvailability(List<DeviceFilter> deviceFilters, DeviceAvailabilityListener listener, int feature, AnalyticsInfo parentAnalyticsInfo);

    Task<Void> stopDiscovery();

    Task<Void> stopScanningForDeviceAvailability(DeviceAvailabilityListener listener, AnalyticsInfo parentAnalyticsInfo);

    Task zza(zzo zzoVar);
}
