package com.vungle.ads.internal.model;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80693a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80694b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f80695c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f80696d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f80697e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public long f80698f;

    public b(String r3, String r4, String r5, boolean r6) {
        Intrinsics.h(r3, "adIdentifier");
        Intrinsics.h(r4, "serverPath");
        Intrinsics.h(r5, "localPath");
        this.f80693a = r3;
        this.f80694b = r4;
        this.f80695c = r5;
        this.f80696d = r6;
        this.f80697e = a.f80666a;
    }

    public final String a() {
        return this.f80693a;
    }

    public final String b() {
        return this.f80695c;
    }

    public final String c() {
        return this.f80694b;
    }

    public final boolean d() {
        return Intrinsics.c(this.f80693a, "VUNGLE_AI_LABEL_ICON_URL");
    }

    public final boolean e() {
        if (this.f80697e != a.f80668c) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if (r6 != null) goto L8;
    L27:
        return false;
    L8:
        if (Intrinsics.c(b.class, r6.getClass()) == false) goto L27;
        b r7 = (b) r6;
        if (this.f80697e == r7.f80697e) goto L14;
        return false;
    L14:
        if (this.f80698f == r7.f80698f) goto L17;
        return false;
    L17:
        if (this.f80696d == r7.f80696d) goto L20;
        return false;
    L20:
        if (Intrinsics.c(this.f80693a, r7.f80693a) == true) goto L23;
        return false;
    L23:
        if (Intrinsics.c(this.f80694b, r7.f80694b) == true) goto L26;
        return false;
    L26:
        return Intrinsics.c(this.f80695c, r7.f80695c);
    }

    public final boolean f() {
        return Intrinsics.c(this.f80693a, "vmURL");
    }

    public final boolean g() {
        if (Intrinsics.c(this.f80693a, "MAIN_IMAGE") == false) goto L5;
        return true;
    L5:
        if (Intrinsics.c(this.f80693a, "MAIN_VIDEO") == true) goto L11;
        return false;
    L11:
        return true;
    }

    public final boolean h() {
        return Intrinsics.c(this.f80693a, "MAIN_VIDEO");
    }

    public final int hashCode() {
        int r3 = this.f80693a.hashCode() * 31;
        int r4 = (this.f80694b.hashCode() + r3) * 31;
        int r5 = (this.f80695c.hashCode() + r4) * 31;
        int r6 = (this.f80697e.hashCode() + r5) * 31;
        long r7 = this.f80698f;
        int r8 = (r6 + ((int) (r7 ^ (r7 >>> 32)))) * 31;
        return Boolean.hashCode(this.f80696d) + r8;
    }

    public final boolean i() {
        return Intrinsics.c(this.f80693a, "VUNGLE_PRIVACY_ICON_URL");
    }

    public final boolean j() {
        return this.f80696d;
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("AdAsset(adIdentifier=");
        r3.append(this.f80693a);
        r3.append(", serverPath=");
        r3.append(this.f80694b);
        r3.append(", localPath=");
        r3.append(this.f80695c);
        r3.append(", status=");
        r3.append(this.f80697e);
        r3.append(", fileSize=");
        r3.append(this.f80698f);
        r3.append(", isRequired=");
        r3.append(this.f80696d);
        r3.append(')');
        return r3.toString();
    }

    public final void a(a r3) {
        Intrinsics.h(r3, "<set-?>");
        this.f80697e = r3;
    }

    public final void a(long r3) {
        this.f80698f = r3;
    }
}
