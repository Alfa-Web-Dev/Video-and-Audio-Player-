package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class XChaCha20Poly1305Key extends AeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XChaCha20Poly1305Parameters f38684a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f38685b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f38686c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f38687d;

    private XChaCha20Poly1305Key(XChaCha20Poly1305Parameters r3, SecretBytes r4, Bytes r5, Integer r6) {
        this.f38684a = r3;
        this.f38685b = r4;
        this.f38686c = r5;
        this.f38687d = r6;
    }

    public static XChaCha20Poly1305Key e(XChaCha20Poly1305Parameters.Variant r3, SecretBytes r4, Integer r5) {
        XChaCha20Poly1305Parameters.Variant r6 = XChaCha20Poly1305Parameters.Variant.f38695d;
        if (r3 == r6) goto L8;
        if (r5 != null) goto L8;
        throw new GeneralSecurityException("For given Variant " + String.valueOf(r3) + " the value of idRequirement must be non-null");
    L8:
        if (r3 != r6) goto L14;
        if (r5 == null) goto L14;
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L14:
        if (r4.c() != 32) goto L18;
        XChaCha20Poly1305Parameters r7 = XChaCha20Poly1305Parameters.c(r3);
        return new XChaCha20Poly1305Key(r7, r4, g(r7, r5), r5);
    L18:
        throw new GeneralSecurityException("XChaCha20Poly1305 key must be constructed with key of length 32 bytes, not " + r4.c());
    }

    private static Bytes g(XChaCha20Poly1305Parameters r3, Integer r4) {
        if (r3.d() != XChaCha20Poly1305Parameters.Variant.f38695d) goto L7;
        return OutputPrefixUtil.f39147a;
    L7:
        if (r3.d() != XChaCha20Poly1305Parameters.Variant.f38694c) goto L11;
        return OutputPrefixUtil.a(r4.intValue());
    L11:
        if (r3.d() != XChaCha20Poly1305Parameters.Variant.f38693b) goto L15;
        return OutputPrefixUtil.b(r4.intValue());
    L15:
        throw new IllegalStateException("Unknown Variant: " + String.valueOf(r3.d()));
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38687d;
    }

    @Override // com.google.crypto.tink.aead.AeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return h();
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.f38686c;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public /* bridge */ /* synthetic */ AeadParameters d() {
        return h();
    }

    public SecretBytes f() {
        return this.f38685b;
    }

    public XChaCha20Poly1305Parameters h() {
        return this.f38684a;
    }
}
