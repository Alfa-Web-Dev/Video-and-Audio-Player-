package kotlin.text;

/* JADX INFO: loaded from: classes7.dex */
public abstract /* synthetic */ class j {
    public static /* synthetic */ long a(long r7, long r9) {
        if (r9 >= 0) goto L10;
        if ((r7 ^ Long.MIN_VALUE) >= (r9 ^ Long.MIN_VALUE)) goto L7;
        return 0;
    L7:
        return 1;
    L10:
        if (r7 >= 0) goto L12;
        int r3 = 1;
        long r4 = ((r7 >>> 1) / r9) << 1;
        if (((r7 - (r4 * r9)) ^ Long.MIN_VALUE) >= (r9 ^ Long.MIN_VALUE)) goto L18;
        r3 = 0;
    L18:
        return r4 + ((long) r3);
    L12:
        return r7 / r9;
    }
}
