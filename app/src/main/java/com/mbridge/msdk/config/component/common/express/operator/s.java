package com.mbridge.msdk.config.component.common.express.operator;

import android.net.Uri;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51916a;

    public s(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51916a = r3;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r4, Object r5, List<Object> r6) {
        if (r5 != null) goto L5;
    L8:
        if (r5 != null) goto L72;
        r5 = "";
    L72:
    L15:
        e = move-exception;
        q0.b("UrlOperator", e.getMessage());
    L17:
        Uri r7 = null;
    L74:
    L22:
        e = move-exception;
        q0.b("UrlOperator", e.getMessage(), e);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L19:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("822")) == false) goto L25;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(c(r7, r6));
    L25:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("823")) == false) goto L29;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(b(r7, r6));
    L29:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("824")) == false) goto L33;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(r7, r6));
    L33:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("884")) == false) goto L40;
        if (r7 != null) goto L36;
        String r8 = null;
    L38:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r8);
    L36:
        r8 = r7.getHost();     // Catch: Exception -> L22
        goto L38
    L40:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("885")) == false) goto L47;
        if (r7 != null) goto L43;
        String r9 = null;
    L45:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r9);
    L43:
        r9 = r7.getScheme();     // Catch: Exception -> L22
        goto L45
    L47:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("825")) == false) goto L54;
        if (r7 != null) goto L50;
        String r10 = null;
    L52:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r10);
    L50:
        r10 = r7.getQuery();     // Catch: Exception -> L22
        goto L52
    L54:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("826")) == false) goto L58;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(b(r7));
    L58:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("827")) == false) goto L62;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(r7));
    L62:
        if (r4.equals(com.mbridge.msdk.config.component.common.util.c.b("828")) == false) goto L69;
        if (r7 != null) goto L65;
        String r11 = null;
    L67:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r11);
    L65:
        r11 = r7.getScheme() + "://" + r7.getHost() + r7.getPath();     // Catch: Exception -> L22
        goto L67
    L69:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L12:
        if (TextUtils.isEmpty(r5.toString()) == true) goto L17;
        r7 = Uri.parse(r5.toString());     // Catch: Exception -> L15
        goto L74
    L5:
        if ((r5 instanceof String) == true) goto L8;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private Object c(Uri r4, List<Object> r5) {
        if (r4 != null) goto L5;
        return null;
    L5:
        Uri.Builder r3 = r4.buildUpon();
        if (r5 == null) goto L20;
        if (r5.size() != 2) goto L20;
        String r6 = String.valueOf(r5.get(0));
        String r7 = String.valueOf(r5.get(1));
        if (TextUtils.isEmpty(r6) == true) goto L20;
        if (TextUtils.isEmpty(r7) == true) goto L20;
        Map<String, String> r8 = a(r4);
        r8.put(r6, r7);
        r3.clearQuery();
        Iterator<Map.Entry<String, String>> r9 = r8.entrySet().iterator();
    L15:
        if (r9.hasNext() == false) goto L18;
        Map.Entry<String, String> r10 = r9.next();
        r3.appendQueryParameter(r10.getKey(), r10.getValue());
        goto L15
    L18:
        return r3.build().toString();
    L20:
        return r3.build().toString();
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L7:
        if (a(r3) == false) goto L11;
        return b(r3, r4, r5);
    L11:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private Object a(Uri r3, List<Object> r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Uri.Builder r5 = r3.buildUpon();
        if (r4 == null) goto L14;
        if (r4.isEmpty() == true) goto L14;
        String r6 = String.valueOf(r4.get(0));
        if (TextUtils.isEmpty(r6) == true) goto L14;
        return r5.authority(r6).build().toString();
    L14:
        return r5.build().toString();
    }

    private Map<String, String> a(Uri r8) {
        if (r8 != null) goto L5;
        return null;
    L5:
        HashMap r3 = new HashMap();
        String r9 = r8.getQuery();
        if (TextUtils.isEmpty(r9) == true) goto L13;
        String[] r10 = r9.split("&");
        int r4 = r10.length;
        int r5 = 0;
    L8:
        if (r5 >= r4) goto L13;
        String[] r6 = r10[r5].split("=");
        if (r6.length != 2) goto L12;
        r3.put(r6[0], r6[1]);
    L12:
        r5 = r5 + 1;
    L13:
        return r3;
    }

    private boolean a(String r3) {
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("822")) == false) goto L5;
        return true;
    L5:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("823")) == false) goto L7;
        return true;
    L7:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("824")) == false) goto L9;
        return true;
    L9:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("884")) == false) goto L11;
        return true;
    L11:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("885")) == false) goto L13;
        return true;
    L13:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("825")) == false) goto L15;
        return true;
    L15:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("826")) == false) goto L17;
        return true;
    L17:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("827")) == false) goto L19;
        return true;
    L19:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("828")) == true) goto L32;
        return false;
    L32:
        return true;
    }

    private Object b(Uri r3, List<Object> r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        Uri.Builder r5 = r3.buildUpon();
        if (r4 == null) goto L18;
        if (r4.isEmpty() == true) goto L18;
        String r6 = String.valueOf(r4.get(0));
        if (TextUtils.isEmpty(r6) == true) goto L18;
        Map<String, String> r7 = a(r3);
        r7.remove(r6.trim());
        r5.clearQuery();
        Iterator<Map.Entry<String, String>> r8 = r7.entrySet().iterator();
    L13:
        if (r8.hasNext() == false) goto L16;
        Map.Entry<String, String> r9 = r8.next();
        r5.appendQueryParameter(r9.getKey(), r9.getValue());
        goto L13
    L16:
        return r5.build().toString();
    L18:
        return r5.build().toString();
    }

    private Object b(Uri r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = r3.getQuery();
        if (TextUtils.isEmpty(r4) == false) goto L8;
        return null;
    L8:
        return r4.split("&");
    }
}
