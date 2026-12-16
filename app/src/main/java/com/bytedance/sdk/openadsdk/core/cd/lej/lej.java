package com.bytedance.sdk.openadsdk.core.cd.lej;

import com.bytedance.sdk.component.utils.no;
import java.io.File;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class lej extends com.bytedance.sdk.openadsdk.nf.lej {
    public lej(int r3, int r4) {
        super(r3, r4);
    }

    @Override // com.bytedance.sdk.openadsdk.nf.lej, com.bytedance.sdk.openadsdk.nf.nf
    protected void qam(List<File> r5) {
        int r3 = r5.size();
        if (qam(0, r3) == true) goto L9;
        Iterator<File> r6 = r5.iterator();
    L6:
        if (r6.hasNext() == false) goto L13;
        File r4 = r6.next();
        no.lej(r4);
        r3 = r3 - 1;
        if (qam(r4, 0, r3) == false) goto L6;
        return;
    L13:
        return;
    }

    public lej(int r3, int r4, boolean r5) {
        super(r3, r4);
        this.qam = r5;
    }
}
