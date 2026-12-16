package com.vungle.ads.internal.bidding;

import com.iab.omid.library.vungle.internal.l;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f80405a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80406b;

    public b(String r3, String r4) {
        Intrinsics.h(r3, "bidToken");
        Intrinsics.h(r4, "errorMessage");
        this.f80405a = r3;
        this.f80406b = r4;
    }

    public final String a() {
        return this.f80405a;
    }

    public final String b() {
        return this.f80406b;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof b) == true) goto L8;
        return false;
    L8:
        b r6 = (b) r5;
        if (Intrinsics.c(this.f80405a, r6.f80405a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80406b, r6.f80406b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f80405a.hashCode() * 31;
        return this.f80406b.hashCode() + r3;
    }

    public final String toString() {
        StringBuilder r3 = l.a("BiddingTokenInfo(bidToken=");
        r3.append(this.f80405a);
        r3.append(", errorMessage=");
        r3.append(this.f80406b);
        r3.append(')');
        return r3.toString();
    }
}
