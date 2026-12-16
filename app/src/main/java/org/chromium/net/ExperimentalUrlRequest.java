package org.chromium.net;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class ExperimentalUrlRequest extends UrlRequest {

    @Deprecated
    public static abstract class Builder extends UrlRequest.Builder {
        public static final int DEFAULT_IDEMPOTENCY = 0;
        public static final int IDEMPOTENT = 1;
        public static final int NOT_IDEMPOTENT = 2;

        public Builder() {
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder addHeader(String r3, String r4);

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder addHeader(String r3, String r4) {
            return addHeader(r3, r4);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public Builder addRequestAnnotation(Object r3) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder allowDirectExecutor();

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder allowDirectExecutor() {
            return allowDirectExecutor();
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract ExperimentalUrlRequest build();

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest build() {
            return build();
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder disableCache();

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder disableCache() {
            return disableCache();
        }

        public Builder disableConnectionMigration() {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setHttpMethod(String r3);

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setHttpMethod(String r3) {
            return setHttpMethod(r3);
        }

        public Builder setIdempotency(int r3) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setPriority(int r3);

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setPriority(int r3) {
            return setPriority(r3);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setRequestFinishedListener(RequestFinishedInfo.Listener r3) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setTrafficStatsTag(int r3) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public Builder setTrafficStatsUid(int r3) {
            return this;
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public abstract Builder setUploadDataProvider(UploadDataProvider r3, Executor r4);

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setUploadDataProvider(UploadDataProvider r3, Executor r4) {
            return setUploadDataProvider(r3, r4);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder addRequestAnnotation(Object r3) {
            return addRequestAnnotation(r3);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setRequestFinishedListener(RequestFinishedInfo.Listener r3) {
            return setRequestFinishedListener(r3);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setTrafficStatsTag(int r3) {
            return setTrafficStatsTag(r3);
        }

        @Override // org.chromium.net.UrlRequest.Builder
        public /* bridge */ /* synthetic */ UrlRequest.Builder setTrafficStatsUid(int r3) {
            return setTrafficStatsUid(r3);
        }
    }

    public ExperimentalUrlRequest() {
    }
}
