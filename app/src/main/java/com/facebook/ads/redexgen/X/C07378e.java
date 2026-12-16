package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.8e, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C07378e implements Q3 {
    public static String[] A07;
    public int A00;
    public int A01;
    public long A02;
    public byte[] A03;
    public final long A04;
    public final T8 A05;
    public final byte[] A06;

    static {
        A07 = new String[]{"NSnLbilPUjcTj06JzEIfGMXhD0l0FhYd", "u7qJdEPLTAj1fLwFI4TIDcQPHh319i", "xHHK7pKSUEJecMw3", "xs1tR1jlgWpWX8uOT6x8GXo2ahz15pgx", "t6B5NiVvuJ632Xc1TESSqSbMpRgb08am", "nCicYR5x", "d", "EcttRbUZvqemmwRQ23UaNYmwdCvKctKD"};
    }

    public C07378e(T8 r8, long r9, long r11) {
        this(r8, r9, r11, false);
    }

    public C07378e(T8 r3, long r4, long r5, boolean r7) {
        this.A05 = r3;
        this.A02 = r4;
        this.A04 = r5;
        this.A03 = new byte[65536];
        this.A06 = new byte[4096];
    }

    private int A00(int r3) {
        int bytesSkipped = Math.min(this.A00, r3);
        A05(bytesSkipped);
        return bytesSkipped;
    }

    private int A01(byte[] r4, int r5, int r6) {
        if (this.A00 != 0) goto L5;
        return 0;
    L5:
        int r3 = Math.min(this.A00, r6);
        System.arraycopy(this.A03, 0, r4, r5, r3);
        A05(r3);
        return r3;
    }

    private int A02(byte[] r3, int r4, int r5, int r6, boolean r7) throws IOException {
        if (Thread.interrupted() == true) goto L14;
        int r8 = this.A05.read(r3, r4 + r6, r5 - r6);
        if (r8 != (-1)) goto L12;
        if (r6 != 0) goto L10;
        if (r7 == false) goto L10;
        return -1;
    L10:
        throw new EOFException();
    L12:
        return r6 + r8;
    L14:
        throw new InterruptedIOException();
    }

    private void A03(int r5) {
        if (r5 == (-1)) goto L6;
        this.A02 += (long) r5;
        return;
    }

    private void A04(int r5) {
        int r3 = this.A01 + r5;
        int requiredLength = this.A03.length;
        if (r3 <= requiredLength) goto L6;
        int requiredLength2 = this.A03.length;
        int requiredLength3 = 524288 + r3;
        int newPeekCapacity = N1.A07(requiredLength2 * 2, 65536 + r3, requiredLength3);
        this.A03 = Arrays.copyOf(this.A03, newPeekCapacity);
        return;
    }

    private void A05(int r6) {
        this.A00 -= r6;
        this.A01 = 0;
        byte[] r3 = this.A03;
        if (this.A00 >= (this.A03.length - 524288)) goto L5;
        r3 = new byte[this.A00 + 65536];
    L5:
        byte[] newPeekBuffer = this.A03;
        System.arraycopy(newPeekBuffer, r6, r3, 0, this.A00);
        this.A03 = r3;
    }

    public final boolean A06(int r7, boolean r8) throws IOException {
        int r4 = A00(r7);
    L4:
        if (r4 >= r7) goto L7;
        if (r4 == (-1)) goto L7;
        int bytesSkipped = this.A06.length;
        int r3 = Math.min(r7, bytesSkipped + r4);
        r4 = A02(this.A06, -r4, r3, r4, r8);
    L7:
        A03(r4);
        if (r4 == (-1)) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final void A4X(int r3) throws IOException {
        A4Y(r3, false);
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final boolean A4Y(int r8, boolean r9) throws IOException {
        A04(r8);
        int r5 = this.A00 - this.A01;
    L3:
        if (r5 >= r8) goto L9;
        r5 = A02(this.A03, this.A01, r8, r5, r9);
        if (r5 == (-1)) goto L6;
        int bytesPeeked = this.A01;
        this.A00 = bytesPeeked + r5;
        goto L3
    L6:
        return false;
    L9:
        int r3 = this.A01 + r8;
        if (A07[7].charAt(14) == 'S') goto L14;
        A07[3] = "xqdMk2X1jm5MI0pfv80L2ComanMZ0Kqm";
        this.A01 = r3;
        return true;
    L14:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final long A90() {
        return this.A04;
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final long A9L() {
        return this.A02 + ((long) this.A01);
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final long A9Q() {
        return this.A02;
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final Uri AA2() {
        return this.A05.AA2();
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final int AI6(byte[] r7, int r8, int r9) throws IOException {
        A04(r9);
        int bytesPeeked = this.A00 - this.A01;
        if (bytesPeeked != 0) goto L8;
        int r3 = A02(this.A03, this.A01, r9, 0, true);
        if (r3 != (-1)) goto L7;
        return -1;
    L7:
        int peekBufferRemainingBytes = this.A00;
        this.A00 = peekBufferRemainingBytes + r3;
    L9:
        byte[] r4 = this.A03;
        int peekBufferRemainingBytes2 = this.A01;
        System.arraycopy(r4, peekBufferRemainingBytes2, r7, r8, r3);
        int peekBufferRemainingBytes3 = this.A01;
        this.A01 = peekBufferRemainingBytes3 + r3;
        return r3;
    L8:
        r3 = Math.min(r9, bytesPeeked);
        goto L9
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final void AI7(byte[] r3, int r4, int r5) throws IOException {
        AI8(r3, r4, r5, false);
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final boolean AI8(byte[] r3, int r4, int r5, boolean r6) throws IOException {
        if (A4Y(r5, r6) == true) goto L6;
        return false;
    L6:
        System.arraycopy(this.A03, this.A01 - r5, r3, r4, r5);
        return true;
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final boolean AIf(byte[] r7, int r8, int r9, boolean r10) throws IOException {
        int r4 = A01(r7, r8, r9);
    L4:
        if (r4 >= r9) goto L7;
        if (r4 == (-1)) goto L7;
        r4 = A02(r7, r8, r9, r4, r10);
    L7:
        A03(r4);
        if (r4 == (-1)) goto L11;
        return true;
    L11:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final void AK4() {
        this.A01 = 0;
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final int ALJ(int r7) throws IOException {
        int r3 = A00(r7);
        if (r3 != 0) goto L5;
        byte[] r4 = this.A06;
        int bytesSkipped = this.A06.length;
        r3 = A02(r4, 0, Math.min(r7, bytesSkipped), 0, true);
    L5:
        A03(r3);
        if (A07[7].charAt(14) == 'S') goto L10;
        A07[7] = "NijKbpcTSG97VPyZ2VOYyVvidztZu1Gm";
        return r3;
    L10:
        throw new RuntimeException();
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final void ALM(int r3) throws IOException {
        A06(r3, false);
    }

    @Override // com.facebook.ads.redexgen.X.Q3, com.facebook.ads.redexgen.X.KR
    public final int read(byte[] r7, int r8, int r9) throws IOException {
        int bytesRead = A01(r7, r8, r9);
        if (bytesRead != 0) goto L5;
        bytesRead = A02(r7, r8, r9, 0, true);
    L5:
        A03(bytesRead);
        return bytesRead;
    }

    @Override // com.facebook.ads.redexgen.X.Q3
    public final void readFully(byte[] r3, int r4, int r5) throws IOException {
        AIf(r3, r4, r5, false);
    }
}
