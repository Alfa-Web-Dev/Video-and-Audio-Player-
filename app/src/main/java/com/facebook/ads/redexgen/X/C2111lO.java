package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.chromium.net.NetError;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.lO, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C2111lO {
    public static Pattern A04;
    public static byte[] A05;
    public static String[] A06;
    public final Integer A00;
    public final Integer A01;
    public final String A02;
    public final Set<String> A03;

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A05, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) + NetError.ERR_CONNECTION_RESET);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A04() {
        A05 = new byte[]{-93, 14, -14, -68, 10, -60, -68, -5, -60, -68, -5, -12, -28, -82, -4, -26, -43, -44, -95, -44, -41, -90, -43, -42, -42, -92, -94, -95, -72, -77, -90, -95, -43, -35, -92, -94, -90, -95, -43, -35, -92, -94, -94, -72, -42, -20};
    }

    static {
        A06 = new String[]{"pAae9rjDjut", "tkOSIHX8Zxgz2rZYxn8viKSgU7ZUgPoL", "1N", "2VeddHnoq1PdFvEHeLIEgk846BKmCK6O", "LTbK", "Z0pa1Fkg3kxxdvs7wsAZFUzX7FqiKd0T", "C5WWkuKXZZ", "LwQP7"};
        A04();
    }

    public C2111lO(Set<String> options, Integer r4, Integer r5, String r6) {
        this.A03 = options;
        this.A03.remove(null);
        this.A00 = r4;
        this.A01 = r5;
        this.A02 = r6;
    }

    public C2111lO(String[] r3, Integer r4, Integer r5) {
        if (r3 != null) goto L5;
        r3 = new String[0];
    L5:
        this.A03 = new LinkedHashSet();
        this.A03.addAll(Arrays.asList(r3));
        this.A03.remove(null);
        this.A00 = r4;
        this.A01 = r5;
        this.A02 = A01();
    }

    public static C2111lO A00(String r7) {
        if (r7 != null) goto L5;
        return null;
    L5:
        LinkedHashSet r6 = new LinkedHashSet();
        Integer r5 = null;
        Integer r4 = null;
        Matcher matcher = A03().matcher(r7);
    L7:
        if (matcher.find() == false) goto L13;
        r6.add(matcher.group(1));
        String r3 = matcher.group(2);
        String r8 = matcher.group(3);
        if (r3 == null) goto L7;
        if (r8 == null) goto L7;
        r5 = Integer.valueOf(Integer.parseInt(r3));
        r4 = Integer.valueOf(Integer.parseInt(r8));
        goto L7
    L13:
        return new C2111lO(r6, r5, r4, r7);
    }

    private String A01() {
        StringBuilder r6 = new StringBuilder();
        Iterator<String> r8 = this.A03.iterator();
    L4:
        if (r8.hasNext() == false) goto L17;
        String r5 = r8.next();
        Locale r4 = Locale.US;
        if (this.A00 == null) goto L12;
        if (this.A01 == null) goto L12;
        String r7 = A02(2, 10, 50);
    L10:
        r6.append(String.format(r4, r7, new Object[]{r5.toUpperCase(), this.A00, this.A01}));
    L12:
        if (A06[0].length() != 11) goto L14;
        String[] r3 = A06;
        r3[3] = "stwUo5SqMlMCevvnzS9Ivu5YLcfkOLDd";
        r3[5] = "Jjxe8gs2e3QRovgCJLhIxlujBEulNGa6";
        r7 = A02(12, 4, 36);
        goto L10
    L14:
        throw new RuntimeException();
    L17:
        return r6.toString();
    }

    public static Pattern A03() {
        if (A04 != null) goto L8;
        String[] r3 = A06;
        String r4 = r3[7];
        String r5 = r3[2];
        if (r4.length() == r5.length()) goto L10;
        String[] r6 = A06;
        r6[4] = "NLwo";
        r6[6] = "S7Le7uzzm1";
        A04 = Pattern.compile(A02(16, 29, 20));
        goto L8
    L10:
        throw new RuntimeException();
    L8:
        return A04;
    }

    public final Integer A05() {
        return this.A00;
    }

    public final Integer A06() {
        return this.A01;
    }

    public final String A07() {
        return this.A02;
    }

    public final String A08() {
        Iterator<String> r6 = this.A03.iterator();
        StringBuilder r3 = new StringBuilder().append(A02(1, 1, 78));
    L4:
        if (r6.hasNext() == false) goto L16;
        String r4 = r6.next();
        if (A06[0].length() != 11) goto L8;
        String[] r5 = A06;
        r5[7] = "k7iHL";
        r5[2] = "M5";
        r3.append(r4);
        if (r6.hasNext() == false) goto L4;
        String[] r7 = A06;
        String r8 = r7[3];
        String r9 = r7[5];
        if (r8.charAt(13) != r9.charAt(13)) goto L14;
        String[] r10 = A06;
        r10[7] = "AO7Nq";
        r10[2] = "hv";
        r3.append(A02(0, 1, 18));
        goto L4
    L14:
        throw new RuntimeException();
    L8:
        throw new RuntimeException();
    L16:
        r3.append(A02(45, 1, 42));
        return r3.toString();
    }

    public final boolean equals(Object r6) {
        if ((r6 instanceof C2111lO) == true) goto L5;
        return false;
    L5:
        C2111lO r7 = (C2111lO) r6;
        Integer r3 = this.A00;
        String[] r4 = A06;
        String r5 = r4[3];
        String r8 = r4[5];
        if (r5.charAt(13) != r8.charAt(13)) goto L8;
        A06[0] = "YHhc40Na8nm";
        if (r3 == r7.A00) goto L16;
        if (this.A00 != null) goto L14;
        return false;
    L14:
        if (this.A00.equals(r7.A00) == true) goto L16;
        return false;
    L16:
        if (this.A01 == r7.A01) goto L23;
        Integer r9 = this.A01;
        String[] r10 = A06;
        String r11 = r10[4];
        String r12 = r10[6];
        if (r11.length() == r12.length()) goto L27;
        A06[0] = "0PJnDGRNIQw";
        if (r9 != null) goto L22;
        return false;
    L22:
        if (this.A01.equals(r7.A01) == true) goto L23;
        return false;
    L27:
        String[] r13 = A06;
        r13[7] = "CKvPU";
        r13[2] = "fq";
        if (r9 != null) goto L22;
        return false;
    L23:
        boolean r14 = this.A03.equals(r7.A03);
        String[] r15 = A06;
        String r16 = r15[3];
        String r17 = r15[5];
        if (r16.charAt(13) != r17.charAt(13)) goto L26;
        A06[0] = "qFSZb71cdP5";
        if (r14 == false) goto L39;
        return true;
    L39:
        return false;
    L26:
        throw new RuntimeException();
    L8:
        throw new RuntimeException();
    }

    public final int hashCode() {
        int r3 = this.A03.hashCode() * 131;
        int r4 = -1;
        if (this.A00 != null) goto L10;
        int r5 = -1;
    L5:
        int r6 = r3 + (r5 * Sdk.SDKError.Reason.TPAT_RETRY_FAILED_VALUE);
        if (this.A01 == null) goto L8;
        r4 = this.A01.intValue();
    L8:
        return r6 + (r4 * 139);
    L10:
        r5 = this.A00.intValue();
        goto L5
    }
}
