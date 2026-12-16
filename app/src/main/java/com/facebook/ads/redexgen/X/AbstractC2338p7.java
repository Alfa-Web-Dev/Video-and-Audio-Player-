package com.facebook.ads.redexgen.X;

import android.app.Activity;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.p7, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2338p7 {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 8 out of bounds for length 8
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static Activity A01() throws ClassNotFoundException, NoSuchMethodException, NoSuchFieldException, InvocationTargetException, IllegalAccessException {
        Class<?> r5 = Class.forName(A02(8, 26, 42));
        String r3 = A02(34, 21, 81);
        Object r4 = r5.getMethod(r3, new Class[0]).invoke(null, new Object[0]);
        String[] r6 = A01;
        String r7 = r6[5];
        String r8 = r6[0];
        if (r7.charAt(1) == r8.charAt(1)) goto L16;
        A01[3] = "txwguCj";
        Field r9 = r5.getDeclaredField(A02(55, 11, 68));
        r9.setAccessible(true);
        Map r10 = (Map) r9.get(r4);
        if (r10 != null) goto L7;
        return null;
    L7:
        Iterator r11 = r10.values().iterator();
    L9:
        if (r11.hasNext() == false) goto L14;
        Object r12 = r11.next();
        Class<?> r13 = r12.getClass();
        Field r14 = r13.getDeclaredField(A02(66, 6, Sdk.SDKError.Reason.INVALID_LOG_ERROR_ENDPOINT_VALUE));
        r14.setAccessible(true);
        if (r14.getBoolean(r12) == true) goto L9;
        Field r15 = r13.getDeclaredField(A02(0, 8, 94));
        r15.setAccessible(true);
        return (Activity) r15.get(r12);
    L14:
        return null;
    L16:
        throw new RuntimeException();
    }

    public static String A02(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 27);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A03() {
        A00 = new byte[]{-38, -36, -19, -30, -17, -30, -19, -14, -90, -77, -87, -73, -76, -82, -87, 115, -90, -75, -75, 115, -122, -88, -71, -82, -69, -82, -71, -66, -103, -83, -73, -86, -90, -87, -49, -31, -34, -34, -47, -38, -32, -83, -49, -32, -43, -30, -43, -32, -27, -64, -44, -34, -47, -51, -48, -52, -96, -62, -45, -56, -43, -56, -45, -56, -60, -46, 7, -8, 12, 10, -4, -5};
    }

    static {
        A01 = new String[]{"xZfMamQuDxA6bTypucZ197RYNE4mvlcN", "WM0zVtm2JGvaa9vSTXp0h2YRnQYxQrEK", "zqBzoL42qzu0Qf2lHCAA6YBTmmWkuand", "YX", "FDV889hBrMc5nJiB7wS69W2fLt8zA89o", "6y0uOKezMm2TBG2XREAais4zy5M1tLxd", "BNfVr0yjl5IIjo2JSDZlUi53002WU8UZ", "l8KF2ZVrYmK9QbzsZWlXvJRb7XPAUhEH"};
        A03();
    }

    public static Activity A00() {
        return A01();
    L4:
        return null;
    }
}
