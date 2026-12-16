package com.google.api.client.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class ArrayValueMap {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f35514a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map f35515b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f35516c;

    static class ArrayValue {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Class f35517a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final ArrayList f35518b;

        ArrayValue(Class r3) {
            this.f35518b = new ArrayList();
            this.f35517a = r3;
        }

        void a(Class r3, Object r4) {
            if (r3 != this.f35517a) goto L5;
            boolean r5 = true;
        L6:
            Preconditions.a(r5);
            this.f35518b.add(r4);
            return;
        L5:
            r5 = false;
            goto L6
        }

        Object b() {
            return Types.o(this.f35518b, this.f35517a);
        }
    }

    public ArrayValueMap(Object r3) {
        this.f35514a = ArrayMap.c();
        this.f35515b = ArrayMap.c();
        this.f35516c = r3;
    }

    public void a(Field r3, Class r4, Object r5) {
        ArrayValue r6 = (ArrayValue) this.f35515b.get(r3);
        if (r6 != null) goto L5;
        r6 = new ArrayValue(r4);
        this.f35515b.put(r3, r6);
    L5:
        r6.a(r4, r5);
    }

    public void b() {
        Iterator r3 = this.f35514a.entrySet().iterator();
    L4:
        if (r3.hasNext() == false) goto L6;
        Map.Entry r4 = (Map.Entry) r3.next();
        ((Map) this.f35516c).put(r4.getKey(), ((ArrayValue) r4.getValue()).b());
        goto L4
    L6:
        Iterator r5 = this.f35515b.entrySet().iterator();
    L8:
        if (r5.hasNext() == false) goto L10;
        Map.Entry r6 = (Map.Entry) r5.next();
        FieldInfo.l((Field) r6.getKey(), this.f35516c, ((ArrayValue) r6.getValue()).b());
        goto L8
    }
}
