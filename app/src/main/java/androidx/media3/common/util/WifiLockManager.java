package androidx.media3.common.util;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.Looper;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class WifiLockManager {
    private static final String TAG = "WifiLockManager";
    private static final int UNREACTIVE_WIFILOCK_HANDLER_RELEASE_DELAY_MS = 1000;
    private static final String WIFI_LOCK_TAG = "ExoPlayer:WifiLockManager";
    private boolean enabled;
    private final HandlerWrapper mainHandler;
    private boolean stayAwake;
    private final HandlerWrapper wifiLockHandler;
    private final WifiLockManagerInternal wifiLockManagerInternal;

    private static final class WifiLockManagerInternal {
        private final Context applicationContext;
        private WifiManager.WifiLock wifiLock;

        public WifiLockManagerInternal(Context r3) {
            this.applicationContext = r3;
        }

        public static /* synthetic */ void a(WifiLockManagerInternal r3, AtomicBoolean r4) {
            r3.forceReleaseWifiLockInternal(r4);
        }

        static /* synthetic */ void access$100(WifiLockManagerInternal r3, AtomicBoolean r4) {
            r3.forceReleaseWifiLock(r4);
        }

        private void forceReleaseWifiLock(final AtomicBoolean r3) {
            if (r3.get() == false) goto L6;
            new Thread(new g0(this, r3), WifiLockManager.WIFI_LOCK_TAG).start();
            return;
        }

        private synchronized void forceReleaseWifiLockInternal(AtomicBoolean r3) {
            monitor-enter(this);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (r3.get() == false) goto L11;
            WifiManager.WifiLock r4 = this.wifiLock;     // Catch: Throwable -> L9
            if (r4 == null) goto L11;
            r4.release();     // Catch: Throwable -> L9
        L11:
            monitor-exit(this);
        }

        public void updateWifiLock(boolean r4, boolean r5) {
            if (r4 == false) goto L15;
            if (this.wifiLock != null) goto L15;
            if (this.applicationContext.checkSelfPermission("android.permission.WAKE_LOCK") == 0) goto L9;
            Log.w(WifiLockManager.TAG, "WAKE_LOCK permission not granted, can't acquire wake lock for playback");
            return;
        L9:
            WifiManager r3 = (WifiManager) this.applicationContext.getApplicationContext().getSystemService("wifi");
            if (r3 != null) goto L13;
            Log.w(WifiLockManager.TAG, "WifiManager is null, therefore not creating the WifiLock.");
            return;
        L13:
            WifiManager.WifiLock r6 = r3.createWifiLock(3, WifiLockManager.WIFI_LOCK_TAG);
            this.wifiLock = r6;
            r6.setReferenceCounted(false);
        L15:
            if (this.wifiLock != null) goto L18;
            return;
        L18:
            if (WifiLockManager.access$000(r4, r5) == false) goto L21;
            this.wifiLock.acquire();
            return;
        L21:
            this.wifiLock.release();
        }
    }

    public WifiLockManager(Context r3, Looper r4, Clock r5) {
        this.wifiLockManagerInternal = new WifiLockManagerInternal(r3.getApplicationContext());
        this.wifiLockHandler = r5.createHandler(r4, null);
        this.mainHandler = r5.createHandler(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(WifiLockManager r3, AtomicBoolean r4, boolean r5, boolean r6) {
        r3.getClass();
        r4.set(false);
        r3.wifiLockManagerInternal.updateWifiLock(r5, r6);
    }

    static /* synthetic */ boolean access$000(boolean r3, boolean r4) {
        return shouldAcquireWifilock(r3, r4);
    }

    public static /* synthetic */ void b(WifiLockManager r3, AtomicBoolean r4) {
        WifiLockManagerInternal.access$100(r3.wifiLockManagerInternal, r4);
    }

    public static /* synthetic */ void c(WifiLockManager r3, boolean r4, boolean r5) {
        r3.wifiLockManagerInternal.updateWifiLock(r4, r5);
    }

    private void postUpdateWifiLock(final boolean r6, final boolean r7) {
        if (shouldAcquireWifilock(r6, r7) == false) goto L6;
        this.wifiLockHandler.post(new d0(this, r6, r7));
        return;
    L6:
        final AtomicBoolean r3 = new AtomicBoolean(true);
        this.mainHandler.postDelayed(new e0(this, r3), 1000);
        this.wifiLockHandler.post(new f0(this, r3, r6, r7));
    }

    private static boolean shouldAcquireWifilock(boolean r3, boolean r4) {
        if (r3 == false) goto L6;
        if (r4 == false) goto L8;
        return true;
    L8:
        return false;
    L6:
        return false;
    }

    public void setEnabled(boolean r3) {
        if (this.enabled != r3) goto L5;
        return;
    L5:
        this.enabled = r3;
        postUpdateWifiLock(r3, this.stayAwake);
    }

    public void setStayAwake(boolean r3) {
        if (this.stayAwake == r3) goto L10;
        this.stayAwake = r3;
        if (this.enabled == false) goto L9;
        postUpdateWifiLock(true, r3);
        return;
    L9:
        return;
    }
}
