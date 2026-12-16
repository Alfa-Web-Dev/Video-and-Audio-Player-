package com.mbridge.msdk.foundation.same.net.handler;

import com.mbridge.msdk.foundation.same.net.c;
import com.mbridge.msdk.foundation.same.net.e;
import com.mbridge.msdk.foundation.tools.q0;

/* JADX INFO: loaded from: classes5.dex */
public abstract class a extends c<String> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f53875a = "a";

    static {
    }

    public a() {
    }

    public abstract void a(String r3);

    public abstract void b(String r3);

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onError(com.mbridge.msdk.foundation.same.net.exception.a r4) {
        q0.b(f53875a, "errorCode = " + r4.f53857a);
        a(com.mbridge.msdk.foundation.same.net.utils.a.a(r4));
    }

    @Override // com.mbridge.msdk.foundation.same.net.c, com.mbridge.msdk.foundation.same.net.b
    public void onSuccess(e<String> r3) {
        if (r3 == null) goto L5;
        b(r3.f53856c);
        return;
    }
}
