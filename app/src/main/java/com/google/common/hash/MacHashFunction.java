package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.security.InvalidKeyException;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class MacHashFunction extends AbstractHashFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Mac f37482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Key f37483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f37484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f37485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f37486e;

    /* JADX INFO: renamed from: com.google.common.hash.MacHashFunction$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class MacHasher extends AbstractByteHasher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Mac f37487b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f37488c;

        /* synthetic */ MacHasher(Mac r3, AnonymousClass1 r4) {
            this(r3);
        }

        private void m() {
            Preconditions.A(!this.f37488c, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.Hasher
        public HashCode f() {
            m();
            this.f37488c = true;
            return HashCode.k(this.f37487b.doFinal());
        }

        @Override // com.google.common.hash.AbstractByteHasher
        protected void j(byte r3) {
            m();
            this.f37487b.update(r3);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        protected void k(byte[] r3) {
            m();
            this.f37487b.update(r3);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        protected void l(byte[] r3, int r4, int r5) {
            m();
            this.f37487b.update(r3, r4, r5);
        }

        private MacHasher(Mac r3) {
            this.f37487b = r3;
        }
    }

    private static Mac b(String r3, Key r4) {
        Mac r5 = Mac.getInstance(r3);     // Catch: InvalidKeyException -> L4 NoSuchAlgorithmException -> L7
        r5.init(r4);     // Catch: InvalidKeyException -> L4 NoSuchAlgorithmException -> L7
        return r5;
    L4:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L7:
        e = move-exception;
        throw new IllegalStateException(e);
    }

    @Override // com.google.common.hash.HashFunction
    public int d() {
        return this.f37485d;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher g() {
        AnonymousClass1 r3 = null;
        if (this.f37486e == false) goto L7;
        return new MacHasher((Mac) this.f37482a.clone(), r3);
    L7:
        return new MacHasher(b(this.f37482a.getAlgorithm(), this.f37483b), r3);
    }

    public String toString() {
        return this.f37484c;
    }
}
