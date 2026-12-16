package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.Log;
import androidx.media3.common.C;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes4.dex */
final class zzbc implements HsdpDeepLinkService {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f34431a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.internal.playcore_hsdp.zzg f34432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.gms.internal.playcore_hsdp.zzg f34433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final boolean f34434d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f34435e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final boolean f34436f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f34437g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final boolean f34438h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    final zzbm f34439i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Application.ActivityLifecycleCallbacks f34440j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final zzbi f34441k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private zzbb f34442l;

    zzbc(Context r7, com.google.android.gms.internal.playcore_hsdp.zzg r8, com.google.android.gms.internal.playcore_hsdp.zzg r9, boolean r10, boolean r11, boolean r12, boolean r13, boolean r14) {
        boolean r3 = true;
        if (r12 == true) goto L5;
    L7:
        boolean r15 = false;
    L8:
        boolean r4 = r7 instanceof Activity;
        if (r4 == false) goto L11;
        zzbm r5 = new zzbm((Activity) r7);
    L12:
        if (r13 == false) goto L15;
        if (r4 == false) goto L15;
        zzbi r6 = zzbi.a();
    L16:
        this.f34437g = null;
        this.f34440j = null;
        this.f34442l = null;
        this.f34431a = r7;
        this.f34432b = r8;
        this.f34433c = r9;
        this.f34434d = r10;
        this.f34435e = r11;
        this.f34438h = r15;
        this.f34439i = r5;
        this.f34441k = r6;
        if (r14 == true) goto L19;
        r3 = false;
    L24:
        this.f34436f = r3;
        if (r6 == null) goto L27;
        r6.g((Activity) r7, this);
    L27:
        if (r13 == false) goto L31;
        if (r4 == true) goto L32;
        Log.w("HsdpDeepLinkServiceImpl", "sdkManagedConfigurationChanges is enabled but context is not an Activity.");
        return;
    L32:
        return;
    L31:
        return;
    L19:
        if (r11 == false) goto L21;
        r3 = HsdpFeatureHelper.isFeatureEnabled(r7, HsdpFeature.SERVICE_BASED_HSDP_PERSISTENT_OPEN_AFFORDANCE);
        goto L24
    L21:
        if (r10 == true) goto L24;
        r3 = HsdpFeatureHelper.isFeatureEnabled(r7, HsdpFeature.HSDP_PERSISTENT_OPEN_AFFORDANCE);
    L15:
        r6 = null;
        goto L16
    L11:
        r5 = null;
        goto L12
    L5:
        if ((r7 instanceof Activity) == false) goto L7;
        r15 = true;
        goto L8
    }

    static /* bridge */ /* synthetic */ Context d(zzbc r3) {
        return r3.f34431a;
    }

    static /* bridge */ /* synthetic */ zzbi e(zzbc r3) {
        return r3.f34441k;
    }

    static /* bridge */ /* synthetic */ com.google.android.gms.internal.playcore_hsdp.zzg f(zzbc r3) {
        return r3.f34432b;
    }

    static /* bridge */ /* synthetic */ String g(zzbc r3) {
        return r3.f34437g;
    }

    public static /* synthetic */ void h(zzbc r3, String r4, String r5, HsdpDeepLinkService.HsdpDeepLinkServiceListener r6, byte[] r7, String r8, Map r9) {
        r3.q(r4, r5, r6, r9, false, null);
    }

    static /* bridge */ /* synthetic */ void i(zzbc r3, Activity r4, String r5, String r6, HsdpDeepLinkService.HsdpDeepLinkServiceListener r7, Map r8, boolean r9) {
        r3.p(r4, r5, r6, r7, r8, false);
    }

    static /* bridge */ /* synthetic */ boolean n(zzbc r5) {
        zzbi r3 = r5.f34441k;
        if (r3 == null) goto L13;
        Activity r6 = (Activity) r5.f34431a;
        if (r6.isChangingConfigurations() == false) goto L9;
        Log.i("HsdpDeepLinkServiceImpl", "Ignoring callback during activity recreation (changing config).");
        return true;
    L9:
        if (r3.j(r6) == true) goto L11;
        return false;
    L11:
        Log.i("HsdpDeepLinkServiceImpl", "Ignoring callback during activity recreation (state isRecreating).");
        return true;
    L13:
        return false;
    }

    private final HsdpDeepLinkService.HsdpDeepLinkServiceListener o(HsdpDeepLinkService.HsdpDeepLinkServiceListener r11, Activity r12, String r13, String r14, Map r15) {
        if (this.f34438h == true) goto L5;
        zzbb r3 = new zzau(this, r11, r11, r12, r13, r14, r15);
        zzbc r4 = this;
    L6:
        r4.f34442l = r3;
        return r3;
    L5:
        r4 = this;
        r3 = new zzaz(r4, r11, r12, r11, r13, r14, r15);
        goto L6
    }

    private final void p(Activity r5, String r6, String r7, HsdpDeepLinkService.HsdpDeepLinkServiceListener r8, Map r9, boolean r10) {
        Intent r3 = zzq.b(r6, r7, r5.getPackageName(), r9);
        r3.addFlags(C.BUFFER_FLAG_LAST_SAMPLE);
        r3.addFlags(262144);
        if (r5.getPackageManager().resolveActivity(r3, 65536) == null) goto L9;
        k();
        Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity found.");
        r5.startActivityForResult(r3, 0);
        r8.onDeepLinkStarted();
        if (r10 == false) goto L16;
        r(r6, r8, r9, (zze) this.f34432b.zza(), r5);
        return;
    L16:
        return;
    L9:
        if (this.f34434d == false) goto L14;
        Log.i("HsdpDeepLinkServiceImpl", "HSDP Activity not found. Ignoring error and still showing HPOA affordance.");
        if (r10 == false) goto L17;
        r(r6, r8, r9, (zze) this.f34432b.zza(), r5);
        return;
    L17:
        return;
    L14:
        r5.startActivityForResult(zzq.a(r6, r7, r9), 0);
    }

    private final void q(String r17, String r18, HsdpDeepLinkService.HsdpDeepLinkServiceListener r19, Map r20, boolean r21, byte[] r22) {
        r19.getClass();
        long r6 = SystemClock.elapsedRealtime();
        if (Log.isLoggable("HsdpDeepLinkServiceImpl", 4) == false) goto L5;
        Log.i("HsdpDeepLinkServiceImpl", "open: targetAppPackageName=" + r17 + ", lastTargetAppPackageName=" + this.f34437g);
    L5:
        m();
        this.f34437g = r17;
        Context r3 = this.f34431a;
        Intent r8 = zzq.b(r17, r18, r3.getPackageName(), r20);
        boolean r9 = this.f34435e;
        if (r9 == true) goto L8;
    L37:
        Activity r4 = (Activity) r3;
        if (this.f34439i == null) goto L46;
        boolean r5 = false;
        if (this.f34436f == false) goto L43;
        if (r9 == true) goto L43;
        r5 = true;
    L43:
        p(r4, r17, r18, r19, r20, r5);
        return;
    L46:
        throw new IllegalStateException("hsdpLoadingPanel cannot be null when using activity-based HSDP.");
    L8:
        if (HsdpFeatureHelper.isFeatureEnabled(r3, HsdpFeature.SERVICE_BASED_HSDP) == false) goto L37;
        Uri r10 = r8.getData();
        if (r10 != null) goto L13;
        Bundle r7 = new Bundle();
        r7.putString("errorMessage", "Deeplink URL is null.");
        r19.onError(r7);
        return;
    L13:
        String r12 = r10.toString();
        if ((r3 instanceof Activity) == true) goto L24;
        Intent r11 = new Intent(r3, HsdpShimActivity.class);
        r11.putExtra("target_package_name", r17);
        r11.putExtra("referrer", r18);
        r11.putExtra("auto_trigger", r21);
        r11.putExtra("deeplink_url", r12);
        r11.putExtra("request_timestamp_ms", r6);
        if (r20 == null) goto L22;
        Bundle r13 = new Bundle();
        Iterator r14 = r20.entrySet().iterator();
    L19:
        if (r14.hasNext() == false) goto L21;
        Map.Entry r15 = (Map.Entry) r14.next();
        r13.putString((String) r15.getKey(), (String) r15.getValue());
        goto L19
    L21:
        r11.putExtra("extra_query_params_bundle", r13);
    L22:
        r11.addFlags(262144);
        r11.addFlags(268435456);
        Log.i("HsdpDeepLinkServiceImpl", "Starting HSDP Shim Activity.");
        r3.startActivity(r11);
        return;
    L24:
        Activity r16 = (Activity) r3;
        HsdpDeepLinkService.HsdpDeepLinkServiceListener r110 = o(r19, r16, r17, r18, r20);
        if (this.f34436f == false) goto L27;
        zzbc r111 = this;
        String r23 = r17;
        ((zze) this.f34432b.zza()).a(r23, r110, new zzaq(this, r17, r18, r19, null), r20);
    L28:
        zzbi r24 = r111.f34441k;
        if (r24 == null) goto L32;
        r24.i(r16, new zzbh(r23, r18, r19, r20, r21, r6, zza.c(r16), zza.b(r16), null, UUID.randomUUID().toString()));
    L32:
        com.google.android.gms.internal.playcore_hsdp.zzg r25 = r111.f34433c;
        if (((zzr) r25.zza()).zzf() == true) goto L35;
        r111.k();
    L35:
        ((zzr) r25.zza()).b(r17, r12, r16.getWindow().getDecorView().getWindowToken(), zza.c(r16), zza.b(r16), r21, false, r6, r110, null);
        return;
    L27:
        r23 = r17;
        r111 = this;
        goto L28
    }

    private static void r(String r6, HsdpDeepLinkService.HsdpDeepLinkServiceListener r7, Map r8, zze r9, Activity r10) {
        r9.c(r6, zza.c(r10), zza.b(r10), r7, r8);
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService
    public final void a(String r8, String r9, HsdpDeepLinkService.HsdpDeepLinkServiceListener r10, Map r11, boolean r12) {
        q(r8, r9, r10, r11, r12, null);
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService
    public final void b(String r3) {
        ((zzr) this.f34433c.zza()).zzc(r3);
        j();
        zzbi r4 = this.f34441k;
        if (r4 == null) goto L6;
        Log.i("HsdpDeepLinkServiceImpl", "Removing session from activeSessions endSession");
        r4.h((Activity) this.f34431a);
        return;
    }

    @Override // com.google.android.play.core.hsdp.service.HsdpDeepLinkService
    public final void c(List r3, HsdpDeepLinkService.HsdpPrewarmListener r4) {
        r4.getClass();
        if (HsdpFeatureHelper.isFeatureEnabled(this.f34431a, HsdpFeature.SERVICE_BASED_HSDP_PREWARM) == true) goto L6;
        Bundle r5 = new Bundle();
        r5.putInt("errorCode", 1);
        r5.putString("errorMessage", "Prewarm is disabled by experiment.");
        r4.onError(r5);
        return;
    L6:
        ((zzr) this.f34433c.zza()).a(r3, r4);
    }

    final void j() {
        if (this.f34438h == false) goto L14;
        Context r3 = this.f34431a;
        zzbm r4 = this.f34439i;
        Activity r5 = (Activity) r3;
        if (r4 == null) goto L12;
        r4.b();
        if (this.f34440j == null) goto L13;
        r5.getApplication().unregisterActivityLifecycleCallbacks(this.f34440j);
        this.f34440j = null;
        return;
    L13:
        return;
    L12:
        throw new IllegalStateException("hsdpLoadingPanel cannot be null when loading panel is enabled.");
    }

    final void k() {
        if (this.f34438h == false) goto L17;
        Context r3 = this.f34431a;
        zzbm r4 = this.f34439i;
        Activity r5 = (Activity) r3;
        if (r4 == null) goto L15;
        if (r4.f34474c == null) goto L10;
        return;
    L10:
        if (this.f34440j == null) goto L12;
        r5.getApplication().unregisterActivityLifecycleCallbacks(this.f34440j);
    L12:
        this.f34440j = new zzas(this, r5);
        r5.getApplication().registerActivityLifecycleCallbacks(this.f34440j);
        r4.c();
        return;
    L15:
        throw new IllegalStateException("hsdpLoadingPanel cannot be null when enabling loading panel.");
    }

    final void l(zzbh r13, int r14, int r15) {
        String r3 = r13.f34452b;
        String r4 = r13.f34453c;
        Context r5 = this.f34431a;
        String r6 = r5.getPackageName();
        Map r7 = r13.f34455e;
        String r8 = zzq.b(r3, r4, r6, r7).getDataString();
        r8.getClass();
        if (this.f34438h == true) goto L5;
    L7:
        zzr r9 = (zzr) this.f34433c.zza();
        Activity r10 = (Activity) r5;
        r9.b(r3, r8, r10.getWindow().getDecorView().getWindowToken(), r14, r15, r13.f34456f, true, r13.f34457g, o(r13.f34454d, r10, r3, r4, r7), r13.f34458h);
        return;
    L5:
        if (((zzr) this.f34433c.zza()).zzf() == true) goto L7;
        k();
        goto L7
    }

    final void m() {
        zzbb r3 = this.f34442l;
        if (r3 == null) goto L6;
        r3.a();
        return;
    }
}
