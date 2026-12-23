package org.mozilla.gecko.process;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Build;
import android.os.IBinder;
import android.util.Log;
import java.security.SecureRandom;
import java.util.BitSet;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.util.XPCOMEventTarget;

/* JADX INFO: loaded from: classes3.dex */
final class ServiceAllocator {
    private static final String LOGTAG = "ServiceAllocator";
    private static final int MAX_NUM_ISOLATED_CONTENT_SERVICES = 40;
    private ContentAllocationPolicy mContentAllocPolicy = null;

    private interface BindServiceDelegate {
        boolean bindService(ServiceConnection serviceConnection, PriorityLevel priorityLevel);

        String getServiceName();
    }

    private interface ContentAllocationPolicy {
        String allocate();

        BindServiceDelegate getBindServiceDelegate(InstanceInfo instanceInfo);

        void release(String str);
    }

    ServiceAllocator() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasQApis() {
        return Build.VERSION.SDK_INT >= 29;
    }

    @WrapForJNI
    public enum PriorityLevel {
        FOREGROUND(64),
        BACKGROUND(0),
        IDLE(32);

        private final int mAndroidFlag;

        PriorityLevel(int i) {
            this.mAndroidFlag = i;
        }

        public int getAndroidFlag() {
            return this.mAndroidFlag;
        }
    }

    public static final class BindException extends RuntimeException {
        public BindException(String str) {
            super(str);
        }
    }

    public static abstract class InstanceInfo {
        private final ServiceAllocator mAllocator;
        private PriorityLevel mCurrentPriority;
        private final String mId;
        private final GeckoProcessType mType;
        private boolean mCalledConnected = false;
        private boolean mCalledConnectionLost = false;
        private boolean mIsDefunct = false;
        private int mRelativeImportance = 0;
        private final EnumMap<PriorityLevel, Binding> mBindings = new EnumMap<>(PriorityLevel.class);
        private final BindServiceDelegate mBindDelegate = getBindServiceDelegate();

        protected abstract void onBinderConnected(IBinder iBinder);

        protected abstract void onReleaseResources();

        /* JADX INFO: Access modifiers changed from: private */
        class Binding implements ServiceConnection {
            private Binding() {
            }

            @Override // android.content.ServiceConnection
            public final void onServiceConnected(ComponentName componentName, final IBinder iBinder) {
                XPCOMEventTarget.runOnLauncherThread(new Runnable() { // from class: org.mozilla.gecko.process.ServiceAllocator$InstanceInfo$Binding$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m315x5fc95662(iBinder);
                    }
                });
            }

            /* JADX INFO: renamed from: lambda$onServiceConnected$0$org-mozilla-gecko-process-ServiceAllocator$InstanceInfo$Binding */
            /* synthetic */ void m315x5fc95662(IBinder iBinder) {
                InstanceInfo.this.onBinderConnectedInternal(iBinder);
            }

            @Override // android.content.ServiceConnection
            public final void onServiceDisconnected(ComponentName componentName) {
                XPCOMEventTarget.runOnLauncherThread(new Runnable() { // from class: org.mozilla.gecko.process.ServiceAllocator$InstanceInfo$Binding$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.m316xe6eceda7();
                    }
                });
            }

            /* JADX INFO: renamed from: lambda$onServiceDisconnected$1$org-mozilla-gecko-process-ServiceAllocator$InstanceInfo$Binding */
            /* synthetic */ void m316xe6eceda7() {
                InstanceInfo.this.onBinderConnectionLostInternal();
            }
        }

        private class DefaultBindDelegate implements BindServiceDelegate {
            private DefaultBindDelegate() {
            }

            @Override // org.mozilla.gecko.process.ServiceAllocator.BindServiceDelegate
            public boolean bindService(ServiceConnection serviceConnection, PriorityLevel priorityLevel) {
                Context applicationContext = GeckoAppShell.getApplicationContext();
                Intent intent = new Intent();
                intent.setClassName(applicationContext, getServiceName());
                return ServiceAllocator.bindServiceDefault(applicationContext, intent, serviceConnection, ServiceAllocator.getAndroidFlags(priorityLevel));
            }

            @Override // org.mozilla.gecko.process.ServiceAllocator.BindServiceDelegate
            public String getServiceName() {
                return ServiceAllocator.getSvcClassNameDefault(InstanceInfo.this);
            }
        }

        private class IsolatedBindDelegate implements BindServiceDelegate {
            private IsolatedBindDelegate() {
            }

            @Override // org.mozilla.gecko.process.ServiceAllocator.BindServiceDelegate
            public boolean bindService(ServiceConnection serviceConnection, PriorityLevel priorityLevel) {
                Context applicationContext = GeckoAppShell.getApplicationContext();
                Intent intent = new Intent();
                intent.setClassName(applicationContext, getServiceName());
                return ServiceAllocator.bindServiceIsolated(applicationContext, intent, ServiceAllocator.getAndroidFlags(priorityLevel), InstanceInfo.this.getIdInternal(), serviceConnection);
            }

            @Override // org.mozilla.gecko.process.ServiceAllocator.BindServiceDelegate
            public String getServiceName() {
                return ServiceUtils.buildIsolatedSvcName(InstanceInfo.this.getType());
            }
        }

        protected InstanceInfo(ServiceAllocator serviceAllocator, GeckoProcessType geckoProcessType, PriorityLevel priorityLevel) {
            this.mAllocator = serviceAllocator;
            this.mType = geckoProcessType;
            this.mId = serviceAllocator.allocate(geckoProcessType);
            this.mCurrentPriority = priorityLevel;
        }

        private BindServiceDelegate getBindServiceDelegate() {
            if (this.mType == GeckoProcessType.CONTENT) {
                return this.mAllocator.mContentAllocPolicy.getBindServiceDelegate(this);
            }
            return new DefaultBindDelegate();
        }

        public PriorityLevel getPriorityLevel() {
            XPCOMEventTarget.assertOnLauncherThread();
            return this.mCurrentPriority;
        }

        public boolean setPriorityLevel(PriorityLevel priorityLevel) {
            return setPriorityLevel(priorityLevel, 0);
        }

        public boolean setPriorityLevel(PriorityLevel priorityLevel, int i) {
            XPCOMEventTarget.assertOnLauncherThread();
            this.mCurrentPriority = priorityLevel;
            this.mRelativeImportance = i;
            if (this.mBindings.size() == 0) {
                return true;
            }
            return updateBindings();
        }

        public String getId() {
            String str = this.mId;
            if (str != null) {
                return str;
            }
            throw new RuntimeException("This service does not have a unique id");
        }

        /* JADX INFO: Access modifiers changed from: private */
        public String getIdInternal() {
            String str = this.mId;
            return str == null ? "" : str;
        }

        public boolean isContent() {
            return this.mType == GeckoProcessType.CONTENT;
        }

        public GeckoProcessType getType() {
            return this.mType;
        }

        protected boolean bindService() {
            if (this.mIsDefunct) {
                throw new BindException("Attempt to bind a defunct InstanceInfo for " + this.mType + " child process");
            }
            return updateBindings();
        }

        protected void unbindService() {
            XPCOMEventTarget.assertOnLauncherThread();
            if (this.mIsDefunct) {
                return;
            }
            Context applicationContext = GeckoAppShell.getApplicationContext();
            for (Map.Entry entry : this.mBindings.clone().entrySet()) {
                try {
                    applicationContext.unbindService((ServiceConnection) entry.getValue());
                } catch (IllegalArgumentException unused) {
                }
                this.mBindings.remove(entry.getKey());
            }
            if (this.mBindings.size() != 0) {
                throw new IllegalStateException("Unable to release all bindings");
            }
            this.mIsDefunct = true;
            this.mAllocator.release(this);
            onReleaseResources();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onBinderConnectedInternal(IBinder iBinder) {
            XPCOMEventTarget.assertOnLauncherThread();
            if (this.mCalledConnected) {
                return;
            }
            this.mCalledConnected = true;
            onBinderConnected(iBinder);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void onBinderConnectionLostInternal() {
            XPCOMEventTarget.assertOnLauncherThread();
            if (this.mCalledConnectionLost) {
                return;
            }
            this.mCalledConnectionLost = true;
            onBinderConnectionLost();
        }

        protected void onBinderConnectionLost() {
            unbindService();
        }

        private boolean updateBindings() {
            XPCOMEventTarget.assertOnLauncherThread();
            Context applicationContext = GeckoAppShell.getApplicationContext();
            int iOrdinal = this.mCurrentPriority.ordinal();
            PriorityLevel[] priorityLevelArrValues = PriorityLevel.values();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            while (true) {
                boolean z = true;
                if (i >= priorityLevelArrValues.length) {
                    break;
                }
                PriorityLevel priorityLevel = priorityLevelArrValues[i];
                Binding binding = this.mBindings.get(priorityLevel);
                boolean z2 = binding != null;
                if (i >= iOrdinal) {
                    boolean z3 = !z2;
                    if (z2 && ServiceAllocator.hasQApis() && i2 + i3 == 0) {
                        applicationContext.updateServiceGroup(binding, 0, this.mRelativeImportance);
                    } else {
                        z = z3;
                    }
                    if (z) {
                        if (!z2) {
                            binding = new Binding();
                        }
                        if (this.mBindDelegate.bindService(binding, priorityLevel)) {
                            i2++;
                            if (!z2) {
                                this.mBindings.put(priorityLevel, binding);
                            }
                        } else {
                            i3++;
                        }
                    }
                } else if (z2) {
                    try {
                        applicationContext.unbindService(binding);
                        i4++;
                        this.mBindings.remove(priorityLevel);
                    } catch (IllegalArgumentException unused) {
                        i4++;
                        this.mBindings.remove(priorityLevel);
                    }
                }
                i++;
            }
            StringBuilder sb = new StringBuilder(this.mBindDelegate.getServiceName());
            sb.append(" updateBindings: ").append(this.mCurrentPriority).append(" priority, ").append(this.mRelativeImportance).append(" importance, ").append(i2).append(" successful binds, ").append(i3).append(" failed binds, ").append(i4).append(" successful unbinds");
            Log.d(ServiceAllocator.LOGTAG, sb.toString());
            return i3 == 0;
        }
    }

    private static final class DefaultContentPolicy implements ContentAllocationPolicy {
        private final BitSet mAllocator;
        private final int mMaxNumSvcs;
        private final SecureRandom mRandom;

        public DefaultContentPolicy() {
            int contentServiceCount = getContentServiceCount();
            this.mMaxNumSvcs = contentServiceCount;
            this.mAllocator = new BitSet(contentServiceCount);
            this.mRandom = new SecureRandom();
        }

        @Override // org.mozilla.gecko.process.ServiceAllocator.ContentAllocationPolicy
        public BindServiceDelegate getBindServiceDelegate(InstanceInfo instanceInfo) {
            instanceInfo.getClass();
            return new InstanceInfo.DefaultBindDelegate();
        }

        @Override // org.mozilla.gecko.process.ServiceAllocator.ContentAllocationPolicy
        public String allocate() {
            int[] iArr = new int[this.mMaxNumSvcs];
            int i = 0;
            for (int i2 = 0; i2 < this.mMaxNumSvcs; i2++) {
                if (!this.mAllocator.get(i2)) {
                    iArr[i] = i2;
                    i++;
                }
            }
            if (i == 0) {
                throw new RuntimeException("No more content services available");
            }
            int i3 = iArr[this.mRandom.nextInt(i)];
            this.mAllocator.set(i3);
            return Integer.toString(i3);
        }

        @Override // org.mozilla.gecko.process.ServiceAllocator.ContentAllocationPolicy
        public void release(String str) {
            int iIntValue = Integer.valueOf(str).intValue();
            if (!this.mAllocator.get(iIntValue)) {
                throw new IllegalStateException("Releasing an unallocated id=" + iIntValue);
            }
            this.mAllocator.clear(iIntValue);
        }

        private static int getContentServiceCount() {
            return ServiceUtils.getServiceCount(GeckoAppShell.getApplicationContext(), GeckoProcessType.CONTENT);
        }
    }

    private static final class IsolatedContentPolicy implements ContentAllocationPolicy {
        private final Set<String> mRunningServiceIds;

        private IsolatedContentPolicy() {
            this.mRunningServiceIds = new HashSet();
        }

        @Override // org.mozilla.gecko.process.ServiceAllocator.ContentAllocationPolicy
        public BindServiceDelegate getBindServiceDelegate(InstanceInfo instanceInfo) {
            instanceInfo.getClass();
            return new InstanceInfo.IsolatedBindDelegate();
        }

        @Override // org.mozilla.gecko.process.ServiceAllocator.ContentAllocationPolicy
        public String allocate() {
            if (this.mRunningServiceIds.size() >= 40) {
                throw new RuntimeException("No more content services available");
            }
            String string = UUID.randomUUID().toString();
            this.mRunningServiceIds.add(string);
            return string;
        }

        @Override // org.mozilla.gecko.process.ServiceAllocator.ContentAllocationPolicy
        public void release(String str) {
            if (!this.mRunningServiceIds.remove(str)) {
                throw new IllegalStateException("Releasing an unallocated id");
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String allocate(GeckoProcessType geckoProcessType) {
        XPCOMEventTarget.assertOnLauncherThread();
        if (geckoProcessType != GeckoProcessType.CONTENT) {
            return null;
        }
        if (this.mContentAllocPolicy == null) {
            if (canBindIsolated(GeckoProcessType.CONTENT)) {
                this.mContentAllocPolicy = new IsolatedContentPolicy();
            } else {
                this.mContentAllocPolicy = new DefaultContentPolicy();
            }
        }
        return this.mContentAllocPolicy.allocate();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void release(InstanceInfo instanceInfo) {
        XPCOMEventTarget.assertOnLauncherThread();
        if (instanceInfo.isContent()) {
            this.mContentAllocPolicy.release(instanceInfo.getId());
        }
    }

    private static boolean canBindIsolated(GeckoProcessType geckoProcessType) {
        return hasQApis() && (ServiceUtils.getServiceFlags(GeckoAppShell.getApplicationContext(), geckoProcessType) & 2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int getAndroidFlags(PriorityLevel priorityLevel) {
        return priorityLevel.getAndroidFlag() | 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String getSvcClassNameDefault(InstanceInfo instanceInfo) {
        return ServiceUtils.buildSvcName(instanceInfo.getType(), instanceInfo.getIdInternal());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean bindServiceDefault(Context context, Intent intent, ServiceConnection serviceConnection, int i) {
        if (hasQApis()) {
            return context.bindService(intent, i, XPCOMEventTarget.launcherThread(), serviceConnection);
        }
        return context.bindService(intent, serviceConnection, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean bindServiceIsolated(Context context, Intent intent, int i, String str, ServiceConnection serviceConnection) {
        return context.bindIsolatedService(intent, i, str, XPCOMEventTarget.launcherThread(), serviceConnection);
    }
}
