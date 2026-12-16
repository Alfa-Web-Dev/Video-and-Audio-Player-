package kotlinx.serialization.json.internal;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class e {
    public static /* synthetic */ String a(long r10, int r12) {
        if (r10 != 0) goto L6;
        return "0";
    L6:
        if (r10 <= 0) goto L10;
        return Long.toString(r10, r12);
    L10:
        if (r12 >= 2) goto L12;
    L13:
        r12 = 10;
    L14:
        int r3 = 64;
        char[] r4 = new char[64];
        int r5 = r12 - 1;
        if ((r12 & r5) != 0) goto L21;
        int r6 = Integer.numberOfTrailingZeros(r12);
    L17:
        r3 = r3 - 1;
        r4[r3] = Character.forDigit(((int) r10) & r5, r12);
        r10 = r10 >>> r6;
        if (r10 != 0) goto L17;
    L29:
        return new String(r4, r3, 64 - r3);
    L21:
        if ((r12 & 1) != 0) goto L23;
        long r7 = (r10 >>> 1) / ((long) (r12 >>> 1));
    L24:
        long r8 = r12;
        r4[63] = Character.forDigit((int) (r10 - (r7 * r8)), r12);
        r3 = 63;
    L26:
        if (r7 <= 0) goto L29;
        r3 = r3 - 1;
        r4[r3] = Character.forDigit((int) (r7 % r8), r12);
        r7 = r7 / r8;
        goto L26
    L23:
        r7 = kotlin.text.j.a(r10, r12);
        goto L24
    L12:
        if (r12 <= 36) goto L14;
        goto L13
    }
}
