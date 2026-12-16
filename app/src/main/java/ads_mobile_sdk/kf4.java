package ads_mobile_sdk;

/* JADX INFO: loaded from: classes.dex */
public final class kf4 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f8602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f8603b;

    public kf4(int[] r5, int r6) {
        int r3 = g50.a(((~1725868784) & 388366562) | 739792143, (1725868784 & 1395525873) | 1087913747, 2097482064, 23637094) ^ (1550046828 % 184366026);
        int r4 = r5.length;
        if (r4 != r3) goto L6;
        this.f8602a = r6;
        this.f8603b = r5;
        return;
    L6:
        StringBuilder r7 = new StringBuilder(String.valueOf(r4).length() + 44);
        r7.append(pe4.a("Ake3rgkWMjm+UlOd1Tg3PHccqBbIRJQk3bhyKj5k"));
        r7.append(r4);
        r7.append(pe4.a("a0CvvBEaN339T0zNlXk="));
        throw new IllegalArgumentException(r7.toString());
    }

    public final void a(byte[] r25, int r26) {
        int r3 = 1333726965;
        int r4 = 1333726965;
        int r5 = 0;
        int r6 = 0;
        int r7 = 0;
        char r8 = 0;
        int r9 = 0;
        int r10 = 0;
        int r11 = 0;
        int r12 = 0;
        int r13 = 0;
        int r14 = 0;
        int r15 = 0;
        char r16 = 0;
        int r17 = 0;
        int r18 = 0;
        int r19 = 0;
        char r20 = 0;
    L4:
        if (r4 == 213576803) goto L15;
        if (r4 != r3) goto L7;
        r17 = g50.a(((~383174967) & 1245728967) | 1980973117, (383174967 & (-1471672094)) | (-156327887), -1732629454, 94086411) ^ (2083955432 % 1584251327);
        r15 = this.f8602a;
        r4 = r4 + 301325021;
        r12 = 4;
        r10 = 5;
        r14 = 3;
        r18 = 1340169305;
        r19 = 11;
        r13 = 24;
        r7 = 255;
        r16 = 2;
        r8 = 6;
        r20 = 7;
        r11 = 16;
        r9 = 8;
        r6 = r26;
        r5 = 0;
    L9:
        r3 = 1333726965;
        goto L4
    L7:
        if (r4 == 1635051986) goto L10;
        int[] r21 = this.f8603b;
        r15 = r15 + ((((r6 << r12) ^ (r6 >>> r10)) + r6) ^ (r5 + r21[r5 & r14]));
        r5 = r5 + r18;
        r6 = r6 + ((r21[(r5 >>> r19) & r14] + r5) ^ (((r15 << r12) ^ (r15 >>> r10)) + r15));
        r4 = r4 + 1405338814;
        goto L9
    L10:
        int r22 = (-1421475183) + r4;
        r4 = r4 - 1405338814;
        int r23 = r17;
        if (r5 != r23) goto L13;
        r4 = r22;
    L13:
        r17 = r23;
        goto L9
    L15:
        r25[0] = (byte) (r15 >> r13);
        r25[1] = (byte) ((((r15 >> r11) & r7) << r13) >> r13);
        r25[r16] = (byte) ((((r15 >> r9) & r7) << r13) >> r13);
        r25[r14] = (byte) (((r15 & r7) << r13) >> r13);
        r25[r12] = (byte) (r6 >> r13);
        r25[r10] = (byte) ((((r6 >> r11) & r7) << r13) >> r13);
        r25[r8] = (byte) ((((r6 >> r9) & r7) << r13) >> r13);
        r25[r20] = (byte) (((r6 & r7) << r13) >> r13);
    }
}
