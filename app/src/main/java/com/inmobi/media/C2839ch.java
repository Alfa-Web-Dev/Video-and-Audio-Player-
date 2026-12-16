package com.inmobi.media;

import com.bytedance.sdk.component.pglcrypt.PglCryptUtils;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.inmobi.media.ch, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes5.dex */
public final class C2839ch extends AbstractC2890eh {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f48045a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f48046b;

    public C2839ch(String r3, int r4) {
        Intrinsics.h(r3, PglCryptUtils.KEY_MESSAGE);
        this.f48045a = r4;
        this.f48046b = r3;
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if ((r5 instanceof C2839ch) == true) goto L8;
        return false;
    L8:
        C2839ch r6 = (C2839ch) r5;
        if (this.f48045a == r6.f48045a) goto L12;
        return false;
    L12:
        if (Intrinsics.c(this.f48046b, r6.f48046b) == true) goto L14;
        return false;
    L14:
        return true;
    }

    public final int hashCode() {
        int r3 = Integer.hashCode(this.f48045a) * 31;
        return this.f48046b.hashCode() + r3;
    }

    public final String toString() {
        return "Failure(statusCode=" + this.f48045a + ", message=" + this.f48046b + ")";
    }
}
