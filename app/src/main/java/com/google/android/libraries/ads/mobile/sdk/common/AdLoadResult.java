package com.google.android.libraries.ads.mobile.sdk.common;

import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.inmobi.unification.sdk.InitializationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u0000*\n\b\u0000\u0010\u0001 \u0001*\u00020\u00022\u00020\u0003:\u0002\u0004\u0005\u0082\u0001\u0002\u0006\u0007ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\bÀ\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadResult;", "AdT", "Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "", "Failure", InitializationStatus.SUCCESS, "Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadResult$Failure;", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadResult$Success;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface AdLoadResult<AdT extends Ad> {

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadResult$Failure;", "Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "AdT", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadResult;", "Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError;", "error", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError;)V", "a", "Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError;", "()Lcom/google/android/libraries/ads/mobile/sdk/common/LoadAdError;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Failure<AdT extends Ad> implements AdLoadResult<AdT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final LoadAdError f33648a;

        public Failure(LoadAdError r3) {
            Intrinsics.h(r3, "error");
            this.f33648a = r3;
        }

        public final LoadAdError a() {
            return this.f33648a;
        }
    }

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00010\u0003B\u000f\u0012\u0006\u0010\u0004\u001a\u00028\u0001¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00028\u00018\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\u0007\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadResult$Success;", "Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "AdT", "Lcom/google/android/libraries/ads/mobile/sdk/common/AdLoadResult;", "ad", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;)V", "a", "Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "()Lcom/google/android/libraries/ads/mobile/sdk/common/Ad;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Success<AdT extends Ad> implements AdLoadResult<AdT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Ad f33649a;

        public Success(Ad r3) {
            Intrinsics.h(r3, "ad");
            this.f33649a = r3;
        }

        public final Ad a() {
            return this.f33649a;
        }
    }
}
