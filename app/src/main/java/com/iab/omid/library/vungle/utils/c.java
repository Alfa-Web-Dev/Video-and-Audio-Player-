package com.iab.omid.library.vungle.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.facebook.internal.ServerProtocol;
import com.iab.omid.library.vungle.adsession.OutputDeviceStatus;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final ExecutorService f46129a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static WindowManager f46130b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile Point f46131c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static DisplayManager.DisplayListener f46132d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static String[] f46133e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f46134f;

    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Point r3 = c.a();
            if (r3 == null) goto L6;
            c.a(r3);
            return;
        }
    }

    public class b implements DisplayManager.DisplayListener {
        public b() {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayAdded(int r3) {
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayChanged(int r3) {
            c.b();
        }

        @Override // android.hardware.display.DisplayManager.DisplayListener
        public void onDisplayRemoved(int r3) {
        }
    }

    /* JADX INFO: renamed from: com.iab.omid.library.vungle.utils.c$c, reason: collision with other inner class name */
    public static /* synthetic */ class C0216c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f46135a = null;

        static {
            int[] r3 = new int[OutputDeviceStatus.values().length];
            f46135a = r3;
            r3[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final float f46136a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final float f46137b;

        public d(float r3, float r4) {
            this.f46136a = r3;
            this.f46137b = r4;
        }
    }

    static {
        f46129a = Executors.newSingleThreadExecutor();
        f46130b = null;
        f46131c = null;
        f46132d = null;
        f46133e = new String[]{"x", "y", "width", "height"};
        f46134f = Resources.getSystem().getDisplayMetrics().density;
    }

    public static float a(int r3) {
        return r3 / f46134f;
    }

    public static Map<String, String> b(JSONObject r5) {
        HashMap r3 = new HashMap();     // Catch: Exception -> L10
        Iterator<String> r4 = r5.keys();     // Catch: Exception -> L10
    L4:
        if (r4.hasNext() == false) goto L9;
        String r6 = r4.next();     // Catch: Exception -> L10
        Object r7 = r5.get(r6);     // Catch: Exception -> L10
        if ((r7 instanceof String) == false) goto L4;
        r3.put(r6, (String) r7);     // Catch: Exception -> L10
        goto L4
    L9:
        return r3;
    L10:
        e = move-exception;
        throw new RuntimeException("Failed to parse JSON to Map", e);
    }

    @Nullable
    private static Point c() {
        if (f46130b == null) goto L6;
        Point r3 = new Point(0, 0);
        f46130b.getDefaultDisplay().getRealSize(r3);
        return r3;
    L6:
        return null;
    }

    private static void d() {
        f46129a.submit(new a());
    }

    private static boolean e(JSONObject r3, JSONObject r4) {
        return Boolean.valueOf(r3.optBoolean("noOutputDevice")).equals(Boolean.valueOf(r4.optBoolean("noOutputDevice")));
    }

    private static boolean f(JSONObject r9, JSONObject r10) {
        String[] r3 = f46133e;
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L8;
        String r6 = r3[r5];
        if (r9.optDouble(r6) != r10.optDouble(r6)) goto L6;
        r5 = r5 + 1;
        goto L3
    L6:
        return false;
    L8:
        return true;
    }

    private static boolean g(JSONObject r3, JSONObject r4) {
        return r3.optString("adSessionId", "").equals(r4.optString("adSessionId", ""));
    }

    public static boolean h(@NonNull JSONObject r3, @Nullable JSONObject r4) {
        if (r3 != null) goto L7;
        if (r4 != null) goto L7;
        return true;
    L7:
        if (r3 == null) goto L23;
        if (r4 == null) goto L23;
        if (f(r3, r4) == false) goto L23;
        if (g(r3, r4) == false) goto L23;
        if (e(r3, r4) == false) goto L23;
        if (d(r3, r4) == false) goto L23;
        if (c(r3, r4) == false) goto L23;
        if (b(r3, r4) == false) goto L23;
        return true;
    L23:
        return false;
    }

    public static /* synthetic */ Point a() {
        return c();
    }

    public static /* synthetic */ void b() {
        d();
    }

    public static void c(JSONObject r4) {
        d r3 = a(r4);
        r4.put("width", r3.f46136a);     // Catch: JSONException -> L5
        r4.put("height", r3.f46137b);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
    }

    private static boolean d(JSONObject r3, JSONObject r4) {
        return Boolean.valueOf(r3.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(r4.optBoolean("hasWindowFocus")));
    }

    public static /* synthetic */ Point a(Point r3) {
        f46131c = r3;
        return r3;
    }

    private static void b(Context r3) {
        if (r3 == null) goto L7;
        DisplayManager r4 = (DisplayManager) r3.getSystemService(ServerProtocol.DIALOG_PARAM_DISPLAY);
        if (r4 == null) goto L8;
        a(r4);
        b r5 = new b();
        f46132d = r5;
        r4.registerDisplayListener(r5, null);
        return;
    L8:
        return;
    }

    private static boolean c(JSONObject r5, JSONObject r6) {
        JSONArray r7 = r5.optJSONArray("isFriendlyObstructionFor");
        JSONArray r8 = r6.optJSONArray("isFriendlyObstructionFor");
        if (r7 != null) goto L7;
        if (r8 != null) goto L7;
        return true;
    L7:
        if (a(r7, r8) == true) goto L9;
        return false;
    L9:
        int r3 = 0;
    L11:
        if (r3 >= r7.length()) goto L16;
        if (r7.optString(r3, "").equals(r8.optString(r3, "")) == false) goto L14;
        r3 = r3 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    }

    private static d a(JSONObject r3) {
        if (f46130b == null) goto L9;
        Point r4 = f46131c;
        if (r4 != null) goto L7;
        r4 = c();
        f46131c = r4;
    L7:
        if (r4 == null) goto L9;
        float r5 = a(r4.x);
        float r6 = a(r4.y);
    L11:
        return new d(r5, r6);
    L9:
        r5 = 0.0f;
        r6 = 0.0f;
        goto L11
    }

    public static void b(JSONObject r3, Boolean r4) {
        if (r4.booleanValue() == false) goto L11;
        r3.put("isPipActive", r4);     // Catch: JSONException -> L6
        return;
    L6:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error with setting is picture-in-picture active", e);
        return;
    }

    public static JSONObject a(int r4, int r5, int r6, int r7) {
        JSONObject r3 = new JSONObject();
        r3.put("x", a(r4));     // Catch: JSONException -> L5
        r3.put("y", a(r5));     // Catch: JSONException -> L5
        r3.put("width", a(r6));     // Catch: JSONException -> L5
        r3.put("height", a(r7));     // Catch: JSONException -> L5
        return r3;
    L5:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error with creating viewStateObject", e);
        return r3;
    }

    public static void b(JSONObject r3, String r4) {
        r3.put("notVisibleReason", r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error with setting not visible reason", e);
    }

    public static void a(Context r3) {
        if (r3 == null) goto L5;
        f46134f = r3.getResources().getDisplayMetrics().density;
        f46130b = (WindowManager) r3.getSystemService("window");
        f46131c = null;
        d();
        b(r3);
        return;
    }

    private static boolean b(JSONObject r5, JSONObject r6) {
        JSONArray r7 = r5.optJSONArray("childViews");
        JSONArray r8 = r6.optJSONArray("childViews");
        if (r7 != null) goto L7;
        if (r8 != null) goto L7;
        return true;
    L7:
        if (a(r7, r8) == true) goto L9;
        return false;
    L9:
        int r3 = 0;
    L11:
        if (r3 >= r7.length()) goto L16;
        if (h(r7.optJSONObject(r3), r8.optJSONObject(r3)) == false) goto L14;
        r3 = r3 + 1;
        goto L11
    L14:
        return false;
    L16:
        return true;
    }

    private static void a(DisplayManager r3) {
        DisplayManager.DisplayListener r4 = f46132d;
        if (r4 == null) goto L6;
        r3.unregisterDisplayListener(r4);
        f46132d = null;
        return;
    }

    public static void a(JSONObject r3, OutputDeviceStatus r4) {
        r3.put("noOutputDevice", a(r4));     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error with setting output device status", e);
    }

    public static void a(JSONObject r3, com.iab.omid.library.vungle.walking.a.C0217a r4) {
        com.iab.omid.library.vungle.internal.e r5 = r4.a();
        JSONArray r6 = new JSONArray();
        Iterator<String> r7 = r4.b().iterator();
    L4:
        if (r7.hasNext() == false) goto L11;
        r6.put(r7.next());
        goto L4
    L11:
        r3.put("isFriendlyObstructionFor", r6);     // Catch: JSONException -> L8
        r3.put("friendlyObstructionClass", r5.d());     // Catch: JSONException -> L8
        r3.put("friendlyObstructionPurpose", r5.b());     // Catch: JSONException -> L8
        r3.put("friendlyObstructionReason", r5.a());     // Catch: JSONException -> L8
        return;
    L8:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error with setting friendly obstruction", e);
    }

    public static void a(JSONObject r3, Boolean r4) {
        r3.put("hasWindowFocus", r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error with setting has window focus", e);
    }

    public static void a(JSONObject r3, String r4) {
        r3.put("adSessionId", r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("Error with setting ad session id", e);
    }

    public static void a(JSONObject r3, String r4, Object r5) {
        r3.put(r4, r5);     // Catch: Throwable -> L4 NullPointerException -> L6
        return;
    L4:
        e = move-exception;
        com.iab.omid.library.vungle.utils.d.a("JSONException during JSONObject.put for name [" + r4 + "]", e);
    }

    public static void a(JSONObject r3, JSONObject r4) {
        JSONArray r5 = r3.optJSONArray("childViews");     // Catch: JSONException -> L8
        if (r5 != null) goto L6;
        r5 = new JSONArray();     // Catch: JSONException -> L8
        r3.put("childViews", r5);     // Catch: JSONException -> L8
    L6:
        r5.put(r4);     // Catch: JSONException -> L8
        return;
    L8:
        e = move-exception;
        e.printStackTrace();
    }

    private static boolean a(OutputDeviceStatus r3) {
        if (C0216c.f46135a[r3.ordinal()] == 1) goto L6;
        return false;
    L6:
        return true;
    }

    private static boolean a(JSONArray r3, JSONArray r4) {
        if (r3 != null) goto L7;
        if (r4 != null) goto L7;
        return true;
    L7:
        if (r3 == null) goto L13;
        if (r4 == null) goto L13;
        if (r3.length() != r4.length()) goto L13;
        return true;
    L13:
        return false;
    }
}
