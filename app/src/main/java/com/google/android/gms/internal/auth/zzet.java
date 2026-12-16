package com.google.android.gms.internal.auth;

import com.google.android.gms.internal.auth.zzet;
import com.google.android.gms.internal.auth.zzev;

/* JADX INFO: loaded from: classes3.dex */
public class zzet<MessageType extends zzev<MessageType, BuilderType>, BuilderType extends zzet<MessageType, BuilderType>> extends zzdp<MessageType, BuilderType> {
    protected zzev zza;
    private final zzev zzb;

    protected zzet(MessageType r3) {
        this.zzb = r3;
        if (r3.zzm() == true) goto L7;
        this.zza = r3.zzc();
        return;
    L7:
        throw new IllegalArgumentException("Default instance must be immutable.");
    }

    @Override // com.google.android.gms.internal.auth.zzdp
    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        return zzb();
    }

    @Override // com.google.android.gms.internal.auth.zzdp
    public final /* bridge */ /* synthetic */ zzdp zza() {
        return zzb();
    }

    public final zzet zzb() {
        zzet r3 = (zzet) this.zzb.zzn(5, null, null);
        r3.zza = zzc();
        return r3;
    }

    public MessageType zzc() {
        if (this.zza.zzm() == false) goto L5;
        this.zza.zzi();
        return (MessageType) this.zza;
    L5:
        return (MessageType) this.zza;
    }

    @Override // com.google.android.gms.internal.auth.zzfw
    public /* bridge */ /* synthetic */ zzfx zzd() {
        return zzc();
    }

    @Override // com.google.android.gms.internal.auth.zzfy
    public final /* bridge */ /* synthetic */ zzfx zze() {
        throw null;
    }
}
