package com.google.common.hash;

import com.google.common.annotations.Beta;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
@Beta
@ElementTypesAreNonnullByDefault
public interface Hasher extends PrimitiveSink {
    @Override // com.google.common.hash.PrimitiveSink
    Hasher a(byte r3);

    @Override // com.google.common.hash.PrimitiveSink
    /* bridge */ /* synthetic */ default PrimitiveSink a(byte r3) {
        return a(r3);
    }

    @Override // com.google.common.hash.PrimitiveSink
    Hasher b(byte[] r3);

    @Override // com.google.common.hash.PrimitiveSink
    /* bridge */ /* synthetic */ default PrimitiveSink b(byte[] r3) {
        return b(r3);
    }

    @Override // com.google.common.hash.PrimitiveSink
    Hasher c(CharSequence r3);

    @Override // com.google.common.hash.PrimitiveSink
    /* bridge */ /* synthetic */ default PrimitiveSink c(CharSequence r3) {
        return c(r3);
    }

    @Override // com.google.common.hash.PrimitiveSink
    Hasher d(byte[] r3, int r4, int r5);

    @Override // com.google.common.hash.PrimitiveSink
    /* bridge */ /* synthetic */ default PrimitiveSink d(byte[] r3, int r4, int r5) {
        return d(r3, r4, r5);
    }

    @Override // com.google.common.hash.PrimitiveSink
    Hasher e(CharSequence r3, Charset r4);

    @Override // com.google.common.hash.PrimitiveSink
    /* bridge */ /* synthetic */ default PrimitiveSink e(CharSequence r3, Charset r4) {
        return e(r3, r4);
    }

    HashCode f();

    Hasher g(Object r3, Funnel r4);

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putInt(int r3);

    @Override // com.google.common.hash.PrimitiveSink
    /* bridge */ /* synthetic */ default PrimitiveSink putInt(int r3) {
        return putInt(r3);
    }

    @Override // com.google.common.hash.PrimitiveSink
    Hasher putLong(long r3);

    @Override // com.google.common.hash.PrimitiveSink
    /* bridge */ /* synthetic */ default PrimitiveSink putLong(long r3) {
        return putLong(r3);
    }
}
