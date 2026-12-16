package ads_mobile_sdk;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class dh4 {
    public static /* synthetic */ boolean a(AtomicReference r3, Object r4, Object r5) {
    L3:
        if (r3.compareAndSet(r4, r5) == true) goto L4;
        if (r3.get() == r4) goto L3;
        return false;
    L4:
        return true;
    }
}
