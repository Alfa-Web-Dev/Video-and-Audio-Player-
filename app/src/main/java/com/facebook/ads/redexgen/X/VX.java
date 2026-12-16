package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class VX {
    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A01(@CheckForNull InterfaceC1293Va<?, ?> multimap, Object object) {
        if (object != multimap) goto L6;
        return true;
    L6:
        if ((object instanceof InterfaceC1293Va) == true) goto L8;
        return false;
    L8:
        return multimap.A4i().equals(((InterfaceC1293Va) object).A4i());
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W8 != com.google.common.base.Supplier<? extends java.util.List<V>> */
    public static <K, V> InterfaceC07509h<K, V> A00(final Map<K, Collection<V>> map, final W8<? extends List<V>> factory) {
        return new C3P(map, factory);
    }
}
