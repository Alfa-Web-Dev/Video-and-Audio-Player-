package com.google.android.play.core.hsdp.service;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.util.Log;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class HsdpDeepLinkServiceFactory {
    private static final String HPOA_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hpoa.service.HpoaService";
    private static final String HPOA_SERVICE_CLASS_NAME_FOR_TESTING = "com.google.android.play.core.hsdp.testapp.FakeHpoaService";
    private static final String HSDP_SERVICE_CLASS_NAME = "com.google.android.finsky.inlinedetails.hsdp.service.HsdpService";

    private HsdpDeepLinkServiceFactory() {
    }

    @NonNull
    @Keep
    public static HsdpDeepLinkService create(@NonNull Activity r3) {
        return create(r3, false);
    }

    private static Intent createHpoaServiceIntent(Context r3, boolean r4) {
        if (r4 == false) goto L6;
        return new Intent().setClassName(r3.getPackageName(), HPOA_SERVICE_CLASS_NAME_FOR_TESTING);
    L6:
        return new Intent().setClassName("com.android.vending", HPOA_SERVICE_CLASS_NAME);
    }

    static Intent createHsdpServiceIntent() {
        return new Intent().setClassName("com.android.vending", HSDP_SERVICE_CLASS_NAME);
    }

    private static HsdpDeepLinkService createInternal(final Context r9, boolean r10, boolean r11, boolean r12, boolean r13) {
        if (r11 == false) goto L4;
    L8:
        if (r10 == false) goto L15;
        if ((r9 instanceof Activity) == true) goto L15;
        throw new IllegalArgumentException("Context must be an Activity when enabling loading panel.");
    L15:
        if (r13 == true) goto L17;
    L19:
        boolean r8 = false;
    L20:
        if (r13 == false) goto L24;
        if (r8 == true) goto L24;
        Log.w("HsdpDeepLinkServiceFactory", "HPOA was enabled but Context is not an Activity. Disabling HPOA.");
    L24:
        if (ActivityManager.isRunningInTestHarness() == false) goto L26;
    L29:
        final boolean r4 = true;
    L32:
        return new zzbc(r9, com.google.android.gms.internal.playcore_hsdp.zzj.zza(new zzao(r9, r4)), com.google.android.gms.internal.playcore_hsdp.zzj.zza(new zzap(r9)), r4, r11, r10, r12, r8);
    L26:
        if (Build.VERSION.SDK_INT >= 29) goto L28;
    L30:
        r4 = false;
        goto L32
    L28:
        if (a.a() == false) goto L30;
    L17:
        if ((r9 instanceof Activity) == false) goto L19;
        r8 = true;
        goto L20
    L4:
        if ((r9 instanceof Activity) == true) goto L8;
        throw new IllegalArgumentException("Context must be an Activity when using activity-based HSDP.");
    }

    static /* synthetic */ zze lambda$createInternal$0(Context r3, boolean r4) {
        return new zzp(createHpoaServiceIntent(r3, r4), (Activity) r3);
    }

    static /* synthetic */ zzr lambda$createInternal$1(Context r3) {
        return zzs.a(createHsdpServiceIntent(), r3);
    }

    @NonNull
    @Keep
    public static HsdpDeepLinkService create(@NonNull Activity r3, boolean r4) {
        return create(r3, r4, false);
    }

    @NonNull
    @Keep
    public static HsdpDeepLinkService create(@NonNull Activity r3, boolean r4, boolean r5) {
        return createInternal(r3, r4, r5, false, !r5);
    }

    @NonNull
    @Keep
    public static HsdpDeepLinkService create(@NonNull Activity r3, boolean r4, boolean r5, boolean r6) {
        return createInternal(r3, r4, r5, r6, !r5);
    }

    @NonNull
    @Keep
    public static HsdpDeepLinkService create(@NonNull Activity r3, boolean r4, boolean r5, boolean r6, boolean r7) {
        return createInternal(r3, r4, r5, r6, r7);
    }

    @NonNull
    @Keep
    public static HsdpDeepLinkService create(@NonNull Context r3) {
        return createInternal(r3, false, true, false, false);
    }
}
