package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.eS, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1690eS {
    public static byte[] A05;
    public static String[] A06;
    public MG A00;
    public final int A01;
    public final String A02;
    public final ArrayList<C1689eR> A03;
    public final TreeSet<ME> A04;

    public static String A00(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A05, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        if (A06[1].charAt(20) == 'A') goto L11;
        String[] r9 = A06;
        r9[0] = "oikn1IeDaTldZ49JGX0shdTwRfWMg6J3";
        r9[2] = "IDANH1eKx0Aj5KUbxLU1e6GAxb5fBg1H";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 11);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A01() {
        A05 = new byte[]{88, 12, 23, 88, 108, 78, 76, 71, 74, 75, 108, 64, 65, 91, 74, 65, 91, 109, 74, 66, 71, 78, 79, 11, 95, 68, 11, 89, 78, 69, 74, 70, 78, 11};
    }

    static {
        A06 = new String[]{"XJsIaGexGfIuS7KEZ9CJlXNx8P4Ex0vt", "60KxRcdLBeG78T2FpJswCsfbof8MgXhk", "CEtqY3eDykzysQrnjk67hSoI7J0lE8tM", "C8j3Xa", "2DALgc8JJTxTXlKdrEx8TMLlTIu8rM", "aUzT0izMM3P341UuinRxCvRfM25HKV7D", "eFiEiYnQcJqWOrmAtm9B3LsRvACfo7Re", "sVCHW3txnWQofnJyftwy8WfNGa"};
        A01();
    }

    public C1690eS(int r3, String r4) {
        this(r3, r4, MG.A03);
    }

    public C1690eS(int r3, String r4, MG r5) {
        this.A01 = r3;
        this.A02 = r4;
        this.A00 = r5;
        this.A04 = new TreeSet();
        this.A03 = new ArrayList();
    }

    public final long A02(long r13, long currentEndPosition) {
        boolean r7 = true;
        if (r13 < 0) goto L18;
        boolean r3 = true;
    L5:
        AbstractC1062Ln.A07(r3);
        String[] r4 = A06;
        String r5 = r4[5];
        String r6 = r4[6];
        if (r5.charAt(20) == r6.charAt(20)) goto L35;
        String[] r8 = A06;
        r8[7] = "bN9UoPq5LBr1HLD2ZNhWaqR2kN";
        r8[3] = "XDzBoQ";
        if (currentEndPosition < 0) goto L17;
    L9:
        AbstractC1062Ln.A07(r7);
        ME r9 = A04(r13, currentEndPosition);
        if (r9.A0B() == true) goto L12;
        long r10 = r13 + currentEndPosition;
        if (r10 >= 0) goto L22;
        r10 = Long.MAX_VALUE;
    L22:
        long queryEndPosition = r9.A02 + r9.A01;
        if (queryEndPosition >= r10) goto L30;
        Iterator<ME> r11 = this.A04.tailSet(r9, false).iterator();
    L26:
        if (r11.hasNext() == false) goto L30;
        ME r12 = r11.next();
        if (r12.A02 > queryEndPosition) goto L30;
        queryEndPosition = Math.max(queryEndPosition, r12.A02 + r12.A01);
        if (queryEndPosition < r10) goto L26;
    L30:
        return Math.min(queryEndPosition - r13, currentEndPosition);
    L12:
        if (r9.A0C() == false) goto L16;
        long r14 = Long.MAX_VALUE;
    L15:
        return -Math.min(r14, currentEndPosition);
    L16:
        r14 = r9.A01;
        goto L15
    L17:
        r7 = false;
        goto L9
    L35:
        throw new RuntimeException();
    L18:
        r3 = false;
        goto L5
    }

    public final MG A03() {
        return this.A00;
    }

    public final ME A04(long r8, long r10) {
        ME r5 = ME.A02(this.A02, r8);
        ME r4 = this.A04.floor(r5);
        if (r4 != null) goto L5;
    L7:
        ME lookupSpan = this.A04.ceiling(r5);
        if (lookupSpan == null) goto L17;
        long r3 = lookupSpan.A02 - r8;
        String[] r6 = A06;
        String r7 = r6[0];
        String r9 = r6[2];
        if (r7.charAt(6) != r9.charAt(6)) goto L12;
        A06[4] = "aVJfmdWTliU3V44lGj4S5k38mM8Ueq";
        if (r10 != (-1)) goto L18;
    L15:
        r10 = r3;
        goto L17
    L18:
        r3 = Math.min(r3, r10);
        goto L15
    L12:
        throw new RuntimeException();
    L17:
        return ME.A03(this.A02, r8, r10);
    L5:
        if ((r4.A02 + r4.A01) <= r8) goto L7;
        return r4;
    }

    public final ME A05(ME r12, long r13, boolean r15) {
        AbstractC1062Ln.A08(this.A04.remove(r12));
        File r4 = (File) AbstractC1062Ln.A01(r12.A03);
        if (r15 == false) goto L7;
        File file = r4.getParentFile();
        File r5 = ME.A04((File) AbstractC1062Ln.A01(file), this.A01, r12.A02, r13);
        if (r4.renameTo(r5) == false) goto L9;
        r4 = r5;
        goto L7
    L9:
        MV.A07(A00(4, 13, 36), A00(17, 17, 32) + r4 + A00(0, 4, Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE) + r5);
    L7:
        ME newCacheSpan = r12.A0D(r4, r13);
        this.A04.add(newCacheSpan);
        return newCacheSpan;
    }

    public final TreeSet<ME> A06() {
        return this.A04;
    }

    public final void A07(long r5) {
        int r3 = 0;
    L3:
        int i3 = this.A03.size();
        if (r3 >= i3) goto L11;
        if (this.A03.get(r3).A01 == r5) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        this.A03.remove(r3);
        return;
    L11:
        throw new IllegalStateException();
    }

    public final void A08(ME r3) {
        this.A04.add(r3);
    }

    public final boolean A09() {
        return this.A04.isEmpty();
    }

    public final boolean A0A() {
        return this.A03.isEmpty();
    }

    public final boolean A0B(long r5, long r7) {
        int r3 = 0;
    L3:
        int i3 = this.A03.size();
        if (r3 >= i3) goto L14;
        if (this.A03.get(r3).A00(r5, r7) == true) goto L7;
        r3 = r3 + 1;
        goto L3
    L7:
        String[] r4 = A06;
        String r6 = r4[7];
        String r8 = r4[3];
        int r9 = r6.length();
        int i4 = r8.length();
        if (r9 == i4) goto L13;
        A06[4] = "XKzBDetdOJOyRaULlXIUbxE0BHClvu";
        return true;
    L13:
        throw new RuntimeException();
    L14:
        return false;
    }

    public final boolean A0C(long r3, long r5) {
        int r4 = 0;
    L3:
        int i3 = this.A03.size();
        if (r4 >= i3) goto L10;
        if (this.A03.get(r4).A01(r3, r5) == true) goto L7;
        r4 = r4 + 1;
        goto L3
    L7:
        return false;
    L10:
        this.A03.add(new C1689eR(r3, r5));
        return true;
    }

    public final boolean A0D(C1683eL r5) {
        if (this.A04.remove(r5) == true) goto L5;
        return false;
    L5:
        if (r5.A03 == null) goto L8;
        r5.A03.delete();
    L8:
        if (A06[4].length() != 30) goto L10;
        String[] r3 = A06;
        r3[5] = "WdNjvezHgXv69NEjpHb7AJfIHKMKcEq5";
        r3[6] = "JZNXCd3YgV4FAej3gizlH3Yt3sinraVp";
        return true;
    L10:
        throw new RuntimeException();
    }

    public final boolean A0E(C1695eX r3) {
        MG r4 = this.A00;
        MG oldMetadata = this.A00;
        this.A00 = oldMetadata.A05(r3);
        MG oldMetadata2 = this.A00;
        return !oldMetadata2.equals(r4);
    }

    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if (r7 != null) goto L8;
    L9:
        return false;
    L8:
        if (getClass() != r7.getClass()) goto L9;
        C1690eS r8 = (C1690eS) r7;
        if (this.A01 != r8.A01) goto L16;
        String r4 = this.A02;
        String r3 = r8.A02;
        String[] r5 = A06;
        String r6 = r5[0];
        String r9 = r5[2];
        if (r6.charAt(6) != r9.charAt(6)) goto L15;
        String[] r10 = A06;
        r10[7] = "JchhdTh7s6hipszCaexu8urUMx";
        r10[3] = "iBdtFW";
        if (r4.equals(r3) == false) goto L16;
        if (this.A04.equals(r8.A04) == false) goto L16;
        if (this.A00.equals(r8.A00) == false) goto L16;
        return true;
    L15:
        throw new RuntimeException();
    L16:
        return false;
    }

    public final int hashCode() {
        int result = this.A01;
        int r3 = result * 31;
        int result2 = this.A02.hashCode();
        return ((r3 + result2) * 31) + this.A00.hashCode();
    }
}
