package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes3.dex */
public final class Name1 extends Name {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    static final Name1 f32038d = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f32039c;

    static {
        f32038d = new Name1("", 0, 0);
    }

    Name1(String r3, int r4, int r5) {
        super(r3, r4);
        this.f32039c = r5;
    }

    static Name1 e() {
        return f32038d;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean a(int r3) {
        if (r3 != this.f32039c) goto L6;
        return true;
    L6:
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean b(int r3, int r4) {
        if (r3 != this.f32039c) goto L7;
        if (r4 != 0) goto L9;
        return true;
    L9:
        return false;
    L7:
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean c(int[] r3, int r4) {
        if (r4 == 1) goto L5;
    L7:
        return false;
    L5:
        if (r3[0] != this.f32039c) goto L7;
        return true;
    }
}
