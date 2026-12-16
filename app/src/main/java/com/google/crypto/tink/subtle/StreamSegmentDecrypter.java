package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface StreamSegmentDecrypter {
    void a(ByteBuffer r3, byte[] r4);

    void b(ByteBuffer r3, int r4, boolean r5, ByteBuffer r6);
}
