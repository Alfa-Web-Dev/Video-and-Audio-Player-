package org.chromium.net;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RequiresOptIn;
import java.time.Duration;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes7.dex */
public final class QuicOptions {
    private final Set<String> mClientConnectionOptions;

    @Nullable
    private final Boolean mCloseSessionsOnIpChange;
    private final Set<String> mConnectionOptions;

    @Nullable
    private final Long mCryptoHandshakeTimeoutSeconds;

    @Nullable
    private final Boolean mDelayJobsWithAvailableSpdySession;

    @Nullable
    private final Boolean mEnableTlsZeroRtt;
    private final Set<String> mEnabledQuicVersions;
    private final Set<String> mExtraQuicheFlags;

    @Nullable
    private final Boolean mGoawaySessionsOnIpChange;

    @Nullable
    private final String mHandshakeUserAgent;

    @Nullable
    private final Long mIdleConnectionTimeoutSeconds;

    @Nullable
    private final Integer mInMemoryServerConfigsCacheSize;

    @Nullable
    private final Boolean mIncreaseBrokenServicePeriodExponentially;

    @Nullable
    private final Long mInitialBrokenServicePeriodSeconds;

    @Nullable
    private final Long mPreCryptoHandshakeIdleTimeoutSeconds;
    private final Set<String> mQuicHostAllowlist;

    @Nullable
    private final Long mRetransmittableOnWireTimeoutMillis;

    @Nullable
    private final Boolean mRetryWithoutAltSvcOnQuicErrors;

    public static class Builder {
        private final Set<String> mClientConnectionOptions;

        @Nullable
        private Boolean mCloseSessionsOnIpChange;
        private final Set<String> mConnectionOptions;

        @Nullable
        private Long mCryptoHandshakeTimeoutSeconds;

        @Nullable
        private Boolean mDelayJobsWithAvailableSpdySession;

        @Nullable
        private Boolean mEnableTlsZeroRtt;
        private final Set<String> mEnabledQuicVersions;

        @Nullable
        private final Set<String> mExtraQuicheFlags;

        @Nullable
        private Boolean mGoawaySessionsOnIpChange;

        @Nullable
        private String mHandshakeUserAgent;

        @Nullable
        private Long mIdleConnectionTimeoutSeconds;

        @Nullable
        private Integer mInMemoryServerConfigsCacheSize;

        @Nullable
        private Boolean mIncreaseBrokenServicePeriodExponentially;

        @Nullable
        private Long mInitialBrokenServicePeriodSeconds;

        @Nullable
        private Long mPreCryptoHandshakeIdleTimeoutSeconds;
        private final Set<String> mQuicHostAllowlist;

        @Nullable
        private Long mRetransmittableOnWireTimeoutMillis;

        @Nullable
        private Boolean mRetryWithoutAltSvcOnQuicErrors;

        /* JADX INFO: renamed from: -$$Nest$fgetmClientConnectionOptions, reason: not valid java name */
        static /* bridge */ /* synthetic */ Set m460$$Nest$fgetmClientConnectionOptions(Builder r3) {
            return r3.mClientConnectionOptions;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmCloseSessionsOnIpChange, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m461$$Nest$fgetmCloseSessionsOnIpChange(Builder r3) {
            return r3.mCloseSessionsOnIpChange;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmConnectionOptions, reason: not valid java name */
        static /* bridge */ /* synthetic */ Set m462$$Nest$fgetmConnectionOptions(Builder r3) {
            return r3.mConnectionOptions;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmCryptoHandshakeTimeoutSeconds, reason: not valid java name */
        static /* bridge */ /* synthetic */ Long m463$$Nest$fgetmCryptoHandshakeTimeoutSeconds(Builder r3) {
            return r3.mCryptoHandshakeTimeoutSeconds;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmDelayJobsWithAvailableSpdySession, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m464$$Nest$fgetmDelayJobsWithAvailableSpdySession(Builder r3) {
            return r3.mDelayJobsWithAvailableSpdySession;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmEnableTlsZeroRtt, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m465$$Nest$fgetmEnableTlsZeroRtt(Builder r3) {
            return r3.mEnableTlsZeroRtt;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmEnabledQuicVersions, reason: not valid java name */
        static /* bridge */ /* synthetic */ Set m466$$Nest$fgetmEnabledQuicVersions(Builder r3) {
            return r3.mEnabledQuicVersions;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmExtraQuicheFlags, reason: not valid java name */
        static /* bridge */ /* synthetic */ Set m467$$Nest$fgetmExtraQuicheFlags(Builder r3) {
            return r3.mExtraQuicheFlags;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmGoawaySessionsOnIpChange, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m468$$Nest$fgetmGoawaySessionsOnIpChange(Builder r3) {
            return r3.mGoawaySessionsOnIpChange;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmHandshakeUserAgent, reason: not valid java name */
        static /* bridge */ /* synthetic */ String m469$$Nest$fgetmHandshakeUserAgent(Builder r3) {
            return r3.mHandshakeUserAgent;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmIdleConnectionTimeoutSeconds, reason: not valid java name */
        static /* bridge */ /* synthetic */ Long m470$$Nest$fgetmIdleConnectionTimeoutSeconds(Builder r3) {
            return r3.mIdleConnectionTimeoutSeconds;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmInMemoryServerConfigsCacheSize, reason: not valid java name */
        static /* bridge */ /* synthetic */ Integer m471$$Nest$fgetmInMemoryServerConfigsCacheSize(Builder r3) {
            return r3.mInMemoryServerConfigsCacheSize;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmIncreaseBrokenServicePeriodExponentially, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m472$$Nest$fgetmIncreaseBrokenServicePeriodExponentially(Builder r3) {
            return r3.mIncreaseBrokenServicePeriodExponentially;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmInitialBrokenServicePeriodSeconds, reason: not valid java name */
        static /* bridge */ /* synthetic */ Long m473$$Nest$fgetmInitialBrokenServicePeriodSeconds(Builder r3) {
            return r3.mInitialBrokenServicePeriodSeconds;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmPreCryptoHandshakeIdleTimeoutSeconds, reason: not valid java name */
        static /* bridge */ /* synthetic */ Long m474$$Nest$fgetmPreCryptoHandshakeIdleTimeoutSeconds(Builder r3) {
            return r3.mPreCryptoHandshakeIdleTimeoutSeconds;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmQuicHostAllowlist, reason: not valid java name */
        static /* bridge */ /* synthetic */ Set m475$$Nest$fgetmQuicHostAllowlist(Builder r3) {
            return r3.mQuicHostAllowlist;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmRetransmittableOnWireTimeoutMillis, reason: not valid java name */
        static /* bridge */ /* synthetic */ Long m476$$Nest$fgetmRetransmittableOnWireTimeoutMillis(Builder r3) {
            return r3.mRetransmittableOnWireTimeoutMillis;
        }

        /* JADX INFO: renamed from: -$$Nest$fgetmRetryWithoutAltSvcOnQuicErrors, reason: not valid java name */
        static /* bridge */ /* synthetic */ Boolean m477$$Nest$fgetmRetryWithoutAltSvcOnQuicErrors(Builder r3) {
            return r3.mRetryWithoutAltSvcOnQuicErrors;
        }

        Builder() {
            this.mQuicHostAllowlist = new LinkedHashSet();
            this.mEnabledQuicVersions = new LinkedHashSet();
            this.mConnectionOptions = new LinkedHashSet();
            this.mClientConnectionOptions = new LinkedHashSet();
            this.mExtraQuicheFlags = new LinkedHashSet();
        }

        public Builder addAllowedQuicHost(String r3) {
            this.mQuicHostAllowlist.add(r3);
            return this;
        }

        @QuichePassthroughOption
        public Builder addClientConnectionOption(String r3) {
            this.mClientConnectionOptions.add(r3);
            return this;
        }

        @QuichePassthroughOption
        public Builder addConnectionOption(String r3) {
            this.mConnectionOptions.add(r3);
            return this;
        }

        @QuichePassthroughOption
        public Builder addEnabledQuicVersion(String r3) {
            this.mEnabledQuicVersions.add(r3);
            return this;
        }

        @QuichePassthroughOption
        public Builder addExtraQuicheFlag(String r3) {
            this.mExtraQuicheFlags.add(r3);
            return this;
        }

        public QuicOptions build() {
            return new QuicOptions(this);
        }

        @Experimental
        public Builder closeSessionsOnIpChange(boolean r3) {
            this.mCloseSessionsOnIpChange = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder delayJobsWithAvailableSpdySession(boolean r3) {
            this.mDelayJobsWithAvailableSpdySession = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder enableTlsZeroRtt(boolean r3) {
            this.mEnableTlsZeroRtt = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder goawaySessionsOnIpChange(boolean r3) {
            this.mGoawaySessionsOnIpChange = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder increaseBrokenServicePeriodExponentially(boolean r3) {
            this.mIncreaseBrokenServicePeriodExponentially = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder retryWithoutAltSvcOnQuicErrors(boolean r3) {
            this.mRetryWithoutAltSvcOnQuicErrors = Boolean.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setCryptoHandshakeTimeoutSeconds(long r3) {
            this.mCryptoHandshakeTimeoutSeconds = Long.valueOf(r3);
            return this;
        }

        public Builder setHandshakeUserAgent(String r3) {
            this.mHandshakeUserAgent = r3;
            return this;
        }

        @RequiresApi(26)
        public Builder setIdleConnectionTimeout(@NonNull Duration r3) {
            Objects.requireNonNull(r3);
            return setIdleConnectionTimeoutSeconds(g.a(r3));
        }

        public Builder setIdleConnectionTimeoutSeconds(long r3) {
            this.mIdleConnectionTimeoutSeconds = Long.valueOf(r3);
            return this;
        }

        public Builder setInMemoryServerConfigsCacheSize(int r3) {
            this.mInMemoryServerConfigsCacheSize = Integer.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setInitialBrokenServicePeriodSeconds(long r3) {
            this.mInitialBrokenServicePeriodSeconds = Long.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setPreCryptoHandshakeIdleTimeoutSeconds(long r3) {
            this.mPreCryptoHandshakeIdleTimeoutSeconds = Long.valueOf(r3);
            return this;
        }

        @Experimental
        public Builder setRetransmittableOnWireTimeoutMillis(long r3) {
            this.mRetransmittableOnWireTimeoutMillis = Long.valueOf(r3);
            return this;
        }
    }

    @RequiresOptIn
    public @interface Experimental {
    }

    @RequiresOptIn
    public @interface QuichePassthroughOption {
    }

    QuicOptions(Builder r3) {
        this.mQuicHostAllowlist = Collections.unmodifiableSet(new LinkedHashSet(Builder.m475$$Nest$fgetmQuicHostAllowlist(r3)));
        this.mEnabledQuicVersions = Collections.unmodifiableSet(new LinkedHashSet(Builder.m466$$Nest$fgetmEnabledQuicVersions(r3)));
        this.mConnectionOptions = Collections.unmodifiableSet(new LinkedHashSet(Builder.m462$$Nest$fgetmConnectionOptions(r3)));
        this.mClientConnectionOptions = Collections.unmodifiableSet(new LinkedHashSet(Builder.m460$$Nest$fgetmClientConnectionOptions(r3)));
        this.mInMemoryServerConfigsCacheSize = Builder.m471$$Nest$fgetmInMemoryServerConfigsCacheSize(r3);
        this.mHandshakeUserAgent = Builder.m469$$Nest$fgetmHandshakeUserAgent(r3);
        this.mRetryWithoutAltSvcOnQuicErrors = Builder.m477$$Nest$fgetmRetryWithoutAltSvcOnQuicErrors(r3);
        this.mEnableTlsZeroRtt = Builder.m465$$Nest$fgetmEnableTlsZeroRtt(r3);
        this.mPreCryptoHandshakeIdleTimeoutSeconds = Builder.m474$$Nest$fgetmPreCryptoHandshakeIdleTimeoutSeconds(r3);
        this.mCryptoHandshakeTimeoutSeconds = Builder.m463$$Nest$fgetmCryptoHandshakeTimeoutSeconds(r3);
        this.mIdleConnectionTimeoutSeconds = Builder.m470$$Nest$fgetmIdleConnectionTimeoutSeconds(r3);
        this.mRetransmittableOnWireTimeoutMillis = Builder.m476$$Nest$fgetmRetransmittableOnWireTimeoutMillis(r3);
        this.mCloseSessionsOnIpChange = Builder.m461$$Nest$fgetmCloseSessionsOnIpChange(r3);
        this.mGoawaySessionsOnIpChange = Builder.m468$$Nest$fgetmGoawaySessionsOnIpChange(r3);
        this.mInitialBrokenServicePeriodSeconds = Builder.m473$$Nest$fgetmInitialBrokenServicePeriodSeconds(r3);
        this.mIncreaseBrokenServicePeriodExponentially = Builder.m472$$Nest$fgetmIncreaseBrokenServicePeriodExponentially(r3);
        this.mDelayJobsWithAvailableSpdySession = Builder.m464$$Nest$fgetmDelayJobsWithAvailableSpdySession(r3);
        this.mExtraQuicheFlags = Collections.unmodifiableSet(new LinkedHashSet(Builder.m467$$Nest$fgetmExtraQuicheFlags(r3)));
    }

    public static Builder builder() {
        return new Builder();
    }

    public Set<String> getClientConnectionOptions() {
        return this.mClientConnectionOptions;
    }

    @Nullable
    public Boolean getCloseSessionsOnIpChange() {
        return this.mCloseSessionsOnIpChange;
    }

    public Set<String> getConnectionOptions() {
        return this.mConnectionOptions;
    }

    @Nullable
    public Long getCryptoHandshakeTimeoutSeconds() {
        return this.mCryptoHandshakeTimeoutSeconds;
    }

    @Nullable
    public Boolean getDelayJobsWithAvailableSpdySession() {
        return this.mDelayJobsWithAvailableSpdySession;
    }

    @Nullable
    public Boolean getEnableTlsZeroRtt() {
        return this.mEnableTlsZeroRtt;
    }

    public Set<String> getEnabledQuicVersions() {
        return this.mEnabledQuicVersions;
    }

    public Set<String> getExtraQuicheFlags() {
        return this.mExtraQuicheFlags;
    }

    @Nullable
    public Boolean getGoawaySessionsOnIpChange() {
        return this.mGoawaySessionsOnIpChange;
    }

    @Nullable
    public String getHandshakeUserAgent() {
        return this.mHandshakeUserAgent;
    }

    @Nullable
    public Long getIdleConnectionTimeoutSeconds() {
        return this.mIdleConnectionTimeoutSeconds;
    }

    @Nullable
    public Integer getInMemoryServerConfigsCacheSize() {
        return this.mInMemoryServerConfigsCacheSize;
    }

    @Nullable
    public Boolean getIncreaseBrokenServicePeriodExponentially() {
        return this.mIncreaseBrokenServicePeriodExponentially;
    }

    @Nullable
    public Long getInitialBrokenServicePeriodSeconds() {
        return this.mInitialBrokenServicePeriodSeconds;
    }

    @Nullable
    public Long getPreCryptoHandshakeIdleTimeoutSeconds() {
        return this.mPreCryptoHandshakeIdleTimeoutSeconds;
    }

    public Set<String> getQuicHostAllowlist() {
        return this.mQuicHostAllowlist;
    }

    @Nullable
    public Long getRetransmittableOnWireTimeoutMillis() {
        return this.mRetransmittableOnWireTimeoutMillis;
    }

    @Nullable
    public Boolean getRetryWithoutAltSvcOnQuicErrors() {
        return this.mRetryWithoutAltSvcOnQuicErrors;
    }
}
