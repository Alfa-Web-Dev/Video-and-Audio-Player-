package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.zzoz;
import com.google.android.gms.internal.consent_sdk.zzpa;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzpa<MessageType extends zzpa<MessageType, BuilderType>, BuilderType extends zzoz<MessageType, BuilderType>> implements zzrq {
    protected int zza;

    public zzpa() {
        this.zza = 0;
    }

    public final void zzE(OutputStream r3) throws IOException {
        int r4 = zzn();
        int r5 = zzpv.zzf;
        if (r4 <= 4096) goto L5;
        r4 = 4096;
    L5:
        zzpt r6 = new zzpt(r3, r4);
        zzB(r6);
        r6.zzI();
    }

    int zzj(zzsa r3) {
        throw null;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrq
    public final zzpm zzk() {
        int r3 = zzn();     // Catch: IOException -> L6
        zzpm r4 = zzpm.zzb;     // Catch: IOException -> L6
        byte[] r5 = new byte[r3];     // Catch: IOException -> L6
        int r6 = zzpv.zzf;     // Catch: IOException -> L6
        zzpr r7 = new zzpr(r5, 0, r3);     // Catch: IOException -> L6
        zzB(r7);     // Catch: IOException -> L6
        if (r7.zzb() != 0) goto L9;
        return new zzpk(r5);
    L9:
        throw new IllegalStateException("Did not write as much data as expected.");     // Catch: IOException -> L6
    L6:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
    }
}
