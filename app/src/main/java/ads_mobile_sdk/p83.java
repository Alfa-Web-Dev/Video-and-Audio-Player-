package ads_mobile_sdk;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
public final class p83 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12194a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f12195b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12196c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f12197d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f12198e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public Boolean f12199f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f12200g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f12201h;

    public /* synthetic */ p83(int r12, String r13, boolean r14, int r15) {
        if ((r15 & 2) == 0) goto L5;
        int r4 = 0;
    L7:
        if ((r15 & 8) == 0) goto L9;
        r13 = "";
    L9:
        String r6 = r13;
        if ((r15 & 64) == 0) goto L12;
        boolean r9 = false;
    L13:
        this("", r4, "", r6, "", null, r9, false);
        return;
    L12:
        r9 = r14;
        goto L13
    L5:
        r4 = r12;
        goto L7
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof p83) == true) goto L8;
        return false;
    L8:
        p83 r6 = (p83) r5;
        if (Intrinsics.c(this.f12194a, r6.f12194a) == true) goto L12;
        return false;
    L12:
        if (this.f12195b == r6.f12195b) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f12196c, r6.f12196c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f12197d, r6.f12197d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f12198e, r6.f12198e) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f12199f, r6.f12199f) == true) goto L27;
        return false;
    L27:
        if (this.f12200g == r6.f12200g) goto L30;
        return false;
    L30:
        if (this.f12201h == r6.f12201h) goto L32;
        return false;
    L32:
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r0v9, types: [int] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v8, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public final int hashCode() {
        int r3 = bc.a(this.f12198e, bc.a(this.f12197d, bc.a(this.f12196c, b2.a(this.f12195b, this.f12194a.hashCode() * 31, 31), 31), 31), 31);
        Boolean r4 = this.f12199f;
        if (r4 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r3 + r5) * 31;
        boolean r7 = this.f12200g;
        ?? r8 = 1;
        ?? r9 = r7;
        if (r7 == false) goto L9;
        r9 = 1;
    L9:
        int r10 = (r6 + r9) * 31;
        boolean r11 = this.f12201h;
        if (r11 == true) goto L14;
        r8 = r11;
    L14:
        return r10 + r8;
    L5:
        r5 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "RenderTraceMeta(renderId=" + this.f12194a + ", adConfigIndex=" + this.f12195b + ", renderer=" + this.f12196c + ", adapterName=" + this.f12197d + ", adapterVersion=" + this.f12198e + ", winningAd=" + this.f12199f + ", isOfflineAd=" + this.f12200g + ", isAsyncAdResponse=" + this.f12201h + ")";
    }

    public p83(String r3, int r4, String r5, String r6, String r7, Boolean r8, boolean r9, boolean r10) {
        Intrinsics.h(r3, "renderId");
        Intrinsics.h(r5, "renderer");
        Intrinsics.h(r6, "adapterName");
        Intrinsics.h(r7, "adapterVersion");
        this.f12194a = r3;
        this.f12195b = r4;
        this.f12196c = r5;
        this.f12197d = r6;
        this.f12198e = r7;
        this.f12199f = r8;
        this.f12200g = r9;
        this.f12201h = r10;
    }
}
