package com.facebook.ads.redexgen.X;

import com.google.common.base.ElementTypesAreNonnullByDefault;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class WF {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static <T> WW<T> A00(WW<? super T> first, WW<? super T> second) {
        return new A4(A04((WW) WZ.A04(first), (WW) WZ.A04(second)), null);
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 46);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{28, 62, 41, 40, 37, 47, 45, 56, 41, 63, 98};
    }

    static {
        A01 = new String[]{"XGW4HhyFX8orrxnbDzWvDvwklBbzPf8b", "dXWM1N1SNJ2DgBF2aHNNDPzP0Ky0TA0B", "g3hH72U14lcYXFrIJyuvwuQVTxcULMhJ", "ivC5N95w0bjRv0tpaGCz4IXZdRohRvzA", "FIimEYpiN3S417Cm4dySf7ezAocU4ph0", "pdverDB0kapyzWg", "9IcjPHQ", "aMBHwpY"};
        A05();
    }

    public static String A02(String methodName, Iterable<?> components) {
        StringBuilder r3 = new StringBuilder(A01(0, 11, 98)).append(methodName).append('(');
        boolean r6 = true;
        Iterator<?> r5 = components.iterator();
    L4:
        if (r5.hasNext() == false) goto L16;
        Object r4 = r5.next();
        String[] r7 = A01;
        String r8 = r7[3];
        String r9 = r7[1];
        if (r8.charAt(16) != r9.charAt(16)) goto L8;
        String[] r10 = A01;
        r10[3] = "Fgz5XwI3mxYX5MaQaBxoAlS5oGdULyzG";
        r10[1] = "c6ohRiAHCGzhaMLAa5rrssUSn3MeHuvo";
        if (r6 == true) goto L12;
        r3.append(',');
    L12:
        r3.append(r4);
        String[] r11 = A01;
        String r12 = r11[2];
        String r13 = r11[4];
        if (r12.charAt(26) != r13.charAt(26)) goto L14;
        A01[0] = "OvExshVH4SJpg9Dk0rzCo3Rky6NnLXpj";
        r6 = false;
        goto L4
    L14:
        String[] r14 = A01;
        r14[5] = "tUhlrSKFHrZjhFh";
        r14[7] = "ufIOxEK";
        r6 = false;
        goto L4
    L8:
        throw new RuntimeException();
    L16:
        StringBuilder builder = r3.append(')');
        return builder.toString();
    }

    public static /* synthetic */ String A03(String r3, Iterable r4) {
        return A02(r3, r4);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.WW != com.google.common.base.Predicate<? super T> */
    public static <T> List<WW<? super T>> A04(WW<? super T> first, WW<? super T> second) {
        return Arrays.asList(new WW[]{first, second});
    }
}
