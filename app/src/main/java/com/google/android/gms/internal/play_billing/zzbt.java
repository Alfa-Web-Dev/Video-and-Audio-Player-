package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzbt {
    static void zza(Object r3, Object r4) {
        if (r3 == null) goto L8;
        if (r4 == null) goto L6;
        return;
    L6:
        throw new NullPointerException("null value in entry: " + r3.toString() + "=null");
    L8:
        throw new NullPointerException("null key in entry: null=".concat(String.valueOf(r4)));
    }
}
