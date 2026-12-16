package ads_mobile_sdk;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class qs0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f13239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f13240b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final s24 f13241c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f13242d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f13243e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final int f13244f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final boolean f13245g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Function1 f13246h;

    public /* synthetic */ qs0(Throwable r11, String r12, s24 r13, boolean r14, long r15, int r17) {
        this(r11, r12, r13, r14, r15, r17, false, null);
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof qs0) == true) goto L8;
        return false;
    L8:
        qs0 r9 = (qs0) r8;
        if (Intrinsics.c(this.f13239a, r9.f13239a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f13240b, r9.f13240b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f13241c, r9.f13241c) == true) goto L18;
        return false;
    L18:
        if (this.f13242d == r9.f13242d) goto L21;
        return false;
    L21:
        if (this.f13243e == r9.f13243e) goto L24;
        return false;
    L24:
        if (this.f13244f == r9.f13244f) goto L27;
        return false;
    L27:
        if (this.f13245g == r9.f13245g) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f13246h, r9.f13246h) == true) goto L32;
        return false;
    L32:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v5, types: [int] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    public final int hashCode() {
        int r3 = bc.a(this.f13240b, this.f13239a.hashCode() * 31, 31);
        s24 r4 = this.f13241c;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.f13242d;
        ?? r9 = 1;
        ?? r10 = r8;
        if (r8 == false) goto L9;
        r10 = 1;
    L9:
        int r11 = b2.a(this.f13244f, (Long.hashCode(this.f13243e) + ((r7 + r10) * 31)) * 31, 31);
        boolean r12 = this.f13245g;
        if (r12 == true) goto L13;
        r9 = r12;
    L13:
        int r13 = (r11 + r9) * 31;
        Function1 r14 = this.f13246h;
        if (r14 == null) goto L18;
        r5 = r14.hashCode();
    L18:
        return r13 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "ExceptionSnapshot(exception=" + this.f13239a + ", label=" + this.f13240b + ", activeTraceMeta=" + this.f13241c + ", trapped=" + this.f13242d + ", timeMilliseconds=" + this.f13243e + ", liveWebViewCount=" + this.f13244f + ", unsampled=" + this.f13245g + ", updateCustomMessage=" + this.f13246h + ")";
    }

    public qs0(Throwable r3, String r4, s24 r5, boolean r6, long r7, int r8, boolean r9, Function1 r10) {
        Intrinsics.h(r3, "exception");
        Intrinsics.h(r4, "label");
        this.f13239a = r3;
        this.f13240b = r4;
        this.f13241c = r5;
        this.f13242d = r6;
        this.f13243e = r7;
        this.f13244f = r8;
        this.f13245g = r9;
        this.f13246h = r10;
    }
}
