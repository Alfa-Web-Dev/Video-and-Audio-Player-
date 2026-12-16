package com.google.api.client.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public final class ClassInfo {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map f35527e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final Map f35528f = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Class f35529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f35530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final IdentityHashMap f35531c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final List f35532d;

    static {
        f35527e = new WeakHashMap();
        f35528f = new WeakHashMap();
    }

    private ClassInfo(Class r13, boolean r14) {
        this.f35531c = new IdentityHashMap();
        this.f35529a = r13;
        this.f35530b = r14;
        if (r14 == true) goto L5;
    L8:
        boolean r3 = true;
    L9:
        String r4 = String.valueOf(r13);
        StringBuilder r5 = new StringBuilder(r4.length() + 31);
        r5.append("cannot ignore case on an enum: ");
        r5.append(r4);
        Preconditions.b(r3, r5.toString());
        TreeSet r6 = new TreeSet(new AnonymousClass1(this));
        Field[] r7 = r13.getDeclaredFields();
        int r8 = r7.length;
        int r9 = 0;
    L10:
        if (r9 >= r8) goto L29;
        Field r10 = r7[r9];
        FieldInfo r11 = FieldInfo.k(r10);
        if (r11 == null) goto L28;
        String r12 = r11.e();
        if (r14 == false) goto L17;
        r12 = r12.toLowerCase().intern();
    L17:
        FieldInfo r15 = (FieldInfo) this.f35531c.get(r12);
        if (r15 != null) goto L20;
        boolean r16 = true;
    L21:
        if (r14 == false) goto L23;
        String r17 = "case-insensitive ";
    L24:
        if (r15 != null) goto L26;
        Field r18 = null;
    L27:
        Preconditions.c(r16, "two fields have the same %sname <%s>: %s and %s", new Object[]{r17, r12, r10, r18});
        this.f35531c.put(r12, r11);
        r6.add(r12);
        goto L28
    L26:
        r18 = r15.b();
        goto L27
    L23:
        r17 = "";
        goto L24
    L20:
        r16 = false;
    L28:
        r9 = r9 + 1;
        goto L10
    L29:
        Class r19 = r13.getSuperclass();
        if (r19 == null) goto L38;
        ClassInfo r110 = g(r19, r14);
        r6.addAll(r110.f35532d);
        Iterator r111 = r110.f35531c.entrySet().iterator();
    L33:
        if (r111.hasNext() == false) goto L38;
        Map.Entry r112 = (Map.Entry) r111.next();
        String r20 = (String) r112.getKey();
        if (this.f35531c.containsKey(r20) == true) goto L33;
        this.f35531c.put(r20, r112.getValue());
    L38:
        if (r6.isEmpty() == false) goto L40;
        List r113 = Collections.EMPTY_LIST;
    L41:
        this.f35532d = r113;
        return;
    L40:
        r113 = Collections.unmodifiableList(new ArrayList(r6));
        goto L41
    L5:
        if (r13.isEnum() == false) goto L8;
        r3 = false;
        goto L9
    }

    public static ClassInfo f(Class r3) {
        return g(r3, false);
    }

    public static ClassInfo g(Class r3, boolean r4) {
        if (r3 != null) goto L5;
        return null;
    L5:
        if (r4 == false) goto L7;
        Map r5 = f35528f;
    L8:
        monitor-enter(r5);
        ClassInfo r6 = (ClassInfo) r5.get(r3);     // Catch: Throwable -> L12
        if (r6 != null) goto L14;
        r6 = new ClassInfo(r3, r4);     // Catch: Throwable -> L12
        r5.put(r3, r6);     // Catch: Throwable -> L12
    L14:
        monitor-exit(r5);     // Catch: Throwable -> L12
        return r6;
    L12:
        th = move-exception;
        throw th;
    L7:
        r5 = f35527e;
        goto L8
    }

    public Field a(String r3) {
        FieldInfo r4 = b(r3);
        if (r4 != null) goto L7;
        return null;
    L7:
        return r4.b();
    }

    public FieldInfo b(String r3) {
        if (r3 == null) goto L8;
        if (this.f35530b == false) goto L6;
        r3 = r3.toLowerCase();
    L6:
        r3 = r3.intern();
    L8:
        return (FieldInfo) this.f35531c.get(r3);
    }

    public Collection c() {
        return Collections.unmodifiableCollection(this.f35531c.values());
    }

    public final boolean d() {
        return this.f35530b;
    }

    public boolean e() {
        return this.f35529a.isEnum();
    }
}
