package com.google.firebase.components;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class Component<T> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f41801a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f41802b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f41803c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f41804d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f41805e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ComponentFactory f41806f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Set f41807g;

    /* JADX INFO: renamed from: com.google.firebase.components.Component$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static class Builder<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f41808a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f41809b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f41810c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f41811d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f41812e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private ComponentFactory f41813f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final Set f41814g;

        /* synthetic */ Builder(Qualified r3, Qualified[] r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ Builder a(Builder r3) {
            return r3.g();
        }

        private Builder g() {
            this.f41812e = 1;
            return this;
        }

        private Builder i(int r3) {
            if (this.f41811d != 0) goto L5;
            boolean r4 = true;
        L6:
            Preconditions.d(r4, "Instantiation type has already been set.");
            this.f41811d = r3;
            return this;
        L5:
            r4 = false;
            goto L6
        }

        private void j(Qualified r3) {
            Preconditions.a(!this.f41809b.contains(r3), "Components are not allowed to depend on interfaces they themselves provide.");
        }

        public Builder b(Dependency r3) {
            Preconditions.c(r3, "Null dependency");
            j(r3.c());
            this.f41810c.add(r3);
            return this;
        }

        public Builder c() {
            return i(1);
        }

        public Component d() {
            if (this.f41813f == null) goto L5;
            boolean r3 = true;
        L6:
            Preconditions.d(r3, "Missing required property: factory.");
            return new Component(this.f41808a, new HashSet(this.f41809b), new HashSet(this.f41810c), this.f41811d, this.f41812e, this.f41813f, this.f41814g, null);
        L5:
            r3 = false;
            goto L6
        }

        public Builder e() {
            return i(2);
        }

        public Builder f(ComponentFactory r3) {
            this.f41813f = (ComponentFactory) Preconditions.c(r3, "Null factory");
            return this;
        }

        public Builder h(String r3) {
            this.f41808a = r3;
            return this;
        }

        /* synthetic */ Builder(Class r3, Class[] r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        private Builder(Class r5, Class... r6) {
            this.f41808a = null;
            HashSet r3 = new HashSet();
            this.f41809b = r3;
            this.f41810c = new HashSet();
            int r4 = 0;
            this.f41811d = 0;
            this.f41812e = 0;
            this.f41814g = new HashSet();
            Preconditions.c(r5, "Null interface");
            r3.add(Qualified.b(r5));
            int r7 = r6.length;
        L3:
            if (r4 >= r7) goto L5;
            Class r8 = r6[r4];
            Preconditions.c(r8, "Null interface");
            this.f41809b.add(Qualified.b(r8));
            r4 = r4 + 1;
            goto L3
        }

        private Builder(Qualified r4, Qualified... r5) {
            this.f41808a = null;
            HashSet r3 = new HashSet();
            this.f41809b = r3;
            this.f41810c = new HashSet();
            int r6 = 0;
            this.f41811d = 0;
            this.f41812e = 0;
            this.f41814g = new HashSet();
            Preconditions.c(r4, "Null interface");
            r3.add(r4);
            int r7 = r5.length;
        L3:
            if (r6 >= r7) goto L5;
            Preconditions.c(r5[r6], "Null interface");
            r6 = r6 + 1;
            goto L3
        L5:
            Collections.addAll(this.f41809b, r5);
        }
    }

    /* synthetic */ Component(String r3, Set r4, Set r5, int r6, int r7, ComponentFactory r8, Set r9, AnonymousClass1 r10) {
        this(r3, r4, r5, r6, r7, r8, r9);
    }

    public static /* synthetic */ Object a(Object r3, ComponentContainer r4) {
        return r3;
    }

    public static /* synthetic */ Object b(Object r3, ComponentContainer r4) {
        return r3;
    }

    public static Builder c(Qualified r3) {
        return new Builder(r3, new Qualified[0], null);
    }

    public static Builder d(Qualified r3, Qualified... r4) {
        return new Builder(r3, r4, null);
    }

    public static Builder e(Class r3) {
        return new Builder(r3, new Class[0], null);
    }

    public static Builder f(Class r3, Class... r4) {
        return new Builder(r3, r4, null);
    }

    public static Component l(final Object r3, Class r4) {
        return m(r4).f(new a(r3)).d();
    }

    public static Builder m(Class r3) {
        return Builder.a(e(r3));
    }

    public static Component q(final Object r3, Class r4, Class... r5) {
        return f(r4, r5).f(new b(r3)).d();
    }

    public Set g() {
        return this.f41803c;
    }

    public ComponentFactory h() {
        return this.f41806f;
    }

    public String i() {
        return this.f41801a;
    }

    public Set j() {
        return this.f41802b;
    }

    public Set k() {
        return this.f41807g;
    }

    public boolean n() {
        if (this.f41804d != 1) goto L5;
        return true;
    L5:
        return false;
    }

    public boolean o() {
        if (this.f41804d != 2) goto L6;
        return true;
    L6:
        return false;
    }

    public boolean p() {
        if (this.f41805e != 0) goto L6;
        return true;
    L6:
        return false;
    }

    public Component r(ComponentFactory r9) {
        return new Component(this.f41801a, this.f41802b, this.f41803c, this.f41804d, this.f41805e, r9, this.f41807g);
    }

    public String toString() {
        return "Component<" + Arrays.toString(this.f41802b.toArray()) + ">{" + this.f41804d + ", type=" + this.f41805e + ", deps=" + Arrays.toString(this.f41803c.toArray()) + "}";
    }

    private Component(String r3, Set r4, Set r5, int r6, int r7, ComponentFactory r8, Set r9) {
        this.f41801a = r3;
        this.f41802b = Collections.unmodifiableSet(r4);
        this.f41803c = Collections.unmodifiableSet(r5);
        this.f41804d = r6;
        this.f41805e = r7;
        this.f41806f = r8;
        this.f41807g = Collections.unmodifiableSet(r9);
    }
}
