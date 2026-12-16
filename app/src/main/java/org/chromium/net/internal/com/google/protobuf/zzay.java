package org.chromium.net.internal.com.google.protobuf;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes7.dex */
public final class zzay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final byte[] f98393a = null;

    static {
        byte[] r3 = new byte[0];
        f98393a = r3;
        ByteBuffer.wrap(r3);
        zzu.g(r3, 0, 0, false);
    }

    public static int a(boolean r3) {
        if (r3 == false) goto L5;
        return 1231;
    L5:
        return 1237;
    }

    static int b(int r3, byte[] r4, int r5, int r6) {
        int r7 = r5;
    L4:
        if (r7 >= (r5 + r6)) goto L6;
        r3 = (r3 * 31) + r4[r7];
        r7 = r7 + 1;
        goto L4
    L6:
        return r3;
    }
}
