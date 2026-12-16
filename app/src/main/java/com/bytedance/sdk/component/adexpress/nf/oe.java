package com.bytedance.sdk.component.adexpress.nf;

import androidx.annotation.NonNull;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class oe implements nih.qam {
    private xi lej;

    @NonNull
    private List<nih> nf;
    qi qam;
    private AtomicBoolean sh;

    public oe(List<nih> r3, xi r4) {
        this.sh = new AtomicBoolean(false);
        this.nf = r3;
        this.lej = r4;
    }

    @Override // com.bytedance.sdk.component.adexpress.nf.nih.qam
    public boolean lej() {
        return this.sh.get();
    }

    @Override // com.bytedance.sdk.component.adexpress.nf.nih.qam
    public boolean nf(nih r3) {
        int r4 = this.nf.indexOf(r3);
        if (r4 >= (this.nf.size() - 1)) goto L6;
        if (r4 < 0) goto L8;
        return true;
    L8:
        return false;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.component.adexpress.nf.nih.qam
    public void qam() {
        this.lej.sh();
        Iterator<nih> r3 = this.nf.iterator();
    L4:
        if (r3.hasNext() == false) goto L7;
        if (r3.next().qam(this) == false) goto L4;
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.nf.nih.qam
    public qi nf() {
        return this.qam;
    }

    @Override // com.bytedance.sdk.component.adexpress.nf.nih.qam
    public void qam(nih r3) {
        int r4 = this.nf.indexOf(r3);
        if (r4 < 0) goto L9;
    L5:
        r4 = r4 + 1;
        if (r4 >= this.nf.size()) goto L13;
        if (this.nf.get(r4).qam(this) == false) goto L5;
        return;
    L13:
        return;
    }

    @Override // com.bytedance.sdk.component.adexpress.nf.nih.qam
    public void qam(qi r3) {
        this.qam = r3;
    }

    @Override // com.bytedance.sdk.component.adexpress.nf.nih.qam
    public void qam(boolean r3) {
        this.sh.getAndSet(r3);
    }
}
