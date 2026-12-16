package com.mbridge.msdk.foundation.tools;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.media.AudioManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.MBConfiguration;
import java.lang.reflect.Constructor;
import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes5.dex */
public class m0 extends v {
    private static int A = 0;
    private static String B = "";
    private static Object C = null;
    private static int D = 0;
    private static int E = 0;
    private static long F = -1;
    private static long G = -1;
    private static String H = "";
    private static String I = "";
    private static String J = "";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static String f54187j = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static String f54188k = "";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static int f54189l = -1;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static String f54190m = "";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static int f54191n = -1;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static int f54192o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static String f54193p = "";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static int f54194q = -1;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static String f54195r = "";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static String f54196s = "";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static volatile int f54197t = -1;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private static String f54198u = "";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static String f54199v = "";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static int f54200w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static String f54201x = "";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static String f54202y = "";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private static int f54203z = -1;

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54204a;

        a(Context r3) {
            this.f54204a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.c(this.f54204a);
        }
    }

    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54205a;

        b(Context r3) {
            this.f54205a = r3;
        }

        @Override // java.lang.Runnable
        public void run() {
            String r3 = WebSettings.getDefaultUserAgent(this.f54205a);     // Catch: Throwable -> L4
        L14:
        L11:
            th = move-exception;
            th.printStackTrace();
            return;
        L6:
            if (TextUtils.isEmpty(r3) == false) goto L8;
            return;
        L8:
            if (r3.equals(m0.f()) == true) goto L19;
            m0.b(r3);     // Catch: Throwable -> L11
            m0.f(this.f54205a);     // Catch: Throwable -> L11
            return;
        L19:
            return;
        L4:
            r3 = null;
            goto L14
        }
    }

    class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Context f54206a;

        c(Context r3) {
            this.f54206a = r3;
        }

        @Override // java.lang.Runnable
        @SuppressLint({"MissingPermission"})
        public void run() {
            ConnectivityManager r3 = (ConnectivityManager) this.f54206a.getSystemService("connectivity");     // Catch: Exception -> L22
            if (r3 != null) goto L7;
            return;
        L7:
            if (com.mbridge.msdk.foundation.same.a.f53782z == false) goto L26;
            NetworkInfo r4 = r3.getActiveNetworkInfo();     // Catch: Exception -> L22
            if (r4 != null) goto L13;
            m0.b(0);     // Catch: Exception -> L22
            return;
        L13:
            if (r4.getType() != 1) goto L16;
            m0.b(9);     // Catch: Exception -> L22
            return;
        L16:
            TelephonyManager r5 = (TelephonyManager) this.f54206a.getSystemService("phone");     // Catch: Exception -> L22
            if (r5 != null) goto L20;
            m0.b(0);     // Catch: Exception -> L22
            return;
        L20:
            m0.b(m0.c(r5.getNetworkType()));     // Catch: Exception -> L22
            return;
        L26:
            return;
        L22:
            m0.b(0);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            m0.c(TimeZone.getDefault().getDisplayName(false, 0, Locale.ENGLISH));     // Catch: Throwable -> L4
            return;
        L4:
            th = move-exception;
            th.printStackTrace();
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.mbridge.msdk.util.c.a();     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            q0.b("SameDiTool", e.getMessage());
        }
    }

    class f implements Runnable {
        f() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Throwable -> L6
            if (r3 == null) goto L8;
            ActivityManager r4 = (ActivityManager) r3.getSystemService("activity");     // Catch: Throwable -> L6
            ActivityManager.MemoryInfo r5 = new ActivityManager.MemoryInfo();     // Catch: Throwable -> L6
            r4.getMemoryInfo(r5);     // Catch: Throwable -> L6
            m0.a(r5.totalMem);     // Catch: Throwable -> L6
            m0.b(r5.availMem);     // Catch: Throwable -> L6
            return;
        L8:
            return;
        L6:
            th = move-exception;
            q0.b("SameDiTool", th.getMessage());
        }
    }

    static {
    }

    private static void A(Context r3) {
        new Thread(new b(r3)).start();     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
    }

    public static int B() {
    L11:
        e = move-exception;
        q0.b("SameDiTool", e.getMessage());
        return 0;
    L4:
        if (v0.i() == false) goto L7;
        return 1;
    L7:
        if (v0.j() == false) goto L16;
        return 2;
    L16:
        return 0;
    }

    public static int C() {
        return f54203z;
    }

    public static void D(Context r3) {
        v.e(r3);     // Catch: Throwable -> L4
        p();     // Catch: Throwable -> L4
        r();     // Catch: Throwable -> L4
        t(r3);     // Catch: Throwable -> L4
        C(r3);     // Catch: Throwable -> L4
        B(r3);     // Catch: Throwable -> L4
        G(r3);     // Catch: Throwable -> L4
        o();     // Catch: Throwable -> L4
        t();     // Catch: Throwable -> L4
        p(r3);     // Catch: Throwable -> L4
        y();     // Catch: Throwable -> L4
        com.mbridge.msdk.foundation.same.a.B = false;     // Catch: Throwable -> L4
        com.mbridge.msdk.foundation.same.a.f53782z = v0.b("android.permission.ACCESS_NETWORK_STATE", r3);     // Catch: Throwable -> L4
        x(r3);     // Catch: Throwable -> L4
        m();     // Catch: Throwable -> L4
        g.b();     // Catch: Throwable -> L4
        g();     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
    }

    public static int E() {
        return f54194q;
    }

    public static boolean F(Context r3) {
        if ((r3.getResources().getConfiguration().screenLayout & 15) < 3) goto L6;
        return true;
    L6:
        return false;
    }

    public static int G(Context r3) {
        if (r3 != null) goto L5;
    L13:
        return 1;
    L5:
        if (r3.getResources() == null) goto L13;
        Configuration r4 = r3.getResources().getConfiguration();
        if (r4 != null) goto L11;
        return 1;
    L11:
        if (r4.orientation != 2) goto L13;
        return 2;
    }

    private static void H() {
        String r3 = Build.VERSION.RELEASE;
        String r4 = o();
        String r5 = Build.DISPLAY;
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L11:
        f54202y = "Mozilla/5.0 (Linux; Android 4.0.4; Galaxy Nexus Build/IMM76B) AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
        return;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L11;
        StringBuilder r6 = new StringBuilder();
        r6.append("Mozilla/5.0 (Linux; Android ");
        r6.append(r3);
        r6.append("; ");
        r6.append(r4);
        r6.append(" Build/");
        if (TextUtils.isEmpty(r5) == false) goto L9;
        r5 = "";
    L9:
        r6.append(r5);
        r6.append(") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19");
        f54202y = r6.toString();
    }

    static /* synthetic */ long a(long r3) {
        G = r3;
        return r3;
    }

    static /* synthetic */ String b(String r3) {
        f54202y = r3;
        return r3;
    }

    public static int c(int r3) {
        switch(r3) {
            case 1: goto L11;
            case 2: goto L11;
            case 3: goto L9;
            case 4: goto L11;
            case 5: goto L9;
            case 6: goto L9;
            case 7: goto L11;
            case 8: goto L9;
            case 9: goto L9;
            case 10: goto L9;
            case 11: goto L11;
            case 12: goto L9;
            case 13: goto L7;
            case 14: goto L9;
            case 15: goto L9;
            case 16: goto L11;
            case 17: goto L9;
            case 18: goto L7;
            case 19: goto L7;
            case 20: goto L5;
            default: goto L3;
        };
    L3:
        return 0;
    L5:
        return 5;
    L7:
        return 4;
    L9:
        return 3;
    L11:
        return 2;
    }

    public static Object d(String r3) {
        if (C != null) goto L6;
        C = v0.g(r3);
    L6:
        return C;
    }

    public static int e(String r3) {
        if (E != 0) goto L6;
        E = v0.f(r3);
    L6:
        return E;
    }

    static /* synthetic */ String f() {
        return f54202y;
    }

    public static void g(Context r3) {
        c r4 = new c(r3);     // Catch: Throwable -> L6
        if (com.mbridge.msdk.foundation.same.threadpool.a.d().getActiveCount() >= 1) goto L11;
        com.mbridge.msdk.foundation.same.threadpool.a.d().execute(r4);     // Catch: Throwable -> L6
        return;
    L11:
        return;
    L6:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
    }

    public static void h(Context r3) {
        if (r3 != null) goto L13;
        return;
    L13:
    L10:
        e = move-exception;
        q0.b("SameDiTool", "", e);
        return;
    L5:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L8;
        g.c(r3);     // Catch: Exception -> L10
        return;
    L8:
        new Handler(r3.getMainLooper()).post(new a(r3));     // Catch: Exception -> L10
    }

    public static String i() {
        if (TextUtils.isEmpty(f54202y) == false) goto L6;
        l(com.mbridge.msdk.foundation.controller.c.n().d());
    L6:
        return f54202y;
    }

    public static String j() {
        com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA);
        return "";
    }

    public static String k(Context r4) {
    L11:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
        return "-1";
    L4:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) == true) goto L6;
        return "-1";
    L6:
        if (r4 != null) goto L8;
        return "-1";
    L8:
        AudioManager r5 = (AudioManager) r4.getApplicationContext().getSystemService("audio");     // Catch: Throwable -> L11
        int r3 = -1;
        if (r5 == null) goto L13;
        int r6 = r5.getStreamMaxVolume(3);     // Catch: Throwable -> L11
    L14:
        if (r5 == null) goto L16;
        r3 = r5.getStreamVolume(3);     // Catch: Throwable -> L11
    L16:
        String r7 = new DecimalFormat("0.0").format(r3 / r6);     // Catch: Throwable -> L11
        if (TextUtils.isEmpty(r7) == false) goto L19;
        return "-1";
    L19:
        return r7;
    L13:
        r6 = -1;
        goto L14
    }

    public static String l(Context r4) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L5;
        return null;
    L5:
        i(r4);
    L25:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage(), th);
    L37:
        H(r4);
        return f54202y;
    L7:
        if (Looper.myLooper() != Looper.getMainLooper()) goto L32;
        if (MBridgeConstans.DNT_GUA_ON_UI == true) goto L32;
        if (TextUtils.isEmpty(f54202y) == true) goto L44;
        A(r4);     // Catch: Throwable -> L25
        goto L37
    L44:
        f54202y = WebSettings.getDefaultUserAgent(r4);     // Catch: Throwable -> L39
    L14:
        if (TextUtils.isEmpty(f54202y) == false) goto L37;
        Constructor r3 = WebSettings.class.getDeclaredConstructor(new Class[]{Context.class, WebView.class});     // Catch: Throwable -> L17
        r3.setAccessible(true);     // Catch: Throwable -> L17
        f54202y = ((WebSettings) r3.newInstance(new Object[]{r4, null})).getUserAgentString();     // Catch: Throwable -> L17
        r3.setAccessible(false);     // Catch: Throwable -> L17
    L20:
        if (TextUtils.isEmpty(f54202y) == false) goto L28;
        f54202y = new WebView(r4).getSettings().getUserAgentString();     // Catch: Throwable -> L23
    L23:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L25
    L28:
        if (TextUtils.isEmpty(f54202y) == false) goto L37;
        H();     // Catch: Throwable -> L25
    L17:
        th = move-exception;
        th.printStackTrace();     // Catch: Throwable -> L25
    L32:
        if (TextUtils.isEmpty(f54202y) == false) goto L34;
        H();     // Catch: Throwable -> L25
    L34:
        A(r4);     // Catch: Throwable -> L25
        goto L37
    }

    public static int m(Context r4) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L5;
        return 0;
    L5:
        if (r4 != null) goto L17;
        return 0;
    L17:
        DisplayMetrics r3 = r4.getResources().getDisplayMetrics();     // Catch: Exception -> L11
        HashMap r5 = v(r4);     // Catch: Exception -> L11
        if (r5.get("height") != null) goto L14;
        return r3.heightPixels;
    L14:
        return ((Integer) r5.get("height")).intValue();
    L11:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static int n(Context r4) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L5;
        return 0;
    L5:
        if (r4 != null) goto L17;
        return 0;
    L17:
        DisplayMetrics r3 = r4.getResources().getDisplayMetrics();     // Catch: Exception -> L11
        HashMap r5 = v(r4);     // Catch: Exception -> L11
        if (r5.get("width") != null) goto L14;
        return r3.widthPixels;
    L14:
        return ((Integer) r5.get("width")).intValue();
    L11:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static String o() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L7;
        return "";
    L7:
        return Build.MODEL;
    }

    public static String p(Context r3) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L7;
        return "";
    L7:
        if (TextUtils.isEmpty(f54193p) == false) goto L26;
        if (r3 != null) goto L27;
        return "en-US";
    L27:
    L21:
        th = move-exception;
        q0.a("SameDiTool", th.getMessage());
        f54193p = "en-US";
        goto L26
    L12:
        if (r3.getResources() != null) goto L14;
    L23:
        return "en-US";
    L14:
        if (r3.getResources().getConfiguration() == null) goto L23;
        Locale r4 = r3.getResources().getConfiguration().locale;     // Catch: Throwable -> L21
        if (r4 != null) goto L19;
        return "en-US";
    L19:
        String r5 = r4.toLanguageTag();     // Catch: Throwable -> L21
        f54193p = r5;     // Catch: Throwable -> L21
        return r5;
    L26:
        return f54193p;
    }

    public static String q(Context r3) {
    L10:
        e = move-exception;
        e.printStackTrace();
        f54195r = "";
    L19:
        return f54195r;
    L4:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L6;
        f54195r = "";     // Catch: Exception -> L10
        goto L19
    L6:
        if (TextUtils.isEmpty(f54195r) == false) goto L19;
        if (r3 != null) goto L12;
        f54195r = "";     // Catch: Exception -> L10
        return "";
    L12:
        String r4 = ((TelephonyManager) r3.getSystemService("phone")).getSimOperator();     // Catch: Exception -> L10
        if (v0.j(r4) == false) goto L19;
        f54195r = r4.substring(0, Math.min(3, r4.length()));     // Catch: Exception -> L10
        goto L19
    }

    public static String r(Context r3) {
    L10:
        e = move-exception;
        e.printStackTrace();
        f54196s = "";
    L19:
        return f54196s;
    L4:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L6;
        f54196s = "";     // Catch: Exception -> L10
        goto L19
    L6:
        if (TextUtils.isEmpty(f54196s) == false) goto L19;
        if (r3 != null) goto L12;
        f54196s = "";     // Catch: Exception -> L10
        return f54195r;
    L12:
        String r4 = ((TelephonyManager) r3.getSystemService("phone")).getSimOperator();     // Catch: Exception -> L10
        if (v0.j(r4) == false) goto L19;
        f54196s = r4.substring(Math.min(3, r4.length()));     // Catch: Exception -> L10
        goto L19
    }

    @SuppressLint({"MissingPermission"})
    public static int s(Context r3) {
        Context r4 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Exception -> L7
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == false) goto L6;
        if (r4 != null) goto L13;
        return f54197t;
    L13:
        if (f54197t == (-1)) goto L16;
        g(r4);     // Catch: Exception -> L7
        return f54197t;
    L16:
        f54197t = 0;     // Catch: Exception -> L7
        return f54197t;
    L6:
        return f54197t;
    L7:
        e = move-exception;
        q0.b("SameDiTool", e.getMessage(), e);
        f54197t = 0;
        return f54197t;
    }

    public static String t(Context r3) {
        if (r3 == null) goto L4;
    L11:
        e = move-exception;
        e.printStackTrace();
        return "";
    L6:
        if (TextUtils.isEmpty(f54199v) == false) goto L10;
        String r4 = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).packageName;     // Catch: Exception -> L11
        f54199v = r4;     // Catch: Exception -> L11
        return r4;
    L10:
        return f54199v;
    L4:
        return f54199v;
    }

    public static String u() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L7;
        return "";
    L7:
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static HashMap v(Context r3) {
        HashMap r4 = new HashMap();
        if (r3 != null) goto L10;
        return r4;
    L10:
        Display r5 = ((WindowManager) r3.getSystemService("window")).getDefaultDisplay();     // Catch: Exception -> L7
        DisplayMetrics r6 = new DisplayMetrics();     // Catch: Exception -> L7
        r5.getRealMetrics(r6);     // Catch: Exception -> L7
        r4.put("height", Integer.valueOf(r6.heightPixels));     // Catch: Exception -> L7
        r4.put("width", Integer.valueOf(r6.widthPixels));     // Catch: Exception -> L7
        return r4;
    L7:
        e = move-exception;
        q0.b("SameDiTool", e.getMessage(), e);
        return r4;
    }

    public static String w() {
    L14:
        e = move-exception;
        q0.b("SameDiTool", e.getMessage());
    L17:
        return I;
    L4:
        if (TextUtils.isEmpty(I) == false) goto L17;
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();     // Catch: Exception -> L14
        long r4 = l0.a();     // Catch: Exception -> L14
        String r5 = j(r3);     // Catch: Exception -> L14
        JSONObject r6 = new JSONObject();     // Catch: Exception -> L14
        r6.put("1", r5);     // Catch: Exception -> L8
        r6.put("2", String.valueOf(G));     // Catch: Exception -> L8
        r6.put(ExifInterface.GPS_MEASUREMENT_3D, String.valueOf(r4));     // Catch: Exception -> L8
        r6.put("4", "");     // Catch: Exception -> L8
        r6.put(CampaignEx.CLICKMODE_ON, "");     // Catch: Exception -> L8
    L10:
        String r7 = com.mbridge.msdk.foundation.tools.a.b(r6.toString());     // Catch: Exception -> L14
        I = r7;     // Catch: Exception -> L14
        if (r7 != null) goto L17;
        I = "";     // Catch: Exception -> L14
        goto L17
    L8:
        e = move-exception;
        q0.b("SameDiTool", e.getMessage());     // Catch: Exception -> L14
        goto L10
    }

    public static int x() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L6;
        return 0;
    L6:
        long r3 = G;
        if (r3 > 0) goto L9;
        return -1;
    L9:
        return Long.valueOf((r3 / 1000) / 1000).intValue();
    }

    public static String y(Context r3) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L5;
        return "";
    L5:
        if (r3 != null) goto L16;
        return "";
    L16:
        return Settings.System.getString(r3.getContentResolver(), "time_12_24");
    L11:
        e = move-exception;
        q0.b("SameDiTool", e.getMessage(), e);
    L15:
        return "";
    L9:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage(), th);
        goto L15
    }

    public static String z(Context r3) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L5;
        return "";
    L5:
        if (r3 != null) goto L8;
        return "";
    L8:
        return String.valueOf(G);
    }

    public static String C(Context r3) {
        if (r3 == null) goto L4;
    L11:
        e = move-exception;
        e.printStackTrace();
        return "";
    L6:
        if (TextUtils.isEmpty(B) == false) goto L10;
        String r4 = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionName;     // Catch: Exception -> L11
        B = r4;     // Catch: Exception -> L11
        return r4;
    L10:
        return B;
    L4:
        return B;
    }

    public static int E(Context r3) {
        if (f54189l != (-1)) goto L6;
        f54189l = v0.c(r3, "com.tencent.mm") ? 1 : 0;
    L6:
        return f54189l;
    }

    public static int F() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L6;
        return -1;
    L6:
        String r3 = Build.FINGERPRINT;
        if (r3.startsWith("generic") == false) goto L9;
    L34:
        return 1;
    L9:
        if (r3.startsWith("unknown") == true) goto L34;
        String r4 = Build.MODEL;
        if (r4.contains("google_sdk") == true) goto L34;
        if (r4.contains("Emulator") == true) goto L34;
        if (r4.contains("Android SDK built for x86") == true) goto L34;
        if (Build.MANUFACTURER.contains("Genymotion") == true) goto L34;
        if (Build.BRAND.startsWith("generic") == false) goto L23;
        if (Build.DEVICE.startsWith("generic") == true) goto L34;
    L23:
        if ("google_sdk".equals(Build.PRODUCT) == true) goto L34;
        String r5 = Build.HARDWARE;
        if (r5.equals("goldfish") == true) goto L34;
        if (r5.equals("vbox86") == true) goto L34;
        if (r5.contains("qemu") == true) goto L34;
        return 0;
    }

    public static String a(Context r3, int r4) {
        if (r4 != 0) goto L5;
    L16:
        return "";
    L5:
        if (r4 == 9) goto L16;
    L14:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage(), th);
        goto L16
    L8:
        if (com.mbridge.msdk.foundation.same.a.f53782z == false) goto L16;
        TelephonyManager r5 = (TelephonyManager) r3.getSystemService("phone");     // Catch: Throwable -> L14
        if (r5 != null) goto L12;
        return "";
    L12:
        return String.valueOf(r5.getNetworkType());
    }

    static /* synthetic */ int b(int r3) {
        f54197t = r3;
        return r3;
    }

    static /* synthetic */ String c(String r3) {
        f54201x = r3;
        return r3;
    }

    static /* synthetic */ void f(Context r3) {
        H(r3);
    }

    static /* synthetic */ long b(long r3) {
        F = r3;
        return r3;
    }

    public static void f(String r3) {
        J = r3;
    }

    public static String j(Context r3) {
    L8:
        e = move-exception;
        e.printStackTrace();
        f54188k = "";
    L14:
        return f54188k;
    L4:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L6;
        f54188k = "";     // Catch: Exception -> L8
    L15:
        goto L14
    L6:
        if (TextUtils.isEmpty(f54188k) == false) goto L15;
        f54188k = ((TelephonyManager) r3.getSystemService("phone")).getSimOperatorName();     // Catch: Exception -> L8
        goto L15
    }

    public static String z() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L7;
        return "";
    L7:
        if (TextUtils.isEmpty(H) == false) goto L12;
        long r3 = G;
        if (r3 <= 0) goto L12;
        H = Math.ceil(Float.valueOf(r3 / 1.0737418E9f).doubleValue()) + "GB";
    L12:
        return H;
    }

    public static int A() {
    L8:
        e = move-exception;
        f54192o = 0;
        q0.b("SameDiTool", e.getMessage());
    L18:
        return f54192o;
    L4:
        if (s0.a().a("v_a_d_p", false) == true) goto L6;
        return 0;
    L6:
        if (v0.i() == false) goto L11;
        f54192o = 1;     // Catch: Exception -> L8
    L19:
        goto L18
    L11:
        if (v0.j() == false) goto L13;
        f54192o = 2;     // Catch: Exception -> L8
        goto L19
    L13:
        f54192o = 0;     // Catch: Exception -> L8
        goto L19
    }

    public static int B(Context r3) {
        if (r3 == null) goto L4;
        int r4 = A;
        if (r4 == 0) goto L13;
        return r4;
    L13:
        int r5 = r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionCode;     // Catch: Exception -> L9
        A = r5;     // Catch: Exception -> L9
        return r5;
    L9:
        e = move-exception;
        e.printStackTrace();
        return -1;
    L4:
        return A;
    }

    public static int G() {
        if (f54191n != (-1)) goto L6;
        f54191n = v0.g() ? 1 : 0;
    L6:
        return f54191n;
    }

    public static void d(int r3) {
        f54194q = r3;
    }

    private static void i(Context r3) {
        if (TextUtils.isEmpty(f54202y) == false) goto L11;
        f54202y = y0.a(r3, "mbridge_ua", "").toString();     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage(), th);
        return;
    }

    public static float o(Context r3) {
    L12:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
    L14:
        return -1.0f;
    L4:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) == true) goto L6;
        return -1.0f;
    L6:
        if (r3 != null) goto L8;
        return -1.0f;
    L8:
        Resources r4 = r3.getResources();     // Catch: Throwable -> L12
        if (r4 == null) goto L14;
        return r4.getConfiguration().fontScale;
    }

    public static int u(Context r3) {
    L10:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
        return -1;
    L4:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) == true) goto L6;
        return -1;
    L6:
        if (r3 != null) goto L8;
        return -1;
    L8:
        return ((PowerManager) r3.getSystemService("power")).isPowerSaveMode() ? 1 : 0;
    }

    public static int x(Context r3) {
        if (r3 != null) goto L6;
        return f54200w;
    L6:
        if (f54200w != 0) goto L12;
        f54200w = r3.getApplicationInfo().targetSdkVersion;     // Catch: Exception -> L9
    L9:
        e = move-exception;
        q0.b("SameDiTool", e.getMessage());
    L12:
        return f54200w;
    }

    public static void g() {
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new e());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
    }

    public static int h() {
    L10:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage(), th);
        return -1;
    L3:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L6;
        return 0;
    L6:
        long r3 = F;     // Catch: Throwable -> L10
        if (r3 <= 0) goto L16;
        return Long.valueOf((r3 / 1000) / 1000).intValue();
    L16:
        return -1;
    }

    public static String m() {
        if (TextUtils.isEmpty(f54190m) == false) goto L5;
        JSONObject r3 = new JSONObject();
        Class<?> r4 = Class.forName("com.huawei.system.BuildEx");     // Catch: Throwable -> L9
        String r5 = (String) r4.getMethod("getOsBrand", null).invoke(r4, null);     // Catch: Throwable -> L9
    L35:
    L27:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
    L34:
        return f54190m;
    L12:
        if (TextUtils.isEmpty(r5) == false) goto L14;
    L30:
        f54190m = "android";     // Catch: Throwable -> L27
        goto L34
    L14:
        if (r5.equals("harmony") == false) goto L30;
        r3.put("osType", r5);     // Catch: Throwable -> L27
        Class<?> r6 = Class.forName("ohos.system.version.SystemVersion");     // Catch: Throwable -> L18
        r3.put("version", (String) r6.getMethod("getVersion", null).invoke(r6, null));     // Catch: Throwable -> L18
    L40:
        r3.put("pure_state", Settings.Secure.getInt(com.mbridge.msdk.foundation.controller.c.n().d().getContentResolver(), "pure_mode_state", -1));     // Catch: Throwable -> L22
    L24:
        String r7 = r3.toString();     // Catch: Throwable -> L27
        if (TextUtils.isEmpty(r7) == true) goto L29;
        r7 = k0.b(r7);     // Catch: Throwable -> L27
    L29:
        f54190m = r7;     // Catch: Throwable -> L27
        goto L34
    L22:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());     // Catch: Throwable -> L27
    L18:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());     // Catch: Throwable -> L27
    L9:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
        r5 = null;
        goto L35
    L5:
        return f54190m;
    }

    public static int n() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L7;
        return -1;
    L7:
        return Build.VERSION.SDK_INT;
    }

    public static String y() {
    L10:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage(), th);
    L13:
        return f54201x;
    L3:
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_OTHER) == true) goto L7;
        return "";
    L7:
        if (TextUtils.isEmpty(f54201x) == false) goto L13;
        new Thread(new d()).start();     // Catch: Throwable -> L10
        return f54201x;
    }

    private static void H(Context r3) {
        y0.b(r3, "mbridge_ua", f54202y);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage(), th);
    }

    public static String a(String r3, Context r4) {
    L7:
        e = move-exception;
        q0.b("SameDiTool", e.getMessage(), e);
    L16:
        return f54187j;
    L4:
        if (TextUtils.isEmpty(f54187j) == true) goto L10;
        return f54187j;
    L10:
        if (TextUtils.isEmpty(r3) == true) goto L16;
        if (r4 == null) goto L16;
        f54187j = r4.getPackageManager().getInstallerPackageName(r3);     // Catch: Exception -> L7
        q0.a("SameDiTool", "PKGSource:" + f54187j);     // Catch: Exception -> L7
        goto L16
    }

    public static String t() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L7;
        return "";
    L7:
        return Build.BRAND;
    }

    public static Map<String, String> k() {
        Context r3 = com.mbridge.msdk.foundation.controller.c.n().d();
        HashMap r4 = new HashMap();
        r4.put("model", o());
        r4.put("brand", t());
        r4.put("screen_size", n(r3) + "x" + m(r3));
        r4.put("network_type", String.valueOf(f54197t));
        r4.put("useragent", f54202y);
        r4.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, p(r3));
        r4.put("os_version", r());
        r4.put("timezone", y());
        r4.put("coppa", String.valueOf(com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c()));
        r4.put("platform", "1");
        r4.put("gaid", g.d());
        r4.put("gaid2", g.f54159b);
        r4.put("package_name", t(r3));
        r4.put("app_version_name", C(r3));
        r4.put("app_version_code", String.valueOf(B(r3)));
        r4.put("pkg_source", a(t(r3), r3));
        r4.put("version_flag", "1");
        r4.put("dyview_type", "1");
        r4.put("unknown_source", String.valueOf(C()));
        r4.put("sdk_version", MBConfiguration.SDK_VERSION);
        r4.put("mcc", q(r3));
        r4.put("mnc", r(r3));
        r4.put("withGP", String.valueOf(E()));
        r4.put("has_wx", String.valueOf(E(r3)));
        r4.put("opensdk_ver", String.valueOf(D()));
        r4.put("adid_litmit", String.valueOf(g.a()));
        r4.put("orientation", String.valueOf(G(r3)));
        r4.put("network_str", a(r3, s(r3)));
        r4.put("brt", w(r3));
        r4.put("dmf", String.valueOf(F));
        r4.put("dmt", String.valueOf(G));
        r4.put("font", String.valueOf(o(r3)));
        r4.put("fw_type", "2");
        r4.put(CmcdData.STREAMING_FORMAT_HLS, String.valueOf(t0.c()));
        r4.put(CmcdData.OBJECT_TYPE_INIT_SEGMENT, String.valueOf(t0.a()));
        r4.put("lpm", String.valueOf(u(r3)));
        r4.put("simu", String.valueOf(F()));
        r4.put("target_os_version", String.valueOf(x(r3)));
        r4.put("vol", k(r3));
        r4.put("ui_orientation", String.valueOf(G(r3)));
        r4.put("tun", String.valueOf(A()));
        r4.put("gp_version", v());
        r4.put("os_api_version", String.valueOf(n()));
        r4.put("manufacturer", q());
        r4.put("weChatSupportApi", String.valueOf(e("")));
        r4.put("hasWXOpenSDK", String.valueOf(G()));
        r4.put("az_aid_info_origin", g.e());
        return r4;
    }

    public static String v() {
        return J;
    }

    private static void p() {
        com.mbridge.msdk.foundation.same.threadpool.a.e().execute(new f());     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b("SameDiTool", th.getMessage());
    }

    public static String q() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L7;
        return "";
    L7:
        return Build.MANUFACTURER;
    }

    public static String r() {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L6;
        return "";
    L6:
        if (TextUtils.isEmpty(f54198u) == false) goto L9;
        f54198u = s() + "";
    L9:
        return f54198u;
    }

    public static int s() {
        return Build.VERSION.SDK_INT;
    L4:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static String w(Context r3) {
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.m().c(MBridgeConstans.AUTHORITY_GENERAL_DATA) == true) goto L5;
        return "";
    L5:
        if (r3 != null) goto L11;
        return "";
    L11:
        return String.valueOf(Settings.System.getInt(r3.getContentResolver(), "screen_brightness"));
    L9:
        return "0";
    }

    public static int D() {
        if (D != 0) goto L6;
        D = v0.e();
    L6:
        return D;
    }

    public static void l() {
        Object r3 = y0.a(com.mbridge.msdk.foundation.controller.c.n().d(), MBridgeConstans.SP_GA_ID, "");     // Catch: Exception -> L11
        Object r4 = y0.a(com.mbridge.msdk.foundation.controller.c.n().d(), MBridgeConstans.SP_GA_ID_LIMIT, 0);     // Catch: Exception -> L11
        if ((r3 instanceof String) == false) goto L18;
        String r5 = (String) r3;     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r5) == true) goto L8;
        g.a(r5);     // Catch: Exception -> L11
    L8:
        if ((r4 instanceof Integer) == false) goto L19;
        g.a(((Integer) r4).intValue());     // Catch: Exception -> L11
        return;
    L19:
        return;
    L18:
        return;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L20;
        q0.b("SameDiTool", e.getMessage());
        return;
    }
}
