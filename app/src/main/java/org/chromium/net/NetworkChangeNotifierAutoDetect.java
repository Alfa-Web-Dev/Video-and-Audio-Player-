package org.chromium.net;

import android.annotation.SuppressLint;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Trace;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
@SuppressLint({"NewApi"})
public class NetworkChangeNotifierAutoDetect extends BroadcastReceiver {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private static final String TAG = "NetworkChangeNotifierAutoDetect";
    private ConnectivityManagerWrapper mConnectivityManagerWrapper;
    private ConnectivityManager.NetworkCallback mDefaultNetworkCallback;
    private boolean mDefaultNetworkCallbackRegistered;
    private final Handler mHandler;
    private boolean mIgnoreNextBroadcast;
    private final NetworkConnectivityIntentFilter mIntentFilter;
    private final Looper mLooper;
    private final zzx mNetworkCallback;
    private boolean mNetworkCallbackRegistered;
    private final NetworkRequest mNetworkRequest;
    private ConnectivityManagerWrapper.NetworkState mNetworkState;
    private final Observer mObserver;
    private boolean mRegisterDefaultNetworkCallbackFailed;
    private boolean mRegisterNetworkCallbackFailed;
    private boolean mRegistered;
    private final RegistrationPolicy mRegistrationPolicy;
    private boolean mShouldSignalObserver;
    private zzy mWifiManagerDelegate;

    private static class NetworkConnectivityIntentFilter extends IntentFilter {
        NetworkConnectivityIntentFilter() {
            addAction("android.net.conn.CONNECTIVITY_CHANGE");
        }
    }

    public interface Observer {
        void onConnectionCostChanged(int r3);

        void onConnectionSubtypeChanged(int r3);

        void onConnectionTypeChanged(int r3);

        void onNetworkConnect(long r3, int r4);

        void onNetworkDisconnect(long r3);

        void onNetworkSoonToDisconnect(long r3);

        void purgeActiveNetworkList(long[] r3);
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RegisterResult {
        public static final int COUNT = 8;
        public static final int FAILURE_ILLEGAL_ARGUMENT = 6;
        public static final int FAILURE_OTHER_RUNTIME_EXCEPTION = 7;
        public static final int FAILURE_SECURITY_EXCEPTION = 4;
        public static final int FAILURE_TOO_MANY_REQUESTS = 5;
        public static final int SUCCESS_INITIAL = 0;
        public static final int SUCCESS_INITIAL_SECURITY_RETRY = 1;
        public static final int SUCCESS_SELF_HEAL = 2;
        public static final int SUCCESS_SELF_HEAL_SECURITY_RETRY = 3;
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface RegistrationExceptionCategory {
        public static final int COUNT = 5;
        public static final int ILLEGAL_ARGUMENT_EXCEPTION = 2;
        public static final int ILLEGAL_STATE_EXCEPTION = 3;
        public static final int OTHER_RUNTIME_EXCEPTION = 4;
        public static final int SECURITY_EXCEPTION = 0;
        public static final int TOO_MANY_REQUESTS_EXCEPTION = 1;
    }

    public static abstract class RegistrationPolicy {
        static final /* synthetic */ boolean $assertionsDisabled = false;
        private NetworkChangeNotifierAutoDetect mNotifier;

        static {
        }

        public RegistrationPolicy() {
        }

        protected abstract void destroy();

        protected void init(NetworkChangeNotifierAutoDetect r3) {
            this.mNotifier = r3;
        }

        protected final boolean isRegistrationFailed() {
            NetworkChangeNotifierAutoDetect r3 = this.mNotifier;
            if (r3 != null) goto L6;
            return false;
        L6:
            if (r3.registerDefaultNetworkCallbackFailed() == false) goto L8;
            return true;
        L8:
            if (this.mNotifier.registerNetworkCallbackFailed() == true) goto L13;
            return false;
        L13:
            return true;
        }

        protected final void register() {
            this.mNotifier.register();
        }

        protected final void unregister() {
            this.mNotifier.unregister();
        }
    }

    @Retention(RetentionPolicy.SOURCE)
    public @interface SelfHealResult {
        public static final int COUNT = 2;
        public static final int FAILED = 1;
        public static final int RECOVERED = 0;
    }

    public static /* synthetic */ void $r8$lambda$JdqGSvB1uSe9Mo1ddYVqGPku3RY(NetworkChangeNotifierAutoDetect r3, zzy r4) {
        r3.lambda$setWifiManagerDelegateForTests$0(r4);
    }

    public static /* synthetic */ void $r8$lambda$OOy97_eO0TEROR6VMI7jDYVRQxE(NetworkChangeNotifierAutoDetect r3, ConnectivityManager.NetworkCallback r4) {
        r3.lambda$simulatePreAndroid28ForTesting$0(r4);
    }

    public static /* synthetic */ void $r8$lambda$y3ADpttSdslJc3amyg5PVroL5lw(NetworkChangeNotifierAutoDetect r3, Runnable r4) {
        r3.lambda$runOnThread$0(r4);
    }

    /* JADX INFO: renamed from: $r8$lambda$zPg7juDG-tvlYpep-ikm6TTIAZE, reason: not valid java name */
    public static /* synthetic */ void m448$r8$lambda$zPg7juDGtvlYpepikm6TTIAZE(NetworkChangeNotifierAutoDetect r3, ConnectivityManagerWrapper r4) {
        r3.lambda$setConnectivityManagerWrapperForTests$0(r4);
    }

    /* JADX INFO: renamed from: -$$Nest$fgetmConnectivityManagerWrapper, reason: not valid java name */
    static /* bridge */ /* synthetic */ ConnectivityManagerWrapper m449$$Nest$fgetmConnectivityManagerWrapper(NetworkChangeNotifierAutoDetect r3) {
        return r3.mConnectivityManagerWrapper;
    }

    /* JADX INFO: renamed from: -$$Nest$fgetmIgnoreNextBroadcast, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m450$$Nest$fgetmIgnoreNextBroadcast(NetworkChangeNotifierAutoDetect r3) {
        return r3.mIgnoreNextBroadcast;
    }

    /* JADX INFO: renamed from: -$$Nest$fgetmObserver, reason: not valid java name */
    static /* bridge */ /* synthetic */ Observer m451$$Nest$fgetmObserver(NetworkChangeNotifierAutoDetect r3) {
        return r3.mObserver;
    }

    /* JADX INFO: renamed from: -$$Nest$fgetmRegistered, reason: not valid java name */
    static /* bridge */ /* synthetic */ boolean m452$$Nest$fgetmRegistered(NetworkChangeNotifierAutoDetect r3) {
        return r3.mRegistered;
    }

    /* JADX INFO: renamed from: -$$Nest$fputmIgnoreNextBroadcast, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m453$$Nest$fputmIgnoreNextBroadcast(NetworkChangeNotifierAutoDetect r3, boolean r4) {
        r3.mIgnoreNextBroadcast = r4;
    }

    /* JADX INFO: renamed from: -$$Nest$mconnectionTypeChanged, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m454$$Nest$mconnectionTypeChanged(NetworkChangeNotifierAutoDetect r3) {
        r3.connectionTypeChanged();
    }

    /* JADX INFO: renamed from: -$$Nest$mconnectionTypeChangedTo, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m455$$Nest$mconnectionTypeChangedTo(NetworkChangeNotifierAutoDetect r3, ConnectivityManagerWrapper.NetworkState r4) {
        r3.connectionTypeChangedTo(r4);
    }

    /* JADX INFO: renamed from: -$$Nest$mrunOnThread, reason: not valid java name */
    static /* bridge */ /* synthetic */ void m456$$Nest$mrunOnThread(NetworkChangeNotifierAutoDetect r3, Runnable r4) {
        r3.runOnThread(r4);
    }

    static {
    }

    public NetworkChangeNotifierAutoDetect(Observer r3, RegistrationPolicy r4) {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifierAutoDetect.constructor");
        Looper r5 = Looper.myLooper();     // Catch: Throwable -> L6
        this.mLooper = r5;     // Catch: Throwable -> L6
        this.mHandler = new Handler(r5);     // Catch: Throwable -> L6
        this.mObserver = r3;     // Catch: Throwable -> L6
        this.mConnectivityManagerWrapper = new ConnectivityManagerWrapper(org.chromium.base.zze.a());     // Catch: Throwable -> L6
        this.mNetworkCallback = new zzx(this, null);     // Catch: Throwable -> L6
        this.mNetworkRequest = new NetworkRequest.Builder().addCapability(12).removeCapability(15).build();     // Catch: Throwable -> L6
        this.mDefaultNetworkCallback = createDefaultNetworkCallback();     // Catch: Throwable -> L6
        updateCurrentNetworkState();     // Catch: Throwable -> L6
        this.mIntentFilter = new NetworkConnectivityIntentFilter();     // Catch: Throwable -> L6
        this.mIgnoreNextBroadcast = false;     // Catch: Throwable -> L6
        this.mShouldSignalObserver = false;     // Catch: Throwable -> L6
        this.mRegistrationPolicy = r4;     // Catch: Throwable -> L6
        r4.init(this);     // Catch: Throwable -> L6
        this.mShouldSignalObserver = true;     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    private void assertOnThread() {
    }

    private void connectionTypeChanged() {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifierAutoDetect.connectionTypeChanged");
        connectionTypeChangedTo(this.mConnectivityManagerWrapper.getNetworkState(this.mWifiManagerDelegate));     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    private void connectionTypeChangedTo(ConnectivityManagerWrapper.NetworkState r3) {
        if (r3.getConnectionType() == this.mNetworkState.getConnectionType()) goto L5;
    L10:
        this.mObserver.onConnectionTypeChanged(r3.getConnectionType());
    L12:
        if (r3.getConnectionType() == this.mNetworkState.getConnectionType()) goto L14;
    L15:
        this.mObserver.onConnectionSubtypeChanged(r3.getConnectionSubtype());
    L17:
        if (r3.getConnectionCost() == this.mNetworkState.getConnectionCost()) goto L19;
        this.mObserver.onConnectionCostChanged(r3.getConnectionCost());
    L19:
        this.mNetworkState = r3;
        return;
    L14:
        if (r3.getConnectionSubtype() == this.mNetworkState.getConnectionSubtype()) goto L17;
    L5:
        if (r3.getNetworkIdentifier().equals(this.mNetworkState.getNetworkIdentifier()) == false) goto L10;
        if (r3.isPrivateDnsActive() != this.mNetworkState.isPrivateDnsActive()) goto L10;
        if (r3.getPrivateDnsServerName().equals(this.mNetworkState.getPrivateDnsServerName()) == true) goto L12;
        goto L10
    }

    private ConnectivityManager.NetworkCallback createDefaultNetworkCallback() {
        int r3 = Build.VERSION.SDK_INT;
        NetworkChangeNotifierAutoDetectIA r4 = null;
        if (r3 < 30) goto L7;
        return new zzq(this, r4);
    L7:
        if (r3 >= 28) goto L9;
        return null;
    L9:
        return new zzr(this, r4);
    }

    static Network[] getAllNetworksFiltered(ConnectivityManagerWrapper r7, Network r8) {
        Network[] r3 = r7.getAllNetworksUnfiltered();
        int r4 = r3.length;
        int r5 = 0;
        int r6 = 0;
    L3:
        if (r5 >= r4) goto L20;
        Network r9 = r3[r5];
        if (r9.equals(r8) == true) goto L18;
        zzn r10 = r7.getNetworkCapabilities(r9);
        if (r10 == null) goto L18;
        if (r10.b(12) == false) goto L18;
        if (r10.c(4) == true) goto L13;
        r3[r6] = r9;
        r6 = r6 + 1;
        goto L18
    L13:
        if (r7.vpnAccessible(r9) == false) goto L18;
        return new Network[]{r9};
    L18:
        r5 = r5 + 1;
        goto L3
    L20:
        return (Network[]) Arrays.copyOf(r3, r6);
    }

    private static int getFailureResult(RuntimeException r3) {
        if ((r3 instanceof SecurityException) == false) goto L7;
        return 4;
    L7:
        if (isTooManyRequestsException(r3) == false) goto L11;
        return 5;
    L11:
        if ((r3 instanceof IllegalArgumentException) == false) goto L14;
        return 6;
    L14:
        return 7;
    }

    private static int getSuccessResult(boolean r3, int r4) {
        if (r3 == false) goto L8;
        if (r4 != 0) goto L6;
        return 2;
    L6:
        return 3;
    L8:
        if (r4 != 0) goto L11;
        return 0;
    L11:
        return 1;
    }

    private static boolean isTooManyRequestsException(RuntimeException r3) {
        if (r3.getClass().getSimpleName().equals("TooManyRequestsException") == false) goto L5;
        return true;
    L5:
        String r4 = r3.getMessage();
        if (r4 != null) goto L8;
        return false;
    L8:
        if (r4.contains("used up all available NetworkRequests") == false) goto L12;
        return true;
    L12:
        return false;
    }

    private /* synthetic */ void lambda$runOnThread$0(Runnable r3) {
        if (this.mRegistered == false) goto L6;
        r3.run();
        return;
    }

    private /* synthetic */ void lambda$setConnectivityManagerWrapperForTests$0(ConnectivityManagerWrapper r3) {
        this.mConnectivityManagerWrapper = r3;
    }

    private /* synthetic */ void lambda$setWifiManagerDelegateForTests$0(zzy r3) {
        this.mWifiManagerDelegate = r3;
    }

    private /* synthetic */ void lambda$simulatePreAndroid28ForTesting$0(ConnectivityManager.NetworkCallback r3) {
        this.mDefaultNetworkCallback = r3;
    }

    private boolean onThread() {
        if (this.mLooper != Looper.myLooper()) goto L6;
        return true;
    L6:
        return false;
    }

    private void purgeActiveNetworkList() {
        if (this.mShouldSignalObserver == true) goto L5;
        return;
    L5:
        Network[] r3 = getAllNetworksFiltered(this.mConnectivityManagerWrapper, null);
        long[] r4 = new long[r3.length];
        int r5 = 0;
    L7:
        if (r5 >= r3.length) goto L9;
        r4[r5] = ConnectivityManagerWrapper.networkToNetId(r3[r5]);
        r5 = r5 + 1;
        goto L7
    L9:
        this.mObserver.purgeActiveNetworkList(r4);
    }

    private static void recordRegistrationException(RuntimeException r3) {
        if ((r3 instanceof SecurityException) == false) goto L6;
        int r4 = 0;
    L15:
        org.chromium.net.internal.zzc.c("Net.Android.NetworkChangeNotifier.RegistrationException", r4, 5);
        return;
    L6:
        if (isTooManyRequestsException(r3) == false) goto L9;
        r4 = 1;
        goto L15
    L9:
        if ((r3 instanceof IllegalArgumentException) == false) goto L12;
        r4 = 2;
        goto L15
    L12:
        if ((r3 instanceof IllegalStateException) == false) goto L14;
        r4 = 3;
        goto L15
    L14:
        r4 = 4;
        goto L15
    }

    private static void recordRegistrationFailure(String r3, RuntimeException r4) {
        org.chromium.net.internal.zzc.c(r3, getFailureResult(r4), 8);
        recordRegistrationException(r4);
    }

    private boolean registerDefaultNetworkCallback(boolean r9) {
        if (this.mDefaultNetworkCallback == null) goto L18;
        int r3 = 0;
    L20:
        this.mConnectivityManagerWrapper.registerDefaultNetworkCallback(this.mDefaultNetworkCallback, this.mHandler);     // Catch: RuntimeException -> L8 SecurityException -> L10
        org.chromium.net.internal.zzc.c("Net.Android.NetworkChangeNotifier.RegisterDefaultNetworkCallbackResult", getSuccessResult(r9, r3), 8);     // Catch: RuntimeException -> L8 SecurityException -> L10
        this.mRegisterDefaultNetworkCallbackFailed = false;     // Catch: RuntimeException -> L8 SecurityException -> L10
    L7:
        return true;
    L10:
        e = move-exception;
        if (r3 != 0) goto L15;
        Log.w("cn_".concat(String.valueOf(TAG)), "Failed to register default network callback, retrying once", e);
        r3 = 1;
        goto L20
    L15:
        Log.w("cn_".concat(String.valueOf(TAG)), "Retry failed to register default network callback", e);
        e = e;
    L16:
        this.mRegisterDefaultNetworkCallbackFailed = true;
        recordRegistrationFailure("Net.Android.NetworkChangeNotifier.RegisterDefaultNetworkCallbackResult", e);
        return false;
    L8:
        e = e;
        Log.w("cn_".concat(String.valueOf(TAG)), "Failed to register default network callback", e);
        goto L16
    L18:
        this.mRegisterDefaultNetworkCallbackFailed = false;
        return false;
    }

    private boolean registerNetworkCallback(boolean r11) {
        zzx r3 = this.mNetworkCallback;
        if (r3 != null) goto L6;
        this.mRegisterNetworkCallbackFailed = false;
        return false;
    L6:
        r3.a();
        RuntimeException e3 = null;
        int r4 = 0;
    L24:
        this.mConnectivityManagerWrapper.registerNetworkCallback(this.mNetworkRequest, this.mNetworkCallback, this.mHandler);     // Catch: RuntimeException -> L10 SecurityException -> L12
        org.chromium.net.internal.zzc.c("Net.Android.NetworkChangeNotifier.RegisterNetworkCallbackResult", getSuccessResult(r11, r4), 8);     // Catch: RuntimeException -> L10 SecurityException -> L12
        this.mRegisterNetworkCallbackFailed = false;     // Catch: RuntimeException -> L10 SecurityException -> L12
    L9:
        boolean r12 = true;
    L19:
        if (r12 == true) goto L22;
        this.mRegisterNetworkCallbackFailed = true;
        recordRegistrationFailure("Net.Android.NetworkChangeNotifier.RegisterNetworkCallbackResult", e3);
        return false;
    L22:
        purgeActiveNetworkList();
        return true;
    L12:
        e3 = e;
        if (r4 != 0) goto L18;
        Log.w("cn_".concat(String.valueOf(TAG)), "Failed to register network callback, retrying once", e3);
        r4 = 1;
        goto L24
    L18:
        Log.w("cn_".concat(String.valueOf(TAG)), "Retry failed to register network callback", e3);
    L15:
        r12 = false;
    L10:
        e = move-exception;
        e3 = e;
        Log.w("cn_".concat(String.valueOf(TAG)), "Failed to register network callback", e3);
        goto L15
    }

    private void retryFailedRegistrations() {
        if (registerDefaultNetworkCallbackFailed() == false) goto L9;
        boolean r3 = registerDefaultNetworkCallback(true);
        this.mDefaultNetworkCallbackRegistered = r3;
        if (r3 == false) goto L7;
        org.chromium.base.zze.a().unregisterReceiver(this);
    L7:
        org.chromium.net.internal.zzc.c("Net.Android.NetworkChangeNotifier.SelfHealDefaultNetworkResult", !this.mDefaultNetworkCallbackRegistered ? 1 : 0, 2);
    L9:
        if (registerNetworkCallbackFailed() == false) goto L12;
        boolean r4 = registerNetworkCallback(true);
        this.mNetworkCallbackRegistered = r4;
        org.chromium.net.internal.zzc.c("Net.Android.NetworkChangeNotifier.SelfHealNetworkResult", !r4 ? 1 : 0, 2);
        return;
    }

    private void runOnThread(final Runnable r3) {
        if (onThread() == false) goto L6;
        r3.run();
        return;
    L6:
        this.mHandler.post(new NetworkChangeNotifierAutoDetect$$ExternalSyntheticLambda1(this, r3));
    }

    public void destroy() {
        this.mRegistrationPolicy.destroy();
        unregister();
    }

    public ConnectivityManagerWrapper.NetworkState getCurrentNetworkState() {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifierAutoDetect.getCurrentNetworkState");
        ConnectivityManagerWrapper.NetworkState r3 = this.mNetworkState;     // Catch: Throwable -> L6
        Trace.endSection();
        return r3;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }

    public long getDefaultNetId() {
        Network r3 = getDefaultNetwork();
        if (r3 != null) goto L7;
        return -1;
    L7:
        return ConnectivityManagerWrapper.networkToNetId(r3);
    }

    public Network getDefaultNetwork() {
        return this.mConnectivityManagerWrapper.getDefaultNetwork();
    }

    public long[] getNetworksAndTypes() {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifierAutoDetect.getNetworksAndTypes");
        Network[] r3 = getAllNetworksFiltered(this.mConnectivityManagerWrapper, null);     // Catch: Throwable -> L7
        int r4 = r3.length;     // Catch: Throwable -> L7
        long[] r5 = new long[r4 + r4];     // Catch: Throwable -> L7
        int r6 = 0;
        int r7 = 0;
    L4:
        if (r6 >= r4) goto L9;
        Network r8 = r3[r6];     // Catch: Throwable -> L7
        int r9 = r7 + 1;     // Catch: Throwable -> L7
        r5[r7] = ConnectivityManagerWrapper.networkToNetId(r8);     // Catch: Throwable -> L7
        r7 = r7 + 2;     // Catch: Throwable -> L7
        r5[r9] = this.mConnectivityManagerWrapper.getConnectionType(r8);     // Catch: Throwable -> L7
        r6 = r6 + 1;
        goto L4
    L9:
        Trace.endSection();
        return r5;
    L7:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L13
    L15:
        throw th;
    L13:
        th = move-exception;
        th.addSuppressed(th);
        goto L15
    }

    public Network[] getNetworksForTesting() {
        return getAllNetworksFiltered(this.mConnectivityManagerWrapper, null);
    }

    @VisibleForTesting
    RegistrationPolicy getRegistrationPolicy() {
        return this.mRegistrationPolicy;
    }

    boolean isReceiverRegisteredForTesting() {
        return this.mRegistered;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context r3, Intent r4) {
        runOnThread(new zzp(this));
    }

    public void register() {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifierAutoDetect.register");
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L23
    L25:
        throw th;
    L23:
        th = move-exception;
        th.addSuppressed(th);
        goto L25
    L4:
        if (this.mRegistered == false) goto L9;
        retryFailedRegistrations();     // Catch: Throwable -> L6
        connectionTypeChanged();     // Catch: Throwable -> L6
    L19:
        Trace.endSection();
        return;
    L9:
        if (this.mShouldSignalObserver == false) goto L11;
        connectionTypeChanged();     // Catch: Throwable -> L6
    L11:
        boolean r3 = registerDefaultNetworkCallback(false);     // Catch: Throwable -> L6
        this.mDefaultNetworkCallbackRegistered = r3;     // Catch: Throwable -> L6
        if (r3 == false) goto L14;
    L18:
        this.mRegistered = true;     // Catch: Throwable -> L6
        this.mNetworkCallbackRegistered = registerNetworkCallback(false);     // Catch: Throwable -> L6
        goto L19
    L14:
        if (org.chromium.base.zze.c(org.chromium.base.zze.a(), this, this.mIntentFilter) == null) goto L16;
        boolean r4 = true;
    L17:
        this.mIgnoreNextBroadcast = r4;     // Catch: Throwable -> L6
        goto L18
    L16:
        r4 = false;
        goto L17
    }

    public boolean registerDefaultNetworkCallbackFailed() {
        if (this.mDefaultNetworkCallback != null) goto L5;
        return false;
    L5:
        if (this.mRegisterDefaultNetworkCallbackFailed == false) goto L10;
        return true;
    L10:
        return false;
    }

    public boolean registerNetworkCallbackFailed() {
        if (this.mNetworkCallback != null) goto L5;
        return false;
    L5:
        if (this.mRegisterNetworkCallbackFailed == false) goto L10;
        return true;
    L10:
        return false;
    }

    void setConnectivityManagerWrapperForTests(ConnectivityManagerWrapper r3) {
        this.mConnectivityManagerWrapper = r3;
    }

    void setWifiManagerDelegateForTests(zzy r3) {
        this.mWifiManagerDelegate = r3;
    }

    void simulatePreAndroid28ForTesting() {
        this.mDefaultNetworkCallback = null;
    }

    public void unregister() {
        if (this.mRegistered == true) goto L5;
        return;
    L5:
        this.mRegistered = false;
        if (this.mNetworkCallbackRegistered == false) goto L9;
        this.mConnectivityManagerWrapper.unregisterNetworkCallback(this.mNetworkCallback);
        this.mNetworkCallbackRegistered = false;
    L9:
        if (this.mDefaultNetworkCallbackRegistered == false) goto L12;
        this.mConnectivityManagerWrapper.unregisterNetworkCallback(this.mDefaultNetworkCallback);
        this.mDefaultNetworkCallbackRegistered = false;
        return;
    L12:
        org.chromium.base.zze.a().unregisterReceiver(this);
    }

    public void updateCurrentNetworkState() {
        org.chromium.net.internal.zzd.b("NetworkChangeNotifierAutoDetect.updateCurrentNetworkState");
        this.mNetworkState = this.mConnectivityManagerWrapper.getNetworkState(this.mWifiManagerDelegate);     // Catch: Throwable -> L6
        Trace.endSection();
        return;
    L6:
        th = move-exception;
        Trace.endSection();     // Catch: Throwable -> L9
    L11:
        throw th;
    L9:
        th = move-exception;
        th.addSuppressed(th);
        goto L11
    }
}
