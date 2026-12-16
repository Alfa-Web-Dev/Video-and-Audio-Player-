package com.google.api.client.util;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes4.dex */
public class FieldInfo {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final Map f35573d = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f35574a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f35575b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f35576c;

    static {
        f35573d = new WeakHashMap();
    }

    FieldInfo(Field r3, String r4) {
        this.f35575b = r3;
        if (r4 != null) goto L5;
        String r5 = null;
    L6:
        this.f35576c = r5;
        this.f35574a = Data.d(f());
        return;
    L5:
        r5 = r4.intern();
        goto L6
    }

    public static Object c(Field r3, Object r4) {
        return r3.get(r4);
    L4:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public static FieldInfo j(Enum r3) {
        FieldInfo r4 = k(r3.getClass().getField(r3.name()));     // Catch: NoSuchFieldException -> L8
        if (r4 == null) goto L5;
        boolean r5 = true;
    L6:
        Preconditions.c(r5, "enum constant missing @Value or @NullValue annotation: %s", new Object[]{r3});     // Catch: NoSuchFieldException -> L8
        return r4;
    L5:
        r5 = false;
    L8:
        e = move-exception;
        throw new RuntimeException(e);
    }

    public static FieldInfo k(Field r5) {
        String r3 = null;
        if (r5 != null) goto L5;
        return null;
    L5:
        Map r4 = f35573d;
        monitor-enter(r4);
        FieldInfo r6 = (FieldInfo) r4.get(r5);     // Catch: Throwable -> L13
        boolean r7 = r5.isEnumConstant();     // Catch: Throwable -> L13
        if (r6 != null) goto L33;
        if (r7 == false) goto L11;
    L15:
        if (r7 == false) goto L24;
        Value r8 = (Value) r5.getAnnotation(Value.class);     // Catch: Throwable -> L13
        if (r8 == null) goto L20;
        r3 = r8.value();     // Catch: Throwable -> L13
    L30:
        if ("##default".equals(r3) == false) goto L32;
        r3 = r5.getName();     // Catch: Throwable -> L13
    L32:
        r6 = new FieldInfo(r5, r3);     // Catch: Throwable -> L13
        r4.put(r5, r6);     // Catch: Throwable -> L13
        goto L33
    L20:
        if (((NullValue) r5.getAnnotation(NullValue.class)) != null) goto L30;
        monitor-exit(r4);     // Catch: Throwable -> L13
        return null;
    L24:
        Key r9 = (Key) r5.getAnnotation(Key.class);     // Catch: Throwable -> L13
        if (r9 != null) goto L28;
        monitor-exit(r4);     // Catch: Throwable -> L13
        return null;
    L28:
        r3 = r9.value();     // Catch: Throwable -> L13
        r5.setAccessible(true);     // Catch: Throwable -> L13
        goto L30
    L11:
        if (Modifier.isStatic(r5.getModifiers()) == false) goto L15;
    L33:
        monitor-exit(r4);     // Catch: Throwable -> L13
        return r6;
    L13:
        th = move-exception;
        throw th;
    }

    public static void l(Field r5, Object r6, Object r7) {
        if (Modifier.isFinal(r5.getModifiers()) == false) goto L21;
        Object r3 = c(r5, r6);
        if (r7 != null) goto L9;
        if (r3 == null) goto L23;
    L11:
        String r4 = String.valueOf(r3);
        String r8 = String.valueOf(r7);
        String r9 = String.valueOf(r5.getName());
        String r10 = r6.getClass().getName();
        StringBuilder r11 = new StringBuilder((((r4.length() + 48) + r8.length()) + r9.length()) + r10.length());
        r11.append("expected final value <");
        r11.append(r4);
        r11.append("> but was <");
        r11.append(r8);
        r11.append("> on ");
        r11.append(r9);
        r11.append(" field in ");
        r11.append(r10);
        throw new IllegalArgumentException(r11.toString());
    L23:
        return;
    L9:
        if (r7.equals(r3) == false) goto L11;
        return;
    L21:
        r5.set(r6, r7);     // Catch: IllegalAccessException -> L15 SecurityException -> L18
        return;
    L15:
        e = move-exception;
        throw new IllegalArgumentException(e);
    L18:
        e = move-exception;
        throw new IllegalArgumentException(e);
    }

    public Enum a() {
        return Enum.valueOf(this.f35575b.getDeclaringClass(), this.f35575b.getName());
    }

    public Field b() {
        return this.f35575b;
    }

    public Type d() {
        return this.f35575b.getGenericType();
    }

    public String e() {
        return this.f35576c;
    }

    public Class f() {
        return this.f35575b.getType();
    }

    public Object g(Object r3) {
        return c(this.f35575b, r3);
    }

    public boolean h() {
        return Modifier.isFinal(this.f35575b.getModifiers());
    }

    public boolean i() {
        return this.f35574a;
    }

    public void m(Object r3, Object r4) {
        l(this.f35575b, r3, r4);
    }
}
