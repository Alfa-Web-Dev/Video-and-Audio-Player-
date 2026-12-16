package com.google.android.play.core.splitinstall.internal;

import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes4.dex */
public class zzbj {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f34721a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Field f34722b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Class f34723c;

    zzbj(Object r3, Field r4, Class r5) {
        this.f34721a = r3;
        this.f34722b = r4;
        this.f34723c = r5;
    }

    public final Object a() {
        return this.f34723c.cast(this.f34722b.get(this.f34721a));
    L4:
        e = move-exception;
        throw new zzbl(String.format("Failed to get value of field %s of type %s on object of type %s", new Object[]{this.f34722b.getName(), this.f34721a.getClass().getName(), this.f34723c.getName()}), e);
    }

    protected final Field b() {
        return this.f34722b;
    }

    public final void c(Object r5) {
        this.f34722b.set(this.f34721a, r5);     // Catch: Exception -> L4
        return;
    L4:
        e = move-exception;
        throw new zzbl(String.format("Failed to set value of field %s of type %s on object of type %s", new Object[]{this.f34722b.getName(), this.f34721a.getClass().getName(), this.f34723c.getName()}), e);
    }
}
