package com.google.android.gms.internal.common;

/* JADX INFO: loaded from: classes3.dex */
public final class zzai {
    static Object[] zza(Object[] r3, int r4) {
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L9;
        if (r3[r5] == null) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        StringBuilder r6 = new StringBuilder(String.valueOf(r5).length() + 9);
        r6.append("at index ");
        r6.append(r5);
        throw new NullPointerException(r6.toString());
    L9:
        return r3;
    }
}
