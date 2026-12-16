package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.android.gms.measurement.internal.zzjm;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzd implements AppMeasurementSdk.OnEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zze f41784a;

    public zzd(zze r3) {
        Objects.requireNonNull(r3);
        this.f41784a = r3;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjq
    public final void onEvent(String r3, String r4, Bundle r5, long r6) {
        zze r7 = this.f41784a;
        if (r7.f41785a.contains(r4) == true) goto L5;
        return;
    L5:
        Bundle r8 = new Bundle();
        int r9 = zzc.f41783g;
        String r10 = zzjm.zza(r4);
        if (r10 == null) goto L8;
        r4 = r10;
    L8:
        r8.putString("events", r4);
        r7.a().a(2, r8);
    }
}
