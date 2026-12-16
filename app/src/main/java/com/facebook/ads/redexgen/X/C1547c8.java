package com.facebook.ads.redexgen.X;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.c8, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1547c8 {
    public static byte[] A0D;
    public static String[] A0E;
    public List<C1547c8> A00;
    public final long A01;
    public final long A02;
    public final C1547c8 A03;
    public final C1554cF A04;
    public final String A05;
    public final String A06;
    public final String A07;
    public final String A08;
    public final boolean A09;
    public final HashMap<String, Integer> A0A;
    public final HashMap<String, Integer> A0B;
    public final String[] A0C;

    public static String A03(int r4, int r5, int r6) {
        byte[] r3 = Arrays.copyOfRange(A0D, r4, r4 + r5);
        int r7 = 0;
    L3:
        int r8 = r3.length;
        String[] r9 = A0E;
        String r10 = r9[0];
        String r11 = r9[3];
        if (r10.charAt(12) == r11.charAt(12)) goto L11;
        A0E[1] = "UOyBgZY";
        if (r7 >= r8) goto L9;
        r3[r7] = (byte) ((r3[r7] ^ r6) ^ 63);
        r7 = r7 + 1;
        goto L3
    L9:
        return new String(r3);
    L11:
        throw new RuntimeException();
    }

    public static void A04() {
        A0D = new byte[]{2, 18, 1, 12, 19, 71, 79, 94, 75, 78, 75, 94, 75, 81};
    }

    static {
        A0E = new String[]{"KSt7NOfMbdIyAUysXnIXXFlyTN1YPvlO", "JMwE5qL", "27JttR1a422Nako8YGMY5Ahc", "AlDOUBu3jeBnT50Pq4keLXgXJoF39fy6", "TjvrkKyuYEJ7Y3OZAZEHWsPhg82qs4NN", "wARTkO3aZV9vURkyYIzsPp86MDPaDDjR", "y3qNnTbXyBY4yqPfqr1AOySQgGqBWdXR", "fm1NDxkWExV"};
        A04();
    }

    public C1547c8(String r3, String r4, long r5, long r6, C1554cF r8, String[] r9, String r10, String r11, C1547c8 r12) {
        this.A07 = r3;
        this.A08 = r4;
        this.A05 = r11;
        this.A04 = r8;
        this.A0C = r9;
        if (r4 == null) goto L7;
        boolean r7 = true;
    L5:
        this.A09 = r7;
        this.A02 = r5;
        this.A01 = r6;
        this.A06 = (String) AbstractC1062Ln.A01(r10);
        this.A03 = r12;
        this.A0B = new HashMap();
        this.A0A = new HashMap();
        return;
    L7:
        r7 = false;
        goto L5
    }

    public static SpannableStringBuilder A00(String r3, Map<String, C1052Ld> r4) {
        if (r4.containsKey(r3) == true) goto L5;
        C1052Ld r5 = new C1052Ld();
        r5.A0G(new SpannableStringBuilder());
        r4.put(r3, r5);
    L5:
        C1052Ld regionOutput = r4.get(r3);
        return (SpannableStringBuilder) AbstractC1062Ln.A01(regionOutput.A0I());
    }

    public static C1547c8 A01(String r14) {
        return new C1547c8(null, AbstractC1549cA.A04(r14), -9223372036854775807L, -9223372036854775807L, null, null, A03(0, 0, 63), null, null);
    }

    public static C1547c8 A02(String r4, long r5, long r7, C1554cF r9, String[] r10, String r11, String r12, C1547c8 r13) {
        return new C1547c8(r4, null, r5, r7, r9, r10, r11, r12, r13);
    }

    private void A05(long r4, String r6, List<Pair<String, String>> regionImageList) {
        if (A03(0, 0, 63).equals(this.A06) == true) goto L5;
        r6 = this.A06;
    L5:
        if (A0B(r4) == false) goto L13;
        String r3 = A03(2, 3, 90);
        String resolvedRegionId = this.A07;
        if (r3.equals(resolvedRegionId) == false) goto L13;
        String resolvedRegionId2 = this.A05;
        if (resolvedRegionId2 == null) goto L13;
        regionImageList.add(new Pair(r6, this.A05));
        return;
    L13:
        int i3 = 0;
    L15:
        if (i3 >= A0C()) goto L17;
        A0D(i3).A05(r4, r6, regionImageList);
        i3 = i3 + 1;
        goto L15
    }

    private void A06(long r21, Map<String, C1554cF> r23, Map<String, C1548c9> r24, String r25, Map<String, C1052Ld> r26) {
        String r3 = r25;
        if (A0B(r21) == true) goto L6;
        return;
    L6:
        if (A03(0, 0, 63).equals(this.A06) == false) goto L17;
    L7:
        Iterator<Map.Entry<String, Integer>> r7 = this.A0A.entrySet().iterator();
    L9:
        if (r7.hasNext() == false) goto L18;
        Map.Entry<String, Integer> r6 = r7.next();
        String r4 = r6.getKey();
        if (this.A0B.containsKey(r4) == false) goto L16;
        int end = this.A0B.get(r4).intValue();
    L13:
        int r12 = r6.getValue().intValue();
        if (end == r12) goto L9;
        A09(r23, (C1052Ld) AbstractC1062Ln.A01(r26.get(r4)), end, r12, ((C1548c9) AbstractC1062Ln.A01(r24.get(r3))).A08);
        goto L9
    L16:
        end = 0;
        goto L13
    L18:
        int r5 = 0;
    L19:
        int i3 = A0C();
        if (r5 >= i3) goto L22;
        A0D(r5).A06(r21, r23, r24, r3, r26);
        r5 = r5 + 1;
        goto L19
    L22:
        return;
    L17:
        r3 = this.A06;
        goto L7
    }

    private void A07(long r12, boolean r14, String r15, Map<String, C1052Ld> r16) {
        String r9 = r15;
        this.A0B.clear();
        this.A0A.clear();
        if (A03(5, 8, 21).equals(this.A07) == false) goto L6;
        return;
    L6:
        if (A03(0, 0, 63).equals(this.A06) == true) goto L8;
        r9 = this.A06;
    L8:
        if (this.A09 == false) goto L12;
        if (r14 == false) goto L12;
        SpannableStringBuilder r3 = A00(r9, r16);
        String resolvedRegionId = this.A08;
        r3.append((CharSequence) AbstractC1062Ln.A01(resolvedRegionId));
        return;
    L12:
        String r4 = A03(0, 2, 95);
        String resolvedRegionId2 = this.A07;
        if (r4.equals(resolvedRegionId2) == false) goto L17;
        if (r14 == false) goto L17;
        A00(r9, r16).append('\n');
        return;
    L17:
        if (A0B(r12) == false) goto L48;
        Iterator<Map.Entry<String, C1052Ld>> r5 = r16.entrySet().iterator();
    L20:
        if (r5.hasNext() == false) goto L23;
        Map.Entry<String, C1052Ld> r6 = r5.next();
        this.A0B.put(r6.getKey(), Integer.valueOf(((CharSequence) AbstractC1062Ln.A01(r6.getValue().A0I())).length()));
        goto L20
    L23:
        if (A0E[4].charAt(4) == '1') goto L41;
        A0E[5] = "qSC9DshU3TyXUmFm7kodYAtB4RREv35I";
        String r7 = A03(13, 1, 30);
        String resolvedRegionId3 = this.A07;
        boolean r8 = r7.equals(resolvedRegionId3);
        int r10 = 0;
    L26:
        if (r10 >= A0C()) goto L33;
        C1547c8 r11 = A0D(r10);
        if (r14 == true) goto L30;
        if (r8 == true) goto L30;
        boolean r13 = false;
    L31:
        r11.A07(r12, r13, r9, r16);
        r10 = r10 + 1;
    L30:
        r13 = true;
        goto L31
    L33:
        if (r8 == false) goto L35;
        AbstractC1549cA.A07(A00(r9, r16));
    L35:
        Iterator<Map.Entry<String, C1052Ld>> r17 = r16.entrySet().iterator();
    L37:
        if (r17.hasNext() == false) goto L49;
        Map.Entry<String, C1052Ld> r18 = r17.next();
        this.A0A.put(r18.getKey(), Integer.valueOf(((CharSequence) AbstractC1062Ln.A01(r18.getValue().A0I())).length()));
        goto L37
    L49:
        return;
    L41:
        throw new RuntimeException();
    }

    public static void A08(SpannableStringBuilder r9) {
        C1540c1[] r8 = (C1540c1[]) r9.getSpans(0, r9.length(), C1540c1.class);
        int r7 = r8.length;
        int r6 = 0;
    L3:
        if (r6 >= r7) goto L5;
        C1540c1 r3 = r8[r6];
        r9.replace(r9.getSpanStart(r3), r9.getSpanEnd(r3), A03(0, 0, 63));
        r6 = r6 + 1;
        goto L3
    L5:
        int r4 = 0;
    L7:
        if (r4 >= r9.length()) goto L21;
        if (r9.charAt(r4) != ' ') goto L19;
        int i3 = r4 + 1;
    L12:
        if (i3 >= r9.length()) goto L16;
        if (r9.charAt(i3) != ' ') goto L16;
        i3 = i3 + 1;
    L16:
        int i4 = i3 - (r4 + 1);
        if (i4 <= 0) goto L19;
        r9.delete(r4, r4 + i4);
    L19:
        r4 = r4 + 1;
        goto L7
    L21:
        if (r9.length() > 0) goto L23;
    L25:
        int r10 = 0;
    L26:
        int r11 = r9.length();
        String[] r5 = A0E;
        String r12 = r5[0];
        String r13 = r5[3];
        int i5 = r12.charAt(12);
        if (i5 == r13.charAt(12)) goto L55;
        String[] r14 = A0E;
        r14[0] = "6SZc2y0oNAJcCe30DBBdmMKheHAeYTmm";
        r14[3] = "H4yKQZjUxsnBNeN6q82RYzViWhen0fm9";
        if (r10 >= (r11 - 1)) goto L39;
        if (r9.charAt(r10) != '\n') goto L37;
        int r15 = r10 + 1;
        int i6 = A0E[4].charAt(4);
        if (i6 == 49) goto L55;
        A0E[5] = "Jg4Dhg8uc5bolCxlo8tjz92SrT1s3nhA";
        if (r9.charAt(r15) != ' ') goto L37;
        int i7 = r10 + 1;
        r9.delete(i7, r10 + 2);
    L37:
        r10 = r10 + 1;
        goto L26
    L39:
        if (r9.length() > 0) goto L41;
    L43:
        int i8 = 0;
    L45:
        if (i8 >= (r9.length() - 1)) goto L52;
        if (r9.charAt(i8) != ' ') goto L51;
        if (r9.charAt(i8 + 1) != '\n') goto L51;
        r9.delete(i8, i8 + 1);
    L51:
        i8 = i8 + 1;
        goto L45
    L52:
        int r16 = r9.length();
        if (A0E[2].length() != 24) goto L55;
        A0E[5] = "mX9dnwa7n6m9Q06j8dinNRsLxizQ6DFw";
        if (r16 > 0) goto L59;
        return;
    L59:
        if (r9.charAt(r9.length() - 1) != '\n') goto L80;
        r9.delete(r9.length() - 1, r9.length());
        return;
    L80:
        return;
    L41:
        if (r9.charAt(r9.length() - 1) != ' ') goto L43;
        r9.delete(r9.length() - 1, r9.length());
    L55:
        throw new RuntimeException();
    L23:
        if (r9.charAt(0) != ' ') goto L25;
        r9.delete(0, 1);
        goto L25
    }

    private void A09(Map<String, C1554cF> r8, C1052Ld r9, int r10, int r11, int r12) {
        C1554cF r3 = AbstractC1549cA.A02(this.A04, this.A0C, r8);
        SpannableStringBuilder r4 = (SpannableStringBuilder) r9.A0I();
        if (r4 != null) goto L5;
        r4 = new SpannableStringBuilder();
        r9.A0G(r4);
    L5:
        if (r3 == null) goto L18;
        AbstractC1549cA.A06(r4, r10, r11, r3, this.A03, r8, r12);
        if (A03(13, 1, 30).equals(this.A07) == true) goto L9;
        return;
    L9:
        if (r3.A04() == Float.MAX_VALUE) goto L12;
        r9.A05((r3.A04() * (-90.0f)) / 100.0f);
    L12:
        if (r3.A0C() == null) goto L15;
        r9.A0F(r3.A0C());
    L15:
        if (r3.A0B() == null) goto L20;
        r9.A0E(r3.A0B());
        return;
    L20:
        return;
    }

    private void A0A(TreeSet<Long> r7, boolean r8) {
        boolean r5 = A03(13, 1, 30).equals(this.A07);
        boolean isPNode = A03(2, 3, 90).equals(this.A07);
        if (r8 == true) goto L9;
        if (r5 == true) goto L9;
        if (isPNode == false) goto L15;
        if (this.A05 != null) goto L9;
    L15:
        if (this.A00 != null) goto L17;
        return;
    L17:
        int i3 = 0;
    L19:
        if (i3 >= this.A00.size()) goto L26;
        C1547c8 r3 = this.A00.get(i3);
        if (r8 == true) goto L23;
        if (r5 == true) goto L23;
        boolean isPNode2 = false;
    L24:
        r3.A0A(r7, isPNode2);
        i3 = i3 + 1;
    L23:
        isPNode2 = true;
        goto L24
    L26:
        return;
    L9:
        if (this.A02 == (-9223372036854775807L)) goto L12;
        r7.add(Long.valueOf(this.A02));
    L12:
        if (this.A01 == (-9223372036854775807L)) goto L15;
        r7.add(Long.valueOf(this.A01));
        goto L15
    }

    private final boolean A0B(long r6) {
        if (this.A02 != (-9223372036854775807L)) goto L7;
        if (this.A01 != (-9223372036854775807L)) goto L7;
    L18:
        return true;
    L7:
        if (this.A02 > r6) goto L11;
        if (this.A01 == (-9223372036854775807L)) goto L18;
    L11:
        if (this.A02 != (-9223372036854775807L)) goto L15;
        if (r6 < this.A01) goto L18;
    L15:
        if (this.A02 <= r6) goto L17;
    L20:
        return false;
    L17:
        if (r6 >= this.A01) goto L20;
        goto L18
    }

    public final int A0C() {
        if (this.A00 != null) goto L7;
        return 0;
    L7:
        return this.A00.size();
    }

    public final C1547c8 A0D(int r3) {
        if (this.A00 == null) goto L7;
        return this.A00.get(r3);
    L7:
        throw new IndexOutOfBoundsException();
    }

    public final List<C1245Tb> A0E(long r17, Map<String, C1554cF> r19, Map<String, C1548c9> r20, Map<String, String> imageMap) {
        List<Pair<String, String>> r3 = new ArrayList();
        A05(r17, this.A06, r3);
        TreeMap r9 = new TreeMap();
        A07(r17, false, this.A06, r9);
        A06(r17, r19, r20, this.A06, r9);
        ArrayList r5 = new ArrayList();
        Iterator<Pair<String, String>> r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L9;
        Pair<String, String> r4 = r6.next();
        String r7 = imageMap.get(r4.second);
        if (r7 == null) goto L4;
        byte[] r8 = Base64.decode(r7, 0);
        Bitmap r10 = BitmapFactory.decodeByteArray(r8, 0, r8.length);
        C1548c9 r11 = (C1548c9) AbstractC1062Ln.A01(r20.get(r4.first));
        r5.add(new C1052Ld().A0D(r10).A04(r11.A02).A0A(0).A07(r11.A01, 0).A09(r11.A05).A06(r11.A04).A03(r11.A00).A0B(r11.A08).A0H());
        goto L4
    L9:
        Iterator r12 = r9.entrySet().iterator();
    L11:
        if (r12.hasNext() == false) goto L13;
        Map.Entry r13 = (Map.Entry) r12.next();
        C1548c9 r14 = (C1548c9) AbstractC1062Ln.A01(r20.get(r13.getKey()));
        C1052Ld r15 = (C1052Ld) r13.getValue();
        A08((SpannableStringBuilder) AbstractC1062Ln.A01(r15.A0I()));
        r15.A07(r14.A01, r14.A06);
        r15.A09(r14.A05);
        r15.A04(r14.A02);
        r15.A06(r14.A04);
        r15.A08(r14.A03, r14.A07);
        r15.A0B(r14.A08);
        r5.add(r15.A0H());
        goto L11
    L13:
        return r5;
    }

    public final void A0F(C1547c8 r3) {
        if (this.A00 != null) goto L5;
        this.A00 = new ArrayList();
    L5:
        this.A00.add(r3);
    }

    public final long[] A0G() {
        TreeSet<Long> r3 = new TreeSet();
        A0A(r3, false);
        long[] r5 = new long[r3.size()];
        int r4 = 0;
        Iterator<Long> r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L6;
        long r7 = r6.next().longValue();
        r5[r4] = r7;
        r4 = r4 + 1;
        goto L4
    L6:
        return r5;
    }

    public final String[] A0H() {
        return this.A0C;
    }
}
