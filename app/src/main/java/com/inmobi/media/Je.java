package com.inmobi.media;

import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Je extends Me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f46839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3169pk f46840c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Map f46841d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ai f46842e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f46843f;

    public Je(String r3, HashMap r4, C3169pk r5, Map r6, Ai r7, boolean r8, int r9) {
        if ((r9 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r9 & 4) == 0) goto L9;
        r5 = null;
    L9:
        if ((r9 & 8) == 0) goto L12;
        r6 = null;
    L12:
        if ((r9 & 16) == 0) goto L15;
        r7 = null;
    L15:
        if ((r9 & 32) == 0) goto L17;
        r8 = true;
    L17:
        Intrinsics.h(r3, "url");
        this.f46838a = r3;
        this.f46839b = r4;
        this.f46840c = r5;
        this.f46841d = r6;
        this.f46842e = r7;
        this.f46843f = r8;
        String r10 = Se.a(r3, r6);
        Intrinsics.h(r10, "<set-?>");
        this.f46838a = r10;
    }

    @Override // com.inmobi.media.Me
    public final Map a() {
        return this.f46839b;
    }

    @Override // com.inmobi.media.Me
    public final Ai b() {
        return this.f46842e;
    }

    @Override // com.inmobi.media.Me
    public final String c() {
        return this.f46838a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Je) == true) goto L8;
        return false;
    L8:
        Je r6 = (Je) r5;
        if (Intrinsics.c(this.f46838a, r6.f46838a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f46839b, r6.f46839b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f46840c, r6.f46840c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f46841d, r6.f46841d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f46842e, r6.f46842e) == true) goto L24;
        return false;
    L24:
        if (this.f46843f == r6.f46843f) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f46838a.hashCode() * 31;
        Map r4 = this.f46839b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        C3169pk r8 = this.f46840c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        Map r11 = this.f46841d;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        Ai r14 = this.f46842e;
        if (r14 == null) goto L19;
        r5 = r14.hashCode();
    L19:
        return Boolean.hashCode(this.f46843f) + ((r13 + r5) * 31);
    L13:
        r12 = r11.hashCode();
        goto L14
    L9:
        r9 = r8.hashCode();
        goto L10
    L5:
        r6 = r4.hashCode();
        goto L6
    }

    public final String toString() {
        return "GetRequest(url='" + this.f46838a + "', headers=" + this.f46839b + ", queryParams=" + this.f46841d + ", retryPolicy=" + this.f46842e + ", timeouts=" + this.f46840c + ", followRedirects=" + this.f46843f + ")";
    }
}
