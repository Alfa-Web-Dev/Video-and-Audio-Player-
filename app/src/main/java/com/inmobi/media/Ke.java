package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ke extends Me {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f46924a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C3169pk f46925b;

    public Ke(String r3, C3169pk r4) {
        Intrinsics.h(r3, "url");
        this.f46924a = r3;
        this.f46925b = r4;
    }

    @Override // com.inmobi.media.Me
    public final Map a() {
        return null;
    }

    @Override // com.inmobi.media.Me
    public final Ai b() {
        return null;
    }

    @Override // com.inmobi.media.Me
    public final String c() {
        return this.f46924a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Ke) == true) goto L8;
        return false;
    L8:
        Ke r6 = (Ke) r5;
        if (Intrinsics.c(this.f46924a, r6.f46924a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(null, null) == true) goto L15;
        return false;
    L15:
        if (Intrinsics.c(this.f46925b, r6.f46925b) == true) goto L18;
        return false;
    L18:
        if (Intrinsics.c(null, null) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f46924a.hashCode() * 961;
        int r4 = (this.f46925b.hashCode() + r3) * 961;
        return Boolean.hashCode(true) + r4;
    }

    public final String toString() {
        return "HeadRequest(url=" + this.f46924a + ", headers=null, timeouts=" + this.f46925b + ", retryPolicy=null, followRedirects=true)";
    }
}
