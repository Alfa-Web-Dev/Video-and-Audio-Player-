package com.google.android.gms.internal.play_billing;

import androidx.concurrent.futures.a;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzcw {
    public static /* synthetic */ boolean zza(AtomicReferenceFieldUpdater r3, Object r4, Object r5, Object r6) {
    L3:
        if (a.a(r3, r4, r5, r6) == true) goto L4;
        if (r3.get(r4) == r5) goto L3;
        return false;
    L4:
        return true;
    }
}
