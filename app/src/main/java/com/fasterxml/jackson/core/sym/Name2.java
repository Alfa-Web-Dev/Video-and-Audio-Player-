package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes3.dex */
public final class Name2 extends Name {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f32040c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f32041d;

    Name2(String r3, int r4, int r5, int r6) {
        super(r3, r4);
        this.f32040c = r5;
        this.f32041d = r6;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean a(int r3) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean b(int r3, int r4) {
        if (r3 == this.f32040c) goto L5;
        return false;
    L5:
        if (r4 != this.f32041d) goto L10;
        return true;
    L10:
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean c(int[] r3, int r4) {
        if (r4 == 2) goto L5;
    L9:
        return false;
    L5:
        if (r3[0] != this.f32040c) goto L9;
        if (r3[1] != this.f32041d) goto L9;
        return true;
    }
}
