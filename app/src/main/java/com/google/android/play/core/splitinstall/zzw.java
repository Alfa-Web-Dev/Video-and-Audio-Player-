package com.google.android.play.core.splitinstall;

/* JADX INFO: loaded from: classes4.dex */
final class zzw implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitInstallSessionState f34932a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f34933b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ int f34934c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzx f34935d;

    zzw(zzx r3, SplitInstallSessionState r4, int r5, int r6) {
        this.f34935d = r3;
        this.f34932a = r4;
        this.f34933b = r5;
        this.f34934c = r6;
    }

    @Override // java.lang.Runnable
    public final void run() {
        zzx r3 = this.f34935d;
        SplitInstallSessionState r4 = this.f34932a;
        int r5 = this.f34933b;
        int r6 = this.f34934c;
        r3.j(new zza(r4.h(), r5, r6, r4.a(), r4.j(), r4.l(), r4.k(), r4.g(), r4.m()));
    }
}
