package com.bytedance.sdk.openadsdk.core;

import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class gow {
    private static final AtomicInteger lej = null;
    private static final AtomicInteger nf = null;
    private static final AtomicInteger qam = null;
    private static final AtomicInteger sh = null;

    static {
        AtomicInteger r3 = new AtomicInteger();
        qam = r3;
        AtomicInteger r4 = new AtomicInteger();
        nf = r4;
        AtomicInteger r5 = new AtomicInteger();
        lej = r5;
        AtomicInteger r6 = new AtomicInteger();
        sh = r6;
        r3.addAndGet(com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "encrypt_success_count", 0));
        r4.addAndGet(com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "encrypt_fail_count", 0));
        r5.addAndGet(com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "decrypt_success_count", 0));
        r6.addAndGet(com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "decrypt_fail_count", 0));
    }

    public gow() {
    }

    private static void nf() {
        final int r3 = qam.get();
        final int r4 = nf.get();
        final int r5 = lej.get();
        final int r6 = sh.get();
        com.bytedance.sdk.openadsdk.rmk.sh.qam("crypt_v4_statistics", false, new AnonymousClass1(r3, r4, r5, r6));
    }

    public static void qam() {
        long r3 = com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "upload_time_key", 0);     // Catch: Throwable -> L21
        if (r3 > 0) goto L5;
    L14:
        if (r3 > 0) goto L16;
    L19:
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L21
        return;
    L16:
        if (r3 > System.currentTimeMillis()) goto L19;
        return;
    L5:
        if ((System.currentTimeMillis() - r3) < 86400000) goto L14;
        nf();     // Catch: Throwable -> L21
        monitor-enter(gow.class);     // Catch: Throwable -> L21
        qam.set(0);     // Catch: Throwable -> L11
        nf.set(0);     // Catch: Throwable -> L11
        lej.set(0);     // Catch: Throwable -> L11
        sh.set(0);     // Catch: Throwable -> L11
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file");     // Catch: Throwable -> L11
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "upload_time_key", Long.valueOf(System.currentTimeMillis()));     // Catch: Throwable -> L11
        monitor-exit(gow.class);     // Catch: Throwable -> L11
        return;
    L11:
        th = move-exception;
        throw th;     // Catch: Throwable -> L21
    L21:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE48esi0=", "a+khsA2/e96QXuRJjQWpO0/nLoYruWXXhVg=", "Ses9mhGo", 63);
    }

    public static synchronized void nf(boolean r3) {
        monitor-enter(gow.class);
        if (r3 == false) goto L10;
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "encrypt_success_count", Integer.valueOf(qam.incrementAndGet()));     // Catch: Throwable -> L8
        monitor-exit(gow.class);
        return;
    L10:
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "encrypt_fail_count", Integer.valueOf(nf.incrementAndGet()));     // Catch: Throwable -> L8
        monitor-exit(gow.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static void qam(final int r3, final PangleEncryptConstant.CryptDataScene r4, final int r5) {
        com.bytedance.sdk.openadsdk.rmk.sh.qam("crypt_v4_fail", false, new AnonymousClass2(r3, r4, r5));
    }

    public static synchronized void qam(boolean r3) {
        monitor-enter(gow.class);
        if (r3 == false) goto L10;
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "decrypt_success_count", Integer.valueOf(lej.incrementAndGet()));     // Catch: Throwable -> L8
        monitor-exit(gow.class);
        return;
    L10:
        com.bytedance.sdk.openadsdk.bb.sh.qam.qam("encrypt_statistics_file", "decrypt_fail_count", Integer.valueOf(lej.incrementAndGet()));     // Catch: Throwable -> L8
        monitor-exit(gow.class);
        return;
    L8:
        th = move-exception;
        throw th;
    }

    public static void qam(JSONObject r3) {
        if (r3 != null) goto L4;
    L6:
        boolean r4 = false;
    L7:
        nf(r4);
        return;
    L4:
        if (r3.optInt("cypher") != 4) goto L6;
        r4 = true;
        goto L7
    }
}
