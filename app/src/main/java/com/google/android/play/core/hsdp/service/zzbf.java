package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.res.Configuration;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzbf implements ComponentCallbacks {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f34447a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzbc f34448b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzbi f34449c;

    zzbf(zzbi r3, Activity r4, zzbc r5) {
        this.f34447a = r4;
        this.f34448b = r5;
        Objects.requireNonNull(r3);
        this.f34449c = r3;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration r4) {
        zzbi.e(this.f34449c, this.f34447a, this.f34448b, r4);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
    }
}
