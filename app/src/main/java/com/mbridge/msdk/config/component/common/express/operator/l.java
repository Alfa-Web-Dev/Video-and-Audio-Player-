package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51901a;

    public l(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51901a = r3;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
    L7:
        e = move-exception;
        q0.b("MapOperator", "Error handling map operation: " + r3 + ", " + e.getMessage(), e);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L4:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("849")) == false) goto L10;
        return a();
    L10:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("850")) == false) goto L14;
        return d(r4, r5);
    L14:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("851")) == false) goto L18;
        return f(r4, r5);
    L18:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("852")) == false) goto L22;
        return c(r4, r5);
    L22:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("853")) == false) goto L26;
        return a(r4, r5);
    L26:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("854")) == false) goto L30;
        return e(r4, r5);
    L30:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("855")) == false) goto L34;
        return e(r4);
    L34:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("856")) == false) goto L38;
        return d(r4);
    L38:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("857")) == false) goto L42;
        return g(r4, r5);
    L42:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("858")) == false) goto L46;
        return a(r4);
    L46:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("859")) == false) goto L50;
        return b(r4, r5);
    L50:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("897")) == false) goto L54;
        return b(r4);
    L54:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("898")) == false) goto L58;
        return c(r4);
    L58:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a c(Object r3, List<Object> r4) {
        if (r4 != null) goto L4;
    L6:
        String r5 = "";
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L18;
        if ((r3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L14;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r3).b(r5));
    L14:
        if ((r3 instanceof Map) == false) goto L18;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(((Map) r3).get(r5));
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L4:
        if (r4.isEmpty() == true) goto L6;
        r5 = String.valueOf(r4.get(0));
        goto L8
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a d(Object r3, List<Object> r4) {
        if (r4 != null) goto L4;
    L6:
        String r5 = "";
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L17;
        Map<String, Object> r6 = new com.mbridge.msdk.config.dynamic.utils.e().a(new JSONObject(r5));     // Catch: JSONException -> L11
    L13:
        if (r6 == null) goto L17;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r6);
    L11:
        e = move-exception;
        q0.b("MapOperator", e.getMessage());
        r6 = null;
    L17:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L4:
        if (r4.isEmpty() == true) goto L6;
        r5 = String.valueOf(r4.get(0));
        goto L8
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a e(Object r3, List<Object> r4) {
        if (r4 != null) goto L4;
    L6:
        String r5 = "";
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L18;
        if ((r3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L14;
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r6 = (com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r3;
        r6.c(r5);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r6);
    L14:
        if ((r3 instanceof Map) == false) goto L18;
        Map r7 = (Map) r3;
        r7.remove(r5);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r7);
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L4:
        if (r4.isEmpty() == true) goto L6;
        r5 = String.valueOf(r4.get(0));
        goto L8
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a f(Object r3, List<Object> r4) {
        if (r4 == null) goto L16;
        if (r4.size() != 2) goto L16;
        String r5 = String.valueOf(r4.get(0));
        Object r6 = r4.get(1);
        if (TextUtils.isEmpty(r5) == true) goto L16;
        if ((r3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L12;
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r7 = (com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r3;
        r7.a(r5.trim(), r6);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r7);
    L12:
        if ((r3 instanceof Map) == false) goto L16;
        Map r8 = (Map) r3;
        r8.put(r5.trim(), r6);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r8);
    L16:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a g(Object r5, List<Object> r6) {
        boolean r3 = r5 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a;
        if (r3 == false) goto L5;
    L9:
        if (r3 == false) goto L14;
        Map r4 = new HashMap();
        Iterator<Map.Entry<String, Object>> r7 = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r5).a().iterator();
    L12:
        if (r7.hasNext() == false) goto L16;
        Map.Entry<String, Object> r8 = r7.next();
        r4.put(r8.getKey(), r8.getValue());
    L16:
        if (r6 != null) goto L18;
    L22:
        String r9 = "and";
    L23:
        StringBuilder r10 = new StringBuilder();
        Iterator r11 = r4.entrySet().iterator();
        boolean r12 = true;
    L25:
        if (r11.hasNext() == false) goto L31;
        Map.Entry r13 = (Map.Entry) r11.next();
        if (r12 == true) goto L29;
        r10.append(" ");
        r10.append(r9);
        r10.append(" ");
    L29:
        r10.append((String) r13.getKey());
        r10.append("=");
        r10.append(r13.getValue());
        r12 = false;
        goto L25
    L31:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r10.toString());
    L18:
        if (r6.isEmpty() == true) goto L22;
        r9 = "or";
        if ("or".equals(String.valueOf(r6.get(0)).trim().toLowerCase()) == false) goto L22;
    L14:
        r4 = (Map) r5;
        goto L16
    L5:
        if ((r5 instanceof Map) == true) goto L9;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == false) goto L7;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L7:
        if (a(r3) == false) goto L11;
        return a(r3, r4, r5);
    L11:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(Object r3, List<Object> r4) {
        if (r4 != null) goto L4;
    L6:
        String r5 = "";
    L8:
        if (TextUtils.isEmpty(r5) == true) goto L18;
        if ((r3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L14;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.valueOf(((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r3).a(r5)));
    L14:
        if ((r3 instanceof Map) == false) goto L18;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.valueOf(((Map) r3).containsKey(r5)));
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.FALSE);
    L4:
        if (r4.isEmpty() == true) goto L6;
        r5 = String.valueOf(r4.get(0));
        goto L8
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a d(Object r4) {
        boolean r3 = r4 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a;
        if (r3 == false) goto L5;
    L9:
        if (r3 == false) goto L14;
        Map r5 = new HashMap();
        Iterator<Map.Entry<String, Object>> r6 = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r4).a().iterator();
    L12:
        if (r6.hasNext() == false) goto L16;
        Map.Entry<String, Object> r7 = r6.next();
        r5.put(r7.getKey(), r7.getValue());
    L16:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(new JSONObject(r5).toString());
    L14:
        r5 = (Map) r4;
        goto L16
    L5:
        if ((r4 instanceof Map) == true) goto L9;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a c(Object r4) {
        ArrayList r3 = new ArrayList();
        if ((r4 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L8;
        Collection<Object> r5 = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r4).g();
        if (r5.isEmpty() == true) goto L8;
        r3.addAll(r5);
    L8:
        if ((r4 instanceof Map) == false) goto L13;
        Collection r6 = ((Map) r4).values();
        if (r6.isEmpty() == true) goto L13;
        r3.addAll(r6);
    L13:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a e(Object r6) {
        boolean r3 = r6 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a;
        if (r3 == false) goto L5;
    L9:
        if (r3 == false) goto L14;
        Map r4 = new HashMap();
        Iterator<Map.Entry<String, Object>> r7 = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r6).a().iterator();
    L12:
        if (r7.hasNext() == false) goto L28;
        Map.Entry<String, Object> r5 = r7.next();
        r4.put(r5.getKey(), r5.getValue());
    L28:
        StringBuilder r8 = new StringBuilder();     // Catch: Throwable -> L21
        Iterator r9 = r4.entrySet().iterator();     // Catch: Throwable -> L21
        boolean r10 = true;
    L17:
        if (r9.hasNext() == false) goto L24;
        Map.Entry r11 = (Map.Entry) r9.next();     // Catch: Throwable -> L21
        if (r10 == true) goto L23;
        r8.append("&");     // Catch: Throwable -> L21
    L23:
        r8.append(URLEncoder.encode((String) r11.getKey(), "UTF-8"));     // Catch: Throwable -> L21
        r8.append("=");     // Catch: Throwable -> L21
        r8.append(URLEncoder.encode(String.valueOf(r11.getValue()), "UTF-8"));     // Catch: Throwable -> L21
        r10 = false;
        goto L17
    L24:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r8.toString());
    L21:
        th = move-exception;
        q0.b("MapOperator", "Error encoding URL parameters: " + th.getMessage(), th);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L14:
        r4 = (Map) r6;
        goto L28
    L5:
        if ((r6 instanceof Map) == true) goto L9;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(Object r4) {
        ArrayList r3 = new ArrayList();
        if ((r4 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L8;
        Set<String> r5 = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r4).e();
        if (r5.isEmpty() == true) goto L8;
        r3.addAll(r5);
    L8:
        if ((r4 instanceof Map) == false) goto L13;
        Set r6 = ((Map) r4).keySet();
        if (r6.isEmpty() == true) goto L13;
        r3.addAll(r6);
    L13:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a() {
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(new HashMap());
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(Object r3, List<Object> r4) {
        if (r4 != null) goto L4;
    L6:
        Object r5 = null;
    L8:
        if ((r5 instanceof Map) == false) goto L16;
        Map<? extends String, ?> r6 = (Map) r5;
        if ((r3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L13;
        ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r3).a(r6);
        goto L16
    L13:
        if ((r3 instanceof Map) == false) goto L16;
        ((Map) r3).putAll(r6);
    L16:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    L4:
        if (r4.isEmpty() == true) goto L6;
        r5 = r4.get(0);
        goto L8
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(Object r3) {
        if ((r3 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L7;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Integer.valueOf(((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r3).f()));
    L7:
        if ((r3 instanceof Map) == false) goto L11;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Integer.valueOf(((Map) r3).size()));
    L11:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(0);
    }

    private boolean a(String r3) {
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("849")) == false) goto L5;
        return true;
    L5:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("850")) == false) goto L7;
        return true;
    L7:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("851")) == false) goto L9;
        return true;
    L9:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("852")) == false) goto L11;
        return true;
    L11:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("853")) == false) goto L13;
        return true;
    L13:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("854")) == false) goto L15;
        return true;
    L15:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("855")) == false) goto L17;
        return true;
    L17:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("856")) == false) goto L19;
        return true;
    L19:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("857")) == false) goto L21;
        return true;
    L21:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("858")) == false) goto L23;
        return true;
    L23:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("859")) == false) goto L25;
        return true;
    L25:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("897")) == false) goto L27;
        return true;
    L27:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("898")) == true) goto L44;
        return false;
    L44:
        return true;
    }
}
