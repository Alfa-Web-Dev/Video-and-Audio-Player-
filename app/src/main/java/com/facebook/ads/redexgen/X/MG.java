package com.facebook.ads.redexgen.X;

import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class MG implements InterfaceC1694eW {
    public static String[] A02;
    public static final MG A03 = null;
    public int A00;
    public final Map<String, byte[]> A01;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 5 out of bounds for length 5
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static void A02(HashMap<String, byte[]> r3, Map<String, Object> r4) {
        Iterator<Map.Entry<String, Object>> r5 = r4.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry<String, Object> r6 = r5.next();
        r3.put(r6.getKey(), A04(r6.getValue()));
        goto L4
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public static boolean A03(Map<String, byte[]> r4, Map<String, byte[]> r5) {
        if (r4.size() == r5.size()) goto L5;
        return false;
    L5:
        Iterator<Map.Entry<String, byte[]>> r3 = r4.entrySet().iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        Map.Entry<String, byte[]> r6 = r3.next();
        if (Arrays.equals(r6.getValue(), r5.get(r6.getKey())) == true) goto L7;
        return false;
    L11:
        return true;
    }

    static {
        A02 = new String[]{"tHIxLrLE", "IxFhKPvaoxD0VQesnJF3iXAhHFCBXd3U", "Mt7WkNRkSixWeZ", "3NLK6E697RszsRzeaJINeoLCJHfPDhsT", "JeqM7ySnSEcfJ46rEA5WOjR5cPawbBex", "7hWC3g29mNlfw9Sa6a96dfCrmBFd", "u4ezoTfN06taZhCQIP75LuZm3JbllhhD", "boKPMSmNS7UHIj0vys9qYc8OI4xdhwBV"};
        A03 = new MG(Collections.emptyMap());
    }

    public MG() {
        this(Collections.emptyMap());
    }

    public MG(Map<String, byte[]> metadata) {
        this.A01 = Collections.unmodifiableMap(metadata);
    }

    public static Map<String, byte[]> A00(Map<String, byte[]> otherMetadata, C1695eX r3) {
        HashMap r4 = new HashMap(otherMetadata);
        A01(r4, r3.A08());
        A02(r4, r3.A09());
        return r4;
    }

    public static void A01(HashMap<String, byte[]> metadata, List<String> names) {
        int r3 = 0;
    L3:
        int i3 = names.size();
        if (r3 >= i3) goto L6;
        metadata.remove(names.get(r3));
        r3 = r3 + 1;
        goto L3
    }

    public static byte[] A04(Object r3) {
        if ((r3 instanceof Long) == false) goto L7;
        return ByteBuffer.allocate(8).putLong(((Long) r3).longValue()).array();
    L7:
        if ((r3 instanceof String) == false) goto L11;
        return ((String) r3).getBytes(AbstractC1334Wt.A05);
    L11:
        if ((r3 instanceof byte[]) == false) goto L15;
        return (byte[]) r3;
    L15:
        throw new IllegalArgumentException();
    }

    public final MG A05(C1695eX r3) {
        Map<String, byte[]> r4 = A00(this.A01, r3);
        Map<String, byte[]> mutatedMetadata = this.A01;
        if (A03(mutatedMetadata, r4) == false) goto L6;
        return this;
    L6:
        return new MG(r4);
    }

    public final Set<Map.Entry<String, byte[]>> A06() {
        return this.A01.entrySet();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1694eW
    public final long A7H(String r3, long r4) {
        byte[] bytes = this.A01.get(r3);
        if (bytes != null) goto L5;
        return r4;
    L5:
        return ByteBuffer.wrap(bytes).getLong();
    }

    @Override // com.facebook.ads.redexgen.X.InterfaceC1694eW
    public final String A7J(String r4, String r5) {
        byte[] r3 = this.A01.get(r4);
        if (r3 != null) goto L5;
        return r5;
    L5:
        return new String(r3, AbstractC1334Wt.A05);
    }

    public final boolean equals(Object r5) {
        if (this != r5) goto L5;
        return true;
    L5:
        if (r5 == null) goto L10;
        Class<?> r3 = getClass();
        if (A02[1].charAt(18) == 'T') goto L15;
        String[] r4 = A02;
        r4[7] = "6r2AG8KzSIJYPm0ymJrbXII3fUPa22Nm";
        r4[4] = "C0ekPVmQSraQipc5Ub5LGRKtpypKPfgh";
        if (r3 == r5.getClass()) goto L13;
        return false;
    L13:
        return A03(this.A01, ((MG) r5).A01);
    L15:
        throw new RuntimeException();
    L10:
        return false;
    }

    public final int hashCode() {
        if (this.A00 != 0) goto L9;
        int r4 = 0;
        Iterator<Map.Entry<String, byte[]>> r3 = this.A01.entrySet().iterator();
    L6:
        if (r3.hasNext() == false) goto L8;
        Map.Entry<String, byte[]> entry = r3.next();
        int r5 = entry.getKey().hashCode();
        int result = Arrays.hashCode(entry.getValue());
        r4 = r4 + (r5 ^ result);
        goto L6
    L8:
        this.A00 = r4;
    L9:
        int r6 = this.A00;
        if (A02[1].charAt(18) == 'T') goto L14;
        String[] r7 = A02;
        r7[0] = "KdxSxAZt";
        r7[2] = "LTz56xi50lNSvM";
        return r6;
    L14:
        throw new RuntimeException();
    }
}
