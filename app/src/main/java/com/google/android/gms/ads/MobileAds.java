package com.google.android.gms.ads;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/google/android/gms/ads/MobileAds;", "", "Lcom/google/android/gms/ads/RequestConfiguration;", "getRequestConfiguration", "()Lcom/google/android/gms/ads/RequestConfiguration;", "Lcom/google/android/gms/ads/VersionInfo;", "getVersion", "()Lcom/google/android/gms/ads/VersionInfo;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public final class MobileAds {

    @NotNull
    public static final MobileAds INSTANCE = null;

    static {
        INSTANCE = new MobileAds();
    }

    private MobileAds() {
    }

    @JvmStatic
    @NotNull
    public static final RequestConfiguration getRequestConfiguration() {
        com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration r3 = com.google.android.libraries.ads.mobile.sdk.MobileAds.f33567a.c();
        int r4 = r3.f().d();
        int r5 = r3.g().d();
        String r6 = r3.d().h();
        List r7 = r3.h();
        String r8 = r3.b().name();
        AgeRestrictedTreatment r9 = AgeRestrictedTreatment.UNSPECIFIED;
        return new RequestConfiguration(r4, r5, r6, r7, (AgeRestrictedTreatment) Enum.valueOf(AgeRestrictedTreatment.class, r8));
    }

    @JvmStatic
    @NotNull
    public static final VersionInfo getVersion() {
        com.google.android.libraries.ads.mobile.sdk.common.VersionInfo r3 = com.google.android.libraries.ads.mobile.sdk.MobileAds.f33567a.d();
        return new VersionInfo(r3.a(), r3.c(), r3.b());
    }
}
