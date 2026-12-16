package com.google.ads.mediation.common;

import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.VersionInfo;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007¨\u0006\u0005"}, d2 = {"Lcom/google/ads/mediation/common/NativeAdHelper;", "", "()V", "runtimeGmaSdkListensToAdapterReportedImpressions", "", "common_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public final class NativeAdHelper {

    @NotNull
    public static final NativeAdHelper INSTANCE = null;

    static {
        INSTANCE = new NativeAdHelper();
    }

    private NativeAdHelper() {
    }

    @JvmStatic
    public static final boolean runtimeGmaSdkListensToAdapterReportedImpressions() {
        VersionInfo r3 = MobileAds.getVersion();
        Intrinsics.g(r3, "getVersion(...)");
        return VersionInfoCompareUtils.isVersionGreaterThanOrEqualTo(r3, new VersionInfo(24, 4, 0));
    }
}
