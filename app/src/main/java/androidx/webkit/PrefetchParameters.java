package androidx.webkit;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Profile.ExperimentalUrlPrefetch
public final class PrefetchParameters {
    private final Map<String, String> mAdditionalHeaders;
    private final NoVarySearchHeader mExpectedNoVarySearchHeader;
    private final boolean mIsJavaScriptEnabled;
    private final Integer mVariationsId;

    public static final class Builder {
        private final Map<String, String> mAdditionalHeaders;
        private NoVarySearchHeader mExpectedNoVarySearchHeader;
        private boolean mIsJavaScriptEnabled;
        private Integer mVariationsId;

        public Builder() {
            this.mAdditionalHeaders = new HashMap();
        }

        @Profile.ExperimentalUrlPrefetch
        public Builder addAdditionalHeader(String r3, String r4) {
            this.mAdditionalHeaders.put(r3, r4);
            return this;
        }

        @Profile.ExperimentalUrlPrefetch
        public Builder addAdditionalHeaders(Map<String, String> r3) {
            this.mAdditionalHeaders.putAll(r3);
            return this;
        }

        @Profile.ExperimentalUrlPrefetch
        public PrefetchParameters build() {
            return new PrefetchParameters(this.mAdditionalHeaders, this.mExpectedNoVarySearchHeader, this.mIsJavaScriptEnabled, this.mVariationsId, null);
        }

        @Profile.ExperimentalUrlPrefetch
        @Deprecated
        public Builder setExpectedNoVarySearchData(NoVarySearchHeader r3) {
            this.mExpectedNoVarySearchHeader = r3;
            return this;
        }

        @Profile.ExperimentalUrlPrefetch
        public Builder setExpectedNoVarySearchHeader(NoVarySearchHeader r3) {
            this.mExpectedNoVarySearchHeader = r3;
            return this;
        }

        @Profile.ExperimentalUrlPrefetch
        public Builder setJavaScriptEnabled(boolean r3) {
            this.mIsJavaScriptEnabled = r3;
            return this;
        }

        @Profile.ExperimentalUrlPrefetch
        public Builder setVariationsId(Integer r3) {
            this.mVariationsId = r3;
            return this;
        }
    }

    /* synthetic */ PrefetchParameters(Map r3, NoVarySearchHeader r4, boolean r5, Integer r6, d r7) {
        this(r3, r4, r5, r6);
    }

    public Map<String, String> getAdditionalHeaders() {
        return this.mAdditionalHeaders;
    }

    @Deprecated
    public NoVarySearchHeader getExpectedNoVarySearchData() {
        return this.mExpectedNoVarySearchHeader;
    }

    public NoVarySearchHeader getExpectedNoVarySearchHeader() {
        return this.mExpectedNoVarySearchHeader;
    }

    public Integer getVariationsId() {
        return this.mVariationsId;
    }

    public boolean isJavaScriptEnabled() {
        return this.mIsJavaScriptEnabled;
    }

    private PrefetchParameters(Map<String, String> r3, NoVarySearchHeader r4, boolean r5, Integer r6) {
        this.mAdditionalHeaders = r3;
        this.mExpectedNoVarySearchHeader = r4;
        this.mIsJavaScriptEnabled = r5;
        this.mVariationsId = r6;
    }
}
