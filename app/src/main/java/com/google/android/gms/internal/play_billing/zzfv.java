package com.google.android.gms.internal.play_billing;

import java.io.IOException;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class zzfv extends IOException {
    zzfv() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    zzfv(long r3, long r4, int r6, Throwable r7) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.format(Locale.US, "Pos: %d, limit: %d, len: %d", new Object[]{Long.valueOf(r3), Long.valueOf(r4), Integer.valueOf(r6)})), r7);
    }

    zzfv(Throwable r3) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", r3);
    }
}
