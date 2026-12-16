package com.bytedance.sdk.openadsdk.utils;

import android.content.res.Configuration;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes3.dex */
public class ssv {
    private static String lej = null;
    private static String nf = null;
    private static String qam = null;
    private static volatile boolean sh = true;

    public static class qam extends com.bytedance.sdk.component.xi.nf.lej {
        private static final AtomicLong nf = null;
        public static AtomicBoolean qam;

        static {
            qam = new AtomicBoolean(false);
            nf = new AtomicLong(0);
        }

        public qam(String r3, int r4) {
            super(r3, r4);
        }

        public static void qam() {
            if (qam.get() == true) goto L9;
            long r3 = System.currentTimeMillis();
            AtomicLong r4 = nf;
            if ((r3 - r4.get()) < 600000) goto L10;
            r4.set(r3);
            il.lej(new qam("UpdateSimStatusTask", 5));
            return;
        L10:
            return;
        }

        @Override // java.lang.Runnable
        public void run() {
            qam.set(true);
            ssv.sh();
            qam.set(false);
        }
    }

    static {
    }

    private static void jdl() {
        if (com.bytedance.sdk.openadsdk.core.xp.qam() == null) goto L73;
        sh = true;
        TelephonyManager r4 = (TelephonyManager) com.bytedance.sdk.openadsdk.core.xp.qam().getSystemService("phone");     // Catch: Throwable -> L36
        int r6 = r4.getSimState();     // Catch: Throwable -> L13
        if (r6 == 0) goto L15;
        if (r6 != 1) goto L67;
        sh = false;     // Catch: Throwable -> L13
    L67:
    L19:
        String r3 = null;
        String r7 = r4.getSimOperatorName();     // Catch: Throwable -> L22
    L70:
        String r8 = r4.getNetworkOperator();     // Catch: Throwable -> L28
    L31:
        if (r8 != null) goto L34;
    L65:
        r8 = r4.getSimOperator();     // Catch: Throwable -> L40
    L44:
        if (TextUtils.isEmpty(r8) == false) goto L46;
    L48:
        String r5 = null;
    L50:
        if (TextUtils.isEmpty(r7) == true) goto L53;
        qam = r7;     // Catch: Throwable -> L36
    L53:
        if (TextUtils.isEmpty(r3) == true) goto L56;
        nf = r3;     // Catch: Throwable -> L36
    L56:
        if (TextUtils.isEmpty(r5) == true) goto L72;
        lej = r5;     // Catch: Throwable -> L36
        return;
    L72:
        return;
    L46:
        if (r8.length() <= 4) goto L48;
        String r9 = r8.substring(0, 3);     // Catch: Throwable -> L36
        r5 = r8.substring(3);     // Catch: Throwable -> L36
        r3 = r9;
    L40:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 67);     // Catch: Throwable -> L36
        goto L44
    L34:
        if (r8.length() >= 5) goto L44;
    L28:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 61);     // Catch: Throwable -> L36
        r8 = null;
    L22:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 55);     // Catch: Throwable -> L36
        r7 = null;
        goto L70
    L15:
        sh = false;     // Catch: Throwable -> L13
    L13:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 48);     // Catch: Throwable -> L36
        com.bytedance.sdk.component.utils.vpf.lej("SimUtils", th.getMessage());     // Catch: Throwable -> L36
    L36:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "UuAkgQ==", 87);
        return;
    }

    public static String lej() {
        qam.qam();
        return lej;
    }

    public static String nf() {
        qam.qam();     // Catch: Throwable -> L9
        if (sh == true) goto L14;
        StringBuilder r3 = new StringBuilder("getMCC");     // Catch: Throwable -> L9
        if (sh == false) goto L11;
        String r4 = "Have SIM card";
    L12:
        r3.append(r4);     // Catch: Throwable -> L9
        com.bytedance.sdk.component.utils.vpf.lej("MCC", r3.toString());     // Catch: Throwable -> L9
        return null;
    L11:
        r4 = "No SIM card, MCC returns null";
        goto L12
    L14:
        Configuration r5 = com.bytedance.sdk.openadsdk.core.xp.qam().getResources().getConfiguration();     // Catch: Throwable -> L9
        int r6 = r5.mcc;     // Catch: Throwable -> L9
        if (r6 == 0) goto L17;
        String r7 = String.valueOf(r6);     // Catch: Throwable -> L9
    L18:
        com.bytedance.sdk.component.utils.vpf.lej("MCC", "config=" + r5.mcc + ",sMCC=" + nf);     // Catch: Throwable -> L9
        return r7;
    L17:
        r7 = nf;     // Catch: Throwable -> L9
    L9:
        th = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "aOcgoBe1ZdQ=", "XOs5uCCf", 110);
        com.bytedance.sdk.component.utils.vpf.lej("SimUtils", th.getMessage());
        return null;
    }

    public static String qam() {
        qam.qam();
        return qam;
    }

    static /* synthetic */ void sh() {
        jdl();
    }
}
