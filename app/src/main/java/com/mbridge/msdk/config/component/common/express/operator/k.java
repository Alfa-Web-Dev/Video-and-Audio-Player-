package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51900a;

    public k(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51900a = r3;
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r5, Object r6, List<Object> r7) {
        if (TextUtils.isEmpty(r5) == true) goto L32;
        if (r5.contains(com.mbridge.msdk.config.component.common.util.c.b("882")) == false) goto L7;
    L9:
        boolean r3 = false;
        if (r7 != null) goto L12;
    L14:
        boolean r8 = false;
    L15:
        boolean r9 = a(r6);
        if (r5.equals(com.mbridge.msdk.config.component.common.util.c.b("882")) == false) goto L23;
        if (r9 == false) goto L21;
        if (r8 == false) goto L21;
        r3 = true;
    L21:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.valueOf(r3));
    L23:
        if (r5.equals(com.mbridge.msdk.config.component.common.util.c.b("883")) == false) goto L30;
        if (r9 == true) goto L26;
        if (r8 == true) goto L26;
    L28:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(Boolean.valueOf(r3));
    L26:
        r3 = true;
        goto L28
    L30:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    L12:
        if (r7.isEmpty() == true) goto L14;
        r8 = a(r7.get(0));
        goto L15
    L7:
        if (r5.contains(com.mbridge.msdk.config.component.common.util.c.b("883")) == true) goto L9;
    L32:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }

    private boolean a(Object r4) {
        if (r4 != null) goto L6;
        return false;
    L6:
        if ((r4 instanceof Boolean) == false) goto L10;
        return ((Boolean) r4).booleanValue();
    L10:
        if ((r4 instanceof String) == false) goto L19;
        String r5 = (String) r4;
        if ("1".equals(r5) == false) goto L14;
    L17:
        return true;
    L14:
        if ("true".equalsIgnoreCase(r5) == true) goto L17;
        return false;
    L19:
        if ((r4 instanceof Number) == true) goto L21;
    L23:
        return false;
    L21:
        if (((Number) r4).intValue() != 1) goto L23;
        return true;
    }
}
