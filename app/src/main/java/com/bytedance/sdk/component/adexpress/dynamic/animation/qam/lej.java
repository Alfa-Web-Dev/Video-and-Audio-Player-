package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private static volatile lej qam;

    private lej() {
    }

    public static lej qam() {
        if (qam != null) goto L16;
        monitor-enter(lej.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new lej();     // Catch: Throwable -> L9
    L11:
        monitor-exit(lej.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public sh qam(View r4, com.bytedance.sdk.component.adexpress.dynamic.sh.qam r5) {
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r4.getParent() == null) goto L9;
        ((ViewGroup) r4.getParent()).setClipChildren(false);
    L9:
        if (r4.getParent().getParent() == null) goto L12;
        ((ViewGroup) r4.getParent().getParent()).setClipChildren(false);
    L12:
        if ("scale".equals(r5.xi()) == false) goto L16;
        return new dvi(r4, r5);
    L16:
        if ("translate".equals(r5.xi()) == false) goto L20;
        return new qi(r4, r5);
    L20:
        if ("ripple".equals(r5.xi()) == false) goto L24;
        return new qgq(r4, r5);
    L24:
        if ("marquee".equals(r5.xi()) == false) goto L28;
        return new no(r4, r5);
    L28:
        if ("waggle".equals(r5.xi()) == false) goto L32;
        return new rmk(r4, r5);
    L32:
        if ("shine".equals(r5.xi()) == false) goto L36;
        return new oe(r4, r5);
    L36:
        if ("swing".equals(r5.xi()) == false) goto L40;
        return new cd(r4, r5);
    L40:
        if ("fade".equals(r5.xi()) == false) goto L44;
        return new qam(r4, r5);
    L44:
        if ("rubIn".equals(r5.xi()) == false) goto L48;
        return new nih(r4, r5);
    L48:
        if ("rotate".equals(r5.xi()) == false) goto L52;
        return new xi(r4, r5);
    L52:
        if ("cutIn".equals(r5.xi()) == false) goto L56;
        return new wc(r4, r5);
    L56:
        if ("stretch".equals(r5.xi()) == false) goto L60;
        return new mug(r4, r5);
    L60:
        if ("bounce".equals(r5.xi()) == true) goto L62;
        return null;
    L62:
        return new jdl(r4, r5);
    }
}
