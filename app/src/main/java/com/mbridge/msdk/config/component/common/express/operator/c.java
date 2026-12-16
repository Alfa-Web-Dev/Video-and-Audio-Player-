package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51884a;

    public c(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51884a = r3;
    }

    private com.mbridge.msdk.config.component.common.express.operator.parts.a b(String r3, Object r4, List<Object> r5) {
        Object r6 = a(r5);
        if ((r4 instanceof com.mbridge.msdk.config.component.common.express.entities.a) == false) goto L5;
        com.mbridge.msdk.config.component.common.express.entities.a r7 = (com.mbridge.msdk.config.component.common.express.entities.a) r4;
        String r8 = r7.a();
        Object r9 = r7.b();
    L7:
        if (TextUtils.isEmpty(r8) == true) goto L20;
        if ((r9 instanceof com.mbridge.msdk.config.dynamic.binddata.wrapper.a) == false) goto L20;
        Object r10 = ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r9).b(r8);
        if (r10 == null) goto L18;
        if (TextUtils.isEmpty(r8) == true) goto L18;
        ((com.mbridge.msdk.config.dynamic.binddata.wrapper.a) r10).a(r8, r6);
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(r6);
    L18:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L20:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(null);
    L5:
        r8 = "";
        r9 = null;
        goto L7
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == true) goto L5;
        String r6 = r3.trim();
        if (r6.equals("=") == false) goto L11;
        return b(r6, r4, r5);
    L11:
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
}
