package io.ktor.websocket;

import ads_mobile_sdk.dh4;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u00015J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\b\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\t\u0010\u0006J\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0013\u001a\u0010\u0012\f\u0012\n \u0011*\u0004\u0018\u00010\u00100\u00100\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R$\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\r\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R$\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017R$\u0010\u001d\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R$\u0010 \u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001e\u0010\u0015\u001a\u0004\b\u001f\u0010\u0017R$\u0010#\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00048\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b!\u0010\u0015\u001a\u0004\b\"\u0010\u0017R\u0016\u0010'\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010(\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010&R\u0016\u0010)\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010&R$\u0010-\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020*8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u001f\u0010+\u001a\u0004\b!\u0010,R(\u00100\u001a\u0004\u0018\u00010$2\b\u0010\u0014\u001a\u0004\u0018\u00010$8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b%\u0010/R\u0011\u00103\u001a\u0002018F¢\u0006\u0006\u001a\u0004\b\u001e\u00102R\u0011\u00104\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u0017¨\u00066"}, d2 = {"Lio/ktor/websocket/FrameParser;", "", "Ljava/nio/ByteBuffer;", "bb", "", CampaignEx.JSON_KEY_AD_K, "(Ljava/nio/ByteBuffer;)Z", CmcdData.STREAM_TYPE_LIVE, CmcdData.OBJECT_TYPE_MANIFEST, "n", "", "a", "()V", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "(Ljava/nio/ByteBuffer;)V", "Ljava/util/concurrent/atomic/AtomicReference;", "Lio/ktor/websocket/FrameParser$State;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/atomic/AtomicReference;", "state", "<set-?>", "Z", "d", "()Z", "fin", "c", CmcdData.STREAMING_FORMAT_HLS, "rsv1", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "rsv2", "e", "j", "rsv3", "f", "getMask", "mask", "", "g", "I", "opcode", "lastOpcode", "lengthLength", "", "J", "()J", "length", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "maskKey", "Lio/ktor/websocket/FrameType;", "()Lio/ktor/websocket/FrameType;", "frameType", "bodyReady", "State", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final class FrameParser {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference f85097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f85098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f85099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f85100d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f85101e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f85102f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f85103g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f85104h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f85105i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private long f85106j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private Integer f85107k;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lio/ktor/websocket/FrameParser$State;", "", "<init>", "(Ljava/lang/String;I)V", "a", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "c", "d", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final enum State extends Enum<State> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final State f85108a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final State f85109b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final State f85110c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final State f85111d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final /* synthetic */ State[] f85112e = null;

        static {
            f85108a = new State("HEADER0", 0);
            f85109b = new State("LENGTH", 1);
            f85110c = new State("MASK_KEY", 2);
            f85111d = new State("BODY", 3);
            f85112e = d();
        }

        private State(String r3, int r4) {
            super(r3, r4);
        }

        private static final /* synthetic */ State[] d() {
            return new State[]{f85108a, f85109b, f85110c, f85111d};
        }

        public static State valueOf(String r3) {
            return (State) Enum.valueOf(State.class, r3);
        }

        public static State[] values() {
            return (State[]) f85112e.clone();
        }
    }

    @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
    public /* synthetic */ class WhenMappings {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f85113a = null;

        static {
            int[] r3 = new int[State.values().length];
            r3[State.f85108a.ordinal()] = 1;
            r3[State.f85109b.ordinal()] = 2;
            r3[State.f85110c.ordinal()] = 3;
            r3[State.f85111d.ordinal()] = 4;
            f85113a = r3;
        }
    }

    private final boolean k(ByteBuffer r3) {
        Object r4 = this.f85097a.get();
        Intrinsics.e(r4);
        int r5 = WhenMappings.f85113a[((State) r4).ordinal()];
        if (r5 == 1) goto L19;
        if (r5 == 2) goto L17;
        if (r5 == 3) goto L15;
        if (r5 != 4) goto L13;
        return false;
    L13:
        throw new NoWhenBranchMatchedException();
    L15:
        return n(r3);
    L17:
        return m(r3);
    L19:
        return l(r3);
    }

    private final boolean l(ByteBuffer r7) {
        int r3 = 0;
        if (r7.remaining() >= 2) goto L5;
        return false;
    L5:
        byte r4 = r7.get();
        byte r8 = r7.get();
        if ((r4 & 128) == 0) goto L8;
        boolean r5 = true;
    L9:
        this.f85098b = r5;
        if ((r4 & 64) == 0) goto L12;
        boolean r6 = true;
    L13:
        this.f85099c = r6;
        if ((r4 & 32) == 0) goto L16;
        boolean r9 = true;
    L17:
        this.f85100d = r9;
        if ((r4 & 16) == 0) goto L20;
        boolean r10 = true;
    L21:
        this.f85101e = r10;
        int r11 = r4 & 15;
        if (r11 != 0) goto L24;
        r11 = this.f85104h;
    L24:
        this.f85103g = r11;
        if (e().k() == true) goto L28;
        this.f85104h = this.f85103g;
    L28:
        if ((r8 & 128) == 0) goto L30;
        boolean r12 = true;
    L31:
        this.f85102f = r12;
        int r13 = r8 & 127;
        if (r13 == 126) goto L36;
        if (r13 != 127) goto L37;
        r3 = 8;
    L37:
        this.f85105i = r3;
        if (r3 != 0) goto L40;
        long r14 = r13;
    L41:
        this.f85106j = r14;
        if (r3 <= 0) goto L44;
        this.f85097a.set(State.f85109b);
    L47:
        return true;
    L44:
        if (r12 == false) goto L46;
        this.f85097a.set(State.f85110c);
        goto L47
    L46:
        this.f85097a.set(State.f85111d);
        goto L47
    L40:
        r14 = 0;
        goto L41
    L36:
        r3 = 2;
        goto L37
    L30:
        r12 = false;
        goto L31
    L20:
        r10 = false;
        goto L21
    L16:
        r9 = false;
        goto L17
    L12:
        r6 = false;
        goto L13
    L8:
        r5 = false;
        goto L9
    }

    private final boolean m(ByteBuffer r5) {
        int r3 = r5.remaining();
        int r4 = this.f85105i;
        if (r3 >= r4) goto L7;
        return false;
    L7:
        if (r4 != 2) goto L9;
        long r6 = ((long) r5.getShort()) & 65535;
    L14:
        this.f85106j = r6;
        if (this.f85102f == false) goto L17;
        State r7 = State.f85110c;
    L18:
        this.f85097a.set(r7);
        return true;
    L17:
        r7 = State.f85111d;
        goto L18
    L9:
        if (r4 != 8) goto L12;
        r6 = r5.getLong();
        goto L14
    L12:
        throw new IllegalStateException();
    }

    private final boolean n(ByteBuffer r3) {
        if (r3.remaining() >= 4) goto L6;
        return false;
    L6:
        this.f85107k = Integer.valueOf(r3.getInt());
        this.f85097a.set(State.f85111d);
        return true;
    }

    public final void a() {
        if (dh4.a(this.f85097a, State.f85111d, State.f85108a) == false) goto L7;
        this.f85103g = 0;
        this.f85106j = 0;
        this.f85105i = 0;
        this.f85107k = null;
        return;
    L7:
        throw new IllegalStateException("It should be state BODY but it is " + this.f85097a.get());
    }

    public final void b(ByteBuffer r3) {
        Intrinsics.h(r3, "bb");
        if (Intrinsics.c(r3.order(), ByteOrder.BIG_ENDIAN) == false) goto L8;
    L5:
        if (k(r3) == true) goto L5;
        return;
    L8:
        throw new IllegalArgumentException(("Buffer order should be BIG_ENDIAN but it is " + r3.order()).toString());
    }

    public final boolean c() {
        if (this.f85097a.get() != State.f85111d) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean d() {
        return this.f85098b;
    }

    public final FrameType e() {
        FrameType r3 = FrameType.f85115c.a(this.f85103g);
        if (r3 == null) goto L6;
        return r3;
    L6:
        throw new IllegalStateException("Unsupported opcode " + Integer.toHexString(this.f85103g));
    }

    public final long f() {
        return this.f85106j;
    }

    public final Integer g() {
        return this.f85107k;
    }

    public final boolean h() {
        return this.f85099c;
    }

    public final boolean i() {
        return this.f85100d;
    }

    public final boolean j() {
        return this.f85101e;
    }
}
