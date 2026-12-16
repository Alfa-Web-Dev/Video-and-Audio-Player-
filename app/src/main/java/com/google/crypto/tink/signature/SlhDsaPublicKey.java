package com.google.crypto.tink.signature;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public class SlhDsaPublicKey extends SignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SlhDsaParameters f41097a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bytes f41098b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f41099c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f41100d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private SlhDsaParameters f41101a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Bytes f41102b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f41103c;

        /* synthetic */ Builder(m2 r3) {
            this();
        }

        private Bytes b() {
            if (this.f41101a.f() != SlhDsaParameters.Variant.f41093c) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f41101a.f() != SlhDsaParameters.Variant.f41092b) goto L11;
            return OutputPrefixUtil.b(this.f41103c.intValue());
        L11:
            throw new IllegalStateException("Unknown SlhDsaParameters.Variant: " + String.valueOf(this.f41101a.f()));
        }

        public SlhDsaPublicKey a() {
            SlhDsaParameters r3 = this.f41101a;
            if (r3 == null) goto L41;
            if (r3.f() != SlhDsaParameters.Variant.f41093c) goto L12;
            if (this.f41103c == null) goto L12;
            throw new GeneralSecurityException("IdRequirement must be null for variant NO_PREFIX");
        L12:
            if (this.f41101a.f() != SlhDsaParameters.Variant.f41092b) goto L19;
            if (this.f41103c != null) goto L19;
            throw new GeneralSecurityException("Id requirement missing for parameters' variant TINK");
        L19:
            if (this.f41102b == null) goto L39;
            if (this.f41101a.c() != SlhDsaParameters.HashType.f41086b) goto L37;
            if (this.f41101a.d() != 64) goto L35;
            if (this.f41101a.e() != SlhDsaParameters.SignatureType.f41090c) goto L33;
            if (this.f41102b.c() != 32) goto L31;
            return new SlhDsaPublicKey(this.f41101a, this.f41102b, b(), this.f41103c, null);
        L31:
            throw new GeneralSecurityException("Incorrect public key size for SLH-DSA-SHA2-128S: should be 32, but was " + this.f41102b.c());
        L33:
            throw new GeneralSecurityException("Unknown SLH-DSA signature type " + String.valueOf(this.f41101a.e()) + "; only \"S\" (SMALL_SIGNATURE) is currently supported");
        L35:
            throw new GeneralSecurityException("Unknown SLH-DSA private key size " + this.f41101a.d() + "; only security level 128 (private key size 64) is currently supported");
        L37:
            throw new GeneralSecurityException("Unknown SLH-DSA hash type option " + String.valueOf(this.f41101a.c()) + "; only SHA2 is currently supported");
        L39:
            throw new GeneralSecurityException("Cannot build without public key bytes");
        L41:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder c(Integer r3) {
            this.f41103c = r3;
            return this;
        }

        public Builder d(SlhDsaParameters r3) {
            this.f41101a = r3;
            return this;
        }

        public Builder e(Bytes r3) {
            this.f41102b = r3;
            return this;
        }

        private Builder() {
            this.f41101a = null;
            this.f41102b = null;
            this.f41103c = null;
        }
    }

    /* synthetic */ SlhDsaPublicKey(SlhDsaParameters r3, Bytes r4, Bytes r5, Integer r6, m2 r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f41100d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return f();
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.f41099c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return f();
    }

    public SlhDsaParameters f() {
        return this.f41097a;
    }

    public Bytes g() {
        return this.f41098b;
    }

    private SlhDsaPublicKey(SlhDsaParameters r3, Bytes r4, Bytes r5, Integer r6) {
        this.f41097a = r3;
        this.f41098b = r4;
        this.f41099c = r5;
        this.f41100d = r6;
    }
}
