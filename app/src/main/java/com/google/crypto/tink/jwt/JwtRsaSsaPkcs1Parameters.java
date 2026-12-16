package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPkcs1Parameters extends JwtSignatureParameters {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f39306e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39307a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f39308b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KidStrategy f39309c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Algorithm f39310d;

    @Immutable
    public static final class Algorithm {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Algorithm f39311b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Algorithm f39312c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Algorithm f39313d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39314a;

        static {
            f39311b = new Algorithm("RS256");
            f39312c = new Algorithm("RS384");
            f39313d = new Algorithm("RS512");
        }

        private Algorithm(String r3) {
            this.f39314a = r3;
        }

        public String a() {
            return this.f39314a;
        }

        public String toString() {
            return this.f39314a;
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final BigInteger f39315e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final BigInteger f39316f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Optional f39317a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Optional f39318b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Optional f39319c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Optional f39320d;

        static {
            BigInteger r3 = BigInteger.valueOf(2);
            f39315e = r3;
            f39316f = r3.pow(256);
        }

        /* synthetic */ Builder(f1 r3) {
            this();
        }

        private void f(BigInteger r3) {
            int r4 = r3.compareTo(JwtRsaSsaPkcs1Parameters.f39306e);
            if (r4 == 0) goto L17;
            if (r4 < 0) goto L16;
            if (r3.mod(f39315e).equals(BigInteger.ZERO) == true) goto L14;
            if (r3.compareTo(f39316f) > 0) goto L12;
            return;
        L12:
            throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
        L14:
            throw new InvalidAlgorithmParameterException("Invalid public exponent");
        L16:
            throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
        }

        public JwtRsaSsaPkcs1Parameters a() {
            if (this.f39317a.isPresent() == false) goto L23;
            if (this.f39318b.isPresent() == false) goto L21;
            if (this.f39320d.isPresent() == false) goto L19;
            if (this.f39319c.isPresent() == false) goto L17;
            if (((Integer) this.f39317a.get()).intValue() < 2048) goto L15;
            f((BigInteger) this.f39318b.get());
            return new JwtRsaSsaPkcs1Parameters(((Integer) this.f39317a.get()).intValue(), (BigInteger) this.f39318b.get(), (KidStrategy) this.f39319c.get(), (Algorithm) this.f39320d.get(), null);
        L15:
            throw new InvalidAlgorithmParameterException(String.format("Invalid modulus size in bits %d; must be at least 2048 bits", new Object[]{this.f39317a.get()}));
        L17:
            throw new GeneralSecurityException("KidStrategy must be set");
        L19:
            throw new GeneralSecurityException("Algorithm must be set");
        L21:
            throw new GeneralSecurityException("publicExponent is not set");
        L23:
            throw new GeneralSecurityException("key size is not set");
        }

        public Builder b(Algorithm r3) {
            this.f39320d = Optional.of(r3);
            return this;
        }

        public Builder c(KidStrategy r3) {
            this.f39319c = Optional.of(r3);
            return this;
        }

        public Builder d(int r3) {
            this.f39317a = Optional.of(Integer.valueOf(r3));
            return this;
        }

        public Builder e(BigInteger r3) {
            this.f39318b = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39317a = Optional.empty();
            this.f39318b = Optional.of(JwtRsaSsaPkcs1Parameters.f39306e);
            this.f39319c = Optional.empty();
            this.f39320d = Optional.empty();
        }
    }

    @Immutable
    public static final class KidStrategy {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final KidStrategy f39321b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KidStrategy f39322c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KidStrategy f39323d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39324a;

        static {
            f39321b = new KidStrategy("BASE64_ENCODED_KEY_ID");
            f39322c = new KidStrategy("IGNORED");
            f39323d = new KidStrategy("CUSTOM");
        }

        private KidStrategy(String r3) {
            this.f39324a = r3;
        }

        public String toString() {
            return this.f39324a;
        }
    }

    static {
        f39306e = BigInteger.valueOf(65537);
    }

    /* synthetic */ JwtRsaSsaPkcs1Parameters(int r3, BigInteger r4, KidStrategy r5, Algorithm r6, f1 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.f39309c.equals(KidStrategy.f39321b);
    }

    public Algorithm c() {
        return this.f39310d;
    }

    public KidStrategy d() {
        return this.f39309c;
    }

    public int e() {
        return this.f39307a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof JwtRsaSsaPkcs1Parameters) == true) goto L5;
        return false;
    L5:
        JwtRsaSsaPkcs1Parameters r5 = (JwtRsaSsaPkcs1Parameters) r4;
        if (r5.e() == e()) goto L8;
    L15:
        return false;
    L8:
        if (Objects.equals(r5.f(), f()) == false) goto L15;
        if (r5.f39309c.equals(this.f39309c) == false) goto L15;
        if (r5.f39310d.equals(this.f39310d) == false) goto L15;
        return true;
    }

    public BigInteger f() {
        return this.f39308b;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{JwtRsaSsaPkcs1Parameters.class, Integer.valueOf(this.f39307a), this.f39308b, this.f39309c, this.f39310d});
    }

    public String toString() {
        return "JWT RSA SSA PKCS1 Parameters (kidStrategy: " + String.valueOf(this.f39309c) + ", algorithm " + String.valueOf(this.f39310d) + ", publicExponent: " + String.valueOf(this.f39308b) + ", and " + this.f39307a + "-bit modulus)";
    }

    private JwtRsaSsaPkcs1Parameters(int r3, BigInteger r4, KidStrategy r5, Algorithm r6) {
        this.f39307a = r3;
        this.f39308b = r4;
        this.f39309c = r5;
        this.f39310d = r6;
    }
}
