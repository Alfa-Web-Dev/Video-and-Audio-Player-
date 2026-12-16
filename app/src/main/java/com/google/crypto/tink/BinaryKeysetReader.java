package com.google.crypto.tink;

import com.google.crypto.tink.proto.Keyset;
import com.google.crypto.tink.shaded.protobuf.ExtensionRegistryLite;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class BinaryKeysetReader implements KeysetReader {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final InputStream f38380a;

    private BinaryKeysetReader(InputStream r3) {
        this.f38380a = r3;
    }

    public static KeysetReader a(byte[] r3) {
        return new BinaryKeysetReader(new ByteArrayInputStream(r3));
    }

    @Override // com.google.crypto.tink.KeysetReader
    public Keyset read() {
        Keyset r3 = Keyset.c0(this.f38380a, ExtensionRegistryLite.b());     // Catch: Throwable -> L5
        this.f38380a.close();
        return r3;
    L5:
        th = move-exception;
        this.f38380a.close();
        throw th;
    }
}
