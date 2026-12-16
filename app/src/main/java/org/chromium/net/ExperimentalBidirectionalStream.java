package org.chromium.net;

import android.annotation.SuppressLint;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class ExperimentalBidirectionalStream extends BidirectionalStream {

    @SuppressLint({"ReferencesHidden"})
    @Deprecated
    public static abstract class Builder extends BidirectionalStream.Builder {
        public Builder() {
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder addHeader(String r3, String r4) {
            return addHeader(r3, r4);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder addHeader(String r3, String r4);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder addRequestAnnotation(Object r3) {
            return this;
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream build() {
            return build();
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract ExperimentalBidirectionalStream build();

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder delayRequestHeadersUntilFirstFlush(boolean r3) {
            return delayRequestHeadersUntilFirstFlush(r3);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder delayRequestHeadersUntilFirstFlush(boolean r3);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder setHttpMethod(String r3) {
            return setHttpMethod(r3);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setHttpMethod(String r3);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder setPriority(int r3) {
            return setPriority(r3);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public abstract Builder setPriority(int r3);

        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder setTrafficStatsTag(int r3) {
            return this;
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public Builder setTrafficStatsUid(int r3) {
            return this;
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder addRequestAnnotation(Object r3) {
            return addRequestAnnotation(r3);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder setTrafficStatsTag(int r3) {
            return setTrafficStatsTag(r3);
        }

        @Override // org.chromium.net.BidirectionalStream.Builder
        public /* bridge */ /* synthetic */ BidirectionalStream.Builder setTrafficStatsUid(int r3) {
            return setTrafficStatsUid(r3);
        }
    }

    public ExperimentalBidirectionalStream() {
    }
}
