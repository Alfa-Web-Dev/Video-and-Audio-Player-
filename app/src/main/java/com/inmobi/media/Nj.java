package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public final class Nj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47161a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f47162b;

    public Nj(String r3, String r4) {
        Intrinsics.h(r3, "tableName");
        Intrinsics.h(r4, "tableSchema");
        this.f47161a = r3;
        this.f47162b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof Nj) == true) goto L8;
        return false;
    L8:
        Nj r6 = (Nj) r5;
        if (Intrinsics.c(this.f47161a, r6.f47161a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f47162b, r6.f47162b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f47161a.hashCode() * 31;
        return this.f47162b.hashCode() + r3;
    }

    public final String toString() {
        return "TableInfo(tableName=" + this.f47161a + ", tableSchema=" + this.f47162b + ")";
    }
}
