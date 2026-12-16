package com.google.android.gms.internal.auth;

import com.unity3d.services.core.fid.Constants;

/* JADX INFO: loaded from: classes3.dex */
final class zzfp implements zzgj {
    private static final zzfv zza = null;
    private final zzfv zzb;

    static {
        zza = new zzfn();
    }

    public zzfp() {
        zzes r3 = zzes.zza();
        zzfv r4 = (zzfv) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);     // Catch: Exception -> L5
    L6:
        zzfo r5 = new zzfo(new zzfv[]{r3, r4});
        byte[] r6 = zzfa.zzd;
        this.zzb = r5;
        return;
    L5:
        r4 = zza;
        goto L6
    }

    private static boolean zzb(zzfu r3) {
        if ((r3.zzc() - 1) == 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.auth.zzgj
    public final zzgi zza(Class r9) {
        zzgk.zze(r9);
        zzfu r3 = this.zzb.zzb(r9);
        if (r3.zzb() == false) goto L11;
        if (zzev.class.isAssignableFrom(r9) == false) goto L9;
        return zzgb.zzb(zzgk.zzb(), zzeo.zzb(), r3.zza());
    L9:
        return zzgb.zzb(zzgk.zza(), zzeo.zza(), r3.zza());
    L11:
        if (zzev.class.isAssignableFrom(r9) == false) goto L19;
        if (zzb(r3) == false) goto L17;
        return zzga.zzj(r9, r3, zzgd.zzb(), zzfl.zzd(), zzgk.zzb(), zzeo.zzb(), zzft.zzb());
    L17:
        return zzga.zzj(r9, r3, zzgd.zzb(), zzfl.zzd(), zzgk.zzb(), null, zzft.zzb());
    L19:
        if (zzb(r3) == false) goto L23;
        return zzga.zzj(r9, r3, zzgd.zza(), zzfl.zzc(), zzgk.zza(), zzeo.zza(), zzft.zza());
    L23:
        return zzga.zzj(r9, r3, zzgd.zza(), zzfl.zzc(), zzgk.zza(), null, zzft.zza());
    }
}
