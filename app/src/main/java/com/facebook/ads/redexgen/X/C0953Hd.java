package com.facebook.ads.redexgen.X;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Hd, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C0953Hd implements InterfaceC2092l3 {
    public final Map<String, Set<String>> A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:147)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // com.facebook.ads.redexgen.X.InterfaceC2092l3
    public final synchronized boolean AB4(String r3, String r4) {
        monitor-enter(this);
        Set<String> r5 = this.A00.get(r4);     // Catch: Throwable -> L11
        if (r5 == null) goto L8;
        if (r5.contains(r3) == false) goto L8;
        boolean r6 = true;
    L9:
        monitor-exit(this);
        return r6;
    L8:
        r6 = false;
    L11:
        th = move-exception;
        throw th;
    }

    public C0953Hd() {
        this.A00 = new HashMap();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2092l3
    public final synchronized void A5Y(String r3) {
        monitor-enter(this);
        this.A00.remove(r3);     // Catch: Throwable -> L6
        monitor-exit(this);
        return;
    L6:
        th = move-exception;
        throw th;
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC2092l3
    public final synchronized void AKX(String r3, String r4) {
        monitor-enter(this);
        Set<String> r5 = this.A00.get(r4);     // Catch: Throwable -> L9
        if (r5 != null) goto L6;
        r5 = new HashSet();     // Catch: Throwable -> L9
        this.A00.put(r4, r5);     // Catch: Throwable -> L9
    L6:
        r5.add(r3);     // Catch: Throwable -> L9
        monitor-exit(this);
        return;
    L9:
        th = move-exception;
        throw th;
    }
}
