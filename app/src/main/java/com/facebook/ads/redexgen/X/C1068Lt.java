package com.facebook.ads.redexgen.X;

import android.os.Bundle;
import android.util.SparseArray;
import com.facebook.ads.androidx.media3.common.Bundleable;
import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Lt, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1068Lt {
    public static String[] A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static <T extends InterfaceC1018Jt> AbstractC07539k<T> A01(InterfaceC1017Js<T> r3, List<Bundle> r4) {
        C06334d r5 = AbstractC07539k.A01();
        int r6 = 0;
    L4:
        if (r6 >= r4.size()) goto L7;
        r5.A04(r3.A7F((Bundle) AbstractC1062Ln.A01(r4.get(r6))));
        r6 = r6 + 1;
        goto L4
    L7:
        return r5.A05();
    }

    static {
        A00 = new String[]{"4iWaQX9QL0TV7ciG", "xT1DBnx3cgqSI1EHRIJwYOLbDuZXZSSy", "zf4ERY3epGDBpzw7qq", "RVk2EvtAO6JxDlUsvytnaWlyeZGN0zQx", "4SbbE41KWjNAZ40flvn9aeYMmzNdDWTu", "VvpAlJlvg5jCIDhdzyGj2bOvFlVVLQ9f", "Y1o2uThHomph9fqnYqxDCn", "j5QvKsjh7m2QCLDYHybofUYs0e8V1AN4"};
    }

    public C1068Lt() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Js != com.facebook.ads.androidx.media3.common.Bundleable$Creator<T extends com.facebook.ads.redexgen.X.Jt> */
    public static <T extends InterfaceC1018Jt> SparseArray<T> A00(InterfaceC1017Js<T> r6, SparseArray<Bundle> r7) {
        Bundleable.Creator<T> creator = new SparseArray(r7.size());
        int r3 = 0;
    L3:
        int r5 = r7.size();
        int i3 = A00[1].charAt(5);
        if (i3 == 84) goto L10;
        A00[0] = "yJ7q7c4kcteAallN";
        if (r3 >= r5) goto L8;
        int i4 = r7.keyAt(r3);
        creator.put(i4, r6.A7F(r7.valueAt(r3)));
        r3 = r3 + 1;
        goto L3
    L8:
        return creator;
    L10:
        throw new RuntimeException();
    }

    public static void A02(Bundle r3) {
        if (r3 == null) goto L5;
        r3.setClassLoader((ClassLoader) N1.A0f(C1068Lt.class.getClassLoader()));
        return;
    }
}
