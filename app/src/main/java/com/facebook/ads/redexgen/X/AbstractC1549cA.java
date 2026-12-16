package com.facebook.ads.redexgen.X;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.cA, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1549cA {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException
     */
    public static C1547c8 A00(C1547c8 r3, Map<String, C1554cF> r4) {
    L2:
        if (r3 == null) goto L9;
        C1554cF r5 = A02(r3.A04, r3.A0H(), r4);
        if (r5 == null) goto L8;
        if (r5.A09() != 1) goto L8;
        return r3;
    L8:
        r3 = r3.A03;
        goto L2
    L9:
        return null;
    }

    public static String A03(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 32);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{72, 120, 127, 81, 79, 69, 101, 79, 69, 58, 2, 0, 25, 25, 0, 7, 14, 73, 27, 28, 11, 16, 61, 12, 17, 29, 73, 7, 6, 13, 12, 73, 30, 0, 29, 1, 6, 28, 29, 73, 12, 17, 8, 10, 29, 5, 16, 73, 6, 7, 12, 73, 29, 12, 17, 29, 73, 10, 1, 0, 5, 13, 71, 98, 66, 91, 90, 100, 83, 88, 82, 83, 68, 99, 66, 95, 90, 40, 83, 122, 47, 11, 67, 49, 127, 126, 46, 88};
    }

    static {
        A01 = new String[]{"Okqv6edinGosqwiTCfVs5i9M4fHgh6xq", "2coCig2EMHuJfyloBMevEgmKzZo11IjV", "rWe0XORH1IJaV", "CQdKn5atywFLktVwSw", "cnxOUeDTZRofLDgXiL8T5QUahwVDnW9r", "Wc3PkUG7q", "wjaXM5MFs2EkQt", "75mD8qoXLu9ES4osh"};
        A05();
    }

    public static C1547c8 A01(C1547c8 r5, Map<String, C1554cF> r6) {
        ArrayDeque r4 = new ArrayDeque();
        r4.push(r5);
    L4:
        if (r4.isEmpty() == true) goto L17;
        C1547c8 r7 = (C1547c8) r4.pop();
        C1554cF r3 = A02(r7.A04, r7.A0H(), r6);
        if (r3 != null) goto L8;
    L10:
        int i3 = r7.A0C() - 1;
    L11:
        if (i3 < 0) goto L4;
        r4.push(r7.A0D(i3));
        if (A01[1].charAt(25) != 'Z') goto L15;
        A01[1] = "oUkj0cLWt95NaAiE8zQz0XIeFZLZPawv";
        i3 = i3 - 1;
        goto L11
    L15:
        throw new RuntimeException();
    L8:
        if (r3.A09() != 3) goto L10;
        return r7;
    L17:
        return null;
    }

    public static C1554cF A02(C1554cF r6, String[] r7, Map<String, C1554cF> r8) {
        int r3 = 0;
        if (r6 != null) goto L17;
        if (r7 != null) goto L8;
        return null;
    L8:
        if (r7.length != 1) goto L12;
        return r8.get(r7[0]);
    L12:
        if (r7.length <= 1) goto L36;
        C1554cF r4 = new C1554cF();
        int r5 = r7.length;
    L14:
        if (r3 >= r5) goto L16;
        r4.A0O(r8.get(r7[r3]));
        r3 = r3 + 1;
        goto L14
    L16:
        return r4;
    L36:
        return r6;
    L17:
        if (r7 == null) goto L26;
        int r9 = r7.length;
        String[] r10 = A01;
        String r11 = r10[4];
        String r12 = r10[0];
        if (r11.charAt(5) != r12.charAt(5)) goto L21;
        A01[5] = "4YMNwpxyde5XBlHHujAjw4k74P";
        if (r9 != 1) goto L26;
        return r6.A0O(r8.get(r7[0]));
    L21:
        throw new RuntimeException();
    L26:
        if (r7 == null) goto L36;
        if (r7.length <= 1) goto L36;
        int r13 = r7.length;
    L30:
        if (r3 >= r13) goto L35;
        C1554cF r14 = r8.get(r7[r3]);
        if (A01[5].length() != 13) goto L33;
        A01[5] = "VIw";
        r6.A0O(r14);
        r3 = r3 + 0;
        goto L30
    L33:
        String[] r15 = A01;
        r15[4] = "VhALseOgtR9NpKL9OILQfSa1j4ck4peO";
        r15[0] = "9qPeIeKoCdpJMZvtIza7OrA3T7xUyVxS";
        r6.A0O(r14);
        r3 = r3 + 1;
        goto L30
    L35:
        return r6;
    }

    public static String A04(String r6) {
        String r3 = A03(1, 2, 85);
        String r5 = A03(0, 1, 98);
        String r4 = r6.replaceAll(r3, r5);
        String out = A03(4, 5, 79);
        String r7 = r4.replaceAll(out, r5);
        String r8 = A03(3, 1, 81);
        String r9 = r7.replaceAll(r5, r8);
        String out2 = A03(77, 11, 83);
        return r9.replaceAll(out2, r8);
    }

    public static void A06(Spannable r9, int r10, int r11, C1554cF r12, C1547c8 r13, Map<String, C1554cF> r14, int r15) {
        if (r12.A0A() == (-1)) goto L6;
        r9.setSpan(new StyleSpan(r12.A0A()), r10, r11, 33);
    L6:
        if (r12.A0b() == false) goto L9;
        r9.setSpan(new StrikethroughSpan(), r10, r11, 33);
    L9:
        if (r12.A0c() == false) goto L12;
        r9.setSpan(new UnderlineSpan(), r10, r11, 33);
    L12:
        if (r12.A0a() == false) goto L15;
        AbstractC1057Li.A00(r9, new ForegroundColorSpan(r12.A06()), r10, r11, 33);
    L15:
        if (r12.A0Z() == false) goto L18;
        AbstractC1057Li.A00(r9, new BackgroundColorSpan(r12.A05()), r10, r11, 33);
    L18:
        if (r12.A0W() == null) goto L21;
        AbstractC1057Li.A00(r9, new TypefaceSpan(r12.A0W()), r10, r11, 33);
    L21:
        if (r12.A0D() == null) goto L36;
        C1543c4 r6 = (C1543c4) AbstractC1062Ln.A01(r12.A0D());
        int r7 = r6.A01;
        if (A01[5].length() == 13) goto L75;
        A01[5] = "9xnD932t64ew";
        if (r7 == (-1)) goto L27;
        int r8 = r6.A01;
        int r3 = r6.A00;
    L32:
        if (r6.A02 != (-2)) goto L69;
        int r4 = 1;
    L34:
        AbstractC1057Li.A00(r9, new TR(r8, r3, r4), r10, r11, 33);
        goto L36
    L69:
        r4 = r6.A02;
        goto L34
    L27:
        if (r15 == 2) goto L29;
        if (r15 == 1) goto L29;
        r8 = 1;
    L30:
        r3 = 1;
    L29:
        r8 = 3;
        goto L30
    L75:
        throw new RuntimeException();
    L36:
        switch(r12.A09()) {
            case 2: goto L47;
            case 3: goto L46;
            case 4: goto L46;
            default: goto L38;
        };
    L46:
        r9.setSpan(new C1540c1(), r10, r11, 33);
        goto L38
    L47:
        C1547c8 r16 = A00(r13, r14);
        if (r16 == null) goto L38;
        C1547c8 r17 = A01(r16, r14);
        String[] r5 = A01;
        String r18 = r5[3];
        String r19 = r5[6];
        if (r18.length() == r19.length()) goto L73;
        String[] r20 = A01;
        r20[7] = "79f8SlLs6s5rQCzQf";
        r20[2] = "FvizhTY8WZABD";
        if (r17 == null) goto L38;
        if (r17.A0C() != 1) goto L68;
        C1547c8 containerNode = r17.A0D(0);
        if (containerNode.A08 == null) goto L68;
        C1547c8 containerNode2 = r17.A0D(0);
        String r21 = (String) N1.A0f(containerNode2.A08);
        C1554cF r22 = A02(r17.A04, r17.A0H(), r14);
        if (r22 == null) goto L67;
        int r23 = r22.A08();
    L62:
        if (r23 != (-1)) goto L66;
        C1554cF r24 = A02(r16.A04, r16.A0H(), r14);
        if (r24 == null) goto L66;
        r23 = r24.A08();
    L66:
        r9.setSpan(new TU(r21, r23), r10, r11, 33);
        goto L38
    L67:
        r23 = -1;
    L68:
        MV.A06(A03(63, 14, 22), A03(9, 54, 73));
        goto L38
    L73:
        throw new RuntimeException();
    L38:
        if (r12.A0Y() == false) goto L41;
        AbstractC1057Li.A00(r9, new TV(), r10, r11, 33);
    L41:
        switch(r12.A07()) {
            case 1: goto L45;
            case 2: goto L44;
            case 3: goto L43;
            default: goto L42;
        };
    L42:
        return;
    L43:
        AbstractC1057Li.A00(r9, new RelativeSizeSpan(r12.A03() / 100.0f), r10, r11, 33);
        return;
    L44:
        AbstractC1057Li.A00(r9, new RelativeSizeSpan(r12.A03()), r10, r11, 33);
        return;
    L45:
        AbstractC1057Li.A00(r9, new AbsoluteSizeSpan((int) r12.A03(), true), r10, r11, 33);
    }

    public static void A07(SpannableStringBuilder r3) {
        int r4 = r3.length() - 1;
    L3:
        if (r4 < 0) goto L7;
        if (r3.charAt(r4) != ' ') goto L7;
        r4 = r4 - 1;
    L7:
        if (r4 >= 0) goto L9;
        return;
    L9:
        if (r3.charAt(r4) == '\n') goto L15;
        r3.append('\n');
        return;
    }
}
