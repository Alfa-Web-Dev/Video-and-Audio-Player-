package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.b4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2800b4 extends AbstractC3153p4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f47944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f47945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f47946c;

    public C2800b4(int r3, long r4, String r5) {
        Intrinsics.h(r5, "configType");
        this.f47944a = r5;
        this.f47945b = r3;
        this.f47946c = r4;
    }

    public final boolean equals(Object r8) {
        if (this != r8) goto L6;
        return true;
    L6:
        if ((r8 instanceof C2800b4) == true) goto L8;
        return false;
    L8:
        C2800b4 r9 = (C2800b4) r8;
        if (Intrinsics.c(this.f47944a, r9.f47944a) == true) goto L12;
        return false;
    L12:
        if (this.f47945b == r9.f47945b) goto L15;
        return false;
    L15:
        if (this.f47946c == r9.f47946c) goto L17;
        return false;
    L17:
        return true;
    }

    public final int hashCode() {
        int r3 = this.f47944a.hashCode() * 31;
        int r4 = AbstractC2917fi.a(this.f47945b, r3, 31);
        return Long.hashCode(this.f47946c) + r4;
    }

    public final String toString() {
        return "ConfigFailure(configType=" + this.f47944a + ", errorCode=" + this.f47945b + ", lastUpdatedTimestamp=" + this.f47946c + ")";
    }
}
