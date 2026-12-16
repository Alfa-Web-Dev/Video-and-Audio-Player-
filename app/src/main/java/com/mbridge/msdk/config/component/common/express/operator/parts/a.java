package com.mbridge.msdk.config.component.common.express.operator.parts;

/* JADX INFO: loaded from: classes5.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f51907a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f51908b;

    private a(boolean r3, Object r4) {
        this.f51907a = r3;
        this.f51908b = r4;
    }

    public static a a(Object r3) {
        return new a(true, r3);
    }

    public static a c() {
        return new a(false, null);
    }

    public boolean b() {
        return this.f51907a;
    }

    public Object a() {
        Object r3 = this.f51908b;
        if ((r3 instanceof Boolean) == false) goto L7;
        return Integer.valueOf(((Boolean) r3).booleanValue() ? 1 : 0);
    L7:
        if ((r3 instanceof Integer) == true) goto L9;
        return r3;
    L9:
        return String.valueOf(r3);
    }
}
