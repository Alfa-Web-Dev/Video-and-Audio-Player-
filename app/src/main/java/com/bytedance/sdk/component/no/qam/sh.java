package com.bytedance.sdk.component.no.qam;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public static final sh qam = null;

    static {
        qam = new sh();
    }

    public sh() {
    }

    private void nf(qam r3, Context r4) {
        lej.qam(r4, "context == null");
        lej.qam(r3, "AdLogConfig == null");
        lej.qam(r3.sh(), "AdLogDepend ==null");
    }

    public void qam(qam r3, Context r4) {
        nf(r3, r4);
        no.wc().qam(r4);
        no.wc().qam(r3.nih());
        no.wc().nf(r3.no());
        no.wc().lej(r3.qgq());
        no.wc().qam(r3.nf());
        no.wc().sh(r3.xi());
        no.wc().jdl(r3.wc());
        no r5 = no.wc();
        if (r3.qam() != null) goto L5;
        com.bytedance.sdk.component.no.qam.qam.jdl r6 = com.bytedance.sdk.component.no.qam.qam.qam.jdl.qam;
    L6:
        r5.qam(r6);
        no.wc().qam(r3.sh());
        no.wc().qam(r3.lej());
        no.wc().qam(r3.jdl());
        com.bytedance.sdk.component.no.qam.nf.nf.lej.qam(r3.oe());
        com.bytedance.sdk.component.no.qam.nf.nf.lej.nf(r3.dvi());
        qam(r3);
        return;
    L5:
        r6 = r3.qam();
        goto L6
    }

    public void nf() {
        jdl r3 = no.wc().qi();
        if (r3 != null) goto L5;
        return;
    L5:
        if (no.wc().jdl() != null) goto L7;
        return;
    L7:
        if (r3.sh() == null) goto L13;
        no.wc().nih();
        return;
    }

    private void nf(com.bytedance.sdk.component.no.qam.sh.qam r3) {
        jdl r4 = no.wc().qi();
        if (r3 == null) goto L12;
        if (r4 != null) goto L6;
        return;
    L6:
        if (no.wc().jdl() != null) goto L8;
        return;
    L8:
        if (r4.sh() == null) goto L15;
        no.wc().qam(r3);
        return;
    L15:
        return;
    }

    private void qam(qam r3) {
        if (Looper.myLooper() != Looper.getMainLooper()) goto L5;
    L8:
        jdl r4 = r3.sh();
        if (r4 != null) goto L11;
        return;
    L11:
        if (com.bytedance.sdk.component.no.qam.lej.qam.nf() == false) goto L17;
        Executor r5 = r4.jdl();
        if (r5 == null) goto L18;
        r5.execute(new AnonymousClass1(this));
        return;
    L18:
        return;
    L17:
        return;
    L5:
        if (com.bytedance.sdk.component.no.qam.lej.qam.nf() == false) goto L8;
        com.bytedance.sdk.component.no.qam.lej.qam.qam();
    }

    public void qam(boolean r3) {
        no.wc().qam(r3);
    }

    public void qam() {
        jdl r3 = no.wc().qi();
        if (r3 != null) goto L5;
        return;
    L5:
        if (no.wc().jdl() != null) goto L7;
        return;
    L7:
        if (r3.sh() == null) goto L13;
        no.wc().qgq();
        return;
    }

    public void qam(com.bytedance.sdk.component.no.qam.sh.qam r3) {
        nf(r3);
    }

    public void qam(String r9, List<String> r10, boolean r11, Map<String, String> r12, int r13, String r14) {
        jdl r3 = no.wc().qi();
        if (r3 != null) goto L5;
        return;
    L5:
        if (no.wc().jdl() != null) goto L7;
        return;
    L7:
        if (r3.sh() != null) goto L10;
        return;
    L10:
        if (r3.qgq() == true) goto L13;
        return;
    L13:
        if (r3.wc() != 1) goto L19;
        if (r10 != null) goto L16;
        return;
    L16:
        if (r10.isEmpty() == true) goto L35;
    L26:
        no.wc().qam(r9, r10, r11, r12, r13, r14);
        return;
    L35:
        return;
    L19:
        if (r3.wc() != 0) goto L26;
        if (TextUtils.isEmpty(r9) == true) goto L31;
        if (r10 != null) goto L24;
        return;
    L24:
        if (r10.isEmpty() == false) goto L26;
        return;
    }

    public void qam(String r3, boolean r4) {
        jdl r5 = no.wc().qi();
        if (r5 != null) goto L5;
        return;
    L5:
        if (no.wc().jdl() != null) goto L7;
        return;
    L7:
        if (r5.sh() != null) goto L10;
        return;
    L10:
        if (r5.qgq() == true) goto L13;
        return;
    L13:
        if (r5.wc() == 0) goto L15;
    L17:
        no.wc().qam(r3, r4);
        return;
    L15:
        if (TextUtils.isEmpty(r3) == false) goto L17;
    }
}
