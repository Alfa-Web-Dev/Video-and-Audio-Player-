package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class mj2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final lj2 f10335a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final gl2 f10336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f10337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f10338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final String f10339e;

    public mj2(lj2 r3, gl2 r4, boolean r5, String r6, String r7) {
        Intrinsics.h(r3, "mediaType");
        Intrinsics.h(r4, "videoEventsOwner");
        Intrinsics.h(r6, "omidPartnerName");
        Intrinsics.h(r7, "omidHtml");
        this.f10335a = r3;
        this.f10336b = r4;
        this.f10337c = r5;
        this.f10338d = r6;
        this.f10339e = r7;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof mj2) == true) goto L8;
        return false;
    L8:
        mj2 r6 = (mj2) r5;
        if (this.f10335a == r6.f10335a) goto L12;
        return false;
    L12:
        if (this.f10336b == r6.f10336b) goto L15;
        return false;
    L15:
        if (this.f10337c == r6.f10337c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f10338d, r6.f10338d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f10339e, r6.f10339e) == true) goto L23;
        return false;
    L23:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [int] */
    /* JADX WARN: Type inference failed for: r0v7 */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    public final int hashCode() {
        int r3 = this.f10335a.hashCode() * 31;
        int r4 = (this.f10336b.hashCode() + r3) * 31;
        boolean r5 = this.f10337c;
        ?? r6 = r5;
        if (r5 == false) goto L5;
        r6 = 1;
    L5:
        int r7 = (r4 + r6) * 31;
        int r8 = bc.a(this.f10338d, r7, 31);
        return this.f10339e.hashCode() + r8;
    }

    public final String toString() {
        return "OmidSettings(mediaType=" + this.f10335a + ", videoEventsOwner=" + this.f10336b + ", javascriptSessionServiceEnabled=" + this.f10337c + ", omidPartnerName=" + this.f10338d + ", omidHtml=" + this.f10339e + ")";
    }
}
