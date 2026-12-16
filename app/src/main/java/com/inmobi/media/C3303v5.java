package com.inmobi.media;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.v5, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3303v5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f49436a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f49437b;

    public C3303v5(String r3, boolean r4) {
        this.f49436a = r4;
        this.f49437b = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C3303v5) == true) goto L8;
        return false;
    L8:
        C3303v5 r6 = (C3303v5) r5;
        if (this.f49436a == r6.f49436a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f49437b, r6.f49437b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Boolean.hashCode(this.f49436a) * 31;
        String r4 = this.f49437b;
        if (r4 != null) goto L5;
        int r5 = 0;
    L7:
        return r3 + r5;
    L5:
        r5 = r4.hashCode();
        goto L7
    }

    public final String toString() {
        return "PlayStoreSnapshot(disabled=" + this.f49436a + ", version=" + this.f49437b + ")";
    }
}
