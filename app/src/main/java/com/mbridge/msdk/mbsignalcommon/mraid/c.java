package com.mbridge.msdk.mbsignalcommon.mraid;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.mbsignalcommon.windvane.WindVaneWebView;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile ConcurrentHashMap<String, String> f54940a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ArrayList<String> f54941b;

    static {
        f54940a = new ConcurrentHashMap();
        f54941b = new ArrayList();
    }

    public static com.mbridge.msdk.mbsignalcommon.windvane.a a(WindVaneWebView r4, String r5) {
        Uri r6 = Uri.parse(r5);
        String r3 = r6.getScheme();
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L25:
        return null;
    L5:
        if (r3.contains(CampaignEx.JSON_KEY_MRAID) == false) goto L25;
        com.mbridge.msdk.mbsignalcommon.windvane.a r7 = new com.mbridge.msdk.mbsignalcommon.windvane.a();
        r7.f54977d = k0.a("n+ztLkxpVTzBLkxgHN==");
        r7.f54978e = r6.getHost();
        if (f54941b.size() != 0) goto L10;
        a();
    L10:
        if (f54941b.contains(r7.f54978e) == true) goto L14;
        if (r4 == null) goto L14;
        a(r4.getCampaignId(), r7.f54978e);
        a.a().b(r4, r7.f54978e);
        a.a().a(r4, r7.f54978e, "Specified command is not implemented");
        return null;
    L14:
        Set<String> r8 = a(r6);
        JSONObject r9 = new JSONObject();     // Catch: Exception -> L19
        Iterator<String> r10 = r8.iterator();     // Catch: Exception -> L19
    L17:
        if (r10.hasNext() == false) goto L21;
        String r11 = r10.next();     // Catch: Exception -> L19
        r9.put(r11, r6.getQueryParameter(r11));     // Catch: Exception -> L19
        goto L17
    L21:
        r7.f54979f = r9.toString();     // Catch: Exception -> L19
        return r7;
    L19:
        e = move-exception;
        e.printStackTrace();
        return r7;
    }

    public static String b(String r3) {
        if (f54940a.containsKey(r3) == true) goto L5;
        return null;
    L5:
        return f54940a.get(r3);
    }

    private static Set<String> a(Uri r5) {
        String r6 = r5.getEncodedQuery();
        if (r6 == null) goto L5;
        LinkedHashSet r3 = new LinkedHashSet();
        int r4 = 0;
    L7:
        int r7 = r6.indexOf(38, r4);
        if (r7 != (-1)) goto L10;
        r7 = r6.length();
    L10:
        int r8 = r6.indexOf(61, r4);
        if (r8 > r7) goto L13;
        if (r8 == (-1)) goto L13;
    L14:
        r3.add(Uri.decode(r6.substring(r4, r8)));
        r4 = r7 + 1;
        if (r4 < r6.length()) goto L7;
        return Collections.unmodifiableSet(r3);
    L13:
        r8 = r7;
        goto L14
    L5:
        return Collections.EMPTY_SET;
    }

    private static void a() {
        Method[] r3 = b.class.getDeclaredMethods();
        int r4 = r3.length;
        int r5 = 0;
    L3:
        if (r5 >= r4) goto L5;
        Method r6 = r3[r5];
        f54941b.add(r6.getName());
        r5 = r5 + 1;
        goto L3
    }

    private static void a(String r3, String r4) {
        if (TextUtils.isEmpty(r3) == false) goto L6;
        return;
    L6:
        if (f54940a.containsKey(r3) == false) goto L17;
        String r5 = f54940a.get(r3);
        if (TextUtils.isEmpty(r4) == false) goto L11;
        return;
    L11:
        if (r5.contains(r4) == false) goto L13;
        return;
    L13:
        if (r5.length() <= 0) goto L15;
        r5 = r5.concat(",");
    L15:
        String r6 = r5.concat(r4);
        f54940a.put(r3, r6);
        return;
    L17:
        f54940a.put(r3, r4);
    }

    public static void a(String r3) {
        if (TextUtils.isEmpty(r3) == false) goto L5;
        return;
    L5:
        f54940a.remove(r3);
    }
}
