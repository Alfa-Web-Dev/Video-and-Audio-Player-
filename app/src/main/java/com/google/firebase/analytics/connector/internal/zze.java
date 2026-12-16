package com.google.firebase.analytics.connector.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class zze implements zza {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final Set f41785a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AnalyticsConnector.AnalyticsConnectorListener f41786b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppMeasurementSdk f41787c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final zzd f41788d;

    public zze(AppMeasurementSdk r3, AnalyticsConnector.AnalyticsConnectorListener r4) {
        this.f41786b = r4;
        this.f41787c = r3;
        zzd r5 = new zzd(this);
        this.f41788d = r5;
        r3.registerOnMeasurementEventListener(r5);
        this.f41785a = new HashSet();
    }

    final /* synthetic */ AnalyticsConnector.AnalyticsConnectorListener a() {
        return this.f41786b;
    }
}
