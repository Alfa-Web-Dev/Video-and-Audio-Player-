package androidx.webkit;

import androidx.annotation.IntRange;

/* JADX INFO: loaded from: classes2.dex */
@Profile.ExperimentalUrlPrefetch
@Deprecated
public class SpeculativeLoadingConfig {
    private final int mMaxPrefetches;
    private final int mMaxPrerenders;
    private final int mPrefetchTTLSeconds;

    @Profile.ExperimentalUrlPrefetch
    public static final class Builder {
        private int mMaxPrefetches;
        private int mMaxPrerenders;
        private int mPrefetchTTLSeconds;

        public Builder() {
        }

        @Profile.ExperimentalUrlPrefetch
        public SpeculativeLoadingConfig build() {
            return new SpeculativeLoadingConfig(this.mPrefetchTTLSeconds, this.mMaxPrefetches, this.mMaxPrerenders, null);
        }

        public Builder setMaxPrefetches(@IntRange(from = 1) int r3) {
            if (r3 < 1) goto L7;
            this.mMaxPrefetches = r3;
            return this;
        L7:
            throw new IllegalArgumentException("Max prefetches must be greater than 0");
        }

        public Builder setMaxPrerenders(@IntRange(from = 1) int r3) {
            if (r3 < 1) goto L7;
            this.mMaxPrerenders = r3;
            return this;
        L7:
            throw new IllegalArgumentException("Max prerenders must be greater than 0");
        }

        public Builder setPrefetchTtlSeconds(@IntRange(from = 1) int r3) {
            if (r3 <= 0) goto L6;
            this.mPrefetchTTLSeconds = r3;
            return this;
        L6:
            throw new IllegalArgumentException("Prefetch TTL must be greater than 0");
        }
    }

    /* synthetic */ SpeculativeLoadingConfig(int r3, int r4, int r5, h r6) {
        this(r3, r4, r5);
    }

    @IntRange(from = 1)
    public int getMaxPrefetches() {
        return this.mMaxPrefetches;
    }

    @IntRange(from = 1)
    @Profile.ExperimentalUrlPrefetch
    public int getMaxPrerenders() {
        return this.mMaxPrerenders;
    }

    @IntRange(from = 1)
    public int getPrefetchTtlSeconds() {
        return this.mPrefetchTTLSeconds;
    }

    private SpeculativeLoadingConfig(int r3, int r4, int r5) {
        this.mPrefetchTTLSeconds = r3;
        this.mMaxPrefetches = r4;
        this.mMaxPrerenders = r5;
    }
}
