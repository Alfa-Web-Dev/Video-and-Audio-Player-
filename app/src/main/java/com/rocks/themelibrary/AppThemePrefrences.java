package com.rocks.themelibrary;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Log;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;

/* JADX INFO: loaded from: classes6.dex */
public class AppThemePrefrences {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static boolean f74189a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static boolean f74190b = false;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static boolean f74191c = false;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static HashMap f74192d;

    static {
    }

    public static int A(Context r3) {
        return r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionCode;
    L5:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static String B(Context r3) {
        return r3.getPackageManager().getPackageInfo(r3.getPackageName(), 0).versionName;
    L4:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static boolean C(String r3, boolean r4) {
        Object r5 = z().get(r3);
        if (r5 != null) goto L5;
        boolean r6 = c(ThemeAppContextImpl.f75108a.a(), r3, r4);
        z().put(r3, Boolean.valueOf(r6));
        return r6;
    L5:
        return ((Boolean) r5).booleanValue();
    }

    public static long D() {
        return Calendar.getInstance().getTimeInMillis();
    }

    public static long E() {
        Object r3 = z().get("FIRST_OPEN_TIME");
        if (r3 != null) goto L5;
        long r4 = i(ThemeAppContextImpl.f75108a.a(), "FIRST_OPEN_TIME", -1);
        z().put("FIRST_OPEN_TIME", Long.valueOf(r4));
        return r4;
    L5:
        return ((Long) r3).longValue();
    }

    public static long F() {
        Object r3 = z().get("hdr_trial_start_time");
        if (r3 != null) goto L5;
        long r4 = i(ThemeAppContextImpl.f75108a.a(), "hdr_trial_start_time", -1);
        z().put("hdr_trial_start_time", Long.valueOf(r4));
        return r4;
    L5:
        return ((Long) r3).longValue();
    }

    public static Set G(Context r3, String r4, Set r5) {
        if (r3 == null) goto L7;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == false) goto L7;
        return r6.getStringSet(r4, r5);
    L7:
        return r5;
    }

    public static String H(Context r3) {
        Object r4 = z().get("APP_LANGAUGE");
        if (r4 != null) goto L5;
        if (r3 == null) goto L9;
        String r5 = o(r3, "APP_LANGAUGE");
        z().put("APP_LANGAUGE", r5);
        return r5;
    L9:
        return "";
    L5:
        return (String) r4;
    }

    public static long I(Context r4) {
        Object r3 = z().get("lto_badge_cancel_time");
        if (r3 != null) goto L5;
        if (r4 == null) goto L9;
        long r5 = i(r4, "lto_badge_cancel_time", 0);
        z().put("lto_badge_cancel_time", Long.valueOf(r5));
        return r5;
    L9:
        return -1;
    L5:
        return ((Long) r3).longValue();
    }

    public static long J(Context r3) {
        if (r3 != null) goto L4;
        return 0;
    L4:
        return h(r3, "PLAYLIST_IDs_UPDATE_TME");
    }

    public static long K(Context r4) {
        Object r3 = z().get("pro_bundle_badge_cancel_time");
        if (r3 != null) goto L5;
        if (r4 == null) goto L9;
        long r5 = i(r4, "pro_bundle_badge_cancel_time", 0);
        z().put("pro_bundle_badge_cancel_time", Long.valueOf(r5));
        return r5;
    L9:
        return -1;
    L5:
        return ((Long) r3).longValue();
    }

    public static boolean L() {
        if (ThemeUtils.Q0() == false) goto L5;
        return false;
    L5:
        Object r3 = z().get("show_hidden_files");
        if (r3 != null) goto L8;
        boolean r4 = c(ThemeAppContextImpl.f75108a.a(), "show_hidden_files", false);
        z().put("show_hidden_files", Boolean.valueOf(r4));
        return r4;
    L8:
        return ((Boolean) r3).booleanValue();
    }

    public static String M(Context r5) {
        if (r5 == null) goto L11;
        String r3 = o(r5, "USER_UUID");
        if (TextUtils.isEmpty(r3) == false) goto L10;
        r3 = UUID.randomUUID().toString();
        if (TextUtils.isEmpty(r3) == false) goto L9;
        r3 = "" + System.currentTimeMillis();
    L9:
        y(r5, "USER_UUID", r3);
    L10:
        return r3;
    L11:
        return "";
    }

    public static void N(Context r3) {
        z().put("HDR_TUTORIAL_SHOWN", Boolean.TRUE);
        s(r3, "HDR_TUTORIAL_SHOWN", true);
    }

    public static void O(Context r3, String r4, Set r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putStringSet(r4, r5);
        r6.apply();
        return;
    }

    public static void P(Context r3) {
        z().put("SMART_PLAYLIST_LAYOUT_SHOWN", Boolean.TRUE);
        s(r3, "SMART_PLAYLIST_LAYOUT_SHOWN", true);
    }

    public static void Q(Context r3) {
        z().put("TUTORIAL_SHOWN", Boolean.TRUE);
        s(r3, "TUTORIAL_SHOWN", true);
    }

    public static /* synthetic */ Unit a(Context r3) {
        if (r3 == null) goto L11;
        z().put("permission_denied_once", Boolean.TRUE);     // Catch: Throwable -> L8
        s(r3, "permission_denied_once", true);     // Catch: Throwable -> L8
        return null;
    L12:
        return null;
    L11:
        return null;
    }

    public static boolean b(Context r3, String r4) {
        if (r3 == null) goto L8;
        SharedPreferences r5 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r5.contains(r4) == false) goto L8;
        return r5.getBoolean(r4, false);
    L8:
        return false;
    }

    public static boolean c(Context r3, String r4, boolean r5) {
        Log.d("permission_tag", "GetBooleanSharedPreference: " + r3);
        if (r3 == null) goto L9;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == true) goto L7;
        return r5;
    L7:
        return r6.getBoolean(r4, r5);
    L9:
        return false;
    }

    public static float d(Context r3, String r4, float r5) {
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == true) goto L5;
        return r5;
    L5:
        return r6.getFloat(r4, r5);
    }

    public static boolean e(Context r3) {
        Object r4 = z().get("HDR_TUTORIAL_SHOWN");
        if (r4 != null) goto L5;
        if (r3 == null) goto L9;
        boolean r5 = b(r3, "HDR_TUTORIAL_SHOWN");
        z().put("HDR_TUTORIAL_SHOWN", Boolean.valueOf(r5));
        return r5;
    L9:
        return false;
    L5:
        return ((Boolean) r4).booleanValue();
    }

    public static int f(Context r4, String r5) {
        if (r4 == null) goto L14;
        if (r5 == null) goto L14;
        SharedPreferences r6 = r4.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r5) == false) goto L10;
        return r6.getInt(r5, 0);
    L10:
        if ("EQ_ENABLED".equals(r5) == false) goto L12;
        return 1;
    L12:
        return 0;
    L14:
        if ("EQ_ENABLED".equals(r5) == false) goto L16;
        return 1;
    L16:
        return 0;
    }

    public static int g(Context r3, String r4, int r5) {
        if (r3 == null) goto L8;
        if (r4 == null) goto L8;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == false) goto L8;
        return r6.getInt(r4, r5);
    L8:
        return r5;
    }

    public static long h(Context r4, String r5) {
        if (r4 == null) goto L8;
        SharedPreferences r6 = r4.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r5) == false) goto L8;
        return r6.getLong(r5, 0);
    L8:
        return 0;
    }

    public static long i(Context r3, String r4, long r5) {
        if (r3 == null) goto L8;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == true) goto L6;
        return r5;
    L6:
        return r6.getLong(r4, r5);
    L8:
        return 0;
    }

    public static long j(Context r4) {
        Object r3 = z().get("lto_last_shown");
        if (r3 != null) goto L5;
        if (r4 == null) goto L9;
        long r5 = i(r4, "lto_last_shown", 0);
        z().put("lto_last_shown", Long.valueOf(r5));
        return r5;
    L9:
        return -1;
    L5:
        return ((Long) r3).longValue();
    }

    public static long k(Context r4) {
        Object r3 = z().get("lto_time_for_first_time_user");
        if (r3 != null) goto L5;
        if (r4 == null) goto L9;
        long r5 = i(r4, "lto_time_for_first_time_user", 0);
        z().put("lto_time_for_first_time_user", Long.valueOf(r5));
        return r5;
    L9:
        return -1;
    L5:
        return ((Long) r3).longValue();
    }

    public static boolean l(Context r3) {
        Object r4 = z().get("permission_denied_once");
        if (r4 == null) goto L7;
        return ((Boolean) r4).booleanValue();
    L7:
        if (r3 == null) goto L10;
        boolean r5 = c(r3, "permission_denied_once", false);
        z().put("permission_denied_once", Boolean.valueOf(r5));
        return r5;
    L10:
        return false;
    }

    public static long m(Context r4) {
        Object r3 = z().get("pro_bundle_time");
        if (r3 != null) goto L5;
        if (r4 == null) goto L9;
        long r5 = i(r4, "pro_bundle_time", 0);
        z().put("pro_bundle_time", Long.valueOf(r5));
        return r5;
    L9:
        return -1;
    L5:
        return ((Long) r3).longValue();
    }

    public static int n(Context r3, String r4) {
        if (r3 == null) goto L8;
        SharedPreferences r5 = r3.getSharedPreferences(r3.getPackageName(), 0);
        if (r5.contains(r4) == false) goto L8;
        return r5.getInt(r4, 0);
    L8:
        return 0;
    }

    public static String o(Context r3, String r4) {
        if (r3 == null) goto L10;
        SharedPreferences r5 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r5.contains(r4) == true) goto L7;
        return null;
    L7:
        return r5.getString(r4, "");
    L10:
        return "";
    }

    public static String p(Context r3, String r4, String r5) {
        if (r3 == null) goto L7;
        SharedPreferences r6 = r3.getSharedPreferences("com.music.rockes", 0);
        if (r6.contains(r4) == false) goto L7;
        return r6.getString(r4, r5);
    L7:
        return r5;
    }

    public static boolean q(Context r3) {
        Object r4 = z().get("SMART_PLAYLIST_LAYOUT_SHOWN");
        if (r4 != null) goto L5;
        if (r3 == null) goto L9;
        boolean r5 = b(r3, "SMART_PLAYLIST_LAYOUT_SHOWN");
        z().put("SMART_PLAYLIST_LAYOUT_SHOWN", Boolean.valueOf(r5));
        return r5;
    L9:
        return false;
    L5:
        return ((Boolean) r4).booleanValue();
    }

    public static boolean r(Context r3) {
        Object r4 = z().get("TUTORIAL_SHOWN");
        if (r4 != null) goto L5;
        if (r3 == null) goto L9;
        boolean r5 = b(r3, "TUTORIAL_SHOWN");
        z().put("TUTORIAL_SHOWN", Boolean.valueOf(r5));
        return r5;
    L9:
        return false;
    L5:
        return ((Boolean) r4).booleanValue();
    }

    public static void s(Context r3, String r4, boolean r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putBoolean(r4, r5);
        r6.apply();
        return;
    }

    public static void t(Context r3, String r4, float r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putFloat(r4, r5);
        r6.apply();
        return;
    }

    public static void u(Context r3, String r4, int r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putInt(r4, r5);
        r6.apply();
        return;
    }

    public static void v(Context r3, String r4, Long r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putLong(r4, r5.longValue());
        r6.apply();
        return;
    }

    public static void w(final Context r3) {
        UtilsKt.w(new e(r3));
    }

    public static void x(Context r3, String r4, int r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences(r3.getPackageName(), 0).edit();
        r6.putInt(r4, r5);
        r6.apply();
        return;
    }

    public static void y(Context r3, String r4, String r5) {
        if (r3 == null) goto L5;
        SharedPreferences.Editor r6 = r3.getSharedPreferences("com.music.rockes", 0).edit();
        r6.putString(r4, r5);
        r6.apply();
        return;
    }

    public static HashMap z() {
        if (f74192d != null) goto L6;
        f74192d = new HashMap();
    L6:
        return f74192d;
    }
}
