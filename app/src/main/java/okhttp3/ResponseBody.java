package okhttp3;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import okhttp3.internal.Util;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\b&\u0018\u0000 #2\u00020\u0001:\u0002$#B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H&¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH&¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H&¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\r\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010\u0003R\u0018\u0010!\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006%"}, d2 = {"Lokhttp3/ResponseBody;", "Ljava/io/Closeable;", "<init>", "()V", "Ljava/nio/charset/Charset;", "d", "()Ljava/nio/charset/Charset;", "Lokhttp3/MediaType;", DataTypes.OBJ_CONTENT_TYPE, "()Lokhttp3/MediaType;", "", "contentLength", "()J", "Ljava/io/InputStream;", "byteStream", "()Ljava/io/InputStream;", "Lokio/BufferedSource;", "source", "()Lokio/BufferedSource;", "", "bytes", "()[B", "Lokio/ByteString;", "byteString", "()Lokio/ByteString;", "Ljava/io/Reader;", "charStream", "()Ljava/io/Reader;", "", TypedValues.Custom.S_STRING, "()Ljava/lang/String;", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "reader", "Ljava/io/Reader;", "Companion", "BomAwareReader", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension
public abstract class ResponseBody implements Closeable {

    @NotNull
    public static final Companion Companion = null;

    @Nullable
    private Reader reader;

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lokhttp3/ResponseBody$BomAwareReader;", "Ljava/io/Reader;", "Lokio/BufferedSource;", "source", "Ljava/nio/charset/Charset;", "charset", "<init>", "(Lokio/BufferedSource;Ljava/nio/charset/Charset;)V", "", "cbuf", "", "off", "len", "read", "([CII)I", "", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "()V", "a", "Lokio/BufferedSource;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/nio/charset/Charset;", "", "c", "Z", "closed", "d", "Ljava/io/Reader;", "delegate", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension
    public static final class BomAwareReader extends Reader {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final BufferedSource f96572a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Charset f96573b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f96574c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Reader f96575d;

        public BomAwareReader(BufferedSource r3, Charset r4) {
            Intrinsics.h(r3, "source");
            Intrinsics.h(r4, "charset");
            this.f96572a = r3;
            this.f96573b = r4;
        }

        @Override // java.io.Reader, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.f96574c = true;
            Reader r3 = this.f96575d;
            if (r3 == null) goto L5;
            r3.close();
            Unit r4 = Unit.f86163a;
        L6:
            if (r4 != null) goto L9;
            this.f96572a.close();
            return;
        L9:
            return;
        L5:
            r4 = null;
            goto L6
        }

        @Override // java.io.Reader
        public int read(char[] r5, int r6, int r7) {
            Intrinsics.h(r5, "cbuf");
            if (this.f96574c == true) goto L10;
            Reader r3 = this.f96575d;
            if (r3 != null) goto L8;
            r3 = new InputStreamReader(this.f96572a.V0(), Util.J(this.f96572a, this.f96573b));
            this.f96575d = r3;
        L8:
            return r3.read(r5, r6, r7);
        L10:
            throw new IOException("Stream closed");
        }
    }

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0013\u001a\u00020\u0007*\u00020\u00102\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0018\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001a\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0015\u001a\u00020\rH\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ)\u0010\u001c\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lokhttp3/ResponseBody$Companion;", "", "<init>", "()V", "", "Lokhttp3/MediaType;", DataTypes.OBJ_CONTENT_TYPE, "Lokhttp3/ResponseBody;", "a", "(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/ResponseBody;", "", CmcdData.STREAMING_FORMAT_HLS, "([BLokhttp3/MediaType;)Lokhttp3/ResponseBody;", "Lokio/ByteString;", "g", "(Lokio/ByteString;Lokhttp3/MediaType;)Lokhttp3/ResponseBody;", "Lokio/BufferedSource;", "", "contentLength", "f", "(Lokio/BufferedSource;Lokhttp3/MediaType;J)Lokhttp3/ResponseBody;", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "c", "(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/ResponseBody;", "e", "(Lokhttp3/MediaType;[B)Lokhttp3/ResponseBody;", "d", "(Lokhttp3/MediaType;Lokio/ByteString;)Lokhttp3/ResponseBody;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Lokhttp3/MediaType;JLokio/BufferedSource;)Lokhttp3/ResponseBody;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static /* synthetic */ ResponseBody i(Companion r3, byte[] r4, MediaType r5, int r6, Object r7) {
            if ((r6 & 1) == 0) goto L6;
            r5 = null;
        L6:
            return r3.h(r4, r5);
        }

        public final ResponseBody a(String r4, MediaType r5) {
            Intrinsics.h(r4, "<this>");
            Charset r3 = Charsets.f90872b;
            if (r5 == null) goto L8;
            Charset r6 = MediaType.d(r5, null, 1, null);
            if (r6 != null) goto L7;
            r5 = MediaType.f96426e.b(r5 + "; charset=utf-8");
            goto L8
        L7:
            r3 = r6;
        L8:
            Buffer r7 = new Buffer().b1(r4, r3);
            return f(r7, r5, r7.size());
        }

        public final ResponseBody b(MediaType r3, long r4, BufferedSource r5) {
            Intrinsics.h(r5, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return f(r5, r3, r4);
        }

        public final ResponseBody c(MediaType r3, String r4) {
            Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return a(r4, r3);
        }

        public final ResponseBody d(MediaType r3, ByteString r4) {
            Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return g(r4, r3);
        }

        public final ResponseBody e(MediaType r3, byte[] r4) {
            Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return h(r4, r3);
        }

        public final ResponseBody f(final BufferedSource r3, final MediaType r4, final long r5) {
            Intrinsics.h(r3, "<this>");
            return new ResponseBody$Companion$asResponseBody$1(r4, r5, r3);
        }

        public final ResponseBody g(ByteString r4, MediaType r5) {
            Intrinsics.h(r4, "<this>");
            return f(new Buffer().E0(r4), r5, r4.Q());
        }

        public final ResponseBody h(byte[] r4, MediaType r5) {
            Intrinsics.h(r4, "<this>");
            return f(new Buffer().F0(r4), r5, r4.length);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public ResponseBody() {
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ResponseBody create(@NotNull String r3, @Nullable MediaType r4) {
        return Companion.a(r3, r4);
    }

    private final Charset d() {
        MediaType r3 = contentType();
        if (r3 == null) goto L9;
        Charset r4 = r3.c(Charsets.f90872b);
        if (r4 == null) goto L9;
        return r4;
    L9:
        return Charsets.f90872b;
    }

    @NotNull
    public final InputStream byteStream() {
        return source().V0();
    }

    @NotNull
    public final ByteString byteString() throws IOException {
        long r3 = contentLength();
        if (r3 > 2147483647L) goto L20;
        BufferedSource r4 = source();
        ByteString r5 = r4.S();     // Catch: Throwable -> L14
        CloseableKt.a(r4, null);
        int r6 = r5.Q();
        if (r3 != (-1)) goto L9;
    L13:
        return r5;
    L9:
        if (r3 == r6) goto L13;
        throw new IOException("Content-Length (" + r3 + ") and stream length (" + r6 + ") disagree");
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        CloseableKt.a(r4, th);
        throw th;
    L20:
        throw new IOException("Cannot buffer entire body for content length: " + r3);
    }

    @NotNull
    public final byte[] bytes() throws IOException {
        long r3 = contentLength();
        if (r3 > 2147483647L) goto L20;
        BufferedSource r4 = source();
        byte[] r5 = r4.G();     // Catch: Throwable -> L14
        CloseableKt.a(r4, null);
        int r6 = r5.length;
        if (r3 != (-1)) goto L9;
    L13:
        return r5;
    L9:
        if (r3 == r6) goto L13;
        throw new IOException("Content-Length (" + r3 + ") and stream length (" + r6 + ") disagree");
    L14:
        th = move-exception;
        throw th;     // Catch: Throwable -> L16
    L16:
        th = move-exception;
        CloseableKt.a(r4, th);
        throw th;
    L20:
        throw new IOException("Cannot buffer entire body for content length: " + r3);
    }

    @NotNull
    public final Reader charStream() {
        Reader r3 = this.reader;
        if (r3 != null) goto L6;
        BomAwareReader r4 = new BomAwareReader(source(), d());
        this.reader = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Util.m(source());
    }

    public abstract long contentLength();

    public abstract MediaType contentType();

    public abstract BufferedSource source();

    @NotNull
    public final String string() throws IOException {
        BufferedSource r3 = source();
        String r4 = r3.Q(Util.J(r3, d()));     // Catch: Throwable -> L6
        CloseableKt.a(r3, null);
        return r4;
    L6:
        th = move-exception;
        throw th;     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        CloseableKt.a(r3, th);
        throw th;
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final ResponseBody create(@Nullable MediaType r3, long r4, @NotNull BufferedSource r5) {
        return Companion.b(r3, r4, r5);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final ResponseBody create(@Nullable MediaType r3, @NotNull String r4) {
        return Companion.c(r3, r4);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final ResponseBody create(@Nullable MediaType r3, @NotNull ByteString r4) {
        return Companion.d(r3, r4);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final ResponseBody create(@Nullable MediaType r3, @NotNull byte[] r4) {
        return Companion.e(r3, r4);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ResponseBody create(@NotNull BufferedSource r3, @Nullable MediaType r4, long r5) {
        return Companion.f(r3, r4, r5);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ResponseBody create(@NotNull ByteString r3, @Nullable MediaType r4) {
        return Companion.g(r3, r4);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final ResponseBody create(@NotNull byte[] r3, @Nullable MediaType r4) {
        return Companion.h(r3, r4);
    }
}
