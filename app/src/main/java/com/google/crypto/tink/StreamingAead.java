package com.google.crypto.tink;

import java.io.InputStream;
import java.nio.channels.ReadableByteChannel;
import java.nio.channels.SeekableByteChannel;

/* JADX INFO: loaded from: classes4.dex */
public interface StreamingAead {
    SeekableByteChannel a(SeekableByteChannel r3, byte[] r4);

    ReadableByteChannel b(ReadableByteChannel r3, byte[] r4);

    InputStream c(InputStream r3, byte[] r4);
}
