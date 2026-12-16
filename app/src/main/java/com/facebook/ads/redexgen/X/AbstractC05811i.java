package com.facebook.ads.redexgen.X;

import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.DeprecatedSinceKotlin;
import kotlin.Metadata;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.1i, reason: invalid class name and case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@Metadata
public abstract class AbstractC05811i {
    public static byte[] A00;
    public static String[] A01;
    public static final Object[] A02 = null;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 76);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A00 = new byte[]{31, 43, 40, 40, 33, 31, 48, 37, 43, 42, -22, -10, -9, 0, -42, -19, -81, -75, -75, -75, -80, -17, -10, -19, -19, -95, -28, -30, -17, -17, -16, -11, -95, -29, -26, -95, -28, -30, -12, -11, -95, -11, -16, -95, -17, -16, -17, -82, -17, -10, -19, -19, -95, -11, -6, -15, -26, -95, -20, -16, -11, -19, -22, -17, -81, -62, -13, -13, -30, -6, -67, -20, -16, -11, -19, -22, -17, -81, -62, -17, -6, -64, -65};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:125)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Deprecated
    @DeprecatedSinceKotlin
    public static final Object[] A02(Collection<?> r7) {
        C1g.A09(r7, A00(0, 10, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE));
        int r3 = r7.size();
        if (r3 == 0) goto L5;
        Iterator<?> r8 = r7.iterator();
        if (r8.hasNext() == false) goto L44;
        Object[] r4 = new Object[r3];
        String[] r5 = A01;
        String r6 = r5[4];
        String r9 = r5[1];
        if (r6.length() == r9.length()) goto L34;
        A01[7] = "RBKivIY57JQgqBCnQiuvt7rg8FSSFcvN";
        int r10 = 0;
    L12:
        r10 = r10 + 1;
        r4[r10] = r8.next();
        int r11 = r4.length;
        String r12 = A00(10, 11, 59);
        if (r10 >= r11) goto L14;
        if (r8.hasNext() == true) goto L12;
        Object[] r13 = Arrays.copyOf(r4, r10);
        C1g.A08(r13, r12);
        return r13;
    L14:
        boolean r14 = r8.hasNext();
        String[] r15 = A01;
        String r16 = r15[5];
        String r17 = r15[0];
        if (r16.charAt(0) == r17.charAt(0)) goto L32;
        A01[7] = "EivW1tnkzbwqNWBtsoIUxwnFoAaiYxH4";
        if (r14 == false) goto L46;
        int r18 = ((r10 * 3) + 1) >>> 1;
        if (r18 <= r10) goto L22;
    L24:
        r4 = Arrays.copyOf(r4, r18);
        C1g.A08(r4, r12);
        goto L12
    L22:
        if (r10 >= 2147483645) goto L30;
        r18 = 2147483645;
        goto L24
    L30:
        throw new OutOfMemoryError();
    L46:
        return r4;
    L32:
        throw new RuntimeException();
    L34:
        throw new RuntimeException();
    L44:
        return A02;
    L5:
        return A02;
    }

    static {
        A01 = new String[]{"Xi67YWaXLJZWqhRsB8SvZdkDn2uXCi1T", "X8XRpgZpu4J2FMNY2R0Im54Lc", "uAp3FxCXIvTUkclpRHbafTdd", "yWg", "kCaq3ZceSZ4xKH", "0ytorNMA8n21LRZOAZR41tORWa47tSnO", "V8IBWi2DfHR6SVI", "jzlGtxrHiOgIbEefJzDEiDs4vGk2Cgvb"};
        A01();
        A02 = new Object[0];
    }

    @Deprecated
    @DeprecatedSinceKotlin
    public static final Object[] A03(Collection<?> r8, Object[] r9) {
        C1g.A09(r8, A00(0, 10, Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE));
        if (r9 == null) goto L50;
        int r3 = r8.size();
        if (r3 != 0) goto L11;
        int $i$f$toArrayImpl = r9.length;
        if ($i$f$toArrayImpl <= 0) goto L10;
        r9[0] = null;
    L10:
        return r9;
    L11:
        Iterator<?> r6 = r8.iterator();
        boolean r4 = r6.hasNext();
        if (A01[3].length() != 3) goto L14;
        String[] r5 = A01;
        r5[2] = "YhRYCedHt9dN7q9AqXu4tWwm";
        r5[6] = "Pu6AKl3cuGA7cYl";
        if (r4 == false) goto L18;
        int $i$f$toArrayImpl2 = r9.length;
        if (r3 > $i$f$toArrayImpl2) goto L44;
        Object[] r7 = r9;
    L23:
        int size$iv = 0;
    L24:
        size$iv = size$iv + 1;
        r7[size$iv] = r6.next();
        int r10 = r7.length;
        String r11 = A00(10, 11, 59);
        if (size$iv >= r10) goto L27;
        if (r6.hasNext() == true) goto L24;
        if (r7 != r9) goto L42;
        r9[size$iv] = null;
    L60:
        return r9;
    L42:
        r9 = Arrays.copyOf(r7, size$iv);
        C1g.A08(r9, r11);
        goto L60
    L27:
        if (r6.hasNext() == false) goto L61;
        int $i$f$toArrayImpl3 = size$iv * 3;
        int $i$f$toArrayImpl4 = ($i$f$toArrayImpl3 + 1) >>> 1;
        if ($i$f$toArrayImpl4 <= size$iv) goto L32;
    L34:
        r7 = Arrays.copyOf(r7, $i$f$toArrayImpl4);
        C1g.A08(r7, r11);
        String[] r12 = A01;
        String r13 = r12[4];
        String r14 = r12[1];
        int size$iv2 = r13.length();
        int $i$f$toArrayImpl5 = r14.length();
        if (size$iv2 == $i$f$toArrayImpl5) goto L46;
        Object[] result$iv = A01;
        result$iv[7] = "t75y3a9XWSg9UWVOHsHEmPOwlRRgWpfZ";
        goto L24
    L46:
        throw new RuntimeException();
    L32:
        if (size$iv >= 2147483645) goto L48;
        $i$f$toArrayImpl4 = 2147483645;
        goto L34
    L48:
        throw new OutOfMemoryError();
    L61:
        return r7;
    L44:
        Object r15 = Array.newInstance(r9.getClass().getComponentType(), r3);
        C1g.A07(r15, A00(21, 62, 53));
        r7 = (Object[]) r15;
        goto L23
    L18:
        if (r9.length <= 0) goto L10;
        r9[0] = null;
        goto L10
    L14:
        throw new RuntimeException();
    L50:
        throw new NullPointerException();
    }
}
