package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractHasher implements Hasher {
    AbstractHasher() {
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink b(byte[] r3) {
        return b(r3);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink c(CharSequence r3) {
        return c(r3);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink d(byte[] r3, int r4, int r5) {
        return d(r3, r4, r5);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink e(CharSequence r3, Charset r4) {
        return e(r3, r4);
    }

    @Override // com.google.common.hash.Hasher
    public Hasher g(Object r3, Funnel r4) {
        r4.l(r3, this);
        return this;
    }

    public Hasher h(char r3) {
        a((byte) r3);
        a((byte) (r3 >>> '\b'));
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink putInt(int r3) {
        return putInt(r3);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink putLong(long r3) {
        return putLong(r3);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher b(byte[] r3) {
        return d(r3, 0, r3.length);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher c(CharSequence r4) {
        int r3 = r4.length();
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L5;
        h(r4.charAt(r5));
        r5 = r5 + 1;
        goto L3
    L5:
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher d(byte[] r3, int r4, int r5) {
        Preconditions.y(r4, r4 + r5, r3.length);
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        a(r3[r4 + r6]);
        r6 = r6 + 1;
        goto L3
    L5:
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher e(CharSequence r3, Charset r4) {
        return b(r3.toString().getBytes(r4));
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher putInt(int r3) {
        a((byte) r3);
        a((byte) (r3 >>> 8));
        a((byte) (r3 >>> 16));
        a((byte) (r3 >>> 24));
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher putLong(long r4) {
        int r3 = 0;
    L4:
        if (r3 >= 64) goto L6;
        a((byte) (r4 >>> r3));
        r3 = r3 + 8;
        goto L4
    L6:
        return this;
    }
}
