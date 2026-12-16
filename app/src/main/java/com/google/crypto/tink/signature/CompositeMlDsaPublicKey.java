package com.google.crypto.tink.signature;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class CompositeMlDsaPublicKey extends SignaturePublicKey {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f40832f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final CompositeMlDsaParameters f40833a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final MlDsaPublicKey f40834b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final SignaturePublicKey f40835c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Bytes f40836d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Integer f40837e;

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private CompositeMlDsaParameters f40838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private MlDsaPublicKey f40839b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private SignaturePublicKey f40840c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Integer f40841d;

        public Builder() {
            this.f40838a = null;
            this.f40839b = null;
            this.f40840c = null;
            this.f40841d = null;
        }

        private Bytes b() {
            if (this.f40838a.e() != CompositeMlDsaParameters.Variant.f40823c) goto L7;
            return OutputPrefixUtil.f39147a;
        L7:
            if (this.f40838a.e() != CompositeMlDsaParameters.Variant.f40822b) goto L11;
            return OutputPrefixUtil.b(this.f40841d.intValue());
        L11:
            throw new IllegalStateException("Unknown CompositeMlDsaParameters.Variant: " + String.valueOf(this.f40838a.e()));
        }

        public CompositeMlDsaPublicKey a() {
            CompositeMlDsaParameters r3 = this.f40838a;
            if (r3 == null) goto L55;
            if (this.f40839b == null) goto L53;
            if (this.f40840c == null) goto L51;
            if (r3.a() == false) goto L16;
            if (this.f40841d != null) goto L16;
            throw new GeneralSecurityException("ID requirement is not set");
        L16:
            if (this.f40838a.a() == true) goto L23;
            if (this.f40841d == null) goto L23;
            throw new GeneralSecurityException("ID requirement is set");
        L23:
            if (this.f40839b.f().d() != MlDsaParameters.Variant.f40909c) goto L49;
            if (this.f40838a.d() != CompositeMlDsaParameters.MlDsaInstance.f40818b) goto L29;
            if (this.f40839b.f().c() != MlDsaParameters.MlDsaInstance.f40904b) goto L29;
        L37:
            if (CompositeMlDsaPublicKey.e().containsKey(this.f40838a.c()) == false) goto L45;
            if (this.f40840c.d().equals(CompositeMlDsaPublicKey.e().get(this.f40838a.c())) == false) goto L43;
            return new CompositeMlDsaPublicKey(this.f40838a, this.f40839b, this.f40840c, b(), this.f40841d, null);
        L43:
            throw new GeneralSecurityException("Classical algorithm does not match");
        L45:
            throw new GeneralSecurityException("Unknown classical algorithm");
        L29:
            if (this.f40838a.d() != CompositeMlDsaParameters.MlDsaInstance.f40819c) goto L33;
            if (this.f40839b.f().c() == MlDsaParameters.MlDsaInstance.f40905c) goto L37;
        L33:
            if (this.f40838a.d() != CompositeMlDsaParameters.MlDsaInstance.f40820d) goto L47;
            if (this.f40839b.f().c() == MlDsaParameters.MlDsaInstance.f40906d) goto L37;
        L47:
            throw new GeneralSecurityException("ML-DSA instance does not match");
        L49:
            throw new GeneralSecurityException("ML-DSA variant must be NO_PREFIX, found " + String.valueOf(this.f40839b.f().d()) + " instead");
        L51:
            throw new GeneralSecurityException("Classical public key is not set");
        L53:
            throw new GeneralSecurityException("ML-DSA public key is not set");
        L55:
            throw new GeneralSecurityException("Parameters are not set");
        }

        public Builder c(SignaturePublicKey r3) {
            this.f40840c = r3;
            return this;
        }

        public Builder d(Integer r3) {
            this.f40841d = r3;
            return this;
        }

        public Builder e(MlDsaPublicKey r3) {
            this.f40839b = r3;
            return this;
        }

        public Builder f(CompositeMlDsaParameters r3) {
            this.f40838a = r3;
            return this;
        }
    }

    static {
        f40832f = g();
    }

    /* synthetic */ CompositeMlDsaPublicKey(CompositeMlDsaParameters r3, MlDsaPublicKey r4, SignaturePublicKey r5, Bytes r6, Integer r7, c r8) {
        this(r3, r4, r5, r6, r7);
    }

    static /* bridge */ /* synthetic */ Map e() {
        return f40832f;
    }

    public static Builder f() {
        return new Builder();
    }

    private static Map g() {
        HashMap r3 = new HashMap();
        r3.put(CompositeMlDsaParameters.ClassicalAlgorithm.f40807b, Ed25519Parameters.b(Ed25519Parameters.Variant.f40888e));     // Catch: GeneralSecurityException -> L5
        CompositeMlDsaParameters.ClassicalAlgorithm r4 = CompositeMlDsaParameters.ClassicalAlgorithm.f40808c;     // Catch: GeneralSecurityException -> L5
        EcdsaParameters.Builder r5 = EcdsaParameters.b().c(EcdsaParameters.HashType.f40855b).b(EcdsaParameters.CurveType.f40850c);     // Catch: GeneralSecurityException -> L5
        EcdsaParameters.Variant r6 = EcdsaParameters.Variant.f40865e;     // Catch: GeneralSecurityException -> L5
        EcdsaParameters.Builder r7 = r5.e(r6);     // Catch: GeneralSecurityException -> L5
        EcdsaParameters.SignatureEncoding r8 = EcdsaParameters.SignatureEncoding.f40860c;     // Catch: GeneralSecurityException -> L5
        r3.put(r4, r7.d(r8).a());     // Catch: GeneralSecurityException -> L5
        r3.put(CompositeMlDsaParameters.ClassicalAlgorithm.f40809d, EcdsaParameters.b().c(EcdsaParameters.HashType.f40856c).b(EcdsaParameters.CurveType.f40851d).d(r8).e(r6).a());     // Catch: GeneralSecurityException -> L5
        r3.put(CompositeMlDsaParameters.ClassicalAlgorithm.f40810e, EcdsaParameters.b().c(EcdsaParameters.HashType.f40857d).b(EcdsaParameters.CurveType.f40852e).d(r8).e(r6).a());     // Catch: GeneralSecurityException -> L5
        CompositeMlDsaParameters.ClassicalAlgorithm r9 = CompositeMlDsaParameters.ClassicalAlgorithm.f40811f;     // Catch: GeneralSecurityException -> L5
        RsaSsaPssParameters.Builder r10 = RsaSsaPssParameters.b().c(2048);     // Catch: GeneralSecurityException -> L5
        RsaSsaPssParameters.HashType r11 = RsaSsaPssParameters.HashType.f41007b;     // Catch: GeneralSecurityException -> L5
        RsaSsaPssParameters.Builder r12 = r10.f(r11).b(r11).e(32);     // Catch: GeneralSecurityException -> L5
        RsaSsaPssParameters.Variant r13 = RsaSsaPssParameters.Variant.f41014e;     // Catch: GeneralSecurityException -> L5
        r3.put(r9, r12.g(r13).a());     // Catch: GeneralSecurityException -> L5
        r3.put(CompositeMlDsaParameters.ClassicalAlgorithm.f40812g, RsaSsaPssParameters.b().c(3072).f(r11).b(r11).e(32).g(r13).a());     // Catch: GeneralSecurityException -> L5
        CompositeMlDsaParameters.ClassicalAlgorithm r14 = CompositeMlDsaParameters.ClassicalAlgorithm.f40813h;     // Catch: GeneralSecurityException -> L5
        RsaSsaPssParameters.Builder r15 = RsaSsaPssParameters.b().c(4096);     // Catch: GeneralSecurityException -> L5
        RsaSsaPssParameters.HashType r16 = RsaSsaPssParameters.HashType.f41008c;     // Catch: GeneralSecurityException -> L5
        r3.put(r14, r15.f(r16).b(r16).e(48).g(r13).a());     // Catch: GeneralSecurityException -> L5
        CompositeMlDsaParameters.ClassicalAlgorithm r17 = CompositeMlDsaParameters.ClassicalAlgorithm.f40814i;     // Catch: GeneralSecurityException -> L5
        RsaSsaPkcs1Parameters.Builder r18 = RsaSsaPkcs1Parameters.b().c(2048);     // Catch: GeneralSecurityException -> L5
        RsaSsaPkcs1Parameters.HashType r19 = RsaSsaPkcs1Parameters.HashType.f40956b;     // Catch: GeneralSecurityException -> L5
        RsaSsaPkcs1Parameters.Builder r20 = r18.b(r19);     // Catch: GeneralSecurityException -> L5
        RsaSsaPkcs1Parameters.Variant r21 = RsaSsaPkcs1Parameters.Variant.f40963e;     // Catch: GeneralSecurityException -> L5
        r3.put(r17, r20.e(r21).a());     // Catch: GeneralSecurityException -> L5
        r3.put(CompositeMlDsaParameters.ClassicalAlgorithm.f40815j, RsaSsaPkcs1Parameters.b().c(3072).b(r19).e(r21).a());     // Catch: GeneralSecurityException -> L5
        r3.put(CompositeMlDsaParameters.ClassicalAlgorithm.f40816k, RsaSsaPkcs1Parameters.b().c(4096).b(RsaSsaPkcs1Parameters.HashType.f40957c).e(r21).a());     // Catch: GeneralSecurityException -> L5
        return Collections.unmodifiableMap(r3);
    L5:
        e = move-exception;
        throw new IllegalStateException("Could not create supported classical parameters", e);
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f40837e;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return j();
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.f40836d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return j();
    }

    public SignaturePublicKey h() {
        return this.f40835c;
    }

    public MlDsaPublicKey i() {
        return this.f40834b;
    }

    public CompositeMlDsaParameters j() {
        return this.f40833a;
    }

    private CompositeMlDsaPublicKey(CompositeMlDsaParameters r3, MlDsaPublicKey r4, SignaturePublicKey r5, Bytes r6, Integer r7) {
        this.f40833a = r3;
        this.f40834b = r4;
        this.f40835c = r5;
        this.f40836d = r6;
        this.f40837e = r7;
    }
}
