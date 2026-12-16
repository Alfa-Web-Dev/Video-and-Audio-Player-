package com.bytedance.adsdk.qam.nf.jdl;

import com.bytedance.adsdk.qam.nf.nf.qam.bb;
import com.bytedance.adsdk.qam.nf.nf.qam.cd;
import com.bytedance.adsdk.qam.nf.nf.qam.dvi;
import com.bytedance.adsdk.qam.nf.nf.qam.jdl;
import com.bytedance.adsdk.qam.nf.nf.qam.mug;
import com.bytedance.adsdk.qam.nf.nf.qam.oe;
import com.bytedance.adsdk.qam.nf.nf.qam.qgq;
import com.bytedance.adsdk.qam.nf.nf.qam.qz;
import com.bytedance.adsdk.qam.nf.nf.qam.wc;
import com.bytedance.adsdk.qam.nf.nf.qam.xi;
import com.bytedance.adsdk.qam.nf.nf.qam.xp;
import com.bytedance.adsdk.qam.nf.sh.lej;
import com.bytedance.adsdk.qam.nf.sh.sh;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nf {

    /* JADX INFO: renamed from: com.bytedance.adsdk.qam.nf.jdl.nf$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[lej.values().length];
            qam = r3;
            r3[lej.oe.ordinal()] = 1;     // Catch: NoSuchFieldError -> L17
        L34:
            qam[lej.dvi.ordinal()] = 2;     // Catch: NoSuchFieldError -> L18
        L40:
            qam[lej.cd.ordinal()] = 3;     // Catch: NoSuchFieldError -> L19
        L54:
            qam[lej.mug.ordinal()] = 4;     // Catch: NoSuchFieldError -> L20
        L36:
            qam[lej.qi.ordinal()] = 5;     // Catch: NoSuchFieldError -> L21
        L42:
            qam[lej.jdl.ordinal()] = 6;     // Catch: NoSuchFieldError -> L22
        L46:
            qam[lej.nih.ordinal()] = 7;     // Catch: NoSuchFieldError -> L23
        L50:
            qam[lej.wc.ordinal()] = 8;     // Catch: NoSuchFieldError -> L24
        L32:
            qam[lej.no.ordinal()] = 9;     // Catch: NoSuchFieldError -> L25
        L38:
            qam[lej.xi.ordinal()] = 10;     // Catch: NoSuchFieldError -> L26
        L44:
            qam[lej.qgq.ordinal()] = 11;     // Catch: NoSuchFieldError -> L27
        L48:
            qam[lej.lej.ordinal()] = 12;     // Catch: NoSuchFieldError -> L28
        L30:
            qam[lej.sh.ordinal()] = 13;     // Catch: NoSuchFieldError -> L29
            return;
        }
    }

    private static void lej(List<com.bytedance.adsdk.qam.nf.nf.qam> r3, String r4, int r5) {
        Iterator<com.bytedance.adsdk.qam.nf.nf.qam> r6 = r3.iterator();
    L4:
        if (r6.hasNext() == false) goto L10;
        if (sh.qam(r6.next().qam()) == false) goto L4;
        throw new IllegalArgumentException(r4.substring(0, r5));
    }

    private static Deque<com.bytedance.adsdk.qam.nf.nf.qam> nf(List<com.bytedance.adsdk.qam.nf.nf.qam> r6, String r7, int r8) {
        LinkedList r3 = new LinkedList(r6);
        int r9 = 5;
    L3:
        if (r9 <= 0) goto L22;
        LinkedList r4 = new LinkedList();
        Iterator r5 = r3.iterator();
    L6:
        if (r5.hasNext() == false) goto L21;
        com.bytedance.adsdk.qam.nf.nf.qam r10 = (com.bytedance.adsdk.qam.nf.nf.qam) r5.next();
        if (r4.isEmpty() == true) goto L20;
        if (lej.qam(((com.bytedance.adsdk.qam.nf.nf.qam) r4.peekLast()).qam()) == false) goto L20;
        if (((lej) ((com.bytedance.adsdk.qam.nf.nf.qam) r4.peekLast()).qam()).nf() != r9) goto L20;
        com.bytedance.adsdk.qam.nf.nf.qam r11 = (com.bytedance.adsdk.qam.nf.nf.qam) r4.pollLast();
        com.bytedance.adsdk.qam.nf.nf.qam r12 = (com.bytedance.adsdk.qam.nf.nf.qam) r4.pollLast();
        if (lej.qam(r12.qam()) == true) goto L19;
        if (lej.qam(r10.qam()) == true) goto L19;
        r4.addLast(qam(r12, r11, r10));
    L19:
        throw new IllegalArgumentException(r7.substring(0, r8));
    L20:
        r4.addLast(r10);
        goto L6
    L21:
        r9 = r9 - 1;
        r3 = r4;
        goto L3
    L22:
        return r3;
    }

    public static com.bytedance.adsdk.qam.nf.nf.qam qam(List<com.bytedance.adsdk.qam.nf.nf.qam> r3, String r4, int r5) {
        lej(r3, r4, r5);
        Deque<com.bytedance.adsdk.qam.nf.nf.qam> r6 = qam(nf(r3, r4, r5));
        if (r6.size() != 1) goto L7;
        return r6.getFirst();
    L7:
        throw new IllegalStateException();
    }

    private static Deque<com.bytedance.adsdk.qam.nf.nf.qam> qam(Deque<com.bytedance.adsdk.qam.nf.nf.qam> r5) {
        LinkedList r3 = new LinkedList();
        Iterator<com.bytedance.adsdk.qam.nf.nf.qam> r6 = r5.iterator();
    L4:
        if (r6.hasNext() == false) goto L15;
        com.bytedance.adsdk.qam.nf.nf.qam r4 = r6.next();
        if (r3.isEmpty() == true) goto L14;
        if (((com.bytedance.adsdk.qam.nf.nf.qam) r3.peekLast()).qam() != lej.nf) goto L14;
        r3.pollLast();
        com.bytedance.adsdk.qam.nf.nf.qam r7 = (com.bytedance.adsdk.qam.nf.nf.qam) r3.pollLast();
        if (((com.bytedance.adsdk.qam.nf.nf.qam) r3.pollLast()).qam() != lej.qam) goto L13;
        com.bytedance.adsdk.qam.nf.nf.qam r8 = (com.bytedance.adsdk.qam.nf.nf.qam) r3.pollLast();
        bb r9 = new bb();
        r9.qam(r8);
        r9.nf(r7);
        r9.lej(r4);
        r3.addLast(r9);
        goto L4
    L13:
        throw new IllegalStateException();
    L14:
        r3.addLast(r4);
        goto L4
    L15:
        return r3;
    }

    private static com.bytedance.adsdk.qam.nf.nf.qam qam(com.bytedance.adsdk.qam.nf.nf.qam r3, com.bytedance.adsdk.qam.nf.nf.qam r4, com.bytedance.adsdk.qam.nf.nf.qam r5) {
        switch(AnonymousClass1.qam[((lej) r4.qam()).ordinal()]) {
            case 1: goto L18;
            case 2: goto L17;
            case 3: goto L16;
            case 4: goto L15;
            case 5: goto L14;
            case 6: goto L13;
            case 7: goto L12;
            case 8: goto L11;
            case 9: goto L10;
            case 10: goto L9;
            case 11: goto L8;
            case 12: goto L7;
            case 13: goto L6;
            default: goto L5;
        };
    L6:
        xp r6 = new com.bytedance.adsdk.qam.nf.nf.qam.lej();
    L19:
        r6.qam(r3);
        r6.nf(r5);
        return r6;
    L7:
        r6 = new com.bytedance.adsdk.qam.nf.nf.qam.nf();
        goto L19
    L8:
        r6 = new qgq();
        goto L19
    L9:
        r6 = new jdl();
        goto L19
    L10:
        r6 = new xi();
        goto L19
    L11:
        r6 = new wc();
        goto L19
    L12:
        r6 = new cd();
        goto L19
    L13:
        r6 = new com.bytedance.adsdk.qam.nf.nf.qam.sh();
        goto L19
    L14:
        r6 = new oe();
        goto L19
    L15:
        r6 = new mug();
        goto L19
    L16:
        r6 = new com.bytedance.adsdk.qam.nf.nf.qam.qam();
        goto L19
    L17:
        r6 = new qz();
        goto L19
    L18:
        r6 = new dvi();
        goto L19
    L5:
        throw new UnsupportedOperationException(r4.qam().toString());
    }

    public static boolean qam(Object r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if ((r3 instanceof Boolean) == false) goto L11;
        if (((Boolean) r3).booleanValue() == true) goto L11;
        return false;
    L11:
        if ((r3 instanceof Number) == true) goto L13;
        return true;
    L13:
        if (((Number) r3).floatValue() >= 0.0f) goto L18;
        return false;
    L18:
        return true;
    }
}
