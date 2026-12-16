package com.google.common.io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.nio.Buffer;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
@J2ktIncompatible
@GwtIncompatible
final class Java8Compatibility {
    static void a(Buffer r3) {
        r3.clear();
    }

    static void b(Buffer r3) {
        r3.flip();
    }

    static void c(Buffer r3, int r4) {
        r3.limit(r4);
    }

    static void d(Buffer r3, int r4) {
        r3.position(r4);
    }
}
