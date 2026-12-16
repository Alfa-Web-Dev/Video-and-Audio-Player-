package com.tiktok.appevents;

import android.app.Application;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.tiktok.TikTokBusinessSdk;
import com.tiktok.util.HttpRequestUtil;
import com.tiktok.util.IOUtils;
import com.tiktok.util.JSON;
import com.tiktok.util.TTLogger;
import com.tiktok.util.TTUtil;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class TTCrashHandler {
    private static final String CRASH_REPORT_FILE = "tt_crash_log";
    private static final int MONITOR_BATCH_MAX = 5;
    private static final int MONITOR_RETRY_LIMIT = 2;
    private static final String TAG = "TTCrashHandler";
    static volatile TTCrashReport crashReport;
    private static final TTLogger ttLogger = null;

    static class TTCrashReport implements Serializable {
        List<Monitor> reports;

        static class Monitor implements Serializable {
            public int attempt;
            public final String monitor;
            public long ts;

            public Monitor(String r3, long r4, int r5) {
                this.monitor = r3;
                this.ts = r4;
                this.attempt = r5;
            }
        }

        TTCrashReport() {
            this.reports = new CopyOnWriteArrayList();
        }

        public void addReport(String r3, long r4, int r6) {
            if (r6 >= 2) goto L6;
            this.reports.add(new Monitor(r3, r4, r6));
            return;
        }
    }

    static {
        ttLogger = new TTLogger(TAG, TikTokBusinessSdk.getLogLevel());
        crashReport = new TTCrashReport();
    }

    public TTCrashHandler() {
    }

    public static void handleCrash(String r3, Throwable r4, int r5) {
        if (r4 != null) goto L4;
        return;
    L4:
        if (TextUtils.isEmpty(r3) == false) goto L6;
        r3 = "";
    L6:
        ttLogger.error(r4, "Error caused by sdk at " + r3 + "\n" + r4.getMessage(), new Object[0]);
        persistException(r4, r5);
    }

    public static void initCrashReporter() {
        TTCrashReport r3 = readFromFile();     // Catch: Throwable -> L13
        if (r3 != null) goto L5;
    L14:
        File r4 = new File(TikTokBusinessSdk.getApplicationContext().getFilesDir(), CRASH_REPORT_FILE);     // Catch: Throwable -> L12
        if (r4.exists() == false) goto L10;
        r4.delete();     // Catch: Throwable -> L12
    L10:
        saveToFile(reportMonitor(crashReport));     // Catch: Throwable -> L13
        crashReport = new TTCrashReport();     // Catch: Throwable -> L13
        return;
    L5:
        if (r3.reports == null) goto L14;
        crashReport.reports.addAll(r3.reports);     // Catch: Throwable -> L13
    }

    public static boolean isTTSDKRelatedException(Throwable r3) {
        if (r3 != null) goto L5;
        return false;
    L5:
        Throwable r4 = null;
    L6:
        if (r3 == null) goto L13;
        if (r3 == r4) goto L13;
        if (isTTSDKRelatedException(r3.getStackTrace()) == true) goto L10;
        r4 = r3;
        r3 = r3.getCause();
        goto L6
    L10:
        return true;
    L13:
        return false;
    }

    private static void persistException(Throwable r5, int r6) {
        JSONObject r3 = null;
        JSONObject r4 = TTRequestBuilder.getHealthMonitorBase();     // Catch: Throwable -> L12
        JSON.putObject(r4, "monitor", TTUtil.getMonitorException(r5, null, r6));     // Catch: Throwable -> L6
        crashReport.addReport(r4.toString(), System.currentTimeMillis(), 0);     // Catch: Throwable -> L6
        saveToFile(crashReport);     // Catch: Throwable -> L6
        crashReport = new TTCrashReport();     // Catch: Throwable -> L6
        return;
    L6:
        r3 = r4;
    L7:
        if (r3 != null) goto L9;
        return;
    L9:
        if (r3.has("monitor") == false) goto L18;
        JSONArray r7 = JSON.buildArr();
        JSON.putArr(r7, r3);
        JSONObject r8 = TTRequestBuilder.getBasePayloadWithTs();
        JSON.putObject(r8, "batch", r7);
        TTRequest.reportMonitorEvent(r8);
        return;
    }

    public static void persistToFile() {
        if (crashReport != null) goto L5;
        return;
    L5:
        if (crashReport.reports.isEmpty() == true) goto L12;
        saveToFile(crashReport);     // Catch: Throwable -> L8
        crashReport = new TTCrashReport();     // Catch: Throwable -> L8
        return;
    L12:
        return;
    }

    private static TTCrashReport readFromFile() {
        Application r3 = TikTokBusinessSdk.getApplicationContext();
        if (r3 != null) goto L14;
        return null;
    L14:
        FileInputStream r4 = r3.openFileInput(CRASH_REPORT_FILE);     // Catch: Throwable -> L10
        TTCrashReport r5 = TTSafeReadObjectUtil.safeReadTTCrashHandler(r4);     // Catch: Throwable -> L13
        IOUtils.close(new Closeable[]{r4});
        return r5;
    L11:
        IOUtils.close(new Closeable[]{r4});
        return null;
    L10:
        r4 = null;
        goto L11
    }

    private static TTCrashReport reportMonitor(@NonNull TTCrashReport r8) {
        List<TTCrashReport.Monitor> r3 = r8.reports;
        if (r3 != null) goto L5;
    L44:
        return r8;
    L5:
        if (r3.isEmpty() == true) goto L44;
        TTCrashReport r4 = new TTCrashReport();
        ArrayList r5 = new ArrayList();     // Catch: Throwable -> L47
        int r6 = 0;
    L9:
        if (r6 >= r8.reports.size()) goto L43;
        int r7 = r6 + 5;
        if (r7 <= r8.reports.size()) goto L15;
        int r9 = r8.reports.size();     // Catch: Throwable -> L46
    L16:
        List<TTCrashReport.Monitor> r10 = r8.reports.subList(r6, r9);     // Catch: Throwable -> L46
        JSONArray r11 = JSON.buildArr();     // Catch: Throwable -> L46
        Iterator<TTCrashReport.Monitor> r12 = r10.iterator();     // Catch: Throwable -> L46
    L18:
        if (r12.hasNext() == false) goto L32;
        String r13 = r12.next().monitor;     // Catch: Throwable -> L45
        if (TextUtils.isEmpty(r13) == true) goto L18;
        if (r5.contains(r13) == true) goto L18;
        r5.add(r13);     // Catch: Throwable -> L45
        JSONObject r14 = JSON.build(r13);     // Catch: Throwable -> L45
        if (r14 == null) goto L18;
        if (r14.length() <= 0) goto L18;
        JSON.putArr(r11, r14);     // Catch: Throwable -> L45
        goto L18
    L32:
        if (r11.length() <= 0) goto L42;
        JSONObject r15 = TTRequestBuilder.getBasePayloadWithTs();     // Catch: Throwable -> L46
        JSON.putObject(r15, "batch", r11);     // Catch: Throwable -> L46
        HttpRequestUtil.HttpResponse r16 = TTRequest.reportMonitorEvent(r15);     // Catch: Throwable -> L46
        if (r16 != null) goto L36;
    L37:
        Iterator<TTCrashReport.Monitor> r17 = r10.iterator();     // Catch: Throwable -> L46
    L39:
        if (r17.hasNext() == false) goto L42;
        TTCrashReport.Monitor r18 = r17.next();     // Catch: Throwable -> L46
        r4.addReport(r18.monitor, System.currentTimeMillis(), r18.attempt + 1);     // Catch: Throwable -> L46
        goto L39
    L36:
        if (r16.isOK() == true) goto L42;
    L15:
        r9 = r7;
    L42:
        r6 = r7;
    L43:
        return r4;
    }

    public static void retryLater(JSONObject r4) {
        if (crashReport == null) goto L9;
        crashReport.addReport(r4.toString(), System.currentTimeMillis(), 0);     // Catch: Throwable -> L6
        return;
    L9:
        return;
    }

    private static void saveToFile(TTCrashReport r6) {
        if (r6 == null) goto L23;
        List<TTCrashReport.Monitor> r3 = r6.reports;
        if (r3 != null) goto L6;
        return;
    L6:
        if (r3.isEmpty() == true) goto L34;
        FileOutputStream r4 = null;
        FileOutputStream r5 = TikTokBusinessSdk.getApplicationContext().openFileOutput(CRASH_REPORT_FILE, 0);     // Catch: Throwable -> L16
        ObjectOutputStream r7 = new ObjectOutputStream(r5);     // Catch: Throwable -> L15
        r7.writeObject(r6);     // Catch: Throwable -> L24
        IOUtils.close(new Closeable[]{r5, r7});
        return;
    L14:
        r4 = r5;
    L25:
        reportMonitor(r6);     // Catch: Throwable -> L20
        IOUtils.close(new Closeable[]{r4, r7});
        return;
    L20:
        th = move-exception;
        IOUtils.close(new Closeable[]{r4, r7});
        throw th;
    L15:
        r7 = null;
    L16:
        r7 = null;
        goto L25
    L34:
        return;
    }

    public static boolean isTTSDKRelatedException(StackTraceElement[] r6) {
        if (r6 != null) goto L5;
    L15:
        return false;
    L5:
        if (r6.length < 1) goto L15;
        int r3 = r6.length;
        int r4 = 0;
    L8:
        if (r4 >= r3) goto L15;
        StackTraceElement r5 = r6[r4];
        if (r5 == null) goto L14;
        if (r5.getClassName().startsWith("com.tiktok") == false) goto L14;
        return true;
    L14:
        r4 = r4 + 1;
        goto L8
    }
}
