package com.vungle.ads.internal.embeddedbrowser;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final w f80513b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final com.vungle.ads.internal.util.t f80514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final e0 f80515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f80516e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final Function0 f80517f;

    public h(String r3, w r4, com.vungle.ads.internal.util.t r5, e0 r6, int r7, Function0 r8) {
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "policy");
        Intrinsics.h(r6, "source");
        this.f80512a = r3;
        this.f80513b = r4;
        this.f80514c = r5;
        this.f80515d = r6;
        this.f80516e = r7;
        this.f80517f = r8;
    }

    public static h a(h r7) {
        String r3 = r7.f80512a;
        w r4 = r7.f80513b;
        com.vungle.ads.internal.util.t r5 = r7.f80514c;
        e0 r6 = r7.f80515d;
        int r8 = r7.f80516e;
        Intrinsics.h(r3, "url");
        Intrinsics.h(r4, "policy");
        Intrinsics.h(r6, "source");
        return new h(r3, r4, r5, r6, r8, null);
    }

    public final Function0 b() {
        return this.f80517f;
    }

    public final w c() {
        return this.f80513b;
    }

    public final int d() {
        return this.f80516e;
    }

    public final e0 e() {
        return this.f80515d;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof h) == true) goto L8;
        return false;
    L8:
        h r6 = (h) r5;
        if (Intrinsics.c(this.f80512a, r6.f80512a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80513b, r6.f80513b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f80514c, r6.f80514c) == true) goto L18;
        return false;
    L18:
        if (this.f80515d == r6.f80515d) goto L21;
        return false;
    L21:
        if (this.f80516e == r6.f80516e) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f80517f, r6.f80517f) == true) goto L26;
        return false;
    L26:
        return true;
    }

    public final String f() {
        return this.f80512a;
    }

    public final int hashCode() {
        int r3 = (this.f80513b.hashCode() + (this.f80512a.hashCode() * 31)) * 31;
        com.vungle.ads.internal.util.t r4 = this.f80514c;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (Integer.hashCode(this.f80516e) + ((this.f80515d.hashCode() + ((r3 + r6) * 31)) * 31)) * 31;
        Function0 r8 = this.f80517f;
        if (r8 == null) goto L11;
        r5 = r8.hashCode();
    L11:
        return r7 + r5;
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("Request(url=");
        r3.append(this.f80512a);
        r3.append(", policy=");
        r3.append(this.f80513b);
        r3.append(", logEntry=");
        r3.append(this.f80514c);
        r3.append(", source=");
        r3.append(this.f80515d);
        r3.append(", requestedOrientation=");
        r3.append(this.f80516e);
        r3.append(", onAppOpened=");
        r3.append(this.f80517f);
        r3.append(')');
        return r3.toString();
    }

    public final com.vungle.ads.internal.util.t a() {
        return this.f80514c;
    }
}
