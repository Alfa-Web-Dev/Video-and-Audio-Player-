package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.zzmb;
import com.google.android.gms.internal.measurement.zzmf;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class zzmb<MessageType extends zzmf<MessageType, BuilderType>, BuilderType extends zzmb<MessageType, BuilderType>> extends zzkr<MessageType, BuilderType> {
    protected zzmf zza;
    private final zzmf zzb;

    protected zzmb(MessageType r3) {
        this.zzb = r3;
        if (r3.zzcf() == true) goto L7;
        this.zza = r3.zzch();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zza(Object r3, Object r4) {
        zznu.zza().zzb(r3.getClass()).zzd(r3, r4);
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzba();
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final /* bridge */ /* synthetic */ zzkr zzaR() {
        return zzba();
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final /* bridge */ /* synthetic */ zzkr zzaS(byte[] r3, int r4, int r5) throws zzmr {
        int r6 = zzlr.zzb;
        int r7 = zznu.zza;
        zzbe(r3, 0, r5, zzlr.zza);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzkr
    public final /* bridge */ /* synthetic */ zzkr zzaT(byte[] r3, int r4, int r5, zzlr r6) throws zzmr {
        zzbe(r3, 0, r5, r6);
        return this;
    }

    protected final void zzaX() {
        if (this.zza.zzcf() == true) goto L6;
        zzaY();
        return;
    }

    protected void zzaY() {
        zzmf r3 = this.zzb.zzch();
        zza(r3, this.zza);
        this.zza = r3;
    }

    public final zzmb zzba() {
        zzmb r3 = (zzmb) this.zzb.zzl(5, null, null);
        r3.zza = zzbb();
        return r3;
    }

    public MessageType zzbb() {
        if (this.zza.zzcf() == false) goto L5;
        this.zza.zzcj();
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    public final MessageType zzbc() {
        MessageType r3 = (MessageType) zzbb();
        if (r3.zzcD() == false) goto L6;
        return r3;
    L6:
        throw new zzoh(r3);
    }

    public final zzmb zzbd(zzmf r3) {
        if (this.zzb.equals(r3) == false) goto L5;
    L8:
        return this;
    L5:
        if (this.zza.zzcf() == true) goto L7;
        zzaY();
    L7:
        zza(this.zza, r3);
        goto L8
    }

    public final zzmb zzbe(byte[] r8, int r9, int r10, zzlr r11) throws zzmr {
        if (this.zza.zzcf() == true) goto L16;
        zzaY();
    L16:
        zznu.zza().zzb(this.zza.getClass()).zzi(this.zza, r8, 0, r10, new zzkw(r11));     // Catch: IOException -> L7 zzmr -> L9 IndexOutOfBoundsException -> L13
        return this;
    L9:
        e = move-exception;
        throw e;
    L7:
        e = move-exception;
        throw new RuntimeException("Reading from byte array should not throw IOException.", e);
    L14:
        throw new zzmr("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    @Override // com.google.android.gms.internal.measurement.zznl
    public /* bridge */ /* synthetic */ zznm zzbf() {
        return zzbb();
    }

    @Override // com.google.android.gms.internal.measurement.zznn
    public final boolean zzcD() {
        return zzmf.zzcx(this.zza, false);
    }

    @Override // com.google.android.gms.internal.measurement.zznn
    public final /* bridge */ /* synthetic */ zznm zzcE() {
        throw null;
    }
}
