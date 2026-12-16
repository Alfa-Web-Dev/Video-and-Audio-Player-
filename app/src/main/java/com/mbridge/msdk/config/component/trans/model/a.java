package com.mbridge.msdk.config.component.trans.model;

import com.mbridge.msdk.config.component.common.util.c;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f52453a;

    public a(Map<String, Object> r3) {
        a(r3);
    }

    public void a(Map<String, Object> r3) {
        if (r3 == null) goto L7;
        Object r4 = r3.get(c.b("118"));
        if (r4 == null) goto L8;
        a(String.valueOf(r4).replace("'", ""));
        return;
    L8:
        return;
    }

    public String a() {
        return this.f52453a;
    }

    public void a(String r3) {
        this.f52453a = r3;
    }
}
