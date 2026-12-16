package com.android.billingclient.api;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
final class zzcy implements ServiceConnection {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzda f23725a;

    /* synthetic */ zzcy(zzda r3, zzcz r4) {
        Objects.requireNonNull(r3);
        this.f23725a = r3;
    }

    @Override // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName r3, IBinder r4) {
        com.google.android.gms.internal.play_billing.zzc.zzm("BillingClientTesting", "Billing Override Service connected.");
        zzda r5 = this.f23725a;
        zzda.R1(r5, com.google.android.gms.internal.play_billing.zzaz.zzb(r4));
        zzda.S1(r5, 2);
        zzda.Y1(r5, 26);
    }

    @Override // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName r3) {
        com.google.android.gms.internal.play_billing.zzc.zzn("BillingClientTesting", "Billing Override Service disconnected.");
        zzda r4 = this.f23725a;
        zzda.R1(r4, null);
        zzda.S1(r4, 0);
    }
}
