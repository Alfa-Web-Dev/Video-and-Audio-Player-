package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class AesGcmHkdfStreamingKey extends StreamingAeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesGcmHkdfStreamingParameters f41318a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f41319b;

    private AesGcmHkdfStreamingKey(AesGcmHkdfStreamingParameters r3, SecretBytes r4) {
        this.f41318a = r3;
        this.f41319b = r4;
    }

    public static AesGcmHkdfStreamingKey d(AesGcmHkdfStreamingParameters r3, SecretBytes r4) {
        if (r3.f() != r4.c()) goto L7;
        return new AesGcmHkdfStreamingKey(r3, r4);
    L7:
        throw new GeneralSecurityException("Key size mismatch");
    }

    @Override // com.google.crypto.tink.streamingaead.StreamingAeadKey, com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return f();
    }

    @Override // com.google.crypto.tink.streamingaead.StreamingAeadKey
    public /* bridge */ /* synthetic */ StreamingAeadParameters c() {
        return f();
    }

    public SecretBytes e() {
        return this.f41319b;
    }

    public AesGcmHkdfStreamingParameters f() {
        return this.f41318a;
    }
}
