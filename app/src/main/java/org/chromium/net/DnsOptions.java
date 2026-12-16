package org.chromium.net;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresOptIn;
import java.time.Duration;
import java.util.Objects;

/* JADX INFO: loaded from: classes7.dex */
public final class DnsOptions {

    @Nullable
    private final Boolean mEnableStaleDns;

    @Nullable
    private final Boolean mPersistHostCache;

    @Nullable
    private final Long mPersistHostCachePeriodMillis;

    @Nullable
    private final Boolean mPreestablishConnectionsToStaleDnsResults;

    @Nullable
    private final StaleDnsOptions mStaleDnsOptions;

    @Nullable
    private final Boolean mUseBuiltInDnsResolver;

    public static final class Builder {

        @Nullable
        private Boolean mEnableStaleDns;

        @Nullable
        private Boolean mPersistHostCache;

        @Nullable
        private Long mPersistHostCachePeriodMillis;

        @Nullable
        private Boolean mPreestablishConnectionsToStaleDnsResults;

        @Nullable
        private StaleDnsOptions mStaleDnsOptions;

        @Nullable
        private Boolean mUseBuiltInDnsResolver;

        /* JADX INFO: renamed from: -$$Nest$fgetmEnableStaleDns, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m436$$Nest$fgetmEnableStaleDns(Builder r3) {
            return r3.mEnableStaleDns;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmPersistHostCache, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m437$$Nest$fgetmPersistHostCache(Builder r3) {
            return r3.mPersistHostCache;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmPersistHostCachePeriodMillis, reason: not valid java name */
        static /* bridge */ /* synthetic */ Long m438$$Nest$fgetmPersistHostCachePeriodMillis(Builder r3) {
            return r3.mPersistHostCachePeriodMillis;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmPreestablishConnectionsToStaleDnsResults, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m439$$Nest$fgetmPreestablishConnectionsToStaleDnsResults(Builder r3) {
            return r3.mPreestablishConnectionsToStaleDnsResults;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmStaleDnsOptions, reason: not valid java name */
        static /* bridge */ /* synthetic */ StaleDnsOptions m440$$Nest$fgetmStaleDnsOptions(Builder r3) {
            return r3.mStaleDnsOptions;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmUseBuiltInDnsResolver, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m441$$Nest$fgetmUseBuiltInDnsResolver(Builder r3) {
            return r3.mUseBuiltInDnsResolver;
        }

        Builder() {
        }

        public DnsOptions build() {
            return new DnsOptions(this);
        }

        public Builder enableStaleDns(boolean r3) {
            this.mEnableStaleDns = Boolean.valueOf(r3);
            return this;
        }

        public Builder persistHostCache(boolean r3) {
            this.mPersistHostCache = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder preestablishConnectionsToStaleDnsResults(boolean r3) {
            this.mPreestablishConnectionsToStaleDnsResults = Boolean.valueOf(r3);
            return this;
        }

        @RequiresApi(api = 26)
        public Builder setPersistDelay(@NonNull Duration r3) {
            Objects.requireNonNull(r3);
            setPersistHostCachePeriodMillis(f.a(r3));
            return this;
        }

        public Builder setPersistHostCachePeriodMillis(long r3) {
            this.mPersistHostCachePeriodMillis = Long.valueOf(r3);
            return this;
        }

        public Builder setStaleDnsOptions(StaleDnsOptions r3) {
            this.mStaleDnsOptions = r3;
            return this;
        }

        public Builder useBuiltInDnsResolver(boolean r3) {
            this.mUseBuiltInDnsResolver = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setStaleDnsOptions(StaleDnsOptions.Builder r3) {
            setStaleDnsOptions(r3.build());
            return this;
        }
    }

    @RequiresOptIn
    public @interface Experimental {
    }

    public static class StaleDnsOptions {

        @Nullable
        private final Boolean mAllowCrossNetworkUsage;

        @Nullable
        private final Long mFreshLookupTimeoutMillis;

        @Nullable
        private final Long mMaxExpiredDelayMillis;

        @Nullable
        private final Boolean mUseStaleOnNameNotResolved;

        public static final class Builder {
            private Boolean mAllowCrossNetworkUsage;
            private Long mFreshLookupTimeoutMillis;
            private Long mMaxExpiredDelayMillis;
            private Boolean mUseStaleOnNameNotResolved;

            /* JADX INFO: renamed from: -$$Nest$fgetmAllowCrossNetworkUsage, reason: not valid java name */
            static /* bridge */ /* synthetic */ Boolean m442$$Nest$fgetmAllowCrossNetworkUsage(Builder r3) {
                return r3.mAllowCrossNetworkUsage;
            }

            /* JADX INFO: renamed from: -$$Nest$fgetmFreshLookupTimeoutMillis, reason: not valid java name */
            static /* bridge */ /* synthetic */ Long m443$$Nest$fgetmFreshLookupTimeoutMillis(Builder r3) {
                return r3.mFreshLookupTimeoutMillis;
            }

            /* JADX INFO: renamed from: -$$Nest$fgetmMaxExpiredDelayMillis, reason: not valid java name */
            static /* bridge */ /* synthetic */ Long m444$$Nest$fgetmMaxExpiredDelayMillis(Builder r3) {
                return r3.mMaxExpiredDelayMillis;
            }

            /* JADX INFO: renamed from: -$$Nest$fgetmUseStaleOnNameNotResolved, reason: not valid java name */
            static /* bridge */ /* synthetic */ Boolean m445$$Nest$fgetmUseStaleOnNameNotResolved(Builder r3) {
                return r3.mUseStaleOnNameNotResolved;
            }

            Builder() {
            }

            public Builder allowCrossNetworkUsage(boolean r3) {
                this.mAllowCrossNetworkUsage = Boolean.valueOf(r3);
                return this;
            }

            public StaleDnsOptions build() {
                return new StaleDnsOptions(this);
            }

            @RequiresApi(26)
            public Builder setFreshLookupTimeout(@NonNull Duration r3) {
                Objects.requireNonNull(r3);
                setFreshLookupTimeoutMillis(f.a(r3));
                return this;
            }

            public Builder setFreshLookupTimeoutMillis(long r3) {
                this.mFreshLookupTimeoutMillis = Long.valueOf(r3);
                return this;
            }

            @RequiresApi(26)
            public Builder setMaxExpiredDelay(@NonNull Duration r3) {
                Objects.requireNonNull(r3);
                setMaxExpiredDelayMillis(f.a(r3));
                return this;
            }

            public Builder setMaxExpiredDelayMillis(long r3) {
                this.mMaxExpiredDelayMillis = Long.valueOf(r3);
                return this;
            }

            public Builder useStaleOnNameNotResolved(boolean r3) {
                this.mUseStaleOnNameNotResolved = Boolean.valueOf(r3);
                return this;
            }
        }

        StaleDnsOptions(Builder r3) {
            this.mFreshLookupTimeoutMillis = Builder.m443$$Nest$fgetmFreshLookupTimeoutMillis(r3);
            this.mMaxExpiredDelayMillis = Builder.m444$$Nest$fgetmMaxExpiredDelayMillis(r3);
            this.mAllowCrossNetworkUsage = Builder.m442$$Nest$fgetmAllowCrossNetworkUsage(r3);
            this.mUseStaleOnNameNotResolved = Builder.m445$$Nest$fgetmUseStaleOnNameNotResolved(r3);
        }

        public static Builder builder() {
            return new Builder();
        }

        @Nullable
        public Boolean getAllowCrossNetworkUsage() {
            return this.mAllowCrossNetworkUsage;
        }

        @Nullable
        public Long getFreshLookupTimeoutMillis() {
            return this.mFreshLookupTimeoutMillis;
        }

        @Nullable
        public Long getMaxExpiredDelayMillis() {
            return this.mMaxExpiredDelayMillis;
        }

        @Nullable
        public Boolean getUseStaleOnNameNotResolved() {
            return this.mUseStaleOnNameNotResolved;
        }
    }

    DnsOptions(Builder r3) {
        this.mEnableStaleDns = Builder.m436$$Nest$fgetmEnableStaleDns(r3);
        this.mStaleDnsOptions = Builder.m440$$Nest$fgetmStaleDnsOptions(r3);
        this.mPersistHostCachePeriodMillis = Builder.m438$$Nest$fgetmPersistHostCachePeriodMillis(r3);
        this.mPreestablishConnectionsToStaleDnsResults = Builder.m439$$Nest$fgetmPreestablishConnectionsToStaleDnsResults(r3);
        this.mUseBuiltInDnsResolver = Builder.m441$$Nest$fgetmUseBuiltInDnsResolver(r3);
        this.mPersistHostCache = Builder.m437$$Nest$fgetmPersistHostCache(r3);
    }

    public static Builder builder() {
        return new Builder();
    }

    @Nullable
    public Boolean getEnableStaleDns() {
        return this.mEnableStaleDns;
    }

    @Nullable
    public Boolean getPersistHostCache() {
        return this.mPersistHostCache;
    }

    @Nullable
    public Long getPersistHostCachePeriodMillis() {
        return this.mPersistHostCachePeriodMillis;
    }

    @Nullable
    public Boolean getPreestablishConnectionsToStaleDnsResults() {
        return this.mPreestablishConnectionsToStaleDnsResults;
    }

    @Nullable
    public StaleDnsOptions getStaleDnsOptions() {
        return this.mStaleDnsOptions;
    }

    @Nullable
    public Boolean getUseBuiltInDnsResolver() {
        return this.mUseBuiltInDnsResolver;
    }
}
