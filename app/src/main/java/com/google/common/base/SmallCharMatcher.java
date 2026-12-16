package com.google.common.base;

import androidx.collection.ScatterMapKt;
import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class SmallCharMatcher extends CharMatcher.NamedFastMatcher {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final char[] f35766b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f35767c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f35768d;

    private boolean x(int r5) {
        if (1 != ((this.f35768d >> r5) & 1)) goto L6;
        return true;
    L6:
        return false;
    }

    static int y(int r3) {
        return Integer.rotateLeft(r3 * ScatterMapKt.MurmurHashC1, 15) * 461845907;
    }

    @Override // com.google.common.base.CharMatcher
    public boolean o(char r7) {
        if (r7 != 0) goto L6;
        return this.f35767c;
    L6:
        if (x(r7) == true) goto L8;
        return false;
    L8:
        int r3 = this.f35766b.length - 1;
        int r4 = y(r7) & r3;
        int r5 = r4;
    L9:
        char r6 = this.f35766b[r5];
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
