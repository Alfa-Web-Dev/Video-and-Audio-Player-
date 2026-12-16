package com.google.crypto.tink.signature;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public class MlDsaPublicKey extends SignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final MlDsaParameters f40913a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bytes f40914b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f40915c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f40916d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private MlDsaParameters f40917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bytes f40918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f40919c;

        /* synthetic */ Builder(l r3) {
            this();
        }

        private Bytes b() {
            if (this.f40917a.d() != MlDsaParameters.Variant.f40909c) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f40917a.d() != MlDsaParameters.Variant.f40908b) goto L11;
            return OutputPrefixUtil.b(this.f40919c.intValue());
        L11:
            throw new IllegalStateException("Unknown MlDsaParameters.Variant: " + String.valueOf(this.f40917a.d()));
        }

        public MlDsaPublicKey a() {
            MlDsaParameters r3 = this.f40917a;
            if (r3 == null) goto L55;
            if (r3.d() != MlDsaParameters.Variant.f40909c) goto L12;
            if (this.f40919c == null) goto L12;
            throw new GeneralSecurityException("Id requirement present for parameters' variant NO_PREFIX");
        L12:
            if (this.f40917a.d() == MlDsaParameters.Variant.f40908b) goto L14;
        L18:
            MlDsaParameters.MlDsaInstance r4 = this.f40917a.c();
            MlDsaParameters.MlDsaInstance r5 = MlDsaParameters.MlDsaInstance.f40904b;
            if (r4 == r5) goto L28;
            if (this.f40917a.c() == MlDsaParameters.MlDsaInstance.f40905c) goto L28;
            if (this.f40917a.c() == MlDsaParameters.MlDsaInstance.f40906d) goto L28;
            throw new GeneralSecurityException("Unknown ML-DSA instance: " + String.valueOf(this.f40917a.c()) + ", only ML-DSA-{44,65,87} are supported");
        L28:
            if (this.f40918b == null) goto L53;
            if (this.f40917a.c() != r5) goto L37;
            if (this.f40918b.c() == 1312) goto L37;
            throw new GeneralSecurityException("Incorrect public key size for ML-DSA-44");
        L37:
            if (this.f40917a.c() != MlDsaParameters.MlDsaInstance.f40905c) goto L44;
            if (this.f40918b.c() == 1952) goto L44;
            throw new GeneralSecurityException("Incorrect public key size for ML-DSA-65");
        L44:
            if (this.f40917a.c() != MlDsaParameters.MlDsaInstance.f40906d) goto L51;
            if (this.f40918b.c() == 2592) goto L51;
            throw new GeneralSecurityException("Incorrect public key size for ML-DSA-87");
        L51:
            return new MlDsaPublicKey(this.f40917a, this.f40918b, b(), this.f40919c, null);
        L53:
            throw new GeneralSecurityException("Cannot build without public key bytes");
        L14:
            if (this.f40919c != null) goto L18;
            throw new GeneralSecurityException("Id requirement missing for parameters' variant TINK");
        L55:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder c(Integer r3) {
            this.f40919c = r3;
            return this;
        }

        public Builder d(MlDsaParameters r3) {
            this.f40917a = r3;
            return this;
        }

        public Builder e(Bytes r3) {
            this.f40918b = r3;
            return this;
        }

        private Builder() {
            this.f40917a = null;
            this.f40918b = null;
            this.f40919c = null;
        }
    }

    /* synthetic */ MlDsaPublicKey(MlDsaParameters r3, Bytes r4, Bytes r5, Integer r6, l r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f40916d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return f();
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.f40915c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return f();
    }

    public MlDsaParameters f() {
        return this.f40913a;
    }

    public Bytes g() {
        return this.f40914b;
    }

    private MlDsaPublicKey(MlDsaParameters r3, Bytes r4, Bytes r5, Integer r6) {
        this.f40913a = r3;
        this.f40914b = r4;
        this.f40915c = r5;
        this.f40916d = r6;
    }
}
