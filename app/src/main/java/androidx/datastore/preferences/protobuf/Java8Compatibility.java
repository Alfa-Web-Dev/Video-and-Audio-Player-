package androidx.datastore.preferences.protobuf;

import java.nio.Buffer;

/* JADX INFO: loaded from: classes.dex */
final class Java8Compatibility {
    private Java8Compatibility() {
    }

    static void clear(Buffer r3) {
        r3.clear();
    }

    static void flip(Buffer r3) {
        r3.flip();
    }

    static void limit(Buffer r3, int r4) {
        r3.limit(r4);
    }

    static void mark(Buffer r3) {
        r3.mark();
    }

    static void position(Buffer r3, int r4) {
        r3.position(r4);
    }

    static void reset(Buffer r3) {
        r3.reset();
    }
}
