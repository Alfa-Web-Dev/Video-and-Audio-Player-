package com.google.firebase.components;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
class CycleDetector {

    /* JADX INFO: renamed from: com.google.firebase.components.CycleDetector$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    private static class ComponentNode {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Component f41832a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Set f41833b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Set f41834c;

        ComponentNode(Component r3) {
            this.f41833b = new HashSet();
            this.f41834c = new HashSet();
            this.f41832a = r3;
        }

        void a(ComponentNode r3) {
            this.f41833b.add(r3);
        }

        void b(ComponentNode r3) {
            this.f41834c.add(r3);
        }

        Component c() {
            return this.f41832a;
        }

        Set d() {
            return this.f41833b;
        }

        boolean e() {
            return this.f41833b.isEmpty();
        }

        boolean f() {
            return this.f41834c.isEmpty();
        }

        void g(ComponentNode r3) {
            this.f41834c.remove(r3);
        }
    }

    private static class Dep {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Qualified f41835a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f41836b;

        /* synthetic */ Dep(Qualified r3, boolean r4, AnonymousClass1 r5) {
            this(r3, r4);
        }

        static /* synthetic */ boolean a(Dep r3) {
            return r3.f41836b;
        }

        public boolean equals(Object r4) {
            if ((r4 instanceof Dep) == false) goto L10;
            Dep r5 = (Dep) r4;
            if (r5.f41835a.equals(this.f41835a) == false) goto L10;
            if (r5.f41836b != this.f41836b) goto L10;
            return true;
        L10:
            return false;
        }

        public int hashCode() {
            return ((this.f41835a.hashCode() ^ 1000003) * 1000003) ^ Boolean.valueOf(this.f41836b).hashCode();
        }

        private Dep(Qualified r3, boolean r4) {
            this.f41835a = r3;
            this.f41836b = r4;
        }
    }

    static void a(List r7) {
        Set r3 = c(r7);
        Set r4 = b(r3);
        int r5 = 0;
    L4:
        if (r4.isEmpty() == true) goto L12;
        ComponentNode r6 = (ComponentNode) r4.iterator().next();
        r4.remove(r6);
        r5 = r5 + 1;
        Iterator r8 = r6.d().iterator();
    L7:
        if (r8.hasNext() == false) goto L4;
        ComponentNode r9 = (ComponentNode) r8.next();
        r9.g(r6);
        if (r9.f() == false) goto L7;
        r4.add(r9);
        goto L7
    L12:
        if (r5 != r7.size()) goto L14;
        return;
    L14:
        ArrayList r10 = new ArrayList();
        Iterator r11 = r3.iterator();
    L16:
        if (r11.hasNext() == false) goto L23;
        ComponentNode r12 = (ComponentNode) r11.next();
        if (r12.f() == true) goto L16;
        if (r12.e() == true) goto L16;
        r10.add(r12.c());
        goto L16
    L23:
        throw new DependencyCycleException(r10);
    }

    private static Set b(Set r3) {
        HashSet r4 = new HashSet();
        Iterator r5 = r3.iterator();
    L4:
        if (r5.hasNext() == false) goto L8;
        ComponentNode r6 = (ComponentNode) r5.next();
        if (r6.f() == false) goto L4;
        r4.add(r6);
        goto L4
    L8:
        return r4;
    }

    private static Set c(List r9) {
        HashMap r3 = new HashMap(r9.size());
        Iterator r10 = r9.iterator();
    L3:
        AnonymousClass1 r4 = null;
        if (r10.hasNext() == false) goto L19;
        Component r5 = (Component) r10.next();
        ComponentNode r6 = new ComponentNode(r5);
        Iterator r7 = r5.j().iterator();
    L7:
        if (r7.hasNext() == false) goto L3;
        Qualified r8 = (Qualified) r7.next();
        Dep r11 = new Dep(r8, !r5.p(), r4);
        if (r3.containsKey(r11) == true) goto L11;
        r3.put(r11, new HashSet());
    L11:
        Set r12 = (Set) r3.get(r11);
        if (r12.isEmpty() == true) goto L18;
        if (Dep.a(r11) == true) goto L18;
        throw new IllegalArgumentException(String.format("Multiple components provide %s.", new Object[]{r8}));
    L18:
        r12.add(r6);
        goto L7
    L19:
        Iterator r13 = r3.values().iterator();
    L21:
        if (r13.hasNext() == false) goto L38;
        Iterator r14 = ((Set) r13.next()).iterator();
    L24:
        if (r14.hasNext() == false) goto L21;
        ComponentNode r15 = (ComponentNode) r14.next();
        Iterator r16 = r15.c().g().iterator();
    L27:
        if (r16.hasNext() == false) goto L24;
        Dependency r17 = (Dependency) r16.next();
        if (r17.e() == false) goto L27;
        Set r18 = (Set) r3.get(new Dep(r17.c(), r17.g(), r4));
        if (r18 == null) goto L27;
        Iterator r19 = r18.iterator();
    L36:
        if (r19.hasNext() == false) goto L27;
        ComponentNode r20 = (ComponentNode) r19.next();
        r15.a(r20);
        r20.b(r15);
        goto L36
    L38:
        HashSet r21 = new HashSet();
        Iterator r22 = r3.values().iterator();
    L40:
        if (r22.hasNext() == false) goto L42;
        r21.addAll((Set) r22.next());
        goto L40
    L42:
        return r21;
    }
}
