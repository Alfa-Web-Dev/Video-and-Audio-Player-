package com.google.crypto.tink.signature;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.EllipticCurvesUtil;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class EcdsaPublicKey extends SignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final EcdsaParameters f40871a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ECPoint f40872b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f40873c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f40874d;

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private EcdsaParameters f40875a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private ECPoint f40876b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f40877c;

        /* synthetic */ Builder(f r3) {
            this();
        }

        private Bytes b() {
            if (this.f40875a.f() != EcdsaParameters.Variant.f40865e) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f40875a.f() == EcdsaParameters.Variant.f40864d) goto L18;
            if (this.f40875a.f() == EcdsaParameters.Variant.f40863c) goto L18;
            if (this.f40875a.f() != EcdsaParameters.Variant.f40862b) goto L16;
            return OutputPrefixUtil.b(this.f40877c.intValue());
        L16:
            throw new IllegalStateException("Unknown EcdsaParameters.Variant: " + String.valueOf(this.f40875a.f()));
        L18:
            return OutputPrefixUtil.a(this.f40877c.intValue());
        }

        public EcdsaPublicKey a() {
            EcdsaParameters r3 = this.f40875a;
            if (r3 == null) goto L25;
            ECPoint r4 = this.f40876b;
            if (r4 == null) goto L23;
            EllipticCurvesUtil.b(r4, r3.c().a().getCurve());
            if (this.f40875a.a() == false) goto L14;
            if (this.f40877c != null) goto L14;
            throw new GeneralSecurityException("Cannot create key without ID requirement with parameters with ID requirement");
        L14:
            if (this.f40875a.a() == false) goto L16;
        L20:
            Bytes r5 = b();
            return new EcdsaPublicKey(this.f40875a, this.f40876b, r5, this.f40877c, null);
        L16:
            if (this.f40877c == null) goto L20;
            throw new GeneralSecurityException("Cannot create key with ID requirement with parameters without ID requirement");
        L23:
            throw new GeneralSecurityException("Cannot build without public point");
        L25:
            throw new GeneralSecurityException("Cannot build without parameters");
        }

        public Builder c(Integer r3) {
            this.f40877c = r3;
            return this;
        }

        public Builder d(EcdsaParameters r3) {
            this.f40875a = r3;
            return this;
        }

        public Builder e(ECPoint r3) {
            this.f40876b = r3;
            return this;
        }

        private Builder() {
            this.f40875a = null;
            this.f40876b = null;
            this.f40877c = null;
        }
    }

    /* synthetic */ EcdsaPublicKey(EcdsaParameters r3, ECPoint r4, Bytes r5, Integer r6, f r7) {
        this(r3, r4, r5, r6);
    }

    public static Builder e() {
        return new Builder(null);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f40874d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return f();
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.f40873c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return f();
    }

    public EcdsaParameters f() {
        return this.f40871a;
    }

    public ECPoint g() {
        return this.f40872b;
    }

    private EcdsaPublicKey(EcdsaParameters r3, ECPoint r4, Bytes r5, Integer r6) {
        this.f40871a = r3;
        this.f40872b = r4;
        this.f40873c = r5;
        this.f40874d = r6;
    }
}
