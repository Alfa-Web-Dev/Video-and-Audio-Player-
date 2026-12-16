package com.bytedance.sdk.openadsdk.utils;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public class sn {
    private long nf;
    public long qam;

    private sn(boolean r3) {
        if (r3 == false) goto L6;
        jdl();
        return;
    }

    public static sn lej() {
        return new sn(false);
    }

    public static sn nf() {
        return new sn(true);
    }

    public void jdl() {
        this.qam = System.currentTimeMillis();
        this.nf = SystemClock.elapsedRealtime();
    }

    public long qam() {
        return this.nf;
    }

    public long sh() {
        return SystemClock.elapsedRealtime() - this.nf;
    }

    public String toString() {
        return String.valueOf(this.qam);
    }

    public boolean wc() {
        if (this.nf <= 0) goto L6;
        return true;
    L6:
        return false;
    }

    public long qam(sn r5) {
        return Math.abs(r5.nf - this.nf);
    }
}
