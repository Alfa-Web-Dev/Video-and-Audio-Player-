package com.google.android.play.core.hsdp.service;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzaj extends zzak {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzbn f34376b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzan f34377c;

    zzaj(zzan r3, zzbn r4) {
        this.f34376b = r4;
        Objects.requireNonNull(r3);
        this.f34377c = r3;
        super(r3, null);
    }

    @Override // com.google.android.play.core.hsdp.service.zzak
    final void N(final String r4) {
        final zzbn r3 = this.f34376b;
        Runnable r5 = new zzai(this, r4, r3);
        zzan.q(this.f34377c, r3, 5, r5);
    }

    @Override // com.google.android.play.core.hsdp.service.zzak
    final void O(final String r7, final int r8, final String r9) {
        final zzbn r3 = this.f34376b;
        Runnable r4 = new zzag(this, r7, r3, r8, r9);
        zzan.q(this.f34377c, r3, 4, r4);
    }

    @Override // com.google.android.play.core.hsdp.service.zzak
    final void P(final String r4) {
        final zzbn r3 = this.f34376b;
        Runnable r5 = new zzah(this, r4, r3);
        zzan.q(this.f34377c, r3, 4, r5);
    }

    @Override // com.google.android.play.core.hsdp.service.zzak
    final void Q(String r4) {
        zzan.q(this.f34377c, this.f34376b, 2, null);
    }

    @Override // com.google.android.play.core.hsdp.service.zzak
    final void zze(String r4) {
        zzan.q(this.f34377c, this.f34376b, 3, null);
    }
}
