package org.chromium.net.internal.com.google.protobuf;

import java.nio.charset.StandardCharsets;

/* JADX INFO: loaded from: classes7.dex */
class zzcx {
    protected static final int a(String r3, byte[] r4, int r5, int r6) {
        byte[] r7 = r3.getBytes(StandardCharsets.UTF_8);
        int r8 = r7.length;
        if ((r8 - r5) > r6) goto L7;
        System.arraycopy(r7, 0, r4, r5, r8);
        return r5 + r8;
    L7:
        throw new ArrayIndexOutOfBoundsException("Not enough space in output buffer to encode UTF-8 string");
    }
}
