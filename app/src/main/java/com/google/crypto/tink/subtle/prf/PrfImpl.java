package com.google.crypto.tink.subtle.prf;

import com.google.crypto.tink.prf.Prf;
import com.google.errorprone.annotations.Immutable;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
public class PrfImpl implements Prf {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final StreamingPrf f41670a;

    private PrfImpl(StreamingPrf r3) {
        this.f41670a = r3;
    }

    private static byte[] b(InputStream r3, int r4) {
        byte[] r5 = new byte[r4];     // Catch: IOException -> L10
        int r6 = 0;
    L3:
        if (r6 >= r4) goto L9;
        int r7 = r3.read(r5, r6, r4 - r6);     // Catch: IOException -> L10
        if (r7 <= 0) goto L8;
        r6 = r6 + r7;     // Catch: IOException -> L10
        goto L3
    L8:
        throw new GeneralSecurityException("Provided StreamingPrf terminated before providing requested number of bytes.");     // Catch: IOException -> L10
    L9:
        return r5;
    L10:
        e = move-exception;
        throw new GeneralSecurityException(e);
    }

    public static PrfImpl c(StreamingPrf r3) {
        return new PrfImpl(r3);
    }

    @Override // com.google.crypto.tink.prf.Prf
    public byte[] a(byte[] r3, int r4) {
        if (r3 == null) goto L9;
        if (r4 <= 0) goto L7;
        return b(this.f41670a.a(r3), r4);
    L7:
        throw new GeneralSecurityException("Invalid outputLength specified.");
    L9:
        throw new GeneralSecurityException("Invalid input provided.");
    }
}
