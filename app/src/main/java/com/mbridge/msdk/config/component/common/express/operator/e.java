package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.tools.q0;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.function.BiFunction;

/* JADX INFO: loaded from: classes5.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<String> f51887b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51888a;

    static {
        f51887b = Arrays.asList(new String[]{"==", "!=", ">=", "<=", ">", "<"});
    }

    public e(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51888a = r3;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r5, Object r6, List<Object> r7) {
        byte r3 = 0;
        BiFunction<Comparable<Object>, Comparable<Object>, Boolean> r4 = null;
        if (r7 != null) goto L5;
    L7:
        Object r8 = null;
    L8:
        r5.getClass();
        switch(r5.hashCode()) {
            case 60: goto L32;
            case 62: goto L28;
            case 1084: goto L24;
            case 1921: goto L20;
            case 1952: goto L16;
            case 1983: goto L12;
            default: goto L10;
        };
    L10:
        r3 = -1;
    L34:
        switch(r3) {
            case 0: goto L41;
            case 1: goto L40;
            case 2: goto L39;
            case 3: goto L38;
            case 4: goto L37;
            case 5: goto L36;
            default: goto L42;
        };
    L36:
        r4 = new t();
        goto L42
    L37:
        r4 = new u();
        goto L42
    L38:
        r4 = new v();
        goto L42
    L39:
        r4 = new w();
        goto L42
    L40:
        r4 = new x();
        goto L42
    L41:
        r4 = new y();
    L42:
        if (r4 != null) goto L46;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L46:
        return a(r5, r6, r8, r4);
    L12:
        if (r5.equals(">=") == false) goto L47;
        r3 = 5;
        goto L34
    L47:
        r3 = -1;
        goto L34
    L16:
        if (r5.equals("==") == false) goto L48;
        r3 = 4;
        goto L34
    L48:
        r3 = -1;
        goto L34
    L20:
        if (r5.equals("<=") == false) goto L49;
        r3 = 3;
        goto L34
    L49:
        r3 = -1;
        goto L34
    L24:
        if (r5.equals("!=") == false) goto L50;
        r3 = 2;
        goto L34
    L50:
        r3 = -1;
        goto L34
    L28:
        if (r5.equals(">") == false) goto L51;
        r3 = 1;
        goto L34
    L51:
        r3 = -1;
        goto L34
    L32:
        if (r5.equals("<") == true) goto L34;
        r3 = -1;
        goto L34
    L5:
        if (r7.isEmpty() == true) goto L7;
        r8 = r7.get(0);
        goto L8
    }

    private static /* synthetic */ Boolean c(Comparable r3, Comparable r4) {
        if (r3.compareTo(r4) < 0) goto L5;
        boolean r5 = true;
    L7:
        return Boolean.valueOf(r5);
    L5:
        r5 = false;
        goto L7
    }

    private static /* synthetic */ Boolean d(Comparable r3, Comparable r4) {
        if (r3.compareTo(r4) > 0) goto L5;
        boolean r5 = true;
    L7:
        return Boolean.valueOf(r5);
    L5:
        r5 = false;
        goto L7
    }

    private static /* synthetic */ Boolean e(Comparable r3, Comparable r4) {
        if (r3.compareTo(r4) <= 0) goto L5;
        boolean r5 = true;
    L7:
        return Boolean.valueOf(r5);
    L5:
        r5 = false;
        goto L7
    }

    private static /* synthetic */ Boolean f(Comparable r3, Comparable r4) {
        if (r3.compareTo(r4) >= 0) goto L5;
        boolean r5 = true;
    L7:
        return Boolean.valueOf(r5);
    L5:
        r5 = false;
        goto L7
    }

    public static /* synthetic */ Boolean g(Comparable r3, Comparable r4) {
        return c(r3, r4);
    }

    public static /* synthetic */ Boolean h(Comparable r3, Comparable r4) {
        return b(r3, r4);
    }

    public static /* synthetic */ Boolean i(Comparable r3, Comparable r4) {
        return e(r3, r4);
    }

    public static /* synthetic */ Boolean j(Comparable r3, Comparable r4) {
        return d(r3, r4);
    }

    public static /* synthetic */ Boolean k(Comparable r3, Comparable r4) {
        return f(r3, r4);
    }

    public static /* synthetic */ Boolean l(Comparable r3, Comparable r4) {
        return a(r3, r4);
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        Iterator<String> r6 = f51887b.iterator();
    L8:
        if (r6.hasNext() == false) goto L15;
        if (r3.contains(r6.next()) == false) goto L8;
        return b(r3, r4, r5);
    L15:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L5:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private static /* synthetic */ Boolean a(Comparable r3, Comparable r4) {
        return Boolean.valueOf(r3.equals(r4));
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r5, Object r6, Object r7, BiFunction<Comparable<Object>, Comparable<Object>, Boolean> r8) {
        if (r6 == null) goto L25;
        if (r7 == null) goto L25;
        if (r6.getClass().equals(r7.getClass()) == true) goto L12;
        Object[] r9 = a(r6, r7);
        if (r9 == null) goto L10;
        Object r3 = r9[0];
        Object r10 = r9[1];
    L14:
        if ((r3 instanceof Comparable) == false) goto L23;
        if ((r10 instanceof Comparable) == false) goto L23;
        r3 = Integer.valueOf(Integer.parseInt(String.valueOf(r6)));     // Catch: Exception -> L26
        r10 = Integer.valueOf(Integer.parseInt(String.valueOf(r7)));     // Catch: Exception -> L26
    L29:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r8.apply((Comparable) r3, (Comparable) r10));
    L20:
        e = move-exception;
        q0.b("ComparisonOperator", e.getMessage(), e);
    L23:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L10:
        q0.b("ComparisonOperator", "Type conversion failed for comparison: " + r6.getClass().getSimpleName() + " vs " + r7.getClass().getSimpleName());
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L12:
        r3 = r6;
        r10 = r7;
    L25:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(a(r6, r7, r5));
    }

    private static /* synthetic */ Boolean b(Comparable r3, Comparable r4) {
        return Boolean.valueOf(!r3.equals(r4));
    }

    private Number b(String r4) {
        if (r4 != null) goto L5;
    L13:
        return null;
    L5:
        if (r4.trim().isEmpty() == true) goto L13;
        if (r4.contains(".") == false) goto L12;
        return Double.valueOf(Double.parseDouble(r4));
    L12:
        return Long.valueOf(Long.parseLong(r4));
    }

    private Boolean a(Object r4, Object r5, String r6) {
        r6.getClass();
        boolean r3 = false;
        if (r6.equals("!=") == false) goto L5;
        if (r4 == r5) goto L15;
        r3 = true;
    L15:
        return Boolean.valueOf(r3);
    L5:
        if (r6.equals("==") == true) goto L8;
        return null;
    L8:
        if (r4 != r5) goto L11;
        r3 = true;
    L11:
        return Boolean.valueOf(r3);
    }

    private Boolean a(Comparable<Object> r5, Comparable<Object> r6, String r7) {
        r7.getClass();
        boolean r3 = false;
        byte r4 = -1;
        switch(r7.hashCode()) {
            case 60: goto L26;
            case 62: goto L22;
            case 1084: goto L18;
            case 1921: goto L14;
            case 1952: goto L10;
            case 1983: goto L6;
            default: goto L29;
        };
    L29:
        switch(r4) {
            case 0: goto L58;
            case 1: goto L53;
            case 2: goto L48;
            case 3: goto L43;
            case 4: goto L38;
            case 5: goto L33;
            default: goto L30;
        };
    L30:
        return null;
    L33:
        if (r5.compareTo(r6) < 0) goto L36;
        r3 = true;
    L36:
        return Boolean.valueOf(r3);
    L38:
        if (r5.compareTo(r6) != 0) goto L41;
        r3 = true;
    L41:
        return Boolean.valueOf(r3);
    L43:
        if (r5.compareTo(r6) > 0) goto L46;
        r3 = true;
    L46:
        return Boolean.valueOf(r3);
    L48:
        if (r5.compareTo(r6) == 0) goto L51;
        r3 = true;
    L51:
        return Boolean.valueOf(r3);
    L53:
        if (r5.compareTo(r6) <= 0) goto L56;
        r3 = true;
    L56:
        return Boolean.valueOf(r3);
    L58:
        if (r5.compareTo(r6) >= 0) goto L61;
        r3 = true;
    L61:
        return Boolean.valueOf(r3);
    L6:
        if (r7.equals(">=") == false) goto L29;
        r4 = 5;
        goto L29
    L10:
        if (r7.equals("==") == false) goto L29;
        r4 = 4;
        goto L29
    L14:
        if (r7.equals("<=") == false) goto L29;
        r4 = 3;
        goto L29
    L18:
        if (r7.equals("!=") == false) goto L29;
        r4 = 2;
        goto L29
    L22:
        if (r7.equals(">") == false) goto L29;
        r4 = 1;
        goto L29
    L26:
        if (r7.equals("<") == false) goto L29;
        r4 = 0;
        goto L29
    }

    private Object[] a(Object r3, Object r4) {
    L8:
        e = move-exception;
        q0.b("ComparisonOperator", "Type conversion error: " + e.getMessage(), e);
        return null;
    L3:
        if (a(r3) == false) goto L11;
        if (a(r4) == false) goto L11;
        return a((Number) r3, (Number) r4);
    L11:
        if (a(r3) == false) goto L19;
        if ((r4 instanceof String) == false) goto L19;
        Number r5 = (Number) r3;     // Catch: Exception -> L8
        Number r6 = b((String) r4);     // Catch: Exception -> L8
        if (r6 != null) goto L17;
        return null;
    L17:
        return a(r5, r6);
    L19:
        if ((r3 instanceof String) == false) goto L27;
        if (a(r4) == false) goto L27;
        Number r7 = b((String) r3);     // Catch: Exception -> L8
        Number r8 = (Number) r4;     // Catch: Exception -> L8
        if (r7 != null) goto L25;
        return null;
    L25:
        return a(r7, r8);
    L27:
        if ((r3 instanceof String) == false) goto L33;
        if ((r4 instanceof String) == false) goto L33;
        return new Object[]{r3, r4};
    L33:
        if ((r3 instanceof Boolean) == false) goto L39;
        if ((r4 instanceof Boolean) == false) goto L39;
        return new Object[]{r3, r4};
    L39:
        if ((r3 instanceof Boolean) == false) goto L47;
        if ((r4 instanceof String) == false) goto L47;
        Boolean r9 = (Boolean) r3;     // Catch: Exception -> L8
        Boolean r10 = a((String) r4);     // Catch: Exception -> L8
        if (r10 != null) goto L45;
        return null;
    L45:
        return new Object[]{r9, r10};
    L47:
        if ((r3 instanceof String) == true) goto L49;
        return null;
    L49:
        if ((r4 instanceof Boolean) == false) goto L62;
        Boolean r11 = a((String) r3);     // Catch: Exception -> L8
        Boolean r12 = (Boolean) r4;     // Catch: Exception -> L8
        if (r11 != null) goto L53;
        return null;
    L53:
        return new Object[]{r11, r12};
    L62:
        return null;
    }

    private boolean a(Object r3) {
        return r3 instanceof Number;
    }

    private Boolean a(String r3) {
        if (r3 != null) goto L5;
        return null;
    L5:
        String r4 = r3.toLowerCase().trim();
        if ("true".equals(r4) == true) goto L23;
        if ("1".equals(r4) == true) goto L23;
        if ("yes".equals(r4) == true) goto L23;
        if ("false".equals(r4) == true) goto L21;
        if ("0".equals(r4) == true) goto L21;
        if ("no".equals(r4) == true) goto L21;
        return null;
    L21:
        return Boolean.FALSE;
    L23:
        return Boolean.TRUE;
    }

    private Object[] a(Number r3, Number r4) {
        if (a(r3) == false) goto L9;
        if (a(r4) == false) goto L9;
        return new Object[]{Long.valueOf(r3.longValue()), Long.valueOf(r4.longValue())};
    L9:
        return new Object[]{Double.valueOf(r3.doubleValue()), Double.valueOf(r4.doubleValue())};
    }

    private boolean a(Number r3) {
        if ((r3 instanceof Integer) == false) goto L5;
        return true;
    L5:
        if ((r3 instanceof Long) == false) goto L7;
        return true;
    L7:
        if ((r3 instanceof Short) == false) goto L9;
        return true;
    L9:
        if ((r3 instanceof Byte) == true) goto L17;
        return false;
    L17:
        return true;
    }
}
