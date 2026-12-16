package com.mbridge.msdk.foundation.tools;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.mbsignalcommon.webEnvCheck.WebEnvCheckEntry;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile String f54158a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static String f54159b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f54160c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f54161d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String f54162e = "";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static boolean f54163f = false;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static String f54164g = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static boolean f54165h = false;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static boolean f54166i = false;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54167a;

        a(Context r3) {
            this.f54167a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == true) goto L5;
            return;
        L5:
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() == false) goto L20;
            AdvertisingIdClient.Info r3 = AdvertisingIdClient.getAdvertisingIdInfo(this.f54167a);     // Catch: Throwable -> L8 Exception -> L10
            g.a(r3.getId());     // Catch: Throwable -> L8 Exception -> L10
            g.f54161d = r3.isLimitAdTrackingEnabled() ? 1 : 0;     // Catch: Throwable -> L8 Exception -> L10
            g.a(this.f54167a, r3.getId(), g.f54161d);     // Catch: Throwable -> L8 Exception -> L10
            return;
        L10:
            q0.d("DomainSameDiTool", "GET ADID ERROR TRY TO GET FROM GOOGLE PLAY APP");
            c.b r4 = new c().a(this.f54167a);     // Catch: Exception -> L13
            g.a(r4.a());     // Catch: Exception -> L13
            g.f54161d = r4.b() ? 1 : 0;     // Catch: Exception -> L13
            g.a(this.f54167a, r4.a(), g.f54161d);     // Catch: Exception -> L13
            return;
        L13:
            q0.d("DomainSameDiTool", "GET ADID FROM GOOGLE PLAY APP ERROR");
            return;
        L8:
            th = move-exception;
            q0.b("DomainSameDiTool", th.getMessage());
            return;
        }
    }

    static {
    }

    static /* synthetic */ void a(Context r3, String r4, int r5) {
        b(r3, r4, r5);
    }

    private static void b(Context r3, String r4, int r5) {
    L7:
        e = move-exception;
        q0.b("DomainSameDiTool", e.getMessage());
        return;
    L3:
        if (a1.b(r4) == false) goto L5;
        y0.b(r3, MBridgeConstans.SP_GA_ID, r4);     // Catch: Exception -> L7
    L5:
        y0.b(r3, MBridgeConstans.SP_GA_ID_LIMIT, Integer.valueOf(r5));     // Catch: Exception -> L7
    }

    public static String c() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() == true) goto L6;
        return "";
    L6:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == true) goto L9;
        return "";
    L9:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() == true) goto L16;
        if (TextUtils.isEmpty(f54159b) == false) goto L14;
        return "";
    L14:
        return f54159b;
    L16:
        if (TextUtils.isEmpty(f54159b) == false) goto L22;
        if (f54160c == true) goto L20;
        a(com.mbridge.msdk.foundation.controller.c.n().d());
        f54160c = true;
    L20:
        return "";
    L22:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() == true) goto L29;
        if (f54161d == 0) goto L26;
        return "";
    L26:
        return f54159b;
    L29:
        return f54159b;
    }

    public static String d() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() == true) goto L6;
        return "";
    L6:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == true) goto L9;
        return "";
    L9:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.i() == true) goto L16;
        if (TextUtils.isEmpty(f54158a) == false) goto L14;
        return "";
    L14:
        return f54158a;
    L16:
        if (TextUtils.isEmpty(f54158a) == false) goto L26;
        m0.l();
        if (f54160c == true) goto L21;
        a(com.mbridge.msdk.foundation.controller.c.n().d());
        f54160c = true;
    L21:
        if (TextUtils.isEmpty(f54158a) == false) goto L24;
        return "";
    L24:
        return f54158a;
    L26:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.b.j() == true) goto L33;
        if (f54161d == 0) goto L30;
        return "";
    L30:
        return f54158a;
    L33:
        return f54158a;
    }

    public static String e() {
        if (TextUtils.isEmpty(f54164g) == false) goto L8;
        if (f54163f == true) goto L8;
        b();
    L8:
        return f54164g;
    }

    public static int a() {
        return f54161d;
    }

    public static void a(int r3) {
        f54161d = r3;
    }

    public static void a(Context r3) {
        new Thread(new a(r3)).start();
    }

    public static String b() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.l() == true) goto L6;
        return "";
    L6:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_DEVICE_ID) == true) goto L9;
        return "";
    L9:
        if (f54163f == true) goto L11;
        JSONObject r3 = new JSONObject();     // Catch: Throwable -> L17
        ContentResolver r4 = com.mbridge.msdk.foundation.controller.c.n().d().getContentResolver();     // Catch: Throwable -> L17 Settings.SettingNotFoundException -> L19
        int r5 = Settings.Secure.getInt(r4, "limit_ad_tracking");     // Catch: Throwable -> L17 Settings.SettingNotFoundException -> L19
        String r6 = Settings.Secure.getString(r4, "advertising_id");     // Catch: Throwable -> L17 Settings.SettingNotFoundException -> L19
        r3.put("status", r5);     // Catch: Throwable -> L17 Settings.SettingNotFoundException -> L19
        r3.put("amazonId", r6);     // Catch: Throwable -> L17 Settings.SettingNotFoundException -> L19
        String r7 = r3.toString();     // Catch: Throwable -> L17 Settings.SettingNotFoundException -> L19
        if (TextUtils.isEmpty(r7) == true) goto L23;
        f54164g = r7;     // Catch: Throwable -> L17 Settings.SettingNotFoundException -> L19
        f54162e = k0.b(r7);     // Catch: Throwable -> L17 Settings.SettingNotFoundException -> L19
    L23:
        f54163f = true;
        return f54162e;
    L19:
        e = move-exception;
        q0.b("DomainSameDiTool", e.getMessage());     // Catch: Throwable -> L17
    L17:
        th = move-exception;
        q0.b("DomainSameDiTool", th.getMessage());
        goto L23
    L11:
        return f54162e;
    }

    public static void a(String r3) {
        f54159b = k0.b(r3);
        f54158a = r3;
    }

    public static void c(Context r4) {
        if (r4 != null) goto L9;
        return;
    L9:
        Object r3 = WebEnvCheckEntry.class.newInstance();     // Catch: Exception -> L6
        WebEnvCheckEntry.class.getMethod("check", new Class[]{Context.class}).invoke(r3, new Object[]{r4});     // Catch: Exception -> L6
        return;
    L6:
        e = move-exception;
        e.printStackTrace();
    }

    public static boolean b(Context r4) {
    L16:
        f54165h = false;
    L17:
        f54166i = true;
        return f54165h;
    L4:
        if (f54166i == false) goto L8;
        return f54165h;
    L8:
        if (Build.VERSION.SDK_INT >= 30) goto L10;
        f54165h = true;     // Catch: Exception -> L16
        goto L17
    L10:
        if (r4.getPackageManager().checkPermission(k0.a("DkP3hrKuHoPMH+zwL+fALkK/WQc5x5zH+TcincKNNVfWNVJcVM=="), r4.getPackageName()) != 0) goto L12;
        boolean r5 = true;
    L13:
        f54165h = r5;     // Catch: Exception -> L16
        goto L17
    L12:
        r5 = false;
        goto L13
    }
}
