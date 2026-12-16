package com.bytedance.sdk.component.qam;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class qi {
    private volatile boolean jdl;
    private final xi lej;
    private final WebView nf;
    private final qam qam;
    private final List<oe> sh;

    qi(xi r3) {
        ArrayList r4 = new ArrayList();
        this.sh = r4;
        this.jdl = false;
        this.lej = r3;
        if (r3.qam == null) goto L8;
        qam r5 = r3.nf;
        if (r5 != null) goto L7;
        this.qam = new vpf();
    L9:
        this.qam.lej(r3);
        this.nf = r3.qam;
        r4.add(r3.xi);
        bb.qam(r3.no);
        return;
    L7:
        this.qam = r5;
        goto L9
    L8:
        this.qam = r3.nf;
        goto L9
    }

    private void nf() {
        if (this.jdl == false) goto L6;
        qgq.qam(new IllegalStateException("JsBridge2 is already released!!!"));
        return;
    }

    public static xi qam(WebView r3) {
        return new xi(r3);
    }

    public qi qam(String r3, sh<?, ?> r4) {
        return qam(r3, null, r4);
    }

    public qi qam(Set<String> r3, qz<?, ?> r4) {
        return qam(r3, null, r4);
    }

    public qi qam(String r3, String r4, sh<?, ?> r5) {
        nf();
        this.qam.no.qam(r3, r5);
        return this;
    }

    public qi qam(Set<String> r3, String r4, qz<?, ?> r5) {
        nf();
        this.qam.no.qam(r3, r5);
        return this;
    }

    public qi qam(String r3, lej.nf r4) {
        return qam(r3, null, r4);
    }

    public qi qam(String r3, String r4, lej.nf r5) {
        nf();
        this.qam.no.qam(r3, r5);
        return this;
    }

    public void qam() {
        if (this.jdl == true) goto L9;
        this.qam.nf();
        this.jdl = true;
        Iterator<oe> r3 = this.sh.iterator();
    L7:
        if (r3.hasNext() == false) goto L11;
        r3.next();
        goto L7
    L11:
        return;
    }
}
