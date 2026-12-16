package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;

/* JADX INFO: loaded from: classes4.dex */
public final class zzg implements zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AnalyticsConnector.AnalyticsConnectorListener f41790a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AppMeasurementSdk f41791b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zzf f41792c;

    public zzg(AppMeasurementSdk r3, AnalyticsConnector.AnalyticsConnectorListener r4) {
        this.f41790a = r4;
        this.f41791b = r3;
        zzf r5 = new zzf(this);
        this.f41792c = r5;
        r3.registerOnMeasurementEventListener(r5);
    }

    final /* synthetic */ AnalyticsConnector.AnalyticsConnectorListener a() {
        return this.f41790a;
    }
}
