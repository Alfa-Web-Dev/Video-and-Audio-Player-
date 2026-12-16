package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes3.dex */
public final class zzcq {
    static int zza(Set r3) {
        Iterator r4 = r3.iterator();
        int r5 = 0;
    L4:
        if (r4.hasNext() == false) goto L10;
        Object r6 = r4.next();
        if (r6 == null) goto L8;
        int r7 = r6.hashCode();
    L9:
        r5 = r5 + r7;
        goto L4
    L8:
        r7 = 0;
        goto L9
    L10:
        return r5;
    }
}
