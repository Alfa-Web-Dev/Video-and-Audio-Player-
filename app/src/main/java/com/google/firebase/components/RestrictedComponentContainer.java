package com.google.firebase.components;

import com.google.firebase.events.Publisher;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
final class RestrictedComponentContainer implements ComponentContainer {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Set f41855a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set f41856b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Set f41857c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Set f41858d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set f41859e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Set f41860f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final ComponentContainer f41861g;

    private static class RestrictedPublisher implements Publisher {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Set f41862a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Publisher f41863b;

        public RestrictedPublisher(Set r3, Publisher r4) {
            this.f41862a = r3;
            this.f41863b = r4;
        }
    }

    RestrictedComponentContainer(Component r9, ComponentContainer r10) {
        HashSet r3 = new HashSet();
        HashSet r4 = new HashSet();
        HashSet r5 = new HashSet();
        HashSet r6 = new HashSet();
        HashSet r7 = new HashSet();
        Iterator r8 = r9.g().iterator();
    L4:
        if (r8.hasNext() == false) goto L19;
        Dependency r11 = (Dependency) r8.next();
        if (r11.e() == true) goto L8;
        if (r11.d() == true) goto L13;
        if (r11.g() == true) goto L16;
        r4.add(r11.c());
        goto L4
    L16:
        r7.add(r11.c());
        goto L4
    L13:
        r5.add(r11.c());
        goto L4
    L8:
        if (r11.g() == true) goto L9;
        r3.add(r11.c());
        goto L4
    L9:
        r6.add(r11.c());
        goto L4
    L19:
        if (r9.k().isEmpty() == true) goto L21;
        r3.add(Qualified.b(Publisher.class));
    L21:
        this.f41855a = Collections.unmodifiableSet(r3);
        this.f41856b = Collections.unmodifiableSet(r4);
        this.f41857c = Collections.unmodifiableSet(r5);
        this.f41858d = Collections.unmodifiableSet(r6);
        this.f41859e = Collections.unmodifiableSet(r7);
        this.f41860f = r9.k();
        this.f41861g = r10;
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Object a(Class r3) {
        if (this.f41855a.contains(Qualified.b(r3)) == false) goto L10;
        Object r4 = this.f41861g.a(r3);
        if (r3.equals(Publisher.class) == true) goto L8;
        return r4;
    L8:
        return new RestrictedPublisher(this.f41860f, (Publisher) r4);
    L10:
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", new Object[]{r3}));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Provider c(Class r3) {
        return e(Qualified.b(r3));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Deferred d(Qualified r3) {
        if (this.f41857c.contains(r3) == false) goto L7;
        return this.f41861g.d(r3);
    L7:
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Deferred<%s>.", new Object[]{r3}));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Provider e(Qualified r3) {
        if (this.f41856b.contains(r3) == false) goto L7;
        return this.f41861g.e(r3);
    L7:
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<%s>.", new Object[]{r3}));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Set f(Qualified r3) {
        if (this.f41858d.contains(r3) == false) goto L7;
        return this.f41861g.f(r3);
    L7:
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Set<%s>.", new Object[]{r3}));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Provider g(Qualified r3) {
        if (this.f41859e.contains(r3) == false) goto L7;
        return this.f41861g.g(r3);
    L7:
        throw new DependencyException(String.format("Attempting to request an undeclared dependency Provider<Set<%s>>.", new Object[]{r3}));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Object h(Qualified r3) {
        if (this.f41855a.contains(r3) == false) goto L7;
        return this.f41861g.h(r3);
    L7:
        throw new DependencyException(String.format("Attempting to request an undeclared dependency %s.", new Object[]{r3}));
    }

    @Override // com.google.firebase.components.ComponentContainer
    public Deferred i(Class r3) {
        return d(Qualified.b(r3));
    }
}
