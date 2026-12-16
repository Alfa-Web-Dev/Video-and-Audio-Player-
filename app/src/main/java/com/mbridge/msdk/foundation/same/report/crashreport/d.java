package com.mbridge.msdk.foundation.same.report.crashreport;

import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.f;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.foundation.tools.s0;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static long f53961a;

    private static final class a implements com.mbridge.msdk.foundation.same.report.crashreport.a {

        /* JADX INFO: renamed from: com.mbridge.msdk.foundation.same.report.crashreport.d$a$a, reason: collision with other inner class name */
        class RunnableC0260a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ String f53962a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ StackTraceElement[] f53963b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            final /* synthetic */ a f53964c;

            RunnableC0260a(a r3, String r4, StackTraceElement[] r5) {
                this.f53964c = r3;
                this.f53962a = r4;
                this.f53963b = r5;
            }

            @Override // java.lang.Runnable
            public void run() {
                a.b(this.f53962a, this.f53963b);
            }
        }

        public a() {
        }

        static /* synthetic */ void b(String r3, StackTraceElement[] r4) {
            c(r3, r4);
        }

        private static void c(String r3, StackTraceElement[] r4) {
            d.a(r3, r4);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            q0.b("AnrMonitorManager", "handler anr failed", e);
        }

        @Override // com.mbridge.msdk.foundation.same.report.crashreport.a
        public void a() {
        }

        @Override // com.mbridge.msdk.foundation.same.report.crashreport.a
        public void a(String r4, StackTraceElement[] r5) {
            if (MBridgeConstans.DEBUG == false) goto L6;
            q0.a("AnrMonitorManager", "onAnrHappened: " + r4);
        L6:
            if (d.a(r4) == true) goto L9;
            q0.a("AnrMonitorManager", "onAnrHappened: can track false");
            return;
        L9:
            d.a(System.currentTimeMillis());
            com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new RunnableC0260a(this, r4, r5));
        }
    }

    static {
    }

    static /* synthetic */ boolean a(String r3) {
        return b(r3);
    }

    public static String b(StackTraceElement[] r5) {
        if (r5 != null) goto L5;
    L16:
        return "";
    L5:
        if (r5.length == 0) goto L16;
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L17
        int r4 = r5.length;     // Catch: Exception -> L17
        int r6 = 0;
    L8:
        if (r6 >= r4) goto L14;
        StackTraceElement r7 = r5[r6];     // Catch: Exception -> L17
        if (r7 == null) goto L13;
        r3.append(r7.toString());     // Catch: Exception -> L17
        r3.append("\r\n");     // Catch: Exception -> L17
    L13:
        r6 = r6 + 1;     // Catch: Exception -> L17
        goto L8
    L14:
        return r3.toString();
    }

    private static JSONObject c(String r4) throws JSONException {
        JSONObject r3 = b.a(new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date(System.currentTimeMillis())));
        r3.put("crashinfo", r4);
        return r3;
    }

    private static boolean d(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return false;
    L6:
        if (r3.contains(MBridgeConstans.APPLICATION_STACK_COM_ANDROID) == false) goto L8;
        return true;
    L8:
        if (r3.contains("com.google") == false) goto L10;
        return true;
    L10:
        if (r3.contains("java.lang") == false) goto L12;
        return true;
    L12:
        if (r3.contains(MBridgeConstans.APPLICATION_STACK_ANDROID_OS) == false) goto L14;
        return true;
    L14:
        if (r3.contains(MBridgeConstans.APPLICATION_STACK_ANDROID_APP) == true) goto L22;
        return false;
    L22:
        return true;
    }

    static /* synthetic */ long a(long r3) {
        f53961a = r3;
        return r3;
    }

    static /* synthetic */ void a(String r3, StackTraceElement[] r4) throws JSONException {
        b(r3, r4);
    }

    public static String a(StackTraceElement[] r3) {
        if (c(r3) == false) goto L6;
        return "1";
    L6:
        return "0";
    }

    public static boolean c(StackTraceElement[] r6) {
        if (r6 != null) goto L5;
    L28:
        return false;
    L5:
        if (r6.length == 0) goto L28;
        ArrayList r3 = new ArrayList();     // Catch: Exception -> L17
        int r4 = r6.length;     // Catch: Exception -> L17
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L21;
        StackTraceElement r7 = r6[r5];     // Catch: Exception -> L17
        if (r7 == null) goto L19;
        if (TextUtils.isEmpty(r7.toString()) == true) goto L19;
        String r8 = r7.toString();     // Catch: Exception -> L17
        if (d(r8) == true) goto L19;
        r3.add(r8);     // Catch: Exception -> L17
    L19:
        r5 = r5 + 1;     // Catch: Exception -> L17
        goto L8
    L21:
        if (r3.isEmpty() == false) goto L23;
        return false;
    L23:
        return b((String) r3.get(0));
    L17:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L28;
        q0.b("AnrMonitorManager", "isMBridgeFirst exception", e);
        goto L28
    }

    private static int a() {
        int r3 = s0.a().b("anr_check_timeout", 5000);     // Catch: Exception -> L7
        if (r3 > 0) goto L6;
        return 5000;
    L6:
        return r3;
    L7:
        e = move-exception;
        q0.b("AnrMonitorManager", "get anr check timeout failed", e);
        return 5000;
    }

    private static void b(String r3, StackTraceElement[] r4) throws JSONException {
        JSONObject r5 = c(r3);     // Catch: JSONException -> L4
        JSONObject r6 = new JSONObject();     // Catch: JSONException -> L4
        r6.put("exception", r5.toString());     // Catch: JSONException -> L4
        r6.put("crash_first_index_from_mtg", a(r4));     // Catch: JSONException -> L4
        com.mbridge.msdk.tracker.e r7 = new com.mbridge.msdk.tracker.e("m_anr_report");     // Catch: JSONException -> L4
        r7.a(r6);     // Catch: JSONException -> L4
        r7.a(com.mbridge.msdk.foundation.same.report.c.d());     // Catch: JSONException -> L4
        r7.b(0);     // Catch: JSONException -> L4
        r7.a(1);     // Catch: JSONException -> L4
        f.a().b().c(r7);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        q0.b("AnrMonitorManager", "reportANRByEventLibrary anr failed", e);
    }

    public static void c() {
        if (b() == true) goto L11;
        q0.a("AnrMonitorManager", "anr monitor is not available");
        return;
    L11:
        c.a().a(a(), new a()).start();     // Catch: Exception -> L8
        return;
    L8:
        e = move-exception;
        q0.b("AnrMonitorManager", "start anr monitor failed", e);
    }

    private static boolean b(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L17;
        return false;
    L17:
        Iterator<String> r3 = b.a().iterator();     // Catch: Exception -> L16
    L7:
        if (r3.hasNext() == false) goto L15;
        String r5 = r3.next();     // Catch: Exception -> L16
        if (TextUtils.isEmpty(r5) == true) goto L7;
        if (r4.contains(r5) == false) goto L7;
        return true;
    L15:
        return false;
    }

    private static boolean b() {
        return s0.a().a("anr_monitor_available", false);
    L5:
        e = move-exception;
        q0.b("AnrMonitorManager", "get anr monitor available failed", e);
        return false;
    }
}
