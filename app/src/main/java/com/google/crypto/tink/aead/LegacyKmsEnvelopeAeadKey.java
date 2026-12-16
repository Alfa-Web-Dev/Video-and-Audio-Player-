package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.internal.OutputPrefixUtil;
import com.google.crypto.tink.util.Bytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class LegacyKmsEnvelopeAeadKey extends AeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LegacyKmsEnvelopeAeadParameters f38636a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bytes f38637b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f38638c;

    private LegacyKmsEnvelopeAeadKey(LegacyKmsEnvelopeAeadParameters r3, Bytes r4, Integer r5) {
        this.f38636a = r3;
        this.f38637b = r4;
        this.f38638c = r5;
    }

    public static LegacyKmsEnvelopeAeadKey e(LegacyKmsEnvelopeAeadParameters r3, Integer r4) {
        if (r3.e() != LegacyKmsEnvelopeAeadParameters.Variant.f38655c) goto L9;
        if (r4 != null) goto L7;
        Bytes r5 = OutputPrefixUtil.f39147a;
    L13:
        return new LegacyKmsEnvelopeAeadKey(r3, r5, r4);
    L7:
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L9:
        if (r3.e() != LegacyKmsEnvelopeAeadParameters.Variant.f38654b) goto L17;
        if (r4 == null) goto L15;
        r5 = OutputPrefixUtil.b(r4.intValue());
        goto L13
    L15:
        throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
    L17:
        throw new GeneralSecurityException("Unknown Variant: " + String.valueOf(r3.e()));
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38638c;
    }

    @Override // com.google.crypto.tink.aead.AeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return f();
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.f38637b;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public /* bridge */ /* synthetic */ AeadParameters d() {
        return f();
    }

    public LegacyKmsEnvelopeAeadParameters f() {
        return this.f38636a;
    }
}
