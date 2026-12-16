package org.chromium.net.internal.com.google.protobuf;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes7.dex */
public final class zzz extends IOException {
    zzz() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    zzz(long r3, long r4, int r6, Throwable r7) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(r3), Long.valueOf(r4), Integer.valueOf(r6)})), r7);
    }

    zzz(Throwable r3) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", r3);
    }
}
