package com.google.android.gms.common.internal.service;

import android.content.Context;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.internal.TaskApiCall;
import com.google.android.gms.common.internal.TelemetryData;
import com.google.android.gms.common.internal.TelemetryLoggingClient;
import com.google.android.gms.common.internal.TelemetryLoggingOptions;
import com.google.android.gms.tasks.Task;

/* JADX INFO: loaded from: classes3.dex */
public final class zat extends GoogleApi implements TelemetryLoggingClient {
    public static final /* synthetic */ int zab = 0;
    private static final Api.ClientKey zac = null;
    private static final Api.AbstractClientBuilder zad = null;
    private static final Api zae = null;

    static {
        Api.ClientKey r3 = new Api.ClientKey();
        zac = r3;
        zar r4 = new zar();
        zad = r4;
        zae = new Api("ClientTelemetry.API", r4, r3);
    }

    public zat(Context r3, TelemetryLoggingOptions r4) {
        super(r3, zae, r4, GoogleApi.Settings.DEFAULT_SETTINGS);
    }

    @Override // com.google.android.gms.common.internal.TelemetryLoggingClient
    public final Task<Void> log(final TelemetryData r3) {
        TaskApiCall.Builder r4 = TaskApiCall.builder();
        r4.setFeatures(new Feature[]{com.google.android.gms.internal.base.zad.zaa});
        r4.setAutoResolveMissingFeatures(false);
        r4.run(new zas(r3));
        return doBestEffortWrite(r4.build());
    }
}
