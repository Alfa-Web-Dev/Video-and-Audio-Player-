package com.google.android.play.core.hsdp.service;

import android.os.Handler;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzaf extends zzal {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ HsdpDeepLinkService.HsdpPrewarmListener f34363b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzan f34364c;

    zzaf(zzan r3, HsdpDeepLinkService.HsdpPrewarmListener r4) {
        this.f34363b = r4;
        Objects.requireNonNull(r3);
        this.f34364c = r3;
        super(r3, null);
    }

    @Override // com.google.android.play.core.hsdp.service.zzal
    final void N(final int r4, final String r5) {
        Handler r3 = zzan.g(this.f34364c);
        final HsdpDeepLinkService.HsdpPrewarmListener r6 = this.f34363b;
        r3.post(new zzad(r4, r5, r6));
    }

    @Override // com.google.android.play.core.hsdp.service.zzal
    final void zzd() {
        Handler r3 = zzan.g(this.f34364c);
        final HsdpDeepLinkService.HsdpPrewarmListener r4 = this.f34363b;
        r3.post(new zzae(r4));
    }
}
