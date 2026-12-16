package com.bytedance.sdk.openadsdk.utils;

import android.os.Looper;
import android.text.TextUtils;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class il {
    private static volatile com.bytedance.sdk.component.xi.nf.no cd;
    private static volatile com.bytedance.sdk.component.xi.nf.no dvi;
    private static volatile com.bytedance.sdk.component.xi.nf.no jdl;
    private static volatile boolean lej;
    private static volatile com.bytedance.sdk.component.xi.nf.no mug;
    private static volatile ThreadPoolExecutor nf;
    private static volatile com.bytedance.sdk.component.xi.nf.no nih;
    private static volatile com.bytedance.sdk.component.xi.nf.no no;
    private static volatile com.bytedance.sdk.component.xi.nf.no oe;
    private static volatile ScheduledExecutorService qam;
    private static volatile com.bytedance.sdk.component.xi.nf.no qgq;
    private static volatile com.bytedance.sdk.component.xi.nf.no sh;
    private static volatile com.bytedance.sdk.component.xi.nf.no wc;
    private static volatile com.bytedance.sdk.component.xi.nf.no xi;

    static {
        com.bytedance.sdk.component.xi.nf.sh.qam(new AnonymousClass1());
        com.bytedance.sdk.component.xi.qam.qam(new AnonymousClass2());
        nf = null;
        lej = false;
    }

    public il() {
    }

    private static com.bytedance.sdk.component.xi.nf.no bb() {
        com.bytedance.sdk.component.xi.nf.no r3 = oe;
        if (r3 == null) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L12:
        th = move-exception;
        throw th;
    L7:
        if (oe == null) goto L20;
    L14:
        com.bytedance.sdk.component.xi.nf.no r4 = oe;     // Catch: Throwable -> L12
        monitor-exit(il.class);     // Catch: Throwable -> L12
        return r4;
    L20:
        oe = nf("default").qam();     // Catch: Throwable -> L10
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5sQa6aNKMXuNVnhShLGvhIpk=", 522);     // Catch: Throwable -> L12
        th.getMessage();     // Catch: Throwable -> L12
        goto L14
    }

    private static ThreadPoolExecutor cd() {
        com.bytedance.sdk.component.xi.nf.no r3 = sh;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(sh) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = sh;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        sh = qam("ad", sh);     // Catch: Throwable -> L10
    L13:
        if (sh != null) goto L17;
        sh = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5tCeIYdWFS9Ntgx6s", 268);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    public static ExecutorService dvi() {
        com.bytedance.sdk.component.xi.nf.no r3 = cd;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(cd) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = cd;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        cd = qam("ad_log_save", cd);     // Catch: Throwable -> L10
    L13:
        if (cd != null) goto L17;
        cd = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5tAeQZsCHT8VujQelHFP8KJQHjGbIjA==", 456);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    public static ExecutorService jdl() {
        return xi();
    }

    public static ExecutorService lej() {
        return qz();
    }

    public static com.bytedance.sdk.component.xi.nf.no mug() {
        com.bytedance.sdk.component.xi.nf.no r3 = nih;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(nih) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = nih;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        nih = qam("net", nih);     // Catch: Throwable -> L10
    L13:
        if (nih != null) goto L17;
        nih = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5uwaoXc+ST9ZZvB6vJA==", 499);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    public static ExecutorService nf() {
        return rmk();
    }

    public static com.bytedance.sdk.component.xi.nf.no nih() {
        com.bytedance.sdk.component.xi.nf.no r3 = xi;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(xi) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = xi;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        xi = qam("express", xi);     // Catch: Throwable -> L10
    L13:
        if (xi != null) goto L17;
        xi = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5sBuse8KTWeNVnhShLGvhIpk=", 374);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    public static boolean no() {
        String r3 = Thread.currentThread().getName();
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return false;
    L7:
        return r3.startsWith("pag_log");
    }

    public static com.bytedance.sdk.component.xi.nf.no oe() {
        com.bytedance.sdk.component.xi.nf.no r3 = mug;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(mug) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = mug;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        mug = qam("ad_log_up", mug);     // Catch: Throwable -> L10
    L13:
        if (mug != null) goto L17;
        mug = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5tAeQZsCHT8VonB2vKV/aJYcGvW33j0Xb", 479);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    public static ScheduledExecutorService qam() {
        if (qam != null) goto L16;
        monitor-enter(il.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qam != null) goto L11;
        qam = Executors.newSingleThreadScheduledExecutor(new com.bytedance.sdk.component.xi.nf.jdl("scheduled"));     // Catch: Throwable -> L9
    L11:
        monitor-exit(il.class);     // Catch: Throwable -> L9
    L16:
        return qam;
    }

    public static ExecutorService qgq() {
        return xp();
    }

    private static com.bytedance.sdk.component.xi.nf.no qi() {
        com.bytedance.sdk.component.xi.nf.no r3 = jdl;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(jdl) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = jdl;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        jdl = qam("log", jdl);     // Catch: Throwable -> L10
    L13:
        if (jdl != null) goto L17;
        jdl = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5uQy7Xc+ST9ZZvB6vJA==", 312);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    private static com.bytedance.sdk.component.xi.nf.no qz() {
        com.bytedance.sdk.component.xi.nf.no r3 = dvi;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(dvi) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = dvi;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        dvi = qam("imgdisk", dvi);     // Catch: Throwable -> L10
    L13:
        if (dvi != null) goto L17;
        dvi = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5vA67Tc6TQeNVnhShLGvhIpk=", 436);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    private static com.bytedance.sdk.component.xi.nf.no rmk() {
        com.bytedance.sdk.component.xi.nf.no r3 = qgq;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(qgq) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = qgq;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        qgq = qam("image", qgq);     // Catch: Throwable -> L10
    L13:
        if (qgq != null) goto L17;
        qgq = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5vA69bsK0QsVYjRWQJ1Ti", 353);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    public static ExecutorService sh() {
        return qi();
    }

    public static boolean wc() {
        if (Looper.getMainLooper() != Looper.myLooper()) goto L6;
        return true;
    L6:
        return false;
    }

    public static com.bytedance.sdk.component.xi.nf.no xi() {
        com.bytedance.sdk.component.xi.nf.no r3 = wc;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(wc) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = wc;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        wc = qam("cache", wc);     // Catch: Throwable -> L10
    L13:
        if (wc != null) goto L17;
        wc = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5tgK/YcK0QsVYjRWQJ1Ti", 289);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    private static com.bytedance.sdk.component.xi.nf.no xp() {
        com.bytedance.sdk.component.xi.nf.no r3 = no;
        if (qam(r3) == true) goto L5;
        return r3;
    L5:
        monitor-enter(il.class);
    L15:
        th = move-exception;
        throw th;
    L7:
        if (qam(no) == true) goto L25;
    L17:
        com.bytedance.sdk.component.xi.nf.no r4 = no;     // Catch: Throwable -> L15
        monitor-exit(il.class);     // Catch: Throwable -> L15
        return r4;
    L25:
        no = qam("io", no);     // Catch: Throwable -> L10
    L13:
        if (no != null) goto L17;
        no = bb();     // Catch: Throwable -> L15
    L10:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5vCyIYdWFS9Ntgx6s", 395);     // Catch: Throwable -> L15
        th.getMessage();     // Catch: Throwable -> L15
        goto L13
    }

    public static void jdl(com.bytedance.sdk.component.xi.nf.lej r3) {
        mug().execute(r3);
    }

    public static void lej(Runnable r3) {
        if (ouv.qam == false) goto L5;
        return;
    L5:
        xp().execute(r3);
    }

    public static void nf(Runnable r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        com.bytedance.sdk.openadsdk.core.cd.lej().removeCallbacks(r3);
    }

    public static void sh(com.bytedance.sdk.component.xi.nf.lej r3) {
        if (ouv.qam == false) goto L5;
        return;
    L5:
        cd().execute(r3);
    }

    public static void nf(com.bytedance.sdk.component.xi.nf.lej r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (ouv.qam == false) goto L7;
        return;
    L7:
        qi().execute(r3);
    }

    public static void lej(com.bytedance.sdk.component.xi.nf.lej r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (ouv.qam == false) goto L7;
        return;
    L7:
        cd().execute(r3);
    }

    public static void nf(com.bytedance.sdk.component.xi.nf.lej r3, int r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (ouv.qam == false) goto L7;
        return;
    L7:
        r3.setPriority(r4);
        qi().execute(r3);
    }

    public static void qam(Runnable r3) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (ouv.qam == false) goto L8;
        return;
    L8:
        if (wc() == false) goto L11;
        r3.run();
        return;
    L11:
        com.bytedance.sdk.openadsdk.core.cd.lej().post(r3);
    }

    private static com.bytedance.sdk.component.xi.nf.no.qam nf(String r15) {
        if (TextUtils.isEmpty(r15) == false) goto L5;
        r15 = "unknown";
    L5:
        com.bytedance.sdk.component.xi.nf.no.qam r3 = new com.bytedance.sdk.component.xi.nf.no.qam();
        r15.getClass();
        switch(r15.hashCode()) {
            case -1308979344: goto L53;
            case 3107: goto L49;
            case 3366: goto L45;
            case 107332: goto L41;
            case 108957: goto L37;
            case 2993840: goto L33;
            case 94416770: goto L29;
            case 100313435: goto L25;
            case 569077010: goto L21;
            case 1236319578: goto L17;
            case 1422089780: goto L13;
            case 1917389792: goto L9;
            default: goto L7;
        };
    L7:
        byte r4 = -1;
    L57:
        switch(r4) {
            case 0: goto L83;
            case 1: goto L81;
            case 2: goto L79;
            case 3: goto L77;
            case 4: goto L75;
            case 5: goto L73;
            case 6: goto L71;
            case 7: goto L69;
            case 8: goto L67;
            case 9: goto L65;
            case 10: goto L63;
            case 11: goto L61;
            default: goto L59;
        };
    L59:
        return r3.qam(r15).qam(8).nf(16).lej(2).qam(20000).qam(true).jdl(-1).sh(10).nf(false);
    L61:
        return r3.qam(r15).qam(1).nf(2).lej(3).qam(10000).qam(true).jdl(-1).sh(10).nf(false);
    L63:
        return r3.qam(r15).qam(1).nf(4).lej(0).qam(10000).qam(new PriorityBlockingQueue()).qam(true).jdl(-1).sh(10).nf(false);
    L65:
        return r3.qam(r15).qam(2).nf(2).lej(0).qam(10000).qam(true).jdl(-1).sh(10).nf(false);
    L67:
        return r3.qam(r15).qam(1).nf(4).lej(0).qam(10000).qam(true).jdl(-1).sh(10).nf(false);
    L69:
        return r3.qam(r15).qam(3).nf(3).lej(0).qam(20000).qam(true).jdl(-1).sh(10).nf(false);
    L71:
        return r3.qam(r15).qam(0).nf(0).lej(0).qam(5000).qam(true).jdl(-1).sh(20).nf(false);
    L73:
        return r3.qam(r15).qam(2).nf(4).lej(0).qam(10000).qam(true).jdl(-1).sh(10).nf(false);
    L75:
        return r3.qam(r15).qam(10).nf(10).lej(0).qam(10000).qam(true).jdl(-1).sh(10).nf(false);
    L77:
        return r3.qam(r15).qam(4).nf(6).lej(2).qam(20000).qam(true).jdl(-1).sh(10).nf(false);
    L79:
        return r3.qam(r15).qam(4).nf(10).lej(0).qam(20000).qam(true).jdl(-1).sh(10).nf(false);
    L81:
        return r3.qam(r15).qam(4).nf(4).lej(0).qam(20000).qam(true).jdl(-1).sh(10).nf(false);
    L83:
        return r3.qam(r15).qam(2).nf(4).lej(0).qam(10000).qam(true).jdl(-1).sh(10).nf(false);
    L9:
        if (r15.equals("imgdisk") == false) goto L84;
        r4 = 11;
        goto L57
    L84:
        r4 = -1;
        goto L57
    L13:
        if (r15.equals("ad_log_save") == false) goto L85;
        r4 = 10;
        goto L57
    L85:
        r4 = -1;
        goto L57
    L17:
        if (r15.equals("monitor") == false) goto L86;
        r4 = 9;
        goto L57
    L86:
        r4 = -1;
        goto L57
    L21:
        if (r15.equals("ad_log_up") == false) goto L87;
        r4 = 8;
        goto L57
    L87:
        r4 = -1;
        goto L57
    L25:
        if (r15.equals("image") == false) goto L88;
        r4 = 7;
        goto L57
    L88:
        r4 = -1;
        goto L57
    L29:
        if (r15.equals("cache") == false) goto L89;
        r4 = 6;
        goto L57
    L89:
        r4 = -1;
        goto L57
    L33:
        if (r15.equals("aidl") == false) goto L90;
        r4 = 5;
        goto L57
    L90:
        r4 = -1;
        goto L57
    L37:
        if (r15.equals("net") == false) goto L91;
        r4 = 4;
        goto L57
    L91:
        r4 = -1;
        goto L57
    L41:
        if (r15.equals("log") == false) goto L92;
        r4 = 3;
        goto L57
    L92:
        r4 = -1;
        goto L57
    L45:
        if (r15.equals("io") == false) goto L93;
        r4 = 2;
        goto L57
    L93:
        r4 = -1;
        goto L57
    L49:
        if (r15.equals("ad") == false) goto L94;
        r4 = 1;
        goto L57
    L94:
        r4 = -1;
        goto L57
    L53:
        if (r15.equals("express") == false) goto L95;
        r4 = 0;
        goto L57
    L95:
        r4 = -1;
        goto L57
    }

    public static void qam(com.bytedance.sdk.component.xi.nf.lej r3) {
        if (ouv.qam == false) goto L5;
        return;
    L5:
        xi().execute(r3);
    }

    public static void qam(com.bytedance.sdk.component.xi.nf.lej r3, int r4) {
        if (r3 != null) goto L5;
        return;
    L5:
        if (ouv.qam == false) goto L7;
        return;
    L7:
        r3.setPriority(r4);
        xp().execute(r3);
    }

    private static boolean qam(com.bytedance.sdk.component.xi.nf.no r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.nf() == false) goto L6;
        return false;
    L6:
        if (com.bytedance.sdk.openadsdk.core.settings.dvi.hv() == true) goto L13;
        return false;
    L13:
        return true;
    }

    private static com.bytedance.sdk.component.xi.nf.no qam(String r3, com.bytedance.sdk.component.xi.nf.no r4) {
        com.bytedance.sdk.component.xi.nf.no.qam r5 = qam(r3);
        if (r4 == null) goto L5;
        r4.qam(r5);
        return r4;
    L5:
        return r5.qam();
    }

    private static com.bytedance.sdk.component.xi.nf.no.qam qam(String r10) {
        com.bytedance.sdk.component.xi.nf.no.qam r7 = nf(r10);
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "b+Y/kAK4XNOJRsQ=", "XOs5oQuubMaEethSgDKvJl3nKg==", 591);
        th.getMessage();
        return r7;
    L4:
        if (com.bytedance.sdk.openadsdk.core.settings.dvi.hv() == false) goto L33;
        r7.nf(true);     // Catch: Throwable -> L8
        JSONObject r9 = com.bytedance.sdk.openadsdk.core.settings.dvi.nf().hb();     // Catch: Throwable -> L8
        if (r9 == null) goto L10;
        JSONObject r11 = r9.optJSONObject(r10);     // Catch: Throwable -> L8
    L11:
        if (r11 == null) goto L33;
        r7.nf(true);     // Catch: Throwable -> L8
        if (r11.has("coreSize") == false) goto L16;
        r7.qam(r11.optInt("coreSize"));     // Catch: Throwable -> L8
    L16:
        if (r11.has("maxSize") == false) goto L19;
        r7.nf(r11.optInt("maxSize"));     // Catch: Throwable -> L8
    L19:
        if (r11.has("createSize") == false) goto L22;
        r7.lej(r11.optInt("createSize"));     // Catch: Throwable -> L8
    L22:
        if (r11.has("keepAlive") == false) goto L25;
        r7.qam(r11.optInt("keepAlive"));     // Catch: Throwable -> L8
    L25:
        if (r11.has("allowCoreTimeOut") == false) goto L28;
        r7.qam(r11.optBoolean("allowCoreTimeOut"));     // Catch: Throwable -> L8
    L28:
        if (r11.has("reportLogThreshold") == false) goto L31;
        r11.optInt("reportLogThreshold");     // Catch: Throwable -> L8
    L31:
        if (r11.has("logTaskCount") == false) goto L33;
        r11.optInt("logTaskCount");     // Catch: Throwable -> L8
        goto L33
    L10:
        r11 = null;
    L33:
        return r7;
    }
}
