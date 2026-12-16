package io.ktor.utils.io.core;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.bits.Memory;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.ChunkBufferKt;
import io.ktor.utils.io.core.internal.NumbersKt;
import io.ktor.utils.io.core.internal.UTF8Kt;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.Closeable;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0003\n\u0002\u0010\f\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0019\n\u0002\b)\b&\u0018\u00002\u00060\u0001j\u0002`\u00022\u00060\u0003j\u0002`\u0004B\u0015\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\r\u0010\u000eJ'\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001b\u001a\u00020\n2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001f\u001a\u00020\n2\u0006\u0010\u001d\u001a\u00020\u00062\u0006\u0010\u001e\u001a\u00020\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\"J-\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\u0006\u0010%\u001a\u00020\u00112\u0006\u0010&\u001a\u00020\u0011H$ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b'\u0010(J\u000f\u0010)\u001a\u00020\nH$¢\u0006\u0004\b)\u0010\fJ\r\u0010*\u001a\u00020\n¢\u0006\u0004\b*\u0010\fJ\u0011\u0010+\u001a\u0004\u0018\u00010\u0006H\u0000¢\u0006\u0004\b+\u0010\u000eJ\u0017\u0010-\u001a\u00020\n2\u0006\u0010,\u001a\u00020\u0006H\u0000¢\u0006\u0004\b-\u0010.J\u0017\u0010/\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u0006H\u0000¢\u0006\u0004\b/\u0010.J\u0015\u00100\u001a\u00020\n2\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b0\u0010\u0018J\r\u00101\u001a\u00020\n¢\u0006\u0004\b1\u0010\fJ\u0017\u00103\u001a\u00020\u00002\u0006\u00102\u001a\u00020\u0019H\u0016¢\u0006\u0004\b3\u00104J\u0019\u00106\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b6\u00107J)\u0010:\u001a\u00020\u00002\b\u00102\u001a\u0004\u0018\u0001052\u0006\u00108\u001a\u00020\u00112\u0006\u00109\u001a\u00020\u0011H\u0016¢\u0006\u0004\b:\u0010;J\u0015\u0010>\u001a\u00020\n2\u0006\u0010=\u001a\u00020<¢\u0006\u0004\b>\u0010?J\u0017\u0010A\u001a\u00020\n2\u0006\u0010@\u001a\u00020\u0006H\u0000¢\u0006\u0004\bA\u0010.J\u001d\u0010B\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020<2\u0006\u0010/\u001a\u00020\u0011¢\u0006\u0004\bB\u0010CJ\u001d\u0010E\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020<2\u0006\u0010/\u001a\u00020D¢\u0006\u0004\bE\u0010FJ)\u0010K\u001a\u00060\u0001j\u0002`\u00022\u0006\u0010H\u001a\u00020G2\u0006\u0010I\u001a\u00020\u00112\u0006\u0010J\u001a\u00020\u0011¢\u0006\u0004\bK\u0010LJ\r\u0010M\u001a\u00020\n¢\u0006\u0004\bM\u0010\fJ\u0017\u0010N\u001a\u00020\u00062\u0006\u0010/\u001a\u00020\u0011H\u0001¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\nH\u0001¢\u0006\u0004\bP\u0010\fJ\u000f\u0010Q\u001a\u00020\nH\u0000¢\u0006\u0004\bQ\u0010\fR \u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0004X\u0084\u0004¢\u0006\f\n\u0004\bR\u0010S\u001a\u0004\bT\u0010UR\u0018\u0010X\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010Y\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010WR+\u0010_\u001a\u00020#8\u0000@\u0000X\u0080\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0012\n\u0004\bQ\u0010Z\u001a\u0004\b[\u0010\\\"\u0004\b]\u0010^R\"\u0010e\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\b`\u0010T\u001a\u0004\ba\u0010b\"\u0004\bc\u0010dR\"\u0010i\u001a\u00020\u00118\u0000@\u0000X\u0080\u000e¢\u0006\u0012\n\u0004\bf\u0010T\u001a\u0004\bg\u0010b\"\u0004\bh\u0010dR\u0016\u0010k\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bj\u0010TR\u0016\u0010l\u001a\u00020\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010TR\u0014\u0010n\u001a\u00020\u00118DX\u0084\u0004¢\u0006\u0006\u001a\u0004\bm\u0010bR\u0014\u0010\u000f\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bo\u0010\u000e\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006p"}, d2 = {"Lio/ktor/utils/io/core/Output;", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/utils/io/pool/ObjectPool;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "pool", "<init>", "(Lio/ktor/utils/io/pool/ObjectPool;)V", "", "D", "()V", "r", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "head", "newTail", "", "chainedSizeDelta", "p", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;I)V", "", "v", "h0", "(B)V", "", "c", CampaignEx.JSON_KEY_AD_Q, "(C)V", "tail", "foreignStolen", "C0", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/pool/ObjectPool;)V", "D0", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "Lio/ktor/utils/io/bits/Memory;", "source", "offset", "length", "B", "(Ljava/nio/ByteBuffer;II)V", "y", "flush", "X", "buffer", "t", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "n", "a0", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "value", "j", "(C)Lio/ktor/utils/io/core/Output;", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/lang/CharSequence;)Lio/ktor/utils/io/core/Output;", "startIndex", "endIndex", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/CharSequence;II)Lio/ktor/utils/io/core/Output;", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "s0", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "chunkBuffer", "i0", "w0", "(Lio/ktor/utils/io/core/ByteReadPacket;I)V", "", "B0", "(Lio/ktor/utils/io/core/ByteReadPacket;J)V", "", "csq", "start", "end", CmcdData.OBJECT_TYPE_MANIFEST, "([CII)Ljava/lang/Appendable;", "release", "U", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", CmcdData.STREAMING_FORMAT_HLS, "d", "a", "Lio/ktor/utils/io/pool/ObjectPool;", "I", "()Lio/ktor/utils/io/pool/ObjectPool;", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "_head", "_tail", "Ljava/nio/ByteBuffer;", "K", "()Ljava/nio/ByteBuffer;", "setTailMemory-3GNKZMM$ktor_io", "(Ljava/nio/ByteBuffer;)V", "tailMemory", "e", "M", "()I", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(I)V", "tailPosition", "f", "J", "setTailEndExclusive$ktor_io", "tailEndExclusive", "g", "tailInitialPosition", "chainedSize", "O", "_size", "H", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class Output implements Appendable, Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ObjectPool f84811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ChunkBuffer f84812b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ChunkBuffer f84813c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ByteBuffer f84814d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f84815e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f84816f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f84817g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f84818h;

    public Output(ObjectPool r3) {
        Intrinsics.h(r3, "pool");
        this.f84811a = r3;
        this.f84814d = Memory.f84771b.a();
    }

    private final void C0(ChunkBuffer r8, ChunkBuffer r9, ObjectPool r10) {
        r8.b(this.f84815e);
        int r3 = r8.k() - r8.i();
        int r4 = r9.k() - r9.i();
        int r5 = PacketJVMKt.a();
        if (r4 < r5) goto L5;
    L7:
        r4 = -1;
    L8:
        if (r3 < r5) goto L10;
    L14:
        r3 = -1;
    L15:
        if (r4 != (-1)) goto L19;
        if (r3 != (-1)) goto L19;
        n(r9);
        return;
    L19:
        if (r3 == (-1)) goto L29;
        if (r4 <= r3) goto L29;
        if (r4 == (-1)) goto L27;
        if (r3 < r4) goto L27;
        throw new IllegalStateException("prep = " + r3 + ", app = " + r4);
    L27:
        D0(r9, r8);
        return;
    L29:
        BufferAppendKt.a(r8, r9, (r8.g() - r8.k()) + (r8.f() - r8.g()));
        h();
        ChunkBuffer r11 = r9.B();
        if (r11 == null) goto L32;
        n(r11);
    L32:
        r9.G(r10);
        return;
    L10:
        if (r3 > r9.j()) goto L14;
        if (ChunkBufferKt.a(r9) == false) goto L14;
    L5:
        if (r4 > ((r8.f() - r8.g()) + (r8.g() - r8.k()))) goto L7;
        goto L7
    }

    private final void D() {
        ChunkBuffer r3 = X();
        if (r3 != null) goto L5;
        return;
    L5:
        ChunkBuffer r4 = r3;
    L13:
        B(r4.h(), r4.i(), r4.k() - r4.i());     // Catch: Throwable -> L10
        r4 = r4.D();     // Catch: Throwable -> L10
        if (r4 != null) goto L13;
        BuffersKt.d(r3, this.f84811a);
        return;
    L10:
        th = move-exception;
        BuffersKt.d(r3, this.f84811a);
        throw th;
    }

    private final void D0(ChunkBuffer r3, ChunkBuffer r4) {
        BufferAppendKt.c(r3, r4);
        ChunkBuffer r5 = this.f84812b;
        if (r5 == null) goto L13;
        if (r5 != r4) goto L6;
        this.f84812b = r3;
    L10:
        r4.G(this.f84811a);
        this.f84813c = BuffersKt.c(r3);
        return;
    L6:
        ChunkBuffer r6 = r5.D();
        Intrinsics.e(r6);
        if (r6 == r4) goto L9;
        r5 = r6;
        goto L6
    L9:
        r5.I(r3);
        goto L10
    L13:
        throw new IllegalStateException("head should't be null since it is already handled in the fast-path");
    }

    private final void h0(byte r3) {
        r().v(r3);
        this.f84815e++;
    }

    private final void p(ChunkBuffer r3, ChunkBuffer r4, int r5) {
        ChunkBuffer r6 = this.f84813c;
        if (r6 != null) goto L5;
        this.f84812b = r3;
        this.f84818h = 0;
    L6:
        this.f84813c = r4;
        this.f84818h += r5;
        this.f84814d = r4.h();
        this.f84815e = r4.k();
        this.f84817g = r4.i();
        this.f84816f = r4.g();
        return;
    L5:
        r6.I(r3);
        int r7 = this.f84815e;
        r6.b(r7);
        this.f84818h += r7 - this.f84817g;
        goto L6
    }

    private final void q(char r9) {
        int r3 = 3;
        ChunkBuffer r4 = U(3);
        ByteBuffer r5 = r4.h();     // Catch: Throwable -> L7
        int r6 = r4.k();     // Catch: Throwable -> L7
        if (r9 < 0) goto L10;
        if (r9 >= 128) goto L10;
        r5.put(r6, (byte) r9);     // Catch: Throwable -> L7
        r3 = 1;
    L21:
        r4.a(r3);     // Catch: Throwable -> L7
        h();
        return;
    L10:
        if (128 > r9) goto L14;
        if (r9 >= 2048) goto L14;
        r5.put(r6, (byte) (((r9 >> 6) & 31) | 192));     // Catch: Throwable -> L7
        r5.put(r6 + 1, (byte) ((r9 & '?') | 128));     // Catch: Throwable -> L7
        r3 = 2;
    L14:
        if (2048 > r9) goto L17;
        if (r9 >= 0) goto L17;
        r5.put(r6, (byte) (((r9 >> '\f') & 15) | 224));     // Catch: Throwable -> L7
        r5.put(r6 + 1, (byte) (((r9 >> 6) & 63) | 128));     // Catch: Throwable -> L7
        r5.put(r6 + 2, (byte) ((r9 & '?') | 128));     // Catch: Throwable -> L7
    L17:
        if (0 <= r9) goto L19;
    L24:
        UTF8Kt.k(r9);     // Catch: Throwable -> L7
        throw new KotlinNothingValueException();     // Catch: Throwable -> L7
    L19:
        if (r9 >= 0) goto L24;
        r5.put(r6, (byte) (((r9 >> 18) & 7) | 240));     // Catch: Throwable -> L7
        r5.put(r6 + 1, (byte) (((r9 >> '\f') & 63) | 128));     // Catch: Throwable -> L7
        r5.put(r6 + 2, (byte) (((r9 >> 6) & 63) | 128));     // Catch: Throwable -> L7
        r5.put(r6 + 3, (byte) ((r9 & '?') | 128));     // Catch: Throwable -> L7
        r3 = 4;
    L7:
        th = move-exception;
        h();
        throw th;
    }

    private final ChunkBuffer r() {
        ChunkBuffer r3 = (ChunkBuffer) this.f84811a.H0();
        r3.p(8);
        t(r3);
        return r3;
    }

    protected abstract void B(ByteBuffer r3, int r4, int r5);

    public final void B0(ByteReadPacket r5, long r6) {
        Intrinsics.h(r5, "p");
    L4:
        if (r6 <= 0) goto L38;
        long r3 = r5.U() - r5.X();
        if (r3 > r6) goto L12;
        r6 = r6 - r3;
        ChunkBuffer r4 = r5.d1();
        if (r4 == null) goto L11;
        t(r4);
        goto L4
    L11:
        throw new EOFException("Unexpected end of packet");
    L12:
        ChunkBuffer r7 = r5.D0(1);
        if (r7 == null) goto L36;
        int r8 = r7.i();
        OutputKt.a(this, r7, (int) r6);     // Catch: Throwable -> L26
        int r9 = r7.i();
        if (r9 < r8) goto L25;
        if (r9 != r7.k()) goto L22;
        r5.t(r7);
        return;
    L22:
        r5.a1(r9);
        return;
    L25:
        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
    L26:
        th = move-exception;
        int r10 = r7.i();
        if (r10 < r8) goto L35;
        if (r10 != r7.k()) goto L32;
        r5.t(r7);
    L33:
        throw th;
    L32:
        r5.a1(r10);
        goto L33
    L35:
        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
    L36:
        StringsKt.a(1);
        throw new KotlinNothingValueException();
    }

    public final ChunkBuffer H() {
        ChunkBuffer r3 = this.f84812b;
        if (r3 == null) goto L5;
        return r3;
    L5:
        return ChunkBuffer.f84826j.a();
    }

    protected final ObjectPool I() {
        return this.f84811a;
    }

    public final int J() {
        return this.f84816f;
    }

    public final ByteBuffer K() {
        return this.f84814d;
    }

    public final int M() {
        return this.f84815e;
    }

    protected final int O() {
        return this.f84818h + (this.f84815e - this.f84817g);
    }

    public final ChunkBuffer U(int r3) {
        if ((J() - M()) < r3) goto L9;
        ChunkBuffer r4 = this.f84813c;
        if (r4 == null) goto L9;
        r4.b(this.f84815e);
        return r4;
    L9:
        return r();
    }

    public final void V(int r3) {
        this.f84815e = r3;
    }

    public final ChunkBuffer X() {
        ChunkBuffer r3 = this.f84812b;
        if (r3 != null) goto L5;
        return null;
    L5:
        ChunkBuffer r4 = this.f84813c;
        if (r4 == null) goto L8;
        r4.b(this.f84815e);
    L8:
        this.f84812b = null;
        this.f84813c = null;
        this.f84815e = 0;
        this.f84816f = 0;
        this.f84817g = 0;
        this.f84818h = 0;
        this.f84814d = Memory.f84771b.a();
        return r3;
    }

    public final void a0(byte r3) {
        int r4 = this.f84815e;
        if (r4 >= this.f84816f) goto L6;
        this.f84815e = r4 + 1;
        this.f84814d.put(r4, r3);
        return;
    L6:
        h0(r3);
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(char r3) {
        return j(r3);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        flush();     // Catch: Throwable -> L5
        y();
        return;
    L5:
        th = move-exception;
        y();
        throw th;
    }

    public final void d() {
        ChunkBuffer r3 = H();
        if (r3 != ChunkBuffer.f84826j.a()) goto L5;
        return;
    L5:
        if (r3.D() != null) goto L9;
        r3.t();
        r3.p(8);
        int r4 = r3.k();
        this.f84815e = r4;
        this.f84817g = r4;
        this.f84816f = r3.g();
        return;
    L9:
        throw new IllegalStateException("Check failed.");
    }

    public final void flush() {
        D();
    }

    public final void h() {
        ChunkBuffer r3 = this.f84813c;
        if (r3 == null) goto L6;
        this.f84815e = r3.k();
        return;
    }

    public final void i0(ChunkBuffer r3) {
        Intrinsics.h(r3, "chunkBuffer");
        ChunkBuffer r4 = this.f84813c;
        if (r4 != null) goto L6;
        n(r3);
        return;
    L6:
        C0(r4, r3, this.f84811a);
    }

    public Output j(char r7) {
        int r3 = this.f84815e;
        int r4 = 3;
        if ((this.f84816f - r3) < 3) goto L24;
        ByteBuffer r5 = this.f84814d;
        if (r7 < 0) goto L9;
        if (r7 >= 128) goto L9;
        r5.put(r3, (byte) r7);
        r4 = 1;
    L20:
        this.f84815e = r3 + r4;
        return this;
    L9:
        if (128 > r7) goto L13;
        if (r7 >= 2048) goto L13;
        r5.put(r3, (byte) (((r7 >> 6) & 31) | 192));
        r5.put(r3 + 1, (byte) ((r7 & '?') | 128));
        r4 = 2;
    L13:
        if (2048 > r7) goto L16;
        if (r7 >= 0) goto L16;
        r5.put(r3, (byte) (((r7 >> '\f') & 15) | 224));
        r5.put(r3 + 1, (byte) (((r7 >> 6) & 63) | 128));
        r5.put(r3 + 2, (byte) ((r7 & '?') | 128));
    L16:
        if (0 <= r7) goto L18;
    L22:
        UTF8Kt.k(r7);
        throw new KotlinNothingValueException();
    L18:
        if (r7 >= 0) goto L22;
        r5.put(r3, (byte) (((r7 >> 18) & 7) | 240));
        r5.put(r3 + 1, (byte) (((r7 >> '\f') & 63) | 128));
        r5.put(r3 + 2, (byte) (((r7 >> 6) & 63) | 128));
        r5.put(r3 + 3, (byte) ((r7 & '?') | 128));
        r4 = 4;
        goto L20
    L24:
        q(r7);
        return this;
    }

    public Output k(CharSequence r3) {
        if (r3 != null) goto L6;
        l("null", 0, 4);
        return this;
    L6:
        l(r3, 0, r3.length());
        return this;
    }

    public Output l(CharSequence r3, int r4, int r5) {
        if (r3 == null) goto L4;
        StringsKt.k(this, r3, r4, r5, Charsets.f90872b);
        return this;
    L4:
        return l("null", r4, r5);
    }

    public final Appendable m(char[] r3, int r4, int r5) {
        Intrinsics.h(r3, "csq");
        StringsKt.l(this, r3, r4, r5, Charsets.f90872b);
        return this;
    }

    public final void n(ChunkBuffer r6) {
        Intrinsics.h(r6, "head");
        ChunkBuffer r3 = BuffersKt.c(r6);
        long r4 = BuffersKt.e(r6) - ((long) (r3.k() - r3.i()));
        if (r4 >= 2147483647L) goto L6;
        p(r6, r3, (int) r4);
        return;
    L6:
        NumbersKt.a(r4, "total size increase");
        throw new KotlinNothingValueException();
    }

    public final void release() {
        close();
    }

    public final void s0(ByteReadPacket r3) {
        Intrinsics.h(r3, "packet");
        ChunkBuffer r4 = r3.e1();
        if (r4 != null) goto L6;
        r3.release();
        return;
    L6:
        ChunkBuffer r5 = this.f84813c;
        if (r5 != null) goto L10;
        n(r4);
        return;
    L10:
        C0(r5, r4, r3.a0());
    }

    public final void t(ChunkBuffer r3) {
        Intrinsics.h(r3, "buffer");
        if (r3.D() != null) goto L7;
        p(r3, r3, 0);
        return;
    L7:
        throw new IllegalStateException("It should be a single buffer chunk.");
    }

    public final void w0(ByteReadPacket r5, int r6) {
        Intrinsics.h(r5, "p");
    L3:
        if (r6 <= 0) goto L37;
        int r3 = r5.U() - r5.X();
        if (r3 > r6) goto L11;
        r6 = r6 - r3;
        ChunkBuffer r4 = r5.d1();
        if (r4 == null) goto L10;
        t(r4);
        goto L3
    L10:
        throw new EOFException("Unexpected end of packet");
    L11:
        ChunkBuffer r7 = r5.D0(1);
        if (r7 == null) goto L35;
        int r8 = r7.i();
        OutputKt.a(this, r7, r6);     // Catch: Throwable -> L25
        int r9 = r7.i();
        if (r9 < r8) goto L24;
        if (r9 != r7.k()) goto L21;
        r5.t(r7);
        return;
    L21:
        r5.a1(r9);
        return;
    L24:
        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
    L25:
        th = move-exception;
        int r10 = r7.i();
        if (r10 < r8) goto L34;
        if (r10 != r7.k()) goto L31;
        r5.t(r7);
    L32:
        throw th;
    L31:
        r5.a1(r10);
        goto L32
    L34:
        throw new IllegalStateException("Buffer's position shouldn't be rewinded");
    L35:
        StringsKt.a(1);
        throw new KotlinNothingValueException();
    }

    protected abstract void y();

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r3) {
        return k(r3);
    }

    @Override // java.lang.Appendable
    public /* bridge */ /* synthetic */ Appendable append(CharSequence r3, int r4, int r5) {
        return l(r3, r4, r5);
    }
}
