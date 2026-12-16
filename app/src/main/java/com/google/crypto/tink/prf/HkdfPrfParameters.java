package com.google.crypto.tink.prf;

import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class HkdfPrfParameters extends PrfParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashType f39628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f39629c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f39630a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HashType f39631b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Bytes f39632c;

        /* synthetic */ Builder(g r3) {
            this();
        }

        public HkdfPrfParameters a() {
            Integer r3 = this.f39630a;
            if (r3 == null) goto L11;
            if (this.f39631b == null) goto L9;
            return new HkdfPrfParameters(r3.intValue(), this.f39631b, this.f39632c, null);
        L9:
            throw new GeneralSecurityException("hash type is not set");
        L11:
            throw new GeneralSecurityException("key size is not set");
        }

        public Builder b(HashType r3) {
            this.f39631b = r3;
            return this;
        }

        public Builder c(int r3) {
            if (r3 < 16) goto L7;
            this.f39630a = Integer.valueOf(r3);
            return this;
        L7:
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit or larger are supported", new Object[]{Integer.valueOf(r3 * 8)}));
        }

        public Builder d(Bytes r3) {
            if (r3.c() != 0) goto L6;
            this.f39632c = null;
            return this;
        L6:
            this.f39632c = r3;
            return this;
        }

        private Builder() {
            this.f39630a = null;
            this.f39631b = null;
            this.f39632c = null;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f39633b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f39634c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f39635d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final HashType f39636e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final HashType f39637f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39638a;

        static {
            f39633b = new HashType("SHA1");
            f39634c = new HashType("SHA224");
            f39635d = new HashType("SHA256");
            f39636e = new HashType("SHA384");
            f39637f = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f39638a = r3;
        }

        public String toString() {
            return this.f39638a;
        }
    }

    /* synthetic */ HkdfPrfParameters(int r3, HashType r4, Bytes r5, g r6) {
        this(r3, r4, r5);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return false;
    }

    public HashType c() {
        return this.f39628b;
    }

    public int d() {
        return this.f39627a;
    }

    public Bytes e() {
        return this.f39629c;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof HkdfPrfParameters) == true) goto L5;
        return false;
    L5:
        HkdfPrfParameters r5 = (HkdfPrfParameters) r4;
        if (r5.d() == d()) goto L8;
    L13:
        return false;
    L8:
        if (r5.c() != c()) goto L13;
        if (Objects.equals(r5.e(), e()) == false) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{HkdfPrfParameters.class, Integer.valueOf(this.f39627a), this.f39628b, this.f39629c});
    }

    public String toString() {
        return "HKDF PRF Parameters (hashType: " + String.valueOf(this.f39628b) + ", salt: " + String.valueOf(this.f39629c) + ", and " + this.f39627a + "-byte key)";
    }

    private HkdfPrfParameters(int r3, HashType r4, Bytes r5) {
        this.f39627a = r3;
        this.f39628b = r4;
        this.f39629c = r5;
    }
}
