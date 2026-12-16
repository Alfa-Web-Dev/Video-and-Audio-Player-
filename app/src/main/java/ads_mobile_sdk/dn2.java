package ads_mobile_sdk;

import androidx.media3.common.C;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* JADX INFO: loaded from: classes.dex */
public final class dn2 {
    public Integer A;
    public gn3 B;
    public ev2 C;
    public final Boolean D;
    public final Integer E;
    public final Integer F;
    public q94 G;
    public it2 H;
    public ga1 I;
    public dk1 J;
    public cf K;
    public lw L;
    public vx3 M;
    public tn2 N;
    public final Integer O;
    public v31 P;
    public int Q;
    public int R;
    public gy2 S;
    public z31 T;
    public se U;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f3026a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final s24 f3027b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final w31 f3028c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f3029d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final UUID f3030e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f3031f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f3032g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f3033h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final long f3034i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final long f3035j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final boolean f3036k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public y31 f3037l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3038m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public Throwable f3039n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public Throwable f3040o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3041p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public long f3042q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public long f3043r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final List f3044s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public mp3 f3045t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public fi3 f3046u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public w71 f3047v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public d12 f3048w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public b41 f3049x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public hv1 f3050y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public String f3051z;

    public dn2(int r5, s24 r6, w31 r7, List r8, UUID r9, int r10, int r11, long r12, long r14, long r16, boolean r18, y31 r19, boolean r20, Throwable r21, Throwable r22, long r23, long r25, long r27, List r29, mp3 r30, fi3 r31, w71 r32, d12 r33, b41 r34, hv1 r35, String r36, Integer r37, gn3 r38, ev2 r39, Boolean r40, Integer r41, Integer r42, q94 r43, it2 r44, ga1 r45, dk1 r46, cf r47, lw r48, vx3 r49, tn2 r50, Integer r51, v31 r52, int r53, int r54, gy2 r55, z31 r56, se r57) {
        Intrinsics.h(r6, "traceMetaSet");
        Intrinsics.h(r7, "cuiName");
        Intrinsics.h(r8, "tags");
        Intrinsics.h(r9, "rootTraceId");
        Intrinsics.h(r29, "errorMessages");
        Intrinsics.h(r34, "processState");
        Intrinsics.h(r56, "jsRuntime");
        this.f3026a = r5;
        this.f3027b = r6;
        this.f3028c = r7;
        this.f3029d = r8;
        this.f3030e = r9;
        this.f3031f = r10;
        this.f3032g = r11;
        this.f3033h = r12;
        this.f3034i = r14;
        this.f3035j = r16;
        this.f3036k = r18;
        this.f3037l = r19;
        this.f3038m = r20;
        this.f3039n = r21;
        this.f3040o = r22;
        this.f3041p = r23;
        this.f3042q = r25;
        this.f3043r = r27;
        this.f3044s = r29;
        this.f3045t = r30;
        this.f3046u = r31;
        this.f3047v = r32;
        this.f3048w = r33;
        this.f3049x = r34;
        this.f3050y = r35;
        this.f3051z = r36;
        this.A = r37;
        this.B = r38;
        this.C = r39;
        this.D = r40;
        this.E = r41;
        this.F = r42;
        this.G = r43;
        this.H = r44;
        this.I = r45;
        this.J = r46;
        this.K = r47;
        this.L = r48;
        this.M = r49;
        this.N = r50;
        this.O = r51;
        this.P = r52;
        this.Q = r53;
        this.R = r54;
        this.S = r55;
        this.T = r56;
        this.U = r57;
    }

    public final long a() {
        return this.f3043r;
    }

    public final long b() {
        return this.f3042q;
    }

    public final long c() {
        return this.f3041p;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof dn2) == true) goto L8;
        return false;
    L8:
        dn2 r9 = (dn2) r8;
        if (this.f3026a == r9.f3026a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f3027b, r9.f3027b) == true) goto L15;
        return false;
    L15:
        if (this.f3028c == r9.f3028c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f3029d, r9.f3029d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f3030e, r9.f3030e) == true) goto L24;
        return false;
    L24:
        if (this.f3031f == r9.f3031f) goto L27;
        return false;
    L27:
        if (this.f3032g == r9.f3032g) goto L30;
        return false;
    L30:
        if (this.f3033h == r9.f3033h) goto L33;
        return false;
    L33:
        if (this.f3034i == r9.f3034i) goto L36;
        return false;
    L36:
        if (this.f3035j == r9.f3035j) goto L39;
        return false;
    L39:
        if (this.f3036k == r9.f3036k) goto L42;
        return false;
    L42:
        if (this.f3037l == r9.f3037l) goto L45;
        return false;
    L45:
        if (this.f3038m == r9.f3038m) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.f3039n, r9.f3039n) == true) goto L51;
        return false;
    L51:
        if (Intrinsics.c(this.f3040o, r9.f3040o) == true) goto L54;
        return false;
    L54:
        if (Duration.u(this.f3041p, r9.f3041p) == true) goto L57;
        return false;
    L57:
        if (Duration.u(this.f3042q, r9.f3042q) == true) goto L60;
        return false;
    L60:
        if (Duration.u(this.f3043r, r9.f3043r) == true) goto L63;
        return false;
    L63:
        if (Intrinsics.c(this.f3044s, r9.f3044s) == true) goto L66;
        return false;
    L66:
        if (Intrinsics.c(this.f3045t, r9.f3045t) == true) goto L69;
        return false;
    L69:
        if (Intrinsics.c(this.f3046u, r9.f3046u) == true) goto L72;
        return false;
    L72:
        if (Intrinsics.c(this.f3047v, r9.f3047v) == true) goto L75;
        return false;
    L75:
        if (Intrinsics.c(this.f3048w, r9.f3048w) == true) goto L78;
        return false;
    L78:
        if (this.f3049x == r9.f3049x) goto L81;
        return false;
    L81:
        if (Intrinsics.c(this.f3050y, r9.f3050y) == true) goto L84;
        return false;
    L84:
        if (Intrinsics.c(this.f3051z, r9.f3051z) == true) goto L87;
        return false;
    L87:
        if (Intrinsics.c(this.A, r9.A) == true) goto L90;
        return false;
    L90:
        if (Intrinsics.c(this.B, r9.B) == true) goto L93;
        return false;
    L93:
        if (Intrinsics.c(this.C, r9.C) == true) goto L96;
        return false;
    L96:
        if (Intrinsics.c(this.D, r9.D) == true) goto L99;
        return false;
    L99:
        if (Intrinsics.c(this.E, r9.E) == true) goto L102;
        return false;
    L102:
        if (Intrinsics.c(this.F, r9.F) == true) goto L105;
        return false;
    L105:
        if (Intrinsics.c(this.G, r9.G) == true) goto L108;
        return false;
    L108:
        if (Intrinsics.c(this.H, r9.H) == true) goto L111;
        return false;
    L111:
        if (Intrinsics.c(this.I, r9.I) == true) goto L114;
        return false;
    L114:
        if (Intrinsics.c(this.J, r9.J) == true) goto L117;
        return false;
    L117:
        if (Intrinsics.c(this.K, r9.K) == true) goto L120;
        return false;
    L120:
        if (Intrinsics.c(this.L, r9.L) == true) goto L123;
        return false;
    L123:
        if (Intrinsics.c(this.M, r9.M) == true) goto L126;
        return false;
    L126:
        if (Intrinsics.c(this.N, r9.N) == true) goto L129;
        return false;
    L129:
        if (Intrinsics.c(this.O, r9.O) == true) goto L132;
        return false;
    L132:
        if (this.P == r9.P) goto L135;
        return false;
    L135:
        if (this.Q == r9.Q) goto L138;
        return false;
    L138:
        if (this.R == r9.R) goto L141;
        return false;
    L141:
        if (Intrinsics.c(this.S, r9.S) == true) goto L144;
        return false;
    L144:
        if (this.T == r9.T) goto L147;
        return false;
    L147:
        if (Intrinsics.c(this.U, r9.U) == true) goto L149;
        return false;
    L149:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v122 */
    /* JADX WARN: Type inference failed for: r0v123 */
    /* JADX WARN: Type inference failed for: r0v15, types: [int] */
    /* JADX WARN: Type inference failed for: r2v18, types: [int] */
    /* JADX WARN: Type inference failed for: r2v22, types: [int] */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public final int hashCode() {
        int r3 = (Long.hashCode(this.f3035j) + ((Long.hashCode(this.f3034i) + ((Long.hashCode(this.f3033h) + b2.a(this.f3032g, b2.a(this.f3031f, (this.f3030e.hashCode() + ke3.a(this.f3029d, (this.f3028c.hashCode() + ((this.f3027b.hashCode() + (Integer.hashCode(this.f3026a) * 31)) * 31)) * 31, 31)) * 31, 31), 31)) * 31)) * 31)) * 31;
        boolean r4 = this.f3036k;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r3 + r6) * 31;
        y31 r8 = this.f3037l;
        int r9 = 0;
        if (r8 != null) goto L8;
        int r10 = 0;
    L9:
        int r11 = (r7 + r10) * 31;
        boolean r12 = this.f3038m;
        if (r12 == true) goto L13;
        r5 = r12;
    L13:
        int r13 = (r11 + r5) * 31;
        Throwable r14 = this.f3039n;
        if (r14 != null) goto L16;
        int r15 = 0;
    L17:
        int r16 = (r13 + r15) * 31;
        Throwable r17 = this.f3040o;
        if (r17 != null) goto L20;
        int r18 = 0;
    L21:
        int r19 = ke3.a(this.f3044s, (Duration.K(this.f3043r) + ((Duration.K(this.f3042q) + ((Duration.K(this.f3041p) + ((r16 + r18) * 31)) * 31)) * 31)) * 31, 31);
        mp3 r20 = this.f3045t;
        if (r20 != null) goto L24;
        int r21 = 0;
    L25:
        int r22 = (r19 + r21) * 31;
        fi3 r23 = this.f3046u;
        if (r23 != null) goto L28;
        int r24 = 0;
    L29:
        int r25 = (r22 + r24) * 31;
        w71 r26 = this.f3047v;
        if (r26 != null) goto L32;
        int r27 = 0;
    L33:
        int r28 = (r25 + r27) * 31;
        d12 r29 = this.f3048w;
        if (r29 != null) goto L36;
        int r30 = 0;
    L37:
        int r31 = (this.f3049x.hashCode() + ((r28 + r30) * 31)) * 31;
        hv1 r32 = this.f3050y;
        if (r32 != null) goto L40;
        int r33 = 0;
    L41:
        int r34 = (r31 + r33) * 31;
        String r35 = this.f3051z;
        if (r35 != null) goto L44;
        int r36 = 0;
    L45:
        int r37 = (r34 + r36) * 31;
        Integer r38 = this.A;
        if (r38 != null) goto L48;
        int r39 = 0;
    L49:
        int r40 = (r37 + r39) * 31;
        gn3 r41 = this.B;
        if (r41 != null) goto L52;
        int r42 = 0;
    L53:
        int r43 = (r40 + r42) * 31;
        ev2 r44 = this.C;
        if (r44 != null) goto L56;
        int r45 = 0;
    L57:
        int r46 = (r43 + r45) * 31;
        Boolean r47 = this.D;
        if (r47 != null) goto L60;
        int r48 = 0;
    L61:
        int r49 = (r46 + r48) * 31;
        Integer r50 = this.E;
        if (r50 != null) goto L64;
        int r51 = 0;
    L65:
        int r52 = (r49 + r51) * 31;
        Integer r53 = this.F;
        if (r53 != null) goto L68;
        int r54 = 0;
    L69:
        int r55 = (r52 + r54) * 31;
        q94 r56 = this.G;
        if (r56 != null) goto L72;
        int r57 = 0;
    L73:
        int r58 = (r55 + r57) * 31;
        it2 r59 = this.H;
        if (r59 != null) goto L76;
        int r60 = 0;
    L77:
        int r61 = (r58 + r60) * 31;
        ga1 r62 = this.I;
        if (r62 != null) goto L80;
        int r63 = 0;
    L81:
        int r64 = (r61 + r63) * 31;
        dk1 r65 = this.J;
        if (r65 != null) goto L84;
        int r66 = 0;
    L85:
        int r67 = (r64 + r66) * 31;
        cf r68 = this.K;
        if (r68 != null) goto L88;
        int r69 = 0;
    L89:
        int r70 = (r67 + r69) * 31;
        lw r71 = this.L;
        if (r71 != null) goto L92;
        int r72 = 0;
    L93:
        int r73 = (r70 + r72) * 31;
        vx3 r74 = this.M;
        if (r74 != null) goto L96;
        int r75 = 0;
    L97:
        int r76 = (r73 + r75) * 31;
        tn2 r77 = this.N;
        if (r77 != null) goto L100;
        int r78 = 0;
    L101:
        int r79 = (r76 + r78) * 31;
        Integer r80 = this.O;
        if (r80 != null) goto L104;
        int r81 = 0;
    L105:
        int r82 = (r79 + r81) * 31;
        v31 r83 = this.P;
        if (r83 != null) goto L108;
        int r84 = 0;
    L109:
        int r85 = b2.a(this.R, b2.a(this.Q, (r82 + r84) * 31, 31), 31);
        gy2 r86 = this.S;
        if (r86 != null) goto L112;
        int r87 = 0;
    L113:
        int r88 = (this.T.hashCode() + ((r85 + r87) * 31)) * 31;
        se r89 = this.U;
        if (r89 == null) goto L118;
        r9 = r89.hashCode();
    L118:
        return r88 + r9;
    L112:
        r87 = r86.hashCode();
        goto L113
    L108:
        r84 = r83.hashCode();
        goto L109
    L104:
        r81 = r80.hashCode();
        goto L105
    L100:
        r78 = r77.hashCode();
        goto L101
    L96:
        r75 = r74.hashCode();
        goto L97
    L92:
        r72 = r71.hashCode();
        goto L93
    L88:
        r69 = r68.hashCode();
        goto L89
    L84:
        r66 = r65.hashCode();
        goto L85
    L80:
        r63 = r62.hashCode();
        goto L81
    L76:
        r60 = r59.hashCode();
        goto L77
    L72:
        r57 = r56.hashCode();
        goto L73
    L68:
        r54 = r53.hashCode();
        goto L69
    L64:
        r51 = r50.hashCode();
        goto L65
    L60:
        r48 = r47.hashCode();
        goto L61
    L56:
        r45 = r44.hashCode();
        goto L57
    L52:
        r42 = r41.hashCode();
        goto L53
    L48:
        r39 = r38.hashCode();
        goto L49
    L44:
        r36 = r35.hashCode();
        goto L45
    L40:
        r33 = r32.hashCode();
        goto L41
    L36:
        r30 = r29.hashCode();
        goto L37
    L32:
        r27 = r26.hashCode();
        goto L33
    L28:
        r24 = r23.hashCode();
        goto L29
    L24:
        r21 = r20.hashCode();
        goto L25
    L20:
        r18 = r17.hashCode();
        goto L21
    L16:
        r15 = r14.hashCode();
        goto L17
    L8:
        r10 = r8.hashCode();
        goto L9
    }

    public final String toString() {
        return "PerTraceMeta(id=" + this.f3026a + ", traceMetaSet=" + this.f3027b + ", cuiName=" + this.f3028c + ", tags=" + this.f3029d + ", rootTraceId=" + this.f3030e + ", parentTraceId=" + this.f3031f + ", traceDepth=" + this.f3032g + ", startTimeMillis=" + this.f3033h + ", timeSinceSdkInitStartMillis=" + this.f3034i + ", timeSinceSdkInitCompleteMillis=" + this.f3035j + ", useAsyncAndroidTrace=" + this.f3036k + ", gmsgName=" + this.f3037l + ", isSuccess=" + this.f3038m + ", exception=" + this.f3039n + ", causingException=" + this.f3040o + ", latency=" + Duration.b0(this.f3041p) + ", cpuTime=" + Duration.b0(this.f3042q) + ", childCpuTime=" + Duration.b0(this.f3043r) + ", errorMessages=" + this.f3044s + ", signalMeta=" + this.f3045t + ", scarCacheEvictionData=" + this.f3046u + ", h5Data=" + this.f3047v + ", mraidData=" + this.f3048w + ", processState=" + this.f3049x + ", jsEngineData=" + this.f3050y + ", cronetProvider=" + this.f3051z + ", customTabsNavigationEvent=" + this.A + ", signalCacheData=" + this.B + ", preloadData=" + this.C + ", hasNetworkConnectivity=" + this.D + ", networkType=" + this.E + ", networkTypeCoarse=" + this.F + ", webViewData=" + this.G + ", postClickLifecycleMonitoringData=" + this.H + ", hsdpServiceData=" + this.I + ", installReferrerDetails=" + this.J + ", adapterInitializationData=" + this.K + ", centralizedManagerPreloadData=" + this.L + ", swipeableInterstitialSettleData=" + this.M + ", persistentCacheEventData=" + this.N + ", liveWebViewCount=" + this.O + ", contentProviderType=" + this.P + ", previousAppExitReason=" + this.Q + ", previousAppExitSignal=" + this.R + ", preloadValidatorData=" + this.S + ", jsRuntime=" + this.T + ", adapterInitTraceDetails=" + this.U + ")";
    }

    public final void a(long r3) {
        this.f3043r = r3;
    }

    public final void b(long r3) {
        this.f3042q = r3;
    }

    public /* synthetic */ dn2(int r3, s24 r4, w31 r5, List r6, UUID r7, int r8, int r9, long r10, long r11, long r12, boolean r14, y31 r15, boolean r16, Throwable r17, Throwable r18, long r19, long r21, long r23, List r25, mp3 r26, fi3 r27, w71 r28, d12 r29, b41 r30, hv1 r31, String r32, Integer r33, gn3 r34, ev2 r35, Boolean r36, Integer r37, Integer r38, q94 r39, it2 r40, ga1 r41, dk1 r42, cf r43, lw r44, vx3 r45, tn2 r46, Integer r47, v31 r48, int r49, int r50, gy2 r51, z31 r52, se r53, int r54) {
        this(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18, r19, r21, r23, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35, r36, r37, r38, r39, r40, r41, r42, r43, r44, r45, r46, r47, r48, r49, r50, r51, r52, r53);
    }

    public /* synthetic */ dn2(int r57, s24 r58, w31 r59, List r60, UUID r61, int r62, int r63, long r64, long r66, long r68, boolean r70, Boolean r71, Integer r72, Integer r73, z31 r74, int r75, int r76) {
        int r48 = -1;
        Duration.Companion r3 = Duration.f90994b;
        DurationUnit r4 = DurationUnit.f91004e;
        long r20 = DurationKt.s(0, r4);
        long r22 = DurationKt.s(0, r4);
        long r24 = DurationKt.s(0, r4);
        ArrayList r26 = new ArrayList();
        b41 r31 = b41.f887b;
        if ((r75 & C.BUFFER_FLAG_LAST_SAMPLE) == 0) goto L5;
        Boolean r37 = null;
    L7:
        if ((r75 & 1073741824) == 0) goto L9;
        Integer r38 = null;
    L11:
        if ((r75 & Integer.MIN_VALUE) == 0) goto L13;
        Integer r39 = null;
    L15:
        if ((r76 & 8192) == 0) goto L17;
        z31 r53 = z31.f19642b;
    L18:
        this(r57, r58, r59, r60, r61, r62, r63, r64, r66, r68, r70, null, true, null, null, r20, r22, r24, r26, null, null, null, null, r31, null, null, null, null, null, r37, r38, r39, null, null, null, null, null, null, null, null, r48, null, -1, -1, null, r53, null, 0);
        return;
    L17:
        r53 = r74;
        goto L18
    L13:
        r39 = r73;
        goto L15
    L9:
        r38 = r72;
        goto L11
    L5:
        r37 = r71;
        goto L7
    }
}
