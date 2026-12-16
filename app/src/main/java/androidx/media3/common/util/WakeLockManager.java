package androidx.media3.common.util;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Looper;
import android.os.PowerManager;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class WakeLockManager {
    private static final String TAG = "WakeLockManager";
    private static final int UNREACTIVE_WAKELOCK_HANDLER_RELEASE_DELAY_MS = 1000;
    private static final String WAKE_LOCK_TAG = "ExoPlayer:WakeLockManager";
    private boolean enabled;
    private final HandlerWrapper mainHandler;
    private boolean stayAwake;
    private final HandlerWrapper wakeLockHandler;
    private final WakeLockManagerInternal wakeLockManagerInternal;

    private static final class WakeLockManagerInternal {
        private final Context applicationContext;
        private PowerManager.WakeLock wakeLock;

        public WakeLockManagerInternal(Context r3) {
            this.applicationContext = r3;
        }

        public static /* synthetic */ void a(WakeLockManagerInternal r3, AtomicBoolean r4) {
            r3.forceReleaseWakeLockInternal(r4);
        }

        static /* synthetic */ void access$100(WakeLockManagerInternal r3, boolean r4, boolean r5) {
            r3.updateWakeLock(r4, r5);
        }

        static /* synthetic */ void access$200(WakeLockManagerInternal r3, AtomicBoolean r4) {
            r3.forceReleaseWakeLock(r4);
        }

        private void forceReleaseWakeLock(final AtomicBoolean r3) {
            if (r3.get() == false) goto L6;
            new Thread(new c0(this, r3), WakeLockManager.WAKE_LOCK_TAG).start();
            return;
        }

        private synchronized void forceReleaseWakeLockInternal(AtomicBoolean r3) {
            monitor-enter(this);
        L9:
            th = move-exception;
            throw th;
        L4:
            if (r3.get() == false) goto L11;
            PowerManager.WakeLock r4 = this.wakeLock;     // Catch: Throwable -> L9
            if (r4 == null) goto L11;
            r4.release();     // Catch: Throwable -> L9
        L11:
            monitor-exit(this);
        }

        @SuppressLint({"WakelockTimeout"})
        private synchronized void updateWakeLock(boolean r4, boolean r5) {
            monitor-enter(this);
            if (r4 == false) goto L20;
        L11:
            th = move-exception;
            throw th;
        L5:
            if (this.wakeLock != null) goto L20;
            if (this.applicationContext.checkSelfPermission("android.permission.WAKE_LOCK") == 0) goto L13;
            Log.w(WakeLockManager.TAG, "WAKE_LOCK permission not granted, can't acquire wake lock for playback");     // Catch: Throwable -> L11
            monitor-exit(this);
            return;
        L13:
            PowerManager r3 = (PowerManager) this.applicationContext.getSystemService("power");     // Catch: Throwable -> L11
            if (r3 != null) goto L18;
            Log.w(WakeLockManager.TAG, "PowerManager is null, therefore not creating the WakeLock.");     // Catch: Throwable -> L11
            monitor-exit(this);
            return;
        L18:
            PowerManager.WakeLock r6 = r3.newWakeLock(1, WakeLockManager.WAKE_LOCK_TAG);     // Catch: Throwable -> L11
            this.wakeLock = r6;     // Catch: Throwable -> L11
            r6.setReferenceCounted(false);     // Catch: Throwable -> L11
        L20:
            if (this.wakeLock != null) goto L24;
            monitor-exit(this);
            return;
        L24:
            if (WakeLockManager.access$000(r4, r5) == false) goto L26;
            this.wakeLock.acquire();     // Catch: Throwable -> L11
        L27:
            monitor-exit(this);
            return;
        L26:
            this.wakeLock.release();     // Catch: Throwable -> L11
            goto L27
        }
    }

    public WakeLockManager(Context r3, Looper r4, Clock r5) {
        this.wakeLockManagerInternal = new WakeLockManagerInternal(r3.getApplicationContext());
        this.wakeLockHandler = r5.createHandler(r4, null);
        this.mainHandler = r5.createHandler(Looper.getMainLooper(), null);
    }

    public static /* synthetic */ void a(WakeLockManager r3, AtomicBoolean r4, boolean r5, boolean r6) {
        r3.getClass();
        r4.set(false);
        WakeLockManagerInternal.access$100(r3.wakeLockManagerInternal, r5, r6);
    }

    static /* synthetic */ boolean access$000(boolean r3, boolean r4) {
        return shouldAcquireWakelock(r3, r4);
    }

    public static /* synthetic */ void b(WakeLockManager r3, AtomicBoolean r4) {
        WakeLockManagerInternal.access$200(r3.wakeLockManagerInternal, r4);
    }

    public static /* synthetic */ void c(WakeLockManager r3, boolean r4, boolean r5) {
        WakeLockManagerInternal.access$100(r3.wakeLockManagerInternal, r4, r5);
    }

    private void postUpdateWakeLock(final boolean r6, final boolean r7) {
        if (shouldAcquireWakelock(r6, r7) == false) goto L6;
        this.wakeLockHandler.post(new z(this, r6, r7));
        return;
    L6:
        final AtomicBoolean r3 = new AtomicBoolean(true);
        this.mainHandler.postDelayed(new a0(this, r3), 1000);
        this.wakeLockHandler.post(new b0(this, r3, r6, r7));
    }

    private static boolean shouldAcquireWakelock(boolean r3, boolean r4) {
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
        postUpdateWakeLock(r3, this.stayAwake);
    }

    public void setStayAwake(boolean r3) {
        if (this.stayAwake == r3) goto L10;
        this.stayAwake = r3;
        if (this.enabled == false) goto L9;
        postUpdateWakeLock(true, r3);
        return;
    L9:
        return;
    }
}
