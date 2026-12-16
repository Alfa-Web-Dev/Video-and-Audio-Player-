package com.google.crypto.tink.signature;

import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public final class EcdsaParameters extends SignatureParameters {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SignatureEncoding f40842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CurveType f40843b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final HashType f40844c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Variant f40845d;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SignatureEncoding f40846a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private CurveType f40847b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private HashType f40848c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Variant f40849d;

        /* synthetic */ Builder(d r3) {
            this();
        }

        public EcdsaParameters a() {
            SignatureEncoding r3 = this.f40846a;
            if (r3 == null) goto L42;
            CurveType r4 = this.f40847b;
            if (r4 == null) goto L40;
            HashType r5 = this.f40848c;
            if (r5 == null) goto L38;
            Variant r6 = this.f40849d;
            if (r6 == null) goto L36;
            if (r4 != CurveType.f40850c) goto L18;
            if (r5 == HashType.f40855b) goto L18;
            throw new GeneralSecurityException("NIST_P256 requires SHA256");
        L18:
            if (r4 != CurveType.f40851d) goto L27;
            if (r5 == HashType.f40856c) goto L27;
            if (r5 == HashType.f40857d) goto L27;
            throw new GeneralSecurityException("NIST_P384 requires SHA384 or SHA512");
        L27:
            if (r4 != CurveType.f40852e) goto L34;
            if (r5 == HashType.f40857d) goto L34;
            throw new GeneralSecurityException("NIST_P521 requires SHA512");
        L34:
            return new EcdsaParameters(r3, r4, r5, r6, null);
        L36:
            throw new GeneralSecurityException("variant is not set");
        L38:
            throw new GeneralSecurityException("hash type is not set");
        L40:
            throw new GeneralSecurityException("EC curve type is not set");
        L42:
            throw new GeneralSecurityException("signature encoding is not set");
        }

        public Builder b(CurveType r3) {
            this.f40847b = r3;
            return this;
        }

        public Builder c(HashType r3) {
            this.f40848c = r3;
            return this;
        }

        public Builder d(SignatureEncoding r3) {
            this.f40846a = r3;
            return this;
        }

        public Builder e(Variant r3) {
            this.f40849d = r3;
            return this;
        }

        private Builder() {
            this.f40846a = null;
            this.f40847b = null;
            this.f40848c = null;
            this.f40849d = Variant.f40865e;
        }
    }

    @Immutable
    public static final class CurveType {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CurveType f40850c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final CurveType f40851d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final CurveType f40852e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40853a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ECParameterSpec f40854b;

        static {
            f40850c = new CurveType("NIST_P256", EllipticCurvesUtil.f39088a);
            f40851d = new CurveType("NIST_P384", EllipticCurvesUtil.f39089b);
            f40852e = new CurveType("NIST_P521", EllipticCurvesUtil.f39090c);
        }

        private CurveType(String r3, ECParameterSpec r4) {
            this.f40853a = r3;
            this.f40854b = r4;
        }

        public ECParameterSpec a() {
            return this.f40854b;
        }

        public String toString() {
            return this.f40853a;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f40855b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f40856c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f40857d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40858a;

        static {
            f40855b = new HashType("SHA256");
            f40856c = new HashType("SHA384");
            f40857d = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f40858a = r3;
        }

        public String toString() {
            return this.f40858a;
        }
    }

    @Immutable
    public static final class SignatureEncoding {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final SignatureEncoding f40859b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final SignatureEncoding f40860c = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40861a;

        static {
            f40859b = new SignatureEncoding("IEEE_P1363");
            f40860c = new SignatureEncoding("DER");
        }

        private SignatureEncoding(String r3) {
            this.f40861a = r3;
        }

        public String toString() {
            return this.f40861a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f40862b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f40863c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f40864d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final Variant f40865e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f40866a;

        static {
            f40862b = new Variant("TINK");
            f40863c = new Variant("CRUNCHY");
            f40864d = new Variant("LEGACY");
            f40865e = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f40866a = r3;
        }

        public String toString() {
            return this.f40866a;
        }
    }

    /* synthetic */ EcdsaParameters(SignatureEncoding r3, CurveType r4, HashType r5, Variant r6, d r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder b() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f40845d == Variant.f40865e) goto L6;
        return true;
    L6:
        return false;
    }

    public CurveType c() {
        return this.f40843b;
    }

    public HashType d() {
        return this.f40844c;
    }

    public SignatureEncoding e() {
        return this.f40842a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof EcdsaParameters) == true) goto L5;
        return false;
    L5:
        EcdsaParameters r5 = (EcdsaParameters) r4;
        if (r5.e() == e()) goto L8;
    L15:
        return false;
    L8:
        if (r5.c() != c()) goto L15;
        if (r5.d() != d()) goto L15;
        if (r5.f() != f()) goto L15;
        return true;
    }

    public Variant f() {
        return this.f40845d;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{EcdsaParameters.class, this.f40842a, this.f40843b, this.f40844c, this.f40845d});
    }

    public String toString() {
        return "ECDSA Parameters (variant: " + String.valueOf(this.f40845d) + ", hashType: " + String.valueOf(this.f40844c) + ", encoding: " + String.valueOf(this.f40842a) + ", curve: " + String.valueOf(this.f40843b) + ")";
    }

    private EcdsaParameters(SignatureEncoding r3, CurveType r4, HashType r5, Variant r6) {
        this.f40842a = r3;
        this.f40843b = r4;
        this.f40844c = r5;
        this.f40845d = r6;
    }
}
