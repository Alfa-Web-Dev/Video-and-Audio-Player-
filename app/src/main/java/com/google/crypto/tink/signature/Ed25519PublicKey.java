package com.google.crypto.tink.signature;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class Ed25519PublicKey extends SignaturePublicKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Ed25519Parameters f40898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bytes f40899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f40900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f40901d;

    private Ed25519PublicKey(Ed25519Parameters r3, Bytes r4, Bytes r5, Integer r6) {
        this.f40898a = r3;
        this.f40899b = r4;
        this.f40900c = r5;
        this.f40901d = r6;
    }

    public static Ed25519PublicKey e(Ed25519Parameters.Variant r3, Bytes r4, Integer r5) {
        Ed25519Parameters r6 = Ed25519Parameters.b(r3);
        Ed25519Parameters.Variant r7 = Ed25519Parameters.Variant.f40888e;
        if (r3.equals(r7) == true) goto L9;
        if (r5 != null) goto L9;
        throw new GeneralSecurityException("For given Variant " + String.valueOf(r3) + " the value of idRequirement must be non-null");
    L9:
        if (r3.equals(r7) == false) goto L15;
        if (r5 == null) goto L15;
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L15:
        if (r4.c() != 32) goto L19;
        return new Ed25519PublicKey(r6, r4, f(r6, r5), r5);
    L19:
        throw new GeneralSecurityException("Ed25519 key must be constructed with key of length 32 bytes, not " + r4.c());
    }

    private static Bytes f(Ed25519Parameters r3, Integer r4) {
        if (r3.c() != Ed25519Parameters.Variant.f40888e) goto L7;
        return OutputPrefixUtil.f39147a;
    L7:
        if (r3.c() == Ed25519Parameters.Variant.f40886c) goto L18;
        if (r3.c() == Ed25519Parameters.Variant.f40887d) goto L18;
        if (r3.c() != Ed25519Parameters.Variant.f40885b) goto L16;
        return OutputPrefixUtil.b(r4.intValue());
    L16:
        throw new IllegalStateException("Unknown Variant: " + String.valueOf(r3.c()));
    L18:
        return OutputPrefixUtil.a(r4.intValue());
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f40901d;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return g();
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public Bytes c() {
        return this.f40900c;
    }

    @Override // com.google.crypto.tink.signature.SignaturePublicKey
    public /* bridge */ /* synthetic */ SignatureParameters d() {
        return g();
    }

    public Ed25519Parameters g() {
        return this.f40898a;
    }

    public Bytes h() {
        return this.f40899b;
    }
}
