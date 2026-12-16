package com.facebook.ads;

import androidx.annotation.Keep;
import com.facebook.ads.internal.bench.Benchmark;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public interface AdListener {
    @Benchmark
    void onAdClicked(Ad r3);

    @Benchmark
    void onAdLoaded(Ad r3);

    @Benchmark
    void onError(Ad r3, AdError r4);

    @Benchmark
    void onLoggingImpression(Ad r3);
}
