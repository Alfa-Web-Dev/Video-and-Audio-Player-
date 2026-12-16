package androidx.webkit;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
@Profile.ExperimentalUrlPrefetch
public final class PrerenderParameters {
    private final Map<String, String> mAdditionalHeaders;
    private final NoVarySearchHeader mExpectedNoVarySearchHeader;
    private final Integer mVariationsId;

    public static final class Builder {
        private final Map<String, String> mAdditionalHeaders;
        private NoVarySearchHeader mExpectedNoVarySearchHeader;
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
        public PrerenderParameters build() {
            return new PrerenderParameters(this.mAdditionalHeaders, this.mExpectedNoVarySearchHeader, this.mVariationsId, null);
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
        public Builder setVariationsId(Integer r3) {
            this.mVariationsId = r3;
            return this;
        }
    }

    /* synthetic */ PrerenderParameters(Map r3, NoVarySearchHeader r4, Integer r5, e r6) {
        this(r3, r4, r5);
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

    private PrerenderParameters(Map<String, String> r3, NoVarySearchHeader r4, Integer r5) {
        this.mAdditionalHeaders = r3;
        this.mExpectedNoVarySearchHeader = r4;
        this.mVariationsId = r5;
    }
}
