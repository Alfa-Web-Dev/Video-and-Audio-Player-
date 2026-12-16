package ads_mobile_sdk;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes.dex */
public interface zy {
    static long a() {
        return System.currentTimeMillis();
    }

    static long b() {
        return SystemClock.elapsedRealtime();
    }
}
