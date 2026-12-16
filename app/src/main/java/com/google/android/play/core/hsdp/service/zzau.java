package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.os.Bundle;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzau extends zzbb {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ HsdpDeepLinkService.HsdpDeepLinkServiceListener f34399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final /* synthetic */ Activity f34400f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final /* synthetic */ String f34401g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final /* synthetic */ String f34402h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final /* synthetic */ Map f34403i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    final /* synthetic */ zzbc f34404j;

    zzau(zzbc r3, HsdpDeepLinkService.HsdpDeepLinkServiceListener r4, HsdpDeepLinkService.HsdpDeepLinkServiceListener r5, Activity r6, String r7, String r8, Map r9) {
        this.f34399e = r5;
        this.f34400f = r6;
        this.f34401g = r7;
        this.f34402h = r8;
        this.f34403i = r9;
        Objects.requireNonNull(r3);
        this.f34404j = r3;
        super(r3, r4);
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceEnded() {
        if (this.f34404j.f34436f == false) goto L7;
        super.onAffordanceEnded();
        return;
    L7:
        throw new UnsupportedOperationException("HPOA service should not be called in service based HSDP.");
    }

    @Override // com.google.android.play.core.hsdp.service.zzbb, com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceStarted() {
        if (this.f34404j.f34436f == false) goto L7;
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
    public final void onError(Bundle r10) {
        if (zzbc.n(this.f34404j) == false) goto L6;
        return;
    L6:
        if (r10.getInt("errorCode", 6) != 8) goto L9;
        super.onError(r10);
        return;
    L9:
        final HsdpDeepLinkService.HsdpDeepLinkServiceListener r7 = this.f34399e;
        if (r7 == null) goto L12;
        final Activity r4 = this.f34400f;
        final String r5 = this.f34401g;
        final String r6 = this.f34402h;
        final Map r8 = this.f34403i;
        r4.runOnUiThread(new zzat(this, r4, r5, r6, r7, r8));
    L12:
        super.onError(r10);
    }
}
