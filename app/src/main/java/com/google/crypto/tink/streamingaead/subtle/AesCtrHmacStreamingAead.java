package com.google.crypto.tink.streamingaead.subtle;

import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.streamingaead.AesCtrHmacStreamingKey;
import com.google.crypto.tink.subtle.AesCtrHmacStreaming;

/* JADX INFO: loaded from: classes4.dex */
public final class AesCtrHmacStreamingAead {
    public static StreamingAead a(AesCtrHmacStreamingKey r3) {
        return AesCtrHmacStreaming.t(r3);
    }
}
