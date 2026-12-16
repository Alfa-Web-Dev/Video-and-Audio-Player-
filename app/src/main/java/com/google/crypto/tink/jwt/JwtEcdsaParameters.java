package com.google.crypto.tink.jwt;

import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Objects;
import java.util.Optional;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtEcdsaParameters extends JwtSignatureParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KidStrategy f39209a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Algorithm f39210b;

    @Immutable
    public static final class Algorithm {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Algorithm f39211c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Algorithm f39212d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Algorithm f39213e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39214a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ECParameterSpec f39215b;

        static {
            f39211c = new Algorithm("ES256", EllipticCurvesUtil.f39088a);
            f39212d = new Algorithm("ES384", EllipticCurvesUtil.f39089b);
            f39213e = new Algorithm("ES512", EllipticCurvesUtil.f39090c);
        }

        private Algorithm(String r3, ECParameterSpec r4) {
            this.f39214a = r3;
            this.f39215b = r4;
        }

        public ECParameterSpec a() {
            return this.f39215b;
        }

        public String b() {
            return this.f39214a;
        }

        public String toString() {
            return this.f39214a;
        }
    }

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Optional f39216a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Optional f39217b;

        /* synthetic */ Builder(t0 r3) {
            this();
        }

        public JwtEcdsaParameters a() {
            if (this.f39217b.isPresent() == false) goto L11;
            if (this.f39216a.isPresent() == false) goto L9;
            return new JwtEcdsaParameters((KidStrategy) this.f39216a.get(), (Algorithm) this.f39217b.get(), null);
        L9:
            throw new GeneralSecurityException("KidStrategy must be set");
        L11:
            throw new GeneralSecurityException("Algorithm must be set");
        }

        public Builder b(Algorithm r3) {
            this.f39217b = Optional.of(r3);
            return this;
        }

        public Builder c(KidStrategy r3) {
            this.f39216a = Optional.of(r3);
            return this;
        }

        private Builder() {
            this.f39216a = Optional.empty();
            this.f39217b = Optional.empty();
        }
    }

    @Immutable
    public static final class KidStrategy {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final KidStrategy f39218b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KidStrategy f39219c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KidStrategy f39220d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39221a;

        static {
            f39218b = new KidStrategy("BASE64_ENCODED_KEY_ID");
            f39219c = new KidStrategy("IGNORED");
            f39220d = new KidStrategy("CUSTOM");
        }

        private KidStrategy(String r3) {
            this.f39221a = r3;
        }

        public String toString() {
            return this.f39221a;
        }
    }

    /* synthetic */ JwtEcdsaParameters(KidStrategy r3, Algorithm r4, t0 r5) {
        this(r3, r4);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.f39209a.equals(KidStrategy.f39218b);
    }

    public Algorithm c() {
        return this.f39210b;
    }

    public KidStrategy d() {
        return this.f39209a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof JwtEcdsaParameters) == true) goto L5;
        return false;
    L5:
        JwtEcdsaParameters r5 = (JwtEcdsaParameters) r4;
        if (r5.f39209a.equals(this.f39209a) == true) goto L8;
    L11:
        return false;
    L8:
        if (r5.f39210b.equals(this.f39210b) == false) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{JwtEcdsaParameters.class, this.f39209a, this.f39210b});
    }

    public String toString() {
        return "JWT ECDSA Parameters (kidStrategy: " + String.valueOf(this.f39209a) + ", Algorithm " + String.valueOf(this.f39210b) + ")";
    }

    private JwtEcdsaParameters(KidStrategy r3, Algorithm r4) {
        this.f39209a = r3;
        this.f39210b = r4;
    }
}
