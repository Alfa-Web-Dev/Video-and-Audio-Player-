package androidx.datastore.preferences.protobuf;

import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@CheckReturnValue
interface Schema<T> {
    boolean equals(T r3, T r4);

    int getSerializedSize(T r3);

    int hashCode(T r3);

    boolean isInitialized(T r3);

    void makeImmutable(T r3);

    void mergeFrom(T r3, Reader r4, ExtensionRegistryLite r5) throws IOException;

    void mergeFrom(T r3, T r4);

    void mergeFrom(T r3, byte[] r4, int r5, int r6, ArrayDecoders.Registers r7) throws IOException;

    T newInstance();

    void writeTo(T r3, Writer r4) throws IOException;
}
