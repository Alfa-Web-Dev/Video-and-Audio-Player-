package com.malmstein.fenster.nativead;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.rocks.themelibrary.NativeAdType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0011\u001a\u0004\b\r\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/malmstein/fenster/nativead/BoundNativeAd;", "", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;", "ad", "Lcom/rocks/themelibrary/NativeAdType;", "type", "Lcom/malmstein/fenster/nativead/NativeAdColor;", "color", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;Lcom/rocks/themelibrary/NativeAdType;Lcom/malmstein/fenster/nativead/NativeAdColor;)V", "a", "Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;", "()Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAd;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lcom/rocks/themelibrary/NativeAdType;", "c", "()Lcom/rocks/themelibrary/NativeAdType;", "Lcom/malmstein/fenster/nativead/NativeAdColor;", "()Lcom/malmstein/fenster/nativead/NativeAdColor;", "texture_library_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class BoundNativeAd {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final NativeAd f50760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NativeAdType f50761b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final NativeAdColor f50762c;

    public BoundNativeAd(NativeAd r3, NativeAdType r4, NativeAdColor r5) {
        Intrinsics.h(r3, "ad");
        Intrinsics.h(r4, "type");
        Intrinsics.h(r5, "color");
        this.f50760a = r3;
        this.f50761b = r4;
        this.f50762c = r5;
    }

    public final NativeAd a() {
        return this.f50760a;
    }

    public final NativeAdColor b() {
        return this.f50762c;
    }

    public final NativeAdType c() {
        return this.f50761b;
    }
}
