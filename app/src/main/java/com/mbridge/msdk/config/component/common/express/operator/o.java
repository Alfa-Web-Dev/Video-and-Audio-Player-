package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51905a;

    public o(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51905a = r3;
    }

    private Object a(String r3, Object r4, List<Object> r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4));
        r6.append(" and (");
        int r7 = 0;
    L7:
        if (r7 >= r5.size()) goto L15;
        if (r5.get(r7) == null) goto L14;
        r6.append(" ");
        r6.append(String.valueOf(r5.get(r7)));
        if (r7 >= (r5.size() - 1)) goto L14;
        r6.append(",");
    L14:
        r7 = r7 + 1;
        goto L7
    L15:
        r6.append(" )");
        return r6.toString();
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object b() {
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(new String());
    }

    private Object c(String r3, Object r4, List<Object> r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4));
        r6.append(" group by");
        int r7 = 0;
    L7:
        if (r7 >= r5.size()) goto L16;
        if (r5.get(r7) == null) goto L14;
        r6.append(" ");
        r6.append(String.valueOf(r5.get(r7)));
        if (r7 >= (r5.size() - 1)) goto L14;
        r6.append(",");
    L14:
        r7 = r7 + 1;
        goto L7
    L16:
        return r6.toString();
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object d(String r5, Object r6, List<Object> r7) {
        if (r6 == null) goto L38;
        if (r7 == null) goto L38;
        StringBuilder r3 = new StringBuilder(String.valueOf(r6));
        String r4 = "";
        if (r7.size() != 2) goto L14;
        Object r8 = r7.get(0);
        if (r8 == null) goto L11;
        r4 = String.valueOf(r8);
    L11:
        Object r9 = r7.get(1);
        if ((r9 instanceof Map) == false) goto L14;
        Map r10 = (Map) r9;
    L16:
        if (TextUtils.isEmpty(r4) == true) goto L36;
        if (r10 == null) goto L36;
        r3.append(" insert into " + r4);
        StringBuilder r11 = new StringBuilder(" (");
        StringBuilder r12 = new StringBuilder(" VALUES (");
        Iterator r13 = r10.keySet().iterator();
    L21:
        if (r13.hasNext() == false) goto L33;
        String r14 = (String) r13.next();
        Object r15 = r10.get(r14);
        r11.append(r14);
        if (r15 != null) goto L26;
        r12.append("NULL");
    L30:
        if (r13.hasNext() == true) goto L31;
        r11.append(" )");
        r12.append(" )");
        goto L21
    L31:
        r11.append(",");
        r12.append(",");
        goto L21
    L26:
        if ((r15 instanceof Number) == false) goto L28;
        r12.append(r15);
        goto L30
    L28:
        r12.append("'");
        r12.append(a(r15.toString()));
        r12.append("'");
        goto L30
    L33:
        r3.append(r11.toString());
        r3.append(r12.toString());
        return r3.toString();
    L36:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L14:
        r10 = null;
    L38:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object e(String r3, Object r4, List<Object> r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4));
        r6.append(" limit");
        int r7 = 0;
    L7:
        if (r7 >= r5.size()) goto L16;
        if (r5.get(r7) == null) goto L14;
        r6.append(" ");
        r6.append(String.valueOf(r5.get(r7)));
        if (r7 >= (r5.size() - 1)) goto L14;
        r6.append(",");
    L14:
        r7 = r7 + 1;
        goto L7
    L16:
        return r6.toString();
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object f(String r3, Object r4, List<Object> r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4));
        r6.append(" or (");
        int r7 = 0;
    L7:
        if (r7 >= r5.size()) goto L15;
        if (r5.get(r7) == null) goto L14;
        r6.append(" ");
        r6.append(String.valueOf(r5.get(r7)));
        if (r7 >= (r5.size() - 1)) goto L14;
        r6.append(",");
    L14:
        r7 = r7 + 1;
        goto L7
    L15:
        r6.append(" )");
        return r6.toString();
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object g(String r3, Object r4, List<Object> r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4));
        r6.append(" order by");
        int r7 = 0;
    L7:
        if (r7 >= r5.size()) goto L16;
        if (r5.get(r7) == null) goto L14;
        r6.append(" ");
        r6.append(String.valueOf(r5.get(r7)));
        if (r7 >= (r5.size() - 1)) goto L14;
        r6.append(",");
    L14:
        r7 = r7 + 1;
        goto L7
    L16:
        return r6.toString();
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a h(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == false) goto L61;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L61:
    L11:
        e = move-exception;
        q0.b("SQLOperator", e.getMessage(), e);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L8:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("829")) == false) goto L14;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(b());
    L14:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("830")) == false) goto L18;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(j(r3, r4, r5));
    L18:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("831")) == false) goto L22;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(b(r3, r4, r5));
    L22:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("832")) == false) goto L26;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(l(r3, r4, r5));
    L26:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("833")) == false) goto L30;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(r3, r4, r5));
    L30:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("834")) == false) goto L34;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(f(r3, r4, r5));
    L34:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("835")) == false) goto L38;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(g(r3, r4, r5));
    L38:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("836")) == false) goto L42;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(c(r3, r4, r5));
    L42:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("837")) == false) goto L46;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a());
    L46:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("838")) == false) goto L50;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(k(r3, r4, r5));
    L50:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("839")) == false) goto L54;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(d(r3, r4, r5));
    L54:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("840")) == false) goto L58;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(e(r3, r4, r5));
    L58:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object j(String r3, Object r4, List<Object> r5) {
        if (r5 == null) goto L4;
        StringBuilder r6 = new StringBuilder("select");
        int r7 = 0;
    L7:
        if (r7 >= r5.size()) goto L16;
        if (r5.get(r7) == null) goto L14;
        r6.append(" ");
        r6.append(String.valueOf(r5.get(r7)));
        if (r7 >= (r5.size() - 1)) goto L14;
        r6.append(",");
    L14:
        r7 = r7 + 1;
        goto L7
    L16:
        return r6.toString();
    L4:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object k(String r4, Object r5, List<Object> r6) {
        if (r5 == null) goto L30;
        if (r6 == null) goto L30;
        StringBuilder r3 = new StringBuilder(String.valueOf(r5));
        String r7 = "";
        if (r6.size() != 2) goto L14;
        Object r8 = r6.get(0);
        if (r8 == null) goto L11;
        r7 = String.valueOf(r8);
    L11:
        Object r9 = r6.get(1);
        if ((r9 instanceof Map) == false) goto L14;
        Map r10 = (Map) r9;
    L16:
        if (TextUtils.isEmpty(r7) == true) goto L28;
        if (r10 == null) goto L28;
        r3.append("update ");
        r3.append(r7);
        r3.append(" set");
        Iterator r11 = r10.keySet().iterator();
    L21:
        if (r11.hasNext() == false) goto L26;
        String r12 = (String) r11.next();
        r3.append(" ");
        r3.append(r12);
        r3.append("=");
        r3.append(r10.get(r12));
        if (r11.hasNext() == false) goto L21;
        r3.append(",");
        goto L21
    L26:
        return r3.toString();
    L28:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L14:
        r10 = null;
    L30:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object l(String r3, Object r4, List<Object> r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4));
        r6.append(" where");
        int r7 = 0;
    L7:
        if (r7 >= r5.size()) goto L16;
        if (r5.get(r7) == null) goto L14;
        r6.append(" ");
        r6.append(String.valueOf(r5.get(r7)));
        if (r7 >= (r5.size() - 1)) goto L14;
        r6.append(",");
    L14:
        r7 = r7 + 1;
        goto L7
    L16:
        return r6.toString();
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a i(String r3, Object r4, List<Object> r5) {
        if (b(r3) == false) goto L7;
        return h(r3, r4, r5);
    L7:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private Object b(String r3, Object r4, List<Object> r5) {
        if (r4 == null) goto L18;
        if (r5 == null) goto L18;
        StringBuilder r6 = new StringBuilder(String.valueOf(r4));
        r6.append(" from");
        int r7 = 0;
    L7:
        if (r7 >= r5.size()) goto L16;
        if (r5.get(r7) == null) goto L14;
        r6.append(" ");
        r6.append(String.valueOf(r5.get(r7)));
        if (r7 >= (r5.size() - 1)) goto L14;
        r6.append(",");
    L14:
        r7 = r7 + 1;
        goto L7
    L16:
        return r6.toString();
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Object a() {
        return new StringBuilder(" delete ");
    }

    private boolean b(String r3) {
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("829")) == false) goto L5;
        return true;
    L5:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("830")) == false) goto L7;
        return true;
    L7:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("831")) == false) goto L9;
        return true;
    L9:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("832")) == false) goto L11;
        return true;
    L11:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("833")) == false) goto L13;
        return true;
    L13:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("834")) == false) goto L15;
        return true;
    L15:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("835")) == false) goto L17;
        return true;
    L17:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("836")) == false) goto L19;
        return true;
    L19:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("837")) == false) goto L21;
        return true;
    L21:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("838")) == false) goto L23;
        return true;
    L23:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("839")) == false) goto L25;
        return true;
    L25:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("840")) == true) goto L41;
        return false;
    L41:
        return true;
    }

    private String a(String r3) {
        if (r3 != null) goto L6;
        return null;
    L6:
        return r3.replaceAll("'", "''");
    }
}
