package io.ktor.utils.io.pool;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class a {
    public static /* synthetic */ boolean a(AtomicReferenceArray r3, int r4, Object r5, Object r6) {
    L3:
        if (r3.compareAndSet(r4, r5, r6) == true) goto L4;
        if (r3.get(r4) == r5) goto L3;
        return false;
    L4:
        return true;
    }
}
