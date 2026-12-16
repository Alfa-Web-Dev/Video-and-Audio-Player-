package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51882a;

    public a(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51882a = r3;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r3, Object r4, List<Object> r5) {
        if ((r4 instanceof List) == false) goto L5;
        List<Object> r6 = (List) r4;
    L10:
        if (r5 != null) goto L12;
    L14:
        Object r7 = null;
    L61:
    L19:
        e = move-exception;
        q0.b("ArrayOperator", "Error handling array operation: " + r3 + ", " + e.getMessage(), e);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L16:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("860")) == false) goto L22;
        return a();
    L22:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("861")) == false) goto L26;
        return b(r6, r7);
    L26:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("862")) == false) goto L30;
        return a(r6, r7);
    L30:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("863")) == false) goto L34;
        return c(r6, r7);
    L34:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("864")) == false) goto L38;
        return b(r6);
    L38:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("865")) == false) goto L42;
        return a(r6);
    L42:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("866")) == false) goto L46;
        return d(r6, r7);
    L46:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("867")) == false) goto L50;
        return g(r6, r7);
    L50:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("868")) == false) goto L54;
        return e(r6, r7);
    L54:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("869")) == false) goto L58;
        return f(r6, r7);
    L58:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L12:
        if (r5.isEmpty() == true) goto L14;
        r7 = r5.get(0);
        goto L61
    L5:
        if (r4 != null) goto L7;
    L9:
        r6 = null;
        goto L10
    L7:
        if (r4.getClass().isArray() == false) goto L9;
        r6 = new ArrayList(Arrays.asList(new Object[]{r4}));
        goto L10
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a c(List<Object> r3, Object r4) {
        if (r3 != null) goto L6;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L6:
        if ((r4 instanceof List) == false) goto L23;
        Iterator r5 = ((List) r4).iterator();
    L9:
        if (r5.hasNext() == false) goto L21;
        Object r6 = r5.next();
        if (r3.contains(r6) == true) goto L12;
        if ((r6 instanceof Integer) == false) goto L9;
        int r7 = ((Integer) r6).intValue();
        int r8 = r3.size();
        if (r7 < 0) goto L9;
        if (r7 > (r8 - 1)) goto L9;
        r3.remove(r7);
        goto L9
    L12:
        r3.remove(r6);
        goto L9
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    L23:
        if (r3.contains(r4) == false) goto L26;
        r3.remove(r4);
    L33:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    L26:
        if ((r4 instanceof Integer) == false) goto L33;
        int r9 = ((Integer) r4).intValue();
        int r10 = r3.size();
        if (r9 < 0) goto L33;
        if (r9 > (r10 - 1)) goto L33;
        r3.remove(r9);
        goto L33
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a d(List<Object> r3, Object r4) {
        if (r3 == null) goto L23;
        if (r4 == null) goto L23;
        if ((r4 instanceof List) == false) goto L17;
        Iterator r5 = ((List) r4).iterator();
    L9:
        if (r5.hasNext() == false) goto L13;
        if (r3.contains(r5.next()) == true) goto L9;
        boolean r6 = false;
    L15:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.valueOf(r6));
    L13:
        r6 = true;
        goto L15
    L17:
        if (r3.contains(r4) == false) goto L21;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.TRUE);
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.FALSE);
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.FALSE);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a e(List<Object> r4, Object r5) {
        if ((r5 instanceof Integer) == false) goto L5;
        int r3 = ((Integer) r5).intValue();
    L7:
        if ((r5 instanceof String) == false) goto L9;
        r3 = Integer.parseInt((String) r5);
    L9:
        if (r3 < 0) goto L15;
        if (r3 > (r4.size() - 1)) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r4.subList(0, r3));
    L15:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L5:
        r3 = 0;
        goto L7
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a f(List<Object> r3, Object r4) {
        if ((r4 instanceof Integer) == false) goto L5;
        int r5 = ((Integer) r4).intValue();
    L7:
        if ((r4 instanceof String) == false) goto L9;
        r5 = Integer.parseInt((String) r4);
    L9:
        if (r5 < 0) goto L15;
        if (r5 > (r3.size() - 1)) goto L15;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3.subList(r3.size() - r5, r3.size()));
    L15:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L5:
        r5 = 0;
        goto L7
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a g(List<Object> r5, Object r6) {
        if (r5 == null) goto L4;
        StringBuilder r3 = new StringBuilder();
        int r4 = 0;
    L7:
        if (r4 >= r5.size()) goto L19;
        Object r7 = r5.get(r4);
        if ((r7 instanceof String) == false) goto L11;
        r3.append(r7);
    L14:
        if (r4 >= (r5.size() - 1)) goto L17;
        if (r6 == null) goto L17;
        r3.append(r6);
    L17:
        r4 = r4 + 1;
        goto L7
    L11:
        if (r7 == null) goto L14;
        r3.append(r7.toString());
        goto L14
    L19:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3.toString());
    L4:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a("");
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

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a() {
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(new ArrayList());
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(List<Object> r3, Object r4) {
        if (r3 != null) goto L8;
        if (r4 == null) goto L5;
        r3 = new ArrayList();
        goto L8
    L5:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L8:
        if ((r4 instanceof List) == false) goto L11;
        r3.addAll((List) r4);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    L11:
        q0.a("ArrayOperator", "ArrayAddFromArray rightObj is not List");
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(List<Object> r3) {
        if (r3 != null) goto L6;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(0);
    L6:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Integer.valueOf(r3.size()));
    }

    private boolean a(String r3) {
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("860")) == false) goto L5;
        return true;
    L5:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("861")) == false) goto L7;
        return true;
    L7:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("862")) == false) goto L9;
        return true;
    L9:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("863")) == false) goto L11;
        return true;
    L11:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("864")) == false) goto L13;
        return true;
    L13:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("865")) == false) goto L15;
        return true;
    L15:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("866")) == false) goto L17;
        return true;
    L17:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("867")) == false) goto L19;
        return true;
    L19:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("868")) == false) goto L21;
        return true;
    L21:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("869")) == true) goto L35;
        return false;
    L35:
        return true;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(List<Object> r3, Object r4) {
        if (r3 != null) goto L7;
        if (r4 == null) goto L5;
        r3 = new ArrayList();
        goto L7
    L5:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L7:
        r3.add(r4);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(List<Object> r3) {
        if (r3 == null) goto L5;
        r3.clear();
    L5:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r3);
    }
}
