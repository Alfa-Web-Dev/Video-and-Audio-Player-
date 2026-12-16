package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class te4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f15302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public se4 f15303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ff4 f15304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final gf4 f15305d;

    public te4(jf4 r3) {
        se4 r4 = se4.f14436b;
        hf4 r5 = new hf4();
        this.f15303b = r4;
        this.f15302a = 0;
        this.f15304c = r5;
        this.f15305d = r3;
    }

    public static final void c(long r21) {
        long[] r3 = {1287859999, 62941312, 437464827, 1639989268, 1644309972, 2250677397L, 189699559, 1442767057, 63299708};
        long r4 = r3[0];
        long r5 = r3[1];
        long r6 = r3[2];
        long r7 = r3[3];
        long r9 = r3[4];
        long r11 = r3[5];
        long r13 = r3[6];
        long r15 = r3[7];
        long r17 = r3[8];
        if ((r21 % (((((((~r4) & r5) | r6) + ((r4 & r7) | r9)) - r11) + r13) ^ (r15 % r17))) != 0) goto L6;
        return;
    L6:
        throw new de4();
    }

    public final void a(long r23) {
        long[] r3 = {396473730, 286500545, 1552451721, 554903104, 705169456, 2296935695L, 99228122, 1447267605, 1369321801};
        long r4 = r3[0];
        long r5 = r3[1];
        long r6 = r3[2];
        long r8 = r3[3];
        long r10 = r3[4];
        long r12 = r3[5];
        long r7 = ((((((~r4) & r5) | r6) + ((r4 & r8) | r10)) - r12) + r3[6]) ^ (r3[7] % r3[8]);
        c(r23);
        long r9 = r23 / r7;
        if (r9 < 0) goto L9;
        if (r9 > this.f15303b.f14438a.length) goto L9;
        this.f15302a = (int) r9;
        return;
    L9:
        throw new fe4();
    }

    public final long b() {
        ff4 r3 = this.f15304c;     // Catch: IndexOutOfBoundsException -> L5
        se4 r4 = this.f15303b;     // Catch: IndexOutOfBoundsException -> L5
        int r5 = this.f15302a;     // Catch: IndexOutOfBoundsException -> L5
        this.f15302a = r5 + 1;     // Catch: IndexOutOfBoundsException -> L5
        return r3.a(r4, r5);
    L5:
        e = move-exception;
        throw new fe4(e);
    }

    public final se4 b(long r11) {
        int[] r3 = {1280321648, 1509448274, 1074834733, 434689654, 67544100, 2051242925, 654558235, 1309383303, 1129033333};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r3[5], r3[6]) ^ (r3[7] % r3[8]);
        c(a() + r11);
        int r10 = this.f15302a;
        long r12 = r10;
        se4 r13 = this.f15303b;
        long r14 = (r11 >> r9) + r12;
        if (r14 > r13.f14438a.length) goto L13;
        if (r14 < r12) goto L13;
        int r15 = (int) r14;     // Catch: IndexOutOfBoundsException -> L9
        se4 r16 = this.f15304c.a(r13, r10, r15);     // Catch: IndexOutOfBoundsException -> L9
        this.f15302a = r15;
        return r16;
    L9:
        e = move-exception;
        throw new AssertionError(pe4.a("CEiv6BFfPnitUE+D"), e);
    L13:
        throw new fe4();
    }

    public final long a() {
        long[] r3 = {619290071, 707834411, 1439632642, 1857075753, 1153780034, 3220980263L, 110861465, 1431419379, 620145550};
        long r4 = r3[0];
        long r5 = r3[1];
        long r6 = r3[2];
        long r7 = r3[3];
        long r9 = r3[4];
        long r11 = r3[5];
        long r13 = r3[6];
        long r15 = r3[7];
        long r17 = r3[8];
        long r8 = ((((((~r4) & r5) | r6) + ((r4 & r7) | r9)) - r11) + r13) ^ (r15 % r17);
        return ((long) this.f15302a) * r8;
    }
}
