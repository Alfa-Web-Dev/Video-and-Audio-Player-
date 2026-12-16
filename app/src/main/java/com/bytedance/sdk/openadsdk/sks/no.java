package com.bytedance.sdk.openadsdk.sks;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class no implements wc {
    private wc nf;
    Handler qam;

    no(wc r3) {
        this.qam = null;
        this.nf = r3;
    }

    private Context xi() {
        Method r3 = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);     // Catch: Throwable -> L5
        r3.setAccessible(true);     // Catch: Throwable -> L5
        Object r4 = r3.invoke(null, null);     // Catch: Throwable -> L5
        return (Application) r4.getClass().getMethod("getApplication", null).invoke(r4, null);
    L5:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE58FsilP6yqM", "aPo/lBe5bt6kT8dYghWXOlr+PZAR", "XOs5pwa6ZcKDXvRSggWlME8=", 131);
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public String jdl() {
        wc r3 = this.nf;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.jdl();
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public String lej() {
        wc r3 = this.nf;
        if (r3 != null) goto L5;
        return "null";
    L5:
        if (TextUtils.isEmpty(r3.lej()) == false) goto L8;
        return "null";
    L8:
        return this.nf.lej();
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public Context nf() {
        wc r3 = this.nf;
        if (r3 == null) goto L10;
        if (r3.nf() == null) goto L10;
        return this.nf.nf();
    L10:
        return xi();
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public Map<String, String> no() {
        wc r3 = this.nf;
        if (r3 == null) goto L10;
        if (r3.no() == null) goto L10;
        return this.nf.no();
    L10:
        return new HashMap();
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public ExecutorService qam() {
        wc r3 = this.nf;
        if (r3 == null) goto L10;
        if (r3.qam() == null) goto L10;
        return this.nf.qam();
    L10:
        return Executors.newCachedThreadPool();
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public boolean qgq() {
        wc r3 = this.nf;
        if (r3 != null) goto L5;
        return true;
    L5:
        return r3.qgq();
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public Handler sh() {
        wc r3 = this.nf;
        if (r3 != null) goto L5;
    L9:
        Handler r4 = new Handler(qam("pag_strategy", -1).getLooper());
        this.qam = r4;
        return r4;
    L5:
        if (r3.no() == null) goto L9;
        return this.nf.sh();
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public JSONObject wc() {
        wc r3 = this.nf;
        if (r3 != null) goto L5;
        return null;
    L5:
        return r3.wc();
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public JSONObject qam(JSONObject r3) {
        wc r4 = this.nf;
        if (r4 != null) goto L5;
        return r3;
    L5:
        return r4.qam(r3);
    }

    @Override // com.bytedance.sdk.openadsdk.sks.wc
    public HandlerThread qam(String r3, int r4) {
        wc r5 = this.nf;
        if (r5 == null) goto L7;
        HandlerThread r6 = r5.qam(r3, r4);
        if (r6 == null) goto L7;
        return r6;
    L7:
        HandlerThread r7 = new HandlerThread("pag_strategy", -1);
        r7.start();
        return r7;
    }
}
