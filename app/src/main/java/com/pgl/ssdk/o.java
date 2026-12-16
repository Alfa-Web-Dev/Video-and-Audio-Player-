package com.pgl.ssdk;

/* JADX INFO: loaded from: classes5.dex */
public final class o<A, B> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final A f58744a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final B f58745b;

    public o(A r3, B r4) {
        this.f58744a = r3;
        this.f58745b = r4;
    }

    public static <A, B> o<A, B> a(A r3, B r4) {
        return new o(r3, r4);
    }

    public B b() {
        return this.f58745b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L9;
        return false;
    L9:
        if (o.class == r5.getClass()) goto L11;
        return false;
    L11:
        o r6 = (o) r5;
        A r3 = this.f58744a;
        if (r3 != null) goto L17;
        if (r6.f58744a == null) goto L19;
        return false;
    L19:
        B r4 = this.f58745b;
        B r7 = r6.f58745b;
        if (r4 != null) goto L24;
        if (r7 == null) goto L26;
        return false;
    L26:
        return true;
    L24:
        if (r4.equals(r7) == true) goto L26;
        return false;
    L17:
        if (r3.equals(r6.f58744a) == true) goto L19;
        return false;
    }

    public int hashCode() {
        A r3 = this.f58744a;
        int r4 = 0;
        if (r3 != null) goto L5;
        int r5 = 0;
    L6:
        int r6 = (r5 + 31) * 31;
        B r7 = this.f58745b;
        if (r7 == null) goto L11;
        r4 = r7.hashCode();
    L11:
        return r6 + r4;
    L5:
        r5 = r3.hashCode();
        goto L6
    }

    public A a() {
        return this.f58744a;
    }
}
