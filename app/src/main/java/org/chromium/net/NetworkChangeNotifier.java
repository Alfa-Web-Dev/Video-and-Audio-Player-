package org.chromium.net;

import android.annotation.SuppressLint;
import android.os.Trace;
import androidx.annotation.VisibleForTesting;
import internal.J.N;
import internal.org.jni_zero.CalledByNative;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes7.dex */
public class NetworkChangeNotifier {
    static final /* synthetic */ boolean $assertionsDisabled = false;

    @SuppressLint({"StaticFieldLeak"})
    private static NetworkChangeNotifier sInstance;
    private NetworkChangeNotifierAutoDetect mAutoDetector;
    private final org.chromium.base.zzq<ConnectionTypeObserver> mConnectionTypeObservers;
    private int mCurrentConnectionCost;
    private int mCurrentConnectionType;
    private final ArrayList<Long> mNativeChangeNotifiers;

    public interface ConnectionTypeObserver {
        void onConnectionTypeChanged(int r3);
    }

    /* JADX INFO: renamed from: -$$Nest$mupdateCurrentConnectionType, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m447$$Nest$mupdateCurrentConnectionType(NetworkChangeNotifier r3, int r4) {
        r3.updateCurrentConnectionType(r4);
    }

    static {
    }

    @VisibleForTesting
    protected NetworkChangeNotifier() {
        this.mCurrentConnectionType = 0;
        this.mCurrentConnectionCost = 0;
        this.mNativeChangeNotifiers = new ArrayList();
        this.mConnectionTypeObservers = new org.chromium.base.zzq();
    }

    public static void addConnectionTypeObserver(ConnectionTypeObserver r3) {
        getInstance().addConnectionTypeObserverInternal(r3);
    }

    private void addConnectionTypeObserverInternal(ConnectionTypeObserver r3) {
        this.mConnectionTypeObservers.f(r3);
    }

    private void destroyAutoDetector() {
        NetworkChangeNotifierAutoDetect r3 = this.mAutoDetector;
        if (r3 == null) goto L6;
        r3.destroy();
        this.mAutoDetector = null;
        return;
    }

    @CalledByNative
    @VisibleForTesting
    public static void fakeConnectionCostChanged(int r3) {
        setAutoDetectConnectivityState(false);
        getInstance().notifyObserversOfConnectionCostChange(r3);
    }

    @CalledByNative
    public static void fakeConnectionSubtypeChanged(int r3) {
        setAutoDetectConnectivityState(false);
        getInstance().notifyObserversOfConnectionSubtypeChange(r3);
    }

    @CalledByNative
    public static void fakeDefaultNetwork(long r3, int r4) {
        setAutoDetectConnectivityState(false);
        getInstance().notifyObserversOfConnectionTypeChange(r4, r3);
    }

    @CalledByNative
    public static void fakeNetworkConnected(long r3, int r4) {
        setAutoDetectConnectivityState(false);
        getInstance().notifyObserversOfNetworkConnect(r3, r4);
    }

    @CalledByNative
    public static void fakeNetworkDisconnected(long r3) {
        setAutoDetectConnectivityState(false);
        getInstance().notifyObserversOfNetworkDisconnect(r3);
    }

    @CalledByNative
    public static void fakeNetworkSoonToBeDisconnected(long r3) {
        setAutoDetectConnectivityState(false);
        getInstance().notifyObserversOfNetworkSoonToDisconnect(r3);
    }

    @CalledByNative
    public static void fakePurgeActiveNetworkList(long[] r3) {
        setAutoDetectConnectivityState(false);
        getInstance().notifyObserversToPurgeActiveNetworkList(r3);
    }

    @CalledByNative
    public static void forceConnectivityState(boolean r3) {
        setAutoDetectConnectivityState(false);
        getInstance().forceConnectivityStateInternal(r3);
    }

    private void forceConnectivityStateInternal(boolean r5) {
        int r3 = 0;
        if (this.mCurrentConnectionType != 6) goto L5;
        boolean r4 = false;
    L6:
        if (r4 == r5) goto L11;
        if (true == r5) goto L9;
        r3 = 6;
    L9:
        updateCurrentConnectionType(r3);
        notifyObserversOfConnectionSubtypeChange(!r5 ? 1 : 0);
        return;
    L11:
        return;
    L5:
        r4 = true;
        goto L6
    }

    public static NetworkChangeNotifierAutoDetect getAutoDetectorForTest() {
        return getInstance().mAutoDetector;
    }

    public static NetworkChangeNotifier getInstance() {
        return sInstance;
    }

    @CalledByNative
    public static NetworkChangeNotifier init() {
        if (sInstance != null) goto L6;
        sInstance = new NetworkChangeNotifier();
    L6:
        return sInstance;
    }

    public static boolean isInitialized() {
        if (sInstance == null) goto L6;
        return true;
    L6:
        return false;
    }

    public static boolean isOnline() {
        if (getInstance().getCurrentConnectionType() == 6) goto L6;
        return true;
    L6:
        return false;
    }

    public static void registerToReceiveNotificationsAlways() {
        getInstance().setAutoDetectConnectivityStateInternal(true, new RegistrationPolicyAlwaysRegister());
    }

    public static void removeConnectionTypeObserver(ConnectionTypeObserver r3) {
        getInstance().removeConnectionTypeObserverInternal(r3);
    }

    private void removeConnectionTypeObserverInternal(ConnectionTypeObserver r3) {
        this.mConnectionTypeObservers.h(r3);
    }

    public static void resetInstanceForTests(NetworkChangeNotifier r3) {
        sInstance = r3;
    }

    public static void setAutoDetectConnectivityState(NetworkChangeNotifierAutoDetect.RegistrationPolicy r3) {
        getInstance().setAutoDetectConnectivityStateInternal(true, r3);
    }

    private void setAutoDetectConnectivityStateInternal(boolean r3, NetworkChangeNotifierAutoDetect.RegistrationPolicy r4) {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifier.setAutoDetectConnectivityStateInternal");
        if (r3 == true) goto L5;
        destroyAutoDetector();     // Catch: Throwable -> L7
    L10:
        Trace.endSection();
        return;
    L5:
        if (this.mAutoDetector != null) goto L10;
        NetworkChangeNotifierAutoDetect r5 = new NetworkChangeNotifierAutoDetect(new zzo(this), r4);     // Catch: Throwable -> L7
        this.mAutoDetector = r5;     // Catch: Throwable -> L7
        ConnectivityManagerWrapper.NetworkState r6 = r5.getCurrentNetworkState();     // Catch: Throwable -> L7
        updateCurrentConnectionType(r6.getConnectionType());     // Catch: Throwable -> L7
        updateCurrentConnectionCost(r6.getConnectionCost());     // Catch: Throwable -> L7
        notifyObserversOfConnectionSubtypeChange(r6.getConnectionSubtype());     // Catch: Throwable -> L7
    L7:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L14
    L16:
        throw th;
    L14:
        th = move-exception;
        th.addSuppressed(th);
        goto L16
    }

    @CalledByNative
    public static void setDeriveConnectionTypeFromCapabilities(boolean r3) {
        ConnectivityManagerWrapper.setDeriveConnectionTypeFromCapabilities(r3);
    }

    private void updateCurrentConnectionCost(int r3) {
        this.mCurrentConnectionCost = r3;
        notifyObserversOfConnectionCostChange(r3);
    }

    private void updateCurrentConnectionType(int r3) {
        this.mCurrentConnectionType = r3;
        notifyObserversOfConnectionTypeChange(r3);
    }

    @CalledByNative
    public void addNativeObserver(long r3) {
        this.mNativeChangeNotifiers.add(Long.valueOf(r3));
    }

    @CalledByNative
    public int getCurrentConnectionCost() {
        return this.mCurrentConnectionCost;
    }

    @CalledByNative
    public int getCurrentConnectionSubtype(boolean r3) {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifier.getCurrentConnectionSubtype");
        NetworkChangeNotifierAutoDetect r4 = this.mAutoDetector;     // Catch: Throwable -> L8
        if (r4 != null) goto L6;
        int r5 = 0;
    L11:
        Trace.endSection();
        return r5;
    L6:
        if (r3 == false) goto L10;
        r4.updateCurrentNetworkState();     // Catch: Throwable -> L8
    L10:
        r5 = this.mAutoDetector.getCurrentNetworkState().getConnectionSubtype();     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L15
    L17:
        throw th;
    L15:
        th = move-exception;
        th.addSuppressed(th);
        goto L17
    }

    @CalledByNative
    public int getCurrentConnectionType() {
        return this.mCurrentConnectionType;
    }

    @CalledByNative
    public long getCurrentDefaultNetId() {
        NetworkChangeNotifierAutoDetect r3 = this.mAutoDetector;
        if (r3 != null) goto L7;
        return -1;
    L7:
        return r3.getDefaultNetId();
    }

    @CalledByNative
    public long[] getCurrentNetworksAndTypes() {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifierAutoDetect.getCurrentNetworksAndTypes");
        NetworkChangeNotifierAutoDetect r3 = this.mAutoDetector;     // Catch: Throwable -> L6
        if (r3 != null) goto L8;
        long[] r4 = new long[0];     // Catch: Throwable -> L6
    L9:
        Trace.endSection();
        return r4;
    L8:
        r4 = r3.getNetworksAndTypes();     // Catch: Throwable -> L6
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L13
    L15:
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    }

    void notifyObserversOfConnectionCostChange(int r6) {
        ArrayList<Long> r3 = this.mNativeChangeNotifiers;
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        N.Mg0W7eRL(r3.get(r5).longValue(), r6);
        r5 = r5 + 1;
        goto L3
    }

    void notifyObserversOfConnectionSubtypeChange(int r6) {
        ArrayList<Long> r3 = this.mNativeChangeNotifiers;
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        N.MCEqyWQ0(r3.get(r5).longValue(), r6);
        r5 = r5 + 1;
        goto L3
    }

    void notifyObserversOfConnectionTypeChange(int r3) {
        notifyObserversOfConnectionTypeChange(r3, getCurrentDefaultNetId());
    }

    void notifyObserversOfNetworkConnect(long r6, int r8) {
        ArrayList<Long> r3 = this.mNativeChangeNotifiers;
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        N.MBT1i5cd(r3.get(r5).longValue(), r6, r8);
        r5 = r5 + 1;
        goto L3
    }

    void notifyObserversOfNetworkDisconnect(long r6) {
        ArrayList<Long> r3 = this.mNativeChangeNotifiers;
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        N.MDpuHJTB(r3.get(r5).longValue(), r6);
        r5 = r5 + 1;
        goto L3
    }

    void notifyObserversOfNetworkSoonToDisconnect(long r6) {
        ArrayList<Long> r3 = this.mNativeChangeNotifiers;
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        N.MiJIMrTb(r3.get(r5).longValue(), r6);
        r5 = r5 + 1;
        goto L3
    }

    void notifyObserversToPurgeActiveNetworkList(long[] r6) {
        ArrayList<Long> r3 = this.mNativeChangeNotifiers;
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        N.MpF$179U(r3.get(r5).longValue(), r6);
        r5 = r5 + 1;
        goto L3
    }

    @VisibleForTesting
    public boolean registerDefaultNetworkCallbackFailed() {
        NetworkChangeNotifierAutoDetect r3 = this.mAutoDetector;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.registerDefaultNetworkCallbackFailed();
    }

    @CalledByNative
    public boolean registerNetworkCallbackFailed() {
        NetworkChangeNotifierAutoDetect r3 = this.mAutoDetector;
        if (r3 != null) goto L7;
        return false;
    L7:
        return r3.registerNetworkCallbackFailed();
    }

    @CalledByNative
    public void removeNativeObserver(long r3) {
        this.mNativeChangeNotifiers.remove(Long.valueOf(r3));
    }

    private void notifyObserversOfConnectionTypeChange(int r6, long r7) {
        ArrayList<Long> r3 = this.mNativeChangeNotifiers;
        int r4 = r3.size();
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        N.MbPIImnU(r3.get(r5).longValue(), r6, r7);
        r5 = r5 + 1;
        goto L3
    L5:
        Iterator r8 = this.mConnectionTypeObservers.iterator();
    L7:
        if (r8.hasNext() == false) goto L9;
        ((ConnectionTypeObserver) r8.next()).onConnectionTypeChanged(r6);
        goto L7
    }

    public static void resetInstanceForTests() {
        sInstance = new NetworkChangeNotifier();
    }

    @CalledByNative
    public static void setAutoDetectConnectivityState(boolean r3) {
        getInstance().setAutoDetectConnectivityStateInternal(r3, new RegistrationPolicyApplicationStatus());
    }
}
