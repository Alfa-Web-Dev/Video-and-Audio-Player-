package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes3.dex */
public class nih {

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.utils.nih$1, reason: invalid class name */
    static class AnonymousClass1 implements FilenameFilter {
        private final Pattern qam;

        AnonymousClass1() {
            this.qam = Pattern.compile("^cpu[0-9]+$");
        }

        @Override // java.io.FilenameFilter
        public boolean accept(File r3, String r4) {
            return this.qam.matcher(r4).matches();
        }
    }

    public static int lej() {
        return com.bytedance.sdk.openadsdk.core.lej.qam().nf("cpu_max_frequency", 0);
    }

    public static int nf() {
        return com.bytedance.sdk.openadsdk.core.lej.qam().nf("cpu_count", 0);
    }

    public static int qam() {
        return Math.max(Runtime.getRuntime().availableProcessors(), 0);
    }

    public static int sh() {
        return com.bytedance.sdk.openadsdk.core.lej.qam().nf("cpu_min_frequency", 0);
    }

    public static int nf(int r11) {
        int r3 = 0;
        FileReader r4 = null;
        BufferedReader r5 = null;
    L3:
        r11 = r11 - 1;
        if (r11 < 0) goto L47;
        FileReader r7 = new FileReader("/sys/devices/system/cpu/cpu" + r11 + "/cpufreq/cpuinfo_min_freq");     // Catch: Throwable -> L24
        BufferedReader r6 = new BufferedReader(r7);     // Catch: Throwable -> L22
        String r8 = r6.readLine();     // Catch: Throwable -> L15
        if (TextUtils.isEmpty(r8) == true) goto L50;
        int r9 = Integer.parseInt(r8);     // Catch: Throwable -> L15
        if (r9 < r3) goto L14;
        if (r3 != 0) goto L50;
    L14:
        r3 = r9;
    L50:
        r6.close();     // Catch: Exception -> L19
        r7.close();     // Catch: Exception -> L19
    L21:
        r5 = r6;
        r4 = r7;
    L19:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eP44oBe1ZdQ=", "XOs5thOpRM6ObMVYnQ==", 140);
    L15:
        Throwable th = th;
        BufferedReader r10 = r6;
        r4 = r7;
    L60:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eP44oBe1ZdQ=", "XOs5thOpRM6ObMVYnQ==", 130);     // Catch: Throwable -> L37
        com.bytedance.sdk.component.utils.vpf.lej("CpuUtils", th.getMessage());     // Catch: Throwable -> L37
        if (r10 != null) goto L58;
    L32:
        if (r4 == null) goto L36;
        r4.close();     // Catch: Exception -> L30
    L36:
        r5 = r10;
        goto L3
    L58:
        r10.close();     // Catch: Exception -> L30
    L30:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eP44oBe1ZdQ=", "XOs5thOpRM6ObMVYnQ==", 140);
    L37:
        th = move-exception;
        if (r10 != null) goto L54;
    L42:
        if (r4 == null) goto L46;
        r4.close();     // Catch: Exception -> L40
    L40:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eP44oBe1ZdQ=", "XOs5thOpRM6ObMVYnQ==", 140);
    L46:
        throw th;
    L54:
        r10.close();     // Catch: Exception -> L40
    L22:
        th = move-exception;
        BufferedReader r12 = r5;
        th = th;
        r4 = r7;
        r10 = r12;
    L24:
        th = move-exception;
        r10 = r5;
        th = th;
        goto L60
    L47:
        return r3;
    }

    public static int qam(int r11) {
        int r3 = 0;
        FileReader r4 = null;
        BufferedReader r5 = null;
    L3:
        r11 = r11 - 1;
        if (r11 < 0) goto L45;
        FileReader r7 = new FileReader("/sys/devices/system/cpu/cpu" + r11 + "/cpufreq/cpuinfo_max_freq");     // Catch: Throwable -> L22
        BufferedReader r6 = new BufferedReader(r7);     // Catch: Throwable -> L20
        String r8 = r6.readLine();     // Catch: Throwable -> L13
        if (TextUtils.isEmpty(r8) == true) goto L50;
        int r9 = Integer.parseInt(r8);     // Catch: Throwable -> L13
        if (r9 <= r3) goto L50;
        r3 = r9;
    L50:
        r6.close();     // Catch: Exception -> L17
        r7.close();     // Catch: Exception -> L17
    L19:
        r5 = r6;
        r4 = r7;
    L17:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eP44oBe1ZdQ=", "XOs5thOpRMaYbMVYnQ==", 101);
    L13:
        Throwable th = th;
        BufferedReader r10 = r6;
        r4 = r7;
    L54:
        com.bytedance.sdk.openadsdk.gow.lej.qam(th, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eP44oBe1ZdQ=", "XOs5thOpRMaYbMVYnQ==", 91);     // Catch: Throwable -> L35
        com.bytedance.sdk.component.utils.vpf.lej("CpuUtils", th.getMessage());     // Catch: Throwable -> L35
        if (r10 != null) goto L46;
    L30:
        if (r4 == null) goto L34;
        r4.close();     // Catch: Exception -> L28
    L34:
        r5 = r10;
        goto L3
    L46:
        r10.close();     // Catch: Exception -> L28
    L28:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eP44oBe1ZdQ=", "XOs5thOpRMaYbMVYnQ==", 101);
    L35:
        th = move-exception;
        if (r10 != null) goto L56;
    L40:
        if (r4 == null) goto L44;
        r4.close();     // Catch: Exception -> L38
    L38:
        e = move-exception;
        com.bytedance.sdk.openadsdk.gow.lej.qam(e, "WOEg2wGlfcKES9leiV+zLFCgIoUGsmjDk07cE5kFqSRI", "eP44oBe1ZdQ=", "XOs5thOpRMaYbMVYnQ==", 101);
    L44:
        throw th;
    L56:
        r10.close();     // Catch: Exception -> L38
    L20:
        th = move-exception;
        BufferedReader r12 = r5;
        th = th;
        r4 = r7;
        r10 = r12;
    L22:
        th = move-exception;
        r10 = r5;
        th = th;
        goto L54
    L45:
        return r3;
    }
}
