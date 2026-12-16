package com.bytedance.sdk.openadsdk.utils;

import android.content.Intent;
import android.content.IntentFilter;
import android.os.SystemClock;
import android.util.Log;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes3.dex */
public class no {
    private static long lej = 0;
    static float nf = 0.0f;
    static int qam = -1;

    public static class qam {
        public final float nf;
        public final int qam;

        public qam(int r3, float r4) {
            this.qam = r3;
            this.nf = r4;
        }
    }

    static {
    }

    private static void qam(Intent r3) {
        if (r3.getIntExtra("status", -1) != 2) goto L5;
        qam = 1;
    L6:
        nf = (r3.getIntExtra("level", -1) * 100) / r3.getIntExtra("scale", -1);
        return;
    L5:
        qam = 0;
        goto L6
    }

    @NonNull
    public static qam qam() {
        if (lej != 0) goto L5;
    L6:
        Intent r3 = com.bytedance.sdk.openadsdk.core.xp.qam().registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        Log.d("BatteryDataWatcher", "obtainCurrentState: registerReceiver result is ".concat(String.valueOf(r3)));
        if (r3 == null) goto L10;
        qam(r3);
        lej = SystemClock.elapsedRealtime();
    L10:
        return new qam(qam, nf);
    L5:
        if ((SystemClock.elapsedRealtime() - lej) <= 60000) goto L10;
        goto L6
    }
}
