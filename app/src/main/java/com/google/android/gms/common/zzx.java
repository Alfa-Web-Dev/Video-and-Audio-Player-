package com.google.android.gms.common;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
final class zzx extends zzy {
    private final Callable zze;

    /* synthetic */ zzx(Callable r10, byte[] r11) {
        super(false, 1, 5, null, null, -1, null);
        this.zze = r10;
    }

    @Override // com.google.android.gms.common.zzy
    final String zza() {
        return (String) this.zze.call();
    L4:
        e = move-exception;
        throw new RuntimeException(e);
    }
}
