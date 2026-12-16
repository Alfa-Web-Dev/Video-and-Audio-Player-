package com.bytedance.sdk.openadsdk.core.no.qam;

import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.component.adexpress.nf.dvi;
import com.bytedance.sdk.openadsdk.core.model.rmk;
import com.bytedance.sdk.openadsdk.core.nf.lej;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class qam extends lej implements com.bytedance.sdk.component.adexpress.dynamic.wc.qam {
    private dvi nf;
    protected WeakReference<View> qam;

    public qam() {
    }

    @Override // com.bytedance.sdk.openadsdk.core.nf.lej
    protected void qam(View r3, boolean r4) {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.wc.qam
    public void qam(dvi r3) {
        this.nf = r3;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.wc.qam
    public void qam(View r3) {
        this.qam = new WeakReference(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.core.nf.lej
    public void qam(View r9, float r10, float r11, float r12, float r13, SparseArray<lej.qam> r14, boolean r15) {
        qam(r9, ((Integer) r9.getTag()).intValue(), r10, r11, r12, r13, r14);
    }

    private void qam(View r7, int r8, float r9, float r10, float r11, float r12, SparseArray<lej.qam> r13) {
        if (this.nf == null) goto L15;
        String r3 = "";
        int r4 = com.bytedance.sdk.component.adexpress.dynamic.qam.jgs;     // Catch: Exception -> L9
        if (r7.getTag(r4) == null) goto L11;
        r3 = String.valueOf(r7.getTag(r4));     // Catch: Exception -> L9
    L11:
        rmk r14 = new rmk.qam().sh(r9).lej(r10).nf(r11).qam(r12).nf(this.sks).qam(this.gow).qam(r13).qam(this.ssv).qam(r3).qam();
        this.nf.qam(r7, r8, r14);
        return;
    L9:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0V6jSbArFgxM5axVKYHqMnVw==", "f/cjlA61auSMQ9RWoBizPF7gKIc=", "c+8jkQ+5Td6OS9pUjzKsIVjlCIMGsn0=", 74);
        goto L11
    }
}
