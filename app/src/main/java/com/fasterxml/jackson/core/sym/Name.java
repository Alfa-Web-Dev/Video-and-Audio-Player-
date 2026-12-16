package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes3.dex */
public abstract class Name {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final String f32036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final int f32037b;

    protected Name(String r3, int r4) {
        this.f32036a = r3;
        this.f32037b = r4;
    }

    public abstract boolean a(int r3);

    public abstract boolean b(int r3, int r4);

    public abstract boolean c(int[] r3, int r4);

    public String d() {
        return this.f32036a;
    }

    public boolean equals(Object r3) {
        if (r3 != this) goto L5;
        return true;
    L5:
        return false;
    }

    public final int hashCode() {
        return this.f32037b;
    }

    public String toString() {
        return this.f32036a;
    }
}
