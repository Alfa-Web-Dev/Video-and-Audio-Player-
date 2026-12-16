package com.google.android.play.core.splitinstall;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes4.dex */
final class zzv implements zzf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ SplitInstallSessionState f34928a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Intent f34929b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Context f34930c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzx f34931d;

    zzv(zzx r3, SplitInstallSessionState r4, Intent r5, Context r6) {
        this.f34931d = r3;
        this.f34928a = r4;
        this.f34929b = r5;
        this.f34930c = r6;
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zza() {
        zzx.i(this.f34931d, this.f34928a, 5, 0);
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzb(int r4) {
        zzx.i(this.f34931d, this.f34928a, 6, r4);
    }

    @Override // com.google.android.play.core.splitinstall.zzf
    public final void zzc() {
        if (this.f34929b.getBooleanExtra("triggered_from_app_after_verification", false) == true) goto L6;
        this.f34929b.putExtra("triggered_from_app_after_verification", true);
        this.f34930c.sendBroadcast(this.f34929b);
        return;
    L6:
        zzx.g(this.f34931d).b("Splits copied and verified more than once.", new Object[0]);
    }
}
