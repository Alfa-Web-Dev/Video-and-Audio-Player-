package com.bytedance.adsdk.ugeno.qam;

import android.text.TextUtils;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import com.facebook.appevents.internal.ViewHierarchyConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class sh {
    public static boolean lej(String r3) {
        JSONArray r4 = com.bytedance.adsdk.ugeno.qgq.nf.qam(r3, null);
        if (r4 != null) goto L5;
        return false;
    L5:
        if (r4.length() <= 0) goto L10;
        return true;
    L10:
        return false;
    }

    public static Interpolator nf(String r3) {
        switch(r3.hashCode()) {
            case -1965072618: goto L15;
            case -1102672091: goto L13;
            case -787702915: goto L10;
            case 1065009829: goto L6;
            default: goto L19;
        };
    L13:
        r3.equals("linear");
        goto L19
    L6:
        if (r3.equals("ease_in_out") == false) goto L19;
        return new AccelerateDecelerateInterpolator();
    L10:
        if (r3.equals("ease_out") == false) goto L19;
        return new DecelerateInterpolator();
    L15:
        if (r3.equals("ease_in") == false) goto L19;
        return new AccelerateInterpolator();
    L19:
        return new LinearInterpolator();
    }

    public static int qam(int r3) {
        if (r3 >= 0) goto L5;
        return -1;
    L5:
        if (r3 != 0) goto L9;
        return Integer.MIN_VALUE;
    L9:
        return r3 - 1;
    }

    private static String sh(String r3, JSONObject r4) {
        String r5 = com.bytedance.adsdk.ugeno.sh.nf.qam(r3, r4);
        if (lej(r5) == false) goto L7;
        return Arrays.toString(nf(r5, r4));
    L7:
        return com.bytedance.adsdk.ugeno.sh.nf.qam(r5, r4);
    }

    public static List<lej> qam(String r3, JSONObject r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        ArrayList r5 = new ArrayList();
        JSONArray r6 = new JSONArray(r3);     // Catch: JSONException -> L17
        if (r6.length() > 0) goto L9;
        return null;
    L9:
        int r7 = 0;
    L11:
        if (r7 >= r6.length()) goto L16;
        JSONObject r8 = r6.optJSONObject(r7);     // Catch: JSONException -> L17
        if (r8 == null) goto L15;
        r5.add(qam(r8, r4));     // Catch: JSONException -> L17
    L15:
        r7 = r7 + 1;
        goto L11
    L16:
        return r5;
    L17:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static lej.qam lej(String r3, JSONObject r4) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return null;
    L5:
        JSONArray r5 = com.bytedance.adsdk.ugeno.qgq.nf.qam(r4, r3, null);
        if (r5 != null) goto L8;
    L12:
        return null;
    L8:
        if (r5.length() != 2) goto L12;
        lej.qam r6 = new lej.qam();
        r6.qam = com.bytedance.adsdk.ugeno.sh.nf.qam(r5.optString(0), r4);
        r6.nf = com.bytedance.adsdk.ugeno.sh.nf.qam(r5.optString(1), r4);
        return r6;
    }

    public static float[] nf(String r9, JSONObject r10) {
        float[] r3 = {0.0f, 0.0f};
        JSONArray r11 = com.bytedance.adsdk.ugeno.qgq.nf.qam(r10, r9, null);
        if (r11 != null) goto L5;
    L8:
        return r3;
    L5:
        if (r11.length() != 2) goto L8;
        r3[0] = (float) com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r11.optString(0), r10), 0.0d);
        r3[1] = (float) com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r11.optString(1), r10), 0.0d);
        goto L8
    }

    public static lej qam(JSONObject r7, JSONObject r8) {
        if (r7 != null) goto L5;
        return null;
    L5:
        lej r3 = new lej();
        r3.nf(com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString("delay"), r8), 0));
        r3.lej(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString("name"), r8));
        r3.nf(com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString("playState"), r8), 1));
        r3.qam(Math.max(com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString(TypedValues.TransitionType.S_DURATION), r8), 0), 0));
        r3.qam(com.bytedance.adsdk.ugeno.qgq.lej.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString("playCount"), r8), 1));
        r3.qam(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString("playDirection"), r8));
        r3.qam(lej(r7.optString("transformOrigin"), r8));
        r3.nf(com.bytedance.adsdk.ugeno.sh.nf.qam(r7.optString("timingFunction", "linear"), r8));
        r3.qam(r7.optJSONObject("effect"));
        r3.qam(qam(r7.optJSONArray("keyframes"), r8));
        return r3;
    }

    public static Map<String, TreeMap<Float, String>> qam(JSONArray r9, JSONObject r10) {
        if (r9 != null) goto L4;
        return null;
    L4:
        if (r9.length() <= 0) goto L31;
        HashMap r3 = new HashMap();
        int r4 = 0;
    L8:
        if (r4 >= r9.length()) goto L21;
        JSONObject r5 = r9.optJSONObject(r4);
        if (r5 == null) goto L20;
        float r6 = (float) r5.optDouble("offset");
        Iterator<String> r7 = r5.keys();
    L13:
        if (r7.hasNext() == false) goto L20;
        String r8 = r7.next();
        if (TextUtils.equals(r8, "offset") == true) goto L13;
        TreeMap r11 = (TreeMap) r3.get(r8);
        if (r11 != null) goto L19;
        r11 = new TreeMap();
        r3.put(r8, r11);
    L19:
        String r12 = sh(r5.optString(r8), r10);
        r11.put(Float.valueOf(r6), r12);
    L20:
        r4 = r4 + 1;
        goto L8
    L21:
        return r3;
    L31:
        return null;
    }

    public static int qam(String r3) {
        int r4 = r3.hashCode();
        if (r4 == (-1408024454)) goto L9;
        if (r4 != (-1039745817)) goto L15;
        r3.equals("normal");
        return 1;
    L15:
        return 1;
    L9:
        if (r3.equals("alternate") == false) goto L14;
        return 2;
    L14:
        return 1;
    }

    public static int qam(String r5, int r6) {
        int r3 = r6 / 2;
        if (TextUtils.isEmpty(r5) == true) goto L38;
        r5.getClass();
        byte r4 = -1;
        switch(r5.hashCode()) {
            case -1383228885: goto L25;
            case -1364013995: goto L21;
            case 115029: goto L17;
            case 3317767: goto L13;
            case 108511772: goto L9;
            default: goto L28;
        };
    L28:
        switch(r4) {
            case 0: goto L39;
            case 1: goto L38;
            case 2: goto L37;
            case 3: goto L37;
            case 4: goto L39;
            default: goto L30;
        };
    L37:
        return 0;
    L39:
        return r6;
    L30:
        if (r5.endsWith("%") == true) goto L43;
        return Integer.parseInt(r5);
    L36:
        return r3;
    L43:
        return (int) ((r6 * Float.parseFloat(r5.substring(0, r5.length() - 1))) / 100.0f);
    L9:
        if (r5.equals("right") == false) goto L28;
        r4 = 4;
        goto L28
    L13:
        if (r5.equals("left") == false) goto L28;
        r4 = 3;
        goto L28
    L17:
        if (r5.equals(ViewHierarchyConstants.DIMENSION_TOP_KEY) == false) goto L28;
        r4 = 2;
        goto L28
    L21:
        if (r5.equals("center") == false) goto L28;
        r4 = 1;
        goto L28
    L25:
        if (r5.equals("bottom") == false) goto L28;
        r4 = 0;
    L38:
        return r3;
    }
}
