package okhttp3;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.internal.Util;
import okio.BufferedSink;
import okio.ByteString;
import org.jaudiotagger.tag.datatype.DataTypes;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b&\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0016J\n\u0010\u0005\u001a\u0004\u0018\u00010\u0006H&J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH&¨\u0006\u000f"}, d2 = {"Lokhttp3/RequestBody;", "", "()V", "contentLength", "", DataTypes.OBJ_CONTENT_TYPE, "Lokhttp3/MediaType;", "isDuplex", "", "isOneShot", "writeTo", "", "sink", "Lokio/BufferedSink;", "Companion", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
public abstract class RequestBody {

    @NotNull
    public static final Companion Companion = null;

    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u0007*\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\u00020\u0007*\u00020\n2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u000b\u0010\fJ3\u0010\u0011\u001a\u00020\u0007*\u00020\r2\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0014\u001a\u00020\u0007*\u00020\u00132\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0017\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J!\u0010\u0019\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aJ5\u0010\u001b\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0016\u001a\u00020\r2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001e\u001a\u00020\u00072\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lokhttp3/RequestBody$Companion;", "", "<init>", "()V", "", "Lokhttp3/MediaType;", DataTypes.OBJ_CONTENT_TYPE, "Lokhttp3/RequestBody;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/lang/String;Lokhttp3/MediaType;)Lokhttp3/RequestBody;", "Lokio/ByteString;", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Lokio/ByteString;Lokhttp3/MediaType;)Lokhttp3/RequestBody;", "", "", "offset", "byteCount", CmcdData.OBJECT_TYPE_MANIFEST, "([BLokhttp3/MediaType;II)Lokhttp3/RequestBody;", "Ljava/io/File;", "a", "(Ljava/io/File;Lokhttp3/MediaType;)Lokhttp3/RequestBody;", HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT, "d", "(Lokhttp3/MediaType;Ljava/lang/String;)Lokhttp3/RequestBody;", "e", "(Lokhttp3/MediaType;Lokio/ByteString;)Lokhttp3/RequestBody;", CmcdData.STREAMING_FORMAT_HLS, "(Lokhttp3/MediaType;[BII)Lokhttp3/RequestBody;", "file", "c", "(Lokhttp3/MediaType;Ljava/io/File;)Lokhttp3/RequestBody;", "okhttp"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static /* synthetic */ RequestBody n(Companion r3, MediaType r4, byte[] r5, int r6, int r7, int r8, Object r9) {
            if ((r8 & 4) == 0) goto L6;
            r6 = 0;
        L6:
            if ((r8 & 8) == 0) goto L9;
            r7 = r5.length;
        L9:
            return r3.h(r4, r5, r6, r7);
        }

        public static /* synthetic */ RequestBody o(Companion r3, byte[] r4, MediaType r5, int r6, int r7, int r8, Object r9) {
            if ((r8 & 1) == 0) goto L6;
            r5 = null;
        L6:
            if ((r8 & 2) == 0) goto L9;
            r6 = 0;
        L9:
            if ((r8 & 4) == 0) goto L12;
            r7 = r4.length;
        L12:
            return r3.m(r4, r5, r6, r7);
        }

        public final RequestBody a(final File r3, final MediaType r4) {
            Intrinsics.h(r3, "<this>");
            return new RequestBody$Companion$asRequestBody$1(r4, r3);
        }

        public final RequestBody b(String r4, MediaType r5) {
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
            byte[] r7 = r4.getBytes(r3);
            Intrinsics.g(r7, "this as java.lang.String).getBytes(charset)");
            return m(r7, r5, 0, r7.length);
        }

        public final RequestBody c(MediaType r3, File r4) {
            Intrinsics.h(r4, "file");
            return a(r4, r3);
        }

        public final RequestBody d(MediaType r3, String r4) {
            Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return b(r4, r3);
        }

        public final RequestBody e(MediaType r3, ByteString r4) {
            Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return i(r4, r3);
        }

        public final RequestBody f(MediaType r9, byte[] r10) {
            Intrinsics.h(r10, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return n(this, r9, r10, 0, 0, 12, null);
        }

        public final RequestBody g(MediaType r9, byte[] r10, int r11) {
            Intrinsics.h(r10, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return n(this, r9, r10, r11, 0, 8, null);
        }

        public final RequestBody h(MediaType r3, byte[] r4, int r5, int r6) {
            Intrinsics.h(r4, HandleInvocationsFromAdViewer.KEY_PRIVACY_UPDATE_CONTENT);
            return m(r4, r3, r5, r6);
        }

        public final RequestBody i(final ByteString r3, final MediaType r4) {
            Intrinsics.h(r3, "<this>");
            return new RequestBody$Companion$toRequestBody$1(r4, r3);
        }

        public final RequestBody j(byte[] r9) {
            Intrinsics.h(r9, "<this>");
            return o(this, r9, null, 0, 0, 7, null);
        }

        public final RequestBody k(byte[] r9, MediaType r10) {
            Intrinsics.h(r9, "<this>");
            return o(this, r9, r10, 0, 0, 6, null);
        }

        public final RequestBody l(byte[] r9, MediaType r10, int r11) {
            Intrinsics.h(r9, "<this>");
            return o(this, r9, r10, r11, 0, 4, null);
        }

        public final RequestBody m(final byte[] r8, final MediaType r9, final int r10, final int r11) {
            Intrinsics.h(r8, "<this>");
            Util.l(r8.length, r10, r11);
            return new RequestBody$Companion$toRequestBody$2(r9, r11, r8, r10);
        }

        private Companion() {
        }
    }

    static {
        Companion = new Companion(null);
    }

    public RequestBody() {
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final RequestBody create(@NotNull File r3, @Nullable MediaType r4) {
        return Companion.a(r3, r4);
    }

    public long contentLength() throws IOException {
        return -1;
    }

    public abstract MediaType contentType();

    public boolean isDuplex() {
        return false;
    }

    public boolean isOneShot() {
        return false;
    }

    public abstract void writeTo(BufferedSink r3);

    @JvmStatic
    @JvmName
    @NotNull
    public static final RequestBody create(@NotNull String r3, @Nullable MediaType r4) {
        return Companion.b(r3, r4);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final RequestBody create(@Nullable MediaType r3, @NotNull File r4) {
        return Companion.c(r3, r4);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final RequestBody create(@Nullable MediaType r3, @NotNull String r4) {
        return Companion.d(r3, r4);
    }

    @Deprecated
    @JvmStatic
    @NotNull
    public static final RequestBody create(@Nullable MediaType r3, @NotNull ByteString r4) {
        return Companion.e(r3, r4);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final RequestBody create(@Nullable MediaType r3, @NotNull byte[] r4) {
        return Companion.f(r3, r4);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final RequestBody create(@Nullable MediaType r3, @NotNull byte[] r4, int r5) {
        return Companion.g(r3, r4, r5);
    }

    @JvmStatic
    @NotNull
    @Deprecated
    @JvmOverloads
    public static final RequestBody create(@Nullable MediaType r3, @NotNull byte[] r4, int r5, int r6) {
        return Companion.h(r3, r4, r5, r6);
    }

    @JvmStatic
    @JvmName
    @NotNull
    public static final RequestBody create(@NotNull ByteString r3, @Nullable MediaType r4) {
        return Companion.i(r3, r4);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final RequestBody create(@NotNull byte[] r3) {
        return Companion.j(r3);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final RequestBody create(@NotNull byte[] r3, @Nullable MediaType r4) {
        return Companion.k(r3, r4);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final RequestBody create(@NotNull byte[] r3, @Nullable MediaType r4, int r5) {
        return Companion.l(r3, r4, r5);
    }

    @JvmStatic
    @JvmName
    @NotNull
    @JvmOverloads
    public static final RequestBody create(@NotNull byte[] r3, @Nullable MediaType r4, int r5, int r6) {
        return Companion.m(r3, r4, r5, r6);
    }
}
