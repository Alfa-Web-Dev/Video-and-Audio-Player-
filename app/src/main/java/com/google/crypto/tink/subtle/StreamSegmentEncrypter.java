package com.google.crypto.tink.subtle;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public interface StreamSegmentEncrypter {
    void a(ByteBuffer r3, boolean r4, ByteBuffer r5);

    void b(ByteBuffer r3, ByteBuffer r4, boolean r5, ByteBuffer r6);
}
