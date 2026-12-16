package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class s24 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a53 f14148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public uq1 f14149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public p83 f14150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public mc f14151d;

    public s24(a53 r3, uq1 r4, p83 r5, mc r6) {
        Intrinsics.h(r3, "publisherRequestTraceMeta");
        Intrinsics.h(r4, "internalRequestTraceMeta");
        Intrinsics.h(r5, "renderTraceMeta");
        Intrinsics.h(r6, "adTraceMeta");
        this.f14148a = r3;
        this.f14149b = r4;
        this.f14150c = r5;
        this.f14151d = r6;
    }

    public static s24 a(s24 r3, p83 r4) {
        a53 r5 = r3.f14148a;
        uq1 r6 = r3.f14149b;
        mc r7 = r3.f14151d;
        Intrinsics.h(r5, "publisherRequestTraceMeta");
        Intrinsics.h(r6, "internalRequestTraceMeta");
        Intrinsics.h(r4, "renderTraceMeta");
        Intrinsics.h(r7, "adTraceMeta");
        return new s24(r5, r6, r4, r7);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof s24) == true) goto L8;
        return false;
    L8:
        s24 r6 = (s24) r5;
        if (Intrinsics.c(this.f14148a, r6.f14148a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f14149b, r6.f14149b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f14150c, r6.f14150c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f14151d, r6.f14151d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f14148a.hashCode() * 31;
        int r4 = (this.f14149b.hashCode() + r3) * 31;
        int r5 = (this.f14150c.hashCode() + r4) * 31;
        return this.f14151d.hashCode() + r5;
    }

    public final String toString() {
        return "TraceMetaSet(publisherRequestTraceMeta=" + this.f14148a + ", internalRequestTraceMeta=" + this.f14149b + ", renderTraceMeta=" + this.f14150c + ", adTraceMeta=" + this.f14151d + ")";
    }

    public final void a(s24 r4) {
        Intrinsics.h(r4, "traceMetaSet");
        uq1 r3 = r4.f14149b;
        uq1 r5 = this.f14149b;
        r5.f16243b = r3.f16243b;
        r5.f16242a = r3.f16242a;
        r5.f16246e = r3.f16246e;
        r5.f16245d = r3.f16245d;
        r5.f16244c = r3.f16244c;
        r5.f16247f = r3.f16247f;
        r5.f16248g = r3.f16248g;
        p83 r6 = r4.f14150c;
        p83 r7 = this.f14150c;
        r7.f12195b = r6.f12195b;
        r7.f12197d = r6.f12197d;
        r7.f12198e = r6.f12198e;
        r7.f12194a = r6.f12194a;
        r7.f12196c = r6.f12196c;
        r7.f12199f = r6.f12199f;
        r7.f12201h = r6.f12201h;
        mc r8 = r4.f14151d;
        mc r9 = this.f14151d;
        r9.f10189b = r8.f10189b;
        r9.f10190c = r8.f10190c;
        r9.f10188a = r8.f10188a;
    }
}
