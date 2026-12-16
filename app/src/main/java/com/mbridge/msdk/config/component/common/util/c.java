package com.mbridge.msdk.config.component.common.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import com.mbridge.msdk.config.component.common.express.d;
import com.mbridge.msdk.config.dynamic.utils.e;
import com.mbridge.msdk.foundation.tools.q0;
import com.mbridge.msdk.setting.h;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static boolean a(int r3) {
        if (r3 != 301) goto L5;
        return true;
    L5:
        if (r3 != 302) goto L7;
        return true;
    L7:
        if (r3 != 303) goto L9;
        return true;
    L9:
        if (r3 != 307) goto L11;
        return true;
    L11:
        if (r3 == 308) goto L20;
        return false;
    L20:
        return true;
    }

    public static Map<String, Object> b(Map<String, Object> r6) {
        LinkedHashMap r3 = new LinkedHashMap();
        Iterator<Map.Entry<String, Object>> r7 = r6.entrySet().iterator();
    L4:
        if (r7.hasNext() == false) goto L21;
        Map.Entry<String, Object> r4 = r7.next();
        if ((r4.getValue() instanceof Map) == true) goto L7;
        if ((r4.getValue() instanceof List) == true) goto L10;
        r3.put(r4.getKey(), r4.getValue());
        goto L4
    L10:
        List r5 = (List) r4.getValue();
        ArrayList r8 = new ArrayList();
        Iterator r9 = r5.iterator();
    L12:
        if (r9.hasNext() == false) goto L4;
        Object r10 = r9.next();
        if ((r10 instanceof String) == false) goto L17;
        r8.add(r10);
    L17:
        if ((r10 instanceof Map) == false) goto L19;
        r8.add(b((Map) r10));
    L19:
        r3.put(r4.getKey(), r8);
        goto L12
    L7:
        r3.put(r4.getKey(), b((Map) r4.getValue()));
        goto L4
    L21:
        return r3;
    }

    public static /* synthetic */ void c(String r3, String r4) {
        a(r3, r4);
    }

    public static String a(String r4, Map<String, String> r5) {
        if (TextUtils.isEmpty(r4) == true) goto L22;
        if (r5 == null) goto L22;
        if (r5.isEmpty() == true) goto L22;
        Iterator<Map.Entry<String, String>> r6 = r5.entrySet().iterator();     // Catch: Exception -> L18
    L10:
        if (r6.hasNext() == false) goto L20;
        Map.Entry<String, String> r3 = r6.next();     // Catch: Exception -> L18
        if (r3 == null) goto L10;
        String r7 = r3.getKey();     // Catch: Exception -> L18
        String r8 = r3.getValue();     // Catch: Exception -> L18
        String r9 = "{" + r7 + "}";     // Catch: Exception -> L18
        if (r4.contains(r9) == false) goto L10;
        r4 = r4.replace(r9, r8);     // Catch: Exception -> L18
        goto L10
    L20:
        return r4;
    L18:
        e = move-exception;
        q0.b("ComponentUtil", "Macro replacement error: " + e.getMessage());
    L22:
        return r4;
    }

    public static List<View> a(ViewGroup r3, String r4) {
        ArrayList r5 = new ArrayList();
        if (r3 != null) goto L5;
        return r5;
    L5:
        a(r3, r5, r4);
        return r5;
    }

    private static void a(ViewGroup r5, List<View> r6, String r7) {
        if (r5 == null) goto L17;
        int r3 = r5.getChildCount() - 1;
        boolean r4 = false;
    L5:
        if (r3 < 0) goto L22;
        View r8 = r5.getChildAt(r3);
        if (r7.equals(r8.getTag()) == false) goto L9;
        r4 = true;
    L16:
        r3 = r3 - 1;
        goto L5
    L9:
        if (r4 == false) goto L14;
        if (r8.getVisibility() != 0) goto L14;
        r6.add(r8);
    L14:
        if ((r8 instanceof ViewGroup) == false) goto L16;
        a((ViewGroup) r8, r6, r7);
        goto L16
    L22:
        return;
    }

    public static String b(String r3) {
        if (com.mbridge.msdk.config.manager.a.c().b() != null) goto L5;
    L17:
        return r3;
    L5:
        if (com.mbridge.msdk.config.manager.a.c().b().b("cml") == null) goto L17;
        Object r4 = com.mbridge.msdk.config.manager.a.c().b().b("cml");
        if (r4 == null) goto L17;
        if ((r4 instanceof Map) == false) goto L17;
        String r5 = (String) ((Map) r4).get(r3);
        if (TextUtils.isEmpty(r5) == true) goto L17;
        if (r5.equalsIgnoreCase("null") == true) goto L17;
        return r5;
    }

    public static int a(Context r6) {
        int r3 = r6.getResources().getIdentifier("status_bar_height", "dimen", "android");     // Catch: Exception -> L7
        if (r3 <= 0) goto L29;
        int r4 = r6.getResources().getDimensionPixelSize(r3);     // Catch: Exception -> L7
        q0.a("ComponentUtil", "通过资源ID获取状态栏高度: " + r4 + "px");     // Catch: Exception -> L7
        return r4;
    L29:
    L17:
        e = move-exception;
        q0.a("ComponentUtil", "通过WindowInsets获取状态栏高度失败: " + e.getMessage());
    L31:
    L25:
        e = move-exception;
        q0.a("ComponentUtil", "通过content view获取状态栏高度失败: " + e.getMessage());
    L27:
        int r7 = (int) (r6.getResources().getDisplayMetrics().density * 24.0f);
        q0.d("ComponentUtil", "所有方法都失败，使用默认状态栏高度: " + r7 + "px");
        return r7;
    L20:
        if ((r6 instanceof Activity) == false) goto L27;
        View r5 = ((Activity) r6).findViewById(R.id.content);     // Catch: Exception -> L25
        if (r5 == null) goto L27;
        int[] r8 = new int[2];     // Catch: Exception -> L25
        r5.getLocationInWindow(r8);     // Catch: Exception -> L25
        int r9 = r8[1];     // Catch: Exception -> L25
        q0.a("ComponentUtil", "通过content view获取状态栏高度: " + r9 + "px");     // Catch: Exception -> L25
        return r9;
    L10:
        if ((r6 instanceof Activity) == false) goto L31;
        View r10 = ((Activity) r6).getWindow().getDecorView();     // Catch: Exception -> L17
        if (r10 == null) goto L31;
        WindowInsets r11 = r10.getRootWindowInsets();     // Catch: Exception -> L17
        if (r11 == null) goto L31;
        int r12 = r11.getSystemWindowInsetTop();     // Catch: Exception -> L17
        q0.a("ComponentUtil", "通过WindowInsets获取状态栏高度: " + r12 + "px");     // Catch: Exception -> L17
        return r12;
    L7:
        e = move-exception;
        q0.a("ComponentUtil", "通过资源ID获取状态栏高度失败: " + e.getMessage());
        goto L29
    }

    public static void b(final String r3, final String r4) {
        com.mbridge.msdk.foundation.same.threadpool.a.b().execute(new q0.a(r4, r3));
    }

    public static void a(Map<String, Object> r4, Map<String, Object> r5) {
        if (r5 != null) goto L21;
        return;
    L21:
        Iterator<Map.Entry<String, Object>> r6 = r5.entrySet().iterator();     // Catch: Throwable -> L18
    L5:
        if (r6.hasNext() == false) goto L33;
        Map.Entry<String, Object> r3 = r6.next();     // Catch: Throwable -> L18
        String r7 = r3.getKey();     // Catch: Throwable -> L18
        Object r8 = r3.getValue();     // Catch: Throwable -> L18
        if (r4.containsKey(r7) == true) goto L9;
        r4.put(r7, r8);     // Catch: Throwable -> L18
        goto L5
    L9:
        Object r9 = r4.get(r7);     // Catch: Throwable -> L18
        if ((r9 instanceof Map) == false) goto L14;
        if ((r8 instanceof Map) == false) goto L14;
        a((Map) r9, (Map) r8);     // Catch: Throwable -> L18
    L14:
        r4.put(r7, r8);     // Catch: Throwable -> L18
        goto L5
    L33:
        return;
    L18:
        th = move-exception;
        q0.b("ComponentUtil", th.getMessage(), th);
    }

    public static Map<String, Object> a(Map<String, Object> r7, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r8) {
        LinkedHashMap r3 = new LinkedHashMap();
        d r4 = new d();
        if (r7 != null) goto L5;
    L39:
        return r3;
    L5:
        if (r7.isEmpty() == true) goto L39;
        Iterator<Map.Entry<String, Object>> r9 = r7.entrySet().iterator();     // Catch: Throwable -> L15
    L8:
        if (r9.hasNext() == false) goto L39;
        Map.Entry<String, Object> r5 = r9.next();     // Catch: Throwable -> L15
        if (r5.getKey().equals(b("13")) == true) goto L13;
        if ((r5.getValue() instanceof String) == true) goto L20;
        if ((r5.getValue() instanceof Map) == true) goto L23;
        if ((r5.getValue() instanceof List) == true) goto L26;
        r3.put(r5.getKey(), r5.getValue());     // Catch: Throwable -> L15
        goto L8
    L26:
        List r6 = (List) r5.getValue();     // Catch: Throwable -> L15
        ArrayList r10 = new ArrayList();     // Catch: Throwable -> L15
        Iterator r11 = r6.iterator();     // Catch: Throwable -> L15
    L28:
        if (r11.hasNext() == false) goto L8;
        Object r12 = r11.next();     // Catch: Throwable -> L15
        if ((r12 instanceof String) == false) goto L33;
        r10.add(r4.a((String) r12, r8));     // Catch: Throwable -> L15
    L33:
        if ((r12 instanceof Map) == false) goto L35;
        r10.add(a((Map) r12, r8));     // Catch: Throwable -> L15
    L35:
        r3.put(r5.getKey(), r10);     // Catch: Throwable -> L15
        goto L28
    L23:
        Map<String, Object> r13 = a((Map) r5.getValue(), r8);     // Catch: Throwable -> L15
        r3.put(r5.getKey(), r13);     // Catch: Throwable -> L15
        goto L8
    L20:
        Object r14 = r4.a((String) r5.getValue(), r8);     // Catch: Throwable -> L15
        r3.put(r5.getKey(), r14);     // Catch: Throwable -> L15
        goto L8
    L13:
        if ((r5.getValue() instanceof Map) == true) goto L14;
        r3.put(r5.getKey(), r5.getValue());     // Catch: Throwable -> L15
        goto L8
    L14:
        r3.put(r5.getKey(), b((Map) r5.getValue()));     // Catch: Throwable -> L15
    L15:
        th = move-exception;
        q0.b("ComponentUtil", th.getMessage(), th);
        goto L39
    }

    public static Map<String, Object> a(Map<String, Object> r3) {
        HashMap r4 = new HashMap();
        Iterator<Map.Entry<String, Object>> r5 = r3.entrySet().iterator();     // Catch: Throwable -> L9
    L4:
        if (r5.hasNext() == false) goto L16;
        Map.Entry<String, Object> r6 = r5.next();     // Catch: Throwable -> L9
        if ((r6.getValue() instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == true) goto L8;
        if ((r6.getValue() instanceof Map) == true) goto L13;
        r4.put(r6.getKey(), r6.getValue());     // Catch: Throwable -> L9
        goto L4
    L13:
        r4.put(r6.getKey(), a((Map) r6.getValue()));     // Catch: Throwable -> L9
        goto L4
    L8:
        r4.put(r6.getKey(), a(((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r6.getValue()).b()));     // Catch: Throwable -> L9
        goto L4
    L16:
        return r4;
    L9:
        th = move-exception;
        q0.b("ComponentUtil", th.getMessage(), th);
        return r4;
    }

    public static String a() {
        String r3 = UUID.randomUUID().toString() + System.currentTimeMillis();     // Catch: Throwable -> L5
    L8:
        if (TextUtils.isEmpty(r3) == true) goto L10;
        return r3;
    L10:
        return System.currentTimeMillis() + "";
    L5:
        th = move-exception;
        q0.a("ComponentUtil", th.getMessage(), th);
        r3 = "";
        goto L8
    }

    public static com.mbridge.msdk.config.dynamic.binddata.wrapper.a a(com.mbridge.msdk.config.dynamic.binddata.wrapper.a r3, String r4) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (TextUtils.isEmpty(r4) == true) goto L25;
        String[] r5 = r4.split("\\.");
        int r6 = 0;
    L8:
        if (r6 >= (r5.length - 1)) goto L19;
        if (r3.a(r5[r6]) == true) goto L12;
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r7 = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();
        r7.b(r3.c());
        r3.a(r5[r6], r7);
    L12:
        Object r8 = r3.b(r5[r6]);
        if ((r8 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L16;
        r3 = (com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r3.b(r5[r6]);
    L16:
        if ((r8 instanceof Map) == false) goto L18;
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r9 = new com.mbridge.msdk.config.dynamic.binddata.wrapper.a();
        r9.a((Map) r8);
        r3.a(r5[r6], r9);
        r3 = r9;
    L18:
        r6 = r6 + 1;
        goto L8
    L19:
        return r3;
    L25:
        return null;
    }

    public static Map<String, Object> a(String r3) {
        com.mbridge.msdk.config.component.database.a r4 = com.mbridge.msdk.config.component.database.a.a();     // Catch: Throwable -> L33
        if (TextUtils.isEmpty(r3) == false) goto L5;
    L8:
        Map<String, Object> r5 = r4.d("SELECT * FROM settingDB WHERE type = 1 ORDER BY timestamp DESC LIMIT 1");     // Catch: Throwable -> L33
    L9:
        e r6 = new e();     // Catch: Throwable -> L33
        if (r5 != null) goto L12;
    L26:
        String r7 = h.b().e(r3);     // Catch: Throwable -> L33
        if (TextUtils.isEmpty(r7) == true) goto L39;
        Map<String, Object> r8 = r6.a(r7);     // Catch: Throwable -> L33
        if (r8 == null) goto L40;
        if (r8.isEmpty() == true) goto L41;
        return r8;
    L41:
        return null;
    L40:
        return null;
    L39:
        return null;
    L12:
        if (r5.isEmpty() == true) goto L26;
        Object r9 = r5.get(b("data"));     // Catch: Throwable -> L33
        if ((r9 instanceof List) == false) goto L26;
        List r10 = (List) r9;     // Catch: Throwable -> L33
        if (r10.isEmpty() == true) goto L26;
        Object r11 = r10.get(0);     // Catch: Throwable -> L33
        if ((r11 instanceof Map) == false) goto L26;
        String r12 = String.valueOf(((Map) r11).get("jsonString"));     // Catch: Throwable -> L33
        if (TextUtils.isEmpty(r12) == true) goto L26;
        Map<String, Object> r13 = r6.a(r12);     // Catch: Throwable -> L33
        if (r13 == null) goto L26;
        if (r13.isEmpty() == true) goto L26;
        return r13;
    L5:
        if (r3.equalsIgnoreCase("null") == true) goto L8;
        r5 = r4.d("SELECT * FROM settingDB WHERE appId = " + r3);     // Catch: Throwable -> L33
    L33:
        th = move-exception;
        q0.b("ComponentUtil", th.getMessage(), th);
        return null;
    }

    private static /* synthetic */ void a(String r4, String r5) {
    L17:
        th = move-exception;
        q0.b("ComponentUtil", "update component appSetting error: " + th.getMessage(), th);
        return;
    L3:
        if (TextUtils.isEmpty(r4) == false) goto L5;
        return;
    L5:
        Map<String, Object> r3 = com.mbridge.msdk.config.component.database.a.a().d("SELECT * FROM settingDB WHERE appID = " + r5 + " AND type = 1");     // Catch: Throwable -> L17
        String r6 = r4.replaceAll("'", "''");     // Catch: Throwable -> L17
        long r7 = System.currentTimeMillis();     // Catch: Throwable -> L17
        if (r3 != null) goto L8;
    L15:
        com.mbridge.msdk.config.component.database.a.a().c("INSERT INTO settingDB (appID, unitID, type, timestamp, jsonString) VALUES (" + r5 + ",'',1," + r7 + ",'" + r6 + "')");     // Catch: Throwable -> L17
        return;
    L8:
        if (r3.isEmpty() == true) goto L15;
        Object r8 = r3.get("data");     // Catch: Throwable -> L17
        if ((r8 instanceof List) == false) goto L15;
        if (((List) r8).size() <= 0) goto L15;
        com.mbridge.msdk.config.component.database.a.a().c("UPDATE settingDB SET appID =" + r5 + ", unitID = '',  type = 1, timestamp = " + r7 + " , jsonString = '" + r6 + "' WHERE appID = " + r5);     // Catch: Throwable -> L17
    }

    public static int a(Object r3) {
        if (r3 != null) goto L16;
        return -1;
    L16:
        String r4 = String.valueOf(r3);     // Catch: Throwable -> L13
        if (r4.equalsIgnoreCase("null") == false) goto L17;
        return -1;
    L17:
        return Integer.parseInt(r4);
    L10:
        th = move-exception;
        q0.b("ComponentUtil", th.getMessage());     // Catch: Throwable -> L13
        return -1;
    L13:
        th = move-exception;
        q0.b("ComponentUtil", th.getMessage());
        return -1;
    }
}
