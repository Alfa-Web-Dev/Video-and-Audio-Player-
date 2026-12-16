package com.vungle.ads.internal.embeddedbrowser;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* JADX INFO: loaded from: classes6.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Regex f80546a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f80547b;

    public v(Regex r3, String r4) {
        this.f80546a = r3;
        this.f80547b = r4;
    }

    public final String a() {
        return this.f80547b;
    }

    public final Regex b() {
        return this.f80546a;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof v) == true) goto L8;
        return false;
    L8:
        v r6 = (v) r5;
        if (Intrinsics.c(this.f80546a, r6.f80546a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f80547b, r6.f80547b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        Regex r3 = this.f80546a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        String r7 = this.f80547b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        StringBuilder r3 = com.iab.omid.library.vungle.internal.l.a("CompiledPattern(regex=");
        r3.append(this.f80546a);
        r3.append(", invalidReason=");
        r3.append(this.f80547b);
        r3.append(')');
        return r3.toString();
    }
}
