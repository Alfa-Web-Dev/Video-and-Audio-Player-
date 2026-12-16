package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import com.google.crypto.tink.util.SecretBytes;
import com.google.errorprone.annotations.Immutable;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public final class XAesGcmKey extends AeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final XAesGcmParameters f38673a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f38674b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bytes f38675c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Integer f38676d;

    private XAesGcmKey(XAesGcmParameters r3, SecretBytes r4, Bytes r5, Integer r6) {
        this.f38673a = r3;
        this.f38674b = r4;
        this.f38675c = r5;
        this.f38676d = r6;
    }

    public static XAesGcmKey e(XAesGcmParameters r3, SecretBytes r4, Integer r5) {
        XAesGcmParameters.Variant r6 = r3.d();
        XAesGcmParameters.Variant r7 = XAesGcmParameters.Variant.f38682c;
        if (r6 == r7) goto L9;
        if (r5 != null) goto L9;
        throw new GeneralSecurityException("For given Variant " + String.valueOf(r3.d()) + " the value of idRequirement must be non-null");
    L9:
        if (r3.d() != r7) goto L15;
        if (r5 == null) goto L15;
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L15:
        if (r4.c() != 32) goto L19;
        return new XAesGcmKey(r3, r4, g(r3, r5), r5);
    L19:
        throw new GeneralSecurityException("XAesGcmKey key must be constructed with key of length 32 bytes, not " + r4.c());
    }

    private static Bytes g(XAesGcmParameters r3, Integer r4) {
        if (r3.d() != XAesGcmParameters.Variant.f38682c) goto L7;
        return OutputPrefixUtil.f39147a;
    L7:
        if (r3.d() != XAesGcmParameters.Variant.f38681b) goto L11;
        return OutputPrefixUtil.b(r4.intValue());
    L11:
        throw new IllegalStateException("Unknown Variant: " + String.valueOf(r3.d()));
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38676d;
    }

    @Override // com.google.crypto.tink.aead.AeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return h();
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.f38675c;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public /* bridge */ /* synthetic */ AeadParameters d() {
        return h();
    }

    public SecretBytes f() {
        return this.f38674b;
    }

    public XAesGcmParameters h() {
        return this.f38673a;
    }
}
