package okio;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: renamed from: okio.SegmentedByteString, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0005\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0000\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u001f\b\u0000\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0016\u0010\nJ\u0017\u0010\u0018\u001a\u00020\u00012\u0006\u0010\u0017\u001a\u00020\u0010H\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001c\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010!\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u001aH\u0010¢\u0006\u0004\b!\u0010\"J\u000f\u0010#\u001a\u00020\u001aH\u0010¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u0003H\u0016¢\u0006\u0004\b%\u0010&J'\u0010,\u001a\u00020+2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001aH\u0010¢\u0006\u0004\b,\u0010-J/\u00101\u001a\u0002002\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00012\u0006\u0010/\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b1\u00102J/\u00103\u001a\u0002002\u0006\u0010)\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00032\u0006\u0010/\u001a\u00020\u001a2\u0006\u0010*\u001a\u00020\u001aH\u0016¢\u0006\u0004\b3\u00104J\u001f\u00106\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u001aH\u0016¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\u00032\u0006\u00105\u001a\u00020\u001aH\u0016¢\u0006\u0004\b8\u00107J\u000f\u00109\u001a\u00020\u0003H\u0010¢\u0006\u0004\b9\u0010&J\u001a\u0010;\u001a\u0002002\b\u0010.\u001a\u0004\u0018\u00010:H\u0096\u0002¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\u001aH\u0016¢\u0006\u0004\b=\u0010$J\u000f\u0010>\u001a\u00020\u0010H\u0016¢\u0006\u0004\b>\u0010\u0014R \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b?\u0010@\u001a\u0004\bA\u0010BR\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F¨\u0006G"}, d2 = {"Lokio/SegmentedByteString;", "Lokio/ByteString;", "", "", "segments", "", "directory", "<init>", "([[B[I)V", "d0", "()Lokio/ByteString;", "Ljava/lang/Object;", "writeReplace", "()Ljava/lang/Object;", "Ljava/nio/charset/Charset;", "charset", "", ExifInterface.LATITUDE_SOUTH, "(Ljava/nio/charset/Charset;)Ljava/lang/String;", "d", "()Ljava/lang/String;", "w", ExifInterface.LONGITUDE_WEST, "algorithm", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;)Lokio/ByteString;", "", "beginIndex", "endIndex", "T", "(II)Lokio/ByteString;", "pos", "", "C", "(I)B", "u", "()I", "X", "()[B", "Lokio/Buffer;", "buffer", "offset", "byteCount", "", "Z", "(Lokio/Buffer;II)V", "other", "otherOffset", "", "J", "(ILokio/ByteString;II)Z", "K", "(I[BII)Z", "fromIndex", "z", "([BI)I", "F", "B", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", InAppPurchaseConstants.METHOD_TO_STRING, "f", "[[B", "c0", "()[[B", "g", "[I", "b0", "()[I", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension
public final class C3590SegmentedByteString extends ByteString {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final transient byte[][] f97383f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final transient int[] f97384g;

    public C3590SegmentedByteString(byte[][] r3, int[] r4) {
        Intrinsics.h(r3, "segments");
        Intrinsics.h(r4, "directory");
        super(ByteString.f97266e.s());
        this.f97383f = r3;
        this.f97384g = r4;
    }

    private final ByteString d0() {
        return new ByteString(X());
    }

    private final Object writeReplace() {
        ByteString r3 = d0();
        Intrinsics.f(r3, "null cannot be cast to non-null type java.lang.Object");
        return r3;
    }

    @Override // okio.ByteString
    public byte[] B() {
        return X();
    }

    @Override // okio.ByteString
    public byte C(int r8) {
        SegmentedByteString.b(b0()[c0().length - 1], r8, 1);
        int r3 = okio.internal.SegmentedByteString.b(this, r8);
        if (r3 != 0) goto L5;
        int r4 = 0;
    L7:
        return c0()[r3][(r8 - r4) + b0()[c0().length + r3]];
    L5:
        r4 = b0()[r3 - 1];
        goto L7
    }

    @Override // okio.ByteString
    public int F(byte[] r3, int r4) {
        Intrinsics.h(r3, "other");
        return d0().F(r3, r4);
    }

    @Override // okio.ByteString
    public boolean J(int r7, ByteString r8, int r9, int r10) {
        Intrinsics.h(r8, "other");
        if (r7 >= 0) goto L5;
    L18:
        return false;
    L5:
        if (r7 > (Q() - r10)) goto L18;
        int r11 = r10 + r7;
        int r3 = okio.internal.SegmentedByteString.b(this, r7);
    L8:
        if (r7 >= r11) goto L16;
        if (r3 != 0) goto L11;
        int r4 = 0;
    L12:
        int r5 = b0()[r3] - r4;
        int r6 = b0()[c0().length + r3];
        int r12 = Math.min(r11, r5 + r4) - r7;
        if (r8.K(r9, c0()[r3], r6 + (r7 - r4), r12) == false) goto L14;
        r9 = r9 + r12;
        r7 = r7 + r12;
        r3 = r3 + 1;
        goto L8
    L14:
        return false;
    L11:
        r4 = b0()[r3 - 1];
        goto L12
    L16:
        return true;
    }

    @Override // okio.ByteString
    public boolean K(int r7, byte[] r8, int r9, int r10) {
        Intrinsics.h(r8, "other");
        if (r7 >= 0) goto L5;
    L21:
        return false;
    L5:
        if (r7 > (Q() - r10)) goto L21;
        if (r9 < 0) goto L21;
        if (r9 > (r8.length - r10)) goto L21;
        int r11 = r10 + r7;
        int r3 = okio.internal.SegmentedByteString.b(this, r7);
    L11:
        if (r7 >= r11) goto L19;
        if (r3 != 0) goto L14;
        int r4 = 0;
    L15:
        int r5 = b0()[r3] - r4;
        int r6 = b0()[c0().length + r3];
        int r12 = Math.min(r11, r5 + r4) - r7;
        if (SegmentedByteString.a(c0()[r3], r6 + (r7 - r4), r8, r9, r12) == false) goto L17;
        r9 = r9 + r12;
        r7 = r7 + r12;
        r3 = r3 + 1;
        goto L11
    L17:
        return false;
    L14:
        r4 = b0()[r3 - 1];
        goto L15
    L19:
        return true;
    }

    @Override // okio.ByteString
    public String S(Charset r3) {
        Intrinsics.h(r3, "charset");
        return d0().S(r3);
    }

    @Override // okio.ByteString
    public ByteString T(int r11, int r12) {
        int r13 = SegmentedByteString.e(this, r12);
        if (r11 < 0) goto L31;
        if (r13 > Q()) goto L29;
        int r3 = r13 - r11;
        if (r3 < 0) goto L27;
        if (r11 == 0) goto L10;
    L12:
        if (r11 == r13) goto L14;
        int r4 = okio.internal.SegmentedByteString.b(this, r11);
        int r14 = okio.internal.SegmentedByteString.b(this, r13 - 1);
        byte[][] r5 = (byte[][]) ArraysKt.u(c0(), r4, r14 + 1);
        int[] r6 = new int[r5.length * 2];
        int r7 = 0;
        if (r4 > r14) goto L21;
        int r8 = r4;
        int r9 = 0;
    L18:
        r6[r9] = Math.min(b0()[r8] - r11, r3);
        int r10 = r9 + 1;
        r6[r9 + r5.length] = b0()[c0().length + r8];
        if (r8 == r14) goto L21;
        r8 = r8 + 1;
        r9 = r10;
    L21:
        if (r4 == 0) goto L24;
        r7 = b0()[r4 - 1];
    L24:
        int r15 = r5.length;
        r6[r15] = r6[r15] + (r11 - r7);
        return new C3590SegmentedByteString(r5, r6);
    L14:
        return ByteString.f97266e;
    L10:
        if (r13 != Q()) goto L12;
        return this;
    L27:
        throw new IllegalArgumentException(("endIndex=" + r13 + " < beginIndex=" + r11).toString());
    L29:
        throw new IllegalArgumentException(("endIndex=" + r13 + " > length(" + Q() + ')').toString());
    L31:
        throw new IllegalArgumentException(("beginIndex=" + r11 + " < 0").toString());
    }

    @Override // okio.ByteString
    public ByteString W() {
        return d0().W();
    }

    @Override // okio.ByteString
    public byte[] X() {
        byte[] r3 = new byte[Q()];
        int r4 = c0().length;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
    L3:
        if (r5 >= r4) goto L5;
        int r8 = b0()[r4 + r5];
        int r9 = b0()[r5];
        int r10 = r9 - r6;
        ArraysKt.i(c0()[r5], r3, r7, r8, r8 + r10);
        r7 = r7 + r10;
        r5 = r5 + 1;
        r6 = r9;
        goto L3
    L5:
        return r3;
    }

    @Override // okio.ByteString
    public void Z(Buffer r12, int r13, int r14) {
        Intrinsics.h(r12, "buffer");
        int r3 = r13 + r14;
        int r4 = okio.internal.SegmentedByteString.b(this, r13);
    L3:
        if (r13 >= r3) goto L12;
        if (r4 != 0) goto L6;
        int r5 = 0;
    L7:
        int r6 = b0()[r4] - r5;
        int r7 = b0()[c0().length + r4];
        int r8 = Math.min(r3, r6 + r5) - r13;
        int r9 = r7 + (r13 - r5);
        Segment r10 = new Segment(c0()[r4], r9, r9 + r8, true, false);
        Segment r11 = r12.f97254a;
        if (r11 != null) goto L10;
        r10.f97377g = r10;
        r10.f97376f = r10;
        r12.f97254a = r10;
    L11:
        r13 = r13 + r8;
        r4 = r4 + 1;
        goto L3
    L10:
        Intrinsics.e(r11);
        Segment r15 = r11.f97377g;
        Intrinsics.e(r15);
        r15.c(r10);
        goto L11
    L6:
        r5 = b0()[r4 - 1];
        goto L7
    L12:
        r12.w0(r12.size() + ((long) r14));
    }

    public final int[] b0() {
        return this.f97384g;
    }

    public final byte[][] c0() {
        return this.f97383f;
    }

    @Override // okio.ByteString
    public String d() {
        return d0().d();
    }

    @Override // okio.ByteString
    public boolean equals(Object r5) {
        if (r5 != this) goto L6;
        return true;
    L6:
        if ((r5 instanceof ByteString) == false) goto L12;
        ByteString r6 = (ByteString) r5;
        if (r6.Q() != Q()) goto L12;
        if (J(0, r6, 0, Q()) == false) goto L12;
        return true;
    L12:
        return false;
    }

    @Override // okio.ByteString
    public int hashCode() {
        int r3 = t();
        if (r3 == 0) goto L5;
        return r3;
    L5:
        int r4 = c0().length;
        int r5 = 0;
        int r6 = 1;
        int r7 = 0;
    L6:
        if (r5 >= r4) goto L11;
        int r8 = b0()[r4 + r5];
        int r9 = b0()[r5];
        byte[] r10 = c0()[r5];
        int r11 = (r9 - r7) + r8;
    L8:
        if (r8 >= r11) goto L10;
        r6 = (r6 * 31) + r10[r8];
        r8 = r8 + 1;
        goto L8
    L10:
        r5 = r5 + 1;
        r7 = r9;
        goto L6
    L11:
        L(r6);
        return r6;
    }

    @Override // okio.ByteString
    public ByteString i(String r7) {
        Intrinsics.h(r7, "algorithm");
        MessageDigest r8 = MessageDigest.getInstance(r7);
        int r3 = c0().length;
        int r4 = 0;
        int r5 = 0;
    L3:
        if (r4 >= r3) goto L5;
        int r6 = b0()[r3 + r4];
        int r9 = b0()[r4];
        r8.update(c0()[r4], r6, r9 - r5);
        r4 = r4 + 1;
        r5 = r9;
        goto L3
    L5:
        byte[] r10 = r8.digest();
        Intrinsics.e(r10);
        return new ByteString(r10);
    }

    @Override // okio.ByteString
    public String toString() {
        return d0().toString();
    }

    @Override // okio.ByteString
    public int u() {
        return b0()[c0().length - 1];
    }

    @Override // okio.ByteString
    public String w() {
        return d0().w();
    }

    @Override // okio.ByteString
    public int z(byte[] r3, int r4) {
        Intrinsics.h(r3, "other");
        return d0().z(r3, r4);
    }
}
