package com.bytedance.sdk.openadsdk.sks;

import android.text.TextUtils;
import android.util.Log;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: loaded from: classes3.dex */
public class sh {
    private int jdl;
    private wc lej;
    private lej nf;
    private Runnable no;
    private final String qam;
    private qam sh;
    private final ConcurrentHashMap<String, Object> wc;

    public sh(wc r3) {
        this.qam = "StrategyCenter";
        this.nf = null;
        this.jdl = 0;
        this.wc = new ConcurrentHashMap();
        this.no = new AnonymousClass2(this);
        no r4 = new no(r3);
        this.lej = r4;
        String r5 = r4.lej();
        if (TextUtils.isEmpty(r5) == false) goto L5;
    L7:
        this.nf = new lej(this.lej.nf(), r5);
        return;
    L5:
        if (r5.startsWith("pag") == true) goto L7;
        r5 = "pag_".concat(r5);
        goto L7
    }

    static /* synthetic */ void jdl(sh r3) {
        r3.sh();
    }

    static /* synthetic */ wc lej(sh r3) {
        return r3.lej;
    }

    static /* synthetic */ qam nf(sh r3) {
        return r3.sh;
    }

    static /* synthetic */ int qam(sh r3) {
        return r3.jdl;
    }

    static /* synthetic */ lej sh(sh r3) {
        return r3.nf;
    }

    static /* synthetic */ void wc(sh r3) {
        r3.lej();
    }

    private void lej() {
        wc r3 = this.lej;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.jdl() != null) goto L7;
        return;
    L7:
        if (this.lej.wc() != null) goto L9;
        return;
    L9:
        if (this.lej.qgq() == true) goto L16;
        this.lej.qam().execute(new AnonymousClass1(this));
        return;
    }

    static /* synthetic */ int qam(sh r3, int r4) {
        r3.jdl = r4;
        return r4;
    }

    private void sh() {
        this.wc.clear();
    }

    public lej nf() {
        return this.nf;
    }

    public void qam(qam r3) {
        this.sh = r3;
    }

    public void qam() {
        if (this.lej == null) goto L20;
        int r3 = 3600000;
        int r4 = this.nf.qam("req_interval", 3600000);
        long r5 = 0;
        long r6 = this.nf.nf("local_last_update_time", 0);
        if (r4 >= 600000) goto L7;
    L10:
        long r7 = System.currentTimeMillis() - r6;
        Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(r7)));
        if (r7 < 0) goto L15;
        long r8 = r3;
        if (r7 > r8) goto L15;
        r5 = r8 - r7;
    L15:
        Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(r5)));
        this.lej.sh().removeCallbacks(this.no);
        if (this.jdl > 24) goto L21;
        this.lej.sh().postDelayed(this.no, r5);
        return;
    L21:
        return;
    L7:
        if (r4 > 86400000) goto L10;
        r3 = r4;
        goto L10
    }

    public int qam(String r3, int r4) {
        lej r5 = this.nf;
        if (r5 != null) goto L6;
        return r4;
    L6:
        return r5.qam(r3, r4);
    }

    public String qam(String r3, String r4) {
        lej r5 = this.nf;
        if (r5 != null) goto L6;
        return r4;
    L6:
        return r5.qam(r3, r4);
    }

    public boolean qam(String r3, boolean r4) {
        lej r5 = this.nf;
        if (r5 != null) goto L6;
        return r4;
    L6:
        return r5.qam(r3, r4);
    }

    public <T> T qam(String r6, T r7, nf.qam<T> r8) {
        if (this.nf == null) goto L22;
        if (r6 == null) goto L22;
        T r3 = (T) this.wc.get(r6);
        if (r3 == null) goto L15;
        if (r7 != null) goto L25;
    L14:
        return r3;
    L25:
        if (r7.getClass().isInstance(r3) == false) goto L15;
    L12:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aPo/lBe5bt6jT9lJiQM=", "XOs5ugG2bMSU", Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE);
    L15:
        if (r8 == null) goto L22;
        T r9 = (T) this.nf.qam(r6, r7, r8);
        if (r9 == null) goto L22;
        this.wc.put(r6, r9);     // Catch: Exception -> L20
        return r9;
    L20:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aPo/lBe5bt6jT9lJiQM=", "XOs5ugG2bMSU", 235);
    L22:
        return r7;
    }
}
