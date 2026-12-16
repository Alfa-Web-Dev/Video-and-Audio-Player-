package com.google.crypto.tink.aead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.Bytes;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class LegacyKmsAeadKey extends AeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final LegacyKmsAeadParameters f38624a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Bytes f38625b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Integer f38626c;

    private LegacyKmsAeadKey(LegacyKmsAeadParameters r3, Bytes r4, Integer r5) {
        this.f38624a = r3;
        this.f38625b = r4;
        this.f38626c = r5;
    }

    public static LegacyKmsAeadKey e(LegacyKmsAeadParameters r3, Integer r4) {
        if (r3.d() != LegacyKmsAeadParameters.Variant.f38629b) goto L9;
        if (r4 == null) goto L7;
        Bytes r5 = Bytes.a(ByteBuffer.allocate(5).put((byte) 1).putInt(r4.intValue()).array());
    L13:
        return new LegacyKmsAeadKey(r3, r5, r4);
    L7:
        throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
    L9:
        if (r3.d() != LegacyKmsAeadParameters.Variant.f38630c) goto L17;
        if (r4 != null) goto L15;
        r5 = Bytes.a(new byte[0]);
        goto L13
    L15:
        throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
    L17:
        throw new GeneralSecurityException("Unknown Variant: " + String.valueOf(r3.d()));
    }

    @Override // com.google.crypto.tink.Key
    public Integer a() {
        return this.f38626c;
    }

    @Override // com.google.crypto.tink.aead.AeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return f();
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public Bytes c() {
        return this.f38625b;
    }

    @Override // com.google.crypto.tink.aead.AeadKey
    public /* bridge */ /* synthetic */ AeadParameters d() {
        return f();
    }

    public LegacyKmsAeadParameters f() {
        return this.f38624a;
    }
}
