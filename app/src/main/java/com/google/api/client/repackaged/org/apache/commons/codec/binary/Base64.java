package com.google.api.client.repackaged.org.apache.commons.codec.binary;

/* JADX INFO: loaded from: classes4.dex */
public class Base64 extends BaseNCodec {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    static final byte[] f35436r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final byte[] f35437s = null;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final byte[] f35438t = null;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static final byte[] f35439u = null;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final byte[] f35440l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final byte[] f35441m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final byte[] f35442n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f35443o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f35444p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f35445q;

    static {
        f35436r = new byte[]{13, 10};
        f35437s = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
        f35438t = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 45, 95};
        f35439u = new byte[]{-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 62, -1, 62, -1, 63, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, -1, -1, -1, -1, -1, -1, -1, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, -1, -1, -1, -1, 63, -1, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 42, 43, 44, 45, 46, 47, 48, 49, 50, 51};
    }

    public Base64() {
        this(0);
    }

    public static byte[] o(String r3) {
        return new Base64().d(r3);
    }

    public static byte[] p(byte[] r3, boolean r4) {
        return q(r3, r4, false);
    }

    public static byte[] q(byte[] r3, boolean r4, boolean r5) {
        return r(r3, r4, r5, Integer.MAX_VALUE);
    }

    public static byte[] r(byte[] r4, boolean r5, boolean r6, int r7) {
        if (r4 != null) goto L4;
    L15:
        return r4;
    L4:
        if (r4.length == 0) goto L15;
        if (r5 == false) goto L8;
        Base64 r8 = new Base64(r6);
    L9:
        long r3 = r8.j(r4);
        if (r3 > r7) goto L14;
        return r8.g(r4);
    L14:
        throw new IllegalArgumentException("Input array too big, the output array would be bigger (" + r3 + ") than the specified maximum size of " + r7);
    L8:
        r8 = new Base64(0, f35436r, r6);
        goto L9
    }

    public static String s(byte[] r3) {
        return StringUtils.e(p(r3, false));
    }

    public static String t(byte[] r3) {
        return StringUtils.e(q(r3, false, true));
    }

    @Override // com.google.api.client.repackaged.org.apache.commons.codec.binary.BaseNCodec
    void c(byte[] r10, int r11, int r12) {
        if (this.f35454i == false) goto L6;
        return;
    L6:
        if (r12 >= 0) goto L8;
        this.f35454i = true;
    L8:
        int r3 = 0;
    L10:
        if (r3 >= r12) goto L24;
        h(this.f35443o);
        int r4 = r11 + 1;
        byte r13 = r10[r11];
        if (r13 == 61) goto L13;
        if (r13 < 0) goto L22;
        byte[] r5 = f35439u;
        if (r13 >= r5.length) goto L22;
        byte r14 = r5[r13];
        if (r14 < 0) goto L22;
        int r6 = (this.f35456k + 1) % 4;
        this.f35456k = r6;
        int r7 = (this.f35445q << 6) + r14;
        this.f35445q = r7;
        if (r6 != 0) goto L22;
        byte[] r15 = this.f35451f;
        int r8 = this.f35452g;
        int r9 = r8 + 1;
        this.f35452g = r9;
        r15[r8] = (byte) ((r7 >> 16) & 255);
        int r16 = r8 + 2;
        this.f35452g = r16;
        r15[r9] = (byte) ((r7 >> 8) & 255);
        this.f35452g = r8 + 3;
        r15[r16] = (byte) (r7 & 255);
    L22:
        r3 = r3 + 1;
        r11 = r4;
        goto L10
    L13:
        this.f35454i = true;
    L24:
        if (this.f35454i == true) goto L26;
        return;
    L26:
        if (this.f35456k == 0) goto L43;
        h(this.f35443o);
        int r17 = this.f35456k;
        if (r17 == 2) goto L33;
        if (r17 != 3) goto L45;
        int r18 = this.f35445q;
        int r19 = r18 >> 2;
        this.f35445q = r19;
        byte[] r20 = this.f35451f;
        int r21 = this.f35452g;
        int r22 = r21 + 1;
        this.f35452g = r22;
        r20[r21] = (byte) ((r18 >> 10) & 255);
        this.f35452g = r21 + 2;
        r20[r22] = (byte) (r19 & 255);
        return;
    L45:
        return;
    L33:
        int r110 = this.f35445q >> 4;
        this.f35445q = r110;
        byte[] r111 = this.f35451f;
        int r112 = this.f35452g;
        this.f35452g = r112 + 1;
        r111[r112] = (byte) (r110 & 255);
        return;
    }

    @Override // com.google.api.client.repackaged.org.apache.commons.codec.binary.BaseNCodec
    void f(byte[] r11, int r12, int r13) {
        if (this.f35454i == false) goto L6;
        return;
    L6:
        if (r13 >= 0) goto L28;
        this.f35454i = true;
        if (this.f35456k == 0) goto L10;
    L12:
        h(this.f35444p);
        int r14 = this.f35452g;
        int r15 = this.f35456k;
        if (r15 != 1) goto L15;
        byte[] r16 = this.f35451f;
        int r3 = r14 + 1;
        this.f35452g = r3;
        byte[] r4 = this.f35440l;
        int r5 = this.f35445q;
        r16[r14] = r4[(r5 >> 2) & 63];
        int r6 = r14 + 2;
        this.f35452g = r6;
        r16[r3] = r4[(r5 << 4) & 63];
        if (r4 != f35437s) goto L23;
        int r7 = r14 + 3;
        this.f35452g = r7;
        r16[r6] = 61;
        this.f35452g = r14 + 4;
        r16[r7] = 61;
    L23:
        int r17 = this.f35455j;
        int r18 = this.f35452g;
        int r19 = r17 + (r18 - r14);
        this.f35455j = r19;
        if (this.f35449d <= 0) goto L40;
        if (r19 <= 0) goto L46;
        byte[] r110 = this.f35442n;
        System.arraycopy(r110, 0, this.f35451f, r18, r110.length);
        this.f35452g += this.f35442n.length;
        return;
    L46:
        return;
    L40:
        return;
    L15:
        if (r15 != 2) goto L23;
        byte[] r111 = this.f35451f;
        int r8 = r14 + 1;
        this.f35452g = r8;
        byte[] r9 = this.f35440l;
        int r10 = this.f35445q;
        r111[r14] = r9[(r10 >> 10) & 63];
        int r20 = r14 + 2;
        this.f35452g = r20;
        r111[r8] = r9[(r10 >> 4) & 63];
        int r21 = r14 + 3;
        this.f35452g = r21;
        r111[r20] = r9[(r10 << 2) & 63];
        if (r9 != f35437s) goto L23;
        this.f35452g = r14 + 4;
        r111[r21] = 61;
        goto L23
    L10:
        if (this.f35449d != 0) goto L12;
        return;
    L28:
        int r22 = 0;
    L29:
        if (r22 >= r13) goto L49;
        h(this.f35444p);
        int r23 = (this.f35456k + 1) % 3;
        this.f35456k = r23;
        int r24 = r12 + 1;
        int r112 = r11[r12];
        if (r112 >= 0) goto L33;
        r112 = r112 + 256;
    L33:
        int r25 = (this.f35445q << 8) + r112;
        this.f35445q = r25;
        if (r23 != 0) goto L39;
        byte[] r113 = this.f35451f;
        int r26 = this.f35452g;
        int r27 = r26 + 1;
        this.f35452g = r27;
        byte[] r28 = this.f35440l;
        r113[r26] = r28[(r25 >> 18) & 63];
        int r29 = r26 + 2;
        this.f35452g = r29;
        r113[r27] = r28[(r25 >> 12) & 63];
        int r30 = r26 + 3;
        this.f35452g = r30;
        r113[r29] = r28[(r25 >> 6) & 63];
        int r31 = r26 + 4;
        this.f35452g = r31;
        r113[r30] = r28[r25 & 63];
        int r32 = this.f35455j + 4;
        this.f35455j = r32;
        int r33 = this.f35449d;
        if (r33 <= 0) goto L39;
        if (r33 > r32) goto L39;
        byte[] r34 = this.f35442n;
        System.arraycopy(r34, 0, r113, r31, r34.length);
        this.f35452g += this.f35442n.length;
        this.f35455j = 0;
    L39:
        r22 = r22 + 1;
        r12 = r24;
        goto L29
    }

    @Override // com.google.api.client.repackaged.org.apache.commons.codec.binary.BaseNCodec
    protected boolean k(byte r3) {
        if (r3 < 0) goto L9;
        byte[] r4 = this.f35441m;
        if (r3 < r4.length) goto L6;
        return false;
    L6:
        if (r4[r3] == (-1)) goto L12;
        return true;
    L12:
        return false;
    L9:
        return false;
    }

    public Base64(boolean r3) {
        this(76, f35436r, r3);
    }

    public Base64(int r3) {
        this(r3, f35436r);
    }

    public Base64(int r3, byte[] r4) {
        this(r3, r4, false);
    }

    public Base64(int r5, byte[] r6, boolean r7) {
        if (r6 != null) goto L5;
        int r3 = 0;
    L6:
        super(3, 4, r5, r3);
        this.f35441m = f35439u;
        if (r6 != null) goto L9;
        this.f35444p = 4;
        this.f35442n = null;
    L16:
        this.f35443o = this.f35444p - 1;
        if (r7 == false) goto L19;
        byte[] r8 = f35438t;
    L20:
        this.f35440l = r8;
        return;
    L19:
        r8 = f35437s;
        goto L20
    L9:
        if (b(r6) == true) goto L14;
        if (r5 <= 0) goto L12;
        this.f35444p = r6.length + 4;
        byte[] r9 = new byte[r6.length];
        this.f35442n = r9;
        System.arraycopy(r6, 0, r9, 0, r6.length);
        goto L16
    L12:
        this.f35444p = 4;
        this.f35442n = null;
        goto L16
    L14:
        throw new IllegalArgumentException("lineSeparator must not contain base64 characters: [" + StringUtils.e(r6) + "]");
    L5:
        r3 = r6.length;
        goto L6
    }
}
