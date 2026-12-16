package com.bytedance.sdk.openadsdk.jgs.qam.nf;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.xp;
import com.bytedance.sdk.openadsdk.rmk.lej;
import com.bytedance.sdk.openadsdk.utils.il;
import com.bytedance.sdk.openadsdk.utils.xb;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class qam {
    private static volatile qam qgq;
    private final CountDownLatch jdl;
    private int lej;
    private AtomicLong nf;
    private String no;
    private volatile Boolean qam;
    private String sh;
    private volatile boolean wc;

    static {
    }

    private qam() {
        this.qam = null;
        this.nf = new AtomicLong(0);
        this.lej = 0;
        this.sh = "";
        this.jdl = new CountDownLatch(1);
        this.wc = false;
        this.no = "";
    }

    static /* synthetic */ boolean lej(qam r3) {
        return r3.lej();
    }

    static /* synthetic */ CountDownLatch nf(qam r3) {
        return r3.jdl;
    }

    static /* synthetic */ int qam(qam r3, int r4) {
        r3.lej = r4;
        return r4;
    }

    static /* synthetic */ String sh(qam r3) {
        return r3.no;
    }

    private boolean lej() {
        if (this.qam != null) goto L24;
        monitor-enter(this);
    L17:
        th = move-exception;
        throw th;
    L6:
        if (this.qam != null) goto L19;
        int r3 = lej.nf("gid_status", 100);     // Catch: Throwable -> L17
        if (((int) ((Math.random() * 100.0d) + 1.0d)) > r3) goto L10;
        boolean r4 = true;
    L11:
        this.qam = Boolean.valueOf(r4);     // Catch: Throwable -> L17
        if (this.qam.booleanValue() == false) goto L19;
        this.no = xb.qam();     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrPw==", "VesokTG5eciSXg==", Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE);     // Catch: Throwable -> L17
        this.no = "default";     // Catch: Throwable -> L17
        goto L19
    L10:
        r4 = false;
    L19:
        monitor-exit(this);     // Catch: Throwable -> L17
    L24:
        return this.qam.booleanValue();
    }

    static /* synthetic */ String qam(qam r3) {
        return r3.sh;
    }

    public String nf() {
        if (xp.sh().zc() != 1) goto L22;
        if (il.wc() == false) goto L23;
        return this.sh;
    L23:
        if (this.wc == true) goto L20;
        this.jdl.await(4, TimeUnit.SECONDS);     // Catch: Throwable -> L12 InterruptedException -> L14
    L11:
        this.wc = true;
        this.jdl.countDown();
        goto L20
    L14:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrPw==", "XOs5siKVbfOJR9JymQU=", 81);     // Catch: Throwable -> L12
    L20:
        return this.sh;
    L12:
        th = move-exception;
        this.wc = true;
        this.jdl.countDown();
        throw th;
    L22:
        return this.sh;
    }

    static /* synthetic */ String qam(qam r3, String r4) {
        r3.sh = r4;
        return r4;
    }

    static /* synthetic */ String qam(Throwable r3) {
        return nf(r3);
    }

    static /* synthetic */ boolean qam(qam r3, boolean r4) {
        r3.wc = r4;
        return r4;
    }

    public static qam qam() {
        if (qgq != null) goto L16;
        monitor-enter(qam.class);
    L9:
        th = move-exception;
        throw th;
    L7:
        if (qgq != null) goto L11;
        qgq = new qam();     // Catch: Throwable -> L9
    L11:
        monitor-exit(qam.class);     // Catch: Throwable -> L9
    L16:
        return qgq;
    }

    public void qam(boolean r5) {
        if (this.lej != 1) goto L5;
        return;
    L5:
        if (TextUtils.isEmpty(this.sh) == false) goto L13;
        long r3 = SystemClock.elapsedRealtime();
        if (r5 == false) goto L9;
    L10:
        this.nf.set(r3 + 300000);
        final long r4 = SystemClock.elapsedRealtime();
        final String r6 = "pag_gaid";
        il.qam(new AnonymousClass1(this, r6, r4));
        return;
    L9:
        if (this.nf.get() <= r3) goto L10;
        return;
    }

    private static String nf(Throwable r6) {
        if (r6 != null) goto L14;
        return "";
    L14:
        StringBuilder r3 = new StringBuilder();     // Catch: Throwable -> L8
        r3.append(r6.toString());     // Catch: Throwable -> L8
        StackTraceElement[] r7 = r6.getStackTrace();     // Catch: Throwable -> L8
        int r4 = r7.length;     // Catch: Throwable -> L8
        int r5 = 0;
    L6:
        if (r5 >= r4) goto L10;
        StackTraceElement r8 = r7[r5];     // Catch: Throwable -> L8
        r3.append("\n\tat ");     // Catch: Throwable -> L8
        r3.append(r8.toString());     // Catch: Throwable -> L8
        r5 = r5 + 1;     // Catch: Throwable -> L8
        goto L6
    L10:
        return r3.toString();
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrPw==", "XOs5phe9asy0WNZeiSK0OlLgKg==", 237);
        return "";
    }

    public void qam(JSONObject r5) {
        if (r5 != null) goto L9;
        return;
    L9:
        r5.put("gaid", nf());     // Catch: JSONException -> L6
        return;
    L6:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE4MHpTpI6yyGTa9tzM5N1lSI", "euo7kBGoYNSJRNB0iDmlJEvrPw==", "WuopsiKVTfOPYORyoj6iIl7tOQ==", 158);
    }

    public void qam(boolean r8, long r9) {
        qam(r8, 0, "", null, r9);
    }

    public void qam(int r8, String r9, long r10) {
        qam(false, r8, r9, null, r10);
    }

    public void qam(int r8, Throwable r9, long r10) {
        qam(false, r8, "", r9, r10);
    }

    public void qam(final boolean r10, final int r11, final String r12, final Throwable r13, final long r14) {
        if (this.qam == null) goto L7;
        if (this.qam.booleanValue() == true) goto L7;
        return;
    L7:
        if (xp.qam() == null) goto L11;
        xp.jdl().qam(new AnonymousClass2(this, r10, r11, r12, r13, r14), false);
        return;
    }
}
