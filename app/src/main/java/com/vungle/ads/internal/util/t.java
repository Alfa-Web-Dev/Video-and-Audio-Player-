package com.vungle.ads.internal.util;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f81475a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f81476b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f81477c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f81478d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public String f81479e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public String f81480f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Boolean f81481g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public com.vungle.ads.internal.h f81482h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Boolean f81483i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public String f81484j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Long f81485k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public String f81486l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public String f81487m;

    public t() {
    }

    public final void a(com.vungle.ads.internal.h r3) {
        this.f81482h = r3;
    }

    public final void b(String r3) {
        this.f81478d = r3;
    }

    public final void c(String r3) {
        this.f81476b = r3;
    }

    public final void d(String r3) {
        this.f81477c = r3;
    }

    public final void e(String r3) {
        this.f81484j = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L5;
        return true;
    L5:
        if (r5 == null) goto L7;
        Class<?> r3 = r5.getClass();
    L9:
        if (Intrinsics.c(t.class, r3) == true) goto L11;
        return false;
    L11:
        Intrinsics.f(r5, "null cannot be cast to non-null type com.vungle.ads.internal.util.LogEntry");
        t r6 = (t) r5;
        if (Intrinsics.c(this.f81475a, r6.f81475a) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f81476b, r6.f81476b) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f81477c, r6.f81477c) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f81478d, r6.f81478d) == true) goto L24;
        return false;
    L24:
        if (Intrinsics.c(this.f81479e, r6.f81479e) == true) goto L27;
        return false;
    L27:
        if (Intrinsics.c(this.f81480f, r6.f81480f) == true) goto L30;
        return false;
    L30:
        if (Intrinsics.c(this.f81481g, r6.f81481g) == true) goto L33;
        return false;
    L33:
        if (this.f81482h == r6.f81482h) goto L36;
        return false;
    L36:
        if (Intrinsics.c(this.f81483i, r6.f81483i) == true) goto L39;
        return false;
    L39:
        if (Intrinsics.c(this.f81484j, r6.f81484j) == true) goto L42;
        return false;
    L42:
        if (Intrinsics.c(this.f81485k, r6.f81485k) == true) goto L45;
        return false;
    L45:
        if (Intrinsics.c(this.f81486l, r6.f81486l) == true) goto L48;
        return false;
    L48:
        if (Intrinsics.c(this.f81487m, r6.f81487m) == true) goto L50;
        return false;
    L50:
        return true;
    L7:
        r3 = null;
        goto L9
    }

    public final void f(String r3) {
        this.f81479e = r3;
    }

    public final void g(String r3) {
        this.f81475a = r3;
    }

    public final String h() {
        return this.f81477c;
    }

    public final int hashCode() {
        int r3 = (a(this.f81480f) + ((a(this.f81479e) + ((a(this.f81478d) + ((a(this.f81477c) + ((a(this.f81476b) + (a(this.f81475a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        Boolean r4 = this.f81481g;
        int r5 = 0;
        if (r4 == null) goto L5;
        int r6 = r4.hashCode();
    L6:
        int r7 = (r3 + r6) * 31;
        com.vungle.ads.internal.h r8 = this.f81482h;
        if (r8 == null) goto L9;
        int r9 = r8.hashCode();
    L10:
        int r10 = (r7 + r9) * 31;
        Boolean r11 = this.f81483i;
        if (r11 == null) goto L13;
        int r12 = r11.hashCode();
    L14:
        int r13 = (a(this.f81484j) + ((r10 + r12) * 31)) * 31;
        Long r14 = this.f81485k;
        if (r14 == null) goto L18;
        r5 = r14.hashCode();
    L18:
        return a(this.f81487m) + ((a(this.f81486l) + ((r13 + r5) * 31)) * 31);
    L13:
        r12 = 0;
        goto L14
    L9:
        r9 = 0;
        goto L10
    L5:
        r6 = 0;
        goto L6
    }

    public final String i() {
        return this.f81484j;
    }

    public final String j() {
        return this.f81479e;
    }

    public final String k() {
        return this.f81487m;
    }

    public final String l() {
        return this.f81475a;
    }

    public final String m() {
        return this.f81480f;
    }

    public final String toString() {
        return "LogEntry(placementRefId=" + this.f81475a + ", creativeId=" + this.f81476b + ", eventId=" + this.f81477c + ", adSource=" + this.f81478d + ", mediationName=" + this.f81479e + ", vmVersion=" + this.f81480f + ", adoEnabled=" + this.f81481g + ", adState=" + this.f81482h + " adPoddingEnabled=" + this.f81483i + ", experiments=" + this.f81484j + ", adLoadType=" + this.f81485k + ", adapterAdFormat=" + this.f81486l + ", mediationPartnerName=" + this.f81487m + ')';
    }

    public final void a(Boolean r3) {
        this.f81483i = r3;
    }

    public final void b(Boolean r3) {
        this.f81481g = r3;
    }

    public final String c() {
        return this.f81478d;
    }

    public final com.vungle.ads.internal.h d() {
        return this.f81482h;
    }

    public final String e() {
        return this.f81486l;
    }

    public final Boolean f() {
        return this.f81481g;
    }

    public final String g() {
        return this.f81476b;
    }

    public final void h(String r3) {
        this.f81480f = r3;
    }

    public final Long a() {
        return this.f81485k;
    }

    public final Boolean b() {
        return this.f81483i;
    }

    public final void a(Long r3) {
        this.f81485k = r3;
    }

    public static int a(String r3) {
        if (r3 != null) goto L4;
        return 0;
    L4:
        return r3.hashCode();
    }
}
