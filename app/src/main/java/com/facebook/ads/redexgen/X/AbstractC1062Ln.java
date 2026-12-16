package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.Arrays;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.dataflow.qual.Pure;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Ln, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1062Ln {
    public static byte[] A00;

    static {
        A06();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 1 out of bounds for length 1
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @EnsuresNonNull
    @Pure
    public static <T> T A01(T r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new NullPointerException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 1 out of bounds for length 1
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @EnsuresNonNull
    @Pure
    public static <T> T A02(T r3) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new IllegalStateException();
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @EnsuresNonNull
    @Pure
    public static <T> T A03(T r3, Object r4) {
        if (r3 == null) goto L5;
        return r3;
    L5:
        throw new IllegalStateException(String.valueOf(r4));
    }

    public static String A04(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 81);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A06() {
        A00 = new byte[]{-24, 13, 3, 4, 23, -39, -65, -60, 3, -51, -65, -14, 19, 0, 17, 19, -39, -65, -60, 3, -51, -65, -21, 8, 12, 8, 19, -39, -65, -60, 3};
    }

    @Pure
    public static int A00(int r4, int r5, int r6) {
        if (r4 < r5) goto L6;
        if (r4 >= r6) goto L6;
        return r4;
    L6:
        throw new IndexOutOfBoundsException(String.format(A04(0, 31, 78), new Object[]{Integer.valueOf(r4), Integer.valueOf(r5), Integer.valueOf(r6)}));
    }

    @EnsuresNonNull
    @Pure
    public static String A05(String r3) {
        if (TextUtils.isEmpty(r3) == true) goto L6;
        return r3;
    L6:
        throw new IllegalArgumentException();
    }

    @Pure
    public static void A07(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException();
    }

    @Pure
    public static void A08(boolean r3) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException();
    }

    @Pure
    public static void A09(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalArgumentException(String.valueOf(r4));
    }

    @Pure
    public static void A0A(boolean r3, Object r4) {
        if (r3 == false) goto L5;
        return;
    L5:
        throw new IllegalStateException(String.valueOf(r4));
    }
}
