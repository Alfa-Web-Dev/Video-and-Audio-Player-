package com.bytedance.adsdk.nf;

import android.util.Pair;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class qz {
    private final Map<String, com.bytedance.adsdk.nf.wc.sh> lej;
    private final Set<Object> nf;
    private boolean qam;
    private final Comparator<Pair<String, Float>> sh;

    public qz() {
        this.qam = false;
        this.nf = new qam();
        this.lej = new HashMap();
        this.sh = new AnonymousClass1(this);
    }

    void qam(boolean r3) {
        this.qam = r3;
    }

    public void qam(String r3, float r4) {
        if (this.qam == false) goto L16;
        com.bytedance.adsdk.nf.wc.sh r5 = this.lej.get(r3);
        if (r5 != null) goto L8;
        r5 = new com.bytedance.adsdk.nf.wc.sh();
        this.lej.put(r3, r5);
    L8:
        r5.qam(r4);
        if (r3.equals("__container") == false) goto L14;
        Iterator<Object> r6 = this.nf.iterator();
    L12:
        if (r6.hasNext() == false) goto L17;
        r6.next();
        goto L12
    L17:
        return;
    L14:
        return;
    }
}
