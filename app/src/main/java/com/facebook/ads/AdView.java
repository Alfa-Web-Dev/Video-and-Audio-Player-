package com.facebook.ads;

import android.content.Context;
import android.content.res.Configuration;
import android.widget.RelativeLayout;
import androidx.annotation.Keep;
import com.facebook.ads.internal.api.AdViewApi;
import com.facebook.ads.internal.api.AdViewParentApi;
import com.facebook.ads.internal.bench.Benchmark;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;
import com.facebook.infer.annotation.Nullsafe;

/* JADX INFO: loaded from: classes3.dex */
@Keep
@Nullsafe(Nullsafe.Mode.LOCAL)
public class AdView extends RelativeLayout implements Ad {
    private final AdViewApi mAdViewApi;
    private final AdViewParentApi mAdViewParentApi;

    @Keep
    public interface AdViewLoadConfig extends Ad.LoadAdConfig {
    }

    @Keep
    public interface AdViewLoadConfigBuilder extends Ad.LoadConfigBuilder {
        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        /* bridge */ /* synthetic */ default Ad.LoadAdConfig build() {
            return build();
        }

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        AdViewLoadConfig build();

        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        AdViewLoadConfigBuilder withAdListener(AdListener r3);

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        /* bridge */ /* synthetic */ default Ad.LoadConfigBuilder withBid(String r3) {
            return withBid(r3);
        }

        @Override // com.facebook.ads.Ad.LoadConfigBuilder
        @Benchmark(failAtMillis = 5, warnAtMillis = 1)
        AdViewLoadConfigBuilder withBid(String r3);
    }

    @Benchmark
    public AdView(Context r7, String r8, AdSize r9) {
        super(r7);
        AdViewParentApi r4 = new AnonymousClass1(this);
        this.mAdViewParentApi = r4;
        this.mAdViewApi = DynamicLoaderFactory.makeLoader(r7).createAdViewApi(r7, r8, r9, r4, this);
    }

    static /* synthetic */ void access$001(AdView r3, Configuration r4) {
        super.onConfigurationChanged(r4);
    }

    @Benchmark(failAtMillis = 5, warnAtMillis = 1)
    public AdViewLoadConfigBuilder buildLoadAdConfig() {
        return this.mAdViewApi.buildLoadAdConfig();
    }

    @Override // com.facebook.ads.Ad
    public void destroy() {
        this.mAdViewApi.destroy();
    }

    @Override // com.facebook.ads.Ad
    public String getPlacementId() {
        return this.mAdViewApi.getPlacementId();
    }

    @Override // com.facebook.ads.Ad
    public boolean isAdInvalidated() {
        return this.mAdViewApi.isAdInvalidated();
    }

    @Override // com.facebook.ads.Ad
    @Benchmark
    public void loadAd() {
        this.mAdViewApi.loadAd();
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration r3) {
        this.mAdViewApi.onConfigurationChanged(r3);
    }

    @Override // com.facebook.ads.Ad
    @Deprecated
    public void setExtraHints(ExtraHints r3) {
        this.mAdViewApi.setExtraHints(r3);
    }

    @Benchmark
    public void loadAd(AdViewLoadConfig r3) {
        this.mAdViewApi.loadAd(r3);
    }

    @Benchmark
    public AdView(Context r7, String r8, String r9) throws Exception {
        super(r7);
        AdViewParentApi r4 = new AnonymousClass1(this);
        this.mAdViewParentApi = r4;
        this.mAdViewApi = DynamicLoaderFactory.makeLoader(r7).createAdViewApi(r7, r8, r9, r4, this);
    }
}
