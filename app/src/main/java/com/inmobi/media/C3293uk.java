package com.inmobi.media;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.uk, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C3293uk {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f49395a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map f49396b;

    public C3293uk(String r3, Map r4) {
        this.f49395a = r3;
        this.f49396b = r4;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C3293uk) == true) goto L8;
        return false;
    L8:
        C3293uk r6 = (C3293uk) r5;
        if (Intrinsics.c(this.f49395a, r6.f49395a) == true) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f49396b, r6.f49396b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        String r3 = this.f49395a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = r5 * 31;
        Map r7 = this.f49396b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public final String toString() {
        return "TokenMetaData(keywords=" + this.f49395a + ", extras=" + this.f49396b + ")";
    }
}
