package com.google.android.gms.internal.cast;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public final class zzrs extends IOException {
    zzrs() {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.");
    }

    zzrs(String r3, Throwable r4) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.: ".concat(String.valueOf(r3)), r4);
    }

    zzrs(Throwable r3) {
        super("CodedOutputStream was writing to a flat byte array and ran out of space.", r3);
    }
}
