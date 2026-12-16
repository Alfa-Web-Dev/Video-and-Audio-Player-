package io.ktor.utils.io.core;

import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.inmobi.media.core.config.models.AdConfig;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.ktor.utils.io.core.internal.ChunkBuffer;
import io.ktor.utils.io.core.internal.MalformedUTF8InputException;
import io.ktor.utils.io.core.internal.UTF8Kt;
import io.ktor.utils.io.core.internal.UnsafeKt;
import io.ktor.utils.io.pool.ObjectPool;
import java.io.Closeable;
import java.io.EOFException;
import java.nio.ByteBuffer;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0005\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0001\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u0019\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b6\b&\u0018\u0000 @2\u00060\u0001j\u0002`\u0002:\u0002\u008e\u0001B+\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\f\u0010\rJ+\u0010\u0014\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001c\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001c\u0010\u001aJ+\u0010\u001d\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001d\u0010\u0015J \u0010 \u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u0082\u0010¢\u0006\u0004\b \u0010!J\u001f\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u00112\u0006\u0010\u001f\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0003H\u0002¢\u0006\u0004\b%\u0010&J'\u0010)\u001a\u00020$2\u0006\u0010#\u001a\u00020\u00032\u0006\u0010'\u001a\u00020\u00112\u0006\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010*J\"\u0010,\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020\u00032\u0006\u0010+\u001a\u00020\u0003H\u0082\u0010¢\u0006\u0004\b,\u0010-J\u0011\u0010.\u001a\u0004\u0018\u00010\u0003H\u0002¢\u0006\u0004\b.\u0010/J\u0017\u00101\u001a\u00020$2\u0006\u00100\u001a\u00020\u0003H\u0002¢\u0006\u0004\b1\u0010&J\"\u00103\u001a\u0004\u0018\u00010\u00032\u0006\u00102\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u0003H\u0082\u0010¢\u0006\u0004\b3\u00104J\u0017\u00105\u001a\u00020\u00162\u0006\u00102\u001a\u00020\u0011H\u0002¢\u0006\u0004\b5\u0010\u0018J\u0017\u00106\u001a\u00020$2\u0006\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b6\u0010&J-\u0010;\u001a\u00020\u00112\u0006\u00108\u001a\u0002072\u0006\u00109\u001a\u00020\u00112\u0006\u0010:\u001a\u00020\u0011H$ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020$H$¢\u0006\u0004\b=\u0010>J\r\u0010@\u001a\u00020?¢\u0006\u0004\b@\u0010AJ\u0015\u0010B\u001a\u00020?2\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\bB\u0010CJ\r\u0010D\u001a\u00020$¢\u0006\u0004\bD\u0010>J\u000f\u0010E\u001a\u00020$H\u0016¢\u0006\u0004\bE\u0010>J\u0011\u0010F\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\bF\u0010/J\u0011\u0010G\u001a\u0004\u0018\u00010\u0003H\u0000¢\u0006\u0004\bG\u0010/J\u0017\u0010I\u001a\u00020$2\u0006\u0010H\u001a\u00020\u0003H\u0000¢\u0006\u0004\bI\u0010&J\u0017\u0010J\u001a\u00020?2\u0006\u0010H\u001a\u00020\u0003H\u0000¢\u0006\u0004\bJ\u0010KJ\r\u0010L\u001a\u00020\u000b¢\u0006\u0004\bL\u0010\rJ\u0015\u0010M\u001a\u00020\u00112\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\bM\u0010NJ\u0015\u0010O\u001a\u00020$2\u0006\u0010\u001e\u001a\u00020\u0011¢\u0006\u0004\bO\u0010PJ\u0015\u0010Q\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u0005¢\u0006\u0004\bQ\u0010RJ'\u0010V\u001a\u00020\u00112\u0006\u00108\u001a\u00020S2\u0006\u0010T\u001a\u00020\u00112\u0006\u0010U\u001a\u00020\u0011H\u0000¢\u0006\u0004\bV\u0010WJ-\u0010X\u001a\u00020\u00112\n\u0010\u0010\u001a\u00060\u000ej\u0002`\u000f2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\bX\u0010\u0015J!\u0010Z\u001a\u00020Y2\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0013\u001a\u00020\u0011¢\u0006\u0004\bZ\u0010[J\u0019\u0010\\\u001a\u0004\u0018\u00010\u00032\u0006\u00102\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\\\u0010]J\u0019\u0010^\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020\u0003H\u0000¢\u0006\u0004\b^\u0010_J\u0019\u0010`\u001a\u0004\u0018\u00010\u00032\u0006\u0010#\u001a\u00020\u0003H\u0001¢\u0006\u0004\b`\u0010_J\u0017\u0010a\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0003H\u0000¢\u0006\u0004\ba\u0010&J\u0011\u0010b\u001a\u0004\u0018\u00010\u0003H\u0014¢\u0006\u0004\bb\u0010/J\u000f\u0010c\u001a\u00020$H\u0004¢\u0006\u0004\bc\u0010>J\u0019\u0010d\u001a\u0004\u0018\u00010\u00032\u0006\u00102\u001a\u00020\u0011H\u0001¢\u0006\u0004\bd\u0010]J\u0017\u0010e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0003H\u0000¢\u0006\u0004\be\u0010_R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b6\u0010f\u001a\u0004\bg\u0010hR$\u0010l\u001a\u00020\u00032\u0006\u0010i\u001a\u00020\u00038\u0002@BX\u0082\u000e¢\u0006\f\n\u0004\bI\u0010j\"\u0004\bk\u0010&R1\u0010s\u001a\u0002078\u0000@\u0000X\u0081\u000eø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0018\n\u0004\b1\u0010m\u0012\u0004\br\u0010>\u001a\u0004\bn\u0010o\"\u0004\bp\u0010qR(\u0010x\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\b\u0017\u0010a\u0012\u0004\bw\u0010>\u001a\u0004\bt\u0010u\"\u0004\bv\u0010PR(\u0010}\u001a\u00020\u00118\u0000@\u0000X\u0081\u000e¢\u0006\u0018\n\u0004\by\u0010a\u0012\u0004\b|\u0010>\u001a\u0004\bz\u0010u\"\u0004\b{\u0010PR6\u0010\u0085\u0001\u001a\u00020\u00052\u0006\u0010~\u001a\u00020\u00058\u0000@@X\u0081\u000e¢\u0006\u001d\n\u0004\b\u007f\u0010%\u0012\u0005\b\u0084\u0001\u0010>\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001\"\u0006\b\u0082\u0001\u0010\u0083\u0001R\u0019\u0010\u0088\u0001\u001a\u00020?8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0086\u0001\u0010\u0087\u0001R\u0013\u0010\u008a\u0001\u001a\u00020?8F¢\u0006\u0007\u001a\u0005\b\u0089\u0001\u0010AR\u001c\u0010\u0004\u001a\u00020\u00038@X\u0081\u0004¢\u0006\u000e\u0012\u0005\b\u008c\u0001\u0010>\u001a\u0005\b\u008b\u0001\u0010/R\u0013\u0010\u0006\u001a\u00020\u00058F¢\u0006\b\u001a\u0006\b\u008d\u0001\u0010\u0081\u0001\u0082\u0002\u000f\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u008f\u0001"}, d2 = {"Lio/ktor/utils/io/core/Input;", "Ljava/io/Closeable;", "Lio/ktor/utils/io/core/Closeable;", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "head", "", "remaining", "Lio/ktor/utils/io/pool/ObjectPool;", "pool", "<init>", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;JLio/ktor/utils/io/pool/ObjectPool;)V", "", "O0", "()B", "Ljava/lang/Appendable;", "Lkotlin/text/Appendable;", "out", "", "min", "max", "K0", "(Ljava/lang/Appendable;II)I", "", "d", "(I)Ljava/lang/Void;", "w0", "(II)Ljava/lang/Void;", "copied", "C0", "Y0", "n", "skipped", "p", "(JJ)J", "(II)I", "current", "", "J", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)V", "size", "overrun", "K", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;II)V", "empty", "y", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "r", "()Lio/ktor/utils/io/core/internal/ChunkBuffer;", "chunk", "c", "minSize", "F0", "(ILio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "B0", "a", "Lio/ktor/utils/io/bits/Memory;", "destination", "offset", "length", "H", "(Ljava/nio/ByteBuffer;II)I", CampaignEx.JSON_KEY_AD_K, "()V", "", CmcdData.STREAMING_FORMAT_HLS, "()Z", "i0", "(I)Z", "release", CampaignEx.JSON_NATIVE_VIDEO_CLOSE, "e1", "d1", "chain", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "f1", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Z", "readByte", CmcdData.STREAM_TYPE_LIVE, "(I)I", CampaignEx.JSON_KEY_AD_Q, "(I)V", CmcdData.OBJECT_TYPE_MANIFEST, "(J)J", "", "off", "len", "M0", "([CII)I", "P0", "", "R0", "(II)Ljava/lang/String;", "E0", "(I)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "B", "(Lio/ktor/utils/io/core/internal/ChunkBuffer;)Lio/ktor/utils/io/core/internal/ChunkBuffer;", "t", "I", "D", "s0", "D0", "Z0", "Lio/ktor/utils/io/pool/ObjectPool;", "a0", "()Lio/ktor/utils/io/pool/ObjectPool;", "newHead", "Lio/ktor/utils/io/core/internal/ChunkBuffer;", "c1", "_head", "Ljava/nio/ByteBuffer;", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "()Ljava/nio/ByteBuffer;", "setHeadMemory-3GNKZMM", "(Ljava/nio/ByteBuffer;)V", "getHeadMemory-SK3TCg8$annotations", "headMemory", "X", "()I", "a1", "getHeadPosition$annotations", "headPosition", "e", "U", "setHeadEndExclusive", "getHeadEndExclusive$annotations", "headEndExclusive", "newValue", "f", "getTailRemaining", "()J", "b1", "(J)V", "getTailRemaining$annotations", "tailRemaining", "g", "Z", "noMoreChunksAvailable", "M", "endOfInput", "O", "getHead$annotations", "h0", "Companion", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class Input implements Closeable {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Companion f84800h = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ObjectPool f84801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ChunkBuffer f84802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ByteBuffer f84803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f84804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f84805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f84806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f84807g;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002¨\u0006\u0003"}, d2 = {"Lio/ktor/utils/io/core/Input$Companion;", "", "()V", "ktor-io"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        private Companion() {
        }
    }

    static {
        f84800h = new Companion(null);
    }

    public Input(ChunkBuffer r3, long r4, ObjectPool r6) {
        Intrinsics.h(r3, "head");
        Intrinsics.h(r6, "pool");
        this.f84801a = r6;
        this.f84802b = r3;
        this.f84803c = r3.h();
        this.f84804d = r3.i();
        int r5 = r3.k();
        this.f84805e = r5;
        this.f84806f = r4 - ((long) (r5 - this.f84804d));
    }

    private final Void B0(int r4) {
        throw new IllegalStateException("minSize of " + r4 + " is too big (should be less than 8)");
    }

    private final Void C0(int r4, int r5) {
        throw new MalformedUTF8InputException("Premature end of stream: expected at least " + r4 + " chars but had only " + r5);
    }

    private final ChunkBuffer F0(int r8, ChunkBuffer r9) {
    L2:
        int r3 = U() - X();
        if (r3 >= r8) goto L4;
        ChunkBuffer r4 = r9.D();
        if (r4 != null) goto L10;
        r4 = r();
        if (r4 != null) goto L10;
        return null;
    L10:
        if (r3 == 0) goto L12;
        int r5 = BufferAppendKt.a(r9, r4, r8 - r3);
        this.f84805e = r9.k();
        b1(this.f84806f - ((long) r5));
        if (r4.k() <= r4.i()) goto L18;
        r4.q(r5);
    L20:
        if ((r9.k() - r9.i()) >= r8) goto L21;
        if (r8 <= 8) goto L2;
        B0(r8);
        throw new KotlinNothingValueException();
    L21:
        return r9;
    L18:
        r9.I(null);
        r9.I(r4.B());
        r4.G(this.f84801a);
        goto L20
    L12:
        if (r9 == ChunkBuffer.f84826j.a()) goto L14;
        Z0(r9);
    L14:
        r9 = r4;
        goto L2
    L4:
        return r9;
    }

    private final void J(ChunkBuffer r4) {
        if (this.f84807g == true) goto L5;
    L8:
        int r3 = r4.k() - r4.i();
        int r5 = Math.min(r3, 8 - (r4.f() - r4.g()));
        if (r3 <= r5) goto L11;
        K(r4, r3, r5);
    L12:
        r4.G(this.f84801a);
        return;
    L11:
        ChunkBuffer r6 = (ChunkBuffer) this.f84801a.H0();
        r6.p(8);
        r6.I(r4.B());
        BufferAppendKt.a(r6, r4, r3);
        c1(r6);
        goto L12
    L5:
        if (r4.D() != null) goto L8;
        this.f84804d = r4.i();
        this.f84805e = r4.k();
        b1(0);
    }

    private final void K(ChunkBuffer r4, int r5, int r6) {
        ChunkBuffer r3 = (ChunkBuffer) this.f84801a.H0();
        ChunkBuffer r7 = (ChunkBuffer) this.f84801a.H0();
        r3.p(8);
        r7.p(8);
        r3.I(r7);
        r7.I(r4.B());
        BufferAppendKt.a(r3, r4, r5 - r6);
        BufferAppendKt.a(r7, r4, r6);
        c1(r3);
        b1(BuffersKt.e(r7));
    }

    private final int K0(Appendable r13, int r14, int r15) {
        boolean r3 = false;
        if (r15 != 0) goto L7;
        if (r14 != 0) goto L7;
        return 0;
    L7:
        if (M() == false) goto L12;
        if (r14 != 0) goto L10;
        return 0;
    L10:
        d(r14);
        throw new KotlinNothingValueException();
    L12:
        if (r15 < r14) goto L54;
        ChunkBuffer r4 = UnsafeKt.b(this, 1);
        if (r4 != null) goto L16;
        int r5 = 0;
    L43:
        if (r3 == true) goto L45;
        if (r5 < r14) goto L48;
        return r5;
    L48:
        C0(r14, r5);
        throw new KotlinNothingValueException();
    L45:
        return r5 + Y0(r13, r14 - r5, r15 - r5);
    L16:
        r5 = 0;
        boolean r6 = false;
    L56:
        ByteBuffer r7 = r4.h();     // Catch: Throwable -> L28
        int r8 = r4.i();     // Catch: Throwable -> L28
        int r9 = r4.k();     // Catch: Throwable -> L28
        int r10 = r8;
    L18:
        if (r10 >= r9) goto L31;
        byte r11 = r7.get(r10);     // Catch: Throwable -> L28
        int r12 = r11 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;     // Catch: Throwable -> L28
        if ((r11 & 128) == 128) goto L30;
        char r16 = (char) r12;     // Catch: Throwable -> L28
        if (r5 != r15) goto L24;
        boolean r17 = false;
    L25:
        if (r17 == false) goto L30;
        r10 = r10 + 1;     // Catch: Throwable -> L28
        goto L18
    L24:
        r13.append(r16);     // Catch: Throwable -> L28
        r5 = r5 + 1;     // Catch: Throwable -> L28
        r17 = true;
    L30:
        r4.c(r10 - r8);     // Catch: Throwable -> L28
        boolean r18 = false;
    L33:
        if (r18 == false) goto L35;
        boolean r19 = true;
    L38:
        if (r19 == false) goto L39;
        r4 = UnsafeKt.c(this, r4);     // Catch: Throwable -> L50
        if (r4 != null) goto L56;
    L42:
        r3 = r6;
    L50:
        th = th;
    L51:
        if (r3 == false) goto L53;
        UnsafeKt.a(this, r4);
    L53:
        throw th;
    L39:
        UnsafeKt.a(this, r4);
        goto L42
    L35:
        if (r5 != r15) goto L37;
        r19 = false;
        goto L38
    L37:
        r19 = false;
        r6 = true;
        goto L38
    L31:
        r4.c(r9 - r8);     // Catch: Throwable -> L28
        r18 = true;
    L28:
        th = th;
        r3 = true;
        goto L51
    L54:
        w0(r14, r15);
        throw new KotlinNothingValueException();
    }

    private final byte O0() {
        int r3 = this.f84804d;
        if (r3 >= this.f84805e) goto L6;
        byte r4 = this.f84803c.get(r3);
        this.f84804d = r3;
        ChunkBuffer r5 = this.f84802b;
        r5.d(r3);
        t(r5);
        return r4;
    L6:
        ChunkBuffer r6 = D0(1);
        if (r6 == null) goto L10;
        byte r7 = r6.l();
        UnsafeKt.a(this, r6);
        return r7;
    L10:
        StringsKt.a(1);
        throw new KotlinNothingValueException();
    }

    public static /* synthetic */ String U0(Input r3, int r4, int r5, int r6, Object r7) {
        if (r7 != null) goto L12;
        if ((r6 & 1) == 0) goto L7;
        r4 = 0;
    L7:
        if ((r6 & 2) == 0) goto L10;
        r5 = Integer.MAX_VALUE;
    L10:
        return r3.R0(r4, r5);
    L12:
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readText");
    }

    private final int Y0(Appendable r19, int r20, int r21) {
        int r4 = 1;
        ChunkBuffer r5 = UnsafeKt.b(this, 1);
        if (r5 != null) goto L5;
        int r6 = 0;
    L96:
        if (r6 < r20) goto L98;
        return r6;
    L98:
        C0(r20, r6);
        throw new KotlinNothingValueException();
    L5:
        int r7 = 1;
        int r8 = 0;
    L105:
        int r9 = r5.k() - r5.i();
        if (r9 >= r7) goto L107;
        int r16 = r4;
    L79:
        if (r9 == 0) goto L112;
        if (r9 >= r7) goto L85;
    L88:
        UnsafeKt.a(this, r5);     // Catch: Throwable -> L81
        ChunkBuffer r10 = UnsafeKt.b(this, r7);     // Catch: Throwable -> L81
    L89:
        if (r10 == null) goto L90;
        r5 = r10;
        r4 = r16;
        if (r7 > 0) goto L105;
    L93:
        if (r4 == 0) goto L95;
        UnsafeKt.a(this, r5);
    L95:
        r6 = r8;
        goto L96
    L90:
        r4 = 0;
        goto L93
    L85:
        if ((r5.f() - r5.g()) < 8) goto L88;
        r10 = r5;
        goto L89
    L112:
        r10 = UnsafeKt.c(this, r5);     // Catch: Throwable -> L81
    L81:
        th = th;
        r4 = 0;
    L102:
        if (r4 == 0) goto L104;
        UnsafeKt.a(this, r5);
    L104:
        throw th;
    L107:
        ByteBuffer r11 = r5.h();     // Catch: Throwable -> L64
        int r12 = r5.i();     // Catch: Throwable -> L64
        int r13 = r5.k();     // Catch: Throwable -> L64
        int r14 = r12;
        int r15 = 0;
        int r17 = 0;
        int r18 = 0;
    L10:
        if (r14 >= r13) goto L66;
        byte r110 = r11.get(r14);     // Catch: Throwable -> L64
        r16 = r4;
        int r22 = r110 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
        int r111 = -1;
        if ((r110 & 128) != 0) goto L25;
        if (r15 != 0) goto L23;
        char r23 = (char) r22;
        if (r8 != r21) goto L18;
        int r24 = 0;
    L19:
        if (r24 != 0) goto L63;
        r5.c(r14 - r12);     // Catch: Throwable -> L21
    L68:
        if (r111 != 0) goto L70;
        r7 = r16;
    L110:
        r9 = r5.k() - r5.i();     // Catch: Throwable -> L74
    L74:
        th = th;
        r4 = r16;
        goto L102
    L70:
        if (r111 <= 0) goto L72;
        r7 = r111;
        goto L110
    L72:
        r7 = 0;
    L21:
        th = th;
    L76:
        r5.k();     // Catch: Throwable -> L74
        r5.i();     // Catch: Throwable -> L74
        throw th;     // Catch: Throwable -> L74
    L63:
        r14 = r14 + 1;     // Catch: Throwable -> L21
        r4 = r16;
        goto L10
    L18:
        r19.append(r23);     // Catch: Throwable -> L21
        r8 = r8 + 1;     // Catch: Throwable -> L21
        r24 = r16;
        goto L19
    L23:
        UTF8Kt.j(r15);     // Catch: Throwable -> L21
        throw new KotlinNothingValueException();     // Catch: Throwable -> L21
    L25:
        if (r15 != 0) goto L36;
        int r25 = 128;
        r17 = r22;
        int r26 = r16;
    L28:
        if (r26 >= 7) goto L32;
        if ((r17 & r25) == 0) goto L32;
        r17 = r17 & (~r25);     // Catch: Throwable -> L21
        r25 = r25 >> 1;     // Catch: Throwable -> L21
        r15 = r15 + 1;     // Catch: Throwable -> L21
        r26 = r26 + 1;     // Catch: Throwable -> L21
    L32:
        int r27 = r15 - 1;     // Catch: Throwable -> L21
        if (r15 > (r13 - r14)) goto L34;
        r18 = r15;
        r15 = r27;
        goto L63
    L34:
        r5.c(r14 - r12);     // Catch: Throwable -> L21
        r111 = r15;
        goto L68
    L36:
        r17 = (r17 << 6) | (r110 & 127);     // Catch: Throwable -> L21
        r15 = r15 - 1;     // Catch: Throwable -> L21
        if (r15 != 0) goto L63;
        if (UTF8Kt.g(r17) == false) goto L47;
        char r28 = (char) r17;     // Catch: Throwable -> L21
        if (r8 != r21) goto L43;
        int r29 = 0;
    L44:
        if (r29 == 0) goto L45;
    L59:
        r17 = 0;
        goto L63
    L45:
        r5.c(((r14 - r12) - r18) + 1);     // Catch: Throwable -> L21
        goto L68
    L43:
        r19.append(r28);     // Catch: Throwable -> L21
        r8 = r8 + 1;     // Catch: Throwable -> L21
        r29 = r16;
        goto L44
    L47:
        if (UTF8Kt.h(r17) == false) goto L61;
        char r30 = (char) UTF8Kt.f(r17);     // Catch: Throwable -> L21
        if (r8 != r21) goto L51;
        int r31 = 0;
    L52:
        if (r31 == 0) goto L60;
        char r32 = (char) UTF8Kt.i(r17);     // Catch: Throwable -> L21
        if (r8 != r21) goto L56;
        int r33 = 0;
    L57:
        if (r33 != 0) goto L59;
    L56:
        r19.append(r32);     // Catch: Throwable -> L21
        r8 = r8 + 1;     // Catch: Throwable -> L21
        r33 = r16;
    L60:
        r5.c(((r14 - r12) - r18) + 1);     // Catch: Throwable -> L21
        goto L68
    L51:
        r19.append(r30);     // Catch: Throwable -> L21
        r8 = r8 + 1;     // Catch: Throwable -> L21
        r31 = r16;
        goto L52
    L61:
        UTF8Kt.k(r17);     // Catch: Throwable -> L21
        throw new KotlinNothingValueException();     // Catch: Throwable -> L21
    L66:
        r16 = r4;
        r5.c(r13 - r12);     // Catch: Throwable -> L21
        r111 = 0;
    L64:
        th = th;
        r16 = r4;
    L100:
        th = th;
        goto L102
    }

    private final void a(ChunkBuffer r3) {
        if ((r3.k() - r3.i()) != 0) goto L6;
        Z0(r3);
        return;
    }

    private final void c(ChunkBuffer r5) {
        ChunkBuffer r3 = BuffersKt.c(this.f84802b);
        if (r3 != ChunkBuffer.f84826j.a()) goto L13;
        c1(r5);
        long r4 = 0;
        if (this.f84806f != 0) goto L12;
        ChunkBuffer r6 = r5.D();
        if (r6 == null) goto L9;
        r4 = BuffersKt.e(r6);
    L9:
        b1(r4);
        return;
    L12:
        throw new IllegalStateException("It should be no tail remaining bytes if current tail is EmptyBuffer");
    L13:
        r3.I(r5);
        b1(this.f84806f + BuffersKt.e(r5));
    }

    private final void c1(ChunkBuffer r3) {
        this.f84802b = r3;
        this.f84803c = r3.h();
        this.f84804d = r3.i();
        this.f84805e = r3.k();
    }

    private final Void d(int r4) {
        throw new EOFException("at least " + r4 + " characters required but no bytes available");
    }

    private final int n(int r4, int r5) {
    L2:
        if (r4 == 0) goto L6;
        ChunkBuffer r3 = D0(1);
        if (r3 == null) goto L6;
        int r6 = Math.min(r3.k() - r3.i(), r4);
        r3.c(r6);
        this.f84804d += r6;
        a(r3);
        r4 = r4 - r6;
        r5 = r5 + r6;
    L6:
        return r5;
    }

    private final long p(long r4, long r6) {
    L3:
        if (r4 == 0) goto L7;
        ChunkBuffer r3 = D0(1);
        if (r3 == null) goto L7;
        int r5 = (int) Math.min(r3.k() - r3.i(), r4);
        r3.c(r5);
        this.f84804d += r5;
        a(r3);
        long r7 = r5;
        r4 = r4 - r7;
        r6 = r6 + r7;
    L7:
        return r6;
    }

    private final ChunkBuffer r() {
        if (this.f84807g == false) goto L5;
        return null;
    L5:
        ChunkBuffer r3 = D();
        if (r3 != null) goto L9;
        this.f84807g = true;
        return null;
    L9:
        c(r3);
        return r3;
    }

    private final Void w0(int r4, int r5) {
        throw new IllegalArgumentException("min should be less or equal to max but min = " + r4 + ", max = " + r5);
    }

    private final ChunkBuffer y(ChunkBuffer r4, ChunkBuffer r5) {
    L2:
        if (r4 == r5) goto L4;
        ChunkBuffer r3 = r4.B();
        r4.G(this.f84801a);
        if (r3 == null) goto L7;
        if (r3.k() > r3.i()) goto L10;
        r4 = r3;
        goto L2
    L10:
        c1(r3);
        b1(this.f84806f - ((long) (r3.k() - r3.i())));
        return r3;
    L7:
        c1(r5);
        b1(0);
        r4 = r5;
        goto L2
    L4:
        return r();
    }

    public final ChunkBuffer B(ChunkBuffer r3) {
        Intrinsics.h(r3, "current");
        return t(r3);
    }

    protected ChunkBuffer D() {
        ChunkBuffer r3 = (ChunkBuffer) this.f84801a.H0();
        r3.p(8);     // Catch: Throwable -> L10
        int r4 = H(r3.h(), r3.k(), r3.g() - r3.k());     // Catch: Throwable -> L10
        if (r4 != 0) goto L12;
        this.f84807g = true;     // Catch: Throwable -> L10
        if (r3.k() > r3.i()) goto L12;
        r3.G(this.f84801a);     // Catch: Throwable -> L10
        return null;
    L12:
        r3.a(r4);     // Catch: Throwable -> L10
        return r3;
    L10:
        th = move-exception;
        r3.G(this.f84801a);
        throw th;
    }

    public final ChunkBuffer D0(int r4) {
        ChunkBuffer r3 = O();
        if ((this.f84805e - this.f84804d) < r4) goto L6;
        return r3;
    L6:
        return F0(r4, r3);
    }

    public final ChunkBuffer E0(int r3) {
        return F0(r3, O());
    }

    protected abstract int H(ByteBuffer r3, int r4, int r5);

    public final void I(ChunkBuffer r6) {
        Intrinsics.h(r6, "current");
        ChunkBuffer r3 = r6.D();
        if (r3 != null) goto L6;
        J(r6);
        return;
    L6:
        int r4 = r6.k() - r6.i();
        int r5 = Math.min(r4, 8 - (r6.f() - r6.g()));
        if (r3.j() >= r5) goto L10;
        J(r6);
        return;
    L10:
        BufferKt.f(r3, r5);
        if (r4 <= r5) goto L14;
        r6.m();
        this.f84805e = r6.k();
        b1(this.f84806f + ((long) r5));
        return;
    L14:
        c1(r3);
        b1(this.f84806f - ((long) ((r3.k() - r3.i()) - r5)));
        r6.B();
        r6.G(this.f84801a);
    }

    public final boolean M() {
        if ((U() - X()) == 0) goto L5;
        return false;
    L5:
        if (this.f84806f == 0) goto L7;
        return false;
    L7:
        if (this.f84807g == false) goto L9;
        return true;
    L9:
        if (r() != null) goto L16;
        return true;
    L16:
        return false;
    }

    public final int M0(final char[] r3, final int r4, int r5) {
        Intrinsics.h(r3, "destination");
        if (M() == false) goto L7;
        return -1;
    L7:
        return P0(new Input$readAvailableCharacters$out$1(r4, r3), 0, r5);
    }

    public final ChunkBuffer O() {
        ChunkBuffer r3 = this.f84802b;
        r3.d(this.f84804d);
        return r3;
    }

    public final int P0(Appendable r5, int r6, int r7) {
        Intrinsics.h(r5, "out");
        if (r7 < h0()) goto L7;
        String r8 = StringsKt.j(this, (int) h0(), null, 2, null);
        r5.append(r8);
        return r8.length();
    L7:
        return K0(r5, r6, r7);
    }

    public final String R0(int r5, int r6) {
        if (r5 != 0) goto L8;
        if (r6 != 0) goto L5;
        return "";
    L5:
        if (M() == false) goto L8;
        return "";
    L8:
        long r3 = h0();
        if (r3 > 0) goto L11;
    L14:
        StringBuilder r4 = new StringBuilder(RangesKt.h(RangesKt.e(r5, 16), r6));
        K0(r4, r5, r6);
        String r7 = r4.toString();
        Intrinsics.g(r7, "StringBuilder(capacity).…builderAction).toString()");
        return r7;
    L11:
        if (r6 < r3) goto L14;
        return StringsKt.j(this, (int) r3, null, 2, null);
    }

    public final int U() {
        return this.f84805e;
    }

    public final ByteBuffer V() {
        return this.f84803c;
    }

    public final int X() {
        return this.f84804d;
    }

    public final ChunkBuffer Z0(ChunkBuffer r6) {
        Intrinsics.h(r6, "head");
        ChunkBuffer r3 = r6.B();
        if (r3 != null) goto L5;
        r3 = ChunkBuffer.f84826j.a();
    L5:
        c1(r3);
        b1(this.f84806f - ((long) (r3.k() - r3.i())));
        r6.G(this.f84801a);
        return r3;
    }

    public final ObjectPool a0() {
        return this.f84801a;
    }

    public final void a1(int r3) {
        this.f84804d = r3;
    }

    public final void b(ChunkBuffer r6) {
        Intrinsics.h(r6, "chain");
        ChunkBuffer.Companion r3 = ChunkBuffer.f84826j;
        if (r6 != r3.a()) goto L5;
        return;
    L5:
        long r4 = BuffersKt.e(r6);
        if (this.f84802b != r3.a()) goto L9;
        c1(r6);
        b1(r4 - ((long) (U() - X())));
        return;
    L9:
        BuffersKt.c(this.f84802b).I(r6);
        b1(this.f84806f + r4);
    }

    public final void b1(long r3) {
        if (r3 < 0) goto L7;
        this.f84806f = r3;
        return;
    L7:
        throw new IllegalArgumentException(("tailRemaining shouldn't be negative: " + r3).toString());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        release();
        if (this.f84807g == true) goto L5;
        this.f84807g = true;
    L5:
        k();
    }

    public final ChunkBuffer d1() {
        ChunkBuffer r3 = O();
        ChunkBuffer r4 = r3.D();
        ChunkBuffer r5 = ChunkBuffer.f84826j.a();
        if (r3 != r5) goto L5;
        return null;
    L5:
        if (r4 != null) goto L7;
        c1(r5);
        b1(0);
    L8:
        r3.I(null);
        return r3;
    L7:
        c1(r4);
        b1(this.f84806f - ((long) (r4.k() - r4.i())));
        goto L8
    }

    public final ChunkBuffer e1() {
        ChunkBuffer r3 = O();
        ChunkBuffer r4 = ChunkBuffer.f84826j.a();
        if (r3 != r4) goto L6;
        return null;
    L6:
        c1(r4);
        b1(0);
        return r3;
    }

    public final boolean f1(ChunkBuffer r5) {
        Intrinsics.h(r5, "chain");
        ChunkBuffer r3 = BuffersKt.c(O());
        int r4 = r5.k() - r5.i();
        if (r4 != 0) goto L5;
        return false;
    L5:
        if ((r3.g() - r3.k()) < r4) goto L16;
        BufferAppendKt.a(r3, r5, r4);
        if (O() != r3) goto L10;
        this.f84805e = r3.k();
        return true;
    L10:
        b1(this.f84806f + ((long) r4));
        return true;
    L16:
        return false;
    }

    public final boolean h() {
        if (this.f84804d == this.f84805e) goto L5;
        return true;
    L5:
        if (this.f84806f != 0) goto L11;
        return false;
    L11:
        return true;
    }

    public final long h0() {
        return ((long) (U() - X())) + this.f84806f;
    }

    public final boolean i0(int r5) {
        if ((((long) (U() - X())) + this.f84806f) < r5) goto L6;
        return true;
    L6:
        return false;
    }

    protected abstract void k();

    public final int l(int r3) {
        if (r3 < 0) goto L6;
        return n(r3, 0);
    L6:
        throw new IllegalArgumentException(("Negative discard is not allowed: " + r3).toString());
    }

    public final long m(long r4) {
        if (r4 > 0) goto L6;
        return 0;
    L6:
        return p(r4, 0);
    }

    public final void q(int r4) {
        if (l(r4) != r4) goto L6;
        return;
    L6:
        throw new EOFException("Unable to discard " + r4 + " bytes due to end of packet");
    }

    public final byte readByte() {
        int r3 = this.f84804d;
        int r4 = r3 + 1;
        if (r4 >= this.f84805e) goto L7;
        this.f84804d = r4;
        return this.f84803c.get(r3);
    L7:
        return O0();
    }

    public final void release() {
        ChunkBuffer r3 = O();
        ChunkBuffer r4 = ChunkBuffer.f84826j.a();
        if (r3 == r4) goto L6;
        c1(r4);
        b1(0);
        BuffersKt.d(r3, this.f84801a);
        return;
    }

    protected final void s0() {
        if (this.f84807g == true) goto L6;
        this.f84807g = true;
        return;
    }

    public final ChunkBuffer t(ChunkBuffer r3) {
        Intrinsics.h(r3, "current");
        return y(r3, ChunkBuffer.f84826j.a());
    }
}
