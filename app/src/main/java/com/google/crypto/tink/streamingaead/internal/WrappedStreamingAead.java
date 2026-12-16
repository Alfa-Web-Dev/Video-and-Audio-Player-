package com.google.crypto.tink.streamingaead.internal;

import com.google.crypto.tink.KeyStatus;
import com.google.crypto.tink.KeysetHandleInterface;
import com.google.crypto.tink.StreamingAead;
import com.google.crypto.tink.internal.PrimitiveWrapper;
import com.google.crypto.tink.internal.Util;
import java.security.GeneralSecurityException;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public class WrappedStreamingAead {
    public static StreamingAead a(KeysetHandleInterface r5, PrimitiveWrapper.PrimitiveFactory r6) {
        if (Util.d(r5) == false) goto L22;
        ArrayList r3 = new ArrayList();
        int r4 = 0;
    L6:
        if (r4 >= r5.size()) goto L11;
        KeysetHandleInterface.Entry r7 = r5.a(r4);
        if (r7.getStatus().equals(KeyStatus.f38391b) == false) goto L10;
        r3.add((StreamingAead) r6.a(r7));
    L10:
        r4 = r4 + 1;
        goto L6
    L11:
        KeysetHandleInterface.Entry r8 = r5.b();
        if (r8 == null) goto L20;
        StreamingAead r9 = (StreamingAead) r6.a(r8);
        if (r9 == null) goto L18;
        return new StreamingAeadHelper(r3, r9);
    L18:
        throw new GeneralSecurityException("No primary set");
    L20:
        throw new GeneralSecurityException("No primary set");
    L22:
        throw new GeneralSecurityException("keyset doesn't contain a valid primary key");
    }
}
