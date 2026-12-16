package com.google.crypto.tink;

import com.google.crypto.tink.proto.KeyData;
import com.google.crypto.tink.shaded.protobuf.ByteString;

/* JADX INFO: loaded from: classes4.dex */
public interface KeyManager<P> {
    Class a();

    KeyData b(ByteString r3);

    Object c(ByteString r3);

    String d();
}
