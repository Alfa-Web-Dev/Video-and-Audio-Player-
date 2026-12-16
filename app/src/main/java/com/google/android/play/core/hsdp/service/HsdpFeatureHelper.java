package com.google.android.play.core.hsdp.service;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
@Keep
public final class HsdpFeatureHelper {
    private HsdpFeatureHelper() {
    }

    @Keep
    public static boolean isFeatureEnabled(@NonNull Context r3, @NonNull HsdpFeature r4) {
        HsdpFeature r5 = HsdpFeature.SERVICE_BASED_HSDP;
        int r6 = r4.ordinal();
        if (r6 != 0) goto L5;
        boolean r7 = shouldAttemptServiceBasedHsdp(r3);
    L16:
        if (r7 == true) goto L19;
        return false;
    L19:
        if (isServiceBasedHsdpSupported(r3) == true) goto L21;
        return false;
    L21:
        return isServiceAvailable(r3);
    L5:
        if (r6 != 1) goto L7;
        r7 = shouldAttemptPrewarm(r3);
        goto L16
    L7:
        if (r6 != 2) goto L9;
        r7 = shouldAttemptHpoa(r3);
        goto L16
    L9:
        if (r6 != 3) goto L12;
        r7 = shouldAttemptServiceBasedHpoa(r3);
        goto L16
    L12:
        throw new RuntimeException(null, null);
    }

    private static boolean isServiceAvailable(Context r3) {
        Intent r4 = HsdpDeepLinkServiceFactory.createHsdpServiceIntent();
        List<ResolveInfo> r5 = r3.getPackageManager().queryIntentServices(r4, 0);
        if (r5 != null) goto L5;
    L8:
        return false;
    L5:
        if (r5.isEmpty() == true) goto L8;
        return true;
    }

    private static boolean isServiceBasedHsdpSupported(Context r3) {
        if (com.google.android.gms.internal.playcore_hsdp.zzf.zza(r3) < 80512000) goto L6;
        return true;
    L6:
        return false;
    }

    static boolean shouldAttemptHpoa(Context r3) {
        return zzbd.b(r3, "flag_enable_hpoa");
    }

    static boolean shouldAttemptPrewarm(Context r3) {
        return zzbd.b(r3, "flag_enable_hsdp_service_prewarm");
    }

    static boolean shouldAttemptServiceBasedHpoa(Context r3) {
        return zzbd.b(r3, "flag_enable_hpoa_in_hsdp_service");
    }

    static boolean shouldAttemptServiceBasedHsdp(Context r3) {
        return zzbd.b(r3, "flag_enable_hsdp_service");
    }
}
