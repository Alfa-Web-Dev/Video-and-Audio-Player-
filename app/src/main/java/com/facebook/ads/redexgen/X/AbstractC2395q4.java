package com.facebook.ads.redexgen.X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.q4, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC2395q4 {
    public static byte[] A00;
    public static String[] A01;

    public static String A00(int r3, int r4, int r5) {
        byte[] r6 = Arrays.copyOfRange(A00, r3, r3 + r4);
        int r7 = 0;
    L4:
        if (r7 >= r6.length) goto L7;
        r6[r7] = (byte) ((r6[r7] - r5) - 85);
        r7 = r7 + 1;
        goto L4
    L7:
        return new String(r6);
    }

    public static void A05() {
        A00 = new byte[]{-10, -3, -12, -12};
    }

    static {
        A01 = new String[]{"bCA0WV7g9cnA4ltB5qqjp12FxZMghyDz", "WzMdgVuSy86surt8IbRNO89xVpYcFvZR", "vBmFH1fuq9MEDYSajFcKFjMjxlndPyIT", "AjQwhKg0BmylW2zY2qnRPlrsdpwDD7xX", "WDfLMW4THrL4GDR7l8Ogbnx7jWIf1LVp", "J", "Un7ie3hNu6oSxsviCElGpaw70qJ7D3pr", "I6rRJYdApv2XGptUPw1U"};
        A05();
    }

    public static String A01(Map<String, String> map) {
        JSONObject r4 = new JSONObject();
        if (map == null) goto L16;
        Iterator<Map.Entry<String, String>> r5 = map.entrySet().iterator();
    L6:
        if (r5.hasNext() == false) goto L16;
        Map.Entry<String, String> r3 = r5.next();
        r4.put(r3.getKey(), r3.getValue());     // Catch: JSONException -> L9
    L9:
        e = move-exception;
        String[] r6 = A01;
        String r7 = r6[0];
        String r8 = r6[1];
        if (r7.charAt(5) != r8.charAt(5)) goto L13;
        String[] r9 = A01;
        r9[2] = "ndgFEZBTUbwthgxyC0k1ffQbXbGUnRaA";
        r9[3] = "ZnYv6Dz0eIiuCYzsHLE25vrPVm9Ysg64";
        e.printStackTrace();
        goto L6
    L13:
        throw new RuntimeException();
    L16:
        return r4.toString();
    }

    public static String A02(JSONObject r3, String r4) {
        return A03(r3, r4, null);
    }

    public static String A03(JSONObject r3, String r4, String r5) {
        String r6 = r3.optString(r4, r5);
        String value = A00(0, 4, 51);
        if (value.equals(r6) == false) goto L6;
        return null;
    L6:
        return r6;
    }

    public static List<String> A04(JSONArray r4) {
        if (r4 == null) goto L4;
        ArrayList r3 = new ArrayList();
        int r5 = 0;
    L7:
        if (r5 >= r4.length()) goto L12;
        String r6 = r4.optString(r5);
        if (TextUtils.isEmpty(r6) == true) goto L11;
        r3.add(r6);
    L11:
        r5 = r5 + 1;
        goto L7
    L12:
        return r3;
    L4:
        return new ArrayList();
    }
}
