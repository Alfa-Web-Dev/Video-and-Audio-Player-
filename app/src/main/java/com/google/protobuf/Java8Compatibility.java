package com.google.protobuf;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
final class Java8Compatibility {
    static void a(Buffer r3) {
        r3.clear();
    }

    static void b(Buffer r3, int r4) {
        r3.limit(r4);
    }

    static void c(Buffer r3) {
        r3.mark();
    }

    static void d(Buffer r3, int r4) {
        r3.position(r4);
    }

    static void e(Buffer r3) {
        r3.reset();
    }
}
