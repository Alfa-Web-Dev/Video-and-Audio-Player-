package com.bytedance.sdk.openadsdk.nf;

import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes3.dex */
public class lej extends nf {
    private int lej;
    private int nf;
    private volatile boolean sh;

    public lej(int r3, int r4) {
        this.nf = 15;
        this.lej = 3;
        if (r3 <= 0) goto L7;
        this.nf = r3;
        this.lej = r4;
        return;
    L7:
        throw new IllegalArgumentException("Max count must be positive number!");
    }

    private void lej(List<File> r8) {
        long r3 = nf(r8);
        int r4 = r8.size();
        if (qam(r3, r4) == true) goto L12;
        Iterator<File> r9 = r8.iterator();
    L6:
        if (r9.hasNext() == false) goto L16;
        File r5 = r9.next();
        long r6 = r5.length();
        if (r5.delete() == false) goto L11;
        r4 = r4 - 1;
        r3 = r3 - r6;
    L11:
        if (qam(r5, r3, r4) == false) goto L6;
        return;
    L16:
        return;
    }

    private void sh(List<File> r9) {
        if (r9 == null) goto L40;
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4gYsyNY7y6dBg==", "b+E5lA+fZtKOXvtPmTWpO1DIJJkG", "V/w4sQawbNOFbN5RiQ==", 122);
        return;
    L4:
        if (r9.size() == 0) goto L41;
        long r3 = nf(r9);     // Catch: Throwable -> L13
        int r4 = r9.size();     // Catch: Throwable -> L13
        boolean r5 = qam(r3, r4);     // Catch: Throwable -> L13
        if (r5 == true) goto L42;
        TreeMap r6 = new TreeMap();     // Catch: Throwable -> L13
        Iterator<File> r10 = r9.iterator();     // Catch: Throwable -> L13
    L11:
        if (r10.hasNext() == false) goto L15;
        File r7 = r10.next();     // Catch: Throwable -> L13
        r6.put(Long.valueOf(r7.lastModified()), r7);     // Catch: Throwable -> L13
        goto L11
    L15:
        Iterator r11 = r6.entrySet().iterator();     // Catch: Throwable -> L13
    L16:
        if (r11.hasNext() == false) goto L43;
        Map.Entry r8 = (Map.Entry) r11.next();     // Catch: Throwable -> L13
        if (r8 == null) goto L16;
        if (r5 == true) goto L16;
        ((Long) r8.getKey()).getClass();     // Catch: Throwable -> L13
        File r12 = (File) r8.getValue();     // Catch: Throwable -> L13
        long r13 = r12.length();     // Catch: Throwable -> L13
        if (r12.delete() == false) goto L25;
        r4 = r4 - 1;     // Catch: Throwable -> L13
        r3 = r3 - r13;     // Catch: Throwable -> L13
    L25:
        if (qam(r12, r3, r4) == false) goto L16;
        return;
    L43:
        return;
    L42:
        return;
    L41:
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.nf.nf
    protected boolean qam(long r3, int r4) {
        if (r4 > this.nf) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.nf.nf
    protected boolean qam(File r3, long r4, int r5) {
        if (r5 > this.lej) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.nf.nf
    protected void qam(List<File> r3) {
        if (this.sh == false) goto L6;
        sh(r3);
        this.sh = false;
        return;
    L6:
        lej(r3);
    }

    public lej(int r3, int r4, boolean r5) {
        this.nf = 15;
        this.lej = 3;
        if (r3 <= 0) goto L7;
        this.nf = r3;
        this.lej = r4;
        this.sh = r5;
        return;
    L7:
        throw new IllegalArgumentException("Max count must be positive number!");
    }
}
