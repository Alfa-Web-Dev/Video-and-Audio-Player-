package com.google.android.libraries.ads.mobile.sdk.common;

import ads_mobile_sdk.d21;
import ads_mobile_sdk.dx2;
import ads_mobile_sdk.e21;
import ads_mobile_sdk.ma3;
import ads_mobile_sdk.ov2;
import ads_mobile_sdk.sx2;
import ads_mobile_sdk.vh0;
import ads_mobile_sdk.vx2;
import ads_mobile_sdk.z24;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b&\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J)\u0010\u000e\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdPreloader;", "AdT", "", "Lads_mobile_sdk/ma3;", "requestType", "<init>", "(Lads_mobile_sdk/ma3;)V", "", "preloadId", "Lcom/google/android/libraries/ads/mobile/sdk/common/PreloadConfiguration;", "preloadConfiguration", "Lcom/google/android/libraries/ads/mobile/sdk/common/PreloadCallback;", "preloadCallback", "", "c", "(Ljava/lang/String;Lcom/google/android/libraries/ads/mobile/sdk/common/PreloadConfiguration;Lcom/google/android/libraries/ads/mobile/sdk/common/PreloadCallback;)Z", "a", "(Ljava/lang/String;)Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
public abstract class AdPreloader<AdT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ma3 f33650a;

    public AdPreloader(ma3 r3) {
        Intrinsics.h(r3, "requestType");
        this.f33650a = r3;
    }

    public boolean a(String r6) {
        Intrinsics.h(r6, "preloadId");
        e21.f3361a.getClass();
        vx2 r3 = (vx2) ((vh0) d21.a()).f16784z1.get();
        ma3 r4 = this.f33650a;
        r3.getClass();
        Intrinsics.h(r4, "requestType");
        Intrinsics.h(r6, "configurationId");
        return ((Boolean) BuildersKt.e(new z24(), new sx2(r4, r3, r6, null))).booleanValue();
    }

    public boolean b(String r6) {
        Intrinsics.h(r6, "preloadId");
        e21.f3361a.getClass();
        vx2 r3 = (vx2) ((vh0) d21.a()).f16784z1.get();
        ma3 r4 = this.f33650a;
        r3.getClass();
        Intrinsics.h(r4, "requestType");
        Intrinsics.h(r6, "configurationId");
        return ((Boolean) BuildersKt.e(new z24(), new ov2(r4, r3, r6, null))).booleanValue();
    }

    public boolean c(String r11, PreloadConfiguration r12, PreloadCallback r13) {
        Intrinsics.h(r11, "preloadId");
        Intrinsics.h(r12, "preloadConfiguration");
        e21.f3361a.getClass();
        vx2 r4 = (vx2) ((vh0) d21.a()).f16784z1.get();
        ma3 r6 = this.f33650a;
        r4.getClass();
        Intrinsics.h(r6, "requestType");
        Intrinsics.h(r11, "preloadId");
        Intrinsics.h(r12, "preloadConfiguration");
        return ((Boolean) BuildersKt.e(new z24(), new dx2(r4, r11, r6, r12, r13, null))).booleanValue();
    }
}
