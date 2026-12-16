package androidx.legacy.content;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import android.util.Log;
import android.util.SparseArray;

/* JADX INFO: loaded from: classes2.dex */
@Deprecated
public abstract class WakefulBroadcastReceiver extends BroadcastReceiver {
    private static final String EXTRA_WAKE_LOCK_ID = "androidx.contentpager.content.wakelockid";
    private static int mNextId;
    private static final SparseArray<PowerManager.WakeLock> sActiveWakeLocks = null;

    static {
        sActiveWakeLocks = new SparseArray();
        mNextId = 1;
    }

    public WakefulBroadcastReceiver() {
    }

    public static boolean completeWakefulIntent(Intent r5) {
        int r6 = r5.getIntExtra(EXTRA_WAKE_LOCK_ID, 0);
        if (r6 != 0) goto L5;
        return false;
    L5:
        SparseArray<PowerManager.WakeLock> r3 = sActiveWakeLocks;
        monitor-enter(r3);
        PowerManager.WakeLock r4 = r3.get(r6);     // Catch: Throwable -> L12
        if (r4 == null) goto L14;
        r4.release();     // Catch: Throwable -> L12
        r3.remove(r6);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        return true;
    L14:
        Log.w("WakefulBroadcastReceiv.", "No active wake lock id #" + r6);     // Catch: Throwable -> L12
        monitor-exit(r3);     // Catch: Throwable -> L12
        return true;
    L12:
        th = move-exception;
        throw th;
    }

    public static ComponentName startWakefulService(Context r5, Intent r6) {
        SparseArray<PowerManager.WakeLock> r3 = sActiveWakeLocks;
        monitor-enter(r3);
        int r4 = mNextId;     // Catch: Throwable -> L7
        int r7 = r4 + 1;     // Catch: Throwable -> L7
        mNextId = r7;     // Catch: Throwable -> L7
        if (r7 > 0) goto L9;
        mNextId = 1;     // Catch: Throwable -> L7
    L9:
        r6.putExtra(EXTRA_WAKE_LOCK_ID, r4);     // Catch: Throwable -> L7
        ComponentName r8 = r5.startService(r6);     // Catch: Throwable -> L7
        if (r8 == null) goto L12;
        PowerManager.WakeLock r9 = ((PowerManager) r5.getSystemService("power")).newWakeLock(1, "androidx.core:wake:" + r8.flattenToShortString());     // Catch: Throwable -> L7
        r9.setReferenceCounted(false);     // Catch: Throwable -> L7
        r9.acquire(60000);     // Catch: Throwable -> L7
        r3.put(r4, r9);     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r8;
    L12:
        monitor-exit(r3);     // Catch: Throwable -> L7
        return null;
    L7:
        th = move-exception;
        throw th;
    }
}
