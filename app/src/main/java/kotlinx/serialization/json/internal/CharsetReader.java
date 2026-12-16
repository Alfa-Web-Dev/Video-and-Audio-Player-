package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.CharsetDecoder;
import java.nio.charset.CoderResult;
import java.nio.charset.CodingErrorAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0019\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\f\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J%\u0010\u0012\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u000eJ\r\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0017R\u0014\u0010\u001a\u001a\u00020\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001cR\u0016\u0010 \u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001fR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lkotlinx/serialization/json/internal/CharsetReader;", "", "Ljava/io/InputStream;", "inputStream", "Ljava/nio/charset/Charset;", "charset", "<init>", "(Ljava/io/InputStream;Ljava/nio/charset/Charset;)V", "", "array", "", "offset", "length", "a", "([CII)I", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "()I", "c", "d", "", "e", "()V", "Ljava/io/InputStream;", "Ljava/nio/charset/Charset;", "Ljava/nio/charset/CharsetDecoder;", "Ljava/nio/charset/CharsetDecoder;", "decoder", "Ljava/nio/ByteBuffer;", "Ljava/nio/ByteBuffer;", "byteBuffer", "", "Z", "hasLeftoverPotentiallySurrogateChar", "", "f", "C", "leftoverChar", "kotlinx-serialization-json"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CharsetReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f93271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Charset f93272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final CharsetDecoder f93273c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ByteBuffer f93274d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f93275e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private char f93276f;

    public CharsetReader(InputStream r3, Charset r4) {
        Intrinsics.h(r3, "inputStream");
        Intrinsics.h(r4, "charset");
        this.f93271a = r3;
        this.f93272b = r4;
        CharsetDecoder r5 = r4.newDecoder();
        CodingErrorAction r6 = CodingErrorAction.REPLACE;
        this.f93273c = r5.onMalformedInput(r6).onUnmappableCharacter(r6);
        ByteBuffer r7 = ByteBuffer.wrap(ByteArrayPool8k.f93261c.d());
        this.f93274d = r7;
        r7.flip();
    }

    private final int a(char[] r3, int r4, int r5) {
        CharBuffer r6 = CharBuffer.wrap(r3, r4, r5);
        if (r6.position() == 0) goto L5;
        r6 = r6.slice();
    L5:
        boolean r7 = false;
    L6:
        CoderResult r8 = this.f93273c.decode(this.f93274d, r6, r7);
        if (r8.isUnderflow() == true) goto L8;
        if (r8.isOverflow() == true) goto L22;
        r8.throwException();
        goto L6
    L22:
        r6.position();
    L23:
        if (r7 == false) goto L26;
        this.f93273c.reset();
    L26:
        if (r6.position() != 0) goto L30;
        return -1;
    L30:
        return r6.position();
    L8:
        if (r7 == true) goto L23;
        if (r6.hasRemaining() == false) goto L23;
        if (b() >= 0) goto L6;
        if (r6.position() == 0) goto L16;
    L19:
        this.f93273c.reset();
        r7 = true;
        goto L6
    L16:
        if (this.f93274d.hasRemaining() == true) goto L19;
        r7 = true;
        goto L23
    }

    private final int b() {
        this.f93274d.compact();
        int r3 = this.f93274d.limit();     // Catch: Throwable -> L14
        int r4 = this.f93274d.position();     // Catch: Throwable -> L14
        if (r4 > r3) goto L6;
        int r5 = r3 - r4;     // Catch: Throwable -> L14
    L7:
        int r6 = this.f93271a.read(this.f93274d.array(), this.f93274d.arrayOffset() + r4, r5);     // Catch: Throwable -> L14
        if (r6 >= 0) goto L11;
        this.f93274d.flip();
        return r6;
    L11:
        ByteBuffer r7 = this.f93274d;     // Catch: Throwable -> L14
        Intrinsics.f(r7, "null cannot be cast to non-null type java.nio.Buffer");     // Catch: Throwable -> L14
        r7.position(r4 + r6);     // Catch: Throwable -> L14
        this.f93274d.flip();
        return this.f93274d.remaining();
    L6:
        r5 = 0;
    L14:
        th = move-exception;
        this.f93274d.flip();
        throw th;
    }

    private final int c() {
        if (this.f93275e == false) goto L6;
        this.f93275e = false;
        return this.f93276f;
    L6:
        char[] r3 = new char[2];
        int r4 = d(r3, 0, 2);
        if (r4 != (-1)) goto L9;
        return -1;
    L9:
        if (r4 == 1) goto L16;
        if (r4 != 2) goto L14;
        this.f93276f = r3[1];
        this.f93275e = true;
        return r3[0];
    L14:
        throw new IllegalStateException(("Unreachable state: " + r4).toString());
    L16:
        return r3[0];
    }

    public final int d(char[] r4, int r5, int r6) {
        Intrinsics.h(r4, "array");
        int r3 = 0;
        if (r6 != 0) goto L5;
        return 0;
    L5:
        if (r5 < 0) goto L28;
        if (r5 >= r4.length) goto L28;
        if (r6 < 0) goto L28;
        if ((r5 + r6) > r4.length) goto L28;
        if (this.f93275e == false) goto L17;
        r4[r5] = this.f93276f;
        r5 = r5 + 1;
        r6 = r6 - 1;
        this.f93275e = false;
        if (r6 != 0) goto L16;
        return 1;
    L16:
        r3 = 1;
    L17:
        if (r6 != 1) goto L26;
        int r7 = c();
        if (r7 != (-1)) goto L23;
        if (r3 != 0) goto L22;
        return -1;
    L22:
        return r3;
    L23:
        r4[r5] = (char) r7;
        return r3 + 1;
    L26:
        return a(r4, r5, r6) + r3;
    L28:
        throw new IllegalArgumentException(("Unexpected arguments: " + r5 + ", " + r6 + ", " + r4.length).toString());
    }

    public final void e() {
        ByteArrayPool8k r3 = ByteArrayPool8k.f93261c;
        byte[] r4 = this.f93274d.array();
        Intrinsics.g(r4, "array(...)");
        r3.c(r4);
    }
}
