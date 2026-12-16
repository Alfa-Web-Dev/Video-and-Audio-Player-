package com.facebook.ads.redexgen.X;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hl, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0961Hl implements InterfaceC2074kl {
    public static byte[] A01;
    public final Map<String, AbstractC2072kj> A00;

    static {
        A01();
    }

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A01, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 8);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A01() {
        A01 = new byte[]{-53, -58, -86, -53, -55, -64, -59, -66};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC2074kl
    public final synchronized String AJu() {
        monitor-enter(this);
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L10
        Iterator<AbstractC2072kj> r4 = this.A00.values().iterator();     // Catch: Throwable -> L10
        if (r4.hasNext() == false) goto L7;
        r4.next();     // Catch: Throwable -> L10
        throw new NullPointerException(A00(0, 8, 79));     // Catch: Throwable -> L10
    L7:
        String r5 = r3.toString();     // Catch: Throwable -> L10
        monitor-exit(this);
        return r5;
    L10:
        th = move-exception;
        throw th;
    }

    public C0961Hl() {
        this.A00 = new HashMap();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2074kl
    public final synchronized void reset() {
        monitor-enter(this);
        this.A00.clear();     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }
}
