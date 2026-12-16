package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.h9, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C1855h9<K, V> {
    public static int A03;
    public static int A04;
    public static Object[] A05;
    public static Object[] A06;
    public static byte[] A07;
    public static String[] A08;
    public int A00;
    public int[] A01;
    public Object[] A02;

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A07, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 105);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        if (A08[5].length() == 11) goto L7;
        String[] r3 = A08;
        r3[0] = "Xtbm9MFCOkvOfDux5Me3XhO5K6Bs7EUd";
        r3[1] = "PZcI0QBOeZ0LYFf6gJzuFWLZdUoY6utj";
        A07 = new byte[]{-69, 7, -5, -4, 6, -77, -32, -12, 3, -68, -62, -74, 3, 5};
        return;
    L7:
        throw new RuntimeException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final V A0B(int r10) {
        V r8 = (V) this.A02[(r10 << 1) + 1];
        int r4 = this.A00;
        if (r4 > 1) goto L11;
        A07(this.A01, this.A02, r4);
        this.A01 = AbstractC1845gz.A00;
        this.A02 = AbstractC1845gz.A02;
        int r3 = 0;
    L5:
        int r5 = this.A00;
        String[] r6 = A08;
        if (r6[0].charAt(11) == r6[1].charAt(11)) goto L32;
        String[] r7 = A08;
        r7[0] = "xFHRCOjHDqSI1UlNRZSx5FadcPcGQITj";
        r7[1] = "4ZMke5GLOi53P3lo3UgzHK3l5Qzb3367";
        if (r4 != r5) goto L30;
        this.A00 = r3;
        return r8;
    L30:
        throw new ConcurrentModificationException();
    L32:
        throw new RuntimeException();
    L11:
        r3 = r4 - 1;
        int r9 = 8;
        if (this.A01.length > 8) goto L14;
    L23:
        if (r10 >= r3) goto L25;
        System.arraycopy(this.A01, r10 + 1, this.A01, r10, r3 - r10);
        System.arraycopy(this.A02, (r10 + 1) << 1, this.A02, r10 << 1, (r3 - r10) << 1);
    L25:
        this.A02[r3 << 1] = null;
        if (A08[7].charAt(6) == 'Z') goto L28;
        this.A02[(r3 << 1) + 1] = null;
        goto L5
    L28:
        A08[7] = "0xLePTZxplzExTmCw9shJwlSbcl2kqEb";
        this.A02[(r3 << 1) + 1] = null;
        goto L5
    L14:
        if (this.A00 >= (this.A01.length / 3)) goto L23;
        if (r4 <= 8) goto L17;
        r9 = r4 + (r4 >> 1);
    L17:
        int[] r11 = this.A01;
        Object[] r12 = this.A02;
        A06(r9);
        if (r4 != this.A00) goto L34;
        if (r10 <= 0) goto L21;
        System.arraycopy(r11, 0, this.A01, 0, r10);
        System.arraycopy(r12, 0, this.A02, 0, r10 << 1);
    L21:
        if (r10 >= r3) goto L5;
        System.arraycopy(r11, r10 + 1, this.A01, r10, r3 - r10);
        System.arraycopy(r12, (r10 + 1) << 1, this.A02, r10 << 1, (r3 - r10) << 1);
        goto L5
    L34:
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final boolean equals(Object r7) {
        if (this != r7) goto L6;
        return true;
    L6:
        if ((r7 instanceof C1855h9) == false) goto L29;
        C1855h9 r8 = (C1855h9) r7;
        if (size() == r8.size()) goto L10;
        return false;
    L10:
        int r3 = 0;
    L54:
        if (r3 >= this.A00) goto L25;
        K r4 = A0A(r3);     // Catch: ClassCastException -> L26 NullPointerException -> L27
        V r5 = A0C(r3);     // Catch: ClassCastException -> L26 NullPointerException -> L27
        Object r6 = r8.get(r4);     // Catch: ClassCastException -> L26 NullPointerException -> L27
        if (r5 != null) goto L20;
        if (r6 != null) goto L23;
        if (r8.containsKey(r4) == false) goto L23;
    L22:
        r3 = r3 + 1;     // Catch: ClassCastException -> L26 NullPointerException -> L27
    L23:
        return false;
    L20:
        if (r5.equals(r6) == true) goto L22;
        return false;
    L25:
        return true;
    L26:
        return false;
    L27:
        return false;
    L29:
        if ((r7 instanceof Map) == false) goto L51;
        Map r9 = (Map) r7;
        if (size() == r9.size()) goto L33;
        return false;
    L33:
        int r10 = 0;
    L52:
        if (r10 >= this.A00) goto L48;
        K r11 = A0A(r10);     // Catch: ClassCastException -> L49 NullPointerException -> L50
        V r12 = A0C(r10);     // Catch: ClassCastException -> L49 NullPointerException -> L50
        Object r13 = r9.get(r11);     // Catch: ClassCastException -> L49 NullPointerException -> L50
        if (r12 != null) goto L43;
        if (r13 != null) goto L46;
        if (r9.containsKey(r11) == false) goto L46;
    L45:
        r10 = r10 + 1;     // Catch: ClassCastException -> L49 NullPointerException -> L50
    L46:
        return false;
    L43:
        if (r12.equals(r13) == true) goto L45;
        return false;
    L48:
        return true;
    L49:
        return false;
    L50:
        return false;
    L51:
        return false;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 9 out of bounds for length 9
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final int hashCode() {
        int[] r7 = this.A01;
        Object[] r6 = this.A02;
        int r5 = 0;
        int r4 = 0;
        int r3 = 1;
        int r8 = this.A00;
    L3:
        if (r4 >= r8) goto L9;
        Object r9 = r6[r3];
        int r10 = r7[r4];
        if (r9 != null) goto L8;
        int r11 = 0;
    L7:
        r5 = r5 + (r10 ^ r11);
        r4 = r4 + 1;
        r3 = r3 + 2;
        goto L3
    L8:
        r11 = r9.hashCode();
        goto L7
    L9:
        return r5;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 11 out of bounds for length 11
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final V put(K r9, V r10) {
        int r7 = this.A00;
        if (r9 != null) goto L8;
        int r5 = 0;
        int r3 = A01();
    L5:
        if (r3 < 0) goto L9;
        int r4 = (r3 << 1) + 1;
        V r6 = (V) this.A02[r4];
        this.A02[r4] = r10;
        return r6;
    L9:
        int r8 = ~r3;
        if (r7 < this.A01.length) goto L20;
        int r11 = 8;
        if (r7 < 8) goto L29;
        r11 = (r7 >> 1) + r7;
    L14:
        int[] r12 = this.A01;
        Object[] r13 = this.A02;
        A06(r11);
        if (r7 != this.A00) goto L35;
        if (this.A01.length <= 0) goto L19;
        System.arraycopy(r12, 0, this.A01, 0, r12.length);
        System.arraycopy(r13, 0, this.A02, 0, r13.length);
    L19:
        A07(r12, r13, r7);
        goto L20
    L35:
        throw new ConcurrentModificationException();
    L29:
        if (r7 >= 4) goto L14;
        r11 = 4;
    L20:
        if (r8 >= r7) goto L23;
        System.arraycopy(this.A01, r8, this.A01, r8 + 1, r7 - r8);
        System.arraycopy(this.A02, r8 << 1, this.A02, (r8 + 1) << 1, (this.A00 - r8) << 1);
    L23:
        if (r7 != this.A00) goto L33;
        if (r8 >= this.A01.length) goto L33;
        this.A01[r8] = r5;
        this.A02[r8 << 1] = r9;
        this.A02[(r8 << 1) + 1] = r10;
        this.A00++;
        return null;
    L33:
        throw new ConcurrentModificationException();
    L8:
        r5 = r9.hashCode();
        r3 = A02(r9, r5);
        goto L5
    }

    static {
        A08 = new String[]{"BrVHgBkmBksyBnnjIq0pHnqXAu9AUg3j", "iIth6RrlZFIJsCIcgsKekGbs32ChyRjv", "Uwdt1z4SmD1Mf7UvGeSYdNXOfhFYTYnY", "QITUqyWPG2VnlGrB2a6hYhF3R3KaavLD", "arDW8RiIBmWFNCZvgTvY8WvuJ76u3VTs", "pOGA2rk9V0ZEl", "438Cia9wbNYnLnXWpHR8BTCUnyjltaF2", "slnYcYZFDBEgJMtczrpzy3D6NQdPiCOq"};
        A05();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public C1855h9() {
        this.A01 = AbstractC1845gz.A00;
        this.A02 = AbstractC1845gz.A02;
        this.A00 = 0;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    private final int A01() {
        int r4 = this.A00;
        if (r4 != 0) goto L6;
        return -1;
    L6:
        int r6 = A03(this.A01, r4, 0);
        if (r6 >= 0) goto L9;
        return r6;
    L9:
        int N = r6 << 1;
        if (this.A02[N] != null) goto L12;
        return r6;
    L12:
        int i3 = r6 + 1;
    L13:
        if (i3 >= r4) goto L24;
        int N2 = this.A01[i3];
        if (N2 != 0) goto L24;
        Object[] r5 = this.A02;
        String[] r3 = A08;
        String r7 = r3[2];
        String r8 = r3[4];
        int index = r7.charAt(15);
        int N3 = r8.charAt(15);
        if (index != N3) goto L19;
        A08[5] = "5BliZlAS3QBBz9o";
        int N4 = i3 << 1;
        if (r5[N4] == null) goto L22;
        i3 = i3 + 1;
        goto L13
    L22:
        return i3;
    L19:
        throw new RuntimeException();
    L24:
        int end = r6 - 1;
    L25:
        if (end < 0) goto L32;
        int N5 = this.A01[end];
        if (N5 != 0) goto L32;
        int N6 = end << 1;
        if (this.A02[N6] == null) goto L30;
        end = end - 1;
        goto L25
    L30:
        return end;
    L32:
        int N7 = ~i3;
        return N7;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    private final int A02(Object r6, int r7) {
        int r4 = this.A00;
        if (r4 == 0) goto L5;
        int end = A03(this.A01, r4, r7);
        if (end >= 0) goto L13;
        return end;
    L13:
        int N = end << 1;
        if (r6.equals(this.A02[N]) == false) goto L16;
        return end;
    L16:
        int i3 = end + 1;
    L17:
        if (i3 >= r4) goto L24;
        int N2 = this.A01[i3];
        if (N2 != r7) goto L24;
        int N3 = i3 << 1;
        if (r6.equals(this.A02[N3]) == true) goto L22;
        i3 = i3 + 1;
        goto L17
    L22:
        return i3;
    L24:
        int end2 = end - 1;
    L25:
        if (end2 < 0) goto L32;
        int N4 = this.A01[end2];
        if (N4 != r7) goto L32;
        int N5 = end2 << 1;
        if (r6.equals(this.A02[N5]) == true) goto L30;
        end2 = end2 - 1;
        goto L25
    L30:
        return end2;
    L32:
        int N6 = ~i3;
        return N6;
    L5:
        if (A08[7].charAt(6) != 'Z') goto L7;
        A08[7] = "y399iLZYsEEz0hzdxnUhzykHYZJwaaUE";
        return -1;
    L7:
        throw new RuntimeException();
    }

    public static int A03(int[] r3, int r4, int r5) {
        return AbstractC1845gz.A02(r3, r4, r5);
    L5:
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    private void A06(int r7) {
        if (r7 != 8) goto L17;
        monitor-enter(JK.class);
    L13:
        th = move-exception;
        throw th;
    L7:
        if (A06 == null) goto L11;
        Object[] r3 = A06;     // Catch: Throwable -> L13
        this.A02 = r3;     // Catch: Throwable -> L13
        A06 = (Object[]) r3[0];     // Catch: Throwable -> L13
        this.A01 = (int[]) r3[1];     // Catch: Throwable -> L13
        r3[1] = null;     // Catch: Throwable -> L13
        r3[0] = null;     // Catch: Throwable -> L13
        A04--;     // Catch: Throwable -> L13
        monitor-exit(JK.class);     // Catch: Throwable -> L13
        return;
    L11:
        monitor-exit(JK.class);     // Catch: Throwable -> L13
    L30:
        this.A01 = new int[r7];
        this.A02 = new Object[r7 << 1];
        return;
    L17:
        if (r7 != 4) goto L30;
        monitor-enter(JK.class);
    L27:
        th = move-exception;
        throw th;
    L21:
        if (A05 == null) goto L25;
        Object[] r4 = A05;     // Catch: Throwable -> L27
        this.A02 = r4;     // Catch: Throwable -> L27
        A05 = (Object[]) r4[0];     // Catch: Throwable -> L27
        this.A01 = (int[]) r4[1];     // Catch: Throwable -> L27
        r4[1] = null;     // Catch: Throwable -> L27
        r4[0] = null;     // Catch: Throwable -> L27
        A03--;     // Catch: Throwable -> L27
        monitor-exit(JK.class);     // Catch: Throwable -> L27
        return;
    L25:
        monitor-exit(JK.class);     // Catch: Throwable -> L27
        goto L30
    }

    public static void A07(int[] r7, Object[] r8, int r9) {
        if (r7.length != 8) goto L18;
        monitor-enter(JK.class);
    L14:
        th = move-exception;
        throw th;
    L7:
        if (A04 >= 10) goto L12;
        r8[0] = A06;     // Catch: Throwable -> L14
        r8[1] = r7;     // Catch: Throwable -> L14
        int r3 = (r9 << 1) - 1;     // Catch: Throwable -> L14
    L9:
        if (r3 < 2) goto L11;
        r8[r3] = null;     // Catch: Throwable -> L14
        r3 = r3 - 1;     // Catch: Throwable -> L14
        goto L9
    L11:
        A06 = r8;     // Catch: Throwable -> L14
        A04++;     // Catch: Throwable -> L14
    L12:
        monitor-exit(JK.class);     // Catch: Throwable -> L14
        return;
    L18:
        if (r7.length == 4) goto L20;
        return;
    L20:
        monitor-enter(JK.class);
    L29:
        th = move-exception;
        throw th;
    L22:
        if (A03 >= 10) goto L27;
        r8[0] = A05;     // Catch: Throwable -> L29
        r8[1] = r7;     // Catch: Throwable -> L29
        int r4 = (r9 << 1) - 1;     // Catch: Throwable -> L29
    L24:
        if (r4 < 2) goto L26;
        r8[r4] = null;     // Catch: Throwable -> L29
        r4 = r4 - 1;     // Catch: Throwable -> L29
        goto L24
    L26:
        A05 = r8;     // Catch: Throwable -> L29
        A03++;     // Catch: Throwable -> L29
    L27:
        monitor-exit(JK.class);     // Catch: Throwable -> L29
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final int A08(Object r5) {
        int r3 = this.A00 * 2;
        Object[] r4 = this.A02;
        if (r5 != null) goto L11;
        int r6 = 1;
    L5:
        if (r6 >= r3) goto L18;
        if (r4[r6] == null) goto L8;
        r6 = r6 + 2;
        goto L5
    L8:
        int N = r6 >> 1;
        return N;
    L18:
        return -1;
    L11:
        int r7 = 1;
    L12:
        if (r7 >= r3) goto L24;
        if (r5.equals(r4[r7]) == true) goto L15;
        r7 = r7 + 2;
        goto L12
    L15:
        int N2 = r7 >> 1;
        return N2;
    L24:
        return -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final int A09(Object r3) {
        if (r3 != null) goto L6;
        return A01();
    L6:
        return A02(r3, r3.hashCode());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final K A0A(int r3) {
        return (K) this.A02[r3 << 1];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final V A0C(int r3) {
        return (V) this.A02[(r3 << 1) + 1];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final V A0D(int r4, V r5) {
        int r3 = (r4 << 1) + 1;
        V r6 = (V) this.A02[r3];
        this.A02[r3] = r5;
        return r6;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final void A0E(int r7) {
        int r5 = this.A00;
        int osize = this.A01.length;
        if (osize >= r7) goto L8;
        int[] r4 = this.A01;
        Object[] r3 = this.A02;
        A06(r7);
        int osize2 = this.A00;
        if (osize2 <= 0) goto L7;
        System.arraycopy(r4, 0, this.A01, 0, r5);
        int osize3 = r5 << 1;
        System.arraycopy(r3, 0, this.A02, 0, osize3);
    L7:
        A07(r4, r3, r5);
    L8:
        int osize4 = this.A00;
        if (osize4 != r5) goto L12;
        return;
    L12:
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final void clear() {
        if (this.A00 <= 0) goto L6;
        int[] r3 = this.A01;
        Object[] r4 = this.A02;
        int r5 = this.A00;
        int[] ohashes = AbstractC1845gz.A00;
        this.A01 = ohashes;
        this.A02 = AbstractC1845gz.A02;
        this.A00 = 0;
        A07(r3, r4, r5);
    L6:
        if (this.A00 > 0) goto L9;
        return;
    L9:
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final boolean containsKey(Object r3) {
        if (A09(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final boolean containsValue(Object r3) {
        if (A08(r3) < 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final V get(Object r3) {
        int r4 = A09(r3);
        if (r4 >= 0) goto L5;
        return null;
    L5:
        return (V) this.A02[(r4 << 1) + 1];
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final boolean isEmpty() {
        if (this.A00 > 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final V remove(Object r5) {
        int index = A09(r5);
        if (index >= 0) goto L5;
        String[] r3 = A08;
        String r4 = r3[2];
        String r6 = r3[4];
        if (r4.charAt(15) != r6.charAt(15)) goto L9;
        A08[5] = "POG7nMkVNzdGaGlGxNMu0E80q";
        return null;
    L9:
        throw new RuntimeException();
    L5:
        return A0B(index);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final int size() {
        return this.A00;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h9 != com.facebook.ads.internal.androidx.support.v4.util.SimpleArrayMap<K, V> */
    public final String toString() {
        if (isEmpty() == true) goto L5;
        StringBuilder r4 = new StringBuilder(this.A00 * 28);
        r4.append('{');
        int r5 = 0;
    L8:
        if (r5 >= this.A00) goto L24;
        if (r5 <= 0) goto L11;
        r4.append(A04(10, 2, 45));
    L11:
        K r7 = A0A(r5);
        int i3 = A08[5].length();
        if (i3 == 11) goto L23;
        String[] r3 = A08;
        r3[6] = "5MoFeGsxqoTSR8Y6IShdOiE5VevAoRo0";
        r3[3] = "kGPruxXsJMcA49LPD5OztVvQJS4oto1Y";
        String r6 = A04(0, 10, 42);
        if (r7 == this) goto L21;
        r4.append(r7);
    L16:
        r4.append('=');
        V r8 = A0C(r5);
        if (r8 == this) goto L20;
        r4.append(r8);
    L19:
        r5 = r5 + 1;
        goto L8
    L20:
        r4.append(r6);
        goto L19
    L21:
        r4.append(r6);
        goto L16
    L23:
        throw new RuntimeException();
    L24:
        r4.append('}');
        return r4.toString();
    L5:
        return A04(12, 2, 31);
    }
}
