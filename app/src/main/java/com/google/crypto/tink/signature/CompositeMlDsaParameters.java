package com.google.crypto.tink.signature;

import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class CompositeMlDsaParameters extends SignatureParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MlDsaInstance f40798a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ClassicalAlgorithm f40799b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Variant f40800c;

    public static final class Builder {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private static final List f40801d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final List f40802e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private static final List f40803f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MlDsaInstance f40804a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ClassicalAlgorithm f40805b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Variant f40806c;

        static {
            ClassicalAlgorithm r3 = ClassicalAlgorithm.f40807b;
            ClassicalAlgorithm r4 = ClassicalAlgorithm.f40811f;
            ClassicalAlgorithm r5 = ClassicalAlgorithm.f40814i;
            ClassicalAlgorithm r6 = ClassicalAlgorithm.f40808c;
            f40801d = Arrays.asList(new ClassicalAlgorithm[]{r3, r4, r5, r6});
            ClassicalAlgorithm r7 = ClassicalAlgorithm.f40809d;
            ClassicalAlgorithm r8 = ClassicalAlgorithm.f40812g;
            ClassicalAlgorithm r9 = ClassicalAlgorithm.f40813h;
            f40802e = Arrays.asList(new ClassicalAlgorithm[]{r3, r6, r7, r8, r9, ClassicalAlgorithm.f40815j, ClassicalAlgorithm.f40816k});
            f40803f = Arrays.asList(new ClassicalAlgorithm[]{r7, ClassicalAlgorithm.f40810e, r8, r9});
        }

        /* synthetic */ Builder(a r3) {
            this();
        }

        public CompositeMlDsaParameters a() {
            MlDsaInstance r3 = this.f40804a;
            if (r3 == null) goto L43;
            ClassicalAlgorithm r4 = this.f40805b;
            if (r4 == null) goto L41;
            if (this.f40806c == null) goto L39;
            MlDsaInstance r5 = MlDsaInstance.f40818b;
            if (r3 == r5) goto L11;
        L15:
            MlDsaInstance r6 = this.f40804a;
            MlDsaInstance r7 = MlDsaInstance.f40819c;
            if (r6 == r7) goto L18;
        L22:
            MlDsaInstance r8 = this.f40804a;
            MlDsaInstance r9 = MlDsaInstance.f40820d;
            if (r8 == r9) goto L25;
        L29:
            MlDsaInstance r10 = this.f40804a;
            if (r10 == r5) goto L37;
            if (r10 == r7) goto L37;
            if (r10 == r9) goto L37;
            throw new GeneralSecurityException("Unknown ML-DSA instance: " + String.valueOf(this.f40804a));
        L37:
            return new CompositeMlDsaParameters(r10, this.f40805b, this.f40806c, null);
        L25:
            if (f40803f.contains(this.f40805b) == true) goto L29;
            throw new GeneralSecurityException("ML-DSA-87 is not compatible with the provided classical algorithm " + String.valueOf(this.f40805b));
        L18:
            if (f40802e.contains(this.f40805b) == true) goto L22;
            throw new GeneralSecurityException("ML-DSA-65 is not compatible with the provided classical algorithm " + String.valueOf(this.f40805b));
        L11:
            if (f40801d.contains(r4) == true) goto L15;
            throw new GeneralSecurityException("ML-DSA-44 is not compatible with the provided classical algorithm " + String.valueOf(this.f40805b));
        L39:
            throw new GeneralSecurityException("Variant is not set");
        L41:
            throw new GeneralSecurityException("Classical algorithm is not set");
        L43:
            throw new GeneralSecurityException("ML-DSA instance is not set");
        }

        public Builder b(ClassicalAlgorithm r3) {
            this.f40805b = r3;
            return this;
        }

        public Builder c(MlDsaInstance r3) {
            this.f40804a = r3;
            return this;
        }

        public Builder d(Variant r3) {
            this.f40806c = r3;
            return this;
        }

        private Builder() {
            this.f40804a = null;
            this.f40805b = null;
            this.f40806c = Variant.f40823c;
        }
    }

    @Immutable
    public static final class ClassicalAlgorithm {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final ClassicalAlgorithm f40807b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final ClassicalAlgorithm f40808c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final ClassicalAlgorithm f40809d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final ClassicalAlgorithm f40810e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final ClassicalAlgorithm f40811f = null;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public static final ClassicalAlgorithm f40812g = null;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final ClassicalAlgorithm f40813h = null;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public static final ClassicalAlgorithm f40814i = null;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public static final ClassicalAlgorithm f40815j = null;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        public static final ClassicalAlgorithm f40816k = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40817a;

        static {
            f40807b = new ClassicalAlgorithm("ED25519");
            f40808c = new ClassicalAlgorithm("ECDSA_P256");
            f40809d = new ClassicalAlgorithm("ECDSA_P384");
            f40810e = new ClassicalAlgorithm("ECDSA_P521");
            f40811f = new ClassicalAlgorithm("RSA2048_PSS");
            f40812g = new ClassicalAlgorithm("RSA3072_PSS");
            f40813h = new ClassicalAlgorithm("RSA4096_PSS");
            f40814i = new ClassicalAlgorithm("RSA2048_PKCS1");
            f40815j = new ClassicalAlgorithm("RSA3072_PKCS1");
            f40816k = new ClassicalAlgorithm("RSA4096_PKCS1");
        }

        private ClassicalAlgorithm(String r3) {
            this.f40817a = r3;
        }

        public String toString() {
            return this.f40817a;
        }
    }

    @Immutable
    public static final class MlDsaInstance {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final MlDsaInstance f40818b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final MlDsaInstance f40819c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final MlDsaInstance f40820d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40821a;

        static {
            f40818b = new MlDsaInstance("ML_DSA_44");
            f40819c = new MlDsaInstance("ML_DSA_65");
            f40820d = new MlDsaInstance("ML_DSA_87");
        }

        private MlDsaInstance(String r3) {
            this.f40821a = r3;
        }

        public String toString() {
            return this.f40821a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f40822b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f40823c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40824a;

        static {
            f40822b = new Variant("TINK");
            f40823c = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f40824a = r3;
        }

        public String toString() {
            return this.f40824a;
        }
    }

    /* synthetic */ CompositeMlDsaParameters(MlDsaInstance r3, ClassicalAlgorithm r4, Variant r5, a r6) {
        this(r3, r4, r5);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f40800c == Variant.f40823c) goto L6;
        return true;
    L6:
        return false;
    }

    public ClassicalAlgorithm c() {
        return this.f40799b;
    }

    public MlDsaInstance d() {
        return this.f40798a;
    }

    public Variant e() {
        return this.f40800c;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof CompositeMlDsaParameters) == true) goto L5;
        return false;
    L5:
        CompositeMlDsaParameters r5 = (CompositeMlDsaParameters) r4;
        if (r5.d() == d()) goto L8;
    L13:
        return false;
    L8:
        if (r5.c() != c()) goto L13;
        if (r5.e() != e()) goto L13;
        return true;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{CompositeMlDsaParameters.class, this.f40798a, this.f40799b, this.f40800c});
    }

    public String toString() {
        return "Composite ML-DSA Parameters (ML-DSA instance: " + String.valueOf(this.f40798a) + ", classical algorithm: " + String.valueOf(this.f40799b) + ", variant: " + String.valueOf(this.f40800c) + ")";
    }

    private CompositeMlDsaParameters(MlDsaInstance r3, ClassicalAlgorithm r4, Variant r5) {
        this.f40798a = r3;
        this.f40799b = r4;
        this.f40800c = r5;
    }
}
