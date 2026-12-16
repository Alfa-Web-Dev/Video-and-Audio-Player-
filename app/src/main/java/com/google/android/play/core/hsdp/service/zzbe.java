package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.util.Log;
import android.view.View;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzbe implements View.OnAttachStateChangeListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Activity f34444a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzbh f34445b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ zzbc f34446c;

    zzbe(zzbi r3, Activity r4, zzbh r5, zzbc r6) {
        this.f34444a = r4;
        this.f34445b = r5;
        this.f34446c = r6;
        Objects.requireNonNull(r3);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View r4) {
        r4.removeOnAttachStateChangeListener(this);
        int r5 = zzbi.f34463f;
        boolean r6 = Log.isLoggable("HsdpLifecycleManager", 4);
        Activity r3 = this.f34444a;
        if (r6 == false) goto L5;
        Log.i("HsdpLifecycleManager", "Restoring HSDP session for activity: ".concat(r3.getClass().getName()));
    L5:
        zzbc r7 = this.f34446c;
        zzbh r8 = this.f34445b;
        r8.f34459i = false;
        r8.f34460j = zza.c(r3);
        int r9 = zza.b(r3);
        r8.f34461k = r9;
        r7.l(r8, r8.f34460j, r9);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View r3) {
    }
}
