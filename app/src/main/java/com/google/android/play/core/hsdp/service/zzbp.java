package com.google.android.play.core.hsdp.service;

import android.content.ActivityNotFoundException;
import android.os.Bundle;
import android.util.Log;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
final class zzbp implements HsdpDeepLinkService.HsdpDeepLinkServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f34479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f34480b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ Map f34481c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ HsdpShimActivity f34482d;

    zzbp(HsdpShimActivity r3, String r4, String r5, Map r6) {
        this.f34479a = r4;
        this.f34480b = r5;
        this.f34481c = r6;
        Objects.requireNonNull(r3);
        this.f34482d = r3;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceEnded() {
        Log.w("HsdpShimActivity", "onAffordanceEnded is not supported when to call HSDP service from shim activity");
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onAffordanceStarted() {
        Log.w("HsdpShimActivity", "onAffordanceStarted is not supported when to call HSDP service from shim activity");
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onDeepLinkStarted() {
        Log.w("HsdpShimActivity", "onDeepLinkStarted is not supported when to call HSDP service from shim activity");
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onDismissed(Bundle r5) {
        if (Log.isLoggable("HsdpShimActivity", 4) == false) goto L5;
        Log.i("HsdpShimActivity", "HSDP service based UI dismissed. hasBeenShown=" + HsdpShimActivity.c(this.f34482d));
    L5:
        boolean r6 = r5.getBoolean("dldpRedirect", false);
        HsdpShimActivity r3 = this.f34482d;
        if (HsdpShimActivity.c(r3) == true) goto L10;
        if (r6 == true) goto L10;
        Log.i("HsdpShimActivity", "Ignore dismiss before shown (likely temporary reuse cleanup)");
        return;
    L10:
        Log.i("HsdpShimActivity", "Finish the shim activity.");
        HsdpShimActivity.a(r3, null);
        r3.finish();
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onError(Bundle r6) {
        Log.e("HsdpShimActivity", "HSDP service based UI error: " + String.valueOf(r6) + ". Finish the shim activity.");
        this.f34482d.startActivityForResult(zzq.a(this.f34479a, this.f34480b, this.f34481c), 0);     // Catch: Exception -> L5 ActivityNotFoundException -> L7
    L11:
        HsdpShimActivity r3 = this.f34482d;
        HsdpShimActivity.a(r3, null);
        HsdpShimActivity.b(r3, false);
        r3.finish();
        return;
    L7:
        e = move-exception;
        Log.e("HsdpShimActivity", "Play Store activity not found for fallback deep link.", e);
    L5:
        e = move-exception;
        Log.e("HsdpShimActivity", "Failed to start full deeplink fallback activity on error.", e);
        goto L11
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public final void onShown(Bundle r3) {
        Log.i("HsdpShimActivity", "HSDP service based UI shown");
        HsdpShimActivity.b(this.f34482d, true);
    }
}
