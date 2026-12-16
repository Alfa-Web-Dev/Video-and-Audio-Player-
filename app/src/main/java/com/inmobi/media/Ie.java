package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Ie {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f46773a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f46774b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f46775c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f46776d;

    public Ie(long r3, Map r4, int r5, String r6) {
        Intrinsics.h(r4, "headers");
        this.f46773a = r3;
        this.f46774b = r4;
        this.f46775c = r5;
        this.f46776d = r6;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof Ie) == true) goto L8;
        return false;
    L8:
        Ie r9 = (Ie) r8;
        if (this.f46773a == r9.f46773a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f46774b, r9.f46774b) == true) goto L15;
        return false;
    L15:
        if (this.f46775c == r9.f46775c) goto L18;
        return false;
    L18:
        if (Intrinsics.c(this.f46776d, r9.f46776d) == true) goto L20;
        return false;
    L20:
        return true;
    }

    public final int hashCode() {
        int r3 = Long.hashCode(this.f46773a) * 31;
        int r4 = (this.f46774b.hashCode() + r3) * 31;
        int r5 = AbstractC2917fi.a(this.f46775c, r4, 31);
        String r6 = this.f46776d;
        if (r6 != null) goto L5;
        int r7 = 0;
    L7:
        return r5 + r7;
    L5:
        r7 = r6.hashCode();
        goto L7
    }

    public final String toString() {
        return "NetworkMetaData(timeTaken=" + this.f46773a + ", headers=" + this.f46774b + ", contentLength=" + this.f46775c + ", contentType=" + this.f46776d + ")";
    }
}
