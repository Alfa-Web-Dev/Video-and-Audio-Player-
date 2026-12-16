package com.facebook.ads.redexgen.X;

import android.net.Uri;
import java.util.Map;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Yy, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract /* synthetic */ class AbstractC1388Yy {
    public static String[] A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static InterfaceC1385Yv[] A01(InterfaceC1389Yz r3, Uri r4, Map r5) {
        return r3.A5w();
    }

    static {
        A00 = new String[]{"Q2hGw99Rbb", "Ew4j2OCoW1OPSNekjgieHqlL", "Rw9lVo3z7Q1NnfemvaXcSJO4kwlzu17o", "zLfr", "rT2h8kWUxAO00fgR5o1QEQXCiWJ1e", "IvzFppLgYkbLl", "akht4wpzHkNAxnEw", "qG"};
    }

    public static /* synthetic */ InterfaceC1385Yv[] A00() {
        String[] r3 = A00;
        String r4 = r3[3];
        String r5 = r3[7];
        if (r4.length() == r5.length()) goto L7;
        String[] r6 = A00;
        r6[1] = "nKVjVvoLXJtJeAnf1EVUG5iU";
        r6[4] = "VUyElQIoxpQCggAZf5nnQAzHiwCVc";
        return new InterfaceC1385Yv[0];
    L7:
        throw new RuntimeException();
    }
}
