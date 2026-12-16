package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import androidx.media3.common.C;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
final class zzp implements zze {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final zzbs f34535a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Activity f34536b;

    public zzp(Intent r4, Activity r5) {
        this.f34536b = r5;
        if (com.google.android.gms.internal.playcore_hsdp.zzf.zzb(r5) == false) goto L6;
        this.f34535a = new zzcf(r5.getApplicationContext(), "HpoaService", r4, new zzi());
        return;
    L6:
        this.f34535a = null;
    }

    static /* bridge */ /* synthetic */ void e(zzp r3, String r4, String r5, Map r6) {
        Activity r7 = r3.f34536b;
        Intent r8 = zzq.b(r4, r5, r7.getPackageName(), r6);
        r8.addFlags(C.BUFFER_FLAG_LAST_SAMPLE);
        if (r7.getPackageManager().resolveActivity(r8, 65536) == null) goto L6;
        r7.startActivityForResult(r8, 0);
        return;
    L6:
        r7.startActivity(zzq.a(r4, r5, r6));
    }

    @Override // com.google.android.play.core.hsdp.service.zze
    public final void a(String r12, HsdpDeepLinkService.HsdpDeepLinkServiceListener r13, zzaq r14, Map r15) {
        Activity r3 = this.f34536b;
        String r4 = r3.getPackageName();
        IBinder r5 = r3.getWindow().getDecorView().getWindowToken();
        if (r5 == null) goto L7;
        g(r12, r4, r15, r5, new zzk(this, r13, false, r12, r4, r5, 0, 0, r14, r15));
        return;
    L7:
        throw new IllegalStateException("Window token is null, cannot start HPOA session.");
    }

    @Override // com.google.android.play.core.hsdp.service.zze
    public final void b(String r8, int r9, int r10) {
        Activity r3 = this.f34536b;
        String r4 = r3.getPackageName();
        IBinder r5 = r3.getWindow().getDecorView().getWindowToken();
        if (r5 != null) goto L6;
        Log.e("HpoaClientImpl", "Window token is null, cannot show HPOA UI.");
        return;
    L6:
        f(r8, r4, r5, r9, r10);
    }

    @Override // com.google.android.play.core.hsdp.service.zze
    public final void c(String r12, int r13, int r14, HsdpDeepLinkService.HsdpDeepLinkServiceListener r15, Map r16) {
        Activity r3 = this.f34536b;
        String r4 = r3.getPackageName();
        IBinder r5 = r3.getWindow().getDecorView().getWindowToken();
        if (r5 == null) goto L7;
        g(r12, r4, r16, r5, new zzk(this, r15, true, r12, r4, r5, r13, r14, null, r16));
        return;
    L7:
        throw new IllegalStateException("Window token is null, cannot open HPOA service.");
    }

    public final void d() {
        zzbs r3 = this.f34535a;
        if (r3 == null) goto L6;
        r3.zze();
        return;
    }

    final void f(String r4, String r5, IBinder r6, int r7, int r8) {
        zzbs r3 = this.f34535a;
        if (r3 != null) goto L6;
        Log.e("HpoaClientImpl", "HPOA service is not available");
        return;
    L6:
        final Bundle r9 = new Bundle();
        r9.putString("appId", r4);
        r9.putString("callerId", r5);
        r9.putBinder("windowToken", r6);
        r9.putInt("clientWindowWidthPx", r7);
        r9.putInt("clientWindowHeightPx", r8);
        r3.a(new zzf(this, r9));
    }

    final void g(String r4, String r5, Map r6, IBinder r7, final com.google.android.play.core.hsdp.protocol.zzd r8) {
        zzbs r3 = this.f34535a;
        if (r3 != null) goto L6;
        Log.e("HpoaClientImpl", "HPOA service is not available");
        return;
    L6:
        final Bundle r9 = new Bundle();
        r9.putString("appId", r4);
        r9.putString("callerId", r5);
        r9.putBinder("windowToken", r7);
        if (r6 != null) goto L9;
    L11:
        r3.a(new zzg(this, r9, r8));
        return;
    L9:
        if (r6.containsKey("catalog_token") == false) goto L11;
        r9.putBoolean("isCatalogInlineInstall", true);
        goto L11
    }
}
