package com.apm.insight.runtime;

import android.content.Context;
import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24289a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f24290b;

    public g() {
        this.f24289a = null;
        this.f24290b = -1;
    }

    public static com.apm.insight.nativecrash.b a(Context r3) {
        return new com.apm.insight.nativecrash.b(r3, new AnonymousClass1());
    }

    public final boolean b() {
        if (this.f24289a == null) goto L6;
        return true;
    L6:
        return false;
    }

    public final void a(String r3) {
        this.f24289a = r3;
        o.a().a(r3);
    }

    public final String a() {
        if (TextUtils.isEmpty(this.f24289a) == false) goto L5;
    L8:
        String r3 = com.apm.insight.e.a().d();
        this.f24289a = r3;
        if (TextUtils.isEmpty(r3) == false) goto L11;
    L15:
        String r4 = o.a().b();
        this.f24289a = r4;
        return r4;
    L11:
        if ("0".equals(this.f24289a) == true) goto L15;
        return this.f24289a;
    L5:
        if ("0".equals(this.f24289a) == true) goto L8;
        return this.f24289a;
    }
}
