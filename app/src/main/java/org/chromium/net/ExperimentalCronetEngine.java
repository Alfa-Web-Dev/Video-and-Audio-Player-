package org.chromium.net;

import android.content.Context;
import androidx.annotation.VisibleForTesting;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.util.Date;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
@Deprecated
public abstract class ExperimentalCronetEngine extends CronetEngine {
    public static final int CONNECTION_METRIC_UNKNOWN = -1;
    public static final int EFFECTIVE_CONNECTION_TYPE_2G = 3;
    public static final int EFFECTIVE_CONNECTION_TYPE_3G = 4;
    public static final int EFFECTIVE_CONNECTION_TYPE_4G = 5;
    public static final int EFFECTIVE_CONNECTION_TYPE_OFFLINE = 1;
    public static final int EFFECTIVE_CONNECTION_TYPE_SLOW_2G = 2;
    public static final int EFFECTIVE_CONNECTION_TYPE_UNKNOWN = 0;
    private static final String SHOULD_OVERRIDE_WITH_HTTPENGINE = "Cronet_OverrideWithHttpEngine";
    public static final long UNBIND_NETWORK_HANDLE = -1;

    public static class Builder extends CronetEngine.Builder {
        public Builder(Context r3) {
            super(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder addPublicKeyPins(String r3, Set r4, boolean r5, Date r6) {
            return addPublicKeyPins(r3, r4, r5, r6);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder addQuicHint(String r3, int r4, int r5) {
            return addQuicHint(r3, r4, r5);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine build() {
            return build();
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder enableHttp2(boolean r3) {
            return enableHttp2(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder enableHttpCache(int r3, long r4) {
            return enableHttpCache(r3, r4);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder enableNetworkQualityEstimator(boolean r3) {
            return enableNetworkQualityEstimator(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r3) {
            return enablePublicKeyPinningBypassForLocalTrustAnchors(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder enableQuic(boolean r3) {
            return enableQuic(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder enableSdch(boolean r3) {
            return this;
        }

        @VisibleForTesting
        public ICronetEngineBuilder getBuilderDelegate() {
            return this.mBuilderDelegate;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        @ConnectionMigrationOptions.Experimental
        public /* bridge */ /* synthetic */ CronetEngine.Builder setConnectionMigrationOptions(ConnectionMigrationOptions r3) {
            return setConnectionMigrationOptions(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        @DnsOptions.Experimental
        public /* bridge */ /* synthetic */ CronetEngine.Builder setDnsOptions(DnsOptions r3) {
            return setDnsOptions(r3);
        }

        public Builder setExperimentalOptions(String r3) {
            JSONObject r4 = null;
            if (r3 != null) goto L5;
        L12:
            this.mParsedExperimentalOptions = r4;
            return this;
        L5:
            if (r3.isEmpty() == true) goto L12;
            r4 = new JSONObject(r3);     // Catch: JSONException -> L9
        L9:
            e = move-exception;
            throw new IllegalArgumentException("Experimental options parsing failed", e);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        @Deprecated
        public Builder setLibraryLoader(CronetEngine.Builder.LibraryLoader r3) {
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        @QuicOptions.Experimental
        public /* bridge */ /* synthetic */ CronetEngine.Builder setQuicOptions(QuicOptions r3) {
            return setQuicOptions(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder setStoragePath(String r3) {
            return setStoragePath(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder setThreadPriority(int r3) {
            return setThreadPriority(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder setUserAgent(String r3) {
            return setUserAgent(r3);
        }

        public Builder(ICronetEngineBuilder r3) {
            super(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder addPublicKeyPins(String r3, Set<byte[]> r4, boolean r5, Date r6) {
            super.addPublicKeyPins(r3, r4, r5, r6);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder addQuicHint(String r3, int r4, int r5) {
            super.addQuicHint(r3, r4, r5);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public ExperimentalCronetEngine build() {
            return buildExperimental();
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder enableHttp2(boolean r3) {
            super.enableHttp2(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder enableHttpCache(int r3, long r4) {
            super.enableHttpCache(r3, r4);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder enableNetworkQualityEstimator(boolean r3) {
            super.enableNetworkQualityEstimator(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder enablePublicKeyPinningBypassForLocalTrustAnchors(boolean r3) {
            super.enablePublicKeyPinningBypassForLocalTrustAnchors(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder enableQuic(boolean r3) {
            super.enableQuic(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public /* bridge */ /* synthetic */ CronetEngine.Builder enableSdch(boolean r3) {
            return enableSdch(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        @ConnectionMigrationOptions.Experimental
        public Builder setConnectionMigrationOptions(ConnectionMigrationOptions r3) {
            super.setConnectionMigrationOptions(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        @DnsOptions.Experimental
        public Builder setDnsOptions(DnsOptions r3) {
            super.setDnsOptions(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        @Deprecated
        public /* bridge */ /* synthetic */ CronetEngine.Builder setLibraryLoader(CronetEngine.Builder.LibraryLoader r3) {
            return setLibraryLoader(r3);
        }

        @Override // org.chromium.net.CronetEngine.Builder
        @QuicOptions.Experimental
        public Builder setQuicOptions(QuicOptions r3) {
            super.setQuicOptions(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder setStoragePath(String r3) {
            super.setStoragePath(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder setThreadPriority(int r3) {
            super.setThreadPriority(r3);
            return this;
        }

        @Override // org.chromium.net.CronetEngine.Builder
        public Builder setUserAgent(String r3) {
            super.setUserAgent(r3);
            return this;
        }
    }

    public ExperimentalCronetEngine() {
    }

    public static boolean shouldOverrideWithHttpEngine(Context r3) {
        org.chromium.net.internal.zzac r4 = (org.chromium.net.internal.zzac) zzi.a(r3).a().get(SHOULD_OVERRIDE_WITH_HTTPENGINE);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.e() == false) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // org.chromium.net.CronetEngine
    public /* bridge */ /* synthetic */ BidirectionalStream.Builder newBidirectionalStreamBuilder(String r3, BidirectionalStream.Callback r4, Executor r5) {
        return newBidirectionalStreamBuilder(r3, r4, r5);
    }

    @Override // org.chromium.net.CronetEngine
    public abstract ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String r3, BidirectionalStream.Callback r4, Executor r5);

    @Override // org.chromium.net.CronetEngine
    public abstract ExperimentalUrlRequest.Builder newUrlRequestBuilder(String r3, UrlRequest.Callback r4, Executor r5);

    @Override // org.chromium.net.CronetEngine
    public /* bridge */ /* synthetic */ UrlRequest.Builder newUrlRequestBuilder(String r3, UrlRequest.Callback r4, Executor r5) {
        return newUrlRequestBuilder(r3, r4, r5);
    }

    public URLConnection openConnection(URL r3, java.net.Proxy r4) throws IOException {
        return r3.openConnection(r4);
    }
}
