package com.google.crypto.tink.streamingaead;

import com.google.crypto.tink.Key;
import com.google.crypto.tink.Parameters;

/* JADX INFO: loaded from: classes4.dex */
public abstract class StreamingAeadKey extends Key {
    public StreamingAeadKey() {
    }

    @Override // com.google.crypto.tink.Key
    public final Integer a() {
        return null;
    }

    @Override // com.google.crypto.tink.Key
    public /* bridge */ /* synthetic */ Parameters b() {
        return c();
    }

    public abstract StreamingAeadParameters c();
}
