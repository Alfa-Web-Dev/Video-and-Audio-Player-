package com.google.crypto.tink.subtle;

import com.google.crypto.tink.StreamingAead;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;

/* JADX INFO: loaded from: classes4.dex */
abstract class NonceBasedStreamingAead implements StreamingAead {
    NonceBasedStreamingAead() {
    }

    @Override // com.google.crypto.tink.StreamingAead
    public SeekableByteChannel a(SeekableByteChannel r3, byte[] r4) {
        return new StreamingAeadSeekableDecryptingChannel(this, r3, r4);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public ReadableByteChannel b(ReadableByteChannel r3, byte[] r4) {
        return new StreamingAeadDecryptingChannel(this, r3, r4);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public InputStream c(InputStream r3, byte[] r4) {
        return new StreamingAeadDecryptingStream(this, r3, r4);
    }

    public abstract int d();

    public abstract int e();

    public abstract int f();

    public abstract int g();

    public abstract int h();

    public abstract StreamSegmentDecrypter i();
}
