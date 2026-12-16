package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f51902b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51903a;

    static {
        f51902b = Arrays.asList(new String[]{com.mbridge.msdk.config.component.common.util.c.b("841"), com.mbridge.msdk.config.component.common.util.c.b("842"), com.mbridge.msdk.config.component.common.util.c.b("843"), com.mbridge.msdk.config.component.common.util.c.b("844"), com.mbridge.msdk.config.component.common.util.c.b("845"), com.mbridge.msdk.config.component.common.util.c.b("846"), com.mbridge.msdk.config.component.common.util.c.b("847"), com.mbridge.msdk.config.component.common.util.c.b("848")});
    }

    public m(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51903a = r3;
    }

    private Object a(double r3) {
        if (Double.isNaN(r3) == true) goto L14;
        if (Double.isInfinite(r3) == true) goto L14;
        if (r3 != Math.floor(r3)) goto L12;
        return Integer.valueOf((int) r3);
    L12:
        return Double.valueOf(b(r3));
    L14:
        return Double.valueOf(r3);
    }

    private double b(double r3) {
        return new BigDecimal(r3).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r11, Object r12, List<Object> r13) {
        if (r12 != null) goto L92;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L92:
    L11:
        e = e;
        double r4 = 0.0d;
        double r6 = 0.0d;
    L13:
        Object r14 = null;
    L42:
        q0.b("MathOperator", e.getMessage(), e);
        Object r15 = r14;
    L91:
    L47:
        e = move-exception;
        q0.b("MathOperator", e.getMessage());
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L44:
        if (r11.equals(com.mbridge.msdk.config.component.common.util.c.b("841")) == false) goto L50;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.abs(r4)));
    L50:
        if (r11.equals(com.mbridge.msdk.config.component.common.util.c.b("842")) == false) goto L54;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.ceil(r4)));
    L54:
        if (r11.equals(com.mbridge.msdk.config.component.common.util.c.b("843")) == false) goto L58;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.floor(r4)));
    L58:
        if (r11.equals(com.mbridge.msdk.config.component.common.util.c.b("844")) == false) goto L62;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.round(r4)));
    L62:
        if (r11.equals(com.mbridge.msdk.config.component.common.util.c.b("845")) == false) goto L68;
        if (r15 == null) goto L66;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.pow(r4, r6)));
    L66:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L68:
        if (r11.equals(com.mbridge.msdk.config.component.common.util.c.b("846")) == false) goto L72;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.sqrt(r4)));
    L72:
        if (r11.equals(com.mbridge.msdk.config.component.common.util.c.b("847")) == false) goto L78;
        if (r15 == null) goto L76;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(Math.atan2(r4, r6)));
    L76:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L78:
        if (r11.equals(com.mbridge.msdk.config.component.common.util.c.b("848")) == false) goto L86;
        if (r6 <= 0.0d) goto L84;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Integer.valueOf((int) (Math.random() * ((double) ((int) Math.floor(r6))))));
    L84:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L86:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L8:
        if ((r12 instanceof Number) == false) goto L14;
        r4 = ((Number) r12).doubleValue();     // Catch: Exception -> L11
    L94:
    L20:
        e = e;
        r6 = 0.0d;
        goto L13
    L16:
        if ((r12 instanceof String) == true) goto L18;
    L22:
        if (r13 != null) goto L24;
    L41:
        r6 = 0.0d;
        r15 = null;
        goto L91
    L24:
        if (r13.isEmpty() == true) goto L41;
        r15 = r13.get(0);     // Catch: Exception -> L20
    L30:
        e = move-exception;
        r14 = r15;
        e = e;
        r6 = 0.0d;
        goto L42
    L27:
        if ((r15 instanceof Number) == false) goto L32;
        r6 = ((Number) r15).doubleValue();     // Catch: Exception -> L30
    L89:
    L39:
        e = move-exception;
        r14 = r15;
        e = e;
        goto L42
    L34:
        if ((r15 instanceof String) == false) goto L91;
        if (TextUtils.isEmpty(r15.toString()) == true) goto L91;
        r6 = Double.parseDouble(r15.toString());     // Catch: Exception -> L39
        goto L91
    L32:
        r6 = 0.0d;
        goto L89
    L18:
        if (TextUtils.isEmpty(r12.toString()) == true) goto L22;
        r4 = Double.parseDouble(r12.toString());     // Catch: Exception -> L20
        goto L22
    L14:
        r4 = 0.0d;
        goto L94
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

    private boolean a(String r3) {
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("841")) == false) goto L5;
        return true;
    L5:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("842")) == false) goto L7;
        return true;
    L7:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("843")) == false) goto L9;
        return true;
    L9:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("844")) == false) goto L11;
        return true;
    L11:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("845")) == false) goto L13;
        return true;
    L13:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("846")) == false) goto L15;
        return true;
    L15:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("847")) == false) goto L17;
        return true;
    L17:
        if (r3.equals(com.mbridge.msdk.config.component.common.util.c.b("848")) == true) goto L29;
        return false;
    L29:
        return true;
    }
}
