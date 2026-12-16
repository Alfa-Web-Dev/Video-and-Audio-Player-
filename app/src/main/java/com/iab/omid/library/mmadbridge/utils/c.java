package com.iab.omid.library.mmadbridge.utils;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.iab.omid.library.mmadbridge.adsession.OutputDeviceStatus;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static WindowManager f45834a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f45835b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static float f45836c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f45837a = null;

        static {
            int[] r3 = new int[OutputDeviceStatus.values().length];
            f45837a = r3;
            r3[OutputDeviceStatus.NOT_DETECTED.ordinal()] = 1;     // Catch: NoSuchFieldError -> L5
            return;
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final float f45838a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final float f45839b;

        b(float r3, float r4) {
            this.f45838a = r3;
            this.f45839b = r4;
        }
    }

    static {
        f45835b = new String[]{"x", "y", "width", "height"};
        f45836c = Resources.getSystem().getDisplayMetrics().density;
    }

    static float a(int r3) {
        return r3 / f45836c;
    }

    public static void b(JSONObject r4) {
        b r3 = a(r4);
        r4.put("width", r3.f45838a);     // Catch: JSONException -> L5
        r4.put("height", r3.f45839b);     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        e.printStackTrace();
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

    private static boolean d(JSONObject r3, JSONObject r4) {
        return Boolean.valueOf(r3.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(r4.optBoolean("hasWindowFocus")));
    }

    private static boolean e(JSONObject r3, JSONObject r4) {
        return Boolean.valueOf(r3.optBoolean("noOutputDevice")).equals(Boolean.valueOf(r4.optBoolean("noOutputDevice")));
    }

    private static boolean f(JSONObject r9, JSONObject r10) {
        String[] r3 = f45835b;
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

    private static b a(JSONObject r3) {
        if (f45834a == null) goto L5;
        Point r4 = new Point(0, 0);
        f45834a.getDefaultDisplay().getRealSize(r4);
        float r5 = a(r4.x);
        float r6 = a(r4.y);
    L7:
        return new b(r5, r6);
    L5:
        r5 = 0.0f;
        r6 = 0.0f;
        goto L7
    }

    public static void b(JSONObject r3, Boolean r4) {
        if (r4.booleanValue() == false) goto L11;
        r3.put("isPipActive", r4);     // Catch: JSONException -> L6
        return;
    L6:
        e = move-exception;
        d.a("Error with setting is picture-in-picture active", e);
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
        d.a("Error with creating viewStateObject", e);
        return r3;
    }

    public static void b(JSONObject r3, String r4) {
        r3.put("notVisibleReason", r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        d.a("Error with setting not visible reason", e);
    }

    public static void a(Context r3) {
        if (r3 == null) goto L5;
        f45836c = r3.getResources().getDisplayMetrics().density;
        f45834a = (WindowManager) r3.getSystemService("window");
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

    public static void a(JSONObject r3, OutputDeviceStatus r4) {
        r3.put("noOutputDevice", a(r4));     // Catch: JSONException -> L5
        return;
    L5:
        e = move-exception;
        d.a("Error with setting output device status", e);
    }

    public static void a(JSONObject r3, com.iab.omid.library.mmadbridge.walking.a.C0206a r4) {
        com.iab.omid.library.mmadbridge.internal.e r5 = r4.a();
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
        d.a("Error with setting friendly obstruction", e);
    }

    public static void a(JSONObject r3, Boolean r4) {
        r3.put("hasWindowFocus", r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        d.a("Error with setting has window focus", e);
    }

    public static void a(JSONObject r3, String r4) {
        r3.put("adSessionId", r4);     // Catch: JSONException -> L4
        return;
    L4:
        e = move-exception;
        d.a("Error with setting ad session id", e);
    }

    public static void a(JSONObject r3, String r4, Object r5) {
        r3.put(r4, r5);     // Catch: Throwable -> L4 NullPointerException -> L6
        return;
    L4:
        e = move-exception;
        d.a("JSONException during JSONObject.put for name [" + r4 + "]", e);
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
        if (a.f45837a[r3.ordinal()] == 1) goto L6;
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
