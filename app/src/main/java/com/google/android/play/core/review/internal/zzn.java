package com.google.android.play.core.review.internal;

/* JADX INFO: loaded from: classes4.dex */
final class zzn extends zzj {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzt f34605b;

    zzn(zzt r3) {
        this.f34605b = r3;
    }

    @Override // com.google.android.play.core.review.internal.zzj
    public final void a() {
        zzt r3 = this.f34605b;
        if (zzt.d(r3) == null) goto L5;
        zzt.f(r3).d("Unbind from service.", new Object[0]);
        zzt r4 = this.f34605b;
        zzt.a(r4).unbindService(zzt.b(r4));
        zzt.j(this.f34605b, false);
        zzt.k(this.f34605b, null);
        zzt.i(this.f34605b, null);
    L5:
        zzt.l(this.f34605b);
    }
}
