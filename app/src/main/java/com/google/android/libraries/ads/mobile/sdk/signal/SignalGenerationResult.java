package com.google.android.libraries.ads.mobile.sdk.signal;

import com.inmobi.unification.sdk.InitializationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\u0002\u0003\u0082\u0001\u0002\u0004\u0005ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0006À\u0006\u0001"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalGenerationResult;", "", "Failure", InitializationStatus.SUCCESS, "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalGenerationResult$Failure;", "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalGenerationResult$Success;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
public interface SignalGenerationResult {

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalGenerationResult$Failure;", "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalGenerationResult;", "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError;", "error", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError;)V", "a", "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError;", "getError", "()Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalError;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Failure implements SignalGenerationResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SignalError f33998a;

        public Failure(SignalError r3) {
            Intrinsics.h(r3, "error");
            this.f33998a = r3;
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalGenerationResult$Success;", "Lcom/google/android/libraries/ads/mobile/sdk/signal/SignalGenerationResult;", "Lcom/google/android/libraries/ads/mobile/sdk/signal/Signal;", "signal", "<init>", "(Lcom/google/android/libraries/ads/mobile/sdk/signal/Signal;)V", "a", "Lcom/google/android/libraries/ads/mobile/sdk/signal/Signal;", "getSignal", "()Lcom/google/android/libraries/ads/mobile/sdk/signal/Signal;", "ads-mobile-sdk_release"}, k = 1, mv = {1, 9, 0})
    public static final class Success implements SignalGenerationResult {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Signal f33999a;

        public Success(Signal r3) {
            Intrinsics.h(r3, "signal");
            this.f33999a = r3;
        }
    }
}
