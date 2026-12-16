package com.facebook.ads.redexgen.X;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class ZG {
    public static String[] A04;
    public int A00;
    public int A01;
    public int A02;
    public byte[] A03;

    static {
        A04 = new String[]{"6cfK2SEhcNY0t6O61IIkSh1cdjy9AVTs", "S6FRotj9S3LxkYZUIYwX0cdvC", "aXgbMraHzHmVfTDwRL7UINjwNdtKq6Qj", "iwRpyNVSDVb4jhaYl22seJzB5", "e1e9fmI8GHnDflnZGyuKFj4jIKXXBLJn", "dhtXRyTgGs6WTpWM7DETJJzdxUR7SZQj", "eCD6AOTXSD0hJrKWNappBoXtCFtNYv7T", "WMy6pEJ0P9VZ7a"};
    }

    public ZG(byte[] r3, int r4, int r5) {
        A08(r3, r4, r5);
    }

    private int A00() {
        int r4 = 0;
    L3:
        boolean r3 = A0A();
        if (A04[4].charAt(18) == 't') goto L15;
        A04[7] = "eugSG2kUTvqB10uBRDPWNd";
        if (r3 == true) goto L8;
        r4 = r4 + 1;
        goto L3
    L8:
        int r5 = (1 << r4) - 1;
        if (r4 <= 0) goto L13;
        int leadingZeros = A05(r4);
    L12:
        return r5 + leadingZeros;
    L13:
        leadingZeros = 0;
        goto L12
    L15:
        throw new RuntimeException();
    }

    private void A01() {
        if (this.A02 >= 0) goto L5;
    L13:
        boolean r3 = false;
    L11:
        AbstractC1062Ln.A08(r3);
        return;
    L5:
        if (this.A02 >= this.A01) goto L7;
    L10:
        r3 = true;
        goto L11
    L7:
        if (this.A02 != this.A01) goto L13;
        if (this.A00 != 0) goto L13;
        goto L10
    }

    private boolean A02(int r3) {
        if (2 <= r3) goto L5;
    L14:
        return false;
    L5:
        if (r3 >= this.A01) goto L14;
        if (this.A03[r3] != 3) goto L14;
        if (this.A03[r3 - 2] != 0) goto L14;
        if (this.A03[r3 - 1] != 0) goto L14;
        return true;
    }

    public final int A03() {
        int r3 = A00();
        int codeNum = r3 % 2;
        if (codeNum != 0) goto L7;
        int r4 = -1;
    L5:
        int codeNum2 = r3 + 1;
        return r4 * (codeNum2 / 2);
    L7:
        r4 = 1;
        goto L5
    }

    public final int A04() {
        return A00();
    }

    public final int A05(int r7) {
        int r5 = 0;
        int returnValue = this.A00;
        this.A00 = returnValue + r7;
    L3:
        int returnValue2 = this.A00;
        int r4 = 2;
        if (returnValue2 <= 8) goto L9;
        int returnValue3 = this.A00;
        this.A00 = returnValue3 - 8;
        byte[] r3 = this.A03;
        int returnValue4 = this.A02;
        int r6 = r3[returnValue4] & 255;
        int returnValue5 = this.A00;
        r5 = r5 | (r6 << returnValue5);
        int r8 = this.A02;
        int returnValue6 = this.A02;
        if (A02(returnValue6 + 1) == true) goto L7;
        r4 = 1;
    L7:
        this.A02 = r8 + r4;
        goto L3
    L9:
        byte[] r9 = this.A03;
        int returnValue7 = this.A02;
        int r10 = r9[returnValue7] & 255;
        int returnValue8 = this.A00;
        int r11 = r5 | (r10 >> (8 - returnValue8));
        int returnValue9 = (-1) >>> (32 - r7);
        int r12 = r11 & returnValue9;
        int returnValue10 = this.A00;
        if (returnValue10 != 8) goto L14;
        this.A00 = 0;
        int r13 = this.A02;
        int returnValue11 = this.A02;
        if (A02(returnValue11 + 1) == false) goto L16;
    L13:
        this.A02 = r13 + r4;
        goto L14
    L16:
        r4 = 1;
    L14:
        A01();
        return r12;
    }

    public final void A06() {
        int r3 = 1;
        int r4 = this.A00 + 1;
        this.A00 = r4;
        if (r4 != 8) goto L8;
        this.A00 = 0;
        int r5 = this.A02;
        if (A02(this.A02 + 1) == false) goto L7;
        r3 = 2;
    L7:
        this.A02 = r5 + r3;
    L8:
        A01();
    }

    public final void A07(int r5) {
        int r3 = this.A02;
        int r4 = r5 / 8;
        int oldByteOffset = this.A02;
        this.A02 = oldByteOffset + r4;
        int numBytes = this.A00;
        int oldByteOffset2 = r4 * 8;
        this.A00 = numBytes + (r5 - oldByteOffset2);
        int numBytes2 = this.A00;
        if (numBytes2 <= 7) goto L5;
        int oldByteOffset3 = this.A02;
        this.A02 = oldByteOffset3 + 1;
        int oldByteOffset4 = this.A00;
        this.A00 = oldByteOffset4 - 8;
    L5:
        int numBytes3 = r3 + 1;
    L6:
        int oldByteOffset5 = this.A02;
        if (numBytes3 > oldByteOffset5) goto L12;
        if (A02(numBytes3) == false) goto L11;
        int oldByteOffset6 = this.A02;
        this.A02 = oldByteOffset6 + 1;
        numBytes3 = numBytes3 + 2;
    L11:
        numBytes3 = numBytes3 + 1;
        goto L6
    L12:
        A01();
    }

    public final void A08(byte[] r3, int r4, int r5) {
        this.A03 = r3;
        this.A02 = r4;
        this.A01 = r5;
        this.A00 = 0;
        A01();
    }

    public final boolean A09() {
        int r7 = this.A02;
        int leadingZeros = this.A00;
        int r6 = 0;
    L3:
        int initialBitOffset = this.A02;
        int initialByteOffset = this.A01;
        if (initialBitOffset >= initialByteOffset) goto L8;
        if (A0A() == true) goto L8;
        r6 = r6 + 1;
    L8:
        int initialBitOffset2 = this.A02;
        int initialByteOffset2 = this.A01;
        if (initialBitOffset2 != initialByteOffset2) goto L19;
        boolean hitLimit = true;
    L11:
        this.A02 = r7;
        this.A00 = leadingZeros;
        int initialBitOffset3 = A04[7].length();
        if (initialBitOffset3 == 20) goto L21;
        A04[4] = "qlgz1R2XdR7h8Rrer08PAKYmOrQRjfIL";
        if (hitLimit == true) goto L24;
        int initialByteOffset3 = r6 * 2;
        if (A0B(initialByteOffset3 + 1) == false) goto L25;
        return true;
    L25:
        return false;
    L24:
        return false;
    L21:
        throw new RuntimeException();
    L19:
        hitLimit = false;
        goto L11
    }

    public final boolean A0A() {
        if ((this.A03[this.A02] & (128 >> this.A00)) == 0) goto L7;
        boolean returnValue = true;
    L5:
        A06();
        return returnValue;
    L7:
        returnValue = false;
        goto L5
    }

    public final boolean A0B(int r8) {
        int numBytes = this.A02;
        int oldByteOffset = r8 / 8;
        int i3 = this.A02 + oldByteOffset;
        int newBitOffset = (this.A00 + r8) - (oldByteOffset * 8);
        if (newBitOffset <= 7) goto L5;
        i3 = i3 + 1;
        newBitOffset = newBitOffset - 8;
    L5:
        int r5 = numBytes + 1;
    L7:
        if (r5 > i3) goto L19;
        if (i3 >= this.A01) goto L19;
        if (A02(r5) == false) goto L15;
        i3 = i3 + 1;
        int numBytes2 = A04[5].charAt(21);
        if (numBytes2 == 117) goto L17;
        String[] r3 = A04;
        r3[2] = "qNIfVaT7niohBV4nPcXHWNnwvet2BOdk";
        r3[6] = "8WraZM4RorbcJSgLTXU1u2Z8JWtChySX";
        r5 = r5 + 2;
        goto L15
    L17:
        throw new RuntimeException();
    L15:
        r5 = r5 + 1;
    L19:
        if (i3 >= this.A01) goto L21;
        return true;
    L21:
        if (i3 != this.A01) goto L24;
        if (newBitOffset != 0) goto L24;
        return true;
    L24:
        return false;
    }
}
