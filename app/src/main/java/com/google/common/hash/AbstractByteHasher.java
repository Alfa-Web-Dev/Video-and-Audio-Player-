package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractByteHasher extends AbstractHasher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f37407a;

    AbstractByteHasher() {
        this.f37407a = ByteBuffer.allocate(8).order(ByteOrder.LITTLE_ENDIAN);
    }

    private Hasher i(int r3) {
        l(this.f37407a.array(), 0, r3);     // Catch: Throwable -> L5
        Java8Compatibility.a(this.f37407a);
        return this;
    L5:
        th = move-exception;
        Java8Compatibility.a(this.f37407a);
        throw th;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink a(byte r3) {
        return a(r3);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink b(byte[] r3) {
        return b(r3);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink d(byte[] r3, int r4, int r5) {
        return d(r3, r4, r5);
    }

    @Override // com.google.common.hash.AbstractHasher
    public Hasher h(char r3) {
        this.f37407a.putChar(r3);
        return i(2);
    }

    protected abstract void j(byte r3);

    protected void k(byte[] r3) {
        l(r3, 0, r3.length);
    }

    protected void l(byte[] r3, int r4, int r5) {
        int r6 = r4;
    L4:
        if (r6 >= (r4 + r5)) goto L6;
        j(r3[r6]);
        r6 = r6 + 1;
        goto L4
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink putInt(int r3) {
        return putInt(r3);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink putLong(long r3) {
        return putLong(r3);
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher a(byte r3) {
        j(r3);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher b(byte[] r3) {
        Preconditions.t(r3);
        k(r3);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher d(byte[] r3, int r4, int r5) {
        Preconditions.y(r4, r4 + r5, r3.length);
        l(r3, r4, r5);
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher putInt(int r3) {
        this.f37407a.putInt(r3);
        return i(4);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public Hasher putLong(long r3) {
        this.f37407a.putLong(r3);
        return i(8);
    }
}
