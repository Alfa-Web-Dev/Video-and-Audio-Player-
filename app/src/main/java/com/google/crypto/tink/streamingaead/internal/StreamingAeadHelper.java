package com.google.crypto.tink.streamingaead.internal;

import com.google.crypto.tink.StreamingAead;
import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class StreamingAeadHelper implements StreamingAead {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List f41389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final StreamingAead f41390b;

    public StreamingAeadHelper(List r3, StreamingAead r4) {
        this.f41389a = r3;
        this.f41390b = r4;
    }

    @Override // com.google.crypto.tink.StreamingAead
    public SeekableByteChannel a(SeekableByteChannel r3, byte[] r4) {
        return new SeekableByteChannelDecrypter(this.f41389a, r3, r4);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public ReadableByteChannel b(ReadableByteChannel r3, byte[] r4) {
        return new ReadableByteChannelDecrypter(this.f41389a, r3, r4);
    }

    @Override // com.google.crypto.tink.StreamingAead
    public InputStream c(InputStream r3, byte[] r4) {
        return new InputStreamDecrypter(this.f41389a, r3, r4);
    }
}
