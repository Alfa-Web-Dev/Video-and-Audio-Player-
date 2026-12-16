package com.google.crypto.tink.jwt;

import com.google.errorprone.annotations.Immutable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class JwtMlDsaParameters extends JwtSignatureParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final KidStrategy f39277a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Algorithm f39278b;

    @Immutable
    public static final class Algorithm {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Algorithm f39279b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Algorithm f39280c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Algorithm f39281d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39282a;

        static {
            f39279b = new Algorithm("ML-DSA-44");
            f39280c = new Algorithm("ML-DSA-65");
            f39281d = new Algorithm("ML-DSA-87");
        }

        private Algorithm(String r3) {
            this.f39282a = r3;
        }

        public String a() {
            return this.f39282a;
        }

        public String toString() {
            return this.f39282a;
        }
    }

    @Immutable
    public static final class KidStrategy {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final KidStrategy f39283b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final KidStrategy f39284c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final KidStrategy f39285d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f39286a;

        static {
            f39283b = new KidStrategy("BASE64_ENCODED_KEY_ID");
            f39284c = new KidStrategy("IGNORED");
            f39285d = new KidStrategy("CUSTOM");
        }

        private KidStrategy(String r3) {
            this.f39286a = r3;
        }

        public String toString() {
            return this.f39286a;
        }
    }

    private JwtMlDsaParameters(KidStrategy r3, Algorithm r4) {
        this.f39277a = r3;
        this.f39278b = r4;
    }

    public static JwtMlDsaParameters b(KidStrategy r3, Algorithm r4) {
        return new JwtMlDsaParameters(r3, r4);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        return this.f39277a.equals(KidStrategy.f39283b);
    }

    public Algorithm c() {
        return this.f39278b;
    }

    public KidStrategy d() {
        return this.f39277a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof JwtMlDsaParameters) == true) goto L5;
        return false;
    L5:
        JwtMlDsaParameters r5 = (JwtMlDsaParameters) r4;
        if (r5.f39277a.equals(this.f39277a) == true) goto L8;
    L11:
        return false;
    L8:
        if (r5.f39278b.equals(this.f39278b) == false) goto L11;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{JwtMlDsaParameters.class, this.f39277a, this.f39278b});
    }

    public String toString() {
        return "JWT ML-DSA Parameters (kidStrategy: " + String.valueOf(this.f39277a) + ", Algorithm " + String.valueOf(this.f39278b) + ")";
    }
}
