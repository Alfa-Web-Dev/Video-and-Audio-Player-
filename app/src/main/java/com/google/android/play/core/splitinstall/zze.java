package com.google.android.play.core.splitinstall;

import com.google.android.play.core.splitinstall.internal.zzbz;
import com.google.android.play.core.splitinstall.internal.zzcb;

/* JADX INFO: loaded from: classes4.dex */
final class zze implements zzp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zze f34898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzcb f34899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzcb f34900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzcb f34901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final zzcb f34902e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final zzcb f34903f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final zzcb f34904g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final zzcb f34905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final zzcb f34906i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final zzcb f34907j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final zzcb f34908k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final zzcb f34909l;

    /* synthetic */ zze(zzac r6, zzd r7) {
        this.f34898a = this;
        zzad r8 = new zzad(r6);
        this.f34899b = r8;
        zzcb r3 = zzbz.b(new zzbd(r8));
        this.f34900c = r3;
        zzcb r4 = zzbz.b(new zzag(r6));
        this.f34901d = r4;
        zzcb r5 = zzbz.b(new zzt(r8));
        this.f34902e = r5;
        zzcb r9 = zzbz.b(new zzbf(r8));
        this.f34903f = r9;
        zzcb r10 = zzbz.b(new zzab(r3, r4, r5, r9));
        this.f34904g = r10;
        zzcb r11 = zzbz.b(new zzaf(r8));
        this.f34905h = r11;
        zzae r12 = new zzae(r11);
        this.f34906i = r12;
        zzcb r13 = zzbz.b(new com.google.android.play.core.splitinstall.testing.zzt(r8, r11, r5, r12));
        this.f34907j = r13;
        zzcb r14 = zzbz.b(new zzm(r10, r13, r11));
        this.f34908k = r14;
        this.f34909l = zzbz.b(new zzah(r6, r14));
    }

    @Override // com.google.android.play.core.splitinstall.zzp
    public final SplitInstallManager zza() {
        return (SplitInstallManager) this.f34909l.zza();
    }
}
