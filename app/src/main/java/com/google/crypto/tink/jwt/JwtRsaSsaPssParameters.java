package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtRsaSsaPssParameters extends JwtSignatureParameters {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final BigInteger f39349e = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f39350a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final BigInteger f39351b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final KidStrategy f39352c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Algorithm f39353d;

    @Immutable
    public static final class Algorithm {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Algorithm f39354b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Algorithm f39355c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Algorithm f39356d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39357a;

        static {
            f39354b = new Algorithm("PS256");
            f39355c = new Algorithm("PS384");
            f39356d = new Algorithm("PS512");
        }

        private Algorithm(String r3) {
            this.f39357a = r3;
        }

        public String a() {
            return this.f39357a;
        }

        public String toString() {
            return this.f39357a;
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final BigInteger f39358e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final BigInteger f39359f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Optional f39360a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Optional f39361b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Optional f39362c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        Optional f39363d;

        static {
            BigInteger r3 = BigInteger.valueOf(2);
            f39358e = r3;
            f39359f = r3.pow(256);
        }

        /* synthetic */ Builder(l1 r3) {
            this();
        }

        private void f(BigInteger r3) {
            int r4 = r3.compareTo(JwtRsaSsaPssParameters.f39349e);
            if (r4 == 0) goto L17;
            if (r4 < 0) goto L16;
            if (r3.mod(f39358e).equals(BigInteger.ZERO) == true) goto L14;
            if (r3.compareTo(f39359f) > 0) goto L12;
            return;
        L12:
            throw new InvalidAlgorithmParameterException("Public exponent cannot be larger than 2^256.");
        L14:
            throw new InvalidAlgorithmParameterException("Invalid public exponent");
        L16:
            throw new InvalidAlgorithmParameterException("Public exponent must be at least 65537.");
        }

        public JwtRsaSsaPssParameters a() {
            if (this.f39360a.isPresent() == false) goto L23;
            if (this.f39361b.isPresent() == false) goto L21;
            if (this.f39363d.isPresent() == false) goto L19;
            if (this.f39362c.isPresent() == false) goto L17;
            if (((Integer) this.f39360a.get()).intValue() < 2048) goto L15;
            f((BigInteger) this.f39361b.get());
            return new JwtRsaSsaPssParameters(((Integer) this.f39360a.get()).intValue(), (BigInteger) this.f39361b.get(), (KidStrategy) this.f39362c.get(), (Algorithm) this.f39363d.get(), null);
        L15:
            throw new InvalidAlgorithmParameterException(String.format("Invalid modulus size in bits %d; must be at least 2048 bits", new Object[]{this.f39360a.get()}));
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
            this.f39363d = Optional.of(r3);
            return this;
        }

        public Builder c(KidStrategy r3) {
            this.f39362c = Optional.of(r3);
            return this;
        }

        public Builder d(int r3) {
            this.f39360a = Optional.of(Integer.valueOf(r3));
            return this;
        }

        public Builder e(BigInteger r3) {
            this.f39361b = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39360a = Optional.empty();
            this.f39361b = Optional.of(JwtRsaSsaPssParameters.f39349e);
            this.f39362c = Optional.empty();
            this.f39363d = Optional.empty();
        }
    }

    @Immutable
    public static final class KidStrategy {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final KidStrategy f39364b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KidStrategy f39365c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KidStrategy f39366d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39367a;

        static {
            f39364b = new KidStrategy("BASE64_ENCODED_KEY_ID");
            f39365c = new KidStrategy("IGNORED");
            f39366d = new KidStrategy("CUSTOM");
        }

        private KidStrategy(String r3) {
            this.f39367a = r3;
        }

        public String toString() {
            return this.f39367a;
        }
    }

    static {
        f39349e = BigInteger.valueOf(65537);
    }

    /* synthetic */ JwtRsaSsaPssParameters(int r3, BigInteger r4, KidStrategy r5, Algorithm r6, l1 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.f39352c.equals(KidStrategy.f39364b);
    }

    public Algorithm c() {
        return this.f39353d;
    }

    public KidStrategy d() {
        return this.f39352c;
    }

    public int e() {
        return this.f39350a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof JwtRsaSsaPssParameters) == true) goto L5;
        return false;
    L5:
        JwtRsaSsaPssParameters r5 = (JwtRsaSsaPssParameters) r4;
        if (r5.e() == e()) goto L8;
    L15:
        return false;
    L8:
        if (Objects.equals(r5.f(), f()) == false) goto L15;
        if (r5.f39352c.equals(this.f39352c) == false) goto L15;
        if (r5.f39353d.equals(this.f39353d) == false) goto L15;
        return true;
    }

    public BigInteger f() {
        return this.f39351b;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{JwtRsaSsaPssParameters.class, Integer.valueOf(this.f39350a), this.f39351b, this.f39352c, this.f39353d});
    }

    public String toString() {
        return "JWT RSA SSA PSS Parameters (kidStrategy: " + String.valueOf(this.f39352c) + ", algorithm " + String.valueOf(this.f39353d) + ", publicExponent: " + String.valueOf(this.f39351b) + ", and " + this.f39350a + "-bit modulus)";
    }

    private JwtRsaSsaPssParameters(int r3, BigInteger r4, KidStrategy r5, Algorithm r6) {
        this.f39350a = r3;
        this.f39351b = r4;
        this.f39352c = r5;
        this.f39353d = r6;
    }
}
