package com.bytedance.sdk.component.wc.nf.lej;

import com.bytedance.sdk.component.wc.bb;
import com.bytedance.sdk.component.wc.dvi;
import com.bytedance.sdk.component.wc.rmk;
import com.facebook.GraphResponse;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class qam<T> {
    private bb nf;
    private lej qam;

    public qam(lej r3, bb r4) {
        this.qam = r3;
        this.nf = r4;
    }

    public void qam(dvi<T> r7) {
        bb r3 = this.nf;     // Catch: Throwable -> L5
        if (r3 == null) goto L7;
        r3.qam(GraphResponse.SUCCESS_KEY, this.qam);     // Catch: Throwable -> L5
    L7:
        String r4 = this.qam.bb();     // Catch: Throwable -> L5
        Map<String, List<lej>> r5 = this.qam.rmk().xi();     // Catch: Throwable -> L5
        List<lej> r6 = r5.get(r4);     // Catch: Throwable -> L5
        if (r6 != null) goto L12;
        rmk r8 = this.qam.wc();     // Catch: Throwable -> L5
        if (r8 == null) goto L23;
        r8.toString();     // Catch: Throwable -> L5
        this.qam.qgq();     // Catch: Throwable -> L5
        r8.qam(r7);     // Catch: Throwable -> L5
    L23:
        bb r9 = this.nf;     // Catch: Throwable -> L5
        if (r9 == null) goto L39;
        r9.nf(GraphResponse.SUCCESS_KEY, this.qam);     // Catch: Throwable -> L5
        return;
    L39:
        return;
    L12:
        monitor-enter(r6);     // Catch: Throwable -> L5
        r6.size();     // Catch: Throwable -> L19
        Iterator<lej> r10 = r6.iterator();     // Catch: Throwable -> L19
    L15:
        if (r10.hasNext() == false) goto L21;
        lej r11 = r10.next();     // Catch: Throwable -> L19
        rmk r12 = r11.wc();     // Catch: Throwable -> L19
        if (r12 == null) goto L15;
        r12.toString();     // Catch: Throwable -> L19
        r11.qgq();     // Catch: Throwable -> L19
        r12.qam(r7);     // Catch: Throwable -> L19
        goto L15
    L21:
        r6.clear();     // Catch: Throwable -> L19
        r5.remove(r4);     // Catch: Throwable -> L19
        monitor-exit(r6);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a88KpwavfMuUadZRgBOhK1A=", "VOAegAC/bNST", 57);
    }

    public void qam(int r6, String r7, Throwable r8) {
        bb r3 = this.nf;     // Catch: Throwable -> L5
        if (r3 == null) goto L7;
        r3.qam("failed", this.qam);     // Catch: Throwable -> L5
    L7:
        String r4 = this.qam.bb();     // Catch: Throwable -> L5
        Map<String, List<lej>> r5 = this.qam.rmk().xi();     // Catch: Throwable -> L5
        List<lej> r9 = r5.get(r4);     // Catch: Throwable -> L5
        if (r9 != null) goto L12;
        rmk r10 = this.qam.wc();     // Catch: Throwable -> L5
        if (r10 == null) goto L23;
        r10.qam(r6, r7, r8);     // Catch: Throwable -> L5
    L23:
        bb r11 = this.nf;     // Catch: Throwable -> L5
        if (r11 == null) goto L39;
        r11.nf("failed", this.qam);     // Catch: Throwable -> L5
        return;
    L39:
        return;
    L12:
        monitor-enter(r9);     // Catch: Throwable -> L5
        Iterator<lej> r12 = r9.iterator();     // Catch: Throwable -> L19
    L15:
        if (r12.hasNext() == false) goto L21;
        rmk r13 = r12.next().wc();     // Catch: Throwable -> L19
        if (r13 == null) goto L15;
        r13.toString();     // Catch: Throwable -> L19
        r13.qam(r6, r7, r8);     // Catch: Throwable -> L19
        goto L15
    L21:
        r9.clear();     // Catch: Throwable -> L19
        r5.remove(r4);     // Catch: Throwable -> L19
        monitor-exit(r9);     // Catch: Throwable -> L19
    L19:
        th = move-exception;
        throw th;     // Catch: Throwable -> L5
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4UcoS9eoD2UDbtlws5D2UmJA64pVw==", "a88KpwavfMuUadZRgBOhK1A=", "VOALlAqwbMM=", 94);
    }
}
