package com.google.firebase.components;

/* JADX INFO: loaded from: classes4.dex */
public final class Qualified<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f41853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Class f41854b;

    private @interface Unqualified {
    }

    public Qualified(Class r3, Class r4) {
        this.f41853a = r3;
        this.f41854b = r4;
    }

    public static Qualified a(Class r3, Class r4) {
        return new Qualified(r3, r4);
    }

    public static Qualified b(Class r3) {
        return new Qualified(Unqualified.class, r3);
    }

    public boolean equals(Object r4) {
        if (this != r4) goto L6;
        return true;
    L6:
        if (r4 != null) goto L8;
    L15:
        return false;
    L8:
        if (Qualified.class != r4.getClass()) goto L15;
        Qualified r5 = (Qualified) r4;
        if (this.f41854b.equals(r5.f41854b) == true) goto L14;
        return false;
    L14:
        return this.f41853a.equals(r5.f41853a);
    }

    public int hashCode() {
        return (this.f41854b.hashCode() * 31) + this.f41853a.hashCode();
    }

    public String toString() {
        if (this.f41853a != Unqualified.class) goto L7;
        return this.f41854b.getName();
    L7:
        return "@" + this.f41853a.getName() + " " + this.f41854b.getName();
    }
}
