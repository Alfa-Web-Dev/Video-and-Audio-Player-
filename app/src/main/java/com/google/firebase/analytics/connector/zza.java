package com.google.firebase.analytics.connector;

import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;

/* JADX INFO: loaded from: classes4.dex */
final /* synthetic */ class zza implements EventHandler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final /* synthetic */ zza f41793a = null;

    static {
        f41793a = new zza();
    }

    private /* synthetic */ zza() {
    }

    @Override // com.google.firebase.events.EventHandler
    public final /* synthetic */ void a(Event r3) {
        AnalyticsConnectorImpl.i(r3);
    }
}
