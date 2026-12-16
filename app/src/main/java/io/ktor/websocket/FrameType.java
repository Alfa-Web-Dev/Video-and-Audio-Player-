package io.ktor.websocket;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0013\b\u0086\u0001\u0018\u0000 \u00102\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0011B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fj\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016¨\u0006\u0017"}, d2 = {"Lio/ktor/websocket/FrameType;", "", "", "controlFrame", "", "opcode", "<init>", "(Ljava/lang/String;IZI)V", "a", "Z", CampaignEx.JSON_KEY_AD_K, "()Z", DownloadCommon.DOWNLOAD_REPORT_FIND_FILE_RESULT_VALUE_B, "I", "o", "()I", "c", "Companion", "f", "g", CmcdData.STREAMING_FORMAT_HLS, CmcdData.OBJECT_TYPE_INIT_SEGMENT, "j", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
public final enum FrameType extends Enum<FrameType> {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Companion f85115c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int f85116d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final FrameType[] f85117e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final FrameType f85118f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final FrameType f85119g = null;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final FrameType f85120h = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final FrameType f85121i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final FrameType f85122j = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final /* synthetic */ FrameType[] f85123k = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f85124a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f85125b;

    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001c\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lio/ktor/websocket/FrameType$Companion;", "", "<init>", "()V", "", "opcode", "Lio/ktor/websocket/FrameType;", "a", "(I)Lio/ktor/websocket/FrameType;", "", "byOpcodeArray", "[Lio/ktor/websocket/FrameType;", "maxOpcode", "I", "ktor-websockets"}, k = 1, mv = {1, 6, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker r3) {
            this();
        }

        public final FrameType a(int r3) {
            if (r3 >= 0) goto L4;
            return null;
        L4:
            if (r3 <= FrameType.i()) goto L6;
            return null;
        L6:
            return FrameType.h()[r3];
        }

        private Companion() {
        }
    }

    static {
        f85118f = new FrameType("TEXT", 0, false, 1);
        f85119g = new FrameType("BINARY", 1, false, 2);
        f85120h = new FrameType("CLOSE", 2, true, 8);
        f85121i = new FrameType("PING", 3, true, 9);
        f85122j = new FrameType("PONG", 4, true, 10);
        f85123k = d();
        f85115c = new Companion(null);
        FrameType[] r3 = values();
        if (r3.length != 0) goto L5;
        FrameType r4 = null;
    L16:
        Intrinsics.e(r4);
        int r5 = r4.f85125b;
        f85116d = r5;
        int r6 = r5 + 1;
        FrameType[] r7 = new FrameType[r6];
        int r8 = 0;
    L17:
        if (r8 >= r6) goto L29;
        FrameType[] r9 = values();
        int r10 = r9.length;
        FrameType r11 = null;
        int r12 = 0;
        boolean r13 = false;
    L19:
        if (r12 >= r10) goto L26;
        FrameType r14 = r9[r12];
        if (r14.f85125b != r8) goto L25;
        if (r13 == true) goto L23;
        r13 = true;
        r11 = r14;
    L23:
        r11 = null;
    L28:
        r7[r8] = r11;
        r8 = r8 + 1;
    L25:
        r12 = r12 + 1;
        goto L19
    L26:
        if (r13 == true) goto L28;
    L29:
        f85117e = r7;
        return;
    L5:
        r4 = r3[0];
        int r15 = ArraysKt.k0(r3);
        if (r15 == 0) goto L16;
        int r16 = r4.f85125b;
        if (1 > r15) goto L16;
        int r17 = 1;
    L11:
        FrameType r18 = r3[r17];
        int r19 = r18.f85125b;
        if (r16 >= r19) goto L14;
        r4 = r18;
        r16 = r19;
    L14:
        if (r17 == r15) goto L16;
        r17 = r17 + 1;
        goto L11
    }

    private FrameType(String r3, int r4, boolean r5, int r6) {
        super(r3, r4);
        this.f85124a = r5;
        this.f85125b = r6;
    }

    private static final /* synthetic */ FrameType[] d() {
        return new FrameType[]{f85118f, f85119g, f85120h, f85121i, f85122j};
    }

    public static final /* synthetic */ FrameType[] h() {
        return f85117e;
    }

    public static final /* synthetic */ int i() {
        return f85116d;
    }

    public static FrameType valueOf(String r3) {
        return (FrameType) Enum.valueOf(FrameType.class, r3);
    }

    public static FrameType[] values() {
        return (FrameType[]) f85123k.clone();
    }

    public final boolean k() {
        return this.f85124a;
    }

    public final int o() {
        return this.f85125b;
    }
}
