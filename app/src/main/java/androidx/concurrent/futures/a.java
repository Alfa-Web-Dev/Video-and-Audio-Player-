package androidx.concurrent.futures;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ boolean a(AtomicReferenceFieldUpdater r3, Object r4, Object r5, Object r6) {
    L3:
        if (r3.compareAndSet(r4, r5, r6) == true) goto L4;
        if (r3.get(r4) == r5) goto L3;
        return false;
    L4:
        return true;
    }
}
