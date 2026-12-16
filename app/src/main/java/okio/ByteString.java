package okio;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.tiktok.appevents.edp.TTEDPEventConstants;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0002\b\u0018\b\u0016\u0018\u0000 \u00172\u00020\u00012\b\u0012\u0004\u0012\u00020\u00000\u0002:\u0001aB\u0011\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0017\u0010\u0012J\r\u0010\u0018\u001a\u00020\u0000¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0000¢\u0006\u0004\b\u001a\u0010\u0019J\r\u0010\u001b\u001a\u00020\u0000¢\u0006\u0004\b\u001b\u0010\u0019J\u0017\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001c\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001f\u0010\u0012J\u000f\u0010 \u001a\u00020\u0000H\u0016¢\u0006\u0004\b \u0010\u0019J#\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\"\u001a\u00020!2\b\b\u0002\u0010#\u001a\u00020!H\u0017¢\u0006\u0004\b$\u0010%J\u0017\u0010(\u001a\u00020'2\u0006\u0010&\u001a\u00020!H\u0010¢\u0006\u0004\b(\u0010)J\u0018\u0010+\u001a\u00020'2\u0006\u0010*\u001a\u00020!H\u0087\u0002¢\u0006\u0004\b+\u0010)J\u000f\u0010,\u001a\u00020!H\u0010¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u0003H\u0016¢\u0006\u0004\b.\u0010/J\u000f\u00100\u001a\u00020\u0003H\u0010¢\u0006\u0004\b0\u0010/J'\u00105\u001a\u00020\t2\u0006\u00102\u001a\u0002012\u0006\u00103\u001a\u00020!2\u0006\u00104\u001a\u00020!H\u0010¢\u0006\u0004\b5\u00106J/\u0010:\u001a\u0002092\u0006\u00103\u001a\u00020!2\u0006\u00107\u001a\u00020\u00002\u0006\u00108\u001a\u00020!2\u0006\u00104\u001a\u00020!H\u0016¢\u0006\u0004\b:\u0010;J/\u0010<\u001a\u0002092\u0006\u00103\u001a\u00020!2\u0006\u00107\u001a\u00020\u00032\u0006\u00108\u001a\u00020!2\u0006\u00104\u001a\u00020!H\u0016¢\u0006\u0004\b<\u0010=J\u0015\u0010?\u001a\u0002092\u0006\u0010>\u001a\u00020\u0000¢\u0006\u0004\b?\u0010@J\u0015\u0010B\u001a\u0002092\u0006\u0010A\u001a\u00020\u0000¢\u0006\u0004\bB\u0010@J!\u0010D\u001a\u00020!2\u0006\u00107\u001a\u00020\u00002\b\b\u0002\u0010C\u001a\u00020!H\u0007¢\u0006\u0004\bD\u0010EJ!\u0010F\u001a\u00020!2\u0006\u00107\u001a\u00020\u00032\b\b\u0002\u0010C\u001a\u00020!H\u0017¢\u0006\u0004\bF\u0010GJ!\u0010H\u001a\u00020!2\u0006\u00107\u001a\u00020\u00002\b\b\u0002\u0010C\u001a\u00020!H\u0007¢\u0006\u0004\bH\u0010EJ!\u0010I\u001a\u00020!2\u0006\u00107\u001a\u00020\u00032\b\b\u0002\u0010C\u001a\u00020!H\u0017¢\u0006\u0004\bI\u0010GJ\u001a\u0010K\u001a\u0002092\b\u00107\u001a\u0004\u0018\u00010JH\u0096\u0002¢\u0006\u0004\bK\u0010LJ\u000f\u0010M\u001a\u00020!H\u0016¢\u0006\u0004\bM\u0010-J\u0018\u0010N\u001a\u00020!2\u0006\u00107\u001a\u00020\u0000H\u0096\u0002¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0010H\u0016¢\u0006\u0004\bP\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bS\u0010/R\"\u0010M\u001a\u00020!8\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010-\"\u0004\bW\u0010XR$\u0010^\u001a\u0004\u0018\u00010\u00108\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bY\u0010Z\u001a\u0004\b[\u0010\u0012\"\u0004\b\\\u0010]R\u0011\u0010`\u001a\u00020!8G¢\u0006\u0006\u001a\u0004\b_\u0010-¨\u0006b"}, d2 = {"Lokio/ByteString;", "Ljava/io/Serializable;", "", "", "data", "<init>", "([B)V", "Ljava/io/ObjectInputStream;", "in", "", "readObject", "(Ljava/io/ObjectInputStream;)V", "Ljava/io/ObjectOutputStream;", "out", "writeObject", "(Ljava/io/ObjectOutputStream;)V", "", "Y", "()Ljava/lang/String;", "Ljava/nio/charset/Charset;", "charset", ExifInterface.LATITUDE_SOUTH, "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "d", "H", "()Lokio/ByteString;", "O", "P", "algorithm", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Lokio/ByteString;", "w", ExifInterface.LONGITUDE_WEST, "", "beginIndex", "endIndex", "T", "(II)Lokio/ByteString;", "pos", "", "C", "(I)B", TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX, "p", "u", "()I", "X", "()[B", "B", "Lokio/Buffer;", "buffer", "offset", "byteCount", "Z", "(Lokio/Buffer;II)V", "other", "otherOffset", "", "J", "(ILokio/ByteString;II)Z", "K", "(I[BII)Z", "prefix", "R", "(Lokio/ByteString;)Z", "suffix", "o", "fromIndex", "x", "(Lokio/ByteString;I)I", "z", "([BI)I", ExifInterface.LONGITUDE_EAST, "F", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "f", "(Lokio/ByteString;)I", InAppPurchaseConstants.METHOD_TO_STRING, "a", "[B", CmcdData.STREAMING_FORMAT_SS, DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "t", "L", "(I)V", "c", "Ljava/lang/String;", "v", "N", "(Ljava/lang/String;)V", "utf8", "Q", "size", "Companion", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
public class ByteString implements Serializable, Comparable<ByteString> {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final Companion f97265d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final ByteString f97266e = null;
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final byte[] f97267a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient int f97268b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private transient String f97269c;

    @Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0002\u0010\u0005\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u00020\u0004\"\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\tJ'\u0010\r\u001a\u00020\u0007*\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u0013\u0010\u0010\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0014\u001a\u00020\u0007*\u00020\u000f2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0016\u0010\u0011J\u0013\u0010\u0017\u001a\u00020\u0007*\u00020\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0011J\u001b\u0010\u0019\u001a\u00020\u0007*\u00020\u00182\u0006\u0010\f\u001a\u00020\nH\u0007¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001e\u001a\u00020\u001d8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lokio/ByteString$Companion;", "", "<init>", "()V", "", "", "data", "Lokio/ByteString;", "e", "([B)Lokio/ByteString;", "", "offset", "byteCount", "f", "([BII)Lokio/ByteString;", "", "d", "(Ljava/lang/String;)Lokio/ByteString;", "Ljava/nio/charset/Charset;", "charset", "c", "(Ljava/lang/String;Ljava/nio/charset/Charset;)Lokio/ByteString;", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Ljava/io/InputStream;", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/io/InputStream;I)Lokio/ByteString;", "EMPTY", "Lokio/ByteString;", "", "serialVersionUID", "J", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public static /* synthetic */ ByteString g(Companion r3, byte[] r4, int r5, int r6, int r7, Object r8) {
            if ((r7 & 1) == 0) goto L6;
            r5 = 0;
        L6:
            if ((r7 & 2) == 0) goto L9;
            r6 = SegmentedByteString.c();
        L9:
            return r3.f(r4, r5, r6);
        }

        public final ByteString a(String r3) {
            Intrinsics.h(r3, "<this>");
            byte[] r4 = Base64.a(r3);
            if (r4 != null) goto L5;
            return null;
        L5:
            return new ByteString(r4);
        }

        public final ByteString b(String r6) {
            Intrinsics.h(r6, "<this>");
            if ((r6.length() % 2) != 0) goto L10;
            int r3 = r6.length() / 2;
            byte[] r4 = new byte[r3];
            int r5 = 0;
        L5:
            if (r5 >= r3) goto L8;
            int r7 = r5 * 2;
            r4[r5] = (byte) ((okio.internal.ByteString.b(r6.charAt(r7)) << 4) + okio.internal.ByteString.b(r6.charAt(r7 + 1)));
            r5 = r5 + 1;
            goto L5
        L8:
            return new ByteString(r4);
        L10:
            throw new IllegalArgumentException(("Unexpected hex string: " + r6).toString());
        }

        public final ByteString c(String r3, Charset r4) {
            Intrinsics.h(r3, "<this>");
            Intrinsics.h(r4, "charset");
            byte[] r5 = r3.getBytes(r4);
            Intrinsics.g(r5, "getBytes(...)");
            return new ByteString(r5);
        }

        public final ByteString d(String r3) {
            Intrinsics.h(r3, "<this>");
            ByteString r4 = new ByteString(_JvmPlatformKt.a(r3));
            r4.N(r3);
            return r4;
        }

        public final ByteString e(byte... r3) {
            Intrinsics.h(r3, "data");
            byte[] r4 = Arrays.copyOf(r3, r3.length);
            Intrinsics.g(r4, "copyOf(...)");
            return new ByteString(r4);
        }

        public final ByteString f(byte[] r8, int r9, int r10) {
            Intrinsics.h(r8, "<this>");
            int r11 = SegmentedByteString.f(r8, r10);
            SegmentedByteString.b(r8.length, r9, r11);
            return new ByteString(ArraysKt.t(r8, r9, r11 + r9));
        }

        public final ByteString h(InputStream r5, int r6) {
            Intrinsics.h(r5, "<this>");
            if (r6 < 0) goto L14;
            byte[] r3 = new byte[r6];
            int r4 = 0;
        L5:
            if (r4 >= r6) goto L12;
            int r7 = r5.read(r3, r4, r6 - r4);
            if (r7 == (-1)) goto L10;
            r4 = r4 + r7;
            goto L5
        L10:
            throw new EOFException();
        L12:
            return new ByteString(r3);
        L14:
            throw new IllegalArgumentException(("byteCount < 0: " + r6).toString());
        }

        private Companion() {
        }
    }

    static {
        f97265d = new Companion(null);
        f97266e = new ByteString(new byte[0]);
    }

    public ByteString(byte[] r3) {
        Intrinsics.h(r3, "data");
        this.f97267a = r3;
    }

    public static /* synthetic */ int A(ByteString r3, ByteString r4, int r5, int r6, Object r7) {
        if (r7 != null) goto L9;
        if ((r6 & 2) == 0) goto L7;
        r5 = 0;
    L7:
        return r3.x(r4, r5);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: indexOf");
    }

    public static /* synthetic */ int G(ByteString r3, ByteString r4, int r5, int r6, Object r7) {
        if (r7 != null) goto L9;
        if ((r6 & 2) == 0) goto L7;
        r5 = SegmentedByteString.c();
    L7:
        return r3.E(r4, r5);
    L9:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: lastIndexOf");
    }

    public static final ByteString I(byte... r3) {
        return f97265d.e(r3);
    }

    public static /* synthetic */ ByteString V(ByteString r3, int r4, int r5, int r6, Object r7) {
        if (r7 != null) goto L12;
        if ((r6 & 1) == 0) goto L7;
        r4 = 0;
    L7:
        if ((r6 & 2) == 0) goto L10;
        r5 = SegmentedByteString.c();
    L10:
        return r3.T(r4, r5);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: substring");
    }

    public static final ByteString h(String r3) {
        return f97265d.b(r3);
    }

    public static final ByteString k(String r3) {
        return f97265d.d(r3);
    }

    private final void readObject(ObjectInputStream r3) throws IOException {
        int r4 = r3.readInt();
        ByteString r5 = f97265d.h(r3, r4);
        Field r6 = ByteString.class.getDeclaredField("a");
        r6.setAccessible(true);
        r6.set(this, r5.f97267a);
    }

    private final void writeObject(ObjectOutputStream r3) throws IOException {
        r3.writeInt(this.f97267a.length);
        r3.write(this.f97267a);
    }

    public byte[] B() {
        return s();
    }

    public byte C(int r3) {
        return s()[r3];
    }

    public final int E(ByteString r3, int r4) {
        Intrinsics.h(r3, "other");
        return F(r3.B(), r4);
    }

    public int F(byte[] r4, int r5) {
        Intrinsics.h(r4, "other");
        int r6 = Math.min(SegmentedByteString.e(this, r5), s().length - r4.length);
    L4:
        if ((-1) >= r6) goto L9;
        if (SegmentedByteString.a(s(), r6, r4, 0, r4.length) == true) goto L7;
        r6 = r6 - 1;
        goto L4
    L7:
        return r6;
    L9:
        return -1;
    }

    public final ByteString H() {
        return i(SameMD5.TAG);
    }

    public boolean J(int r3, ByteString r4, int r5, int r6) {
        Intrinsics.h(r4, "other");
        return r4.K(r5, s(), r3, r6);
    }

    public boolean K(int r3, byte[] r4, int r5, int r6) {
        Intrinsics.h(r4, "other");
        if (r3 >= 0) goto L5;
        return false;
    L5:
        if (r3 > (s().length - r6)) goto L15;
        if (r5 >= 0) goto L8;
        return false;
    L8:
        if (r5 <= (r4.length - r6)) goto L10;
        return false;
    L10:
        if (SegmentedByteString.a(s(), r3, r4, r5, r6) == false) goto L18;
        return true;
    L18:
        return false;
    L15:
        return false;
    }

    public final void L(int r3) {
        this.f97268b = r3;
    }

    public final void N(String r3) {
        this.f97269c = r3;
    }

    public final ByteString O() {
        return i(AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1);
    }

    public final ByteString P() {
        return i("SHA-256");
    }

    public final int Q() {
        return u();
    }

    public final boolean R(ByteString r3) {
        Intrinsics.h(r3, "prefix");
        return J(0, r3, 0, r3.Q());
    }

    public String S(Charset r3) {
        Intrinsics.h(r3, "charset");
        return new String(this.f97267a, r3);
    }

    public ByteString T(int r3, int r4) {
        int r5 = SegmentedByteString.e(this, r4);
        if (r3 < 0) goto L19;
        if (r5 > s().length) goto L17;
        if ((r5 - r3) < 0) goto L15;
        if (r3 != 0) goto L13;
        if (r5 != s().length) goto L13;
        return this;
    L13:
        return new ByteString(ArraysKt.t(s(), r3, r5));
    L15:
        throw new IllegalArgumentException("endIndex < beginIndex");
    L17:
        throw new IllegalArgumentException(("endIndex > length(" + s().length + ')').toString());
    L19:
        throw new IllegalArgumentException("beginIndex < 0");
    }

    public ByteString W() {
        int r3 = 0;
    L4:
        if (r3 >= s().length) goto L22;
        byte r4 = s()[r3];
        if (r4 < 65) goto L21;
        if (r4 > 90) goto L21;
        byte[] r5 = s();
        byte[] r6 = Arrays.copyOf(r5, r5.length);
        Intrinsics.g(r6, "copyOf(...)");
        int r7 = r3 + 1;
        r6[r3] = (byte) (r4 + 32);
    L12:
        if (r7 >= r6.length) goto L20;
        byte r8 = r6[r7];
        if (r8 < 65) goto L18;
        if (r8 > 90) goto L18;
        r6[r7] = (byte) (r8 + 32);
    L18:
        r7 = r7 + 1;
        goto L12
    L20:
        return new ByteString(r6);
    L21:
        r3 = r3 + 1;
        goto L4
    L22:
        return this;
    }

    public byte[] X() {
        byte[] r3 = s();
        byte[] r4 = Arrays.copyOf(r3, r3.length);
        Intrinsics.g(r4, "copyOf(...)");
        return r4;
    }

    public String Y() {
        String r3 = v();
        if (r3 != null) goto L6;
        String r4 = _JvmPlatformKt.c(B());
        N(r4);
        return r4;
    L6:
        return r3;
    }

    public void Z(Buffer r3, int r4, int r5) {
        Intrinsics.h(r3, "buffer");
        okio.internal.ByteString.d(this, r3, r4, r5);
    }

    @Override // java.lang.Comparable
    public /* bridge */ /* synthetic */ int compareTo(ByteString r3) {
        return f(r3);
    }

    public String d() {
        return Base64.c(s(), null, 1, null);
    }

    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == false) goto L12;
        ByteString r6 = (ByteString) r5;
        if (r6.Q() != s().length) goto L12;
        if (r6.K(0, s(), 0, s().length) == false) goto L12;
        return true;
    L12:
        return false;
    }

    public int f(ByteString r10) {
        Intrinsics.h(r10, "other");
        int r3 = Q();
        int r4 = r10.Q();
        int r5 = Math.min(r3, r4);
        int r6 = 0;
    L4:
        if (r6 >= r5) goto L11;
        int r7 = p(r6) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r8 = r10.p(r6) & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        if (r7 != r8) goto L8;
        r6 = r6 + 1;
        goto L4
    L8:
        if (r7 >= r8) goto L10;
        return -1;
    L10:
        return 1;
    L11:
        if (r3 != r4) goto L13;
        return 0;
    L13:
        if (r3 >= r4) goto L15;
        return -1;
    L15:
        return 1;
    }

    public int hashCode() {
        int r3 = t();
        if (r3 == 0) goto L5;
        return r3;
    L5:
        int r4 = Arrays.hashCode(s());
        L(r4);
        return r4;
    }

    public ByteString i(String r4) {
        Intrinsics.h(r4, "algorithm");
        MessageDigest r5 = MessageDigest.getInstance(r4);
        r5.update(this.f97267a, 0, Q());
        byte[] r6 = r5.digest();
        Intrinsics.e(r6);
        return new ByteString(r6);
    }

    public final boolean o(ByteString r4) {
        Intrinsics.h(r4, "suffix");
        return J(Q() - r4.Q(), r4, 0, r4.Q());
    }

    public final byte p(int r3) {
        return C(r3);
    }

    public final byte[] s() {
        return this.f97267a;
    }

    public final int t() {
        return this.f97268b;
    }

    public String toString() {
        if (s().length != 0) goto L6;
        return "[size=0]";
    L6:
        int r3 = okio.internal.ByteString.a(s(), 64);
        if (r3 == (-1)) goto L9;
        String r4 = Y();
        String r7 = r4.substring(0, r3);
        Intrinsics.g(r7, "substring(...)");
        String r5 = StringsKt.U(StringsKt.U(StringsKt.U(r7, "\\", "\\\\", false, 4, null), "\n", "\\n", false, 4, null), "\r", "\\r", false, 4, null);
        if (r3 >= r4.length()) goto L30;
        return "[size=" + s().length + " text=" + r5 + "…]";
    L30:
        return "[text=" + r5 + ']';
    L9:
        if (s().length <= 64) goto L11;
        StringBuilder r6 = new StringBuilder();
        r6.append("[size=");
        r6.append(s().length);
        r6.append(" hex=");
        int r8 = SegmentedByteString.e(this, 64);
        if (r8 > s().length) goto L24;
        if (r8 < 0) goto L22;
        if (r8 != s().length) goto L18;
        ByteString r9 = this;
    L19:
        r6.append(r9.w());
        r6.append("…]");
        return r6.toString();
    L18:
        r9 = new ByteString(ArraysKt.t(s(), 0, r8));
        goto L19
    L22:
        throw new IllegalArgumentException("endIndex < beginIndex");
    L24:
        throw new IllegalArgumentException(("endIndex > length(" + s().length + ')').toString());
    L11:
        return "[hex=" + w() + ']';
    }

    public int u() {
        return s().length;
    }

    public final String v() {
        return this.f97269c;
    }

    public String w() {
        char[] r3 = new char[s().length * 2];
        byte[] r4 = s();
        int r5 = r4.length;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r6 >= r5) goto L6;
        byte r8 = r4[r6];
        int r9 = r7 + 1;
        r3[r7] = okio.internal.ByteString.f()[(r8 >> 4) & 15];
        r7 = r7 + 2;
        r3[r9] = okio.internal.ByteString.f()[r8 & 15];
        r6 = r6 + 1;
        goto L3
    L6:
        return StringsKt.F(r3);
    }

    public final int x(ByteString r3, int r4) {
        Intrinsics.h(r3, "other");
        return z(r3.B(), r4);
    }

    public int z(byte[] r5, int r6) {
        Intrinsics.h(r5, "other");
        int r3 = s().length - r5.length;
        int r7 = Math.max(r6, 0);
        if (r7 <= r3) goto L5;
        return -1;
    L5:
        if (SegmentedByteString.a(s(), r7, r5, 0, r5.length) == true) goto L6;
        if (r7 == r3) goto L13;
        r7 = r7 + 1;
        goto L5
    L13:
        return -1;
    L6:
        return r7;
    }
}
