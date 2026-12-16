package com.google.api.client.repackaged.com.google.common.base;

import com.google.api.client.repackaged.com.google.common.annotations.GwtCompatible;
import com.tiktok.appevents.edp.TTEDPEventConstants;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
public final class Preconditions {
    private static String a(int r3, int r4, String r5) {
        if (r3 < 0) goto L4;
        if (r4 < 0) goto L9;
        return l("%s (%s) must not be greater than size (%s)", new Object[]{r5, Integer.valueOf(r3), Integer.valueOf(r4)});
    L9:
        throw new IllegalArgumentException("negative size: " + r4);
    L4:
        return l("%s (%s) must not be negative", new Object[]{r5, Integer.valueOf(r3)});
    }

    public static void b(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    public static void c(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    public static void d(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(l(r4, r5));
    }

    public static Object e(Object r3) {
        r3.getClass();
        return r3;
    }

    public static Object f(Object r3, Object r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(String.valueOf(r4));
    }

    public static Object g(Object r3, String r4, Object... r5) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException(l(r4, r5));
    }

    public static int h(int r3, int r4) {
        return i(r3, r4, TTEDPEventConstants.EDP_EVENT_PROPERTY_INDEX);
    }

    public static int i(int r3, int r4, String r5) {
        if (r3 < 0) goto L6;
        if (r3 > r4) goto L6;
        return r3;
    L6:
        throw new IndexOutOfBoundsException(a(r3, r4, r5));
    }

    public static void j(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    public static void k(boolean r3, String r4, Object... r5) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(l(r4, r5));
    }

    static String l(String r6, Object... r7) {
        String r8 = String.valueOf(r6);
        StringBuilder r3 = new StringBuilder(r8.length() + (r7.length * 16));
        int r4 = 0;
        int r5 = 0;
    L4:
        if (r4 >= r7.length) goto L9;
        int r9 = r8.indexOf("%s", r5);
        if (r9 == (-1)) goto L9;
        r3.append(r8.substring(r5, r9));
        r3.append(r7[r4]);
        r5 = r9 + 2;
        r4 = r4 + 1;
    L9:
        r3.append(r8.substring(r5));
        if (r4 >= r7.length) goto L17;
        r3.append(" [");
        int r10 = r4 + 1;
        r3.append(r7[r4]);
    L13:
        if (r10 >= r7.length) goto L15;
        r3.append(", ");
        r3.append(r7[r10]);
        r10 = r10 + 1;
        goto L13
    L15:
        r3.append(']');
    L17:
        return r3.toString();
    }
}
