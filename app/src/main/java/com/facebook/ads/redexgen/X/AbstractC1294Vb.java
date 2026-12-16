package com.facebook.ads.redexgen.X;

import com.google.common.collect.ElementTypesAreNonnullByDefault;
import com.google.common.collect.ParametricNullness;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vb, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1294Vb {
    public static byte[] A00;
    public static String[] A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @CheckForNull
    public static <V> V A05(@CheckForNull Map<?, V> map, Object key) {
        WZ.A04(map);
        return map.get(key);
    L5:
        return null;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    @CheckForNull
    public static <V> V A06(@CheckForNull Map<?, V> map, Object key) {
        WZ.A04(map);
        return map.remove(key);
    L5:
        return null;
    }

    public static String A07(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] ^ r5) ^ 77);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A09() {
        A00 = new byte[]{12, 0, 101, 120, 112, 101, 99, 116, 101, 100, 83, 105, 122, 101};
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 3 out of bounds for length 3
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0B(@CheckForNull Map<?, ?> map, Object object) {
        if (map != object) goto L6;
        return true;
    L6:
        if ((object instanceof Map) == true) goto L8;
        return false;
    L8:
        return map.entrySet().equals(((Map) object).entrySet());
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 2 out of bounds for length 2
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A0C(@CheckForNull Map<?, ?> map, Object key) {
        WZ.A04(map);
        return map.containsKey(key);
    L5:
        return false;
    }

    static {
        A01 = new String[]{"mAiG95c3PV6PZIbr7CcPZ2Ck9GyMUpyZ", "lw1YZWJ7U1azUuYYKbHXMkT4U3dm1VrT", "aobcnUjLVsEBWzcZtt7kfs9RrWYxZtyr", "ImQAKjjqLJZmYiBF", "uvOQvbJY9PZ3K3nvM", "gEpMLyAnmLcugNo9FYFiqlLdewCmgbEy", "MN0b4tvR", "A6MYtCMGqLq8yCAegpkwWAUcqV2auHKn"};
        A09();
    }

    public static int A00(int expectedSize) {
        if (expectedSize >= 3) goto L7;
        AbstractC1316Vz.A00(expectedSize, A07(2, 12, 77));
        return expectedSize + 1;
    L7:
        if (expectedSize < 1073741824) goto L9;
        return Integer.MAX_VALUE;
    L9:
        return (int) Math.ceil(((double) expectedSize) / 0.75d);
    }

    public static <K, V> Map.Entry<K, V> A01(@ParametricNullness K key, @ParametricNullness V value) {
        return new C07549l(key, value);
    }

    public static <K, V> Iterator<K> A02(final Iterator<Map.Entry<K, V>> entryIterator) {
        return new C07499g(entryIterator);
    }

    public static <K, V> Iterator<V> A03(final Iterator<Map.Entry<K, V>> entryIterator) {
        return new C07489f(entryIterator);
    }

    public static <V> InterfaceC1322Wg<Map.Entry<?, V>, V> A04() {
        return EnumC07479e.A04;
    }

    public static String A08(Map<?, ?> map) {
        StringBuilder r5 = AbstractC1314Vx.A01(map.size()).append('{');
        boolean r3 = true;
        Iterator<Map.Entry<?, ?>> r4 = map.entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L9;
        Map.Entry<?, ?> entry = r4.next();
        if (r3 == true) goto L8;
        r5.append(A07(0, 2, 109));
    L8:
        r3 = false;
        r5.append(entry.getKey()).append('=').append(entry.getValue());
        goto L4
    L9:
        StringBuilder r6 = r5.append('}');
        if (A01[4].length() != 17) goto L12;
        A01[4] = "WvXOrP2Pule709zdu";
        return r6.toString();
    L12:
        throw new RuntimeException();
    }

    public static boolean A0A(@CheckForNull Map<?, ?> map, Object value) {
        return AbstractC1298Vf.A0D(A03(map.entrySet().iterator()), value);
    }
}
