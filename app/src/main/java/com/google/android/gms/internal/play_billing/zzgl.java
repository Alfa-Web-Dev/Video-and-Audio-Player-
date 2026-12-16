package com.google.android.gms.internal.play_billing;

import com.google.android.gms.internal.play_billing.zzgl;
import com.google.android.gms.internal.play_billing.zzgp;

/* JADX INFO: loaded from: classes3.dex */
public class zzgl<MessageType extends zzgp<MessageType, BuilderType>, BuilderType extends zzgl<MessageType, BuilderType>> extends zzez<MessageType, BuilderType> {
    protected zzgp zza;
    private final zzgp zzb;

    protected zzgl(MessageType r3) {
        this.zzb = r3;
        if (r3.zzF() == true) goto L7;
        this.zza = r3.zzs();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    private static void zza(Object r3, Object r4) {
        zzhy.zza().zzb(r3.getClass()).zzg(r3, r4);
    }

    @Override // com.google.android.gms.internal.play_billing.zzez
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzg();
    }

    @Override // com.google.android.gms.internal.play_billing.zzez
    public final /* bridge */ /* synthetic */ zzez zzf() {
        return zzg();
    }

    public final zzgl zzg() {
        zzgl r3 = (zzgl) this.zzb.zzd(5, null, null);
        r3.zza = zzj();
        return r3;
    }

    public final zzgl zzh(zzgp r3) {
        zzgp r4 = this.zzb;
        if (r4.getClass().isInstance(r3) == false) goto L12;
        if (r4.equals(r3) == false) goto L7;
    L10:
        return this;
    L7:
        if (this.zza.zzF() == true) goto L9;
        zzn();
    L9:
        zza(this.zza, r3);
        goto L10
    L12:
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public final MessageType zzi() {
        MessageType r3 = (MessageType) zzj();
        if (r3.zzo() == false) goto L6;
        return r3;
    L6:
        throw new zzip(r3);
    }

    public MessageType zzj() {
        if (this.zza.zzF() == false) goto L5;
        this.zza.zzz();
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhq
    public /* bridge */ /* synthetic */ zzhr zzk() {
        return zzj();
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final /* bridge */ /* synthetic */ zzhr zzl() {
        throw null;
    }

    protected final void zzm() {
        if (this.zza.zzF() == true) goto L6;
        zzn();
        return;
    }

    protected void zzn() {
        zzgp r3 = this.zzb.zzs();
        zza(r3, this.zza);
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.play_billing.zzhs
    public final boolean zzo() {
        return zzgp.zzE(this.zza, false);
    }
}
