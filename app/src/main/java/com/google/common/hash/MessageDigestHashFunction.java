package com.google.common.hash;

import com.google.common.base.Preconditions;
import com.google.errorprone.annotations.Immutable;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.security.MessageDigest;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@ElementTypesAreNonnullByDefault
final class MessageDigestHashFunction extends AbstractHashFunction implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MessageDigest f37489a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f37490b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f37491c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f37492d;

    /* JADX INFO: renamed from: com.google.common.hash.MessageDigestHashFunction$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static final class MessageDigestHasher extends AbstractByteHasher {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final MessageDigest f37493b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f37494c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f37495d;

        /* synthetic */ MessageDigestHasher(MessageDigest r3, int r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private void m() {
            Preconditions.A(!this.f37495d, "Cannot re-use a Hasher after calling hash() on it");
        }

        @Override // com.google.common.hash.Hasher
        public HashCode f() {
            m();
            this.f37495d = true;
            if (this.f37494c != this.f37493b.getDigestLength()) goto L7;
            return HashCode.k(this.f37493b.digest());
        L7:
            return HashCode.k(Arrays.copyOf(this.f37493b.digest(), this.f37494c));
        }

        @Override // com.google.common.hash.AbstractByteHasher
        protected void j(byte r3) {
            m();
            this.f37493b.update(r3);
        }

        @Override // com.google.common.hash.AbstractByteHasher
        protected void l(byte[] r3, int r4, int r5) {
            m();
            this.f37493b.update(r3, r4, r5);
        }

        private MessageDigestHasher(MessageDigest r3, int r4) {
            this.f37493b = r3;
            this.f37494c = r4;
        }
    }

    private static final class SerializedForm implements Serializable {
        private static final long serialVersionUID = 0;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f37496a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f37497b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final String f37498c;

        /* synthetic */ SerializedForm(String r3, int r4, String r5, AnonymousClass1 r6) {
            this(r3, r4, r5);
        }

        private Object readResolve() {
            return new MessageDigestHashFunction(this.f37496a, this.f37497b, this.f37498c);
        }

        private SerializedForm(String r3, int r4, String r5) {
            this.f37496a = r3;
            this.f37497b = r4;
            this.f37498c = r5;
        }
    }

    MessageDigestHashFunction(String r3, String r4) {
        MessageDigest r5 = b(r3);
        this.f37489a = r5;
        this.f37490b = r5.getDigestLength();
        this.f37492d = (String) Preconditions.t(r4);
        this.f37491c = c(r5);
    }

    private static MessageDigest b(String r3) {
        return MessageDigest.getInstance(r3);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    private static boolean c(MessageDigest r3) {
        r3.clone();     // Catch: CloneNotSupportedException -> L5
        return true;
    L5:
        return false;
    }

    private void readObject(ObjectInputStream r3) throws InvalidObjectException {
        throw new InvalidObjectException("Use SerializedForm");
    }

    @Override // com.google.common.hash.HashFunction
    public int d() {
        return this.f37490b * 8;
    }

    @Override // com.google.common.hash.HashFunction
    public Hasher g() {
        AnonymousClass1 r3 = null;
        if (this.f37491c == false) goto L7;
        return new MessageDigestHasher((MessageDigest) this.f37489a.clone(), this.f37490b, r3);
    L7:
        return new MessageDigestHasher(b(this.f37489a.getAlgorithm()), this.f37490b, r3);
    }

    public String toString() {
        return this.f37492d;
    }

    Object writeReplace() {
        return new SerializedForm(this.f37489a.getAlgorithm(), this.f37490b, this.f37492d, null);
    }

    MessageDigestHashFunction(String r3, int r4, String r5) {
        this.f37492d = (String) Preconditions.t(r5);
        MessageDigest r6 = b(r3);
        this.f37489a = r6;
        int r7 = r6.getDigestLength();
        if (r4 < 4) goto L6;
        if (r4 > r7) goto L6;
        boolean r8 = true;
    L7:
        Preconditions.h(r8, "bytes (%s) must be >= 4 and < %s", r4, r7);
        this.f37490b = r4;
        this.f37491c = c(r6);
        return;
    L6:
        r8 = false;
        goto L7
    }
}
