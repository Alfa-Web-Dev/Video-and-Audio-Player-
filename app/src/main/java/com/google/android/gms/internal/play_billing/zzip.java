package com.google.android.gms.internal.play_billing;

/* JADX INFO: loaded from: classes3.dex */
public final class zzip extends RuntimeException {
    public zzip(zzhr r3) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
    }

    public final zzhb zza() {
        return new zzhb(getMessage());
    }
}
