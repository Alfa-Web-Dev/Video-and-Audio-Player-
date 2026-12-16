package com.mbridge.msdk.config.component.common.express;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class c {
    public static Object a(String r4, com.mbridge.msdk.config.dynamic.binddata.wrapper.a r5) {
        if (TextUtils.isEmpty(r4) == false) goto L6;
        return null;
    L6:
        if (r4.startsWith("$") == true) goto L11;
        if (r4.startsWith("[") == true) goto L11;
        return r4;
    L11:
        if (r4.startsWith("[") == false) goto L18;
        String r6 = r4.replaceAll("[\\[\\]]", "");
        if (r6.split(",").length != 0) goto L16;
        return null;
    L16:
        return a(r5, new String[]{r6});
    L18:
        if (r4.startsWith("$") == true) goto L20;
        return null;
    L20:
        return a(r5, new String[]{r4});
    }

    private static Object a(com.mbridge.msdk.config.dynamic.binddata.wrapper.a r10, String... r11) {
        if (r11.length != 0) goto L6;
        return null;
    L6:
        ArrayList r3 = new ArrayList();
        int r4 = r11.length;
        int r5 = 0;
    L7:
        if (r5 >= r4) goto L27;
        String[] r6 = r11[r5].replace("$", "").split("\\.");
        if (r6.length == 0) goto L26;
        if (r10.a(r6[0]) == false) goto L14;
        Object r7 = r10;
    L15:
        int r8 = r6.length;
        int r9 = 0;
        Object r12 = r7;
    L16:
        if (r9 >= r8) goto L23;
        String r13 = r6[r9];
        if ((r12 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L20;
        Object r14 = a((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r12, r13);
    L21:
        r9 = r9 + 1;
        r12 = r14;
        goto L16
    L20:
        r14 = a(r12, r13);
        goto L21
    L23:
        if (r11.length == 1) goto L24;
        r3.add(r12);
        goto L26
    L24:
        return r12;
    L14:
        HashMap r15 = new HashMap();
        r15.put(r6[0], r10);
        r7 = r15;
    L26:
        r5 = r5 + 1;
        goto L7
    L27:
        return r3;
    }

    private static Object a(com.mbridge.msdk.config.dynamic.binddata.wrapper.a r3, String r4) {
    L6:
        e = move-exception;
        q0.b("ExpressionExecutor", e.getMessage(), e);
        return null;
    L3:
        if (r3.a(r4) == false) goto L12;
        return r3.b(r4);
    L12:
        return null;
    }

    private static Object a(Object r3, String r4) {
    L7:
        e = move-exception;
        q0.b("ExpressionExecutor", e.getMessage(), e);
        return null;
    L4:
        if ((r3 instanceof Map) == true) goto L6;
        if (r3 != null) goto L11;
        return null;
    L11:
        Field r5 = r3.getClass().getDeclaredField(r4);     // Catch: Exception -> L7
        r5.setAccessible(true);     // Catch: Exception -> L7
        return r5.get(r3);
    L6:
        return ((Map) r3).get(r4);
    }
}
