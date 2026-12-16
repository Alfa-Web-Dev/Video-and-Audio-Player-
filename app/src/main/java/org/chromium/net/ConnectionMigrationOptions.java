package org.chromium.net;

import androidx.annotation.Nullable;
import androidx.annotation.RequiresOptIn;

/* JADX INFO: loaded from: classes7.dex */
public final class ConnectionMigrationOptions {

    @Nullable
    private final Boolean mAllowNonDefaultNetworkUsage;

    @Nullable
    private final Boolean mAllowServerMigration;

    @Nullable
    private final Boolean mEnableDefaultNetworkMigration;

    @Nullable
    private final Boolean mEnablePathDegradationMigration;

    @Nullable
    private final Long mIdleMigrationPeriodSeconds;

    @Nullable
    private final Integer mMaxPathDegradingEagerMigrationsCount;

    @Nullable
    private final Long mMaxTimeOnNonDefaultNetworkSeconds;

    @Nullable
    private final Integer mMaxWriteErrorEagerMigrationsCount;

    @Nullable
    private final Boolean mMigrateIdleConnections;

    @Nullable
    private final Boolean mRetryPreHandshakeErrorsOnAlternateNetwork;

    public static class Builder {

        @Nullable
        private Boolean mAllowNonDefaultNetworkUsage;

        @Nullable
        private Boolean mAllowServerMigration;

        @Nullable
        private Boolean mEnableDefaultNetworkConnectionMigration;

        @Nullable
        private Boolean mEnablePathDegradationMigration;

        @Nullable
        private Long mIdleConnectionMigrationPeriodSeconds;

        @Nullable
        private Integer mMaxPathDegradingEagerMigrationsCount;

        @Nullable
        private Long mMaxTimeOnNonDefaultNetworkSeconds;

        @Nullable
        private Integer mMaxWriteErrorEagerMigrationsCount;

        @Nullable
        private Boolean mMigrateIdleConnections;

        @Nullable
        private Boolean mRetryPreHandshakeErrorsOnAlternateNetwork;

        /* JADX INFO: renamed from: -$$Nest$fgetmAllowNonDefaultNetworkUsage, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m426$$Nest$fgetmAllowNonDefaultNetworkUsage(Builder r3) {
            return r3.mAllowNonDefaultNetworkUsage;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmAllowServerMigration, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m427$$Nest$fgetmAllowServerMigration(Builder r3) {
            return r3.mAllowServerMigration;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmEnableDefaultNetworkConnectionMigration, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m428$$Nest$fgetmEnableDefaultNetworkConnectionMigration(Builder r3) {
            return r3.mEnableDefaultNetworkConnectionMigration;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmEnablePathDegradationMigration, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m429$$Nest$fgetmEnablePathDegradationMigration(Builder r3) {
            return r3.mEnablePathDegradationMigration;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmIdleConnectionMigrationPeriodSeconds, reason: not valid java name */
        static /* bridge */ /* synthetic */ Long m430$$Nest$fgetmIdleConnectionMigrationPeriodSeconds(Builder r3) {
            return r3.mIdleConnectionMigrationPeriodSeconds;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmMaxPathDegradingEagerMigrationsCount, reason: not valid java name */
        static /* bridge */ /* synthetic */ Integer m431$$Nest$fgetmMaxPathDegradingEagerMigrationsCount(Builder r3) {
            return r3.mMaxPathDegradingEagerMigrationsCount;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmMaxTimeOnNonDefaultNetworkSeconds, reason: not valid java name */
        static /* bridge */ /* synthetic */ Long m432$$Nest$fgetmMaxTimeOnNonDefaultNetworkSeconds(Builder r3) {
            return r3.mMaxTimeOnNonDefaultNetworkSeconds;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmMaxWriteErrorEagerMigrationsCount, reason: not valid java name */
        static /* bridge */ /* synthetic */ Integer m433$$Nest$fgetmMaxWriteErrorEagerMigrationsCount(Builder r3) {
            return r3.mMaxWriteErrorEagerMigrationsCount;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmMigrateIdleConnections, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m434$$Nest$fgetmMigrateIdleConnections(Builder r3) {
            return r3.mMigrateIdleConnections;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmRetryPreHandshakeErrorsOnAlternateNetwork, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m435$$Nest$fgetmRetryPreHandshakeErrorsOnAlternateNetwork(Builder r3) {
            return r3.mRetryPreHandshakeErrorsOnAlternateNetwork;
        }

        private Builder() {
        }

        @Experimental
        public Builder allowNonDefaultNetworkUsage(boolean r3) {
            this.mAllowNonDefaultNetworkUsage = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder allowServerMigration(boolean r3) {
            this.mAllowServerMigration = Boolean.valueOf(r3);
            return this;
        }

        public ConnectionMigrationOptions build() {
            return new ConnectionMigrationOptions(this, null);
        }

        public Builder enableDefaultNetworkMigration(boolean r3) {
            this.mEnableDefaultNetworkConnectionMigration = Boolean.valueOf(r3);
            return this;
        }

        public Builder enablePathDegradationMigration(boolean r3) {
            this.mEnablePathDegradationMigration = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder migrateIdleConnections(boolean r3) {
            this.mMigrateIdleConnections = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder retryPreHandshakeErrorsOnNonDefaultNetwork(boolean r3) {
            this.mRetryPreHandshakeErrorsOnAlternateNetwork = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setIdleConnectionMigrationPeriodSeconds(long r3) {
            this.mIdleConnectionMigrationPeriodSeconds = Long.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setMaxPathDegradingNonDefaultNetworkMigrationsCount(int r3) {
            this.mMaxPathDegradingEagerMigrationsCount = Integer.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setMaxTimeOnNonDefaultNetworkSeconds(long r3) {
            this.mMaxTimeOnNonDefaultNetworkSeconds = Long.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setMaxWriteErrorNonDefaultNetworkMigrationsCount(int r3) {
            this.mMaxWriteErrorEagerMigrationsCount = Integer.valueOf(r3);
            return this;
        }

        /* synthetic */ Builder(ConnectionMigrationOptionsIA r3) {
            this();
        }
    }

    @RequiresOptIn
    public @interface Experimental {
    }

    /* synthetic */ ConnectionMigrationOptions(Builder r3, ConnectionMigrationOptionsIA r4) {
        this(r3);
    }

    public static Builder builder() {
        return new Builder(null);
    }

    @Nullable
    public Boolean getAllowNonDefaultNetworkUsage() {
        return this.mAllowNonDefaultNetworkUsage;
    }

    @Nullable
    public Boolean getAllowServerMigration() {
        return this.mAllowServerMigration;
    }

    @Nullable
    public Boolean getEnableDefaultNetworkMigration() {
        return this.mEnableDefaultNetworkMigration;
    }

    @Nullable
    public Boolean getEnablePathDegradationMigration() {
        return this.mEnablePathDegradationMigration;
    }

    @Nullable
    public Long getIdleMigrationPeriodSeconds() {
        return this.mIdleMigrationPeriodSeconds;
    }

    @Nullable
    public Integer getMaxPathDegradingEagerMigrationsCount() {
        return this.mMaxPathDegradingEagerMigrationsCount;
    }

    @Nullable
    public Long getMaxTimeOnNonDefaultNetworkSeconds() {
        return this.mMaxTimeOnNonDefaultNetworkSeconds;
    }

    @Nullable
    public Integer getMaxWriteErrorEagerMigrationsCount() {
        return this.mMaxWriteErrorEagerMigrationsCount;
    }

    @Nullable
    public Boolean getMigrateIdleConnections() {
        return this.mMigrateIdleConnections;
    }

    @Nullable
    public Boolean getRetryPreHandshakeErrorsOnAlternateNetwork() {
        return this.mRetryPreHandshakeErrorsOnAlternateNetwork;
    }

    private ConnectionMigrationOptions(Builder r3) {
        this.mEnableDefaultNetworkMigration = Builder.m428$$Nest$fgetmEnableDefaultNetworkConnectionMigration(r3);
        this.mEnablePathDegradationMigration = Builder.m429$$Nest$fgetmEnablePathDegradationMigration(r3);
        this.mAllowServerMigration = Builder.m427$$Nest$fgetmAllowServerMigration(r3);
        this.mMigrateIdleConnections = Builder.m434$$Nest$fgetmMigrateIdleConnections(r3);
        this.mIdleMigrationPeriodSeconds = Builder.m430$$Nest$fgetmIdleConnectionMigrationPeriodSeconds(r3);
        this.mRetryPreHandshakeErrorsOnAlternateNetwork = Builder.m435$$Nest$fgetmRetryPreHandshakeErrorsOnAlternateNetwork(r3);
        this.mAllowNonDefaultNetworkUsage = Builder.m426$$Nest$fgetmAllowNonDefaultNetworkUsage(r3);
        this.mMaxTimeOnNonDefaultNetworkSeconds = Builder.m432$$Nest$fgetmMaxTimeOnNonDefaultNetworkSeconds(r3);
        this.mMaxWriteErrorEagerMigrationsCount = Builder.m433$$Nest$fgetmMaxWriteErrorEagerMigrationsCount(r3);
        this.mMaxPathDegradingEagerMigrationsCount = Builder.m431$$Nest$fgetmMaxPathDegradingEagerMigrationsCount(r3);
    }
}
