package com.bytedance.sdk.component.qgq.lej;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes2.dex */
public class lej {
    private static final lej qam = null;
    private final ConcurrentHashMap<String, Long> jdl;
    private volatile List<String> lej;
    private final Object nf;
    private volatile int no;
    private volatile long qgq;
    private final ConcurrentHashMap<String, Integer> sh;
    private volatile boolean wc;

    static {
        qam = new lej();
    }

    private lej() {
        this.nf = new Object();
        this.lej = new ArrayList();
        this.sh = new ConcurrentHashMap();
        this.jdl = new ConcurrentHashMap();
        this.wc = false;
        this.no = 10;
        this.qgq = 1800000;
    }

    private List<String> nf(String r3, List<String> r4) {
        ArrayList r5 = new ArrayList();
        r5.add(r3);
        if (r4 == null) goto L5;
        r5.addAll(r4);
    L5:
        return r5;
    }

    public static lej qam() {
        return qam;
    }

    public void qam(jdl r5) {
        if (this.wc == r5.qam) goto L5;
    L9:
        this.wc = r5.qam;
        this.no = r5.nf;
        this.qgq = r5.lej;
        String.format("Config updated: enable=%b, K=%d, Cooldown=%dms", new Object[]{Boolean.valueOf(this.wc), Integer.valueOf(this.no), Long.valueOf(this.qgq)});
        return;
    L5:
        if (this.no != r5.nf) goto L9;
        if (this.qgq != r5.lej) goto L9;
    }

    private boolean nf(List<String> r3, String r4) {
        if (r3.contains(r4) == true) goto L7;
        r3.add(r4);
        return true;
    L7:
        if (r3.get(r3.size() - 1).equals(r4) == false) goto L10;
        return false;
    L10:
        r3.remove(r4);
        r3.add(r4);
        return true;
    }

    private String qam(String r6) {
        if (r6 != null) goto L19;
        return null;
    L19:
        Uri r7 = Uri.parse(r6);     // Catch: Exception -> L12
        String r3 = r7.getHost();     // Catch: Exception -> L12
        String r8 = r7.getPath();     // Catch: Exception -> L12
        if (r3 == null) goto L16;
        if (r8 == null) goto L16;
        if (r8.isEmpty() == false) goto L14;
        r8 = "/";
    L14:
        return r3 + r8;
    L16:
        return null;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE4IUtGZO+iSZEA==", "f+EglAqyRdWVZ9ZTjRalOg==", "XOs5pQKoYeyFUw==", 74);
        return null;
    }

    private String qam(String r3, String r4, List<String> r5) {
        if (r3.equals(qam(r4)) == false) goto L5;
        return r4;
    L5:
        Iterator<String> r6 = r5.iterator();
    L7:
        if (r6.hasNext() == false) goto L11;
        String r7 = r6.next();
        if (r3.equals(qam(r7)) == false) goto L7;
        return r7;
    L11:
        return null;
    }

    public List<String> qam(String r8, List<String> r9) {
        if (r9 != null) goto L4;
    L50:
        ArrayList r10 = new ArrayList();
        r10.add(r8);
        return r10;
    L4:
        if (r9.isEmpty() == true) goto L50;
        if (this.wc == false) goto L9;
        String r3 = qam(r8);
        if (r3 == null) goto L13;
        ArrayList r4 = new ArrayList();
        ArrayList r5 = new ArrayList();
        List<String> r6 = this.lej;
        Iterator<String> r7 = r6.iterator();
    L16:
        if (r7.hasNext() == false) goto L22;
        String r11 = qam(r7.next(), r8, r9);
        if (r11 == null) goto L16;
        if (r4.contains(r11) == true) goto L16;
        r4.add(r11);
        goto L16
    L22:
        Iterator<String> r12 = r9.iterator();
    L24:
        if (r12.hasNext() == false) goto L31;
        String r13 = r12.next();
        if (r6.contains(qam(r13)) == true) goto L24;
        if (r4.contains(r13) == true) goto L24;
        r5.add(r13);
        goto L24
    L31:
        if (r4.isEmpty() == true) goto L36;
        if (r5.isEmpty() == true) goto L36;
        r4.addAll(1, r5);
    L40:
        LinkedHashSet r14 = new LinkedHashSet(r4);
        r14.add(r8);
        r14.addAll(r9);
        ArrayList r15 = new ArrayList(r14);
        Long r16 = this.jdl.get(r3);
        long r17 = System.currentTimeMillis();
        if (r16 == null) goto L46;
        if (r17 >= r16.longValue()) goto L46;
    L48:
        r15.toString();
        return r15;
    L46:
        if (r15.remove(r8) == false) goto L48;
        r15.add(0, r8);
    L36:
        if (r4.isEmpty() == false) goto L40;
        if (r5.isEmpty() == true) goto L40;
        r4.addAll(r5);
        goto L40
    L13:
        return nf(r8, r9);
    L9:
        return nf(r8, r9);
    }

    public void qam(String r9, String r10, boolean r11) {
        if (r11 == true) goto L7;
        if (com.bytedance.sdk.component.qgq.qam.no() == true) goto L7;
        return;
    L7:
        if (this.wc == true) goto L10;
        return;
    L10:
        if (TextUtils.isEmpty(r9) == false) goto L12;
        return;
    L12:
        if (TextUtils.isEmpty(r10) == true) goto L61;
        String r3 = qam(r9);
        String r4 = qam(r10);
        if (r3 == null) goto L58;
        if (r4 == null) goto L62;
        boolean r12 = r9.equals(r10);
        Object r13 = this.nf;
        monitor-enter(r13);
        ArrayList r5 = new ArrayList(this.lej);     // Catch: Throwable -> L24
        boolean r6 = false;
        if (r12 == false) goto L38;
        if (r11 == false) goto L26;
        this.sh.remove(r4);     // Catch: Throwable -> L24
        this.jdl.remove(r4);     // Catch: Throwable -> L24
        r6 = qam(r5, r4);     // Catch: Throwable -> L24
    L45:
        if (r6 == true) goto L47;
    L50:
        monitor-exit(r13);     // Catch: Throwable -> L24
        return;
    L47:
        if (r5.size() <= 15) goto L49;
        r5.remove(r5.size() - 1);     // Catch: Throwable -> L24
        goto L47
    L49:
        this.lej = r5;     // Catch: Throwable -> L24
        goto L50
    L26:
        long r7 = System.currentTimeMillis();     // Catch: Throwable -> L24
        Long r14 = this.jdl.get(r4);     // Catch: Throwable -> L24
        if (r14 != null) goto L29;
    L31:
        Integer r15 = this.sh.get(r4);     // Catch: Throwable -> L24
        if (r15 != null) goto L34;
        int r16 = 0;
    L35:
        int r17 = r16 + 1;     // Catch: Throwable -> L24
        this.sh.put(r4, Integer.valueOf(r17));     // Catch: Throwable -> L24
        if (r17 < this.no) goto L45;
        this.jdl.put(r4, Long.valueOf(r7 + this.qgq));     // Catch: Throwable -> L24
        r6 = nf(r5, r4);     // Catch: Throwable -> L24
        this.sh.remove(r4);     // Catch: Throwable -> L24
        goto L45
    L34:
        r16 = r15.intValue();     // Catch: Throwable -> L24
        goto L35
    L29:
        if (r7 >= r14.longValue()) goto L31;
        r6 = nf(r5, r4);     // Catch: Throwable -> L24
        goto L45
    L38:
        if (r11 == false) goto L44;
        Long r18 = this.jdl.get(r4);     // Catch: Throwable -> L24
        long r8 = System.currentTimeMillis();     // Catch: Throwable -> L24
        if (r18 == null) goto L45;
        if (r18.longValue() <= r8) goto L45;
        r6 = qam(r5, r3);     // Catch: Throwable -> L24
        goto L45
    L44:
        r6 = nf(r5, r3);     // Catch: Throwable -> L24
    L24:
        th = move-exception;
        throw th;
    L62:
        return;
    L58:
        return;
    }

    private boolean qam(List<String> r3, String r4) {
        if (r3.isEmpty() == false) goto L5;
    L7:
        r3.remove(r4);
        r3.add(0, r4);
        return true;
    L5:
        if (r3.get(0).equals(r4) == false) goto L7;
        return false;
    }
}
