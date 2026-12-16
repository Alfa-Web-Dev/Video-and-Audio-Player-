package com.google.crypto.tink;

import com.google.crypto.tink.proto.Keyset;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes4.dex */
public final class BinaryKeysetWriter implements KeysetWriter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final OutputStream f38381a;

    private BinaryKeysetWriter(OutputStream r3) {
        this.f38381a = r3;
    }

    public static KeysetWriter b(OutputStream r3) {
        return new BinaryKeysetWriter(r3);
    }

    @Override // com.google.crypto.tink.KeysetWriter
    public void a(Keyset r3) {
        r3.h(this.f38381a);     // Catch: Throwable -> L5
        this.f38381a.close();
        return;
    L5:
        th = move-exception;
        this.f38381a.close();
        throw th;
    }
}
