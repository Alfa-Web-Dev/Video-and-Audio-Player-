package org.jacoco.agent.rt.internal_8ff85ea.core.internal.data;

/* JADX INFO: loaded from: classes7.dex */
public final class CRC64 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final long[] f98813a = null;

    static {
        f98813a = new long[256];
        int r3 = 0;
    L3:
        if (r3 >= 256) goto L13;
        long r4 = r3;
        int r5 = 0;
    L6:
        if (r5 >= 8) goto L12;
        if ((r4 & 1) != 1) goto L10;
        r4 = (r4 >>> 1) ^ (-2882303761517117440L);
    L11:
        r5 = r5 + 1;
        goto L6
    L10:
        r4 = r4 >>> 1;
        goto L11
    L12:
        f98813a[r3] = r4;
        r3 = r3 + 1;
        goto L3
    }
}
