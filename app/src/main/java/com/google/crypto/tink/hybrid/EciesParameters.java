package com.google.crypto.tink.hybrid;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.aead.AesCtrHmacAeadParameters;
import com.google.crypto.tink.aead.AesGcmParameters;
import com.google.crypto.tink.aead.XChaCha20Poly1305Parameters;
import com.google.crypto.tink.daead.AesSivParameters;
import com.google.crypto.tink.internal.TinkBugException;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class EciesParameters extends HybridParameters {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final Set f38834g = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CurveType f38835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashType f38836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final PointFormat f38837c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Variant f38838d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Parameters f38839e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Bytes f38840f;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CurveType f38841a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HashType f38842b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private PointFormat f38843c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Parameters f38844d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private Variant f38845e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private Bytes f38846f;

        /* synthetic */ Builder(e r3) {
            this();
        }

        public EciesParameters a() {
            CurveType r3 = this.f38841a;
            if (r3 == null) goto L32;
            if (this.f38842b == null) goto L30;
            if (this.f38844d == null) goto L28;
            if (this.f38845e == null) goto L26;
            CurveType r4 = CurveType.f38850e;
            if (r3 != r4) goto L13;
        L17:
            if (r3 != r4) goto L24;
            if (this.f38843c == null) goto L24;
            throw new GeneralSecurityException("For Curve25519 point format must not be set");
        L24:
            return new EciesParameters(this.f38841a, this.f38842b, this.f38843c, this.f38844d, this.f38845e, this.f38846f, null);
        L13:
            if (this.f38843c != null) goto L17;
            throw new GeneralSecurityException("Point format is not set");
        L26:
            throw new GeneralSecurityException("Variant is not set");
        L28:
            throw new GeneralSecurityException("DEM parameters are not set");
        L30:
            throw new GeneralSecurityException("Hash type is not set");
        L32:
            throw new GeneralSecurityException("Elliptic curve type is not set");
        }

        public Builder b(CurveType r3) {
            this.f38841a = r3;
            return this;
        }

        public Builder c(Parameters r4) {
            if (EciesParameters.c().contains(r4) == false) goto L7;
            this.f38844d = r4;
            return this;
        L7:
            throw new GeneralSecurityException("Invalid DEM parameters " + String.valueOf(r4) + "; only AES128_GCM_RAW, AES256_GCM_RAW, AES128_CTR_HMAC_SHA256_RAW, AES256_CTR_HMAC_SHA256_RAW XCHACHA20_POLY1305_RAW and AES256_SIV_RAW are currently supported.");
        }

        public Builder d(HashType r3) {
            this.f38842b = r3;
            return this;
        }

        public Builder e(PointFormat r3) {
            this.f38843c = r3;
            return this;
        }

        public Builder f(Bytes r3) {
            if (r3.c() != 0) goto L6;
            this.f38846f = null;
            return this;
        L6:
            this.f38846f = r3;
            return this;
        }

        public Builder g(Variant r3) {
            this.f38845e = r3;
            return this;
        }

        private Builder() {
            this.f38841a = null;
            this.f38842b = null;
            this.f38843c = null;
            this.f38844d = null;
            this.f38845e = Variant.f38864d;
            this.f38846f = null;
        }
    }

    @Immutable
    public static final class CurveType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final CurveType f38847b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final CurveType f38848c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final CurveType f38849d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final CurveType f38850e = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38851a;

        static {
            f38847b = new CurveType("NIST_P256");
            f38848c = new CurveType("NIST_P384");
            f38849d = new CurveType("NIST_P521");
            f38850e = new CurveType("X25519");
        }

        private CurveType(String r3) {
            this.f38851a = r3;
        }

        public String toString() {
            return this.f38851a;
        }
    }

    @Immutable
    public static final class HashType {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final HashType f38852b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final HashType f38853c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final HashType f38854d = null;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final HashType f38855e = null;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public static final HashType f38856f = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38857a;

        static {
            f38852b = new HashType("SHA1");
            f38853c = new HashType("SHA224");
            f38854d = new HashType("SHA256");
            f38855e = new HashType("SHA384");
            f38856f = new HashType("SHA512");
        }

        private HashType(String r3) {
            this.f38857a = r3;
        }

        public String toString() {
            return this.f38857a;
        }
    }

    @Immutable
    public static final class PointFormat {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final PointFormat f38858b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final PointFormat f38859c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final PointFormat f38860d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38861a;

        static {
            f38858b = new PointFormat("COMPRESSED");
            f38859c = new PointFormat("UNCOMPRESSED");
            f38860d = new PointFormat("LEGACY_UNCOMPRESSED");
        }

        private PointFormat(String r3) {
            this.f38861a = r3;
        }

        public String toString() {
            return this.f38861a;
        }
    }

    @Immutable
    public static final class Variant {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final Variant f38862b = null;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public static final Variant f38863c = null;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public static final Variant f38864d = null;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f38865a;

        static {
            f38862b = new Variant("TINK");
            f38863c = new Variant("CRUNCHY");
            f38864d = new Variant("NO_PREFIX");
        }

        private Variant(String r3) {
            this.f38865a = r3;
        }

        public String toString() {
            return this.f38865a;
        }
    }

    static {
        f38834g = (Set) TinkBugException.a(new d());
    }

    /* synthetic */ EciesParameters(CurveType r3, HashType r4, PointFormat r5, Parameters r6, Variant r7, Bytes r8, e r9) {
        this(r3, r4, r5, r6, r7, r8);
    }

    public static /* synthetic */ Set b() {
        return k();
    }

    static /* bridge */ /* synthetic */ Set c() {
        return f38834g;
    }

    public static Builder d() {
        return new Builder(null);
    }

    private static Set k() {
        HashSet r3 = new HashSet();
        AesGcmParameters.Builder r4 = AesGcmParameters.b().b(12).c(16).d(16);
        AesGcmParameters.Variant r5 = AesGcmParameters.Variant.f38579d;
        r3.add(r4.e(r5).a());
        r3.add(AesGcmParameters.b().b(12).c(32).d(16).e(r5).a());
        AesCtrHmacAeadParameters.Builder r6 = AesCtrHmacAeadParameters.b().b(16).d(32).f(16).e(16);
        AesCtrHmacAeadParameters.HashType r7 = AesCtrHmacAeadParameters.HashType.f38527d;
        AesCtrHmacAeadParameters.Builder r8 = r6.c(r7);
        AesCtrHmacAeadParameters.Variant r9 = AesCtrHmacAeadParameters.Variant.f38533d;
        r3.add(r8.g(r9).a());
        r3.add(AesCtrHmacAeadParameters.b().b(32).d(32).f(32).e(16).c(r7).g(r9).a());
        r3.add(XChaCha20Poly1305Parameters.b());
        r3.add(AesSivParameters.b().b(64).c(AesSivParameters.Variant.f38803d).a());
        return Collections.unmodifiableSet(r3);
    }

    @Override // com.google.crypto.tink.Parameters
    public boolean a() {
        if (this.f38838d == Variant.f38864d) goto L6;
        return true;
    L6:
        return false;
    }

    public CurveType e() {
        return this.f38835a;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof EciesParameters) == true) goto L5;
        return false;
    L5:
        EciesParameters r5 = (EciesParameters) r4;
        if (Objects.equals(r5.e(), e()) == true) goto L8;
    L19:
        return false;
    L8:
        if (Objects.equals(r5.g(), g()) == false) goto L19;
        if (Objects.equals(r5.h(), h()) == false) goto L19;
        if (Objects.equals(r5.f(), f()) == false) goto L19;
        if (Objects.equals(r5.j(), j()) == false) goto L19;
        if (Objects.equals(r5.i(), i()) == false) goto L19;
        return true;
    }

    public Parameters f() {
        return this.f38839e;
    }

    public HashType g() {
        return this.f38836b;
    }

    public PointFormat h() {
        return this.f38837c;
    }

    public int hashCode() {
        return Objects.hash(new Object[]{EciesParameters.class, this.f38835a, this.f38836b, this.f38837c, this.f38839e, this.f38838d, this.f38840f});
    }

    public Bytes i() {
        return this.f38840f;
    }

    public Variant j() {
        return this.f38838d;
    }

    public String toString() {
        return String.format("EciesParameters(curveType=%s, hashType=%s, pointFormat=%s, demParameters=%s, variant=%s, salt=%s)", new Object[]{this.f38835a, this.f38836b, this.f38837c, this.f38839e, this.f38838d, this.f38840f});
    }

    private EciesParameters(CurveType r3, HashType r4, PointFormat r5, Parameters r6, Variant r7, Bytes r8) {
        this.f38835a = r3;
        this.f38836b = r4;
        this.f38837c = r5;
        this.f38839e = r6;
        this.f38838d = r7;
        this.f38840f = r8;
    }
}
