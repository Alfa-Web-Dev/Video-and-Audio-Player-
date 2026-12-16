package org.chromium.net.internal;

import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes7.dex */
public final class zzr {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final Pattern f98639a = null;

    static {
        f98639a = Pattern.compile('^' + Pattern.quote("CronetExperimentalOption_") + "(.+?)_KEY_(.+)$");
    }

    public static String a(String r11, Map r12) {
        Iterator r13 = r12.entrySet().iterator();
        JSONObject r3 = null;
    L4:
        if (r13.hasNext() == false) goto L46;
        Map.Entry r4 = (Map.Entry) r13.next();
        String r5 = (String) r4.getKey();
        zzac r6 = (zzac) r4.getValue();
        if (r5.startsWith("CronetExperimentalOption_") == true) goto L8;
        zzq r7 = null;
    L23:
        if (r7 == null) goto L4;
        if (r3 != null) goto L51;
        if (r11 != null) goto L27;
    L33:
        r3 = new JSONObject();
    L34:
        if (r3 != null) goto L51;
        return r11;
    L27:
        if (r11.isEmpty() == true) goto L33;
        r3 = new JSONObject(r11);     // Catch: JSONException -> L31
    L31:
        e = move-exception;
        Log.w("cn_ExpOptionsFlags", "Failed to parse base experimental options JSON", e);
        r3 = null;
    L51:
        String r8 = r7.f98636a;     // Catch: JSONException -> L38
        if (r3.has(r8) == true) goto L40;
        r3.put(r8, new JSONObject());     // Catch: JSONException -> L38
    L40:
        r3.getJSONObject(r8).put(r7.f98637b, r7.f98638c);     // Catch: JSONException -> L38
    L38:
        e = move-exception;
        throw new IllegalArgumentException("Failed to apply experimental options flag override for section `" + r7.f98636a + "`, option `" + r7.f98637b + '`', e);
    L8:
        Matcher r9 = f98639a.matcher(r5);
        if (r9.matches() == false) goto L45;
        String r10 = r9.group(1);
        String r14 = r9.group(2);
        int r15 = r6.b();
        if (r15 == 0) goto L21;
        if (r15 == 1) goto L20;
        if (r15 != 2) goto L15;
        Object r16 = Double.valueOf(r6.a());
    L22:
        r7 = new zzq(r10, r14, r16);
        goto L23
    L15:
        if (r15 != 3) goto L18;
        r16 = r6.d();
        goto L22
    L18:
        throw new IllegalArgumentException("Failed to parse experimental options flag override `" + r5 + "`: Bytes values are not supported");
    L20:
        r16 = Long.valueOf(r6.c());
        goto L22
    L21:
        r16 = Boolean.valueOf(r6.e());
        goto L22
    L45:
        throw new IllegalArgumentException("Failed to parse experimental options flag override `" + r5 + '`');
    L46:
        if (r3 != null) goto L48;
        return r11;
    L48:
        return r3.toString();
    }
}
