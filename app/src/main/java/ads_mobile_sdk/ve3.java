package ads_mobile_sdk;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class ve3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f16642a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f16643b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f16644c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f16645d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final List f16646e;

    public /* synthetic */ ve3() {
        this("", "", false, false, CollectionsKt.n());
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof ve3) == true) goto L8;
        return false;
    L8:
        ve3 r6 = (ve3) r5;
        if (Intrinsics.c(this.f16642a, r6.f16642a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f16643b, r6.f16643b) == true) goto L15;
        return false;
    L15:
        if (this.f16644c == r6.f16644c) goto L18;
        return false;
    L18:
        if (this.f16645d == r6.f16645d) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f16646e, r6.f16646e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v2, types: [int] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int r3 = bc.a(this.f16643b, this.f16642a.hashCode() * 31, 31);
        boolean r4 = this.f16644c;
        ?? r5 = 1;
        ?? r6 = r4;
        if (r4 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r3 + r6) * 31;
        boolean r8 = this.f16645d;
        if (r8 == true) goto L10;
        r5 = r8;
    L10:
        return this.f16646e.hashCode() + ((r7 + r5) * 31);
    }

    public final String toString() {
        return "SafeBrowsingConfig(clickString=" + this.f16642a + ", reportUrl=" + this.f16643b + ", nonMaliciousReportingEnabled=" + this.f16644c + ", autoClickProtectionEnabled=" + this.f16645d + ", allowedHeaders=" + this.f16646e + ")";
    }

    public ve3(String r3, String r4, boolean r5, boolean r6, List r7) {
        Intrinsics.h(r3, "clickString");
        Intrinsics.h(r4, "reportUrl");
        Intrinsics.h(r7, "allowedHeaders");
        this.f16642a = r3;
        this.f16643b = r4;
        this.f16644c = r5;
        this.f16645d = r6;
        this.f16646e = r7;
    }
}
