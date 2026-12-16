package ads_mobile_sdk;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;

/* JADX INFO: loaded from: classes.dex */
public final class p00 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f11973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f11974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f11975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f11976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final JsonObject f11977e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final JsonObject f11978f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final gu f11979g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final String f11980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final JsonObject f11981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final boolean f11982j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final long f11983k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f11984l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final List f11985m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final long f11986n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final long f11987o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final int f11988p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final JsonObject f11989q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final String f11990r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final boolean f11991s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final JsonObject f11992t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final boolean f11993u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final o00 f11994v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final String f11995w;

    public p00(String r14, String r15, String r16, String r17, JsonObject r18, JsonObject r19, gu r20, String r21, JsonObject r22, boolean r23, long r24, int r26, ArrayList r27, long r28, long r30, int r32, JsonObject r33, String r34, boolean r35, JsonObject r36, boolean r37, o00 r38, String r39) {
        Intrinsics.h(r14, "adapterResponseReplacementKey");
        Intrinsics.h(r15, "adRequestPostBody");
        Intrinsics.h(r16, "adRequestUrl");
        Intrinsics.h(r17, "adResponseBody");
        Intrinsics.h(r18, "adResponseHeaders");
        Intrinsics.h(r19, "biddingData");
        Intrinsics.h(r21, "gwsQueryId");
        Intrinsics.h(r22, "inspectorExtras");
        Intrinsics.h(r27, "noFillUrls");
        Intrinsics.h(r33, "responseInfoExtras");
        Intrinsics.h(r34, "scionQueryEventId");
        Intrinsics.h(r38, "fullscreenOnShowAfmaTrigger");
        Intrinsics.h(r39, "responseId");
        this.f11973a = r14;
        this.f11974b = r15;
        this.f11975c = r16;
        this.f11976d = r17;
        this.f11977e = r18;
        this.f11978f = r19;
        this.f11979g = r20;
        this.f11980h = r21;
        this.f11981i = r22;
        this.f11982j = r23;
        this.f11983k = r24;
        this.f11984l = r26;
        this.f11985m = r27;
        this.f11986n = r28;
        this.f11987o = r30;
        this.f11988p = r32;
        this.f11989q = r33;
        this.f11990r = r34;
        this.f11991s = r35;
        this.f11992t = r36;
        this.f11993u = r37;
        this.f11994v = r38;
        this.f11995w = r39;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof p00) == true) goto L8;
        return false;
    L8:
        p00 r9 = (p00) r8;
        if (Intrinsics.c(this.f11973a, r9.f11973a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f11974b, r9.f11974b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f11975c, r9.f11975c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f11976d, r9.f11976d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f11977e, r9.f11977e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f11978f, r9.f11978f) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f11979g, r9.f11979g) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f11980h, r9.f11980h) == true) goto L33;
        return false;
    L33:
        if (Intrinsics.c(this.f11981i, r9.f11981i) == true) goto L36;
        return false;
    L36:
        if (this.f11982j == r9.f11982j) goto L39;
        return false;
    L39:
        if (this.f11983k == r9.f11983k) goto L42;
        return false;
    L42:
        if (this.f11984l == r9.f11984l) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.f11985m, r9.f11985m) == true) goto L48;
        return false;
    L48:
        if (Duration.u(this.f11986n, r9.f11986n) == true) goto L51;
        return false;
    L51:
        if (Duration.u(this.f11987o, r9.f11987o) == true) goto L54;
        return false;
    L54:
        if (this.f11988p == r9.f11988p) goto L57;
        return false;
    L57:
        if (Intrinsics.c(this.f11989q, r9.f11989q) == true) goto L60;
        return false;
    L60:
        if (Intrinsics.c(this.f11990r, r9.f11990r) == true) goto L63;
        return false;
    L63:
        if (this.f11991s == r9.f11991s) goto L66;
        return false;
    L66:
        if (Intrinsics.c(this.f11992t, r9.f11992t) == true) goto L69;
        return false;
    L69:
        if (this.f11993u == r9.f11993u) goto L72;
        return false;
    L72:
        if (this.f11994v == r9.f11994v) goto L75;
        return false;
    L75:
        if (Intrinsics.c(this.f11995w, r9.f11995w) == true) goto L77;
        return false;
    L77:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [int] */
    /* JADX WARN: Type inference failed for: r0v27, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11, types: [int] */
    /* JADX WARN: Type inference failed for: r2v23, types: [int] */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public final int hashCode() {
        int r3 = c2.a(this.f11978f, c2.a(this.f11977e, bc.a(this.f11976d, bc.a(this.f11975c, bc.a(this.f11974b, this.f11973a.hashCode() * 31, 31), 31), 31), 31), 31);
        gu r4 = this.f11979g;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = c2.a(this.f11981i, bc.a(this.f11980h, (r3 + r6) * 31, 31), 31);
        boolean r8 = this.f11982j;
        ?? r9 = 1;
        ?? r10 = r8;
        if (r8 == false) goto L9;
        r10 = 1;
    L9:
        int r11 = bc.a(this.f11990r, c2.a(this.f11989q, b2.a(this.f11988p, (Duration.K(this.f11987o) + ((Duration.K(this.f11986n) + ke3.a(this.f11985m, b2.a(this.f11984l, (Long.hashCode(this.f11983k) + ((r7 + r10) * 31)) * 31, 31), 31)) * 31)) * 31, 31), 31), 31);
        boolean r12 = this.f11991s;
        ?? r13 = r12;
        if (r12 == false) goto L12;
        r13 = 1;
    L12:
        int r14 = (r11 + r13) * 31;
        JsonObject r15 = this.f11992t;
        if (r15 == null) goto L16;
        r5 = r15.hashCode();
    L16:
        int r16 = (r14 + r5) * 31;
        boolean r17 = this.f11993u;
        if (r17 == true) goto L21;
        r9 = r17;
    L21:
        return this.f11995w.hashCode() + ((this.f11994v.hashCode() + ((r16 + r9) * 31)) * 31);
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "CommonConfiguration(adapterResponseReplacementKey=" + this.f11973a + ", adRequestPostBody=" + this.f11974b + ", adRequestUrl=" + this.f11975c + ", adResponseBody=" + this.f11976d + ", adResponseHeaders=" + this.f11977e + ", biddingData=" + this.f11978f + ", bowResponseError=" + this.f11979g + ", gwsQueryId=" + this.f11980h + ", inspectorExtras=" + this.f11981i + ", isIdless=" + this.f11982j + ", latency=" + this.f11983k + ", maxParallelRenderers=" + this.f11984l + ", noFillUrls=" + this.f11985m + ", refreshInterval=" + Duration.b0(this.f11986n) + ", proactiveRefreshLoadDelayInterval=" + Duration.b0(this.f11987o) + ", responseCode=" + this.f11988p + ", responseInfoExtras=" + this.f11989q + ", scionQueryEventId=" + this.f11990r + ", isPersistentAdEnabled=" + this.f11991s + ", throttleConfiguration=" + this.f11992t + ", isCrossProcessAdEnabled=" + this.f11993u + ", fullscreenOnShowAfmaTrigger=" + this.f11994v + ", responseId=" + this.f11995w + ")";
    }
}
