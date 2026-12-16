package org.chromium.net;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
final class zzk extends BroadcastReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f98663a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzl f98664b;

    zzk(zzl r3, Context r4) {
        this.f98663a = r4;
        Objects.requireNonNull(r3);
        this.f98664b = r3;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context r8, Intent r9) {
        this.f98663a.unregisterReceiver(this);
        zzl r10 = this.f98664b;
        zzl.a(r10).f98668b.getAuthToken(zzl.a(r10).f98671e, zzl.a(r10).f98670d, zzl.a(r10).f98669c, true, new zzl(r10.f98666b, zzl.a(r10)), null);
    }
}
