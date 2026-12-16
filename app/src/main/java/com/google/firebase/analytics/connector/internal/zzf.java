package com.google.firebase.analytics.connector.internal;

import android.os.Bundle;
import com.facebook.internal.NativeProtocol;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzf implements AppMeasurementSdk.OnEventListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzg f41789a;

    public zzf(zzg r3) {
        Objects.requireNonNull(r3);
        this.f41789a = r3;
    }

    @Override // com.google.android.gms.measurement.api.AppMeasurementSdk.OnEventListener, com.google.android.gms.measurement.internal.zzjq
    public final void onEvent(String r3, String r4, Bundle r5, long r6) {
        if (r3 != null) goto L4;
        return;
    L4:
        if (zzc.c(r4) == false) goto L8;
        Bundle r7 = new Bundle();
        r7.putString("name", r4);
        r7.putLong("timestampInMillis", r6);
        r7.putBundle(NativeProtocol.WEB_DIALOG_PARAMS, r5);
        this.f41789a.a().a(3, r7);
        return;
    }
}
