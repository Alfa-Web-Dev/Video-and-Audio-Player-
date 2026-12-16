package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Le extends Me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46991a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f46992b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final C3169pk f46993c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final AbstractC3291ui f46994d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Ai f46995e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public final boolean f46996f;

    public Le(String r3, Map r4, C3169pk r5, AbstractC3291ui r6, Ai r7, int r8) {
        if ((r8 & 2) == 0) goto L6;
        r4 = null;
    L6:
        if ((r8 & 4) == 0) goto L9;
        r5 = null;
    L9:
        if ((r8 & 16) == 0) goto L11;
        r7 = null;
    L11:
        Intrinsics.h(r3, "url");
        this.f46991a = r3;
        this.f46992b = r4;
        this.f46993c = r5;
        this.f46994d = r6;
        this.f46995e = r7;
        this.f46996f = true;
    }

    @Override // com.inmobi.media.Me
    public final Map a() {
        return this.f46992b;
    }

    @Override // com.inmobi.media.Me
    public final Ai b() {
        return this.f46995e;
    }

    @Override // com.inmobi.media.Me
    public final String c() {
        return this.f46991a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Le) == true) goto L8;
        return false;
    L8:
        Le r6 = (Le) r5;
        if (Intrinsics.c(this.f46991a, r6.f46991a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f46992b, r6.f46992b) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f46993c, r6.f46993c) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f46994d, r6.f46994d) == true) goto L21;
        return false;
    L21:
        if (Intrinsics.c(this.f46995e, r6.f46995e) == true) goto L24;
        return false;
    L24:
        if (this.f46996f == r6.f46996f) goto L26;
        return false;
    L26:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f46991a.hashCode() * 31;
        Map r4 = this.f46992b;
        int r5 = 0;
        if (r4 != null) goto L5;
        int r6 = 0;
    L6:
        int r7 = (r3 + r6) * 31;
        C3169pk r8 = this.f46993c;
        if (r8 != null) goto L9;
        int r9 = 0;
    L10:
        int r10 = (r7 + r9) * 31;
        AbstractC3291ui r11 = this.f46994d;
        if (r11 != null) goto L13;
        int r12 = 0;
    L14:
        int r13 = (r10 + r12) * 31;
        Ai r14 = this.f46995e;
        if (r14 == null) goto L19;
        r5 = r14.hashCode();
    L19:
        return Boolean.hashCode(this.f46996f) + ((r13 + r5) * 31);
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
        return "PostRequest(url='" + this.f46991a + "', headers=" + this.f46992b + ", body=" + this.f46994d + ", retryPolicy=" + this.f46995e + ", timeouts=" + this.f46993c + ", followRedirects=" + this.f46996f + ")";
    }
}
