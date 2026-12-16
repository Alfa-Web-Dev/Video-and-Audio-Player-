package com.bytedance.adsdk.nf.qam.qam;

import android.annotation.TargetApi;
import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes2.dex */
@TargetApi(19)
public class oe implements mug, nih {
    private final List<mug> jdl;
    private final Path lej;
    private final Path nf;
    private final Path qam;
    private final String sh;
    private final com.bytedance.adsdk.nf.lej.nf.xi wc;

    /* JADX INFO: renamed from: com.bytedance.adsdk.nf.qam.qam.oe$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] qam = null;

        static {
            int[] r3 = new int[com.bytedance.adsdk.nf.lej.nf.xi.qam.values().length];
            qam = r3;
            r3[com.bytedance.adsdk.nf.lej.nf.xi.qam.qam.ordinal()] = 1;     // Catch: NoSuchFieldError -> L9
        L14:
            qam[com.bytedance.adsdk.nf.lej.nf.xi.qam.nf.ordinal()] = 2;     // Catch: NoSuchFieldError -> L10
        L18:
            qam[com.bytedance.adsdk.nf.lej.nf.xi.qam.lej.ordinal()] = 3;     // Catch: NoSuchFieldError -> L11
        L22:
            qam[com.bytedance.adsdk.nf.lej.nf.xi.qam.sh.ordinal()] = 4;     // Catch: NoSuchFieldError -> L12
        L16:
            qam[com.bytedance.adsdk.nf.lej.nf.xi.qam.jdl.ordinal()] = 5;     // Catch: NoSuchFieldError -> L13
            return;
        }
    }

    public oe(com.bytedance.adsdk.nf.lej.nf.xi r3) {
        this.qam = new Path();
        this.nf = new Path();
        this.lej = new Path();
        this.jdl = new ArrayList();
        this.sh = r3.qam();
        this.wc = r3;
    }

    @Override // com.bytedance.adsdk.nf.qam.qam.nih
    public void qam(ListIterator<lej> r3) {
    L3:
        if (r3.hasPrevious() == false) goto L7;
        if (r3.previous() != this) goto L3;
    L7:
        if (r3.hasPrevious() == false) goto L11;
        lej r4 = r3.previous();
        if ((r4 instanceof mug) == false) goto L7;
        this.jdl.add((mug) r4);
        r3.remove();
        goto L7
    }

    @Override // com.bytedance.adsdk.nf.qam.qam.mug
    public Path sh() {
        this.lej.reset();
        if (this.wc.lej() == true) goto L5;
        int r3 = AnonymousClass1.qam[this.wc.nf().ordinal()];
        if (r3 != 1) goto L9;
        qam();
    L23:
        return this.lej;
    L9:
        if (r3 != 2) goto L11;
        qam(Path.Op.UNION);
        goto L23
    L11:
        if (r3 != 3) goto L13;
        qam(Path.Op.REVERSE_DIFFERENCE);
        goto L23
    L13:
        if (r3 != 4) goto L15;
        qam(Path.Op.INTERSECT);
        goto L23
    L15:
        if (r3 != 5) goto L23;
        qam(Path.Op.XOR);
        goto L23
    L5:
        return this.lej;
    }

    @Override // com.bytedance.adsdk.nf.qam.qam.lej
    public void qam(List<lej> r3, List<lej> r4) {
        int r5 = 0;
    L4:
        if (r5 >= this.jdl.size()) goto L6;
        this.jdl.get(r5).qam(r3, r4);
        r5 = r5 + 1;
        goto L4
    }

    private void qam() {
        int r3 = 0;
    L4:
        if (r3 >= this.jdl.size()) goto L6;
        this.lej.addPath(this.jdl.get(r3).sh());
        r3 = r3 + 1;
        goto L4
    }

    @TargetApi(19)
    private void qam(Path.Op r7) {
        this.nf.reset();
        this.qam.reset();
        int r3 = this.jdl.size() - 1;
    L3:
        if (r3 <= 0) goto L11;
        mug r4 = this.jdl.get(r3);
        if ((r4 instanceof sh) == false) goto L9;
        sh r5 = (sh) r4;
        List<mug> r6 = r5.nf();
        int r8 = r6.size() - 1;
    L7:
        if (r8 < 0) goto L10;
        Path r9 = r6.get(r8).sh();
        r9.transform(r5.lej());
        this.nf.addPath(r9);
        r8 = r8 - 1;
    L10:
        r3 = r3 - 1;
        goto L3
    L9:
        this.nf.addPath(r4.sh());
        goto L10
    L11:
        int r10 = 0;
        mug r11 = this.jdl.get(0);
        if ((r11 instanceof sh) == false) goto L17;
        sh r12 = (sh) r11;
        List<mug> r13 = r12.nf();
    L15:
        if (r10 >= r13.size()) goto L18;
        Path r14 = r13.get(r10).sh();
        r14.transform(r12.lej());
        this.qam.addPath(r14);
        r10 = r10 + 1;
    L18:
        this.lej.op(this.qam, this.nf, r7);
        return;
    L17:
        this.qam.set(r11.sh());
        goto L18
    }
}
