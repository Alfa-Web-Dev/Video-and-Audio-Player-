package com.google.api.client.repackaged.com.google.common.base;

import androidx.collection.ScatterMapKt;
import com.google.api.client.repackaged.com.google.common.annotations.GwtIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@GwtIncompatible
final class SmallCharMatcher extends CharMatcher.FastMatcher {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final char[] f35413r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f35414s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final long f35415t;

    private boolean j(int r5) {
        if (1 != ((this.f35415t >> r5) & 1)) goto L6;
        return true;
    L6:
        return false;
    }

    static int k(int r3) {
        return Integer.rotateLeft(r3 * ScatterMapKt.MurmurHashC1, 15) * 461845907;
    }

    @Override // com.google.api.client.repackaged.com.google.common.base.CharMatcher
    public boolean f(char r7) {
        if (r7 != 0) goto L6;
        return this.f35414s;
    L6:
        if (j(r7) == true) goto L8;
        return false;
    L8:
        int r3 = this.f35413r.length - 1;
        int r4 = k(r7) & r3;
        int r5 = r4;
    L9:
        char r6 = this.f35413r[r5];
        if (r6 == 0) goto L11;
        if (r6 == r7) goto L13;
        r5 = (r5 + 1) & r3;
        if (r5 != r4) goto L9;
        return false;
    L13:
        return true;
    L11:
        return false;
    }
}
