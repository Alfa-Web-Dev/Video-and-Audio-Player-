package com.google.android.gms.internal.cast;

import com.google.android.gms.internal.cast.zzse;
import com.google.android.gms.internal.cast.zzsh;

/* JADX INFO: loaded from: classes3.dex */
public class zzse<MessageType extends zzsh<MessageType, BuilderType>, BuilderType extends zzse<MessageType, BuilderType>> extends zzqy<MessageType, BuilderType> {
    protected zzsh zza;
    private final zzsh zzb;

    protected zzse(MessageType r3) {
        this.zzb = r3;
        if (r3.zzJ() == true) goto L7;
        this.zza = r3.zzw();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zza(Object r3, Object r4) {
        zztx.zza().zzb(r3.getClass()).zze(r3, r4);
    }

    @Override // com.google.android.gms.internal.cast.zzqy
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzn();
    }

    @Override // com.google.android.gms.internal.cast.zzqy
    public final /* bridge */ /* synthetic */ zzqy zzm() {
        return zzn();
    }

    public final zzse zzn() {
        zzse r3 = (zzse) this.zzb.zzb(5, null, null);
        r3.zza = zzq();
        return r3;
    }

    public final zzse zzo(zzsh r3) {
        if (this.zzb.equals(r3) == false) goto L5;
    L8:
        return this;
    L5:
        if (this.zza.zzJ() == true) goto L7;
        zzu();
    L7:
        zza(this.zza, r3);
        goto L8
    }

    public final MessageType zzp() {
        MessageType r3 = (MessageType) zzq();
        byte r4 = ((Byte) r3.zzb(1, null, null)).byteValue();
        if (r4 == 1) goto L12;
        if (r4 == 0) goto L14;
        boolean r5 = zztx.zza().zzb(r3.getClass()).zzh(r3);
        if (true == r5) goto L9;
        MessageType r6 = null;
    L10:
        r3.zzb(2, r6, null);
        if (r5 == false) goto L14;
    L9:
        r6 = r3;
    L14:
        throw new zzuq(r3);
    L12:
        return r3;
    }

    public MessageType zzq() {
        if (this.zza.zzJ() == false) goto L5;
        this.zza.zzE();
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.cast.zzto
    public /* bridge */ /* synthetic */ zztp zzr() {
        return zzq();
    }

    @Override // com.google.android.gms.internal.cast.zztq
    public final /* bridge */ /* synthetic */ zztp zzs() {
        throw null;
    }

    protected final void zzt() {
        if (this.zza.zzJ() == true) goto L6;
        zzu();
        return;
    }

    protected void zzu() {
        zzsh r3 = this.zzb.zzw();
        zza(r3, this.zza);
        this.zza = r3;
    }
}
