package com.google.crypto.tink.signature;

import com.google.crypto.tink.InsecureSecretKeyAccess;
import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.util.SecretBigInteger;
import com.google.errorprone.annotations.Immutable;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class EcdsaPrivateKey extends SignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EcdsaPublicKey f40867a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBigInteger f40868b;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private EcdsaPublicKey f40869a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private SecretBigInteger f40870b;

        /* synthetic */ Builder(e r3) {
            this();
        }

        private static void d(BigInteger r3, ECPoint r4, EcdsaParameters.CurveType r5) {
            BigInteger r6 = r5.a().getOrder();
            if (r3.signum() <= 0) goto L12;
            if (r3.compareTo(r6) >= 0) goto L12;
            if (EllipticCurvesUtil.k(r3, r5.a()).equals(r4) == false) goto L10;
            return;
        L10:
            throw new GeneralSecurityException("Invalid private value");
        L12:
            throw new GeneralSecurityException("Invalid private value");
        }

        public EcdsaPrivateKey a() {
            if (this.f40869a == null) goto L11;
            SecretBigInteger r3 = this.f40870b;
            if (r3 == null) goto L9;
            d(r3.b(InsecureSecretKeyAccess.a()), this.f40869a.g(), this.f40869a.f().c());
            return new EcdsaPrivateKey(this.f40869a, this.f40870b, null);
        L9:
            throw new GeneralSecurityException("Cannot build without a private value");
        L11:
            throw new GeneralSecurityException("Cannot build without a ecdsa public key");
        }

        public Builder b(SecretBigInteger r3) {
            this.f40870b = r3;
            return this;
        }

        public Builder c(EcdsaPublicKey r3) {
            this.f40869a = r3;
            return this;
        }

        private Builder() {
            this.f40869a = null;
            this.f40870b = null;
        }
    }

    /* synthetic */ EcdsaPrivateKey(EcdsaPublicKey r3, SecretBigInteger r4, e r5) {
        this(r3, r4);
    }

    public static Builder f() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return g();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    public /* bridge */ /* synthetic */ SignaturePublicKey e() {
        return i();
    }

    public EcdsaParameters g() {
        return this.f40867a.f();
    }

    public SecretBigInteger h() {
        return this.f40868b;
    }

    public EcdsaPublicKey i() {
        return this.f40867a;
    }

    private EcdsaPrivateKey(EcdsaPublicKey r3, SecretBigInteger r4) {
        this.f40867a = r3;
        this.f40868b = r4;
    }
}
