package com.bytedance.sdk.component.adexpress.dynamic.animation.qam;

import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ouv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class nf implements ouv {
    List<sh> qam;

    public nf(View r3, List<com.bytedance.sdk.component.adexpress.dynamic.sh.qam> r4) {
        this.qam = new ArrayList();
        Iterator<com.bytedance.sdk.component.adexpress.dynamic.sh.qam> r5 = r4.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        com.bytedance.sdk.component.adexpress.dynamic.sh.qam r6 = r5.next();
        sh r7 = lej.qam().qam(r3, r6);
        if (r7 == null) goto L4;
        this.qam.add(r7);
        goto L4
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ouv
    public void nf() {
        Iterator<sh> r3 = this.qam.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        r3.next().nf();     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mBRN5QjQWpJ1X9", "euAkmAKoYMiOedJJnw==", "SeshkAKvbOaOQ9pcmBivJg==", 61);
        goto L4
    }

    public void qam() {
        Iterator<sh> r3 = this.qam.iterator();
    L4:
        if (r3.hasNext() == false) goto L10;
        r3.next().lej();     // Catch: Exception -> L8
    L8:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE40VpTBL/CiGEPJt3o5L2lSPX6EmUuMsgQqzZ4mBRN5QjQWpJ1X9", "euAkmAKoYMiOedJJnw==", "S+IsjCKyYMqBXt5Sgg==", 28);
        goto L4
    }
}
