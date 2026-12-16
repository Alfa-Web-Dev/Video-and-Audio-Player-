package io.ktor.websocket;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.facebook.appevents.iap.InAppPurchaseConstants;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import io.ktor.utils.io.core.BytePacketBuilder;
import io.ktor.utils.io.core.ByteReadPacket;
import io.ktor.utils.io.core.OutputPrimitivesKt;
import io.ktor.utils.io.core.StringsKt;
import java.nio.ByteBuffer;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DisposableHandle;
import org.jaudiotagger.tag.datatype.DataTypes;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u0000 '2\u00020\u0001:\u0006()*+,-BI\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001a\u001a\u0004\b\u0016\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b\u001f\u0010\u0015R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0013\u001a\u0004\b \u0010\u0015R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\u0013\u001a\u0004\b!\u0010\u0015R\u0017\u0010&\u001a\u00020\"8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0012\u0010%\u0082\u0001\u0005./012¨\u00063"}, d2 = {"Lio/ktor/websocket/Frame;", "", "", "fin", "Lio/ktor/websocket/FrameType;", "frameType", "", "data", "Lkotlinx/coroutines/DisposableHandle;", "disposableHandle", "rsv1", "rsv2", "rsv3", "<init>", "(ZLio/ktor/websocket/FrameType;[BLkotlinx/coroutines/DisposableHandle;ZZZ)V", "", InAppPurchaseConstants.METHOD_TO_STRING, "()Ljava/lang/String;", "a", "Z", "c", "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "Lio/ktor/websocket/FrameType;", "d", "()Lio/ktor/websocket/FrameType;", "[B", "()[B", "Lkotlinx/coroutines/DisposableHandle;", "getDisposableHandle", "()Lkotlinx/coroutines/DisposableHandle;", "e", "f", "g", "Ljava/nio/ByteBuffer;", CmcdData.STREAMING_FORMAT_HLS, "Ljava/nio/ByteBuffer;", "()Ljava/nio/ByteBuffer;", "buffer", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Binary", "Close", "Companion", "Ping", "Pong", DataTypes.OBJ_TEXT, "Lio/ktor/websocket/Frame$Binary;", "Lio/ktor/websocket/Frame$Text;", "Lio/ktor/websocket/Frame$Close;", "Lio/ktor/websocket/Frame$Ping;", "Lio/ktor/websocket/Frame$Pong;", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
public abstract class Frame {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final Companion f85086i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final byte[] f85087j = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f85088a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameType f85089b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final byte[] f85090c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final DisposableHandle f85091d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f85092e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final boolean f85093f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final boolean f85094g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final ByteBuffer f85095h;

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/websocket/Frame$Binary;", "Lio/ktor/websocket/Frame;", "", "fin", "", "data", "rsv1", "rsv2", "rsv3", "<init>", "(Z[BZZZ)V", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Binary extends Frame {
        public Binary(boolean r11, byte[] r12, boolean r13, boolean r14, boolean r15) {
            Intrinsics.h(r12, "data");
            super(r11, FrameType.f85119g, r12, NonDisposableHandle.f85126a, r13, r14, r15, null);
        }
    }

    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bB\u0011\b\u0016\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0004\u0010\u000b¨\u0006\f"}, d2 = {"Lio/ktor/websocket/Frame$Close;", "Lio/ktor/websocket/Frame;", "", "data", "<init>", "([B)V", "Lio/ktor/websocket/CloseReason;", "reason", "(Lio/ktor/websocket/CloseReason;)V", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "(Lio/ktor/utils/io/core/ByteReadPacket;)V", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Close extends Frame {
        public Close(byte[] r11) {
            Intrinsics.h(r11, "data");
            boolean r3 = true;
            boolean r6 = false;
            boolean r7 = false;
            super(r3, FrameType.f85120h, r11, NonDisposableHandle.f85126a, r6, r7, false, null);
        }

        public Close(ByteReadPacket r4) {
            Intrinsics.h(r4, "packet");
            this(StringsKt.d(r4, 0, 1, null));
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Close(CloseReason r9) {
            Intrinsics.h(r9, "reason");
            BytePacketBuilder r3 = new BytePacketBuilder(null, 1, 0 == true ? 1 : 0);
            OutputPrimitivesKt.g(r3, r9.a());     // Catch: Throwable -> L6
            StringsKt.m(r3, r9.c(), 0, 0, null, 14, null);     // Catch: Throwable -> L6
            this(r3.M0());
            return;
        L6:
            th = move-exception;
            r3.release();
            throw th;
        }
    }

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J=\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0010\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lio/ktor/websocket/Frame$Companion;", "", "<init>", "()V", "", "fin", "Lio/ktor/websocket/FrameType;", "frameType", "", "data", "rsv1", "rsv2", "rsv3", "Lio/ktor/websocket/Frame;", "a", "(ZLio/ktor/websocket/FrameType;[BZZZ)Lio/ktor/websocket/Frame;", "Empty", "[B", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {

        @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
        public /* synthetic */ class WhenMappings {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f85096a = null;

            static {
                int[] r3 = new int[FrameType.values().length];
                r3[FrameType.f85119g.ordinal()] = 1;
                r3[FrameType.f85118f.ordinal()] = 2;
                r3[FrameType.f85120h.ordinal()] = 3;
                r3[FrameType.f85121i.ordinal()] = 4;
                r3[FrameType.f85122j.ordinal()] = 5;
                f85096a = r3;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final Frame a(boolean r7, FrameType r8, byte[] r9, boolean r10, boolean r11, boolean r12) {
            Intrinsics.h(r8, "frameType");
            Intrinsics.h(r9, "data");
            int r13 = WhenMappings.f85096a[r8.ordinal()];
            if (r13 == 1) goto L23;
            if (r13 == 2) goto L21;
            if (r13 == 3) goto L19;
            if (r13 == 4) goto L17;
            if (r13 != 5) goto L15;
            return new Pong(r9, NonDisposableHandle.f85126a);
        L15:
            throw new NoWhenBranchMatchedException();
        L17:
            return new Ping(r9);
        L19:
            return new Close(r9);
        L21:
            return new Text(r7, r9, r10, r11, r12);
        L23:
            return new Binary(r7, r9, r10, r11, r12);
        }

        private Companion() {
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"Lio/ktor/websocket/Frame$Ping;", "Lio/ktor/websocket/Frame;", "", "data", "<init>", "([B)V", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Ping extends Frame {
        public Ping(byte[] r11) {
            Intrinsics.h(r11, "data");
            boolean r3 = true;
            boolean r6 = false;
            boolean r7 = false;
            super(r3, FrameType.f85121i, r11, NonDisposableHandle.f85126a, r6, r7, false, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lio/ktor/websocket/Frame$Pong;", "Lio/ktor/websocket/Frame;", "", "data", "Lkotlinx/coroutines/DisposableHandle;", "disposableHandle", "<init>", "([BLkotlinx/coroutines/DisposableHandle;)V", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Pong extends Frame {
        public /* synthetic */ Pong(byte[] r3, DisposableHandle r4, int r5, DefaultConstructorMarker r6) {
            if ((r5 & 2) == 0) goto L5;
            r4 = NonDisposableHandle.f85126a;
        L5:
            this(r3, r4);
        }

        public Pong(byte[] r11, DisposableHandle r12) {
            Intrinsics.h(r11, "data");
            Intrinsics.h(r12, "disposableHandle");
            boolean r3 = true;
            boolean r6 = false;
            boolean r7 = false;
            super(r3, FrameType.f85122j, r11, r12, r6, r7, false, null);
        }
    }

    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lio/ktor/websocket/Frame$Text;", "Lio/ktor/websocket/Frame;", "", "fin", "", "data", "rsv1", "rsv2", "rsv3", "<init>", "(Z[BZZZ)V", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Text extends Frame {
        public Text(boolean r11, byte[] r12, boolean r13, boolean r14, boolean r15) {
            Intrinsics.h(r12, "data");
            super(r11, FrameType.f85118f, r12, NonDisposableHandle.f85126a, r13, r14, r15, null);
        }
    }

    static {
        f85086i = new Companion(null);
        f85087j = new byte[0];
    }

    public /* synthetic */ Frame(boolean r3, FrameType r4, byte[] r5, DisposableHandle r6, boolean r7, boolean r8, boolean r9, DefaultConstructorMarker r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    public final ByteBuffer a() {
        return this.f85095h;
    }

    public final byte[] b() {
        return this.f85090c;
    }

    public final boolean c() {
        return this.f85088a;
    }

    public final FrameType d() {
        return this.f85089b;
    }

    public final boolean e() {
        return this.f85092e;
    }

    public final boolean f() {
        return this.f85093f;
    }

    public final boolean g() {
        return this.f85094g;
    }

    public String toString() {
        return "Frame " + this.f85089b + " (fin=" + this.f85088a + ", buffer len = " + this.f85090c.length + ')';
    }

    private Frame(boolean r3, FrameType r4, byte[] r5, DisposableHandle r6, boolean r7, boolean r8, boolean r9) {
        this.f85088a = r3;
        this.f85089b = r4;
        this.f85090c = r5;
        this.f85091d = r6;
        this.f85092e = r7;
        this.f85093f = r8;
        this.f85094g = r9;
        ByteBuffer r10 = ByteBuffer.wrap(r5);
        Intrinsics.g(r10, "wrap(data)");
        this.f85095h = r10;
    }
}
