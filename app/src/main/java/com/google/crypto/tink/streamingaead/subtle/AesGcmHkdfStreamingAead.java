package com.google.crypto.tink.streamingaead.subtle;

import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.streamingaead.AesGcmHkdfStreamingKey;
import com.google.crypto.tink.subtle.AesGcmHkdfStreaming;

/* JADX INFO: loaded from: classes4.dex */
public final class AesGcmHkdfStreamingAead {
    public static StreamingAead a(AesGcmHkdfStreamingKey r3) {
        return AesGcmHkdfStreaming.o(r3);
    }
}
