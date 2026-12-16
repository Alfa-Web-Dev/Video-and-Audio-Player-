package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzaz extends zzbb {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Activity f34414e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ HsdpDeepLinkService.HsdpDeepLinkServiceListener f34415f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f34416g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f34417h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Map f34418i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ zzbc f34419j;

    zzaz(zzbc r3, HsdpDeepLinkService.HsdpDeepLinkServiceListener r4, Activity r5, HsdpDeepLinkService.HsdpDeepLinkServiceListener r6, String r7, String r8, Map r9) {
        this.f34414e = r5;
        this.f34415f = r6;
        this.f34416g = r7;
        this.f34417h = r8;
        this.f34418i = r9;
        Objects.requireNonNull(r3);
        this.f34419j = r3;
        super(r3, r4);
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceEnded() {
        if (this.f34419j.f34436f == false) goto L7;
        super.onAffordanceEnded();
        return;
    L7:
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceStarted() {
        if (this.f34419j.f34436f == false) goto L7;
        super.onAffordanceStarted();
        return;
    L7:
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onDeepLinkStarted() {
        throw new UnsupportedOperationException("HSDP Activity should not be started in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onDismissed(Bundle r3) {
        if (zzbc.n(this.f34419j) == false) goto L5;
        return;
    L5:
        this.f34414e.runOnUiThread(new zzav(this));
        super.onDismissed(r3);
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onError(Bundle r10) {
        if (zzbc.n(this.f34419j) == false) goto L6;
        return;
    L6:
        if (r10.getInt("errorCode", 6) != 8) goto L9;
        this.f34414e.runOnUiThread(new zzaw(this));
        super.onError(r10);
        return;
    L9:
        final HsdpDeepLinkService.HsdpDeepLinkServiceListener r4 = this.f34415f;
        final Activity r5 = this.f34414e;
        final String r6 = this.f34416g;
        final String r7 = this.f34417h;
        final Map r8 = this.f34418i;
        r5.runOnUiThread(new zzax(this, r4, r5, r6, r7, r8));
        super.onError(r10);
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onShown(Bundle r3) {
        Runnable r4 = new zzay(this);
        this.f34414e.runOnUiThread(r4);
        super.onShown(r3);
    }
}
