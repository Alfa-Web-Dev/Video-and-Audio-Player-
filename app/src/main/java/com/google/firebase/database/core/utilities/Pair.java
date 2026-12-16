package com.google.firebase.database.core.utilities;

/* JADX INFO: loaded from: classes4.dex */
public final class Pair<T, U> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f43499a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f43500b;

    public Pair(Object r3, Object r4) {
        this.f43499a = r3;
        this.f43500b = r4;
    }

    public Object a() {
        return this.f43499a;
    }

    public Object b() {
        return this.f43500b;
    }

    public boolean equals(Object r5) {
        if (this != r5) goto L6;
        return true;
    L6:
        if (r5 != null) goto L8;
    L26:
        return false;
    L8:
        if (Pair.class != r5.getClass()) goto L26;
        Pair r6 = (Pair) r5;
        Object r3 = this.f43499a;
        if (r3 == null) goto L16;
        if (r3.equals(r6.f43499a) == false) goto L17;
    L18:
        Object r4 = this.f43500b;
        Object r7 = r6.f43500b;
        if (r4 != null) goto L21;
        if (r7 == null) goto L25;
    L24:
        return false;
    L25:
        return true;
    L21:
        if (r4.equals(r7) == true) goto L25;
    L17:
        return false;
    L16:
        if (r6.f43499a == null) goto L18;
        goto L17
    }

    public int hashCode() {
        Object r3 = this.f43499a;
        int r4 = 0;
        if (r3 == null) goto L5;
        int r5 = r3.hashCode();
    L6:
        int r6 = r5 * 31;
        Object r7 = this.f43500b;
        if (r7 == null) goto L10;
        r4 = r7.hashCode();
    L10:
        return r6 + r4;
    L5:
        r5 = 0;
        goto L6
    }

    public String toString() {
        return "Pair(" + this.f43499a + "," + this.f43500b + ")";
    }
}
