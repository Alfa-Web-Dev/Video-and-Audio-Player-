package com.mbridge.msdk.config.dynamic.utils;

import com.mbridge.msdk.config.dynamic.baseview.cusview.XMLView;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class f {
    public static void a(XMLView r5, Object r6, Map<String, Object> r7) {
        if (r5 != null) goto L4;
        return;
    L4:
        if (r5.getXmlViewActionListener() == null) goto L18;
        com.mbridge.msdk.config.dynamic.baseview.touch.a r3 = r5.getTouchEventData();
        HashMap r4 = new HashMap();
        if (r3 == null) goto L13;
        HashMap<String, Object> r8 = r3.a();
        if (r8 == null) goto L13;
        com.mbridge.msdk.config.dynamic.baseview.touch.a.C0241a r9 = r3.b();
        if (r9 == null) goto L12;
        r8.put("click_x", String.valueOf(r9.f52675b));
        r8.put("click_y", String.valueOf(r9.f52676c));
    L12:
        r8.put("click_time", String.valueOf(System.currentTimeMillis()));
        r4.putAll(r8);
    L13:
        if (r7 == null) goto L15;
        r4.putAll(r7);
    L15:
        r5.getXmlViewActionListener().a(String.valueOf(r6), r4);
        return;
    }
}
