package com.google.android.gms.internal.play_billing;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcg {
    public static Object zza(Iterable r3, Object r4) {
        Iterator r5 = r3.iterator();
        if (r5.hasNext() == true) goto L5;
        return null;
    L5:
        return r5.next();
    }
}
