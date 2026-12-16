package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import androidx.webkit.ProxyConfig;
import com.mbridge.msdk.foundation.tools.q0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class d {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f51885b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51886a;

    static {
        f51885b = Arrays.asList(new String[]{"+", "-", ProxyConfig.MATCH_ALL_SCHEMES, "/", "%"});
    }

    public d(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51886a = r3;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r6, Object r7, List<Object> r8) {
        if (r8 != null) goto L5;
    L7:
        Object r9 = null;
    L8:
        Double r10 = a(r7);
        Double r11 = a(r9);
        if (r10 == null) goto L60;
        if (r11 == null) goto L60;
        int r3 = r6.hashCode();     // Catch: Exception -> L26
        if (r3 == 37) goto L42;
        if (r3 == 45) goto L39;
        if (r3 == 47) goto L32;
        if (r3 == 42) goto L29;
        if (r3 == 43) goto L24;
    L49:
        Double r12 = null;
    L50:
        if (r12 == null) goto L58;
        double r13 = r12.doubleValue();
        if (a(r13) == false) goto L54;
        Object r14 = Integer.valueOf(r12.intValue());
    L56:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r14);
    L54:
        r14 = Double.valueOf(b(r13));
        goto L56
    L58:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L24:
        if (r6.equals("+") == false) goto L49;
        r12 = Double.valueOf(r10.doubleValue() + r11.doubleValue());     // Catch: Exception -> L26
        goto L50
    L29:
        if (r6.equals(ProxyConfig.MATCH_ALL_SCHEMES) == false) goto L49;
        r12 = Double.valueOf(r10.doubleValue() * r11.doubleValue());     // Catch: Exception -> L26
        goto L50
    L32:
        if (r6.equals("/") == false) goto L49;
        if (r11.doubleValue() == 0.0d) goto L37;
        r12 = Double.valueOf(new BigDecimal(r10.doubleValue()).divide(new BigDecimal(r11.doubleValue()), 10, RoundingMode.HALF_UP).doubleValue());     // Catch: Exception -> L26
        goto L50
    L37:
        throw new ArithmeticException("Division by zero");     // Catch: Exception -> L26
    L39:
        if (r6.equals("-") == false) goto L49;
        r12 = Double.valueOf(r10.doubleValue() - r11.doubleValue());     // Catch: Exception -> L26
        goto L50
    L42:
        if (r6.equals("%") == false) goto L49;
        if (r11.doubleValue() == 0.0d) goto L47;
        r12 = Double.valueOf(r10.doubleValue() % r11.doubleValue());     // Catch: Exception -> L26
        goto L50
    L47:
        throw new ArithmeticException("Modulo by zero");     // Catch: Exception -> L26
    L26:
        e = move-exception;
        q0.b("BasicArithmeticOperator", e.getMessage());
    L60:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L5:
        if (r8.isEmpty() == true) goto L7;
        r9 = r8.get(0);
        goto L8
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        Iterator<String> r6 = f51885b.iterator();
    L8:
        if (r6.hasNext() == false) goto L15;
        if (r3.contains(r6.next()) == false) goto L8;
        return b(r3, r4, r5);
    L15:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L5:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private Double a(Object r3) {
        if (r3 != null) goto L6;
        return Double.valueOf(0.0d);
    L6:
        if ((r3 instanceof Number) == true) goto L8;
        return Double.valueOf(Double.parseDouble(String.valueOf(r3)));
    L11:
        return null;
    L8:
        return Double.valueOf(((Number) r3).doubleValue());
    }

    private boolean a(double r5) {
        if (Double.isNaN(r5) == false) goto L5;
    L11:
        return false;
    L5:
        if (Double.isInfinite(r5) == true) goto L11;
        if (r5 != Math.floor(r5)) goto L11;
        return true;
    }

    private double b(double r3) {
        return new BigDecimal(r3).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }
}
