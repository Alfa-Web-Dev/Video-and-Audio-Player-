package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
class zzbb implements HsdpDeepLinkService.HsdpDeepLinkServiceListener {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final HsdpDeepLinkService.HsdpDeepLinkServiceListener f34427a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f34428b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f34429c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final /* synthetic */ zzbc f34430d;

    zzbb(zzbc r3, HsdpDeepLinkService.HsdpDeepLinkServiceListener r4) {
        Objects.requireNonNull(r3);
        this.f34430d = r3;
        this.f34428b = false;
        this.f34429c = false;
        this.f34427a = r4;
    }

    final void a() {
        this.f34429c = true;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onAffordanceEnded() {
        if (Log.isLoggable("HsdpDeepLinkServiceImpl", 4) == false) goto L6;
        Log.i("HsdpDeepLinkServiceImpl", "onAffordanceEnded: isForwardingStopped=" + this.f34429c);
    L6:
        if (this.f34429c == true) goto L13;
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r3 = this.f34427a;
        if (r3 == null) goto L12;
        r3.onAffordanceEnded();
        return;
    L12:
        return;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onAffordanceStarted() {
        if (this.f34429c == true) goto L10;
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r3 = this.f34427a;
        if (r3 == null) goto L9;
        r3.onAffordanceStarted();
        return;
    L9:
        return;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onDeepLinkStarted() {
        if (this.f34429c == true) goto L10;
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r3 = this.f34427a;
        if (r3 == null) goto L9;
        r3.onDeepLinkStarted();
        return;
    L9:
        return;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onDismissed(Bundle r7) {
        if (Log.isLoggable("HsdpDeepLinkServiceImpl", 4) == false) goto L6;
        Log.i("HsdpDeepLinkServiceImpl", "onDismissed: isForwardingStopped=" + this.f34429c + ", hasBeenShown=" + this.f34428b + ", isHpoaSupported=" + this.f34430d.f34436f);
    L6:
        if (this.f34429c == false) goto L9;
        return;
    L9:
        if (this.f34428b == true) goto L12;
        Log.i("HsdpDeepLinkServiceImpl", "Ignoring onDismissed callback received before onShown (likely late callback from previous session).");
        return;
    L12:
        zzbc r3 = this.f34430d;
        if (zzbc.n(r3) == false) goto L15;
        return;
    L15:
        if (zzbc.e(r3) == null) goto L17;
        Log.i("HsdpDeepLinkServiceImpl", "Removing session from activeSessions onDismissed");
        zzbc.e(r3).h((Activity) zzbc.d(r3));
    L17:
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r4 = this.f34427a;
        if (r4 == null) goto L20;
        r4.onDismissed(r7);
    L20:
        final String r8 = zzbc.g(r3);
        if (r3.f34436f == false) goto L26;
        if (r8 == null) goto L27;
        final Activity r5 = (Activity) zzbc.d(r3);
        r5.runOnUiThread(new zzba(this, r8, r5));
        return;
    L27:
        return;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onError(Bundle r6) {
        if (Log.isLoggable("HsdpDeepLinkServiceImpl", 4) == false) goto L6;
        Log.i("HsdpDeepLinkServiceImpl", "onError: isForwardingStopped=" + this.f34429c + ", event=" + String.valueOf(r6));
    L6:
        if (this.f34429c == true) goto L19;
        zzbc r3 = this.f34430d;
        if (zzbc.n(r3) == false) goto L11;
        return;
    L11:
        if (zzbc.e(r3) == null) goto L13;
        Log.i("HsdpDeepLinkServiceImpl", "Removing session from activeSessions onError");
        zzbc.e(r3).h((Activity) zzbc.d(r3));
    L13:
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r4 = this.f34427a;
        if (r4 == null) goto L18;
        r4.onError(r6);
        return;
    L18:
        return;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService.HsdpDeepLinkServiceListener
    public void onShown(Bundle r3) {
        if (this.f34429c == true) goto L10;
        this.f34428b = true;
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r4 = this.f34427a;
        if (r4 == null) goto L9;
        r4.onShown(r3);
        return;
    L9:
        return;
    }
}
