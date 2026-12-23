package org.mozilla.gecko.process;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.IBinder;
import android.os.ParcelFileDescriptor;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import androidx.collection.SimpleArrayMap;
import java.lang.reflect.Array;
import java.util.Iterator;
import java.util.UUID;
import org.mozilla.gecko.GeckoAppShell;
import org.mozilla.gecko.GeckoNetworkManager;
import org.mozilla.gecko.GeckoThread;
import org.mozilla.gecko.IGeckoEditableChild;
import org.mozilla.gecko.IGeckoEditableParent;
import org.mozilla.gecko.TelemetryUtils;
import org.mozilla.gecko.annotation.WrapForJNI;
import org.mozilla.gecko.mozglue.JNIObject;
import org.mozilla.gecko.util.ThreadUtils;
import org.mozilla.gecko.util.XPCOMEventTarget;
import org.mozilla.geckoview.GeckoResult;

/* JADX INFO: loaded from: classes3.dex */
public final class GeckoProcessManager extends IProcessManager.Stub {
    private static final GeckoProcessManager INSTANCE = new GeckoProcessManager();
    private static final int INVALID_PID = 0;
    private static final String LOGTAG = "GeckoProcessManager";
    private final ConnectionManager mConnections = new ConnectionManager();
    private final String mInstanceId = UUID.randomUUID().toString();

    private static int filterFlagsForChild(int i) {
        return i & 4;
    }

    @WrapForJNI(dispatchTo = "gecko", stubName = "GetEditableParent")
    private static native void nativeGetEditableParent(IGeckoEditableChild iGeckoEditableChild, long j, long j2);

    public static GeckoProcessManager getInstance() {
        return INSTANCE;
    }

    @WrapForJNI(calledFrom = "gecko")
    private static void setEditableChildParent(IGeckoEditableChild iGeckoEditableChild, IGeckoEditableParent iGeckoEditableParent) {
        try {
            iGeckoEditableChild.transferParent(iGeckoEditableParent);
        } catch (RemoteException e) {
            Log.e(LOGTAG, "Cannot set parent", e);
        }
    }

    @Override // org.mozilla.gecko.process.IProcessManager
    public void getEditableParent(IGeckoEditableChild iGeckoEditableChild, long j, long j2) {
        nativeGetEditableParent(iGeckoEditableChild, j, j2);
    }

    public static final class Selector {
        private final int mPid;
        private final GeckoProcessType mType;

        @WrapForJNI
        private Selector(GeckoProcessType geckoProcessType, int i) {
            if (i == 0) {
                throw new RuntimeException("Invalid PID");
            }
            this.mType = geckoProcessType;
            this.mPid = i;
        }

        @WrapForJNI
        private Selector(GeckoProcessType geckoProcessType) {
            this.mType = geckoProcessType;
            this.mPid = 0;
        }

        public GeckoProcessType getType() {
            return this.mType;
        }

        public int getPid() {
            return this.mPid;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            if (obj == this) {
                return true;
            }
            Selector selector = (Selector) obj;
            return this.mType == selector.mType && this.mPid == selector.mPid;
        }

        public int hashCode() {
            return (this.mType.hashCode() * 31) + this.mPid;
        }
    }

    private static final class IncompleteChildConnectionException extends RuntimeException {
        public IncompleteChildConnectionException(String str) {
            super(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class ChildConnection extends ServiceAllocator.InstanceInfo {
        private IChildProcess mChild;
        private GeckoResult<IChildProcess> mPendingBind;
        private int mPid;

        protected ChildConnection(ServiceAllocator serviceAllocator, GeckoProcessType geckoProcessType, ServiceAllocator.PriorityLevel priorityLevel) {
            super(serviceAllocator, geckoProcessType, priorityLevel);
            this.mPid = 0;
        }

        public int getPid() {
            XPCOMEventTarget.assertOnLauncherThread();
            if (this.mChild == null) {
                throw new IncompleteChildConnectionException("Calling ChildConnection.getPid() on an incomplete connection");
            }
            return this.mPid;
        }

        private GeckoResult<IChildProcess> completeFailedBind(final ServiceAllocator.BindException bindException) {
            XPCOMEventTarget.assertOnLauncherThread();
            Log.e(GeckoProcessManager.LOGTAG, "Failed bind", bindException);
            final GeckoResult<IChildProcess> geckoResult = this.mPendingBind;
            if (geckoResult == null) {
                throw new IllegalStateException("Bind failed with null mPendingBind");
            }
            this.mPendingBind = null;
            unbind().accept(new GeckoResult.Consumer() { // from class: org.mozilla.gecko.process.GeckoProcessManager$ChildConnection$$ExternalSyntheticLambda0
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    geckoResult.completeExceptionally(bindException);
                }
            });
            return geckoResult;
        }

        public GeckoResult<IChildProcess> bind() {
            XPCOMEventTarget.assertOnLauncherThread();
            IChildProcess iChildProcess = this.mChild;
            if (iChildProcess != null) {
                return GeckoResult.fromValue(iChildProcess);
            }
            GeckoResult<IChildProcess> geckoResult = this.mPendingBind;
            if (geckoResult != null) {
                return geckoResult;
            }
            this.mPendingBind = new GeckoResult<>();
            try {
                if (!bindService()) {
                    throw new ServiceAllocator.BindException("Cannot connect to process");
                }
                return this.mPendingBind;
            } catch (ServiceAllocator.BindException e) {
                return completeFailedBind(e);
            }
        }

        public GeckoResult<Void> unbind() {
            XPCOMEventTarget.assertOnLauncherThread();
            GeckoResult<IChildProcess> geckoResult = this.mPendingBind;
            if (geckoResult != null) {
                return geckoResult.then(new GeckoResult.OnValueListener() { // from class: org.mozilla.gecko.process.GeckoProcessManager$ChildConnection$$ExternalSyntheticLambda1
                    @Override // org.mozilla.geckoview.GeckoResult.OnValueListener
                    public final GeckoResult onValue(Object obj) {
                        return this.f$0.m311xe12aea31((IChildProcess) obj);
                    }
                });
            }
            if (this.mChild == null) {
                return GeckoResult.fromValue(null);
            }
            unbindService();
            return GeckoResult.fromValue(null);
        }

        /* JADX INFO: renamed from: lambda$unbind$1$org-mozilla-gecko-process-GeckoProcessManager$ChildConnection */
        /* synthetic */ GeckoResult m311xe12aea31(IChildProcess iChildProcess) throws Throwable {
            return unbind();
        }

        @Override // org.mozilla.gecko.process.ServiceAllocator.InstanceInfo
        protected void onBinderConnected(IBinder iBinder) {
            XPCOMEventTarget.assertOnLauncherThread();
            IChildProcess iChildProcessAsInterface = IChildProcess.Stub.asInterface(iBinder);
            try {
                this.mPid = iChildProcessAsInterface.getPid();
                this.mChild = iChildProcessAsInterface;
                GeckoProcessManager.INSTANCE.mConnections.onBindComplete(this);
                GeckoResult<IChildProcess> geckoResult = this.mPendingBind;
                if (geckoResult != null) {
                    geckoResult.complete(this.mChild);
                    this.mPendingBind = null;
                }
            } catch (DeadObjectException e) {
                unbindService();
                GeckoResult<IChildProcess> geckoResult2 = this.mPendingBind;
                if (geckoResult2 != null) {
                    geckoResult2.completeExceptionally(e);
                    this.mPendingBind = null;
                }
            } catch (RemoteException e2) {
                throw new RuntimeException(e2);
            }
        }

        @Override // org.mozilla.gecko.process.ServiceAllocator.InstanceInfo
        protected void onReleaseResources() {
            XPCOMEventTarget.assertOnLauncherThread();
            GeckoProcessManager.INSTANCE.mConnections.removeConnection(this);
            this.mChild = null;
            this.mPid = 0;
        }
    }

    private static class NonContentConnection extends ChildConnection {
        public NonContentConnection(ServiceAllocator serviceAllocator, GeckoProcessType geckoProcessType) {
            super(serviceAllocator, geckoProcessType, ServiceAllocator.PriorityLevel.FOREGROUND);
            if (geckoProcessType == GeckoProcessType.CONTENT) {
                throw new AssertionError("Attempt to create a NonContentConnection as CONTENT");
            }
        }

        protected void onAppForeground() {
            setPriorityLevel(ServiceAllocator.PriorityLevel.FOREGROUND);
        }

        protected void onAppBackground() {
            setPriorityLevel(ServiceAllocator.PriorityLevel.BACKGROUND);
        }
    }

    private static final class SocketProcessConnection extends NonContentConnection {
        private static final ServiceAllocator.PriorityLevel[][] sPriorityStates = initPriorityStates();
        private boolean mIsForeground;
        private boolean mIsNetworkUp;

        public SocketProcessConnection(ServiceAllocator serviceAllocator) {
            super(serviceAllocator, GeckoProcessType.SOCKET);
            this.mIsForeground = true;
            this.mIsNetworkUp = true;
            GeckoProcessManager.INSTANCE.mConnections.enableNetworkNotifications();
        }

        public void onNetworkStateChange(boolean z) {
            this.mIsNetworkUp = z;
            prioritize();
        }

        @Override // org.mozilla.gecko.process.GeckoProcessManager.NonContentConnection
        protected void onAppForeground() {
            this.mIsForeground = true;
            prioritize();
        }

        @Override // org.mozilla.gecko.process.GeckoProcessManager.NonContentConnection
        protected void onAppBackground() {
            this.mIsForeground = false;
            prioritize();
        }

        private static ServiceAllocator.PriorityLevel[][] initPriorityStates() {
            ServiceAllocator.PriorityLevel[][] priorityLevelArr = (ServiceAllocator.PriorityLevel[][]) Array.newInstance((Class<?>) ServiceAllocator.PriorityLevel.class, 2, 2);
            priorityLevelArr[0][0] = ServiceAllocator.PriorityLevel.IDLE;
            priorityLevelArr[0][1] = ServiceAllocator.PriorityLevel.BACKGROUND;
            priorityLevelArr[1][0] = ServiceAllocator.PriorityLevel.IDLE;
            priorityLevelArr[1][1] = ServiceAllocator.PriorityLevel.FOREGROUND;
            return priorityLevelArr;
        }

        private void prioritize() {
            setPriorityLevel(sPriorityStates[this.mIsForeground ? 1 : 0][this.mIsNetworkUp ? 1 : 0]);
        }
    }

    private static final class ContentConnection extends ChildConnection {
        private static final String TELEMETRY_PROCESS_LIFETIME_HISTOGRAM_NAME = "GV_CONTENT_PROCESS_LIFETIME_MS";
        private TelemetryUtils.UptimeTimer mLifetimeTimer;

        public ContentConnection(ServiceAllocator serviceAllocator, ServiceAllocator.PriorityLevel priorityLevel) {
            super(serviceAllocator, GeckoProcessType.CONTENT, priorityLevel);
            this.mLifetimeTimer = null;
        }

        @Override // org.mozilla.gecko.process.GeckoProcessManager.ChildConnection, org.mozilla.gecko.process.ServiceAllocator.InstanceInfo
        protected void onBinderConnected(IBinder iBinder) {
            this.mLifetimeTimer = new TelemetryUtils.UptimeTimer(TELEMETRY_PROCESS_LIFETIME_HISTOGRAM_NAME);
            super.onBinderConnected(iBinder);
        }

        @Override // org.mozilla.gecko.process.GeckoProcessManager.ChildConnection, org.mozilla.gecko.process.ServiceAllocator.InstanceInfo
        protected void onReleaseResources() {
            TelemetryUtils.UptimeTimer uptimeTimer = this.mLifetimeTimer;
            if (uptimeTimer != null) {
                uptimeTimer.stop();
                this.mLifetimeTimer = null;
            }
            super.onReleaseResources();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    static final class ConnectionManager extends JNIObject {
        private boolean mIsObservingNetwork = false;
        private final ArrayMap<GeckoProcessType, NonContentConnection> mNonContentConnections = new ArrayMap<>();
        private final SimpleArrayMap<Integer, ContentConnection> mContentPids = new SimpleArrayMap<>();
        private final ArraySet<ContentConnection> mContentConnections = new ArraySet<>();
        private final ArraySet<ContentConnection> mNonStartedContentConnections = new ArraySet<>();
        private final ServiceAllocator mServiceAllocator = new ServiceAllocator();

        @WrapForJNI(dispatchTo = "gecko")
        private static native void attachTo(ConnectionManager connectionManager);

        @WrapForJNI(dispatchTo = "gecko")
        private native void observeNetworkNotifications();

        @Override // org.mozilla.gecko.mozglue.JNIObject
        protected native void disposeNative();

        public ConnectionManager() {
            if (GeckoThread.isStateAtLeast(GeckoThread.State.JNI_READY)) {
                attachTo(this);
            } else {
                GeckoThread.queueNativeCallUntil(GeckoThread.State.JNI_READY, (Class<?>) ConnectionManager.class, "attachTo", this);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void enableNetworkNotifications() {
            if (this.mIsObservingNetwork) {
                return;
            }
            this.mIsObservingNetwork = true;
            ThreadUtils.runOnUiThread(new Runnable() { // from class: org.mozilla.gecko.process.GeckoProcessManager$ConnectionManager$$ExternalSyntheticLambda3
                @Override // java.lang.Runnable
                public final void run() {
                    GeckoNetworkManager.getInstance().enableNotifications();
                }
            });
            observeNetworkNotifications();
        }

        @WrapForJNI(calledFrom = "gecko")
        private void onBackground() {
            XPCOMEventTarget.runOnLauncherThread(new Runnable() { // from class: org.mozilla.gecko.process.GeckoProcessManager$ConnectionManager$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m312xe74be8dd();
                }
            });
        }

        @WrapForJNI(calledFrom = "gecko")
        private void onForeground() {
            XPCOMEventTarget.runOnLauncherThread(new Runnable() { // from class: org.mozilla.gecko.process.GeckoProcessManager$ConnectionManager$$ExternalSyntheticLambda1
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m313xf3459bb3();
                }
            });
        }

        @WrapForJNI(calledFrom = "gecko")
        private void onNetworkStateChange(final boolean z) {
            XPCOMEventTarget.runOnLauncherThread(new Runnable() { // from class: org.mozilla.gecko.process.GeckoProcessManager$ConnectionManager$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.m314x38baf304(z);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onAppBackgroundInternal, reason: merged with bridge method [inline-methods] */
        public void m312xe74be8dd() {
            XPCOMEventTarget.assertOnLauncherThread();
            Iterator<NonContentConnection> it = this.mNonContentConnections.values().iterator();
            while (it.hasNext()) {
                it.next().onAppBackground();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onAppForegroundInternal, reason: merged with bridge method [inline-methods] */
        public void m313xf3459bb3() {
            XPCOMEventTarget.assertOnLauncherThread();
            Iterator<NonContentConnection> it = this.mNonContentConnections.values().iterator();
            while (it.hasNext()) {
                it.next().onAppForeground();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: onNetworkStateChangeInternal, reason: merged with bridge method [inline-methods] */
        public void m314x38baf304(boolean z) {
            XPCOMEventTarget.assertOnLauncherThread();
            SocketProcessConnection socketProcessConnection = (SocketProcessConnection) this.mNonContentConnections.get(GeckoProcessType.SOCKET);
            if (socketProcessConnection == null) {
                return;
            }
            socketProcessConnection.onNetworkStateChange(z);
        }

        private void removeContentConnection(ChildConnection childConnection) {
            ContentConnection contentConnectionRemove;
            if (!this.mContentConnections.remove(childConnection)) {
                throw new RuntimeException("Attempt to remove non-registered connection");
            }
            this.mNonStartedContentConnections.remove(childConnection);
            try {
                int pid = childConnection.getPid();
                if (pid != 0 && (contentConnectionRemove = this.mContentPids.remove(Integer.valueOf(pid))) != null && contentConnectionRemove != childConnection) {
                    throw new RuntimeException("Integrity error - connection mismatch for pid " + Integer.toString(pid));
                }
            } catch (IncompleteChildConnectionException unused) {
            }
        }

        public void removeConnection(ChildConnection childConnection) {
            XPCOMEventTarget.assertOnLauncherThread();
            if (childConnection.getType() == GeckoProcessType.CONTENT) {
                removeContentConnection(childConnection);
            } else if (this.mNonContentConnections.remove(childConnection.getType()) != childConnection) {
                throw new RuntimeException("Integrity error - connection mismatch for process type " + childConnection.getType().toString());
            }
        }

        public void onBindComplete(ChildConnection childConnection) {
            if (childConnection.getType() == GeckoProcessType.CONTENT) {
                int pid = childConnection.getPid();
                if (pid == 0) {
                    throw new AssertionError("PID is invalid even though our caller just successfully retrieved it after binding");
                }
                this.mContentPids.put(Integer.valueOf(pid), (ContentConnection) childConnection);
            }
        }

        private ContentConnection getExistingContentConnection(Selector selector) {
            XPCOMEventTarget.assertOnLauncherThread();
            if (selector.getType() != GeckoProcessType.CONTENT) {
                throw new IllegalArgumentException("Selector is not for content!");
            }
            return this.mContentPids.get(Integer.valueOf(selector.getPid()));
        }

        private ContentConnection getNewContentConnection(ServiceAllocator.PriorityLevel priorityLevel) {
            ContentConnection contentConnection = new ContentConnection(this.mServiceAllocator, priorityLevel);
            this.mContentConnections.add(contentConnection);
            return contentConnection;
        }

        public ChildConnection getExistingConnection(Selector selector) {
            XPCOMEventTarget.assertOnLauncherThread();
            GeckoProcessType type = selector.getType();
            if (type == GeckoProcessType.CONTENT) {
                return getExistingContentConnection(selector);
            }
            return this.mNonContentConnections.get(type);
        }

        private ChildConnection getContentConnectionForStart() {
            XPCOMEventTarget.assertOnLauncherThread();
            if (this.mNonStartedContentConnections.isEmpty()) {
                return getNewContentConnection(ServiceAllocator.PriorityLevel.FOREGROUND);
            }
            ArraySet<ContentConnection> arraySet = this.mNonStartedContentConnections;
            ContentConnection contentConnectionRemoveAt = arraySet.removeAt(arraySet.size() - 1);
            contentConnectionRemoveAt.setPriorityLevel(ServiceAllocator.PriorityLevel.FOREGROUND);
            return contentConnectionRemoveAt;
        }

        private ChildConnection getNonContentConnection(GeckoProcessType geckoProcessType) {
            XPCOMEventTarget.assertOnLauncherThread();
            if (geckoProcessType == GeckoProcessType.CONTENT) {
                throw new IllegalArgumentException("Content processes not supported by this method");
            }
            NonContentConnection nonContentConnection = this.mNonContentConnections.get(geckoProcessType);
            if (nonContentConnection == null) {
                if (geckoProcessType == GeckoProcessType.SOCKET) {
                    nonContentConnection = new SocketProcessConnection(this.mServiceAllocator);
                } else {
                    nonContentConnection = new NonContentConnection(this.mServiceAllocator, geckoProcessType);
                }
                this.mNonContentConnections.put(geckoProcessType, nonContentConnection);
            }
            return nonContentConnection;
        }

        public ChildConnection getConnectionForStart(GeckoProcessType geckoProcessType) {
            if (geckoProcessType == GeckoProcessType.CONTENT) {
                return getContentConnectionForStart();
            }
            return getNonContentConnection(geckoProcessType);
        }

        public ChildConnection getConnectionForPreload(GeckoProcessType geckoProcessType) {
            if (geckoProcessType == GeckoProcessType.CONTENT) {
                ContentConnection newContentConnection = getNewContentConnection(ServiceAllocator.PriorityLevel.BACKGROUND);
                this.mNonStartedContentConnections.add(newContentConnection);
                return newContentConnection;
            }
            return getNonContentConnection(geckoProcessType);
        }
    }

    private GeckoProcessManager() {
    }

    public void preload(final GeckoProcessType... geckoProcessTypeArr) {
        XPCOMEventTarget.launcherThread().execute(new Runnable() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda3
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m2216lambda$preload$0$orgmozillageckoprocessGeckoProcessManager(geckoProcessTypeArr);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$preload$0$org-mozilla-gecko-process-GeckoProcessManager, reason: not valid java name */
    /* synthetic */ void m2216lambda$preload$0$orgmozillageckoprocessGeckoProcessManager(GeckoProcessType[] geckoProcessTypeArr) {
        for (GeckoProcessType geckoProcessType : geckoProcessTypeArr) {
            this.mConnections.getConnectionForPreload(geckoProcessType).bind();
        }
    }

    public void crashChild(final Selector selector) {
        XPCOMEventTarget.launcherThread().execute(new Runnable() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda2
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.m310x2b0e50fb(selector);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$crashChild$2$org-mozilla-gecko-process-GeckoProcessManager */
    /* synthetic */ void m310x2b0e50fb(Selector selector) {
        ChildConnection existingConnection = this.mConnections.getExistingConnection(selector);
        if (existingConnection == null) {
            return;
        }
        existingConnection.bind().accept(new GeckoResult.Consumer() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda1
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) throws RemoteException {
                ((IChildProcess) obj).crash();
            }
        });
    }

    @WrapForJNI
    private static void shutdownProcess(Selector selector) {
        XPCOMEventTarget.assertOnLauncherThread();
        ChildConnection existingConnection = INSTANCE.mConnections.getExistingConnection(selector);
        if (existingConnection == null) {
            return;
        }
        existingConnection.unbind();
    }

    @WrapForJNI
    private static void setProcessPriority(final Selector selector, final ServiceAllocator.PriorityLevel priorityLevel, final int i) {
        XPCOMEventTarget.runOnLauncherThread(new Runnable() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                GeckoProcessManager.lambda$setProcessPriority$3(selector, priorityLevel, i);
            }
        });
    }

    static /* synthetic */ void lambda$setProcessPriority$3(Selector selector, ServiceAllocator.PriorityLevel priorityLevel, int i) {
        ChildConnection existingConnection = INSTANCE.mConnections.getExistingConnection(selector);
        if (existingConnection == null) {
            return;
        }
        existingConnection.setPriorityLevel(priorityLevel, i);
    }

    @WrapForJNI
    private static GeckoResult<Integer> start(final GeckoProcessType geckoProcessType, final String[] strArr, final int i, final int i2, final int i3, final int i4, final int i5) {
        final GeckoResult<Integer> geckoResult = new GeckoResult<>();
        final Bundle activeExtras = GeckoThread.getActiveExtras();
        final int iFilterFlagsForChild = filterFlagsForChild(GeckoThread.getActiveFlags());
        XPCOMEventTarget.runOnLauncherThread(new Runnable() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda4
            @Override // java.lang.Runnable
            public final void run() {
                GeckoProcessManager.INSTANCE.start(geckoResult, geckoProcessType, strArr, activeExtras, iFilterFlagsForChild, i, i2, i3, i4, i5, false);
            }
        });
        return geckoResult;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void start(GeckoResult<Integer> geckoResult, GeckoProcessType geckoProcessType, String[] strArr, Bundle bundle, int i, int i2, int i3, int i4, int i5, int i6, boolean z) {
        start(geckoResult, geckoProcessType, strArr, bundle, i, i2, i3, i4, i5, i6, z, null);
    }

    private void start(final GeckoResult<Integer> geckoResult, final GeckoProcessType geckoProcessType, final String[] strArr, final Bundle bundle, final int i, final int i2, final int i3, final int i4, final int i5, final int i6, final boolean z, final RemoteException remoteException) {
        XPCOMEventTarget.assertOnLauncherThread();
        final ChildConnection connectionForStart = this.mConnections.getConnectionForStart(geckoProcessType);
        connectionForStart.bind().accept(new GeckoResult.Consumer() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda6
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                this.f$0.m2218lambda$start$5$orgmozillageckoprocessGeckoProcessManager(geckoResult, connectionForStart, geckoProcessType, strArr, bundle, i, i2, i3, i4, i5, i6, z, remoteException, (IChildProcess) obj);
            }
        }, new GeckoResult.Consumer() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda5
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                GeckoProcessManager.lambda$start$6(remoteException, geckoProcessType, geckoResult, (Throwable) obj);
            }
        });
    }

    static /* synthetic */ void lambda$start$6(RemoteException remoteException, GeckoProcessType geckoProcessType, GeckoResult geckoResult, Throwable th) {
        StringBuilder sb = new StringBuilder("Cannot bind child process: ");
        sb.append(th.toString());
        if (remoteException != null) {
            sb.append("; Previous exception: ");
            sb.append(remoteException.toString());
        }
        sb.append("; Type: ");
        sb.append(geckoProcessType.toString());
        RuntimeException runtimeException = new RuntimeException(sb.toString(), th);
        Log.e(LOGTAG, "Could not bind to process", runtimeException);
        geckoResult.completeExceptionally(runtimeException);
    }

    private void acceptUnbindFailure(GeckoResult<Void> geckoResult, final GeckoResult<Integer> geckoResult2, final RemoteException remoteException, final GeckoProcessType geckoProcessType, final boolean z) {
        geckoResult.accept(null, new GeckoResult.Consumer() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda10
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                GeckoProcessManager.lambda$acceptUnbindFailure$7(z, remoteException, geckoProcessType, geckoResult2, (Throwable) obj);
            }
        });
    }

    static /* synthetic */ void lambda$acceptUnbindFailure$7(boolean z, RemoteException remoteException, GeckoProcessType geckoProcessType, GeckoResult geckoResult, Throwable th) {
        StringBuilder sb = new StringBuilder("Failed to unbind");
        if (z) {
            sb.append(": ");
        } else {
            sb.append(" before child restart: ");
        }
        sb.append(th.toString());
        if (remoteException != null) {
            sb.append("; In response to RemoteException: ");
            sb.append(remoteException.toString());
        }
        sb.append("; Type = ");
        sb.append(geckoProcessType.toString());
        geckoResult.completeExceptionally(new RuntimeException(sb.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: start, reason: merged with bridge method [inline-methods] */
    public void m2218lambda$start$5$orgmozillageckoprocessGeckoProcessManager(final GeckoResult<Integer> geckoResult, ChildConnection childConnection, IChildProcess iChildProcess, final GeckoProcessType geckoProcessType, final String[] strArr, final Bundle bundle, final int i, final int i2, final int i3, final int i4, final int i5, final int i6, boolean z, RemoteException remoteException) {
        XPCOMEventTarget.assertOnLauncherThread();
        RemoteException e = null;
        ParcelFileDescriptor parcelFileDescriptorAdoptFd = i2 >= 0 ? ParcelFileDescriptor.adoptFd(i2) : null;
        ParcelFileDescriptor parcelFileDescriptorAdoptFd2 = i3 >= 0 ? ParcelFileDescriptor.adoptFd(i3) : null;
        ParcelFileDescriptor parcelFileDescriptorAdoptFd3 = ParcelFileDescriptor.adoptFd(i4);
        ParcelFileDescriptor parcelFileDescriptorAdoptFd4 = i5 >= 0 ? ParcelFileDescriptor.adoptFd(i5) : null;
        ParcelFileDescriptor parcelFileDescriptorAdoptFd5 = i6 >= 0 ? ParcelFileDescriptor.adoptFd(i6) : null;
        int iStart = 1;
        try {
            iStart = iChildProcess.start(this, this.mInstanceId, strArr, bundle, i, System.getenv("MOZ_ANDROID_USER_SERIAL_NUMBER"), GeckoAppShell.getCrashHandlerService() != null ? GeckoAppShell.getCrashHandlerService().getName() : null, parcelFileDescriptorAdoptFd, parcelFileDescriptorAdoptFd2, parcelFileDescriptorAdoptFd3, parcelFileDescriptorAdoptFd4, parcelFileDescriptorAdoptFd5);
        } catch (RemoteException e2) {
            e = e2;
        }
        final RemoteException remoteException2 = e;
        if (parcelFileDescriptorAdoptFd5 != null) {
            parcelFileDescriptorAdoptFd5.detachFd();
        }
        if (parcelFileDescriptorAdoptFd4 != null) {
            parcelFileDescriptorAdoptFd4.detachFd();
        }
        parcelFileDescriptorAdoptFd3.detachFd();
        if (parcelFileDescriptorAdoptFd2 != null) {
            parcelFileDescriptorAdoptFd2.detachFd();
        }
        if (parcelFileDescriptorAdoptFd != null) {
            parcelFileDescriptorAdoptFd.detachFd();
        }
        if (iStart == 0) {
            geckoResult.complete(Integer.valueOf(childConnection.getPid()));
            return;
        }
        if (iStart == 2) {
            Log.w(LOGTAG, "Trying a different process");
            childConnection.unbind().accept(new GeckoResult.Consumer() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda7
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    this.f$0.m2219lambda$start$8$orgmozillageckoprocessGeckoProcessManager(geckoResult, geckoProcessType, strArr, bundle, i, i2, i3, i4, i5, i6, (Void) obj);
                }
            });
            return;
        }
        GeckoResult<Void> geckoResultUnbind = childConnection.unbind();
        acceptUnbindFailure(geckoResultUnbind, geckoResult, remoteException2, geckoProcessType, z);
        if (z) {
            Log.e(LOGTAG, "Cannot restart child " + geckoProcessType.toString());
            StringBuilder sb = new StringBuilder("Cannot restart child.");
            if (remoteException != null) {
                sb.append(" Initial RemoteException: ");
                sb.append(remoteException.toString());
            }
            if (remoteException2 != null) {
                sb.append(" Second RemoteException: ");
                sb.append(remoteException2.toString());
            }
            if (remoteException2 == null && remoteException == null) {
                sb.append(" No exceptions thrown; type = ");
                sb.append(geckoProcessType.toString());
            }
            final RuntimeException runtimeException = new RuntimeException(sb.toString());
            geckoResultUnbind.accept(new GeckoResult.Consumer() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda9
                @Override // org.mozilla.geckoview.GeckoResult.Consumer
                public final void accept(Object obj) {
                    geckoResult.completeExceptionally(runtimeException);
                }
            });
            return;
        }
        Log.w(LOGTAG, "Attempting to kill running child " + geckoProcessType.toString());
        geckoResultUnbind.accept(new GeckoResult.Consumer() { // from class: org.mozilla.gecko.process.GeckoProcessManager$$ExternalSyntheticLambda8
            @Override // org.mozilla.geckoview.GeckoResult.Consumer
            public final void accept(Object obj) {
                this.f$0.m2217lambda$start$10$orgmozillageckoprocessGeckoProcessManager(geckoResult, geckoProcessType, strArr, bundle, i, i2, i3, i4, i5, i6, remoteException2, (Void) obj);
            }
        });
    }

    /* JADX INFO: renamed from: lambda$start$8$org-mozilla-gecko-process-GeckoProcessManager, reason: not valid java name */
    /* synthetic */ void m2219lambda$start$8$orgmozillageckoprocessGeckoProcessManager(GeckoResult geckoResult, GeckoProcessType geckoProcessType, String[] strArr, Bundle bundle, int i, int i2, int i3, int i4, int i5, int i6, Void r23) {
        start(geckoResult, geckoProcessType, strArr, bundle, i, i2, i3, i4, i5, i6, false);
    }

    /* JADX INFO: renamed from: lambda$start$10$org-mozilla-gecko-process-GeckoProcessManager, reason: not valid java name */
    /* synthetic */ void m2217lambda$start$10$orgmozillageckoprocessGeckoProcessManager(GeckoResult geckoResult, GeckoProcessType geckoProcessType, String[] strArr, Bundle bundle, int i, int i2, int i3, int i4, int i5, int i6, RemoteException remoteException, Void r25) {
        start(geckoResult, geckoProcessType, strArr, bundle, i, i2, i3, i4, i5, i6, true, remoteException);
    }
}
