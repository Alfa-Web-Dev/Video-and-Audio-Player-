package com.google.android.gms.internal.cast;

import com.unity3d.services.core.fid.Constants;

/* JADX INFO: loaded from: classes3.dex */
final class zzth implements zzub {
    private static final zztn zza = null;
    private final zztn zzb;

    static {
        zza = new zztf();
    }

    public zzth() {
        zzsd r3 = zzsd.zza();
        zztn r4 = (zztn) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod(Constants.GET_INSTANCE, null).invoke(null, null);     // Catch: Exception -> L5
    L6:
        zztg r5 = new zztg(new zztn[]{r3, r4});
        byte[] r6 = zzsq.zzd;
        this.zzb = r5;
        return;
    L5:
        r4 = zza;
        goto L6
    }

    private static boolean zzb(zztm r3) {
        if (r3.zzc() != 1) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // com.google.android.gms.internal.cast.zzub
    public final zzua zza(Class r9) {
        zzuc.zzC(r9);
        zztm r3 = this.zzb.zzb(r9);
        if (r3.zzb() == false) goto L11;
        if (zzsh.class.isAssignableFrom(r9) == false) goto L9;
        return zztt.zzi(zzuc.zzA(), zzrz.zzb(), r3.zza());
    L9:
        return zztt.zzi(zzuc.zzy(), zzrz.zza(), r3.zza());
    L11:
        if (zzsh.class.isAssignableFrom(r9) == false) goto L19;
        if (zzb(r3) == false) goto L17;
        return zzts.zzi(r9, r3, zztv.zzb(), zztd.zzd(), zzuc.zzA(), zzrz.zzb(), zztl.zzb());
    L17:
        return zzts.zzi(r9, r3, zztv.zzb(), zztd.zzd(), zzuc.zzA(), null, zztl.zzb());
    L19:
        if (zzb(r3) == false) goto L23;
        return zzts.zzi(r9, r3, zztv.zza(), zztd.zzc(), zzuc.zzy(), zzrz.zza(), zztl.zza());
    L23:
        return zzts.zzi(r9, r3, zztv.zza(), zztd.zzc(), zzuc.zzz(), null, zztl.zza());
    }
}
