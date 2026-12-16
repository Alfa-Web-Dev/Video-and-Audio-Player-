package com.bytedance.sdk.component.no.qam.jdl;

import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
public abstract class jdl implements Comparable<jdl>, Runnable {
    private String lej;
    private String nf;
    private int qam;

    public jdl(String r4) {
        this.qam = 5;
        this.nf = UUID.randomUUID().toString() + "-" + String.valueOf(System.nanoTime());
        this.lej = r4;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(jdl r3) {
        return qam(r3);
    }

    public void qam(int r3) {
        this.qam = r3;
    }

    public int qam() {
        return this.qam;
    }

    public int qam(jdl r3) {
        if (qam() >= r3.qam()) goto L7;
        return 1;
    L7:
        if (qam() < r3.qam()) goto L10;
        return -1;
    L10:
        return 0;
    }
}
