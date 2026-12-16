package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import com.mbridge.msdk.playercommon.exoplayer2.util.Predicate;
import java.io.IOException;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface HttpDataSource extends DataSource {
    public static final Predicate<String> REJECT_PAYWALL_TYPES = null;

    public static abstract class BaseFactory implements Factory {
        private final RequestProperties defaultRequestProperties;

        public BaseFactory() {
            this.defaultRequestProperties = new RequestProperties();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource.Factory
        @Deprecated
        public final void clearAllDefaultRequestProperties() {
            this.defaultRequestProperties.clear();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource.Factory
        @Deprecated
        public final void clearDefaultRequestProperty(String r3) {
            this.defaultRequestProperties.remove(r3);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource.Factory, com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource.Factory
        public /* bridge */ /* synthetic */ DataSource createDataSource() {
            return createDataSource();
        }

        protected abstract HttpDataSource createDataSourceInternal(RequestProperties r3);

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource.Factory
        public final RequestProperties getDefaultRequestProperties() {
            return this.defaultRequestProperties;
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource.Factory
        @Deprecated
        public final void setDefaultRequestProperty(String r3, String r4) {
            this.defaultRequestProperties.set(r3, r4);
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource.Factory, com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource.Factory
        public final HttpDataSource createDataSource() {
            return createDataSourceInternal(this.defaultRequestProperties);
        }
    }

    public interface Factory extends DataSource.Factory {
        @Deprecated
        void clearAllDefaultRequestProperties();

        @Deprecated
        void clearDefaultRequestProperty(String r3);

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource.Factory
        /* bridge */ /* synthetic */ default DataSource createDataSource() {
            return createDataSource();
        }

        @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource.Factory
        HttpDataSource createDataSource();

        RequestProperties getDefaultRequestProperties();

        @Deprecated
        void setDefaultRequestProperty(String r3, String r4);
    }

    public static class HttpDataSourceException extends IOException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;
        public final DataSpec dataSpec;
        public final int type;

        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        public HttpDataSourceException(DataSpec r3, int r4) {
            this.dataSpec = r3;
            this.type = r4;
        }

        public HttpDataSourceException(String r3, DataSpec r4, int r5) {
            super(r3);
            this.dataSpec = r4;
            this.type = r5;
        }

        public HttpDataSourceException(IOException r3, DataSpec r4, int r5) {
            super(r3);
            this.dataSpec = r4;
            this.type = r5;
        }

        public HttpDataSourceException(String r3, IOException r4, DataSpec r5, int r6) {
            super(r3, r4);
            this.dataSpec = r5;
            this.type = r6;
        }
    }

    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        public InvalidContentTypeException(String r3, DataSpec r4) {
            super("Invalid content type: " + r3, r4, 1);
            this.contentType = r3;
        }
    }

    public static final class InvalidResponseCodeException extends HttpDataSourceException {
        public final Map<String, List<String>> headerFields;
        public final int responseCode;

        public InvalidResponseCodeException(int r3, Map<String, List<String>> r4, DataSpec r5) {
            super("Response code: " + r3, r5, 1);
            this.responseCode = r3;
            this.headerFields = r4;
        }
    }

    public static final class RequestProperties {
        private final Map<String, String> requestProperties;
        private Map<String, String> requestPropertiesSnapshot;

        public RequestProperties() {
            this.requestProperties = new HashMap();
        }

        public synchronized void clear() {
            monitor-enter(this);
            this.requestPropertiesSnapshot = null;     // Catch: Throwable -> L7
            this.requestProperties.clear();     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized void clearAndSet(Map<String, String> r3) {
            monitor-enter(this);
            this.requestPropertiesSnapshot = null;     // Catch: Throwable -> L7
            this.requestProperties.clear();     // Catch: Throwable -> L7
            this.requestProperties.putAll(r3);     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized Map<String, String> getSnapshot() {
            monitor-enter(this);
        L6:
            th = move-exception;
            throw th;
        L4:
            if (this.requestPropertiesSnapshot != null) goto L8;
            this.requestPropertiesSnapshot = Collections.unmodifiableMap(new HashMap(this.requestProperties));     // Catch: Throwable -> L6
        L8:
            Map<String, String> r3 = this.requestPropertiesSnapshot;     // Catch: Throwable -> L6
            monitor-exit(this);
            return r3;
        }

        public synchronized void remove(String r3) {
            monitor-enter(this);
            this.requestPropertiesSnapshot = null;     // Catch: Throwable -> L7
            this.requestProperties.remove(r3);     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized void set(String r3, String r4) {
            monitor-enter(this);
            this.requestPropertiesSnapshot = null;     // Catch: Throwable -> L7
            this.requestProperties.put(r3, r4);     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }

        public synchronized void set(Map<String, String> r3) {
            monitor-enter(this);
            this.requestPropertiesSnapshot = null;     // Catch: Throwable -> L7
            this.requestProperties.putAll(r3);     // Catch: Throwable -> L7
            monitor-exit(this);
            return;
        L7:
            th = move-exception;
            throw th;
        }
    }

    static {
        REJECT_PAYWALL_TYPES = new AnonymousClass1();
    }

    void clearAllRequestProperties();

    void clearRequestProperty(String r3);

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    void close() throws HttpDataSourceException;

    Map<String, List<String>> getResponseHeaders();

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    long open(DataSpec r3) throws HttpDataSourceException;

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    int read(byte[] r3, int r4, int r5) throws HttpDataSourceException;

    void setRequestProperty(String r3, String r4);
}
