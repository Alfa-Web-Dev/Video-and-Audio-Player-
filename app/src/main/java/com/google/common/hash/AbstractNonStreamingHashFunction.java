package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@ElementTypesAreNonnullByDefault
abstract class AbstractNonStreamingHashFunction extends AbstractHashFunction {

    private final class BufferingHasher extends AbstractHasher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final ExposedByteArrayOutputStream f37411a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AbstractNonStreamingHashFunction f37412b;

        BufferingHasher(AbstractNonStreamingHashFunction r3, int r4) {
            this.f37412b = r3;
            this.f37411a = new ExposedByteArrayOutputStream(r4);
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
        public HashCode f() {
            return this.f37412b.b(this.f37411a.d(), 0, this.f37411a.h());
        }

        @Override // com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher a(byte r3) {
            this.f37411a.write(r3);
            return this;
        }

        @Override // com.google.common.hash.AbstractHasher, com.google.common.hash.Hasher, com.google.common.hash.PrimitiveSink
        public Hasher d(byte[] r3, int r4, int r5) {
            this.f37411a.write(r3, r4, r5);
            return this;
        }
    }

    private static final class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        ExposedByteArrayOutputStream(int r3) {
            super(r3);
        }

        byte[] d() {
            return ((ByteArrayOutputStream) this).buf;
        }

        int h() {
            return ((ByteArrayOutputStream) this).count;
        }
    }

    AbstractNonStreamingHashFunction() {
    }

    public abstract HashCode b(byte[] r3, int r4, int r5);

    public Hasher c(int r3) {
        if (r3 < 0) goto L4;
        boolean r4 = true;
    L5:
        Preconditions.d(r4);
        return new BufferingHasher(this, r3);
    L4:
        r4 = false;
        goto L5
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher g() {
        return c(32);
    }
}
