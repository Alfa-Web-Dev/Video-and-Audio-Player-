package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.cast.a;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class zzcx {
    public static /* synthetic */ boolean zza(Unsafe r3, Object r4, long r5, Object r6, Object r7) {
    L3:
        if (a.a(r3, r4, r5, r6, r7) == true) goto L4;
        if (r3.getObject(r4, r5) == r6) goto L3;
        return false;
    L4:
        return true;
    }
}
