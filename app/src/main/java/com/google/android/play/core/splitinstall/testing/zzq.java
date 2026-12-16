package com.google.android.play.core.splitinstall.testing;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class zzq implements com.google.android.play.core.splitinstall.zzf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ List f34822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ List f34823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ long f34824c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ boolean f34825d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ List f34826e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ FakeSplitInstallManager f34827f;

    zzq(FakeSplitInstallManager r3, List r4, List r5, long r6, boolean r7, List r8) {
        this.f34827f = r3;
        this.f34822a = r4;
        this.f34823b = r5;
        this.f34824c = r6;
        this.f34825d = r7;
        this.f34826e = r8;
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zza() {
        FakeSplitInstallManager.f(this.f34827f, this.f34822a, this.f34823b, this.f34824c);
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzb(int r3) {
        FakeSplitInstallManager.k(this.f34827f, 6, r3);
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzc() {
        if (this.f34825d == true) goto L6;
        FakeSplitInstallManager.e(this.f34827f, this.f34826e, this.f34822a, this.f34823b, this.f34824c, true);
        return;
    }
}
