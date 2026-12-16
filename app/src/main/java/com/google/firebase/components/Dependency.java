package com.google.firebase.components;

import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;

/* JADX INFO: loaded from: classes4.dex */
public final class Dependency {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Qualified f41837a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f41838b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f41839c;

    private Dependency(Class r3, int r4, int r5) {
        this(Qualified.b(r3), r4, r5);
    }

    public static Dependency a(Class r3) {
        return new Dependency(r3, 0, 2);
    }

    private static String b(int r3) {
        if (r3 != 0) goto L4;
        return DevicePublicKeyStringDef.DIRECT;
    L4:
        if (r3 != 1) goto L6;
        return "provider";
    L6:
        if (r3 != 2) goto L10;
        return "deferred";
    L10:
        throw new AssertionError("Unsupported injection: " + r3);
    }

    public static Dependency h(Class r3) {
        return new Dependency(r3, 0, 0);
    }

    public static Dependency i(Qualified r3) {
        return new Dependency(r3, 0, 1);
    }

    public static Dependency j(Class r3) {
        return new Dependency(r3, 0, 1);
    }

    public static Dependency k(Qualified r3) {
        return new Dependency(r3, 1, 0);
    }

    public static Dependency l(Class r3) {
        return new Dependency(r3, 1, 0);
    }

    public static Dependency m(Qualified r3) {
        return new Dependency(r3, 1, 1);
    }

    public static Dependency n(Class r3) {
        return new Dependency(r3, 1, 1);
    }

    public static Dependency o(Class r3) {
        return new Dependency(r3, 2, 0);
    }

    public Qualified c() {
        return this.f41837a;
    }

    public boolean d() {
        if (this.f41839c != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean e() {
        if (this.f41839c != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean equals(Object r4) {
        if ((r4 instanceof Dependency) == false) goto L12;
        Dependency r5 = (Dependency) r4;
        if (this.f41837a.equals(r5.f41837a) == false) goto L12;
        if (this.f41838b != r5.f41838b) goto L12;
        if (this.f41839c != r5.f41839c) goto L12;
        return true;
    L12:
        return false;
    }

    public boolean f() {
        if (this.f41838b != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean g() {
        if (this.f41838b != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public int hashCode() {
        return ((((this.f41837a.hashCode() ^ 1000003) * 1000003) ^ this.f41838b) * 1000003) ^ this.f41839c;
    }

    public String toString() {
        StringBuilder r3 = new StringBuilder("Dependency{anInterface=");
        r3.append(this.f41837a);
        r3.append(", type=");
        int r4 = this.f41838b;
        if (r4 != 1) goto L5;
        String r5 = "required";
    L8:
        r3.append(r5);
        r3.append(", injection=");
        r3.append(b(this.f41839c));
        r3.append("}");
        return r3.toString();
    L5:
        if (r4 != 0) goto L7;
        r5 = "optional";
        goto L8
    L7:
        r5 = "set";
        goto L8
    }

    private Dependency(Qualified r3, int r4, int r5) {
        this.f41837a = (Qualified) Preconditions.c(r3, "Null dependency anInterface.");
        this.f41838b = r4;
        this.f41839c = r5;
    }
}
