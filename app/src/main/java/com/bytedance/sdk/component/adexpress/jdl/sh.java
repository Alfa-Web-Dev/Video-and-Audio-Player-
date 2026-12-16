package com.bytedance.sdk.component.adexpress.jdl;

import android.webkit.JavascriptInterface;
import com.bytedance.sdk.component.qam.vpf;
import com.bytedance.sdk.component.utils.hvj;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    private vpf nf;
    private WeakReference<vpf> qam;

    public sh(vpf r3) {
        qam(r3);
    }

    @JavascriptInterface
    public void invokeMethod(String r3) {
        vpf r4 = this.nf;
        if (r4 == null) goto L6;
        r4.invokeMethod(r3);
        return;
    L6:
        WeakReference<vpf> r5 = this.qam;
        if (r5 == null) goto L12;
        vpf r6 = r5.get();
        if (r6 == null) goto L13;
        r6.invokeMethod(r3);
        return;
    L13:
        return;
    }

    public void qam(vpf r3) {
        if (hvj.qam() == false) goto L6;
        this.nf = r3;
        this.qam = null;
        return;
    L6:
        this.qam = new WeakReference(r3);
        this.nf = null;
    }
}
