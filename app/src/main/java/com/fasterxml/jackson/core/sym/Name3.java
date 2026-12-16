package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes3.dex */
public final class Name3 extends Name {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int f32042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f32043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f32044e;

    Name3(String r3, int r4, int r5, int r6, int r7) {
        super(r3, r4);
        this.f32042c = r5;
        this.f32043d = r6;
        this.f32044e = r7;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean a(int r3) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean b(int r3, int r4) {
        return false;
    }

    @Override // com.fasterxml.jackson.core.sym.Name
    public boolean c(int[] r4, int r5) {
        if (r5 == 3) goto L5;
    L11:
        return false;
    L5:
        if (r4[0] != this.f32042c) goto L11;
        if (r4[1] != this.f32043d) goto L11;
        if (r4[2] != this.f32044e) goto L11;
        return true;
    }
}
