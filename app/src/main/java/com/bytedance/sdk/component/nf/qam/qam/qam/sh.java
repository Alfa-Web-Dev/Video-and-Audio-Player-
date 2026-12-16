package com.bytedance.sdk.component.nf.qam.qam.qam;

import android.text.TextUtils;
import com.bytedance.sdk.component.nf.qam.dvi;
import com.bytedance.sdk.component.nf.qam.oe;

/* JADX INFO: loaded from: classes2.dex */
public class sh extends dvi {
    public qam nih;
    public wc xi;

    public sh(dvi.qam r3) {
        super(r3);
        wc r4 = new wc();
        this.xi = r4;
        this.nih = new qam(r4.nf());
    }

    @Override // com.bytedance.sdk.component.nf.qam.dvi
    public com.bytedance.sdk.component.nf.qam.sh nf() {
        return this.xi;
    }

    @Override // com.bytedance.sdk.component.nf.qam.dvi
    public com.bytedance.sdk.component.nf.qam.nf qam(oe r3) {
        r3.qam(this);
        if (r3.sh() != null) goto L5;
        return null;
    L5:
        if (r3.sh().qam() != null) goto L7;
        return null;
    L7:
        if (TextUtils.isEmpty(r3.sh().qam().toString()) == false) goto L10;
        return null;
    L10:
        if (qam.qam != null) goto L12;
    L19:
        nf r4 = new nf(r3, this.xi);
        this.xi.lej().add(r4);
        return r4;
    L12:
        if (qam.qam.nf() == false) goto L19;
        if (this.nih.jdl() == false) goto L19;
        if ("setting".equals(r3.qgq()) == true) goto L19;
        nf r5 = new nf(r3, this.nih);
        this.nih.lej().add(r5);
        return r5;
    }
}
