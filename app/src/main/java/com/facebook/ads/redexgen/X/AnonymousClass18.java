package com.facebook.ads.redexgen.X;

import com.google.common.primitives.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.18, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AnonymousClass18 extends AnonymousClass37 {
    public static byte[] A00;
    public static String[] A01;

    public static String A08(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 72);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A0A() {
        A00 = new byte[]{-55, -17, -18, -102, -23, -32, -102, -20, -37, -24, -31, -33, -76, -102, -97, -19, -44, -48, -43, -121, -113, -116, -38, -112, -121, -44, -36, -38, -37, -121, -55, -52, -121, -45, -52, -38, -38, -121, -37, -49, -56, -43, -121, -42, -39, -121, -52, -40, -36, -56, -45, -121, -37, -42, -121, -44, -56, -33, -121, -113, -116, -38, -112};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static int[] A0B(Collection<? extends Number> collection) {
        if ((collection instanceof AnonymousClass38) == true) goto L5;
        Object[] r4 = collection.toArray();
        int r3 = r4.length;
        int[] r5 = new int[r3];
        int r6 = 0;
    L7:
        if (r6 >= r3) goto L9;
        r5[r6] = ((Number) WZ.A04(r4[r6])).intValue();
        r6 = r6 + 1;
        goto L7
    L9:
        return r5;
    L5:
        return ((AnonymousClass38) collection).A05();
    }

    static {
        A01 = new String[]{"s3nfJFmoB5mLIS4qJGcFpaREKU7XO5Rb", "W0X90hinoLbRugwrlMfBJItOSuTD1fBo", "uLiCYyfmoz81juWzq6c7TRvaokDAgd7K", "UrbhsenRX9EhQgDboPfzNp3nUnf12f", "ow7V3cTX6ZeSu5DLO16", "4lPVtgZcl9Kfu8J0YRCX1yThVB7sLZmz", "FzcBhwomNGOgnlOxXD5Sk", "RZXcs0kqm5Q92DMyM3M2tr0OFsP4PqV8"};
        A0A();
    }

    public static int A00(int value) {
        return value;
    }

    public static int A01(int value, int min, int max) {
        if (min > max) goto L8;
        boolean r4 = true;
    L4:
        String[] r3 = A01;
        String r5 = r3[2];
        String r6 = r3[0];
        if (r5.charAt(5) == r6.charAt(5)) goto L10;
        A01[6] = "EVhdGTJMBuUvG";
        WZ.A0G(r4, A08(16, 47, 31), min, max);
        return Math.min(Math.max(value, min), max);
    L10:
        throw new RuntimeException();
    L8:
        r4 = false;
        goto L4
    }

    public static int A02(long value) {
        int r5 = (int) value;
        if (r5 != value) goto L9;
        boolean r4 = true;
    L5:
        String r3 = A08(0, 16, 50);
        if (A01[7].charAt(30) != 'V') goto L8;
        String[] r6 = A01;
        r6[3] = "eSBCOQ7uVTMFBXTC77WmGuoxyDQfcq";
        r6[4] = "iWJAXWDU80WI8thVFIH";
        WZ.A0H(r4, r3, value);
        return r5;
    L8:
        throw new RuntimeException();
    L9:
        r4 = false;
        goto L5
    }

    public static int A03(long value) {
        if (value <= 2147483647L) goto L7;
        return Integer.MAX_VALUE;
    L7:
        if (value >= (-2147483648L)) goto L11;
        return Integer.MIN_VALUE;
    L11:
        return (int) value;
    }

    public static int A04(int[] array, int target, int start, int end) {
    L2:
        if (start >= end) goto L11;
        int r3 = array[start];
        String[] r4 = A01;
        String r5 = r4[2];
        String r6 = r4[0];
        int r7 = r5.charAt(5);
        int i3 = r6.charAt(5);
        if (r7 == i3) goto L10;
        A01[6] = "R";
        if (r3 == target) goto L7;
        start = start + 1;
        goto L2
    L7:
        return start;
    L10:
        throw new RuntimeException();
    L11:
        return -1;
    }

    public static int A05(int[] array, int target, int start, int end) {
        int r3 = end - 1;
    L3:
        if (r3 < start) goto L8;
        int i3 = array[r3];
        if (i3 == target) goto L6;
        r3 = r3 - 1;
        goto L3
    L6:
        return r3;
    L8:
        return -1;
    }

    public static /* synthetic */ int A06(int[] r3, int r4, int r5, int r6) {
        return A04(r3, r4, r5, r6);
    }

    public static /* synthetic */ int A07(int[] r3, int r4, int r5, int r6) {
        return A05(r3, r4, r5, r6);
    }

    public static List<Integer> A09(int... backingArray) {
        if (backingArray.length != 0) goto L7;
        return Collections.emptyList();
    L7:
        return new AnonymousClass38(backingArray);
    }
}
