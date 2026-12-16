package com.facebook.ads.redexgen.X;

import android.os.Looper;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.jQ, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1992jQ {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 3);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{13, 72, 85, 89, 39, 107, 108, 123, 108, 106, 123, 108, 107, 65, -43, -31, -33, -96, -40, -45, -43, -41, -44, -31, -31, -35, -96, -45, -42, -27};
    }

    public C1992jQ() {
    }

    private Map<Thread, StackTraceElement[]> A01() {
        Map<Thread, StackTraceElement[]> stackTraces = new TreeMap(new C1991jP(this, Looper.getMainLooper().getThread()));
        stackTraces.putAll(Thread.getAllStackTraces());
        return stackTraces;
    }

    public final String A03() {
        Thread mainThread = Looper.getMainLooper().getThread();
        StackTraceElement[] r7 = mainThread.getStackTrace();
        int r6 = r7.length;
        int r5 = 0;
    L3:
        if (r5 >= r6) goto L9;
        StackTraceElement element = r7[r5];
        if (element.getClassName().startsWith(A00(14, 16, 111)) == true) goto L7;
        r5 = r5 + 1;
        goto L3
    L7:
        return element.toString();
    L9:
        return null;
    }

    public final String A04(String r9) {
        StringBuilder r7 = new StringBuilder();
        r7.append(A00(1, 13, 4));
        r7.append(r9);
        String r6 = A00(0, 1, 0);
        r7.append(r6);
        Iterator<Map.Entry<Thread, StackTraceElement[]>> r5 = A01().entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        Map.Entry<Thread, StackTraceElement[]> r3 = r5.next();
        r7.append(r3.getKey().getName());
        r7.append(r6);
        StackTraceElement[] r4 = r3.getValue();
        int r8 = r4.length;
        int r10 = 0;
    L6:
        if (r10 >= r8) goto L4;
        StackTraceElement r11 = r4[r10];
        r7.append('\t');
        r7.append(r11.toString());
        r7.append(r6);
        r10 = r10 + 1;
        goto L6
    L9:
        return r7.toString();
    }
}
