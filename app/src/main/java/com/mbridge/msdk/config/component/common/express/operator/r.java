package com.mbridge.msdk.config.component.common.express.operator;

import android.text.TextUtils;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.mbridge.msdk.config.component.common.express.operator.parts.c f51915a;

    public r(com.mbridge.msdk.config.component.common.express.operator.parts.c r3) {
        this.f51915a = r3;
    }

    public com.mbridge.msdk.config.component.common.express.operator.parts.a a(String r3, Object r4, List<Object> r5) {
        if (TextUtils.isEmpty(r3) == true) goto L10;
        if (r3.contains(com.mbridge.msdk.config.component.common.util.c.b("875")) == false) goto L10;
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.a(String.valueOf(System.currentTimeMillis()));
    L10:
        return com.mbridge.msdk.config.component.common.express.operator.parts.a.c();
    }
}
