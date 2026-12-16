package androidx.media3.datasource;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.media3.common.util.UnstableApi;
import com.google.common.base.Ascii;
import com.google.common.base.Predicate;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public interface HttpDataSource extends DataSource {

    @UnstableApi
    public static final Predicate<String> REJECT_PAYWALL_TYPES = null;

    @UnstableApi
    public static abstract class BaseFactory implements Factory {
        private final RequestProperties defaultRequestProperties;

        public BaseFactory() {
            this.defaultRequestProperties = new RequestProperties();
        }

        @Override // androidx.media3.datasource.HttpDataSource.Factory, androidx.media3.datasource.DataSource.Factory
        public /* bridge */ /* synthetic */ DataSource createDataSource() {
            return createDataSource();
        }

        protected abstract HttpDataSource createDataSourceInternal(RequestProperties r3);

        @Override // androidx.media3.datasource.HttpDataSource.Factory
        @CanIgnoreReturnValue
        public final Factory setDefaultRequestProperties(Map<String, String> r3) {
            this.defaultRequestProperties.clearAndSet(r3);
            return this;
        }

        @Override // androidx.media3.datasource.HttpDataSource.Factory, androidx.media3.datasource.DataSource.Factory
        public final HttpDataSource createDataSource() {
            return createDataSourceInternal(this.defaultRequestProperties);
        }
    }

    public static final class CleartextNotPermittedException extends HttpDataSourceException {
        @UnstableApi
        public CleartextNotPermittedException(IOException r7, DataSpec r8) {
            super("Cleartext HTTP traffic not permitted. See https://developer.android.com/guide/topics/media/issues/cleartext-not-permitted", r7, r8, 2007, 1);
        }
    }

    public interface Factory extends DataSource.Factory {
        @Override // androidx.media3.datasource.DataSource.Factory
        @UnstableApi
        /* bridge */ /* synthetic */ default DataSource createDataSource() {
            return createDataSource();
        }

        @Override // androidx.media3.datasource.DataSource.Factory
        @UnstableApi
        HttpDataSource createDataSource();

        @UnstableApi
        Factory setDefaultRequestProperties(Map<String, String> r3);
    }

    public static class HttpDataSourceException extends DataSourceException {
        public static final int TYPE_CLOSE = 3;
        public static final int TYPE_OPEN = 1;
        public static final int TYPE_READ = 2;

        @UnstableApi
        public final DataSpec dataSpec;
        public final int type;

        @Target({ElementType.TYPE_USE})
        @Documented
        @Retention(RetentionPolicy.SOURCE)
        public @interface Type {
        }

        @UnstableApi
        @Deprecated
        public HttpDataSourceException(DataSpec r3, int r4) {
            this(r3, 2000, r4);
        }

        private static int assignErrorCode(int r3, int r4) {
            if (r3 == 2000) goto L5;
            return r3;
        L5:
            if (r4 != 1) goto L9;
            return 2001;
        L9:
            return r3;
        }

        @UnstableApi
        public static HttpDataSourceException createForIOException(IOException r3, DataSpec r4, int r5) {
            String r6 = r3.getMessage();
            if ((r3 instanceof SocketTimeoutException) == false) goto L6;
            int r7 = 2002;
        L13:
            if (r7 != 2007) goto L17;
            return new CleartextNotPermittedException(r3, r4);
        L17:
            return new HttpDataSourceException(r3, r4, r7, r5);
        L6:
            if ((r3 instanceof InterruptedIOException) == false) goto L8;
            r7 = 1004;
            goto L13
        L8:
            if (r6 != null) goto L10;
        L12:
            r7 = 2001;
            goto L13
        L10:
            if (Ascii.f(r6).matches("cleartext.*not permitted.*") == false) goto L12;
            r7 = 2007;
            goto L13
        }

        @UnstableApi
        public HttpDataSourceException(DataSpec r3, int r4, int r5) {
            super(assignErrorCode(r4, r5));
            this.dataSpec = r3;
            this.type = r5;
        }

        @UnstableApi
        @Deprecated
        public HttpDataSourceException(String r3, DataSpec r4, int r5) {
            this(r3, r4, 2000, r5);
        }

        @UnstableApi
        public HttpDataSourceException(String r3, DataSpec r4, int r5, int r6) {
            super(r3, assignErrorCode(r5, r6));
            this.dataSpec = r4;
            this.type = r6;
        }

        @UnstableApi
        @Deprecated
        public HttpDataSourceException(IOException r3, DataSpec r4, int r5) {
            this(r3, r4, 2000, r5);
        }

        @UnstableApi
        public HttpDataSourceException(IOException r3, DataSpec r4, int r5, int r6) {
            super(r3, assignErrorCode(r5, r6));
            this.dataSpec = r4;
            this.type = r6;
        }

        @UnstableApi
        @Deprecated
        public HttpDataSourceException(String r7, IOException r8, DataSpec r9, int r10) {
            this(r7, r8, r9, 2000, r10);
        }

        @UnstableApi
        public HttpDataSourceException(String r3, @Nullable IOException r4, DataSpec r5, int r6, int r7) {
            super(r3, r4, assignErrorCode(r6, r7));
            this.dataSpec = r5;
            this.type = r7;
        }
    }

    public static final class InvalidContentTypeException extends HttpDataSourceException {
        public final String contentType;

        @UnstableApi
        public InvalidContentTypeException(String r4, DataSpec r5) {
            super("Invalid content type: " + r4, r5, 2003, 1);
            this.contentType = r4;
        }
    }

    public static final class InvalidResponseCodeException extends HttpDataSourceException {

        @UnstableApi
        public final Map<String, List<String>> headerFields;
        public final byte[] responseBody;
        public final int responseCode;

        @Nullable
        public final String responseMessage;

        @UnstableApi
        public InvalidResponseCodeException(int r9, @Nullable String r10, @Nullable IOException r11, Map<String, List<String>> r12, DataSpec r13, byte[] r14) {
            super("Response code: " + r9, r11, r13, 2004, 1);
            this.responseCode = r9;
            this.responseMessage = r10;
            this.headerFields = r12;
            this.responseBody = r14;
        }
    }

    @UnstableApi
    public static final class RequestProperties {
        private final Map<String, String> requestProperties;

        @Nullable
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
        REJECT_PAYWALL_TYPES = new j();
    }

    static /* synthetic */ boolean a(String r3) {
        if (r3 == null) goto L21;
        String r4 = Ascii.f(r3);
        if (TextUtils.isEmpty(r4) == false) goto L7;
        return false;
    L7:
        if (r4.contains("text") == false) goto L11;
        if (r4.contains("text/vtt") == true) goto L11;
        return false;
    L11:
        if (r4.contains("html") == false) goto L13;
        return false;
    L13:
        if (r4.contains("xml") == true) goto L20;
        return true;
    L20:
        return false;
    L21:
        return false;
    }

    @UnstableApi
    void clearAllRequestProperties();

    @UnstableApi
    void clearRequestProperty(String r3);

    @Override // androidx.media3.datasource.DataSource
    @UnstableApi
    void close() throws HttpDataSourceException;

    @UnstableApi
    int getResponseCode();

    @Override // androidx.media3.datasource.DataSource
    @UnstableApi
    Map<String, List<String>> getResponseHeaders();

    @Override // androidx.media3.datasource.DataSource
    @UnstableApi
    long open(DataSpec r3) throws HttpDataSourceException;

    @Override // androidx.media3.common.DataReader
    @UnstableApi
    int read(byte[] r3, int r4, int r5) throws HttpDataSourceException;

    @UnstableApi
    void setRequestProperty(String r3, String r4);
}
