package com.apm.insight.entity;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.os.Build;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import com.apm.insight.e;
import com.apm.insight.l.k;
import com.apm.insight.l.l;
import com.apm.insight.runtime.o;
import com.facebook.AccessToken;
import cz.msebera.android.httpclient.message.TokenParser;
import java.util.Iterator;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes2.dex */
public final class Header {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f23967a = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String f23968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static int f23969e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static int f23970f;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f23971b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private JSONObject f23972c;

    static {
        f23967a = new String[]{"version_code", "manifest_version_code", "aid", "update_version_code"};
        f23968d = null;
        f23969e = -1;
        f23970f = -1;
    }

    public Header(Context r3) {
        this.f23972c = new JSONObject();
        this.f23971b = r3;
    }

    public static Header a(Context r3) {
        Header r4 = new Header(r3);
        JSONObject r5 = r4.f23972c;
        r5.put("sdk_version", 200001190);     // Catch: Exception -> L5
        r5.put("sdk_version_name", "2.0.0.11");     // Catch: Exception -> L5
    L4:
        return r4;
    }

    @Keep
    public static void addOtherHeader(JSONObject r4) {
        if (r4 != null) goto L4;
        return;
    L4:
        StringBuilder r3 = new StringBuilder();
        if (com.apm.insight.l.d.b() == false) goto L9;
        r3.append("MIUI-");     // Catch: Throwable -> L66
    L17:
        r3.append(Build.VERSION.INCREMENTAL);     // Catch: Throwable -> L66
        if (r3.length() <= 0) goto L20;
        r4.put("rom", r3.toString());     // Catch: Throwable -> L66
    L20:
        r4.put("rom_version", l.a());     // Catch: Throwable -> L66
        goto L72
    L9:
        if (com.apm.insight.l.d.c() == false) goto L11;
        r3.append("FLYME-");     // Catch: Throwable -> L66
        goto L17
    L11:
        String r5 = com.apm.insight.l.d.a();     // Catch: Throwable -> L66
        if (com.apm.insight.l.d.a(r5) == false) goto L15;
        r3.append("EMUI-");     // Catch: Throwable -> L66
    L15:
        if (TextUtils.isEmpty(r5) == true) goto L17;
        r3.append(r5);     // Catch: Throwable -> L66
        r3.append("-");     // Catch: Throwable -> L66
    L72:
        DisplayMetrics r6 = e.g().getResources().getDisplayMetrics();     // Catch: Exception -> L67
        int r7 = r6.densityDpi;     // Catch: Exception -> L67
        if (r7 != 120) goto L24;
        Object r8 = "ldpi";
    L31:
        r4.put("density_dpi", r7);     // Catch: Exception -> L67
        r4.put("display_density", r8);     // Catch: Exception -> L67
        r4.put("resolution", r6.heightPixels + "x" + r6.widthPixels);     // Catch: Exception -> L67
        goto L69
    L24:
        if (r7 != 240) goto L26;
        r8 = "hdpi";
        goto L31
    L26:
        if (r7 == 320) goto L28;
        r8 = "mdpi";
        goto L31
    L28:
        r8 = "xhdpi";
    L69:
        String r9 = e.g().getResources().getConfiguration().locale.getLanguage();     // Catch: Exception -> L68
        if (TextUtils.isEmpty(r9) == true) goto L35;
        r4.put(IjkMediaMeta.IJKM_KEY_LANGUAGE, r9);     // Catch: Exception -> L68
    L35:
        int r10 = TimeZone.getDefault().getRawOffset() / 3600000;     // Catch: Exception -> L68
        if (r10 >= (-12)) goto L39;
        r10 = -12;
    L39:
        if (r10 <= 12) goto L41;
        r10 = 12;
    L41:
        r4.put("timezone", r10);     // Catch: Exception -> L68
    L71:
        r4.put("os", "Android");     // Catch: Throwable -> L53
        r4.put("device_id", e.c().a());     // Catch: Throwable -> L53
        String r11 = Build.VERSION.RELEASE;     // Catch: Throwable -> L53
        if (r11.contains(".") == true) goto L46;
        r11 = r11 + ".0";     // Catch: Throwable -> L53
    L46:
        r4.put("os_version", r11);     // Catch: Throwable -> L53
        r4.put("os_api", Build.VERSION.SDK_INT);     // Catch: Throwable -> L53
        String r12 = Build.MODEL;     // Catch: Throwable -> L53
        String r13 = Build.BRAND;     // Catch: Throwable -> L53
        if (r12 != null) goto L49;
        r12 = r13;
    L55:
        r4.put("device_model", r12);     // Catch: Throwable -> L53
        r4.put("device_brand", r13);     // Catch: Throwable -> L53
        r4.put("device_manufacturer", Build.MANUFACTURER);     // Catch: Throwable -> L53
        r4.put("cpu_abi", g());     // Catch: Throwable -> L53
        Context r14 = e.g();     // Catch: Throwable -> L53
        String r15 = r14.getPackageName();     // Catch: Throwable -> L53
        r4.put("package", r15);     // Catch: Throwable -> L53
        PackageInfo r16 = r14.getPackageManager().getPackageInfo(r15, 0);     // Catch: Throwable -> L53
        ApplicationInfo r17 = r16.applicationInfo;     // Catch: Throwable -> L53
        if (r17 == null) goto L64;
        int r18 = r17.labelRes;     // Catch: Throwable -> L53
        if (r18 <= 0) goto L61;
        r4.put("display_name", r14.getString(r18));     // Catch: Throwable -> L53
        goto L64
    L61:
        r4.put("display_name", r14.getPackageManager().getApplicationLabel(r16.applicationInfo));     // Catch: Throwable -> L53
    L64:
        d.a(r4);
        return;
    L49:
        if (r13 == null) goto L55;
        if (r12.contains(r13) == true) goto L55;
        r12 = r13 + TokenParser.SP + r12;     // Catch: Throwable -> L53
    L53:
        th = move-exception;
        th.printStackTrace();
        goto L64
    }

    public static void addRuntimeHeader(JSONObject r3) {
        r3.put("access", k.a(e.g()));     // Catch: JSONException -> L4
    L18:
        TelephonyManager r4 = (TelephonyManager) e.g().getSystemService("phone");     // Catch: Exception -> L15
        if (r4 == null) goto L22;
        String r5 = r4.getNetworkOperatorName();     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r5) == true) goto L11;
        r3.put("carrier", r5);     // Catch: Exception -> L15
    L11:
        String r6 = r4.getNetworkOperator();     // Catch: Exception -> L15
        if (TextUtils.isEmpty(r6) == true) goto L23;
        r3.put("mcc_mnc", r6);     // Catch: Exception -> L15
        return;
    L23:
        return;
    L22:
        return;
    L15:
        e = move-exception;
        e.printStackTrace();
        return;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L18
    }

    public static Header b(Context r3) {
        Header r4 = a(r3);
        a(r4);
        b(r4);
        r4.c();
        r4.d();
        r4.e();
        return r4;
    }

    private static String g() {
        if (f23968d != null) goto L23;
        StringBuilder r3 = new StringBuilder();     // Catch: Exception -> L12
        if (Build.SUPPORTED_ABIS.length <= 0) goto L15;
        int r4 = 0;
    L7:
        String[] r5 = Build.SUPPORTED_ABIS;     // Catch: Exception -> L12
        if (r4 >= r5.length) goto L17;
        r3.append(r5[r4]);     // Catch: Exception -> L12
        if (r4 == (r5.length - 1)) goto L14;
        r3.append(", ");     // Catch: Exception -> L12
    L14:
        r4 = r4 + 1;     // Catch: Exception -> L12
    L17:
        if (TextUtils.isEmpty(r3.toString()) == false) goto L19;
        f23968d = "unknown";     // Catch: Exception -> L12
    L19:
        f23968d = r3.toString();     // Catch: Exception -> L12
        goto L23
    L15:
        r3 = new StringBuilder(Build.CPU_ABI);     // Catch: Exception -> L12
    L12:
        e = move-exception;
        com.apm.insight.a.b(e);
        f23968d = "unknown";
    L23:
        return f23968d;
    }

    public final JSONObject c() {
        return a(e.a().a());
    }

    public final JSONObject d() {
        this.f23972c.put("device_id", e.c().a());     // Catch: JSONException -> L4
    L7:
        return this.f23972c;
    L4:
        e = move-exception;
        e.printStackTrace();
        goto L7
    }

    public final JSONObject e() {
        long r3 = e.a().f();     // Catch: JSONException -> L6
        if (r3 <= 0) goto L9;
        this.f23972c.put(AccessToken.USER_ID_KEY, r3);     // Catch: JSONException -> L6
    L9:
        return this.f23972c;
    L6:
        e = move-exception;
        e.printStackTrace();
        goto L9
    }

    public final JSONObject f() {
        return this.f23972c;
    }

    public static boolean c(JSONObject r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.length() != 0) goto L6;
        return true;
    L6:
        if (r3.opt("app_version") != null) goto L10;
        if (r3.opt("version_name") != null) goto L10;
        return true;
    L10:
        if (r3.opt("version_code") != null) goto L12;
        return true;
    L12:
        if (r3.opt("update_version_code") == null) goto L21;
        return false;
    L21:
        return true;
    }

    public static boolean d(JSONObject r3) {
        if (r3 != null) goto L5;
    L15:
        return true;
    L5:
        if (r3.length() == 0) goto L15;
        String r4 = r3.optString("aid");
        if (TextUtils.isEmpty(r4) == false) goto L17;
        return true;
    L17:
        if (Integer.parseInt(r4) > 0) goto L13;
        return true;
    L13:
        return false;
    }

    public static Header a(long r4) {
        o r3 = o.a();
        if (r4 != 0) goto L5;
        r4 = System.currentTimeMillis();
    L5:
        JSONObject r5 = r3.a(r4);
        if (r5 != null) goto L8;
    L14:
        Header r6 = a(e.g());
        r6.c();
        r6.f23972c.put("errHeader", 1);     // Catch: Throwable -> L19
    L16:
        b(r6);
        r6.a(r5);
        return r6;
    L8:
        if (r5.length() == 0) goto L14;
        if (r5.has("aid") == true) goto L13;
        r5.put("aid", 4444);     // Catch: Exception -> L18
    L13:
        r6 = new Header(e.g());
        goto L16
    }

    public static boolean b() {
        if (f23970f != (-1)) goto L6;
        f23970f = g().contains("86") ? 1 : 0;
    L6:
        if (f23970f != 1) goto L8;
        return true;
    L8:
        return false;
    }

    public static boolean b(JSONObject r3) {
        if (r3.optInt("unauthentic_version", 0) != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public static void b(Header r3) {
        if (r3 != null) goto L4;
        return;
    L4:
        addOtherHeader(r3.f23972c);
    }

    public static boolean a() {
        if (f23969e != (-1)) goto L6;
        f23969e = g().contains("64") ? 1 : 0;
    L6:
        if (f23969e != 1) goto L8;
        return true;
    L8:
        return false;
    }

    public final JSONObject a(JSONObject r5) {
        if (r5 == null) goto L4;
        Iterator<String> r3 = r5.keys();
    L7:
        if (r3.hasNext() == false) goto L14;
        String r4 = r3.next();
        this.f23972c.put(r4, r5.opt(r4));     // Catch: JSONException -> L11
    L11:
        e = move-exception;
        e.printStackTrace();
        goto L7
    L14:
        return this.f23972c;
    L4:
        return this.f23972c;
    }

    public final JSONObject a(@Nullable Map<String, Object> r10) {
        if (r10 == null) goto L5;
        Iterator<Map.Entry<String, Object>> r4 = r10.entrySet().iterator();     // Catch: Throwable -> L35
    L8:
        if (r4.hasNext() == false) goto L12;
        Map.Entry<String, Object> r5 = r4.next();     // Catch: Throwable -> L35
        if (this.f23972c.has(r5.getKey()) == true) goto L8;
        this.f23972c.put(r5.getKey(), r5.getValue());     // Catch: Throwable -> L35
        goto L8
    L12:
        String[] r6 = f23967a;     // Catch: Throwable -> L35
        int r7 = 0;
    L14:
        if (r7 >= 4) goto L22;
        String r8 = r6[r7];     // Catch: Throwable -> L35
        if (r10.containsKey(r8) == false) goto L20;
        int r9 = Integer.parseInt(String.valueOf(r10.get(r8)));     // Catch: Throwable -> L19
        this.f23972c.put(r8, r9);     // Catch: Throwable -> L19
    L19:
        this.f23972c.put(r8, r10.get(r8));     // Catch: Throwable -> L35
    L20:
        r7 = r7 + 1;     // Catch: Throwable -> L35
        goto L14
    L22:
        if (r10.containsKey("version_code") == false) goto L27;
        if (r10.containsKey("manifest_version_code") == true) goto L27;
        int r3 = Integer.parseInt(String.valueOf(r10.get("version_code")));     // Catch: Throwable -> L34
        this.f23972c.put("manifest_version_code", r3);     // Catch: Throwable -> L34
    L27:
        if (r10.containsKey("iid") == false) goto L30;
        this.f23972c.put("udid", r10.get("iid"));     // Catch: Throwable -> L35
        this.f23972c.remove("iid");     // Catch: Throwable -> L35
    L30:
        if (r10.containsKey("version_name") == false) goto L33;
        this.f23972c.put("app_version", r10.get("version_name"));     // Catch: Throwable -> L35
        this.f23972c.remove("version_name");     // Catch: Throwable -> L35
        goto L33
    L5:
        return this.f23972c;
    L33:
        return this.f23972c;
    }

    public static Header a(Header r3) {
        addRuntimeHeader(r3.f23972c);
        return r3;
    }
}
