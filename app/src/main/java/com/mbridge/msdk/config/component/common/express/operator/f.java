package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f51889b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51890a;

    static {
        f51889b = Arrays.asList(new String[]{"+=", "-=", "*=", "/=", "%="});
    }

    public f(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51890a = r3;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r9, Object r10, List<Object> r11) {
        Object r6 = a(r11);
        if ((r10 instanceof com.mbridge.msdk.config.component.common.express.entities.a) == false) goto L6;
        com.mbridge.msdk.config.component.common.express.entities.a r12 = (com.mbridge.msdk.config.component.common.express.entities.a) r10;
        String r13 = r12.a();
        Object r14 = r12.b();
    L5:
        String r3 = r13;
        if (TextUtils.isEmpty(r3) == false) goto L12;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L12:
        if ((r14 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L16;
        com.mbridge.msdk.config.dynamic.binddata.wrapper.a r4 = (com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r14;
        return a(r4, r3, r9, r4.b(r3), r6);
    L16:
        if ((r14 instanceof Map) == false) goto L20;
        Map r5 = (Map) r14;
        return a(r5, r3, r9, r5.get(r3), r6);
    L20:
        if ((r14 instanceof List) == false) goto L31;
        int r7 = Integer.parseInt(r3);     // Catch: NumberFormatException -> L29
        if (r7 >= 0) goto L24;
    L27:
        q0.b("CompoundAssignOp", "List index out of bounds: " + r3 + ", list size: " + ((List) r14).size());     // Catch: NumberFormatException -> L29
        goto L31
    L24:
        if (r7 >= ((List) r14).size()) goto L27;
        return a((List) r14, r7, r9, ((List) r14).get(r7), r6);
    L29:
        q0.b("CompoundAssignOp", "Invalid list index: " + r3);
    L31:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L6:
        r13 = "";
        r14 = null;
        goto L5
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        String r6 = r3.trim();
        Iterator<String> r7 = f51889b.iterator();
    L8:
        if (r7.hasNext() == false) goto L15;
        if (r6.equals(r7.next()) == false) goto L8;
        return b(r6, r4, r5);
    L15:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L5:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private Object a(List<Object> r3) {
        if (r3 != null) goto L4;
        return null;
    L4:
        if (r3.isEmpty() == false) goto L6;
        return null;
    L6:
        return r3.get(0);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(com.mbridge.msdk.config.dynamic.binddata.wrapper.a r3, String r4, String r5, Object r6, Object r7) {
        Double r8 = a(r6);
        Double r9 = a(r7);
        if (r8 == null) goto L22;
        if (r9 == null) goto L22;
        Object r10 = a(r8, r9, r5);     // Catch: Exception -> L11
        if ((r10 instanceof Double) == false) goto L20;
        double r11 = ((Double) r10).doubleValue();     // Catch: Exception -> L11
        if (a(r11) == false) goto L13;
        Object r12 = Integer.valueOf(((Double) r10).intValue());     // Catch: Exception -> L11
    L14:
        if (r3 == null) goto L16;
        r3.a(r4, r12);     // Catch: Exception -> L11
    L16:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r12);
    L13:
        r12 = Double.valueOf(b(r11));     // Catch: Exception -> L11
    L20:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L11:
        e = move-exception;
        q0.b("CompoundAssignOp", e.getMessage(), e);
    L22:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(Map r3, String r4, String r5, Object r6, Object r7) {
        Double r8 = a(r6);
        Double r9 = a(r7);
        if (r8 == null) goto L22;
        if (r9 == null) goto L22;
        Object r10 = a(r8, r9, r5);     // Catch: Exception -> L11
        if ((r10 instanceof Double) == false) goto L20;
        double r11 = ((Double) r10).doubleValue();     // Catch: Exception -> L11
        if (a(r11) == false) goto L13;
        Object r12 = Integer.valueOf(((Double) r10).intValue());     // Catch: Exception -> L11
    L14:
        if (r3 == null) goto L16;
        r3.put(r4, r12);     // Catch: Exception -> L11
    L16:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r12);
    L13:
        r12 = Double.valueOf(b(r11));     // Catch: Exception -> L11
    L20:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L11:
        e = move-exception;
        q0.b("CompoundAssignOp", e.getMessage(), e);
    L22:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private double b(double r3) {
        return new BigDecimal(r3).setScale(2, RoundingMode.HALF_UP).doubleValue();
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(List r3, int r4, String r5, Object r6, Object r7) {
        Double r8 = a(r6);
        Double r9 = a(r7);
        if (r8 == null) goto L22;
        if (r9 == null) goto L22;
        Object r10 = a(r8, r9, r5);     // Catch: Exception -> L11
        if ((r10 instanceof Double) == false) goto L20;
        double r11 = ((Double) r10).doubleValue();     // Catch: Exception -> L11
        if (a(r11) == false) goto L13;
        Object r12 = Integer.valueOf(((Double) r10).intValue());     // Catch: Exception -> L11
    L14:
        if (r3 == null) goto L16;
        r3.set(r4, r12);     // Catch: Exception -> L11
    L16:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r12);
    L13:
        r12 = Double.valueOf(b(r11));     // Catch: Exception -> L11
    L20:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L11:
        e = move-exception;
        q0.b("CompoundAssignOp", e.getMessage(), e);
    L22:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    }

    private Double a(Object r4) {
        if (r4 != null) goto L6;
        return null;
    L6:
        if ((r4 instanceof Number) == true) goto L8;
        return Double.valueOf(Double.parseDouble(String.valueOf(r4)));
    L11:
        return null;
    L8:
        return Double.valueOf(((Number) r4).doubleValue());
    }

    private Object a(Double r5, Double r6, String r7) {
        int r3 = r7.hashCode();     // Catch: Exception -> L19
        if (r3 == 1208) goto L36;
        if (r3 == 1363) goto L32;
        if (r3 == 1394) goto L28;
        if (r3 == 1456) goto L24;
        if (r3 == 1518) goto L14;
        return null;
    L14:
        if (r7.equals("/=") == true) goto L16;
        return null;
    L16:
        if (r6.doubleValue() == 0.0d) goto L22;
        return Double.valueOf(new BigDecimal(r5.doubleValue()).divide(new BigDecimal(r6.doubleValue()), 10, RoundingMode.HALF_UP).doubleValue());
    L22:
        throw new ArithmeticException("Division by zero");     // Catch: Exception -> L19
    L24:
        if (r7.equals("-=") == true) goto L26;
        return null;
    L26:
        return Double.valueOf(r5.doubleValue() - r6.doubleValue());
    L28:
        if (r7.equals("+=") == true) goto L30;
        return null;
    L30:
        return Double.valueOf(r5.doubleValue() + r6.doubleValue());
    L32:
        if (r7.equals("*=") == true) goto L34;
        return null;
    L34:
        return Double.valueOf(r5.doubleValue() * r6.doubleValue());
    L36:
        if (r7.equals("%=") == true) goto L38;
        return null;
    L38:
        if (r6.doubleValue() == 0.0d) goto L42;
        return Double.valueOf(r5.doubleValue() % r6.doubleValue());
    L42:
        throw new ArithmeticException("Modulo by zero");     // Catch: Exception -> L19
    L19:
        e = move-exception;
        q0.b("CompoundAssignOp", e.getMessage());
        return null;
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
}
