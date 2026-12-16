package com.bytedance.sdk.openadsdk.core;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class il {
    private static volatile il qam;
    private Map<String, Map<String, String>> nf;

    private il() {
        this.nf = new ConcurrentHashMap();
    }

    public static il qam() {
        if (qam != null) goto L16;
        monitor-enter(il.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = new il();     // Catch: Throwable -> L9
    L11:
        monitor-exit(il.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public boolean lej(String r3, String r4) {
        Map<String, Map<String, String>> r5 = this.nf;
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.containsKey(r3) == false) goto L11;
        Map<String, String> r6 = this.nf.get(r3);
        if (r6 == null) goto L11;
        r6.remove(r4);
        return true;
    L11:
        return false;
    }

    public boolean nf(String r3, String r4) {
        Map<String, Map<String, String>> r5 = this.nf;
        if (r5 != null) goto L6;
        return false;
    L6:
        if (r5.containsKey(r3) == true) goto L8;
        return false;
    L8:
        Map<String, String> r6 = this.nf.get(r3);
        if (r6 != null) goto L11;
        return false;
    L11:
        return r6.containsKey(r4);
    }

    public void qam(String r3, String r4, String r5) {
        Map<String, Map<String, String>> r6 = this.nf;
        if (r6 != null) goto L5;
        return;
    L5:
        Map<String, String> r7 = r6.get(r3);
        if (r7 == null) goto L9;
        r7.put(r4, r5);
        return;
    L9:
        ConcurrentHashMap r8 = new ConcurrentHashMap();
        r8.put(r4, r5);
        this.nf.put(r3, r8);
    }

    public String qam(String r3, String r4) {
        Map<String, Map<String, String>> r5 = this.nf;
        if (r5 != null) goto L6;
        return null;
    L6:
        if (r5.containsKey(r3) == false) goto L11;
        Map<String, String> r6 = this.nf.get(r3);
        if (r6 == null) goto L11;
        return r6.get(r4);
    L11:
        return null;
    }

    public void qam(String r3) {
        Map<String, Map<String, String>> r4 = this.nf;
        if (r4 != null) goto L6;
        return;
    L6:
        if (r4.containsKey(r3) == false) goto L12;
        Map<String, String> r5 = this.nf.get(r3);
        if (r5 == null) goto L10;
        r5.clear();
    L10:
        this.nf.remove(r3);
        return;
    }
}
