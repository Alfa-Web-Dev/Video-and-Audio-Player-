package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class if4 implements ff4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f7014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final byte[] f7015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final kf4 f7016c;

    public if4(kf4 r5) {
        this.f7014a = g50.a(((~1273207249) & 807553424) | 527532074, (1273207249 & (-301315086)) | (-809950617), 605633265, 99322766) ^ (1121147484 % 869439259);
        this.f7015b = new byte[8];
        this.f7016c = r5;
    }

    @Override // ads_mobile_sdk.ff4
    public final byte a(se4 r5, int r6) {
        int r3 = r6 >>> (g50.a(((~572660336) & 1963204073) | 810270720, (572660336 & 1168973801) | 12304896, -1027511960, 1433925857) ^ (2084420925 % 1937477084));
        if (r3 == this.f7014a) goto L6;
        this.f7016c.a(this.f7015b, r3);
        this.f7014a = r3;
    L6:
        return (byte) (((r5.a(r6) ^ this.f7015b[r6 % 8]) << 24) >> 24);
    }

    @Override // ads_mobile_sdk.ff4
    public final se4 a(se4 r6, int r7, int r8) {
        if (r7 < 0) goto L12;
        if (r7 > r8) goto L12;
        if (r8 > r6.f14438a.length) goto L12;
        int r3 = r8 - r7;
        byte[] r4 = new byte[r3];
        int r5 = 0;
    L7:
        if (r7 >= r8) goto L10;
        r4[r5] = a(r6, r7);
        r7 = r7 + 1;
        r5 = r5 + 1;
        goto L7
    L10:
        return new se4(se4.a(r4, 0, r3));
    L12:
        throw new IndexOutOfBoundsException();
    }

    @Override // ads_mobile_sdk.ff4
    public final void a(int[] r11) {
        int[] r3 = {279121308, 977409252, 830853995, -808254332, -709502440, 310477439, 4008834, 1404515797, 695748720};
        int r4 = r3[0];
        int r5 = r3[1];
        int r6 = r3[2];
        int r7 = r3[3];
        int r8 = r3[4];
        int r9 = r3[5];
        int r10 = r3[6];
        int r12 = r3[7];
        int r13 = r3[8];
        int r14 = g50.a((r5 & (~r4)) | r6, (r4 & r7) | r8, r9, r10) ^ (r12 % r13);
        this.f7016c.f8603b = r11;
        this.f7014a = r14;
    }
}
