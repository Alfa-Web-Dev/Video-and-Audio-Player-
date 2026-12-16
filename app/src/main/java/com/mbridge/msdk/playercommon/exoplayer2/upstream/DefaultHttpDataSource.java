package com.mbridge.msdk.playercommon.exoplayer2.upstream;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier;
import com.mbridge.msdk.playercommon.exoplayer2.util.Assertions;
import com.mbridge.msdk.playercommon.exoplayer2.util.Predicate;
import com.mbridge.msdk.playercommon.exoplayer2.util.Util;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.NoRouteToHostException;
import java.net.ProtocolException;
import java.net.URL;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.net.ssl.HttpsURLConnection;

/* JADX INFO: loaded from: classes5.dex */
public class DefaultHttpDataSource implements HttpDataSource {
    private static final Pattern CONTENT_RANGE_HEADER = null;
    public static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 8000;
    public static final int DEFAULT_READ_TIMEOUT_MILLIS = 8000;
    private static final long MAX_BYTES_TO_DRAIN = 2048;
    private static final int MAX_REDIRECTS = 20;
    private static final String TAG = "DefaultHttpDataSource";
    private static final AtomicReference<byte[]> skipBufferReference = null;
    private final boolean allowCrossProtocolRedirects;
    private long bytesRead;
    private long bytesSkipped;
    private long bytesToRead;
    private long bytesToSkip;
    private final int connectTimeoutMillis;
    private HttpsURLConnection connection;
    private final Predicate<String> contentTypePredicate;
    private DataSpec dataSpec;
    private final HttpDataSource.RequestProperties defaultRequestProperties;
    private InputStream inputStream;
    private final TransferListener<? super DefaultHttpDataSource> listener;
    private boolean opened;
    private final int readTimeoutMillis;
    private final HttpDataSource.RequestProperties requestProperties;
    private final String userAgent;

    static {
        CONTENT_RANGE_HEADER = Pattern.compile("^bytes (\\d+)-(\\d+)/(\\d+)$");
        skipBufferReference = new AtomicReference();
    }

    public DefaultHttpDataSource(String r3, Predicate<String> r4) {
        this(r3, r4, null);
    }

    private void closeConnectionQuietly() {
        HttpsURLConnection r3 = this.connection;
        if (r3 == null) goto L12;
        r3.disconnect();     // Catch: Exception -> L6
    L8:
        this.connection = null;
        return;
    L6:
        e = move-exception;
        Log.e(TAG, "Unexpected error while disconnecting", e);
        goto L8
    }

    private static long getContentLength(HttpsURLConnection r10) {
        String r3 = r10.getHeaderField("Content-Length");
        if (TextUtils.isEmpty(r3) == false) goto L22;
    L7:
        long r4 = -1;
    L8:
        String r11 = r10.getHeaderField("Content-Range");
        if (TextUtils.isEmpty(r11) == true) goto L26;
        Matcher r5 = CONTENT_RANGE_HEADER.matcher(r11);
        if (r5.find() == true) goto L24;
        return r4;
    L24:
        long r6 = (Long.parseLong(r5.group(2)) - Long.parseLong(r5.group(1))) + 1;     // Catch: NumberFormatException -> L20
        if (r4 >= 0) goto L17;
        return r6;
    L17:
        if (r4 == r6) goto L29;
        Log.w(TAG, "Inconsistent headers [" + r3 + "] [" + r11 + "]");     // Catch: NumberFormatException -> L20
        return Math.max(r4, r6);
    L29:
        return r4;
    L20:
        Log.e(TAG, "Unexpected Content-Range [" + r11 + "]");
        return r4;
    L26:
        return r4;
    L22:
        r4 = Long.parseLong(r3);     // Catch: NumberFormatException -> L6
    L6:
        Log.e(TAG, "Unexpected Content-Length [" + r3 + "]");
        goto L7
    }

    private static URL handleRedirect(URL r3, String r4) throws IOException {
        if (r4 == null) goto L12;
        URL r5 = new URL(r3, r4);
        String r6 = r5.getProtocol();
        if ("https".equals(r6) == false) goto L6;
    L10:
        return r5;
    L6:
        if ("http".equals(r6) == true) goto L10;
        throw new ProtocolException("Unsupported protocol redirect: " + r6);
    L12:
        throw new ProtocolException("Null location redirect");
    }

    private HttpsURLConnection makeConnection(DataSpec r13) throws IOException {
        URL r3 = new URL(r13.uri.toString());
        byte[] r4 = r13.postBody;
        long r5 = r13.position;
        long r6 = r13.length;
        boolean r7 = r13.isFlagSet(1);
        if (this.allowCrossProtocolRedirects == false) goto L5;
        int r14 = 0;
    L7:
        int r8 = r14 + 1;
        if (r14 > 20) goto L26;
        long r9 = r6;
        boolean r10 = r7;
        long r11 = r5;
        HttpsURLConnection r15 = makeConnection(r3, r4, r11, r9, r10, false);
        r5 = r11;
        r6 = r9;
        r7 = r10;
        int r12 = r15.getResponseCode();
        if (r12 == 300) goto L24;
        if (r12 == 301) goto L24;
        if (r12 == 302) goto L24;
        if (r12 == 303) goto L24;
        if (r4 != null) goto L23;
        if (r12 == 307) goto L24;
        if (r12 == 308) goto L24;
    L23:
        return r15;
    L24:
        String r16 = r15.getHeaderField("Location");
        r15.disconnect();
        r3 = handleRedirect(r3, r16);
        r4 = null;
        r14 = r8;
        goto L7
    L26:
        throw new NoRouteToHostException("Too many redirects: " + r8);
    L5:
        return makeConnection(r3, r4, r5, r6, r7, true);
    }

    private static void maybeTerminateInputStream(HttpsURLConnection r3, long r4) {
        int r5 = Util.SDK_INT;
        if (r5 != 19) goto L5;
    L22:
        InputStream r6 = r3.getInputStream();     // Catch: Exception -> L21
        if (r4 != (-1)) goto L13;
        if (r6.read() == (-1)) goto L24;
    L15:
        String r7 = r6.getClass().getName();     // Catch: Exception -> L21
        if ("com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(r7) == false) goto L18;
    L19:
        Method r8 = r6.getClass().getSuperclass().getDeclaredMethod("unexpectedEndOfInput", null);     // Catch: Exception -> L21
        r8.setAccessible(true);     // Catch: Exception -> L21
        r8.invoke(r6, null);     // Catch: Exception -> L21
        return;
    L18:
        if ("com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(r7) == true) goto L19;
        return;
    L24:
        return;
    L13:
        if (r4 > 2048) goto L15;
        return;
    L28:
        return;
    L5:
        if (r5 == 20) goto L22;
    }

    private int readInternal(byte[] r9, int r10, int r11) throws IOException {
        if (r11 != 0) goto L5;
        return 0;
    L5:
        long r3 = this.bytesToRead;
        if (r3 == (-1)) goto L11;
        long r4 = r3 - this.bytesRead;
        if (r4 != 0) goto L10;
        return -1;
    L10:
        r11 = (int) Math.min(r11, r4);
    L11:
        int r12 = this.inputStream.read(r9, r10, r11);
        if (r12 == (-1)) goto L14;
        this.bytesRead += (long) r12;
        TransferListener<? super DefaultHttpDataSource> r13 = this.listener;
        if (r13 == null) goto L21;
        r13.onBytesTransferred(this, r12);
    L21:
        return r12;
    L14:
        if (this.bytesToRead != (-1)) goto L17;
        return -1;
    L17:
        throw new EOFException();
    }

    private void skipInternal() throws IOException {
        if (this.bytesSkipped != this.bytesToSkip) goto L5;
        return;
    L5:
        byte[] r3 = skipBufferReference.getAndSet(null);
        if (r3 != null) goto L8;
        r3 = new byte[4096];
    L8:
        long r4 = this.bytesSkipped;
        long r5 = this.bytesToSkip;
        if (r4 == r5) goto L21;
        int r6 = this.inputStream.read(r3, 0, (int) Math.min(r5 - r4, r3.length));
        if (Thread.currentThread().isInterrupted() == true) goto L20;
        if (r6 == (-1)) goto L18;
        this.bytesSkipped += (long) r6;
        TransferListener<? super DefaultHttpDataSource> r7 = this.listener;
        if (r7 == null) goto L8;
        r7.onBytesTransferred(this, r6);
        goto L8
    L18:
        throw new EOFException();
    L20:
        throw new InterruptedIOException();
    L21:
        skipBufferReference.set(r3);
    }

    protected final long bytesRead() {
        return this.bytesRead;
    }

    protected final long bytesRemaining() {
        long r3 = this.bytesToRead;
        if (r3 != (-1)) goto L6;
        return r3;
    L6:
        return r3 - this.bytesRead;
    }

    protected final long bytesSkipped() {
        return this.bytesSkipped;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource
    public void clearAllRequestProperties() {
        this.requestProperties.clear();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource
    public void clearRequestProperty(String r3) {
        Assertions.checkNotNull(r3);
        this.requestProperties.remove(r3);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource, com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public void close() throws HttpDataSource.HttpDataSourceException {
    L8:
        th = move-exception;
        this.inputStream = null;
        closeConnectionQuietly();
        if (this.opened == false) goto L24;
        this.opened = false;
        TransferListener<? super DefaultHttpDataSource> r3 = this.listener;
        if (r3 == null) goto L24;
        r3.onTransferEnd(this);
    L24:
        throw th;
    L4:
        if (this.inputStream == null) goto L13;
        maybeTerminateInputStream(this.connection, bytesRemaining());     // Catch: Throwable -> L8
        this.inputStream.close();     // Catch: Throwable -> L8 IOException -> L10
    L10:
        e = move-exception;
        throw new HttpDataSource.HttpDataSourceException(e, this.dataSpec, 3);     // Catch: Throwable -> L8
    L13:
        this.inputStream = null;
        closeConnectionQuietly();
        if (this.opened == false) goto L29;
        this.opened = false;
        TransferListener<? super DefaultHttpDataSource> r4 = this.listener;
        if (r4 == null) goto L30;
        r4.onTransferEnd(this);
        return;
    L30:
        return;
    }

    protected final HttpsURLConnection getConnection() {
        return this.connection;
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource
    public Map<String, List<String>> getResponseHeaders() {
        HttpsURLConnection r3 = this.connection;
        if (r3 != null) goto L7;
        return null;
    L7:
        return r3.getHeaderFields();
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public Uri getUri() {
        HttpsURLConnection r3 = this.connection;
        if (r3 != null) goto L7;
        return null;
    L7:
        return Uri.parse(r3.getURL().toString());
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource, com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public long open(DataSpec r8) throws HttpDataSource.HttpDataSourceException {
        this.dataSpec = r8;
        long r3 = 0;
        this.bytesRead = 0;
        this.bytesSkipped = 0;
        HttpsURLConnection r4 = makeConnection(r8);     // Catch: IOException -> L47
        this.connection = r4;     // Catch: IOException -> L47
        int r5 = r4.getResponseCode();     // Catch: IOException -> L44
        if (r5 >= 200) goto L8;
    L40:
        Map<String, List<String>> r6 = this.connection.getHeaderFields();
        closeConnectionQuietly();
        HttpDataSource.InvalidResponseCodeException r7 = new HttpDataSource.InvalidResponseCodeException(r5, r6, r8);
        if (r5 != 416) goto L56;
        r7.initCause(new DataSourceException(0));
        throw r7;
    L56:
        throw r7;
    L8:
        if (r5 > 299) goto L40;
        String r9 = this.connection.getContentType();
        Predicate<String> r10 = this.contentTypePredicate;
        if (r10 != null) goto L13;
    L17:
        if (r5 != 200) goto L21;
        long r11 = r8.position;
        if (r11 == 0) goto L21;
        r3 = r11;
    L21:
        this.bytesToSkip = r3;
        if (r8.isFlagSet(1) == true) goto L30;
        long r12 = r8.length;
        long r13 = -1;
        if (r12 == (-1)) goto L26;
        this.bytesToRead = r12;
    L54:
        this.inputStream = this.connection.getInputStream();     // Catch: IOException -> L37
        this.opened = true;
        TransferListener<? super DefaultHttpDataSource> r14 = this.listener;
        if (r14 == null) goto L36;
        r14.onTransferStart(this, r8);
    L36:
        return this.bytesToRead;
    L37:
        e = move-exception;
        closeConnectionQuietly();
        throw new HttpDataSource.HttpDataSourceException(e, r8, 1);
    L26:
        long r15 = getContentLength(this.connection);
        if (r15 == (-1)) goto L29;
        r13 = r15 - this.bytesToSkip;
    L29:
        this.bytesToRead = r13;
        goto L54
    L30:
        this.bytesToRead = r8.length;
        goto L54
    L13:
        if (r10.evaluate(r9) == true) goto L17;
        closeConnectionQuietly();
        throw new HttpDataSource.InvalidContentTypeException(r9, r8);
    L44:
        e = move-exception;
        closeConnectionQuietly();
        throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + r8.uri.toString(), e, r8, 1);
    L47:
        e = move-exception;
        throw new HttpDataSource.HttpDataSourceException("Unable to connect to " + r8.uri.toString(), e, r8, 1);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource, com.mbridge.msdk.playercommon.exoplayer2.upstream.DataSource
    public int read(byte[] r3, int r4, int r5) throws HttpDataSource.HttpDataSourceException {
        skipInternal();     // Catch: IOException -> L4
        return readInternal(r3, r4, r5);
    L4:
        e = move-exception;
        throw new HttpDataSource.HttpDataSourceException(e, this.dataSpec, 2);
    }

    @Override // com.mbridge.msdk.playercommon.exoplayer2.upstream.HttpDataSource
    public void setRequestProperty(String r3, String r4) {
        Assertions.checkNotNull(r3);
        Assertions.checkNotNull(r4);
        this.requestProperties.set(r3, r4);
    }

    public DefaultHttpDataSource(String r7, Predicate<String> r8, TransferListener<? super DefaultHttpDataSource> r9) {
        this(r7, r8, r9, 8000, 8000);
    }

    public DefaultHttpDataSource(String r9, Predicate<String> r10, TransferListener<? super DefaultHttpDataSource> r11, int r12, int r13) {
        this(r9, r10, r11, r12, r13, false, null);
    }

    public DefaultHttpDataSource(String r3, Predicate<String> r4, TransferListener<? super DefaultHttpDataSource> r5, int r6, int r7, boolean r8, HttpDataSource.RequestProperties r9) {
        this.userAgent = Assertions.checkNotEmpty(r3);
        this.contentTypePredicate = r4;
        this.listener = r5;
        this.requestProperties = new HttpDataSource.RequestProperties();
        this.connectTimeoutMillis = r6;
        this.readTimeoutMillis = r7;
        this.allowCrossProtocolRedirects = r8;
        this.defaultRequestProperties = r9;
    }

    private HttpsURLConnection makeConnection(URL r5, byte[] r6, long r7, long r9, boolean r11, boolean r12) throws IOException {
        HttpsURLConnection r3 = (HttpsURLConnection) r5.openConnection();
        r3.setHostnameVerifier(new MBridgeHostnameVerifier(r5));
        r3.setConnectTimeout(this.connectTimeoutMillis);
        r3.setReadTimeout(this.readTimeoutMillis);
        HttpDataSource.RequestProperties r8 = this.defaultRequestProperties;
        if (r8 == null) goto L8;
        Iterator<Map.Entry<String, String>> r10 = r8.getSnapshot().entrySet().iterator();
    L6:
        if (r10.hasNext() == false) goto L8;
        Map.Entry<String, String> r4 = r10.next();
        r3.setRequestProperty(r4.getKey(), r4.getValue());
    L8:
        Iterator<Map.Entry<String, String>> r13 = this.requestProperties.getSnapshot().entrySet().iterator();
    L10:
        if (r13.hasNext() == false) goto L13;
        Map.Entry<String, String> r14 = r13.next();
        r3.setRequestProperty(r14.getKey(), r14.getValue());
        goto L10
    L13:
        if (r7 == 0) goto L15;
    L16:
        String r15 = "bytes=" + r7 + "-";
        if (r9 == (-1)) goto L19;
        r15 = r15 + ((r7 + r9) - 1);
    L19:
        r3.setRequestProperty("Range", r15);
    L20:
        r3.setRequestProperty("User-Agent", this.userAgent);
        if (r11 == true) goto L23;
        r3.setRequestProperty("Accept-Encoding", "identity");
    L23:
        r3.setInstanceFollowRedirects(r12);
        if (r6 == null) goto L26;
        boolean r16 = true;
    L27:
        r3.setDoOutput(r16);
        if (r6 == null) goto L35;
        r3.setRequestMethod("POST");
        if (r6.length != 0) goto L33;
        r3.connect();
        return r3;
    L33:
        r3.setFixedLengthStreamingMode(r6.length);
        r3.connect();
        OutputStream r17 = r3.getOutputStream();
        r17.write(r6);
        r17.close();
        return r3;
    L35:
        r3.connect();
        return r3;
    L26:
        r16 = false;
        goto L27
    L15:
        if (r9 == (-1)) goto L20;
        goto L16
    }
}
