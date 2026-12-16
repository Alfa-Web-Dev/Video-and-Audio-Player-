package com.google.crypto.tink.signature;

import com.google.crypto.tink.Parameters;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class CompositeMlDsaPrivateKey extends SignaturePrivateKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompositeMlDsaPublicKey f40825a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MlDsaPrivateKey f40826b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SignaturePrivateKey f40827c;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CompositeMlDsaParameters f40828a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MlDsaPrivateKey f40829b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SignaturePrivateKey f40830c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f40831d;

        /* synthetic */ Builder(b r3) {
            this();
        }

        public CompositeMlDsaPrivateKey a() {
            CompositeMlDsaParameters r3 = this.f40828a;
            if (r3 == null) goto L29;
            if (this.f40829b == null) goto L27;
            if (this.f40830c == null) goto L25;
            if (r3.a() == false) goto L16;
            if (this.f40831d != null) goto L16;
            throw new GeneralSecurityException("ID requirement is not set");
        L16:
            if (this.f40828a.a() == true) goto L23;
            if (this.f40831d == null) goto L23;
            throw new GeneralSecurityException("ID requirement is set");
        L23:
            return new CompositeMlDsaPrivateKey(CompositeMlDsaPublicKey.f().f(this.f40828a).e(this.f40829b.i()).c(this.f40830c.e()).d(this.f40831d).a(), this.f40829b, this.f40830c, null);
        L25:
            throw new GeneralSecurityException("Classical private key is not set");
        L27:
            throw new GeneralSecurityException("ML-DSA private key is not set");
        L29:
            throw new GeneralSecurityException("Parameters are not set");
        }

        public Builder b(SignaturePrivateKey r3) {
            this.f40830c = r3;
            return this;
        }

        public Builder c(Integer r3) {
            this.f40831d = r3;
            return this;
        }

        public Builder d(MlDsaPrivateKey r3) {
            this.f40829b = r3;
            return this;
        }

        public Builder e(CompositeMlDsaParameters r3) {
            this.f40828a = r3;
            return this;
        }

        private Builder() {
            this.f40828a = null;
            this.f40829b = null;
            this.f40830c = null;
            this.f40831d = null;
        }
    }

    /* synthetic */ CompositeMlDsaPrivateKey(CompositeMlDsaPublicKey r3, MlDsaPrivateKey r4, SignaturePrivateKey r5, b r6) {
        this(r3, r4, r5);
    }

    public static Builder f() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return i();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return i();
    }

    @Override // com.google.crypto.tink.signature.SignaturePrivateKey
    public /* bridge */ /* synthetic */ SignaturePublicKey e() {
        return j();
    }

    public SignaturePrivateKey g() {
        return this.f40827c;
    }

    public MlDsaPrivateKey h() {
        return this.f40826b;
    }

    public CompositeMlDsaParameters i() {
        return this.f40825a.j();
    }

    public CompositeMlDsaPublicKey j() {
        return this.f40825a;
    }

    private CompositeMlDsaPrivateKey(CompositeMlDsaPublicKey r3, MlDsaPrivateKey r4, SignaturePrivateKey r5) {
        this.f40825a = r3;
        this.f40826b = r4;
        this.f40827c = r5;
    }
}
