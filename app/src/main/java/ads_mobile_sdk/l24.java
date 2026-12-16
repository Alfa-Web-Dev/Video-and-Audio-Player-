package ads_mobile_sdk;

import android.os.SystemClock;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class l24 extends ThreadLocal {
    public l24() {
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        WeakHashMap r3 = p24.f12039a;
        o24 r4 = new o24(null, SystemClock.currentThreadTimeMillis(), null);
        Thread r5 = Thread.currentThread();
        WeakHashMap r6 = p24.f12039a;
        monitor-enter(r6);
        o24 r7 = (o24) r6.put(r5, r4);     // Catch: Throwable -> L7
        monitor-exit(r6);
        return r4;
    L7:
        th = move-exception;
        throw th;
    }
}
