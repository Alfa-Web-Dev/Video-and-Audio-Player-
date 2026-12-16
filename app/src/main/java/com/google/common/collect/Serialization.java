package com.google.common.collect;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.annotations.J2ktIncompatible;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.lang.reflect.Field;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
@J2ktIncompatible
@GwtIncompatible
@ElementTypesAreNonnullByDefault
final class Serialization {

    /* JADX INFO: renamed from: com.google.common.collect.Serialization$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    static final class FieldSetter<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Field f36999a;

        /* synthetic */ FieldSetter(Field r3, AnonymousClass1 r4) {
            this(r3);
        }

        void a(Object r3, int r4) {
            this.f36999a.set(r3, Integer.valueOf(r4));     // Catch: IllegalAccessException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        void b(Object r3, Object r4) {
            this.f36999a.set(r3, r4);     // Catch: IllegalAccessException -> L4
            return;
        L4:
            e = move-exception;
            throw new AssertionError(e);
        }

        private FieldSetter(Field r3) {
            this.f36999a = r3;
            r3.setAccessible(true);
        }
    }

    static FieldSetter a(Class r3, String r4) {
        return new FieldSetter(r3.getDeclaredField(r4), null);
    L4:
        e = move-exception;
        throw new AssertionError(e);
    }

    static void b(Map r3, ObjectInputStream r4) {
        c(r3, r4, r4.readInt());
    }

    static void c(Map r3, ObjectInputStream r4, int r5) {
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.put(r4.readObject(), r4.readObject());
        r6 = r6 + 1;
        goto L3
    }

    static void d(Multimap r3, ObjectInputStream r4) {
        e(r3, r4, r4.readInt());
    }

    static void e(Multimap r6, ObjectInputStream r7, int r8) {
        int r3 = 0;
    L3:
        if (r3 >= r8) goto L8;
        Collection r4 = r6.get(r7.readObject());
        int r5 = r7.readInt();
        int r9 = 0;
    L5:
        if (r9 >= r5) goto L7;
        r4.add(r7.readObject());
        r9 = r9 + 1;
        goto L5
    L7:
        r3 = r3 + 1;
        goto L3
    }

    static void f(Multiset r3, ObjectInputStream r4) {
        g(r3, r4, r4.readInt());
    }

    static void g(Multiset r3, ObjectInputStream r4, int r5) {
        int r6 = 0;
    L3:
        if (r6 >= r5) goto L5;
        r3.t(r4.readObject(), r4.readInt());
        r6 = r6 + 1;
        goto L3
    }

    static int h(ObjectInputStream r3) {
        return r3.readInt();
    }

    static void i(Map r3, ObjectOutputStream r4) {
        r4.writeInt(r3.size());
        Iterator r5 = r3.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Map.Entry r6 = (Map.Entry) r5.next();
        r4.writeObject(r6.getKey());
        r4.writeObject(r6.getValue());
        goto L4
    }

    static void j(Multimap r3, ObjectOutputStream r4) {
        r4.writeInt(r3.P0().size());
        Iterator r5 = r3.P0().entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L9;
        Map.Entry r6 = (Map.Entry) r5.next();
        r4.writeObject(r6.getKey());
        r4.writeInt(((Collection) r6.getValue()).size());
        Iterator r7 = ((Collection) r6.getValue()).iterator();
    L7:
        if (r7.hasNext() == false) goto L4;
        r4.writeObject(r7.next());
        goto L7
    }

    static void k(Multiset r3, ObjectOutputStream r4) {
        r4.writeInt(r3.entrySet().size());
        Iterator r5 = r3.entrySet().iterator();
    L4:
        if (r5.hasNext() == false) goto L6;
        Multiset.Entry r6 = (Multiset.Entry) r5.next();
        r4.writeObject(r6.i());
        r4.writeInt(r6.getCount());
        goto L4
    }
}
