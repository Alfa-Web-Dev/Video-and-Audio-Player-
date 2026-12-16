package com.bytedance.sdk.openadsdk.component.wc;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.gow.lej;

/* JADX INFO: loaded from: classes3.dex */
public class nf implements Handler.Callback {
    private long dvi;
    private int jdl;
    private qam lej;
    private final com.bytedance.sdk.openadsdk.component.qgq.qam nf;
    private long nih;
    private boolean no;
    private boolean oe;
    private Handler qam;
    private final int qgq;
    private int sh;
    private int wc;
    private int xi;

    public nf(com.bytedance.sdk.openadsdk.component.qgq.qam r3) {
        this.qam = new Handler(Looper.myLooper(), this);
        this.sh = 0;
        this.jdl = 5;
        this.wc = 0;
        this.qgq = 1000;
        this.xi = 1000;
        this.nf = r3;
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(@NonNull Message r5) {
        if (r5.what == 100) goto L5;
    L9:
        return true;
    L5:
        if (this.qam == null) goto L9;
        int r6 = r5.arg1;
        qam(r6);
        if (r6 <= 0) goto L9;
        Message r3 = Message.obtain();
        r3.what = 100;
        r3.arg1 = r6 - 1;
        this.qam.sendMessageDelayed(r3, this.xi);
        goto L9
    }

    public void jdl() {
        this.qam.removeCallbacksAndMessages(null);
        this.qam = null;
    }

    public void lej() {
        if (this.qam == null) goto L6;
        Message r3 = Message.obtain();
        r3.what = 100;
        r3.arg1 = this.sh;
        this.qam.sendMessage(r3);
        return;
    }

    public void nf(int r3) {
        this.wc = Math.min(r3, this.jdl);
    }

    public void qam(int r7) {
        this.sh = r7;
        int r3 = this.jdl - r7;
        this.nf.nf(((long) r3) * 1000);
        boolean r4 = true;
        if (r7 > 0) goto L10;
        qam r8 = this.lej;
        if (r8 != null) goto L7;
    L9:
        r7 = 0;
        goto L10
    L7:
        if (this.no == true) goto L9;
        r8.lej();
        this.no = true;
    L10:
        qam r5 = this.lej;
        if (r5 == null) goto L20;
        int r6 = Math.max(this.wc - r3, 0);
        if (r7 != 0) goto L15;
    L18:
        r5.qam(r6, r4);
        return;
    L15:
        if (r3 >= this.wc) goto L18;
        r4 = false;
        goto L18
    }

    public void sh() {
        Handler r3 = this.qam;
        if (r3 == null) goto L6;
        r3.removeMessages(100);
        return;
    }

    public void nf() {
        Handler r3 = this.qam;
        if (r3 == null) goto L6;
        r3.sendMessage(r3.obtainMessage(100, this.jdl, 0));
        return;
    }

    public void qam(float r3) {
        int r4 = (int) r3;
        this.jdl = r4;
        if (r4 > 0) goto L6;
        this.jdl = 5;
        return;
    }

    public void qam(qam r3) {
        this.lej = r3;
    }

    public int qam() {
        return this.wc;
    }

    public void qam(int r5, float r6, boolean r7) {
        if (r5 == 1) goto L8;
        if (r5 == 2) goto L8;
        return;
    L8:
        if (this.oe != r7) goto L10;
        return;
    L10:
        this.oe = r7;
        if (r5 != 1) goto L15;
        com.bytedance.sdk.openadsdk.component.qgq.qam r8 = this.nf;
        if (r8 == null) goto L15;
        r8.qam(r7);
    L15:
        if (r7 == true) goto L26;
        long r9 = this.nih + (System.currentTimeMillis() - this.dvi);
        this.nih = r9;
        com.bytedance.sdk.openadsdk.component.qgq.qam r10 = this.nf;
        if (r10 == null) goto L24;
        r10.qam(r9);
    L24:
        this.xi = 1000;
        return;
    L26:
        this.xi = (int) (1000.0f / r6);     // Catch: Throwable -> L19
        this.dvi = System.currentTimeMillis();     // Catch: Throwable -> L19
        return;
    L19:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48erThU4CibF/J9yJA=", "b9oMhROTecKOa9NpgwGMKULhOIEruWXXhVg=", "VOAMlgC5ZcKSS8NY", 153);
        goto L24
    }
}
