package com.google.crypto.tink.prf;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class HmacPrfParameters extends PrfParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39648a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashType f39649b;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f39650a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HashType f39651b;

        /* synthetic */ Builder(k r3) {
            this();
        }

        public HmacPrfParameters a() {
            Integer r3 = this.f39650a;
            if (r3 == null) goto L11;
            if (this.f39651b == null) goto L9;
            return new HmacPrfParameters(r3.intValue(), this.f39651b, null);
        L9:
            throw new GeneralSecurityException("hash type is not set");
        L11:
            throw new GeneralSecurityException("key size is not set");
        }

        public Builder b(HashType r3) {
            this.f39651b = r3;
            return this;
        }

        public Builder c(int r3) {
            if (r3 < 16) goto L7;
            this.f39650a = Integer.valueOf(r3);
            return this;
        L7:
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 128-bit or larger are supported", new Object[]{Integer.valueOf(r3 * 8)}));
        }

        private Builder() {
            this.f39650a = null;
            this.f39651b = null;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f39652b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f39653c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f39654d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final HashType f39655e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final HashType f39656f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39657a;

        static {
            f39652b = new HashType("SHA1");
            f39653c = new HashType("SHA224");
            f39654d = new HashType("SHA256");
            f39655e = new HashType("SHA384");
            f39656f = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f39657a = r3;
        }

        public String toString() {
            return this.f39657a;
        }
    }

    /* synthetic */ HmacPrfParameters(int r3, HashType r4, k r5) {
        this(r3, r4);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return false;
    }

    public HashType c() {
        return this.f39649b;
    }

    public int d() {
        return this.f39648a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof HmacPrfParameters) == true) goto L5;
        return false;
    L5:
        HmacPrfParameters r5 = (HmacPrfParameters) r4;
        if (r5.d() == d()) goto L8;
    L11:
        return false;
    L8:
        if (r5.c() != c()) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{HmacPrfParameters.class, Integer.valueOf(this.f39648a), this.f39649b});
    }

    public String toString() {
        return "HMAC PRF Parameters (hashType: " + String.valueOf(this.f39649b) + " and " + this.f39648a + "-byte key)";
    }

    private HmacPrfParameters(int r3, HashType r4) {
        this.f39648a = r3;
        this.f39649b = r4;
    }
}
