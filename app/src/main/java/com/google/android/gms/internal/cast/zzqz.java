package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.zzqy;
import com.google.android.gms.internal.cast.zzqz;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class zzqz<MessageType extends zzqz<MessageType, BuilderType>, BuilderType extends zzqy<MessageType, BuilderType>> implements zztp {
    protected int zza;

    public zzqz() {
        this.zza = 0;
    }

    int zzp(zzua r3) {
        throw null;
    }

    @Override // com.google.android.gms.internal.cast.zztp
    public final zzrm zzq() {
        int r3 = zzt();     // Catch: IOException -> L4
        zzrm r4 = zzrm.zzb;     // Catch: IOException -> L4
        byte[] r5 = new byte[r3];     // Catch: IOException -> L4
        zzru r6 = zzru.zzz(r5, 0, r3);     // Catch: IOException -> L4
        zzI(r6);     // Catch: IOException -> L4
        r6.zzA();     // Catch: IOException -> L4
        return new zzrj(r5);
    L4:
        e = move-exception;
        throw new RuntimeException("Serializing " + getClass().getName() + " to a ByteString threw an IOException (should never happen).", e);
    }
}
