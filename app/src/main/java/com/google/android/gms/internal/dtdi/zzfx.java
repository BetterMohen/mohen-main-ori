package com.google.android.gms.internal.dtdi;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.os.IBinder;
import android.os.RemoteException;
import android.util.Log;
import androidx.core.content.ContextCompat;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.ListenerHolders;
import com.google.android.gms.common.api.internal.RegistrationMethods;
import com.google.android.gms.common.api.internal.RemoteCall;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.api.internal.TaskUtil;
import com.google.android.gms.dtdi.analytics.CorrelationData;
import com.google.android.gms.dtdi.core.AlternateEndpoints;
import com.google.android.gms.dtdi.core.AnalyticsInfo;
import com.google.android.gms.dtdi.core.ApiAvailability;
import com.google.android.gms.dtdi.core.ChannelInfo;
import com.google.android.gms.dtdi.core.ConnectionCapabilities;
import com.google.android.gms.dtdi.core.DeviceAvailabilityListener;
import com.google.android.gms.dtdi.core.DeviceFilter;
import com.google.android.gms.dtdi.core.DtdiClient;
import com.google.android.gms.dtdi.core.OnConnectionCapabilitiesChangedListener;
import com.google.android.gms.dtdi.core.OnPayloadReceivedCallback;
import com.google.android.gms.dtdi.core.OnScanResultListener;
import com.google.android.gms.dtdi.core.OnWakeupCompletedListener;
import com.google.android.gms.dtdi.core.WakeUpRequest;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: com.google.android.gms:play-services-dtdi@@16.0.0-beta03 */
/* JADX INFO: loaded from: classes.dex */
public final class zzfx extends GoogleApi implements DtdiClient {
    public static final /* synthetic */ int zza = 0;
    private static final Api.ClientKey zze;
    private static final zzec zzf;
    private static final Api zzg;
    private final AtomicBoolean zzb;
    private final Lazy zzc;
    private final Lazy zzd;

    static {
        Api.ClientKey clientKey = new Api.ClientKey();
        zze = clientKey;
        zzec zzecVar = new zzec();
        zzf = zzecVar;
        zzg = new Api("Dtdi.API", zzecVar, clientKey);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfx(Activity activity) {
        super(activity, (Api<Api.ApiOptions.NoOptions>) zzg, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.zzb = new AtomicBoolean(false);
        this.zzc = LazyKt.lazy(zzeo.zza);
        this.zzd = LazyKt.lazy(zzeq.zza);
    }

    public static final /* synthetic */ void zzb(zzfx zzfxVar, Status status, Object obj, TaskCompletionSource taskCompletionSource, String str) {
        if (TaskUtil.trySetResultOrApiException(status, obj, taskCompletionSource)) {
            return;
        }
        StringBuilder sb = new StringBuilder(str.length() + 38 + String.valueOf(status).length() + 25);
        sb.append("Failed to set result for ");
        sb.append(str);
        sb.append(" with status=");
        sb.append(status);
        sb.append(". Task already completed.");
        Log.e("Dtdi.DtdiClientImpl", sb.toString());
    }

    static /* synthetic */ void zzc(ComponentName componentName, zzfx zzfxVar, Exception it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (componentName == null || !zzfxVar.zzb.compareAndSet(true, false)) {
            return;
        }
        try {
            zzfxVar.getApplicationContext().unregisterReceiver(zzfxVar.zzd());
        } catch (IllegalArgumentException unused) {
        }
    }

    private final com.google.android.gms.dtdi.core.zzr zzd() {
        return (com.google.android.gms.dtdi.core.zzr) this.zzc.getValue();
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> closeConnection(final ChannelInfo channelInfo, final IBinder token, final String str) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(token, "token");
        Task<Void> taskDoWrite = doWrite(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzev
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzez statusCallback = new zzez(this, (TaskCompletionSource) obj2);
                ChannelInfo channelInfo2 = channelInfo;
                Intrinsics.checkNotNullParameter(channelInfo2, "channelInfo");
                IBinder token2 = token;
                Intrinsics.checkNotNullParameter(token2, "token");
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzdq zzdqVar = new zzdq();
                zzdqVar.zzc(channelInfo2.getChannelName());
                zzdqVar.zze(channelInfo2);
                zzdqVar.zza(new com.google.android.gms.dtdi.core.zzu(token2));
                zzdqVar.zzb(statusCallback);
                zzdqVar.zzd(str);
                zzglVar.zzf(zzdqVar.zzf());
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28304).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> closeDevice(final IBinder token) {
        Intrinsics.checkNotNullParameter(token, "token");
        Task<Void> taskDoWrite = doWrite(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzew
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzfa statusCallback = new zzfa(this, (TaskCompletionSource) obj2);
                IBinder token2 = token;
                Intrinsics.checkNotNullParameter(token2, "token");
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzdt zzdtVar = new zzdt();
                zzdtVar.zza(new com.google.android.gms.dtdi.core.zzu(token2));
                zzdtVar.zzb(statusCallback);
                zzglVar.zzh(zzdtVar.zzc());
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28307).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<ChannelInfo> connect(final IBinder token, final OnPayloadReceivedCallback callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Task<ChannelInfo> taskDoWrite = doWrite(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzei
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzfb onPayloadReceivedCallback = new zzfb(callback);
                zzfc onChannelInfoStatusCallback = new zzfc(this, (TaskCompletionSource) obj2);
                IBinder token2 = token;
                Intrinsics.checkNotNullParameter(token2, "token");
                Intrinsics.checkNotNullParameter(onPayloadReceivedCallback, "onPayloadReceivedCallback");
                Intrinsics.checkNotNullParameter(onChannelInfoStatusCallback, "onChannelInfoStatusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzdw zzdwVar = new zzdw();
                zzdwVar.zza(new com.google.android.gms.dtdi.core.zzu(token2));
                zzdwVar.zzb(onPayloadReceivedCallback);
                zzdwVar.zzc(onChannelInfoStatusCallback);
                zzglVar.zzk(zzdwVar.zzg());
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzc).setMethodKey(28317).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<IntentSender> createDevicePickerIntent(List<DeviceFilter> deviceFilters, boolean z, WakeUpRequest wakeupRequest, CorrelationData correlationData) {
        Intrinsics.checkNotNullParameter(deviceFilters, "deviceFilters");
        Intrinsics.checkNotNullParameter(wakeupRequest, "wakeupRequest");
        Intrinsics.checkNotNullParameter(deviceFilters, "deviceFilters");
        Intrinsics.checkNotNullParameter(wakeupRequest, "wakeupRequest");
        Task<IntentSender> taskDoWrite = doWrite(TaskApiCall.builder().run(new zzer(deviceFilters, z, wakeupRequest, correlationData, 0, this)).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28301).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<ApiAvailability> getApiAvailability() {
        Task<ApiAvailability> taskDoRead = doRead(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzek
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzfg callback = new zzfg(this.zza, (TaskCompletionSource) obj2);
                Intrinsics.checkNotNullParameter(callback, "callback");
                ((zzgl) ((zzfy) obj).getService()).zzl(new zzfz(callback.asBinder()));
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28310).build());
        Intrinsics.checkNotNullExpressionValue(taskDoRead, "doRead(...)");
        return taskDoRead;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> registerPayloadReceiver(final ChannelInfo channelInfo, final IBinder token, OnPayloadReceivedCallback onPayloadReceivedCallback) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(onPayloadReceivedCallback, "onPayloadReceivedCallback");
        final ListenerHolder listenerHolderRegisterListener = registerListener(onPayloadReceivedCallback, "payloadReceiverListener");
        Task<Void> taskDoRegisterEventListener = doRegisterEventListener(RegistrationMethods.builder().register(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzet
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                ListenerHolder listenerHolder = listenerHolderRegisterListener;
                zzfx zzfxVar = this;
                zzfl onPayloadReceivedCallback2 = new zzfl(listenerHolder, zzfxVar);
                zzfi statusCallback = new zzfi(zzfxVar, (TaskCompletionSource) obj2);
                ChannelInfo channelInfo2 = channelInfo;
                Intrinsics.checkNotNullParameter(channelInfo2, "channelInfo");
                IBinder token2 = token;
                Intrinsics.checkNotNullParameter(token2, "token");
                Intrinsics.checkNotNullParameter(onPayloadReceivedCallback2, "onPayloadReceivedCallback");
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzhi zzhiVar = new zzhi();
                zzhiVar.zzd(channelInfo2.getChannelName());
                zzhiVar.zze(channelInfo2);
                zzhiVar.zza(new com.google.android.gms.dtdi.core.zzu(token2));
                zzhiVar.zzb(onPayloadReceivedCallback2);
                zzhiVar.zzc(statusCallback);
                zzglVar.zze(zzhiVar.zzf());
            }
        }).unregister(zzeu.zza).withHolder(listenerHolderRegisterListener).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28303).build());
        Intrinsics.checkNotNullExpressionValue(taskDoRegisterEventListener, "doRegisterEventListener(...)");
        return taskDoRegisterEventListener;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> requireConnectionCapabilitiesChangeOrDisconnect(final IBinder token, final ConnectionCapabilities requiredConnectionCapabilities, final OnConnectionCapabilitiesChangedListener listener) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(requiredConnectionCapabilities, "requiredConnectionCapabilities");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task<Void> taskDoWrite = doWrite(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzep
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzfm listener2 = new zzfm(listener);
                zzfn statusCallback = new zzfn(this, (TaskCompletionSource) obj2);
                IBinder token2 = token;
                Intrinsics.checkNotNullParameter(token2, "token");
                ConnectionCapabilities connectionCapabilities = requiredConnectionCapabilities;
                Intrinsics.checkNotNullParameter(connectionCapabilities, "connectionCapabilities");
                Intrinsics.checkNotNullParameter(listener2, "listener");
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzhl zzhlVar = new zzhl();
                zzhlVar.zza(new com.google.android.gms.dtdi.core.zzu(token2));
                zzhlVar.zzb(connectionCapabilities);
                zzhlVar.zzc(listener2);
                zzhlVar.zzd(statusCallback);
                zzglVar.zzo(zzhlVar.zze());
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28328).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> sendPayload(final ChannelInfo channelInfo, final IBinder token, final byte[] bytes) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        Task<Void> taskDoWrite = doWrite(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzes
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzfo statusCallback = new zzfo(this, (TaskCompletionSource) obj2);
                ChannelInfo channelInfo2 = channelInfo;
                Intrinsics.checkNotNullParameter(channelInfo2, "channelInfo");
                IBinder token2 = token;
                Intrinsics.checkNotNullParameter(token2, "token");
                byte[] bytes2 = bytes;
                Intrinsics.checkNotNullParameter(bytes2, "bytes");
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzho zzhoVar = new zzho();
                zzhoVar.zzd(channelInfo2.getChannelName());
                zzhoVar.zze(channelInfo2);
                zzhoVar.zza(new com.google.android.gms.dtdi.core.zzu(token2));
                zzhoVar.zzb(bytes2);
                zzhoVar.zzc(statusCallback);
                zzglVar.zzd(zzhoVar.zzf());
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28302).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> setRoutingInfo(final ComponentName componentName) {
        try {
            if (componentName == null || !this.zzb.compareAndSet(false, true)) {
                if (componentName == null && this.zzb.compareAndSet(true, false)) {
                    getApplicationContext().unregisterReceiver(zzd());
                }
                final String str = null;
                Task<Void> taskAddOnFailureListener = doWrite(TaskApiCall.builder().run(new RemoteCall(componentName, str, this) { // from class: com.google.android.gms.internal.dtdi.zzeg
                    private final /* synthetic */ ComponentName zza;
                    private final /* synthetic */ zzfx zzb;

                    {
                        this.zzb = this;
                    }

                    @Override // com.google.android.gms.common.api.internal.RemoteCall
                    public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                        zzfp statusCallback = new zzfp(this.zzb, (TaskCompletionSource) obj2);
                        Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                        zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                        zzhr zzhrVar = new zzhr();
                        zzhrVar.zza(this.zza);
                        zzhrVar.zzc(null);
                        zzhrVar.zzb(statusCallback);
                        zzglVar.zzp(zzhrVar.zzd());
                    }
                }).setFeatures(com.google.android.gms.dtdi.zza.zzc).setMethodKey(28327).build()).addOnFailureListener(new OnFailureListener() { // from class: com.google.android.gms.internal.dtdi.zzeh
                    @Override // com.google.android.gms.tasks.OnFailureListener
                    public final /* synthetic */ void onFailure(Exception exc) {
                        zzfx.zzc(componentName, this, exc);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(taskAddOnFailureListener, "addOnFailureListener(...)");
                return taskAddOnFailureListener;
            }
            ContextCompat.registerReceiver(getApplicationContext(), zzd(), (IntentFilter) this.zzd.getValue(), 2);
        } catch (IllegalArgumentException unused) {
        }
        final String str2 = null;
        Task<Void> taskAddOnFailureListener2 = doWrite(TaskApiCall.builder().run(new RemoteCall(componentName, str2, this) { // from class: com.google.android.gms.internal.dtdi.zzeg
            private final /* synthetic */ ComponentName zza;
            private final /* synthetic */ zzfx zzb;

            {
                this.zzb = this;
            }

            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzfp statusCallback = new zzfp(this.zzb, (TaskCompletionSource) obj2);
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzhr zzhrVar = new zzhr();
                zzhrVar.zza(this.zza);
                zzhrVar.zzc(null);
                zzhrVar.zzb(statusCallback);
                zzglVar.zzp(zzhrVar.zzd());
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzc).setMethodKey(28327).build()).addOnFailureListener(new OnFailureListener() { // from class: com.google.android.gms.internal.dtdi.zzeh
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final /* synthetic */ void onFailure(Exception exc) {
                zzfx.zzc(componentName, this, exc);
            }
        });
        Intrinsics.checkNotNullExpressionValue(taskAddOnFailureListener2, "addOnFailureListener(...)");
        return taskAddOnFailureListener2;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> startOrUpdateDiscovery(List<DeviceFilter> deviceFilters, int i, AlternateEndpoints alternateEndpoints, OnScanResultListener listener) {
        Intrinsics.checkNotNullParameter(deviceFilters, "deviceFilters");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task<Void> taskDoWrite = doWrite(TaskApiCall.builder().run(new zzee(deviceFilters, i, alternateEndpoints, listener, this)).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28315).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> startScanningForDeviceAvailability(final List<DeviceFilter> list, DeviceAvailabilityListener listener, final int i, final AnalyticsInfo analyticsInfo) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        final ListenerHolder listenerHolderRegisterListener = registerListener(listener, "deviceAvailabilityListener");
        Task<Void> taskDoRegisterEventListener = doRegisterEventListener(RegistrationMethods.builder().withHolder(listenerHolderRegisterListener).setFeatures(com.google.android.gms.dtdi.zza.zzb).register(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzel
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzft listener2 = new zzft(listenerHolderRegisterListener);
                zzfu statusCallback = new zzfu(this, (TaskCompletionSource) obj2);
                Intrinsics.checkNotNullParameter(listener2, "listener");
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzhx zzhxVar = new zzhx();
                List list2 = list;
                DeviceFilter[] deviceFilterArr = list2 != null ? (DeviceFilter[]) list2.toArray(new DeviceFilter[0]) : null;
                AnalyticsInfo analyticsInfo2 = analyticsInfo;
                int i2 = i;
                zzhxVar.zza(deviceFilterArr);
                zzhxVar.zzb(listener2);
                zzhxVar.zzc(i2);
                zzhxVar.zze(analyticsInfo2);
                zzhxVar.zzd(statusCallback);
                zzglVar.zzm(zzhxVar.zzf());
            }
        }).unregister(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzem
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                int i2 = zzfx.zza;
                zzfv statusCallback = new zzfv((TaskCompletionSource) obj2);
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzie zzieVar = new zzie();
                zzieVar.zza(i);
                zzieVar.zzc(analyticsInfo);
                zzieVar.zzb(statusCallback);
                zzglVar.zzn(zzieVar.zzd());
            }
        }).setMethodKey(28321).build());
        Intrinsics.checkNotNullExpressionValue(taskDoRegisterEventListener, "doRegisterEventListener(...)");
        return taskDoRegisterEventListener;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> stopDiscovery() {
        Task<Void> taskDoWrite = doWrite(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzef
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzfw statusCallback = new zzfw(this.zza, (TaskCompletionSource) obj2);
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzib zzibVar = new zzib();
                zzibVar.zza(statusCallback);
                zzglVar.zzj(zzibVar.zzb());
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28316).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> stopScanningForDeviceAvailability(DeviceAvailabilityListener listener, AnalyticsInfo analyticsInfo) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task taskContinueWithTask = doUnregisterEventListener(ListenerHolders.createListenerKey(listener, "deviceAvailabilityListener"), 28322).continueWithTask(zzen.zza);
        Intrinsics.checkNotNullExpressionValue(taskContinueWithTask, "continueWithTask(...)");
        return taskContinueWithTask;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task zza(final com.google.android.gms.dtdi.core.zzo request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Task taskDoRead = doRead(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzex
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                zzfh callback = new zzfh(this, (TaskCompletionSource) obj2);
                com.google.android.gms.dtdi.core.zzo request2 = request;
                Intrinsics.checkNotNullParameter(request2, "request");
                Intrinsics.checkNotNullParameter(callback, "callback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                ArrayList arrayList = new ArrayList(request2.zza());
                IBinder iBinderAsBinder = callback.asBinder();
                Intrinsics.checkNotNullExpressionValue(iBinderAsBinder, "asBinder(...)");
                zzglVar.zzg(new zzhg(arrayList, iBinderAsBinder));
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28306).build());
        Intrinsics.checkNotNullExpressionValue(taskDoRead, "doRead(...)");
        return taskDoRead;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzfx(Context context) {
        super(context, (Api<Api.ApiOptions.NoOptions>) zzg, Api.ApiOptions.NO_OPTIONS, GoogleApi.Settings.DEFAULT_SETTINGS);
        Intrinsics.checkNotNullParameter(context, "context");
        this.zzb = new AtomicBoolean(false);
        this.zzc = LazyKt.lazy(zzey.zza);
        this.zzd = LazyKt.lazy(zzed.zza);
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> connect(final IBinder token, final WakeUpRequest wakeupRequest, final OnWakeupCompletedListener wakeupCompletedListener) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(wakeupRequest, "wakeupRequest");
        Intrinsics.checkNotNullParameter(wakeupCompletedListener, "wakeupCompletedListener");
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        Task<Void> taskDoWrite = doWrite(TaskApiCall.builder().run(new RemoteCall() { // from class: com.google.android.gms.internal.dtdi.zzej
            @Override // com.google.android.gms.common.api.internal.RemoteCall
            public final /* synthetic */ void accept(Object obj, Object obj2) throws RemoteException {
                OnWakeupCompletedListener onWakeupCompletedListener = wakeupCompletedListener;
                AtomicBoolean atomicBoolean2 = atomicBoolean;
                zzfx zzfxVar = this;
                TaskCompletionSource taskCompletionSource = (TaskCompletionSource) obj2;
                zzfd onWakeupCompletedListener2 = new zzfd(onWakeupCompletedListener, atomicBoolean2, zzfxVar, taskCompletionSource);
                zzfe statusCallback = new zzfe(atomicBoolean2, zzfxVar, taskCompletionSource);
                IBinder token2 = token;
                Intrinsics.checkNotNullParameter(token2, "token");
                WakeUpRequest wakeupRequest2 = wakeupRequest;
                Intrinsics.checkNotNullParameter(wakeupRequest2, "wakeupRequest");
                Intrinsics.checkNotNullParameter(onWakeupCompletedListener2, "onWakeupCompletedListener");
                Intrinsics.checkNotNullParameter(statusCallback, "statusCallback");
                zzgl zzglVar = (zzgl) ((zzfy) obj).getService();
                zzdw zzdwVar = new zzdw();
                zzdwVar.zza(new com.google.android.gms.dtdi.core.zzu(token2));
                zzdwVar.zze(onWakeupCompletedListener2);
                zzdwVar.zzd(wakeupRequest2);
                zzdwVar.zzf(statusCallback);
                zzglVar.zzk(zzdwVar.zzg());
            }
        }).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28317).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<Void> startOrUpdateDiscovery(List<DeviceFilter> deviceFilters, int i, OnScanResultListener listener) {
        Intrinsics.checkNotNullParameter(deviceFilters, "deviceFilters");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(deviceFilters, "deviceFilters");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Task<Void> taskDoWrite = doWrite(TaskApiCall.builder().run(new zzee(deviceFilters, i, null, listener, this)).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28315).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }

    @Override // com.google.android.gms.dtdi.core.DtdiClient
    public final Task<IntentSender> createDevicePickerIntent(List<DeviceFilter> deviceFilters, boolean z, WakeUpRequest wakeupRequest, CorrelationData correlationData, int i) {
        Intrinsics.checkNotNullParameter(deviceFilters, "deviceFilters");
        Intrinsics.checkNotNullParameter(wakeupRequest, "wakeupRequest");
        Task<IntentSender> taskDoWrite = doWrite(TaskApiCall.builder().run(new zzer(deviceFilters, z, wakeupRequest, correlationData, i, this)).setFeatures(com.google.android.gms.dtdi.zza.zzb).setMethodKey(28301).build());
        Intrinsics.checkNotNullExpressionValue(taskDoWrite, "doWrite(...)");
        return taskDoWrite;
    }
}
