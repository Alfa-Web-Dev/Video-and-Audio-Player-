package com.inmobi.media;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes5.dex */
public abstract class Ef {
    public static final Df a(byte r3) {
        if (r3 != 1) goto L7;
        return Df.f46437a;
    L7:
        if (r3 != 2) goto L11;
        return Df.f46439c;
    L11:
        if (r3 != 3) goto L15;
        return Df.f46438b;
    L15:
        if (r3 != 4) goto L19;
        return Df.f46440d;
    L19:
        return Df.f46437a;
    }

    public static final boolean b(Df r3) {
        Intrinsics.h(r3, "<this>");
        if (r3 != Df.f46438b) goto L5;
        return true;
    L5:
        if (r3 == Df.f46440d) goto L11;
        return false;
    L11:
        return true;
    }

    public static final int a(Df r3) {
        Intrinsics.h(r3, "<this>");
        int r4 = r3.ordinal();
        if (r4 != 0) goto L5;
        return 0;
    L5:
        if (r4 != 1) goto L7;
        return 90;
    L7:
        if (r4 != 2) goto L9;
        return 180;
    L9:
        if (r4 != 3) goto L13;
        return 270;
    L13:
        throw new NoWhenBranchMatchedException();
    }
}
