package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class J4 implements InterfaceC1945ie {
    public static byte[] A08;
    public static String[] A09;
    public int A00;
    public InterfaceC1853h7<C1923iH> A01;
    public final InterfaceC1922iG A02;
    public final Cif A03;

    @Nullable
    public final Runnable A04;
    public final ArrayList<C1923iH> A05;
    public final ArrayList<C1923iH> A06;
    public final boolean A07;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A08, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 66);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A08 = new byte[]{-100, -75, -78, -75, -74, -66, -75, 103, -68, -73, -85, -88, -69, -84, 103, -74, -73, 103, -69, -64, -73, -84, 103, -83, -74, -71, 103, -44, -45, -47, -34, -123, -41, -54, -46, -44, -37, -54, -123, -58, -45, -55, -123, -38, -43, -55, -58, -39, -54, -123, -44, -43, -40, -123, -56, -58, -45, -123, -57, -54, -123, -55, -50, -40, -43, -58, -39, -56, -51, -54, -55, -123, -50, -45, -123, -53, -50, -41, -40, -39, -123, -43, -58, -40, -40, -24, -23, -103, -20, -31, -24, -18, -27, -35, -103, -37, -34, -103, -21, -34, -26, -24, -17, -34, -103, -24, -21, -103, -18, -23, -35, -38, -19, -34, -89, 30, 19, 26, 32, 23, 15, -53, 25, 26, 31, -53, 15, 20, 30, 27, 12, 31, 14, 19, -53, 12, 15, 15, -53, 26, 29, -53, 24, 26, 33, 16, -53, 17, 26, 29, -53, 27, 29, 16, -53, 23, 12, 36, 26, 32, 31};
    }

    static {
        A09 = new String[]{"X1JWoRd1RTsi5LXg3YfkE890Z0SkAp6s", "8cHG76lMVFwKxBGRg2kgut24eHhxfbd", "G9TzZa55JFGh4eGgvGtqHGY1m3qrW6LM", "T7A4lgHZzGr7V1uQcw7LfDSO4lerGRH7", "wT7nveBXif1G6UL4LkiEJi9kfhK", "XR1Jqmc9zxsTs7lfyBsyi3NvUHLKhP3K", "pVA6ZWYUVwE4UScIoRBBosOqE3FsfWwK", "nWmw"};
        A03();
    }

    public J4(InterfaceC1922iG r3) {
        this(r3, false);
    }

    public J4(InterfaceC1922iG r3, boolean r4) {
        this.A01 = new JJ(30);
        this.A05 = new ArrayList();
        this.A06 = new ArrayList();
        this.A00 = 0;
        this.A02 = r3;
        this.A07 = r4;
        this.A03 = new Cif(this);
    }

    private int A00(int r7, int r8) {
        int count = this.A06.size();
        int r3 = count - 1;
    L4:
        if (r3 < 0) goto L48;
        C1923iH r4 = this.A06.get(r3);
        int count2 = r4.A00;
        if (count2 != 8) goto L32;
        int r5 = r4.A02;
        int count3 = r4.A01;
        if (r5 >= count3) goto L31;
        int r6 = r4.A02;
        int count4 = r4.A01;
    L10:
        if (r7 < r6) goto L25;
        if (r7 > count4) goto L25;
        int count5 = r4.A02;
        if (r6 != count5) goto L20;
        if (r8 != 1) goto L18;
        int count6 = r4.A01;
        r4.A01 = count6 + 1;
    L16:
        r7 = r7 + 1;
    L17:
        r3 = r3 - 1;
        goto L4
    L18:
        if (r8 != 2) goto L16;
        int count7 = r4.A01;
        r4.A01 = count7 - 1;
        goto L16
    L20:
        if (r8 != 1) goto L23;
        int count8 = r4.A02;
        r4.A02 = count8 + 1;
    L22:
        r7 = r7 - 1;
        goto L17
    L23:
        if (r8 != 2) goto L22;
        int count9 = r4.A02;
        r4.A02 = count9 - 1;
    L25:
        int count10 = r4.A02;
        if (r7 >= count10) goto L17;
        if (r8 != 1) goto L29;
        int count11 = r4.A02;
        r4.A02 = count11 + 1;
        int count12 = r4.A01;
        r4.A01 = count12 + 1;
        goto L17
    L29:
        if (r8 != 2) goto L17;
        int count13 = r4.A02;
        r4.A02 = count13 - 1;
        int count14 = r4.A01;
        r4.A01 = count14 - 1;
        goto L17
    L31:
        r6 = r4.A01;
        count4 = r4.A02;
        goto L10
    L32:
        int count15 = r4.A02;
        if (count15 > r7) goto L44;
        int count16 = r4.A00;
        if (count16 != 1) goto L41;
        int r9 = r4.A01;
        int i3 = A09[7].length();
        if (i3 != 4) goto L39;
        A09[7] = "N0sU";
        r7 = r7 - r9;
        goto L17
    L39:
        throw new RuntimeException();
    L41:
        int count17 = r4.A00;
        if (count17 != 2) goto L17;
        int count18 = r4.A01;
        r7 = r7 + count18;
        goto L17
    L44:
        if (r8 != 1) goto L46;
        int count19 = r4.A02;
        r4.A02 = count19 + 1;
        goto L17
    L46:
        if (r8 != 2) goto L17;
        int count20 = r4.A02;
        r4.A02 = count20 - 1;
        goto L17
    L48:
        int r10 = this.A06.size() - 1;
    L49:
        if (r10 < 0) goto L61;
        C1923iH r11 = this.A06.get(r10);
        int count21 = r11.A00;
        if (count21 != 8) goto L58;
        int i4 = r11.A01;
        int count22 = r11.A02;
        if (i4 == count22) goto L56;
        int count23 = r11.A01;
        if (count23 < 0) goto L56;
    L57:
        r10 = r10 - 1;
    L56:
        this.A06.remove(r10);
        AIk(r11);
        goto L57
    L58:
        int count24 = r11.A01;
        if (count24 > 0) goto L57;
        this.A06.remove(r10);
        AIk(r11);
        goto L57
    L61:
        return r7;
    }

    private final int A01(int r8, int r9) {
        int r6 = this.A06.size();
    L3:
        if (r9 >= r6) goto L32;
        C1923iH r5 = this.A06.get(r9);
        int i3 = r5.A00;
        if (i3 != 8) goto L16;
        int count = r5.A02;
        if (count != r8) goto L10;
        r8 = r5.A01;
    L9:
        r9 = r9 + 1;
        goto L3
    L10:
        int count2 = r5.A02;
        if (count2 >= r8) goto L13;
        r8 = r8 - 1;
    L13:
        int count3 = r5.A01;
        if (count3 > r8) goto L9;
        r8 = r8 + 1;
        goto L9
    L16:
        int count4 = r5.A02;
        if (count4 > r8) goto L9;
        int i4 = r5.A00;
        if (i4 != 2) goto L25;
        int i5 = r5.A02;
        int count5 = r5.A01;
        if (r8 < (i5 + count5)) goto L22;
        int count6 = r5.A01;
        r8 = r8 - count6;
        goto L9
    L22:
        return -1;
    L25:
        int r4 = r5.A00;
        String[] r3 = A09;
        String r7 = r3[6];
        String r10 = r3[5];
        int i6 = r7.charAt(31);
        int count7 = r10.charAt(31);
        if (i6 != count7) goto L28;
        A09[1] = "6d2Cvy1MfGwOem3AHh21iiz4RwVuOhP";
        if (r4 != 1) goto L9;
        int count8 = r5.A01;
        r8 = r8 + count8;
        goto L9
    L28:
        throw new RuntimeException();
    L32:
        return r8;
    }

    private void A04(C1923iH r3) {
        A09(r3);
    }

    private void A05(C1923iH r3) {
        A09(r3);
    }

    private void A06(C1923iH r11) {
        int r8 = r11.A02;
        int r7 = 0;
        int r9 = r11.A02;
        int tmpStart = r11.A01;
        int r10 = r9 + tmpStart;
        byte r6 = -1;
        int r5 = r11.A02;
    L4:
        if (r5 >= r10) goto L19;
        int tmpEnd = 0;
        if (this.A02.A79(r5) == null) goto L8;
    L9:
        if (r6 != 0) goto L11;
        A08(ADb(2, r8, r7, null));
        tmpEnd = 1;
    L11:
        r6 = 1;
    L12:
        if (tmpEnd == 0) goto L15;
        r5 = r5 - r7;
        r10 = r10 - r7;
        r7 = 1;
    L14:
        r5 = r5 + 1;
        goto L4
    L15:
        r7 = r7 + 1;
        goto L14
    L8:
        if (A0C(r5) == true) goto L9;
        if (r6 != 1) goto L18;
        A09(ADb(2, r8, r7, null));
        tmpEnd = 1;
    L18:
        r6 = 0;
        goto L12
    L19:
        int tmpStart2 = r11.A01;
        if (r7 == tmpStart2) goto L22;
        AIk(r11);
        r11 = ADb(2, r8, r7, null);
    L22:
        if (r6 != 0) goto L25;
        A08(r11);
        return;
    L25:
        A09(r11);
    }

    private void A07(C1923iH r10) {
        int r7 = r10.A02;
        int r6 = 0;
        int r5 = r10.A02;
        int tmpStart = r10.A01;
        int r8 = r5 + tmpStart;
        byte r9 = -1;
        int position = r10.A02;
    L3:
        String[] r3 = A09;
        String r4 = r3[6];
        String r11 = r3[5];
        int tmpCount = r4.charAt(31);
        int tmpStart2 = r11.charAt(31);
        if (tmpCount != tmpStart2) goto L6;
        A09[0] = "QVMb2fRXyzWHiAZPpRD1aZXDVthvAAWC";
        if (position >= r8) goto L20;
        if (this.A02.A79(position) == null) goto L12;
    L13:
        if (r9 != 0) goto L15;
        A08(ADb(4, r7, r6, r10.A03));
        r6 = 0;
        r7 = position;
    L15:
        r9 = 1;
    L16:
        r6 = r6 + 1;
        position = position + 1;
        goto L3
    L12:
        if (A0C(position) == true) goto L13;
        if (r9 != 1) goto L19;
        A09(ADb(4, r7, r6, r10.A03));
        r6 = 0;
        r7 = position;
    L19:
        r9 = 0;
        goto L16
    L20:
        int tmpStart3 = r10.A01;
        if (r6 == tmpStart3) goto L23;
        Object r12 = r10.A03;
        AIk(r10);
        r10 = ADb(4, r7, r6, r12);
    L23:
        if (r9 != 0) goto L26;
        A08(r10);
        return;
    L26:
        A09(r10);
        return;
    L6:
        throw new RuntimeException();
    }

    private void A08(C1923iH r10) {
        if (r10.A00 == 1) goto L47;
        int r3 = r10.A00;
        if (A09[4].length() == 28) goto L45;
        A09[7] = "fuh7";
        if (r3 == 8) goto L47;
        int offsetPositionForPartial = A00(r10.A02, r10.A00);
        int tmpCnt = 1;
        int positionMultiplier = r10.A02;
        int tmpStart = r10.A00;
        switch(tmpStart) {
            case 2: goto L13;
            case 3: goto L11;
            case 4: goto L12;
            default: goto L11;
        };
    L12:
        int r8 = 1;
    L14:
        int p3 = 1;
    L15:
        int tmpStart2 = r10.A01;
        if (p3 >= tmpStart2) goto L36;
        int tmpStart3 = r8 * p3;
        int r4 = r10.A02 + tmpStart3;
        int tmpStart4 = r10.A00;
        int r7 = A00(r4, tmpStart4);
        int pos = 0;
        int tmpStart5 = r10.A00;
        int r5 = 0;
        switch(tmpStart5) {
            case 2: goto L33;
            case 3: goto L19;
            case 4: goto L29;
            default: goto L19;
        };
    L19:
        if (pos == 0) goto L22;
        tmpCnt = tmpCnt + 1;
    L21:
        p3 = p3 + 1;
        goto L15
    L22:
        C1923iH r6 = ADb(r10.A00, offsetPositionForPartial, tmpCnt, r10.A03);
        A0A(r6, positionMultiplier);
        AIk(r6);
        if (r10.A00 != 4) goto L25;
        positionMultiplier = positionMultiplier + tmpCnt;
    L25:
        offsetPositionForPartial = r7;
        String[] r9 = A09;
        String r11 = r9[3];
        String r12 = r9[2];
        int r13 = r11.charAt(27);
        int tmpStart6 = r12.charAt(27);
        if (r13 == tmpStart6) goto L28;
        tmpCnt = 1;
        goto L21
    L28:
        A09[1] = "yo86shE8ew7ry1OmrvVtBHjQ2wHk5Ec";
        tmpCnt = 1;
        goto L21
    L29:
        int tmpStart7 = offsetPositionForPartial + 1;
        if (r7 != tmpStart7) goto L32;
        r5 = 1;
    L32:
        pos = r5;
        goto L19
    L33:
        if (r7 != offsetPositionForPartial) goto L35;
        r5 = 1;
    L35:
        pos = r5;
        goto L19
    L36:
        Object payload = r10.A03;
        AIk(r10);
        if (tmpCnt <= 0) goto L52;
        int tmpStart8 = r10.A00;
        C1923iH r14 = ADb(tmpStart8, offsetPositionForPartial, tmpCnt, payload);
        if (A09[7].length() != 4) goto L41;
        A09[4] = "6SUXoeHtz7oI0Lc";
        A0A(r14, positionMultiplier);
        AIk(r14);
        return;
    L41:
        throw new RuntimeException();
    L52:
        return;
    L13:
        r8 = 0;
        goto L14
    L11:
        throw new IllegalArgumentException(A02(85, 30, 55) + r10);
    L45:
        throw new RuntimeException();
    L47:
        throw new IllegalArgumentException(A02(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE, 46, 105));
    }

    private void A09(C1923iH r5) {
        this.A06.add(r5);
        switch(r5.A00) {
            case 1: goto L9;
            case 2: goto L8;
            case 3: goto L5;
            case 4: goto L7;
            case 5: goto L5;
            case 6: goto L5;
            case 7: goto L5;
            case 8: goto L6;
            default: goto L5;
        };
    L6:
        this.A02.ADd(r5.A02, r5.A01);
        return;
    L7:
        this.A02.ADE(r5.A02, r5.A01, r5.A03);
        return;
    L8:
        this.A02.ADf(r5.A02, r5.A01);
        return;
    L9:
        this.A02.ADc(r5.A02, r5.A01);
        return;
    L5:
        throw new IllegalArgumentException(A02(0, 27, 5) + r5);
    }

    private final void A0A(C1923iH r4, int r5) {
        this.A02.AEg(r4);
        switch(r4.A00) {
            case 2: goto L7;
            case 3: goto L5;
            case 4: goto L6;
            default: goto L5;
        };
    L6:
        this.A02.ADE(r5, r4.A01, r4.A03);
        return;
    L7:
        this.A02.ADe(r5, r4.A01);
        return;
    L5:
        throw new IllegalArgumentException(A02(27, 58, 35));
    }

    private final void A0B(List<C1923iH> r4) {
        int r3 = r4.size();
        int i3 = 0;
    L3:
        if (i3 >= r3) goto L5;
        AIk(r4.get(i3));
        i3 = i3 + 1;
        goto L3
    L5:
        r4.clear();
    }

    private boolean A0C(int r9) {
        int r5 = this.A06.size();
        int pos = 0;
    L3:
        if (pos >= r5) goto L22;
        C1923iH r6 = this.A06.get(pos);
        int i3 = r6.A00;
        if (i3 != 8) goto L9;
        int i4 = r6.A01;
        int count = pos + 1;
        if (A01(i4, count) != r9) goto L19;
        return true;
    L19:
        pos = pos + 1;
        goto L3
    L9:
        int r7 = r6.A00;
        int i5 = A09[4].length();
        if (i5 == 28) goto L21;
        A09[7] = "h3FT";
        if (r7 != 1) goto L19;
        int r3 = r6.A02;
        int count2 = r6.A01;
        int r4 = r3 + count2;
        int i6 = r6.A02;
    L14:
        if (i6 >= r4) goto L19;
        int count3 = pos + 1;
        if (A01(i6, count3) == r9) goto L17;
        i6 = i6 + 1;
        goto L14
    L17:
        return true;
    L21:
        throw new RuntimeException();
    L22:
        return false;
    }

    public final int A0D(int r3) {
        return A01(r3, 0);
    }

    public final int A0E(int r6) {
        int r4 = this.A05.size();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L26;
        C1923iH op = this.A05.get(r3);
        int size = op.A00;
        switch(size) {
            case 1: goto L23;
            case 2: goto L16;
            case 8: goto L7;
            default: goto L6;
        };
    L7:
        int size2 = op.A02;
        if (size2 != r6) goto L10;
        r6 = op.A01;
        goto L6
    L10:
        int size3 = op.A02;
        if (size3 >= r6) goto L13;
        r6 = r6 - 1;
    L13:
        int size4 = op.A01;
        if (size4 > r6) goto L6;
        r6 = r6 + 1;
        goto L6
    L16:
        int size5 = op.A02;
        if (size5 > r6) goto L6;
        int i3 = op.A02;
        int size6 = op.A01;
        if ((i3 + size6) > r6) goto L20;
        int size7 = op.A01;
        r6 = r6 - size7;
        goto L6
    L20:
        return -1;
    L23:
        int size8 = op.A02;
        if (size8 > r6) goto L6;
        int size9 = op.A01;
        r6 = r6 + size9;
    L6:
        r3 = r3 + 1;
        goto L3
    L26:
        return r6;
    }

    public final void A0F() {
        int r3 = this.A06.size();
        int r4 = 0;
    L3:
        if (r4 >= r3) goto L5;
        this.A02.AEi(this.A06.get(r4));
        r4 = r4 + 1;
        goto L3
    L5:
        A0B(this.A06);
        this.A00 = 0;
    }

    public final void A0G() {
        A0F();
        int r5 = this.A05.size();
        int r4 = 0;
    L3:
        if (r4 >= r5) goto L14;
        C1923iH r6 = this.A05.get(r4);
        int count = r6.A00;
        switch(count) {
            case 1: goto L13;
            case 2: goto L12;
            case 3: goto L7;
            case 4: goto L11;
            case 5: goto L7;
            case 6: goto L7;
            case 7: goto L7;
            case 8: goto L10;
            default: goto L7;
        };
    L10:
        this.A02.AEi(r6);
        InterfaceC1922iG r3 = this.A02;
        int i3 = r6.A02;
        int count2 = r6.A01;
        r3.ADd(i3, count2);
        goto L7
    L11:
        this.A02.AEi(r6);
        InterfaceC1922iG r7 = this.A02;
        int r8 = r6.A02;
        int i4 = r6.A01;
        r7.ADE(r8, i4, r6.A03);
        goto L7
    L12:
        this.A02.AEi(r6);
        InterfaceC1922iG r9 = this.A02;
        int i5 = r6.A02;
        int count3 = r6.A01;
        r9.ADe(i5, count3);
        goto L7
    L13:
        this.A02.AEi(r6);
        InterfaceC1922iG r10 = this.A02;
        int i6 = r6.A02;
        int count4 = r6.A01;
        r10.ADc(i6, count4);
    L7:
        if (this.A04 == null) goto L9;
        this.A04.run();
    L9:
        r4 = r4 + 1;
        goto L3
    L14:
        A0B(this.A05);
        this.A00 = 0;
        if (A09[0].charAt(28) != 'A') goto L17;
        A09[1] = "6Qpi3zwbHCTXm3nhA4JhLro11ECL3LU";
        return;
    L17:
        throw new RuntimeException();
    }

    public final void A0H() {
        this.A03.A05(this.A05);
        int r4 = this.A05.size();
        int r3 = 0;
    L3:
        if (r3 >= r4) goto L18;
        C1923iH r6 = this.A05.get(r3);
        int r5 = r6.A00;
        String[] r7 = A09;
        String r8 = r7[6];
        String r9 = r7[5];
        int i3 = r8.charAt(31);
        int count = r9.charAt(31);
        if (i3 != count) goto L7;
        A09[1] = "1BDdKJQJlsgxETOK14Gjs1hC7fjbuKK";
        switch(r5) {
            case 1: goto L17;
            case 2: goto L16;
            case 3: goto L11;
            case 4: goto L15;
            case 5: goto L11;
            case 6: goto L11;
            case 7: goto L11;
            case 8: goto L14;
            default: goto L11;
        };
    L14:
        A05(r6);
        goto L11
    L15:
        A07(r6);
        goto L11
    L16:
        A06(r6);
        goto L11
    L17:
        A04(r6);
    L11:
        if (this.A04 == null) goto L13;
        this.A04.run();
    L13:
        r3 = r3 + 1;
        goto L3
    L7:
        throw new RuntimeException();
    L18:
        this.A05.clear();
    }

    public final void A0I() {
        A0B(this.A05);
        A0B(this.A06);
        this.A00 = 0;
    }

    public final boolean A0J() {
        if (this.A05.size() <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0K() {
        if (this.A06.isEmpty() == false) goto L5;
    L8:
        return false;
    L5:
        if (this.A05.isEmpty() == true) goto L8;
        return true;
    }

    public final boolean A0L(int r3) {
        if ((this.A00 & r3) == 0) goto L6;
        return true;
    L6:
        return false;
    }

    public final boolean A0M(@Nullable int r6, int r7, Object r8) {
        if (r7 >= 1) goto L5;
        return false;
    L5:
        this.A05.add(ADb(4, r6, r7, r8));
        this.A00 |= 4;
        if (this.A05.size() != 1) goto L9;
        return true;
    L9:
        return false;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1945ie
    public final C1923iH ADb(@Nullable int r3, int r4, int r5, Object r6) {
        C1923iH op = this.A01.A3X();
        if (op == null) goto L5;
        op.A00 = r3;
        op.A02 = r4;
        op.A01 = r5;
        op.A03 = r6;
        return op;
    L5:
        return new C1923iH(r3, r4, r5, r6);
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1945ie
    public final void AIk(C1923iH r3) {
        if (this.A07 == true) goto L6;
        r3.A03 = null;
        this.A01.AIu(r3);
        return;
    }
}
