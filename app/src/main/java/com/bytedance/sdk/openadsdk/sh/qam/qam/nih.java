package com.bytedance.sdk.openadsdk.sh.qam.qam;

import java.util.HashSet;

/* JADX INFO: loaded from: classes3.dex */
public abstract class nih<D> extends com.bytedance.qam.qam<D> {
    private static final HashSet<String> qam = null;

    static {
        HashSet<String> r3 = new HashSet();
        qam = r3;
        r3.add("play_start");
        r3.add("feed_play");
        r3.add("feed_continue");
        r3.add("feed_pause");
        r3.add("feed_break");
        r3.add("feed_over");
    }

    public nih(String r3, com.bytedance.qam.qam.InterfaceC0052qam<D> r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.qam.qam
    public final int no() {
        if ((this instanceof mug) == false) goto L6;
        return 4;
    L6:
        if (nf() != 1) goto L8;
        return 4;
    L8:
        boolean r3 = this instanceof xi;
        if (r3 == false) goto L14;
        String r4 = ((xi) this).qgq();
        if (qam.contains(r4) == false) goto L14;
        return 3;
    L14:
        if (r3 == false) goto L17;
        return 2;
    L17:
        return 1;
    }

    public nih(String r3, D r4) {
        super(r3, r4);
    }
}
