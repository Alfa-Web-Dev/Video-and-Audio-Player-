package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.muxer.WebmConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class szh {
    private static volatile int jdl;
    private static final AtomicInteger lej = null;
    private static final Map<qam, Object> nf = null;
    private static volatile int no;
    private static final Object qam = null;
    private static bb qgq;
    private static AtomicBoolean sh;
    private static volatile long wc;
    private static final AtomicBoolean xi = null;

    private static class nf extends BroadcastReceiver {
        private nf() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context r4, Intent r5) {
        L8:
            th = move-exception;
            com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oDkBerZtWLf8NUgALkBl76OpoRt1vCg0/eS4kD", "VOAfkAC5YNGF", 268);
            return;
        L3:
            if (szh.lej().get() <= 0) goto L5;
            boolean r3 = true;
        L6:
            szh.qam(r4, r5, r3, false);     // Catch: Throwable -> L8
            return;
        L5:
            r3 = false;
            goto L6
        }

        /* synthetic */ nf(AnonymousClass1 r3) {
            this();
        }
    }

    public interface qam {
        void qam(Context r3, Intent r4, boolean r5, int r6);
    }

    static {
        qam = new Object();
        nf = new ConcurrentHashMap();
        lej = new AtomicInteger();
        sh = new AtomicBoolean(false);
        jdl = -1;
        wc = 0;
        no = ExoPlayer.DEFAULT_STUCK_PLAYING_NOT_ENDING_TIMEOUT_MS;
        qgq = null;
        xi = new AtomicBoolean(false);
    }

    static /* synthetic */ AtomicInteger lej() {
        return lej;
    }

    static /* synthetic */ int nf() {
        return jdl;
    }

    static /* synthetic */ int qam(int r3) {
        jdl = r3;
        return r3;
    }

    private static int lej(Context r6) {
        NetworkInfo r3 = ((ConnectivityManager) r6.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Throwable -> L25
        if (r3 != null) goto L6;
        return 0;
    L6:
        if (r3.isAvailable() == false) goto L46;
        int r4 = r3.getType();     // Catch: Throwable -> L25
        if (r4 == 0) goto L14;
        if (r4 == 1) goto L12;
        return 1;
    L12:
        return 4;
    L14:
        TelephonyManager r5 = (TelephonyManager) r6.getSystemService("phone");     // Catch: Throwable -> L25
        switch(r3.getSubtype()) {
            case 1: goto L38;
            case 2: goto L38;
            case 3: goto L37;
            case 4: goto L38;
            case 5: goto L37;
            case 6: goto L37;
            case 7: goto L38;
            case 8: goto L37;
            case 9: goto L37;
            case 10: goto L37;
            case 11: goto L38;
            case 12: goto L37;
            case 13: goto L30;
            case 14: goto L37;
            case 15: goto L37;
            case 16: goto L38;
            case 17: goto L37;
            case 18: goto L30;
            case 19: goto L30;
            case 20: goto L29;
            default: goto L16;
        };     // Catch: Throwable -> L25
    L16:
        String r7 = r3.getSubtypeName();     // Catch: Throwable -> L25
        if (TextUtils.isEmpty(r7) == false) goto L19;
    L28:
        return 1;
    L19:
        if (r7.equalsIgnoreCase("TD-SCDMA") == false) goto L21;
    L27:
        return 3;
    L21:
        if (r7.equalsIgnoreCase("WCDMA") == true) goto L27;
        if (r7.equalsIgnoreCase("CDMA2000") == false) goto L28;
    L29:
        return 6;
    L30:
        bb r8 = qgq;     // Catch: Throwable -> L25
        if (r8 != null) goto L33;
        return 5;
    L33:
        if (r8.qam(r6, r5) == false) goto L45;
        return 6;
    L45:
        return 5;
    L37:
        return 3;
    L38:
        return 2;
    L46:
        return 0;
    L25:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oDkBerZtWLf8NUgAI=", "XOs5uwaofsiSQeNEnBQ=", Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE);
        return 1;
    }

    private static void nf(final Context r3, final Intent r4, final boolean r5, final boolean r6) {
        if (r5 == true) goto L8;
        if (r6 == false) goto L8;
        jdl = 0;
        return;
    L8:
        if (xi.compareAndSet(false, true) == false) goto L11;
        com.bytedance.sdk.component.xi.qam.qam(new AnonymousClass1(r6, r3, r5, r4));
        return;
    }

    static /* synthetic */ int qam(Context r3) {
        return nf(r3);
    }

    static /* synthetic */ AtomicBoolean qam() {
        return xi;
    }

    static /* synthetic */ void qam(Context r3, Intent r4, int r5, boolean r6) {
        nf(r3, r4, r5, r6);
    }

    private static void nf(Context r6, Intent r7, int r8, boolean r9) {
        Map<qam, Object> r3 = nf;
        if (r3 != null) goto L5;
        return;
    L5:
        if (r3.size() <= 0) goto L26;
        Iterator<qam> r4 = r3.keySet().iterator();
    L9:
        if (r4.hasNext() == false) goto L27;
        qam r5 = r4.next();
        if (r5 == null) goto L9;
        r5.qam(r6, r7, !r9, r8);     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oDkBerZtWLf8NUgAI=", "X+EOlA+wS8aDQQ==", 128);
        goto L9
    L27:
        return;
    }

    static /* synthetic */ void qam(Context r3, Intent r4, boolean r5, boolean r6) {
        nf(r3, r4, r5, r6);
    }

    public static int qam(Context r4, long r5) {
        long r3 = SystemClock.elapsedRealtime();
        if ((wc + r5) > r3) goto L7;
        return nf(r4);
    L7:
        if (jdl != (-1)) goto L11;
        return nf(r4);
    L11:
        if ((r3 - wc) < no) goto L14;
        nf(r4, null, false, false);
    L14:
        return jdl;
    }

    private static int nf(Context r3) {
        jdl = lej(r3);
        wc = SystemClock.elapsedRealtime();
        return jdl;
    }

    public static void qam(qam r4, Context r5) {
        if (r4 != null) goto L5;
        return;
    L5:
        if (sh.get() == false) goto L12;
    L10:
        Map<qam, Object> r6 = nf;
        r6.put(r4, qam);
        lej.set(r6.size());
        return;
    L12:
        IntentFilter r3 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");     // Catch: Throwable -> L8
        r5.registerReceiver(new nf(null), r3);     // Catch: Throwable -> L8
        sh.set(true);     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgLpoOrGbJhUTDE5kFqSRI", "b9oDkBerZtWLf8NUgAI=", "SesqnBCobNWuT8NKgwOrBVTgJIEMrg==", WebmConstants.MkvEbmlElement.TIMESTAMP);
        goto L10
    }

    public static void qam(qam r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        Map<qam, Object> r4 = nf;
        r4.remove(r3);
        lej.set(r4.size());
    }
}
