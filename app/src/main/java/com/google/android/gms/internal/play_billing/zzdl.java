package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
final class zzdl {
    static void zza(Throwable r3) {
        if ((r3 instanceof Error) == true) goto L5;
        return;
    L5:
        if ((r3 instanceof StackOverflowError) == false) goto L8;
        return;
    L8:
        throw ((Error) r3);
    }
}
