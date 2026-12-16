package com.google.crypto.tink.shaded.protobuf;

/* JADX INFO: loaded from: classes4.dex */
@CheckReturnValue
interface Schema<T> {
    void a(Object r3, byte[] r4, int r5, int r6, ArrayDecoders.Registers r7);

    void b(Object r3, Reader r4, ExtensionRegistryLite r5);

    void c(Object r3, Writer r4);

    boolean equals(Object r3, Object r4);

    int getSerializedSize(Object r3);

    int hashCode(Object r3);

    boolean isInitialized(Object r3);

    void makeImmutable(Object r3);

    void mergeFrom(Object r3, Object r4);

    Object newInstance();
}
