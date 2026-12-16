package com.google.android.gms.internal.consent_sdk;

import com.google.android.gms.internal.consent_sdk.zzqj;
import com.google.android.gms.internal.consent_sdk.zzqm;

/* JADX INFO: loaded from: classes3.dex */
public class zzqj<MessageType extends zzqm<MessageType, BuilderType>, BuilderType extends zzqj<MessageType, BuilderType>> extends zzoz<MessageType, BuilderType> {
    protected zzqm zza;
    private final zzqm zzb;

    protected zzqj(MessageType r3) {
        this.zzb = r3;
        if (r3.zzD() == true) goto L7;
        this.zza = r3.zzr();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzoz
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzh();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzoz
    public final /* bridge */ /* synthetic */ zzoz zzg() {
        return zzh();
    }

    public final zzqj zzh() {
        zzqj r3 = (zzqj) this.zzb.zzb(5, null, null);
        r3.zza = zzj();
        return r3;
    }

    public final MessageType zzi() {
        MessageType r3 = (MessageType) zzj();
        if (r3.zzo() == false) goto L6;
        return r3;
    L6:
        throw new zzso(r3);
    }

    public MessageType zzj() {
        if (this.zza.zzD() == false) goto L5;
        this.zza.zzx();
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrp
    public /* bridge */ /* synthetic */ zzrq zzk() {
        return zzj();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    public final /* bridge */ /* synthetic */ zzrq zzl() {
        throw null;
    }

    protected final void zzm() {
        if (this.zza.zzD() == true) goto L6;
        zzn();
        return;
    }

    protected void zzn() {
        zzqm r3 = this.zzb.zzr();
        zzqm r4 = this.zza;
        zzrx.zza().zzb(r3.getClass()).zze(r3, r4);
        this.zza = r3;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzrr
    public final boolean zzo() {
        return zzqm.zzC(this.zza, false);
    }
}
