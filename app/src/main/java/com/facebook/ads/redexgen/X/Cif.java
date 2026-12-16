package com.facebook.ads.redexgen.X;

import java.util.List;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.if, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class Cif {
    public static String[] A01;
    public final InterfaceC1945ie A00;

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 6 out of bounds for length 6
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    private int A00(List<C1923iH> r5) {
        boolean r3 = false;
        int r4 = r5.size() - 1;
    L3:
        if (r4 < 0) goto L10;
        if (r5.get(r4).A00 != 8) goto L8;
        if (r3 == false) goto L9;
        return r4;
    L9:
        r4 = r4 - 1;
        goto L3
    L8:
        r3 = true;
        goto L9
    L10:
        return -1;
    }

    /* JADX WARN: Failed to parse debug info
    java.lang.ArrayIndexOutOfBoundsException: Index 4 out of bounds for length 4
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.startVar(DebugInfoParser.java:203)
    	at jadx.plugins.input.dex.sections.debuginfo.DebugInfoParser.process(DebugInfoParser.java:135)
    	at jadx.plugins.input.dex.sections.DexCodeReader.getDebugInfo(DexCodeReader.java:122)
    	at jadx.core.dex.nodes.MethodNode.getDebugInfo(MethodNode.java:656)
    	at jadx.core.dex.visitors.debuginfo.DebugInfoAttachVisitor.visit(DebugInfoAttachVisitor.java:38)
     */
    public final void A05(List<C1923iH> r3) {
    L2:
        int r4 = A00(r3);
        if (r4 == (-1)) goto L5;
        A01(r3, r4, r4 + 1);
        goto L2
    }

    static {
        A01 = new String[]{"1CU3iw4Trc3qggngkxP7P26jEGLrLZaR", "qcH7HKgKdAybLTWn0rmK7JyCE0S9C8rn", "oNJ0dA1Zpt4CixMfeWT18n5RxX88Y0E3", "FZ8N3xW3PfzdZjJWrErZ2QIuE13XuJtD", "DvPOKoiXqOiYMgjx6IqCziqOSBLzEcJY", "MpMZeZ7xc490HXAXJonG5r1KTyiIoUHH", "NGMd8PbmdSzgSLgNcWdVjgLa", "jY1Ixh6DMe9BpV8yAbg842YJP45AQ2Eb"};
    }

    public Cif(InterfaceC1945ie r3) {
        this.A00 = r3;
    }

    private void A01(List<C1923iH> r7, int r8, int r9) {
        C1923iH r3 = r7.get(r8);
        C1923iH r5 = r7.get(r9);
        switch(r5.A00) {
            case 1: goto L7;
            case 2: goto L6;
            case 3: goto L4;
            case 4: goto L5;
            default: goto L4;
        };
    L4:
        return;
    L5:
        A04(r7, r8, r3, r9, r5);
        return;
    L6:
        A03(r7, r8, r3, r9, r5);
        return;
    L7:
        A02(r7, r8, r3, r9, r5);
    }

    private void A02(List<C1923iH> r4, int r5, C1923iH r6, int r7, C1923iH r8) {
        int r3 = 0;
        int r9 = r6.A01;
        int offset = r8.A02;
        if (r9 >= offset) goto L5;
        r3 = 0 - 1;
    L5:
        int r10 = r6.A02;
        int offset2 = r8.A02;
        if (r10 >= offset2) goto L8;
        r3 = r3 + 1;
    L8:
        int r11 = r8.A02;
        int offset3 = r6.A02;
        if (r11 > offset3) goto L11;
        int r12 = r6.A02;
        int offset4 = r8.A01;
        r6.A02 = r12 + offset4;
    L11:
        int r13 = r8.A02;
        int offset5 = r6.A01;
        if (r13 > offset5) goto L14;
        int r14 = r6.A01;
        int offset6 = r8.A01;
        r6.A01 = r14 + offset6;
    L14:
        int offset7 = r8.A02;
        r8.A02 = offset7 + r3;
        r4.set(r5, r8);
        r4.set(r7, r6);
    }

    private final void A03(List<C1923iH> r9, int r10, C1923iH r11, int r12, C1923iH r13) {
        C1923iH r3 = null;
        boolean r7 = false;
        if (r11.A02 >= r11.A01) goto L29;
        boolean r6 = false;
        if (r13.A02 != r11.A02) goto L10;
        if (r13.A01 != (r11.A01 - r11.A02)) goto L10;
        r7 = true;
    L10:
        if (r11.A01 >= r13.A02) goto L22;
        r13.A02--;
    L13:
        if (r11.A02 > r13.A02) goto L19;
        r13.A02++;
    L15:
        if (r7 == false) goto L34;
        r9.set(r10, r13);
        r9.remove(r12);
        this.A00.AIk(r11);
        return;
    L34:
        if (r6 == false) goto L57;
        if (r3 == null) goto L43;
        if (r11.A02 <= r3.A02) goto L40;
        r11.A02 -= r3.A01;
    L40:
        if (r11.A01 <= r3.A02) goto L43;
        r11.A01 -= r3.A01;
    L43:
        if (r11.A02 <= r13.A02) goto L46;
        r11.A02 -= r13.A01;
    L46:
        if (r11.A01 <= r13.A02) goto L48;
        r11.A01 -= r13.A01;
    L48:
        r9.set(r10, r13);
        String[] r4 = A01;
        if (r4[1].charAt(7) == r4[5].charAt(7)) goto L71;
        String[] r5 = A01;
        r5[1] = "R1vl9Esi4EQuoIO0IEs3BYKA9Bp2yfIo";
        r5[5] = "ll7MLLjNdpT1F8Cd0W3dCYnGe1w6KT9M";
        if (r11.A02 == r11.A01) goto L56;
        r9.set(r12, r11);
    L53:
        if (r3 == null) goto L75;
        r9.add(r10, r3);
        return;
    L75:
        return;
    L56:
        r9.remove(r12);
        goto L53
    L71:
        throw new RuntimeException();
    L57:
        if (r3 == null) goto L65;
        if (r11.A02 < r3.A02) goto L62;
        r11.A02 -= r3.A01;
    L62:
        if (r11.A01 < r3.A02) goto L65;
        r11.A01 -= r3.A01;
    L65:
        if (r11.A02 < r13.A02) goto L68;
        r11.A02 -= r13.A01;
    L68:
        if (r11.A01 < r13.A02) goto L48;
        r11.A01 -= r13.A01;
        goto L48
    L19:
        if (r11.A02 >= (r13.A02 + r13.A01)) goto L15;
        int remaining = (r13.A02 + r13.A01) - r11.A02;
        r3 = this.A00.ADb(2, r11.A02 + 1, remaining, null);
        r13.A01 = r11.A02 - r13.A02;
        goto L15
    L22:
        if (r11.A01 >= (r13.A02 + r13.A01)) goto L13;
        r13.A01--;
        r11.A00 = 2;
        r11.A01 = 1;
        int remaining2 = r13.A01;
        if (A01[6].length() == 11) goto L73;
        String[] r8 = A01;
        r8[2] = "8AUTweiK2qHuqKAjuAP9RAHRjtqC9cI5";
        r8[3] = "fxjAamJyQJjVOLb9u9QxKoC9co41mLuZ";
        if (remaining2 != 0) goto L74;
        r9.remove(r12);
        this.A00.AIk(r13);
        return;
    L74:
        return;
    L73:
        throw new RuntimeException();
    L29:
        r6 = true;
        if (r13.A02 != (r11.A01 + 1)) goto L10;
        if (r13.A01 != (r11.A02 - r11.A01)) goto L10;
        r7 = true;
        goto L10
    }

    private final void A04(List<C1923iH> r9, int r10, C1923iH r11, int r12, C1923iH r13) {
        C1923iH r6 = null;
        C1923iH r4 = null;
        if (r11.A01 >= r13.A02) goto L20;
        r13.A02--;
    L6:
        if (r11.A02 > r13.A02) goto L18;
        r13.A02++;
    L8:
        r9.set(r12, r11);
        if (r13.A01 <= 0) goto L16;
        r9.set(r10, r13);
    L11:
        if (r6 == null) goto L13;
        r9.add(r10, r6);
    L13:
        if (r4 == null) goto L23;
        r9.add(r10, r4);
        return;
    L23:
        return;
    L16:
        r9.remove(r10);
        this.A00.AIk(r13);
        goto L11
    L18:
        if (r11.A02 >= (r13.A02 + r13.A01)) goto L8;
        int r7 = (r13.A02 + r13.A01) - r11.A02;
        r4 = this.A00.ADb(4, r11.A02 + 1, r7, r13.A03);
        r13.A01 -= r7;
        goto L8
    L20:
        int remaining = r11.A01;
        if (remaining >= (r13.A02 + r13.A01)) goto L6;
        r13.A01--;
        r6 = this.A00.ADb(4, r11.A02, 1, r13.A03);
        goto L6
    }
}
