package com.bytedance.sdk.openadsdk;

import android.app.Application;
import android.content.Context;
import android.os.Handler;
import android.os.HandlerThread;
import androidx.media3.exoplayer.ExoPlayer;
import com.bytedance.sdk.component.xi.qam.wc;
import com.bytedance.sdk.openadsdk.gow.lej;
import com.bytedance.sdk.openadsdk.qz.nf;
import com.bytedance.sdk.openadsdk.qz.nf.qam;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class BusMonitorDependWrapper implements nf {
    private wc nf;
    private nf qam;

    public BusMonitorDependWrapper(nf r3) {
        this.qam = r3;
    }

    public static Context getReflectContext() {
        Method r3 = Class.forName("android.app.ActivityThread").getMethod("currentActivityThread", null);     // Catch: Throwable -> L5
        r3.setAccessible(true);     // Catch: Throwable -> L5
        Object r4 = r3.invoke(null, null);     // Catch: Throwable -> L5
        return (Application) r4.getClass().getMethod("getApplication", null).invoke(r4, null);
    L5:
        th = move-exception;
        lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07c", "efs+uAyyYNOPWPNYnBSuLGz8LIUTuXs=", "XOs5pwa6ZcKDXvRSggWlME8=", Sdk.SDKError.Reason.TPAT_ERROR_VALUE);
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public boolean allowHighUploadReport() {
        nf r3 = this.qam;
        if (r3 != null) goto L5;
        return true;
    L5:
        return r3.allowHighUploadReport();
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public Context getContext() {
        nf r3 = this.qam;
        if (r3 == null) goto L9;
        if (r3.getContext() == null) goto L9;
        return this.qam.getContext();
    L9:
        return getReflectContext();
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public wc getHandler() {
        nf r3 = this.qam;
        if (r3 == null) goto L9;
        if (r3.getHandler() == null) goto L9;
        return this.qam.getHandler();
    L9:
        if (this.nf != null) goto L12;
        final Handler r4 = new Handler(getSafeHandlerThread("pag_monitor", 0).getLooper());
        this.nf = new AnonymousClass1(this, r4);
    L12:
        return this.nf;
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public int getHighUploadIntervalTime() {
        nf r3 = this.qam;
        if (r3 == null) goto L8;
        int r4 = r3.getHighUploadIntervalTime();
        if (r4 >= 600000) goto L7;
        return ExoPlayer.DEFAULT_STUCK_SUPPRESSED_DETECTION_TIMEOUT_MS;
    L7:
        return r4;
    L8:
        return ExoPlayer.DEFAULT_STUCK_SUPPRESSED_DETECTION_TIMEOUT_MS;
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public int getOnceLogCount() {
        nf r3 = this.qam;
        if (r3 != null) goto L5;
        return 20;
    L5:
        return r3.getOnceLogCount();
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public int getOnceLogInterval() {
        nf r3 = this.qam;
        if (r3 != null) goto L5;
        return 1000;
    L5:
        return r3.getOnceLogInterval();
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public HandlerThread getSafeHandlerThread(String r3, int r4) {
        nf r5 = this.qam;
        if (r5 == null) goto L7;
        HandlerThread r6 = r5.getSafeHandlerThread(r3, r4);
        if (r6 == null) goto L7;
        return r6;
    L7:
        HandlerThread r7 = new HandlerThread("pag_monitor");
        r7.start();
        return r7;
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public int getUploadIntervalTime() {
        nf r3 = this.qam;
        if (r3 == null) goto L8;
        int r4 = r3.getUploadIntervalTime();
        if (r4 >= 3600000) goto L7;
        return 86400000;
    L7:
        return r4;
    L8:
        return 86400000;
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public boolean isMonitorOpen() {
        nf r3 = this.qam;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.isMonitorOpen();
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public void onMonitorUpload(List<qam> r3) {
        nf r4 = this.qam;
        if (r4 == null) goto L6;
        r4.onMonitorUpload(r3);
        return;
    }

    @Override // com.bytedance.sdk.openadsdk.qz.nf
    public boolean useNewDb() {
        nf r3 = this.qam;
        if (r3 != null) goto L5;
        return false;
    L5:
        return r3.useNewDb();
    }
}
