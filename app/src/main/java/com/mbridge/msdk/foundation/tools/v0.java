package com.mbridge.msdk.foundation.tools;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.download.MBDownloadConfig;
import com.mbridge.msdk.foundation.download.MBDownloadManager;
import com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper;
import com.mbridge.msdk.foundation.download.resource.ResourceConfig;
import com.mbridge.msdk.foundation.download.utils.ILogger;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class v0 extends y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static int f54251a = 1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile Boolean f54252b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Pattern f54253c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static Map<String, String> f54254d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static Map<String, String> f54255e;

    class a implements View.OnClickListener {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ ImageView f54256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ CampaignEx f54257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ com.mbridge.msdk.foundation.feedback.a f54258c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ int f54259d;

        a(ImageView r3, CampaignEx r4, com.mbridge.msdk.foundation.feedback.a r5, int r6) {
            this.f54256a = r3;
            this.f54257b = r4;
            this.f54258c = r5;
            this.f54259d = r6;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View r4) {
            String r5 = (String) this.f54256a.getTag();     // Catch: Exception -> L4
            v0.a(this.f54257b, this.f54258c, this.f54259d, r5);     // Catch: Exception -> L4
            return;
        L4:
            e = move-exception;
            q0.b("SameTools", e.getMessage());
        }
    }

    class b implements IDatabaseOpenHelper {
        b() {
        }

        @Override // com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
        public SQLiteDatabase getReadableDatabase() {
            return com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d()).c();
        }

        @Override // com.mbridge.msdk.foundation.download.database.IDatabaseOpenHelper
        public SQLiteDatabase getWritableDatabase() {
            return com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d()).d();
        }
    }

    class c implements ILogger {
        c() {
        }

        @Override // com.mbridge.msdk.foundation.download.utils.ILogger
        public void log(String r3, String r4) {
            q0.a(r3, r4);
        }

        @Override // com.mbridge.msdk.foundation.download.utils.ILogger
        public void log(String r3, Exception r4) {
            q0.a(r3, r4.getMessage());
        }
    }

    static {
        f54253c = Pattern.compile("[一-龥]");
    }

    public static int a(int r3) {
        if (r3 <= 100) goto L7;
        if (r3 >= 199) goto L7;
        return 1;
    L7:
        if (r3 != 2) goto L11;
        return 1;
    L11:
        if (r3 <= 200) goto L15;
        if (r3 >= 299) goto L15;
    L16:
        return 2;
    L15:
        if (r3 == 4) goto L16;
        if (r3 > 500) goto L20;
        return -1;
    L20:
        if (r3 >= 599) goto L26;
        return 5;
    L26:
        return -1;
    }

    public static int b(Context r3) {
        if (r3 != null) goto L22;
        return 0;
    L22:
    L21:
        return 0;
    L6:
        if (Build.VERSION.SDK_INT < 26) goto L8;
        PackageInfo r4 = androidx.javascriptengine.n.a();     // Catch: Exception -> L21
    L9:
        com.mbridge.msdk.setting.g r5 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Exception -> L21
        if (r5 != null) goto L12;
        r5 = com.mbridge.msdk.setting.h.b().a();     // Catch: Exception -> L21
    L12:
        if (r4 != null) goto L14;
    L19:
        return r5.D0();
    L14:
        if (TextUtils.isEmpty(r4.versionName) == true) goto L19;
        if (r4.versionName.equals("77.0.3865.92") == false) goto L19;
        return 5;
    L8:
        r4 = r3.getPackageManager().getPackageInfo("com.google.android.webview", 1);     // Catch: Exception -> L21
        goto L9
    }

    public static int c(Context r5) {
        if (r5 == null) goto L12;
        return 0;
    L12:
    L9:
        e = move-exception;
        e.printStackTrace();
    L11:
        return 0;
    L6:
        if (r5.getResources().getIdentifier("config_showNavigationBar", "bool", "android") == 0) goto L11;
        int r3 = r5.getResources().getIdentifier("navigation_bar_height", "dimen", "android");     // Catch: Exception -> L9
        return r5.getResources().getDimensionPixelSize(r3);
    }

    public static float d(Context r3) {
        if (r3 != null) goto L12;
    L11:
        return 2.5f;
    L12:
        float r4 = r3.getResources().getDisplayMetrics().density;     // Catch: Exception -> L9
        if (r4 != 0.0f) goto L8;
        return 2.5f;
    L8:
        return r4;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public static DisplayMetrics e(Context r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        DisplayMetrics r4 = new DisplayMetrics();
        ((WindowManager) r3.getSystemService("window")).getDefaultDisplay().getRealMetrics(r4);     // Catch: Throwable -> L8
        return r4;
    L8:
        th = move-exception;
        th.printStackTrace();
        return r3.getResources().getDisplayMetrics();
    }

    public static int f(Context r3) {
        if (r3 != null) goto L10;
        return 0;
    L10:
        return e(r3).heightPixels;
    L7:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static int g(Context r3) {
        if (r3 != null) goto L10;
        return 0;
    L10:
        return e(r3).widthPixels;
    L7:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static int h(Context r3) {
        if (r3 != null) goto L10;
        return 0;
    L10:
        return r3.getResources().getDisplayMetrics().heightPixels;
    L7:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static int i(Context r3) {
        if (r3 != null) goto L10;
        return 0;
    L10:
        return r3.getResources().getDisplayMetrics().widthPixels;
    L7:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static float j(Context r3) {
        return r3.getResources().getDisplayMetrics().widthPixels;
    }

    public static int k(Context r3) {
        Class<?> r4 = Class.forName("com.android.internal.R$dimen");     // Catch: Exception -> L4
        Object r5 = r4.newInstance();     // Catch: Exception -> L4
        int r6 = Integer.parseInt(r4.getField("status_bar_height").get(r5).toString());     // Catch: Exception -> L4
        return r3.getResources().getDimensionPixelSize(r6);
    L4:
        e = move-exception;
        e.printStackTrace();
        return 0;
    }

    public static boolean l(Context r3) {
        if (((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo() == null) goto L7;
        return true;
    L7:
        return false;
    L8:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static boolean m(Context r3) {
        if (r3 != null) goto L18;
        return false;
    L18:
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L11
        if (r4 == null) goto L13;
        if (r4.isConnected() == false) goto L13;
        return true;
    L13:
        return false;
    L11:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L17;
        q0.b("SameTools", "isNetworkAvailable", e);
    L17:
        return false;
    }

    public static boolean n(Context r3) {
        NetworkInfo r4 = ((ConnectivityManager) r3.getSystemService("connectivity")).getActiveNetworkInfo();     // Catch: Exception -> L8
        if (r4 == null) goto L14;
        if ("wifi".equals(r4.getTypeName().toLowerCase(Locale.US)) == false) goto L15;
        return true;
    L15:
        return false;
    L14:
        return false;
    L8:
        e = move-exception;
        e.printStackTrace();
        return false;
    }

    public static String a(String r3, String r4, String r5) {
    L11:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return r3;
    L3:
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L13:
        return r3;
    L5:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        if (TextUtils.isEmpty(r5) == true) goto L13;
        HashMap r6 = new HashMap();     // Catch: Exception -> L11
        r6.put(r4, r5);     // Catch: Exception -> L11
        return a(r3, r6);
    }

    public static synchronized String d(String r3) {
        monitor-enter(v0.class);
        String r4 = com.mbridge.msdk.foundation.controller.c.n().b() + "_" + r3;     // Catch: Throwable -> L11
        Map<String, String> r5 = f54255e;     // Catch: Throwable -> L11
        if (r5 != null) goto L7;
    L13:
        monitor-exit(v0.class);
        return null;
    L7:
        if (r5.containsKey(r4) == false) goto L13;
        String r6 = f54255e.get(r4);     // Catch: Throwable -> L11
        monitor-exit(v0.class);
        return r6;
    L11:
        th = move-exception;
        throw th;
    }

    public static <T extends String> boolean j(T r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        if (r3.length() <= 0) goto L9;
        return true;
    L9:
        return false;
    }

    public static int f(String r3) {
        Object r4 = m0.d(r3);     // Catch: Throwable -> L4
        return ((Integer) Class.forName("com.tencent.mm.opensdk.openapi.IWXAPI").getMethod("getWXAppSupportAPI", null).invoke(r4, null)).intValue();
    L4:
        th = move-exception;
        q0.b("SameTools", th.getMessage());
        return 0;
    }

    public static Object g(String r6) {
        if (TextUtils.isEmpty(r6) == false) goto L20;
        return null;
    L20:
        return Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory").getMethod("createWXAPI", new Class[]{Context.class, String.class}).invoke(null, new Object[]{com.mbridge.msdk.foundation.controller.c.n().d(), r6});
    L13:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
    L19:
        return null;
    L9:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
    L11:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
    L7:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        goto L19
    }

    public static boolean h(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L16;
        return false;
    L16:
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L11
        if (r4 == null) goto L13;
        String r5 = r4.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_CAN_ANIM);     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r5) == true) goto L13;
        return r5.equals("1");
    L13:
        return false;
    L11:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return false;
    }

    public static boolean i(String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L35;
        return false;
    L35:
        Uri r5 = Uri.parse(r4);     // Catch: Exception -> L16 Throwable -> L30
        if (r5 == null) goto L27;
        String r3 = r5.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW);     // Catch: Exception -> L16 Throwable -> L30
        if (TextUtils.isEmpty(r3) == false) goto L31;
    L18:
        boolean r6 = false;
    L33:
        if (TextUtils.isEmpty(r5.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_NATMP)) == true) goto L23;
        return true;
    L23:
        return r6;
    L24:
        e = e;
    L28:
        q0.b("SameTools", e.getMessage());     // Catch: Throwable -> L26
        return false;
    L39:
        return r6;
    L31:
        int r7 = Integer.parseInt(r3);     // Catch: Exception -> L12 Throwable -> L30
    L13:
        if ((r7 % 2) != 0) goto L18;
        r6 = true;
        goto L33
    L12:
        r7 = -1;
        goto L13
    L27:
        return false;
    L16:
        e = e;
        r6 = false;
    L40:
        return false;
    }

    public static boolean j() {
    L17:
        th = move-exception;
        q0.b("SameTools", th.getMessage());
        return false;
    L4:
        if (com.mbridge.msdk.foundation.controller.c.n().d() != null) goto L6;
        return false;
    L6:
        String r3 = System.getProperty("http.proxyHost");     // Catch: Throwable -> L17
        String r4 = System.getProperty("http.proxyPort");     // Catch: Throwable -> L17
        if (r4 != null) goto L10;
        r4 = "-1";
    L10:
        int r5 = Integer.parseInt(r4);     // Catch: Throwable -> L17
        q0.a("address = ", r3 + "~");     // Catch: Throwable -> L17
        q0.a("port = ", r5 + "~");     // Catch: Throwable -> L17
        if (TextUtils.isEmpty(r3) == false) goto L13;
    L16:
        return false;
    L13:
        if (r5 == (-1)) goto L16;
        return true;
    }

    public static boolean l(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L16;
        return false;
    L16:
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L11
        if (r4 == null) goto L13;
        String r5 = r4.getQueryParameter(MBridgeConstans.ENDCARD_URL_IS_PLAYABLE);     // Catch: Exception -> L11
        if (TextUtils.isEmpty(r5) == true) goto L13;
        return r5.equals("0");
    L13:
        return false;
    L11:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return false;
    }

    public static String c(String r6) {
        if (TextUtils.isEmpty(r6) == true) goto L40;
        ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.c> r7 = com.mbridge.msdk.foundation.same.buffer.b.c(r6);
        if (r7 != null) goto L8;
        return "";
    L8:
        if (r7.size() <= 0) goto L38;
        ArrayList r3 = new ArrayList();
        Iterator<com.mbridge.msdk.foundation.entity.c> r8 = r7.values().iterator();
    L11:
        if (r8.hasNext() == false) goto L22;
        com.mbridge.msdk.foundation.entity.c r4 = r8.next();
        if (r4 == null) goto L11;
        if (a(r4.e(), r4.f()) == false) goto L11;
        List<String> r5 = r4.c();
        if (r5 == null) goto L11;
        if (r5.size() <= 0) goto L11;
        r3.addAll(r5);
        goto L11
    L22:
        if (r3.size() <= 0) goto L39;
        HashSet r9 = new HashSet(r3);
        r3.clear();
        r3.addAll(r9);
        return r3.toString();
    L39:
        return "";
    L38:
        return "";
    L40:
        return "";
    }

    public static BitmapDrawable n(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L13;
        return null;
    L13:
        byte[] r4 = Base64.decode(r3, 0);     // Catch: Throwable -> L10
        Bitmap r5 = BitmapFactory.decodeByteArray(r4, 0, r4.length);     // Catch: Throwable -> L10
        if (r5 == null) goto L12;
        BitmapDrawable r6 = new BitmapDrawable(r5);     // Catch: Throwable -> L10
        Shader.TileMode r7 = Shader.TileMode.REPEAT;     // Catch: Throwable -> L10
        r6.setTileModeXY(r7, r7);     // Catch: Throwable -> L10
        return r6;
    L12:
        return null;
    L10:
        th = move-exception;
        th.printStackTrace();
        goto L12
    }

    public static String d() {
        String r3 = UUID.randomUUID().toString() + System.currentTimeMillis();     // Catch: Throwable -> L5
    L8:
        if (a1.a(r3) == true) goto L10;
        return r3;
    L10:
        return System.currentTimeMillis() + "";
    L5:
        th = move-exception;
        th.printStackTrace();
        r3 = "";
        goto L8
    }

    public static double m(String r3) {
    L6:
        e = move-exception;
        e.printStackTrace();
        return 0.0d;
    L3:
        if (TextUtils.isEmpty(r3) == true) goto L12;
        return Double.parseDouble(r3);
    L12:
        return 0.0d;
    }

    public static String a(String r5, Map<String, String> r6) {
    L23:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return r5;
    L3:
        if (TextUtils.isEmpty(r5) == true) goto L53;
        if (r6 == null) goto L54;
        StringBuilder r3 = new StringBuilder(r5);     // Catch: Exception -> L23
        Iterator<Map.Entry<String, String>> r7 = r6.entrySet().iterator();     // Catch: Exception -> L23
    L8:
        if (r7.hasNext() == false) goto L29;
        Map.Entry<String, String> r4 = r7.next();     // Catch: Exception -> L23
        if (r4 == null) goto L8;
        if (TextUtils.isEmpty(r4.getKey()) == true) goto L8;
        if (TextUtils.isEmpty(r4.getValue()) == true) goto L8;
        String r8 = r4.getValue();     // Catch: Exception -> L23
        if (r5.contains(r4.getKey()) == true) goto L21;
        if (r8.equals("0") == true) goto L8;
        r3.append(r4.getKey() + r4.getValue());     // Catch: Exception -> L23
        goto L8
    L21:
        if (r8.equals("0") == true) goto L22;
        r3 = new StringBuilder(r5.replaceAll("(" + r4.getKey() + "[^&]*)", r4.getKey() + r4.getValue()));     // Catch: Exception -> L23
        goto L8
    L22:
        r3 = new StringBuilder(r5.replaceAll("(" + r4.getKey() + "[^&]*)", ""));     // Catch: Exception -> L23
        goto L8
    L29:
        return r3.toString();
    L54:
        return r5;
    L53:
        return r5;
    }

    public static final synchronized String e(String r9) {
        monitor-enter(v0.class);
        String r10 = com.mbridge.msdk.foundation.controller.c.n().b() + "_" + r9;     // Catch: Throwable -> L7 Exception -> L9
        com.mbridge.msdk.setting.g r3 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Throwable -> L7 Exception -> L9
        int r4 = 0;
        if (r3 == null) goto L11;
        boolean r5 = r3.E0();     // Catch: Throwable -> L7 Exception -> L9
        boolean r6 = r3.L0();     // Catch: Throwable -> L7 Exception -> L9
        int r7 = Math.max(0, r3.f0());     // Catch: Throwable -> L7 Exception -> L9
    L12:
        if (r6 == false) goto L71;
        if (r7 == 0) goto L71;
        if (r5 == false) goto L23;
        Map<String, String> r8 = f54254d;     // Catch: Throwable -> L7 Exception -> L9
        if (r8 == null) goto L23;
        if (r8.containsKey(r10) == false) goto L23;
        String r11 = f54254d.get(r10);     // Catch: Throwable -> L7 Exception -> L9
        monitor-exit(v0.class);
        return r11;
    L23:
        StringBuilder r12 = new StringBuilder("");     // Catch: Throwable -> L7 Exception -> L9
        StackTraceElement[] r13 = new Exception().getStackTrace();     // Catch: Throwable -> L7 Exception -> L9
        if (r13 == null) goto L75;
        if (r13.length <= 0) goto L75;
        List<String> r14 = a(r13);     // Catch: Throwable -> L7 Exception -> L9
        Collections.reverse(r14);     // Catch: Throwable -> L7 Exception -> L9
        Iterator<String> r15 = r14.iterator();     // Catch: Throwable -> L7 Exception -> L9
        ArrayList r16 = new ArrayList();     // Catch: Throwable -> L7 Exception -> L9
    L29:
        if (r15.hasNext() == false) goto L43;
        String r17 = r15.next();     // Catch: Throwable -> L7 Exception -> L9
        if (r17.startsWith(MBridgeConstans.APPLICATION_STACK_COM_ANDROID) == true) goto L29;
        if (r17.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_OS) == true) goto L29;
        if (r17.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_APP) == true) goto L29;
        if (r17.startsWith(MBridgeConstans.APPLICATION_STACK_REFLECT_METHOD) == true) goto L29;
        if (r17.startsWith(MBridgeConstans.APPLICATION_STACK_ANDROID_VIEW) == true) goto L29;
        if (r16.contains(r17) == true) goto L29;
        r16.add(r17);     // Catch: Throwable -> L7 Exception -> L9
        goto L29
    L43:
        int r18 = Math.min(r16.size(), r7);     // Catch: Throwable -> L7 Exception -> L9
        if (r18 <= 0) goto L51;
    L45:
        if (r4 >= r18) goto L51;
        r12.append((String) r16.get(r4));     // Catch: Throwable -> L7 Exception -> L9
        if (r4 >= (r18 - 1)) goto L49;
        r12.append("|");     // Catch: Throwable -> L7 Exception -> L9
    L49:
        r4 = r4 + 1;     // Catch: Throwable -> L7 Exception -> L9
    L51:
        if (TextUtils.isEmpty(r12.toString()) == true) goto L53;
        JSONObject r19 = new JSONObject();     // Catch: Throwable -> L7 Exception -> L9
        r19.put("1", r12.toString());     // Catch: Throwable -> L7 Exception -> L9
    L54:
        if (r19 == null) goto L68;
        if (r19.length() <= 0) goto L68;
        String r20 = com.mbridge.msdk.foundation.tools.a.b(r19.toString());     // Catch: Throwable -> L7 Exception -> L9
        if (r5 == true) goto L60;
    L65:
        monitor-exit(v0.class);
        return r20;
    L60:
        if (TextUtils.isEmpty(r20) == true) goto L65;
        if (f54254d != null) goto L64;
        f54254d = new HashMap();     // Catch: Throwable -> L7 Exception -> L9
    L64:
        f54254d.put(r10, r20);     // Catch: Throwable -> L7 Exception -> L9
    L68:
        monitor-exit(v0.class);
        return "";
    L53:
        r19 = null;
    L75:
        monitor-exit(v0.class);
        return "";
    L71:
        monitor-exit(v0.class);
        return "";
    L11:
        r5 = true;
        r7 = 3;
        r6 = false;
    L7:
        th = move-exception;
        throw th;
    L9:
        e = move-exception;
        q0.b("SameTools", e.getMessage());     // Catch: Throwable -> L7
        goto L75
    }

    public static <T extends String> boolean k(T r3) {
        if (r3 != null) goto L4;
        return true;
    L4:
        if (r3.length() == 0) goto L10;
        return false;
    L10:
        return true;
    }

    public static int b(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L22;
        return -1;
    L22:
        Uri r4 = Uri.parse(r3);     // Catch: Exception -> L10
        if (r4 == null) goto L16;
        String r5 = r4.getQueryParameter(MBridgeConstans.DYNAMIC_VIEW_KEY_DY_VIEW);     // Catch: Exception -> L10
        if (TextUtils.isEmpty(r5) == false) goto L12;
        r5 = r4.getQueryParameter("view");     // Catch: Exception -> L10
    L12:
        if (TextUtils.isEmpty(r5) == true) goto L16;
        return Integer.parseInt(r5);
    L16:
        return -1;
    L10:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return -1;
    }

    public static void f() {
        HandlerThread r3 = new HandlerThread("mb_db_thread");     // Catch: Throwable -> L4
        r3.start();     // Catch: Throwable -> L4
        Handler r4 = new Handler(r3.getLooper());     // Catch: Throwable -> L4
        MBDownloadConfig.Builder r5 = new MBDownloadConfig.Builder();     // Catch: Throwable -> L4
        r5.setDatabaseHandler(r4);     // Catch: Throwable -> L4
        r5.setDatabaseOpenHelper(new b());     // Catch: Throwable -> L4
        r5.setLogger(new c());     // Catch: Throwable -> L4
        ResourceConfig r6 = new ResourceConfig.Builder().setMaxStorageSpace(100).setMaxStorageTime(259200000).build();     // Catch: Throwable -> L4
        MBDownloadManager.getInstance().initialize(com.mbridge.msdk.foundation.controller.c.n().d(), r5.build(), r6);     // Catch: Throwable -> L4
        return;
    L4:
        th = move-exception;
        q0.b("SameTools", th.getMessage());
    }

    public static boolean h() {
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    public static synchronized int d(Context r3, String r4) {
        monitor-enter(v0.class);
        if (r3 != null) goto L22;
    L12:
        if (r3 != null) goto L15;
        ?? r5 = 5;
    L18:
        monitor-exit(v0.class);
        return r5;
    L9:
        th = move-exception;
        throw th;
    L15:
        if (TextUtils.isEmpty(r4) == false) goto L17;
        r5 = 2;
        goto L18
    L17:
        r5 = 4;
        goto L18
    L22:
        if (TextUtils.isEmpty(r4) == true) goto L12;
        r5 = a(r4, r3);     // Catch: Throwable -> L9 Exception -> L11
    L11:
        r5 = 3;
        goto L18
    }

    public static boolean g() {
        if (TextUtils.isEmpty(com.mbridge.msdk.foundation.controller.c.n().j()) == false) goto L11;
        return false;
    L11:
        Class.forName("com.tencent.mm.opensdk.openapi.WXAPIFactory");     // Catch: ClassNotFoundException -> L8
        Class.forName("com.tencent.mm.opensdk.modelbiz.WXLaunchMiniProgram");     // Catch: ClassNotFoundException -> L8
        return true;
    L8:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return false;
    }

    public static boolean i() {
        ConnectivityManager r3 = h0.a();     // Catch: Exception -> L11
        if (r3 != null) goto L6;
        return false;
    L6:
        NetworkInfo r4 = r3.getNetworkInfo(17);     // Catch: Exception -> L11
        if (r4 != null) goto L9;
        return false;
    L9:
        return r4.isConnected();
    L11:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return false;
    }

    public static synchronized void d(String r3, String r4) {
        monitor-enter(v0.class);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (f54255e != null) goto L9;
        f54255e = new HashMap();     // Catch: Throwable -> L7
    L9:
        f54255e.put(com.mbridge.msdk.foundation.controller.c.n().b() + "_" + r3, r4);     // Catch: Throwable -> L7
        monitor-exit(v0.class);
    }

    public static String b(int r4) {
        com.mbridge.msdk.setting.g r3 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Exception -> L23
        if (r3 != null) goto L5;
        r3 = com.mbridge.msdk.setting.h.b().a();     // Catch: Exception -> L23
    L5:
        JSONArray r5 = new JSONArray();     // Catch: Exception -> L23
        if (r3 == null) goto L20;
        if (r3.m() != 1) goto L20;
        String[] r6 = com.mbridge.msdk.foundation.db.middle.a.b().a();     // Catch: Exception -> L23
        if (r6 == null) goto L20;
        int r7 = r6.length;     // Catch: Exception -> L23
        if (r7 <= r4) goto L16;
        if (r4 == 0) goto L16;
        int r8 = r7 - r4;     // Catch: Exception -> L23
    L17:
        if (r8 >= r7) goto L20;
        r5.put(r6[r8]);     // Catch: Exception -> L23
        r8 = r8 + 1;     // Catch: Exception -> L23
    L16:
        r8 = 0;
    L20:
        if (r5.length() <= 0) goto L31;
        return a(r5);
    L31:
        return "";
    L23:
        e = move-exception;
        e.printStackTrace();
        return "";
    }

    public static String a(String r3) {
    L6:
        th = move-exception;
        q0.b("SameTools", th.getMessage(), th);
        return "";
    L3:
        if (a1.b(r3) == false) goto L12;
        return URLEncoder.encode(r3, "utf-8");
    L12:
        return "";
    }

    public static final String c() {
        return MIMManager.b().d();
    }

    public static synchronized boolean c(Context r3, String r4) {
        monitor-enter(v0.class);
        if (r3 != null) goto L16;
    L13:
        monitor-exit(v0.class);
        return false;
    L16:
    L10:
        th = move-exception;
        throw th;
    L6:
        if (TextUtils.isEmpty(r4) == true) goto L13;
        boolean r5 = a(r4, r3);     // Catch: Throwable -> L10
        monitor-exit(v0.class);
        return r5;
    }

    public static void a(ImageView r3) {
        if (r3 != null) goto L12;
        return;
    L12:
        r3.setImageResource(0);     // Catch: Throwable -> L7
        r3.setImageDrawable(null);     // Catch: Throwable -> L7
        r3.setImageURI(null);     // Catch: Throwable -> L7
        r3.setImageBitmap(null);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L14;
        th.printStackTrace();
        return;
    }

    public static boolean c(String r3, String r4) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L15:
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L15;
        Uri r5 = Uri.parse(r4);     // Catch: Exception -> L13 Throwable -> L16
        if (r5 == null) goto L15;
        if (TextUtils.isEmpty(r5.getQueryParameter(r3)) == true) goto L15;
        return true;
    L13:
        e = move-exception;
        q0.b("SameTools", e.getMessage());     // Catch: Throwable -> L16
        goto L15
    }

    public static JSONArray b(Context r6, String r7) {
        JSONArray r8 = new JSONArray();
        com.mbridge.msdk.setting.g r3 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Exception -> L6
        if (r3 != null) goto L8;
        r3 = com.mbridge.msdk.setting.h.b().a();     // Catch: Exception -> L6
    L8:
        if (r3 != null) goto L10;
    L17:
        return r8;
    L10:
        if (r3.m() != 1) goto L17;
        q0.c("SameTools", "fqci cfc:" + r3.m());     // Catch: Exception -> L6
        String[] r4 = com.mbridge.msdk.foundation.db.middle.a.b().a();     // Catch: Exception -> L6
        if (r4 == null) goto L17;
        int r5 = r4.length;     // Catch: Exception -> L6
        int r9 = 0;
    L14:
        if (r9 >= r5) goto L17;
        String r10 = r4[r9];     // Catch: Exception -> L6
        q0.c("SameTools", "cfc campaignIds:" + r4);     // Catch: Exception -> L6
        r8.put(r10);     // Catch: Exception -> L6
        r9 = r9 + 1;
    L6:
        e = move-exception;
        e.printStackTrace();
        return r8;
    }

    public static final void a(int r4, ImageView r5, CampaignEx r6, Context r7, boolean r8, com.mbridge.msdk.foundation.feedback.a r9) {
        if (r5 == null) goto L37;
        if (r6 != null) goto L6;
        return;
    L6:
        q0.a("configPrivacyButton", "configPrivacyButton");
        if (r6.getPrivacyButtonTemplateVisibility() != 0) goto L9;
        boolean r3 = true;
    L10:
        q0.a("configPrivacyButton", "privacyButtonVisibilityGone: " + r3 + " isIgnoreCampaignPrivacyConfig: " + r8);
        if (r8 == true) goto L19;
        if (r3 == false) goto L19;
        r5.setVisibility(8);     // Catch: Exception -> L15
        return;
    L15:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return;
    L19:
        if (TextUtils.isEmpty(a(r6)) == false) goto L35;
        r5.setVisibility(8);     // Catch: Exception -> L22
        return;
    L22:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return;
    L35:
        r5.setVisibility(0);     // Catch: Exception -> L27
    L29:
        r5.setOnClickListener(new a(r5, r6, r9, r4));
        return;
    L27:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        goto L29
    L9:
        r3 = false;
        goto L10
    }

    public static boolean c(CampaignEx r3) {
        if (r3 != null) goto L12;
    L11:
        return false;
    L12:
        if (r3.getRetarget_offer() != 1) goto L8;
        return true;
    L8:
        return false;
    L9:
        e = move-exception;
        e.printStackTrace();
        goto L11
    }

    public static int c(Context r3, float r4) {
        return (int) ((r4 * r3.getResources().getDisplayMetrics().scaledDensity) + 0.5f);
    }

    public static int b() {
        int r3 = f54251a;
        f54251a = r3 + 1;
        return r3;
    }

    public static boolean b(CampaignEx r3) {
        if (r3 != null) goto L4;
        return false;
    L4:
        return !TextUtils.isEmpty(r3.getDeepLinkURL());
    }

    public static boolean b(String r3, Context r4) {
        if (r4.getPackageManager().checkPermission(r3, r4.getPackageName()) != 0) goto L7;
        return true;
    L7:
        return false;
    }

    public static String a(CampaignEx r3) {
        String r4 = "";
        if (r3 == null) goto L8;
        r4 = r3.getPrivacyUrl();     // Catch: Exception -> L5
    L5:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return r4;
    L8:
        if (TextUtils.isEmpty(r4) == false) goto L14;
        if (r3 == null) goto L14;
        CampaignEx.a r5 = r3.getAdchoice();     // Catch: Exception -> L5
        if (r5 == null) goto L14;
        r4 = r5.h();     // Catch: Exception -> L5
    L14:
        if (TextUtils.isEmpty(r4) == false) goto L19;
        com.mbridge.msdk.setting.g r6 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());     // Catch: Exception -> L5
        if (r6 == null) goto L19;
        r4 = r6.c();     // Catch: Exception -> L5
    L19:
        if (TextUtils.isEmpty(r4) == false) goto L22;
        return com.mbridge.msdk.foundation.same.net.utils.d.h().f53902g;
    L22:
        return r4;
    }

    public static List<String> b(JSONArray r5) {
        if (r5 != null) goto L19;
    L18:
        return null;
    L19:
    L13:
        th = move-exception;
        q0.b("SameTools", th.getMessage(), th);
        goto L18
    L5:
        if (r5.length() <= 0) goto L18;
        ArrayList r3 = new ArrayList();     // Catch: Throwable -> L13
        int r4 = 0;
    L8:
        if (r4 >= r5.length()) goto L16;
        String r6 = r5.optString(r4);     // Catch: Throwable -> L13
        if (a1.b(r6) == false) goto L15;
        r3.add(r6);     // Catch: Throwable -> L13
    L15:
        r4 = r4 + 1;
        goto L8
    L16:
        return r3;
    }

    public static int e() {
        return ((Integer) Class.forName("com.tencent.mm.opensdk.constants.Build").getField("SDK_INT").get(null)).intValue();
    L4:
        th = move-exception;
        q0.b("SameTools", th.getMessage());
        return 0;
    }

    public static int e(String r3, String r4) {
        return a(r3, r4, 0);
    }

    public static int b(Context r3, float r4) {
        float r5 = 2.5f;
        if (r3 == null) goto L12;
        float r6 = r3.getResources().getDisplayMetrics().density;     // Catch: Exception -> L9
        if (r6 == 0.0f) goto L12;
        r5 = r6;
    L9:
        e = move-exception;
        e.printStackTrace();
    L12:
        return (int) ((r4 / r5) + 0.5f);
    }

    public static String b(String r4, String r5, String r6) {
        if (TextUtils.isEmpty(r4) == false) goto L5;
    L28:
        return r4;
    L5:
        if (TextUtils.isEmpty(r5) == true) goto L28;
        if (TextUtils.isEmpty(r6) == true) goto L28;
        JSONObject r3 = new JSONObject(r4);     // Catch: Exception -> L18
        JSONObject r7 = r3.getJSONObject("device");     // Catch: Exception -> L18
        if (r7 == null) goto L28;
        if (r7.has(r5) == false) goto L22;
        if (r6.equals("0") == false) goto L20;
        r7.remove(r5);     // Catch: Exception -> L18
    L26:
        return r3.toString();
    L20:
        r7.put(r5, r6);     // Catch: Exception -> L18
        goto L26
    L22:
        if (r6.equals("0") == true) goto L28;
        r7.put(r5, r6);     // Catch: Exception -> L18
    L18:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        goto L28
    }

    public static void a(CampaignEx r3, com.mbridge.msdk.foundation.feedback.a r4, int r5, String r6) {
        if (r3 != null) goto L9;
        return;
    L9:
        String r7 = r3.getCampaignUnitId() + "_" + r5;     // Catch: Throwable -> L6
        com.mbridge.msdk.foundation.feedback.b.b().d(r7);     // Catch: Throwable -> L6
        com.mbridge.msdk.foundation.feedback.b.b().a(r7, r3);     // Catch: Throwable -> L6
        com.mbridge.msdk.foundation.feedback.b.b().a(r7, r4);     // Catch: Throwable -> L6
        com.mbridge.msdk.foundation.feedback.b.b().a(r7, r5);     // Catch: Throwable -> L6
        com.mbridge.msdk.foundation.feedback.b.b().a(r7, r6);     // Catch: Throwable -> L6
        com.mbridge.msdk.foundation.feedback.b.b().b(r7).p();     // Catch: Throwable -> L6
        return;
    L6:
        th = move-exception;
        q0.b("SameTools", "feedback error", th);
    }

    public static int a(Context r3, float r4) {
        if (r3 != null) goto L5;
        return 0;
    L5:
        Resources r5 = r3.getResources();
        if (r5 != null) goto L9;
        return 0;
    L9:
        return (int) ((r4 * r5.getDisplayMetrics().density) + 0.5f);
    }

    public static String b(String r7, String r8) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
    L12:
        return null;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L12;
        byte[] r3 = new byte[32];     // Catch: Exception -> L10
        byte[] r4 = new byte[12];     // Catch: Exception -> L10
        byte[] r9 = MessageDigest.getInstance("SHA-384").digest(r8.getBytes("UTF-8"));     // Catch: Exception -> L10
        System.arraycopy(r9, 0, r3, 0, 32);     // Catch: Exception -> L10
        System.arraycopy(r9, 32, r4, 0, 12);     // Catch: Exception -> L10
        return com.mbridge.msdk.foundation.tools.b.b(r7, r3, r4);
    L10:
        e = move-exception;
        q0.b("SameTools", "AES 加密失败: " + e.getMessage(), e);
        goto L12
    }

    public static double a(Double r3) {
        String r4 = new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.US)).format(r3);     // Catch: Exception -> L6
        if (a1.b(r4) == false) goto L12;
        return Double.parseDouble(r4);
    L12:
        return 0.0d;
    L6:
        e = move-exception;
        e.printStackTrace();
        return 0.0d;
    }

    public static long a(File r4) throws Exception {
        long r3 = 0;
        FileInputStream r5 = null;
    L11:
        th = th;
    L17:
        if (r5 != null) goto L28;
    L19:
        throw th;
    L28:
        r5.close();     // Catch: Exception -> L24
        goto L19
    L4:
        if (r4.exists() == false) goto L13;
        FileInputStream r6 = new FileInputStream(r4);     // Catch: Throwable -> L11 Exception -> L25
        r3 = r6.available();     // Catch: Throwable -> L8 Exception -> L10
        r5 = r6;
    L14:
        if (r5 != null) goto L26;
        return r3;
    L26:
        r5.close();     // Catch: Exception -> L23
    L22:
        return r3;
    L10:
        r5 = r6;
    L8:
        th = th;
        r5 = r6;
        goto L17
    L13:
        r4.createNewFile();     // Catch: Throwable -> L11 Exception -> L25
    L20:
        if (r5 == null) goto L22;
        goto L22
    }

    public static String a(JSONArray r4) {
        if (r4 != null) goto L5;
        return "";
    L5:
        String r3 = com.mbridge.msdk.foundation.controller.c.n().b();
        com.mbridge.msdk.setting.g r5 = com.mbridge.msdk.setting.h.b().d(r3);
        if (r5 != null) goto L8;
        r5 = com.mbridge.msdk.setting.h.b().a();
    L8:
        int r6 = r5.X();
        if (r4.length() <= r6) goto L20;
        JSONArray r7 = new JSONArray();
        int r8 = 0;
    L11:
        if (r8 >= r6) goto L18;
        r7.put(r4.get(r8));     // Catch: JSONException -> L14
    L16:
        r8 = r8 + 1;
    L14:
        e = move-exception;
        e.printStackTrace();
        goto L16
    L18:
        return r7.toString();
    L20:
        return r4.toString();
    }

    public static String a(Context r3, String r4) {
        String r5 = "";
        JSONArray r6 = b(r3, r4);     // Catch: Exception -> L6
        if (r6.length() <= 0) goto L8;
        r5 = a(r6);     // Catch: Exception -> L6
    L8:
        q0.c("SameTools", "get excludes:" + r5);     // Catch: Exception -> L6
        return r5;
    L6:
        e = move-exception;
        e.printStackTrace();
        return r5;
    }

    private static boolean a(long r7, long r9) {
        long r3 = System.currentTimeMillis();
        if (r7 > 0) goto L5;
        com.mbridge.msdk.setting.g r8 = com.mbridge.msdk.setting.h.b().d(com.mbridge.msdk.foundation.controller.c.n().b());
        if (r8 != null) goto L12;
        r8 = com.mbridge.msdk.setting.h.b().a();
    L12:
        if ((r9 + (r8.c0() * 1000)) < r3) goto L14;
        return true;
    L14:
        return false;
    L5:
        if ((r9 + (r7 * 1000)) < r3) goto L7;
        return true;
    L7:
        return false;
    }

    public static final int a() {
        if (f54252b != null) goto L9;
        f54252b = MIMManager.b().e();     // Catch: Exception -> L6
    L6:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
    L9:
        if (f54252b != null) goto L11;
        return -1;
    L11:
        if (f54252b.booleanValue() == false) goto L13;
        return 1;
    L13:
        return 0;
    }

    public static synchronized String a(Context r3, String r4, String r5) {
        monitor-enter(v0.class);
        StringBuilder r6 = new StringBuilder(r5);     // Catch: Throwable -> L7
        r6.append(a(r5, r3, r4));     // Catch: Throwable -> L7 Exception -> L14
    L9:
        String r7 = r6.toString();     // Catch: Throwable -> L7
        monitor-exit(v0.class);
        return r7;
    L7:
        th = move-exception;
        throw th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v1, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v3, types: [boolean] */
    private static synchronized String a(String r3, Context r4, String r5) {
        monitor-enter(v0.class);
        Set<String> r6 = Uri.parse(r3).getQueryParameterNames();     // Catch: Throwable -> L9 Exception -> L13
        if (r6 != null) goto L7;
    L11:
        StringBuilder r7 = new StringBuilder("?rtins_type=");     // Catch: Throwable -> L9 Exception -> L13
    L26:
        r4 = a(r5, r4);     // Catch: Throwable -> L9 Exception -> L19
    L13:
        r7 = new StringBuilder("&rtins_type=");     // Catch: Throwable -> L9
        goto L26
    L15:
        if (r4 == 0) goto L17;
        r7.append(1);     // Catch: Throwable -> L9 Exception -> L19
    L21:
        String r8 = r7.toString();     // Catch: Throwable -> L9
        monitor-exit(v0.class);
        return r8;
    L17:
        r7.append(2);     // Catch: Throwable -> L9 Exception -> L19
        goto L21
    L20:
        r7.append(0);     // Catch: Throwable -> L9
        goto L21
    L7:
        if (r6.size() <= 0) goto L11;
        r7 = new StringBuilder("&rtins_type=");     // Catch: Throwable -> L9 Exception -> L13
    L9:
        th = move-exception;
        throw th;
    L30:
        r7 = new StringBuilder("&rtins_type=");     // Catch: Throwable -> L9
        goto L26
    }

    static boolean a(String r3, Context r4) {
        if (r4 != null) goto L5;
    L17:
        return false;
    L5:
        if (TextUtils.isEmpty(r3) == true) goto L17;
        PackageManager r5 = r4.getPackageManager();     // Catch: Throwable -> L13
        if (r5 != null) goto L10;
        return false;
    L10:
        if (r5.getPackageInfo(r3, 1) == null) goto L17;
        return true;
    L13:
        th = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L17;
        q0.a("SameTools", th.getMessage());
        goto L17
    }

    public static List<String> a(StackTraceElement[] r4) {
        ArrayList r3 = new ArrayList();
        if (r4 != null) goto L5;
    L9:
        return r3;
    L5:
        if (r4.length <= 0) goto L9;
        int r5 = r4.length;
        int r6 = 0;
    L7:
        if (r6 >= r5) goto L9;
        r3.add(r4[r6].getClassName());
        r6 = r6 + 1;
        goto L7
    }

    public static ImageView a(ImageView r3, BitmapDrawable r4, DisplayMetrics r5) {
        r4.setTargetDensity(r5);     // Catch: Exception -> L4
        r3.setBackground(r4);     // Catch: Exception -> L4
        r3.setClickable(false);     // Catch: Exception -> L4
        r3.setFocusable(false);     // Catch: Exception -> L4
        return r3;
    L4:
        e = move-exception;
        e.printStackTrace();
        return r3;
    }

    public static void a(View r3) {
        if (r3 != null) goto L10;
        return;
    L10:
        r3.setSystemUiVisibility(4102);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        th.printStackTrace();
    }

    public static void a(String r4, CampaignEx r5, int r6) {
    L9:
        e = move-exception;
        if (MBridgeConstans.DEBUG == false) goto L19;
        q0.b("SameTools", e.getMessage());
        return;
    L19:
        return;
    L3:
        if (TextUtils.isEmpty(r4) == true) goto L16;
        if (r5 != null) goto L6;
        return;
    L6:
        if (com.mbridge.msdk.foundation.controller.c.n().d() == null) goto L18;
        com.mbridge.msdk.foundation.db.i r3 = com.mbridge.msdk.foundation.db.i.a(com.mbridge.msdk.foundation.db.g.a(com.mbridge.msdk.foundation.controller.c.n().d()));     // Catch: Exception -> L9
        com.mbridge.msdk.foundation.entity.f r7 = new com.mbridge.msdk.foundation.entity.f();     // Catch: Exception -> L9
        r7.a(System.currentTimeMillis());     // Catch: Exception -> L9
        r7.b(r4);     // Catch: Exception -> L9
        r7.a(r5.getId());     // Catch: Exception -> L9
        r7.a(r6);     // Catch: Exception -> L9
        r3.a(r7);     // Catch: Exception -> L9
        return;
    L18:
        return;
    }

    public static boolean a(JSONObject r3) {
        if (r3 != null) goto L6;
        return false;
    L6:
        if (r3.length() != 0) goto L9;
        return false;
    L9:
        if (r3.optInt("v", -1) == (-1)) goto L11;
        return false;
    L11:
        return true;
    }

    public static int a(Object r3) {
        if (r3 == null) goto L13;
    L7:
        th = move-exception;
        q0.b("SameTools", th.getMessage(), th);
        return 0;
    L4:
        if ((r3 instanceof String) == false) goto L14;
        return Integer.parseInt((String) r3);
    L14:
        return 0;
    L13:
        return 0;
    }

    public static int a(String r3, String r4, int r5) {
        if (TextUtils.isEmpty(r3) == false) goto L18;
    L15:
        return r5;
    L18:
        Uri r6 = Uri.parse(r3);     // Catch: Exception -> L13
        if (r6 == null) goto L15;
        String r7 = r6.getQueryParameter(r4);     // Catch: Exception -> L13
        if (TextUtils.isEmpty(r7) == true) goto L15;
        return (int) Math.round(Double.valueOf(String.valueOf(r7)).doubleValue());
    L13:
        e = move-exception;
        q0.b("SameTools", e.getMessage());
        return r5;
    }

    public static String a(String r7, String r8) {
        if (TextUtils.isEmpty(r7) == false) goto L5;
    L12:
        return null;
    L5:
        if (TextUtils.isEmpty(r8) == true) goto L12;
        byte[] r3 = new byte[32];     // Catch: Exception -> L10
        byte[] r4 = new byte[12];     // Catch: Exception -> L10
        byte[] r9 = MessageDigest.getInstance("SHA-384").digest(r8.getBytes("UTF-8"));     // Catch: Exception -> L10
        System.arraycopy(r9, 0, r3, 0, 32);     // Catch: Exception -> L10
        System.arraycopy(r9, 32, r4, 0, 12);     // Catch: Exception -> L10
        return com.mbridge.msdk.foundation.tools.b.a(r7, r3, r4);
    L10:
        e = move-exception;
        q0.b("SameTools", "AES 加密失败: " + e.getMessage(), e);
        goto L12
    }

    public static String a(byte[] r6) throws IOException {
        if (r6 != null) goto L4;
        return null;
    L4:
        if (r6.length == 0) goto L15;
        ByteArrayOutputStream r3 = new ByteArrayOutputStream();
        ByteArrayInputStream r4 = new ByteArrayInputStream(r6);
        GZIPInputStream r7 = new GZIPInputStream(r4);
        byte[] r5 = new byte[1024];
    L7:
        int r8 = r7.read(r5, 0, 1024);
        if (r8 <= 0) goto L10;
        r3.write(r5, 0, r8);
        goto L7
    L10:
        r7.close();
        r4.close();
        r3.flush();
        r3.close();
        return r3.toString();
    L15:
        return null;
    }
}
