package com.google.common.hash;

import com.google.common.base.Preconditions;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
abstract class AbstractStreamingHasher extends AbstractHasher {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ByteBuffer f37413a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37414b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f37415c;

    protected AbstractStreamingHasher(int r3) {
        this(r3, r3);
    }

    private void j() {
        Java8Compatibility.b(this.f37413a);
    L4:
        if (this.f37413a.remaining() < this.f37415c) goto L6;
        l(this.f37413a);
        goto L4
    L6:
        this.f37413a.compact();
    }

    private void k() {
        if (this.f37413a.remaining() >= 8) goto L6;
        j();
        return;
    }

    private Hasher n(ByteBuffer r5) {
        if (r5.remaining() > this.f37413a.remaining()) goto L6;
        this.f37413a.put(r5);
        k();
        return this;
    L6:
        int r3 = this.f37414b - this.f37413a.position();
        int r4 = 0;
    L7:
        if (r4 >= r3) goto L9;
        this.f37413a.put(r5.get());
        r4 = r4 + 1;
        goto L7
    L9:
        j();
    L11:
        if (r5.remaining() < this.f37415c) goto L13;
        l(r5);
        goto L11
    L13:
        this.f37413a.put(r5);
        return this;
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink a(byte r3) {
        return a(r3);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink d(byte[] r3, int r4, int r5) {
        return d(r3, r4, r5);
    }

    @Override // com.google.common.hash.Hasher
    public final HashCode f() {
        j();
        Java8Compatibility.b(this.f37413a);
        if (this.f37413a.remaining() <= 0) goto L6;
        m(this.f37413a);
        ByteBuffer r3 = this.f37413a;
        Java8Compatibility.d(r3, r3.limit());
    L6:
        return i();
    }

    @Override // com.google.common.hash.AbstractHasher
    public final Hasher h(char r3) {
        this.f37413a.putChar(r3);
        k();
        return this;
    }

    protected abstract HashCode i();

    protected abstract void l(ByteBuffer r3);

    protected void m(ByteBuffer r3) {
        Java8Compatibility.d(r3, r3.limit());
        Java8Compatibility.c(r3, this.f37415c + 7);
    L3:
        int r4 = r3.position();
        int r5 = this.f37415c;
        if (r4 >= r5) goto L6;
        r3.putLong(0);
        goto L3
    L6:
        Java8Compatibility.c(r3, r5);
        Java8Compatibility.b(r3);
        l(r3);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink putInt(int r3) {
        return putInt(r3);
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public /* bridge */ /* synthetic */ PrimitiveSink putLong(long r3) {
        return putLong(r3);
    }

    protected AbstractStreamingHasher(int r3, int r4) {
        if ((r4 % r3) != 0) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.d(r5);
        this.f37413a = ByteBuffer.allocate(r4 + 7).order(ByteOrder.LITTLE_ENDIAN);
        this.f37414b = r4;
        this.f37415c = r3;
        return;
    L5:
        r5 = false;
        goto L6
    }

    @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher a(byte r3) {
        this.f37413a.put(r3);
        k();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher d(byte[] r3, int r4, int r5) {
        return n(ByteBuffer.wrap(r3, r4, r5).order(ByteOrder.LITTLE_ENDIAN));
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher putInt(int r3) {
        this.f37413a.putInt(r3);
        k();
        return this;
    }

    @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
    public final Hasher putLong(long r3) {
        this.f37413a.putLong(r3);
        k();
        return this;
    }
}
