package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Arrays;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class W1<K, V> implements Map.Entry<K, V> {
    public static byte[] A00;

    static {
        A02();
    }

    public static String A01(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 86);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A02() {
        A00 = new byte[]{47};
    }

    @Override // java.util.Map.Entry
    @ParametricNullness
    public abstract K getKey();

    @Override // java.util.Map.Entry
    @ParametricNullness
    public abstract V getValue();

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @Override // java.util.Map.Entry
    public int hashCode() {
        K r3 = getKey();
        V r4 = getValue();
        int r5 = 0;
        if (r3 != null) goto L9;
        int r6 = 0;
    L5:
        if (r4 == null) goto L7;
        r5 = r4.hashCode();
    L7:
        return r5 ^ r6;
    L9:
        r6 = r3.hashCode();
        goto L5
    }

    @Override // java.util.Map.Entry
    @ParametricNullness
    public abstract V setValue(@ParametricNullness V value);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W1 != com.google.common.collect.AbstractMapEntry<K, V> */
    public W1() {
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W1 != com.google.common.collect.AbstractMapEntry<K, V> */
    @Override // java.util.Map.Entry
    public boolean equals(@CheckForNull Object object) {
        if ((object instanceof Map.Entry) == false) goto L10;
        Map.Entry r4 = (Map.Entry) object;
        if (A5.A01(getKey(), r4.getKey()) == true) goto L7;
        return false;
    L7:
        if (A5.A01(getValue(), r4.getValue()) == false) goto L12;
        return true;
    L12:
        return false;
    L10:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.W1 != com.google.common.collect.AbstractMapEntry<K, V> */
    public final String toString() {
        return getKey() + A01(0, 1, 68) + getValue();
    }
}
