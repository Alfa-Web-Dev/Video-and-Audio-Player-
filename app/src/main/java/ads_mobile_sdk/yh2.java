package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.hardware.display.DisplayManager;
import android.util.Log;
import android.view.WindowManager;
import com.facebook.internal.ServerProtocol;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public abstract class yh2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ExecutorService f19072a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static WindowManager f19073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Point f19074c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static xh2 f19075d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String[] f19076e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static float f19077f;

    static {
        f19072a = Executors.newSingleThreadExecutor();
        f19073b = null;
        f19074c = null;
        f19075d = null;
        f19076e = new String[]{"x", "y", "width", "height"};
        f19077f = Resources.getSystem().getDisplayMetrics().density;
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

    public static boolean b(JSONObject r5, JSONObject r6) {
        JSONArray r7 = r5.optJSONArray("childViews");
        JSONArray r8 = r6.optJSONArray("childViews");
        if (r7 != null) goto L7;
        if (r8 != null) goto L7;
        return true;
    L7:
        if (r7 != null) goto L10;
        if (r8 != null) goto L10;
    L15:
        int r3 = 0;
    L17:
        if (r3 >= r7.length()) goto L22;
        if (c(r7.optJSONObject(r3), r8.optJSONObject(r3)) == false) goto L20;
        r3 = r3 + 1;
        goto L17
    L20:
        return false;
    L22:
        return true;
    L10:
        if (r7 == null) goto L23;
        if (r8 == null) goto L23;
        if (r7.length() == r8.length()) goto L15;
    L23:
        return false;
    }

    public static boolean c(JSONObject r10, JSONObject r11) {
        if (r10 != null) goto L7;
        if (r11 != null) goto L7;
        return true;
    L7:
        if (r10 == null) goto L44;
        if (r11 == null) goto L44;
        String[] r3 = f19076e;
        int r4 = r3.length;
        int r5 = 0;
    L11:
        if (r5 >= r4) goto L17;
        String r6 = r3[r5];
        if (r10.optDouble(r6) != r11.optDouble(r6)) goto L44;
        r5 = r5 + 1;
        goto L11
    L17:
        if (r10.optString("adSessionId", "").equals(r11.optString("adSessionId", "")) == false) goto L44;
        if (Boolean.valueOf(r10.optBoolean("noOutputDevice")).equals(Boolean.valueOf(r11.optBoolean("noOutputDevice"))) == false) goto L44;
        if (Boolean.valueOf(r10.optBoolean("hasWindowFocus")).equals(Boolean.valueOf(r11.optBoolean("hasWindowFocus"))) == false) goto L44;
        JSONArray r7 = r10.optJSONArray("isFriendlyObstructionFor");
        JSONArray r8 = r11.optJSONArray("isFriendlyObstructionFor");
        if (r7 != null) goto L26;
        if (r8 != null) goto L26;
    L42:
        if (b(r10, r11) == false) goto L44;
        return true;
    L26:
        if (r7 != null) goto L29;
        if (r8 != null) goto L29;
    L34:
        int r9 = 0;
    L36:
        if (r9 >= r7.length()) goto L42;
        if (r7.optString(r9, "").equals(r8.optString(r9, "")) == false) goto L44;
        r9 = r9 + 1;
    L29:
        if (r7 == null) goto L44;
        if (r8 == null) goto L44;
        if (r7.length() == r8.length()) goto L34;
    L44:
        return false;
    }

    public static void a(Context r3) {
        f19077f = r3.getResources().getDisplayMetrics().density;
        f19073b = (WindowManager) r3.getSystemService("window");
        f19074c = null;
        f19072a.submit(new wh2());
        DisplayManager r4 = (DisplayManager) r3.getSystemService(ServerProtocol.DIALOG_PARAM_DISPLAY);
        if (r4 == null) goto L9;
        xh2 r5 = f19075d;
        if (r5 == null) goto L7;
        r4.unregisterDisplayListener(r5);
        f19075d = null;
    L7:
        xh2 r6 = new xh2();
        f19075d = r6;
        r4.registerDisplayListener(r6, null);
        return;
    }

    public static void b(JSONObject r5) {
        if (f19073b == null) goto L9;
        Point r3 = f19074c;
        if (r3 != null) goto L7;
        r3 = a();
        f19074c = r3;
    L7:
        if (r3 == null) goto L9;
        float r4 = r3.x;
        float r6 = f19077f;
        float r7 = r4 / r6;
        float r8 = r3.y / r6;
    L15:
        r5.put("width", r7);     // Catch: JSONException -> L12
        r5.put("height", r8);     // Catch: JSONException -> L12
        return;
    L12:
        e = move-exception;
        e.printStackTrace();
        return;
    L9:
        r7 = 0.0f;
        r8 = 0.0f;
        goto L15
    }

    public static void a(JSONObject r3, String r4, Object r5) {
        r3.put(r4, r5);     // Catch: Throwable -> L4 NullPointerException -> L6
        return;
    L4:
        e = move-exception;
        Log.e("OMIDLIB", "JSONException during JSONObject.put for name [" + r4 + "]", e);
    }

    public static HashMap a(JSONObject r5) {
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

    public static JSONObject a(int r4, int r5, int r6, int r7) {
        JSONObject r3 = new JSONObject();
        r3.put("x", r4 / f19077f);     // Catch: JSONException -> L5
        r3.put("y", r5 / f19077f);     // Catch: JSONException -> L5
        r3.put("width", r6 / f19077f);     // Catch: JSONException -> L5
        r3.put("height", r7 / f19077f);     // Catch: JSONException -> L5
        return r3;
    L5:
        e = move-exception;
        ki2.a("Error with creating viewStateObject", e);
        return r3;
    }

    public static Point a() {
        if (f19073b == null) goto L6;
        Point r3 = new Point(0, 0);
        f19073b.getDefaultDisplay().getRealSize(r3);
        return r3;
    L6:
        return null;
    }
}
