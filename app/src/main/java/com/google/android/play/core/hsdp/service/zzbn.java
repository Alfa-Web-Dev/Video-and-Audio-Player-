package com.google.android.play.core.hsdp.service;

import android.os.Bundle;
import android.util.Log;

/* JADX INFO: loaded from: classes4.dex */
final class zzbn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f34475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HsdpDeepLinkService.HsdpDeepLinkServiceListener f34476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private com.google.android.play.core.hsdp.protocol.zzj f34477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f34478d;

    public zzbn(String r3, HsdpDeepLinkService.HsdpDeepLinkServiceListener r4) {
        this.f34478d = r3;
        this.f34476b = r4;
        this.f34475a = 1;
    }

    public final com.google.android.play.core.hsdp.protocol.zzj a() {
        return this.f34477c;
    }

    public final HsdpDeepLinkService.HsdpDeepLinkServiceListener b() {
        return this.f34476b;
    }

    public final void c(com.google.android.play.core.hsdp.protocol.zzj r3) {
        this.f34477c = r3;
    }

    public final boolean d() {
        if (this.f34475a != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean e(int r7) {
        int r3 = this.f34475a;
        if (r3 != r7) goto L7;
        Log.w("HsdpOverlay", "targetPackage: " + this.f34478d + " status was already set to " + r7);
        return false;
    L7:
        if (r3 != 4) goto L11;
        Log.w("HsdpOverlay", "targetPackage: " + this.f34478d + " status was destroyed so cannot be updated");
        return false;
    L11:
        if (Log.isLoggable("HsdpOverlay", 4) == false) goto L14;
        Log.i("HsdpOverlay", "targetPackage: " + this.f34478d + " status: " + this.f34475a + "->" + r7);
    L14:
        if (r7 != 2) goto L16;
        Bundle r4 = new Bundle();
        r4.putString("targetPackage", this.f34478d);
        this.f34476b.onShown(r4);
    L26:
        this.f34475a = r7;
        return true;
    L16:
        if (r7 == 3) goto L24;
        if (r7 == 4) goto L19;
        Bundle r5 = new Bundle();
        r5.putString("targetPackage", this.f34478d);
        r5.putBoolean("dldpRedirect", true);
        this.f34476b.onDismissed(r5);
        goto L26
    L19:
        int r6 = this.f34475a;
        if (r6 != 2) goto L22;
        Bundle r8 = new Bundle();
        r8.putString("targetPackage", this.f34478d);
        r8.putString("errorMessage", "HSDP overlay destroyed");
        this.f34476b.onDismissed(r8);
        goto L26
    L22:
        if (r6 != 1) goto L26;
        Bundle r9 = new Bundle();
        r9.putString("targetPackage", this.f34478d);
        r9.putString("errorMessage", "HSDP overlay destroyed before shown");
        this.f34476b.onError(r9);
        goto L26
    L24:
        Bundle r10 = new Bundle();
        r10.putString("targetPackage", this.f34478d);
        this.f34476b.onDismissed(r10);
        goto L26
    }

    public final String toString() {
        return "HsdpOverlay{'" + this.f34478d + "': " + this.f34475a + ", " + this.f34476b.toString() + '}';
    }
}
