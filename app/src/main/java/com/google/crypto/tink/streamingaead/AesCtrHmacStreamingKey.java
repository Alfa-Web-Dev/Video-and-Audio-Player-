package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.Parameters;
import com.google.crypto.tink.util.SecretBytes;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCtrHmacStreamingKey extends StreamingAeadKey {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AesCtrHmacStreamingParameters f41297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SecretBytes f41298b;

    private AesCtrHmacStreamingKey(AesCtrHmacStreamingParameters r3, SecretBytes r4) {
        this.f41297a = r3;
        this.f41298b = r4;
    }

    public static AesCtrHmacStreamingKey d(AesCtrHmacStreamingParameters r3, SecretBytes r4) {
        if (r3.h() != r4.c()) goto L7;
        return new AesCtrHmacStreamingKey(r3, r4);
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
        return this.f41298b;
    }

    public AesCtrHmacStreamingParameters f() {
        return this.f41297a;
    }
}
