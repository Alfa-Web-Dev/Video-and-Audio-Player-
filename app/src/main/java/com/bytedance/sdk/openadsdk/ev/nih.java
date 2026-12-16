package com.bytedance.sdk.openadsdk.ev;

import android.content.Context;
import android.hardware.SensorEventListener;
import android.os.Vibrator;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class nih {
    protected static final float[] jdl = null;
    protected static final float[] lej = null;
    protected static final float[] nf = null;
    public static WeakReference<qam> qam;
    protected static final float[] sh = null;

    static {
        nf = new float[3];
        lej = new float[3];
        sh = new float[9];
        jdl = new float[3];
    }

    public static void lej(Context r3, SensorEventListener r4, int r5) {
        if (r4 == null) goto L14;
        if (r3 == null) goto L16;
        WeakReference<qam> r6 = qam;     // Catch: Throwable -> L9
        if (r6 == null) goto L15;
        r6.get();     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "aOsjhgyuQdKC", "SPoshxeQYNSUT9lxhR+lKUnPLpYGsGzVgV7eUoI=", 85);
        no.qam("SensorHub", "startListenLinearAcceleration error", th);
        return;
    L16:
        return;
    }

    public static void nf(Context r3, SensorEventListener r4, int r5) {
        if (r4 == null) goto L14;
        if (r3 == null) goto L16;
        WeakReference<qam> r6 = qam;     // Catch: Throwable -> L9
        if (r6 == null) goto L15;
        r6.get();     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "aOsjhgyuQdKC", "SPoshxeQYNSUT9l6lQOvO1jhPZA=", 69);
        no.qam("SensorHub", "startListenGyroscope error", th);
        return;
    L16:
        return;
    }

    public static void qam(Context r3, SensorEventListener r4) {
    }

    public static void sh(Context r3, SensorEventListener r4, int r5) {
        if (r4 == null) goto L14;
        if (r3 == null) goto L16;
        WeakReference<qam> r6 = qam;     // Catch: Throwable -> L9
        if (r6 == null) goto L15;
        r6.get();     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "aOsjhgyuQdKC", "SPoshxeQYNSUT9lvgwWhPFLhI6MGv33Ikg==", 102);
        no.qam("SensorHub", "startListenRotationVector err", th);
        return;
    L16:
        return;
    }

    public static void qam(qam r3) {
        qam = new WeakReference(r3);
    }

    public static void qam(Context r3, SensorEventListener r4, int r5) {
        if (r4 == null) goto L14;
        if (r3 == null) goto L16;
        WeakReference<qam> r6 = qam;     // Catch: Throwable -> L9
        if (r6 == null) goto L15;
        r6.get();     // Catch: Throwable -> L9
        return;
    L15:
        return;
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5wdoTFa7CGQ", "aOsjhgyuQdKC", "SPoshxeQYNSUT9l8jxKlJF78IpgGqGzV", 53);
        no.qam("SensorHub", "startListenAccelerometer error", th);
        return;
    L16:
        return;
    }

    public static void qam(Context r3, long r4) {
        if (r3 != null) goto L4;
        return;
    L4:
        ((Vibrator) r3.getSystemService("vibrator")).vibrate(r4);
    }
}
