package com.fasterxml.jackson.core.sym;

/* JADX INFO: loaded from: classes3.dex */
public final class NameN extends Name {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final int[] f32045c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final int f32046d;

    NameN(String r3, int r4, int[] r5, int r6) {
        super(r3, r4);
        if (r6 < 3) goto L7;
        this.f32045c = r5;
        this.f32046d = r6;
        return;
    L7:
        throw new IllegalArgumentException("Qlen must >= 3");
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
    public boolean c(int[] r5, int r6) {
        if (r6 == this.f32046d) goto L5;
        return false;
    L5:
        int r3 = 0;
    L6:
        if (r3 >= r6) goto L11;
        if (r5[r3] != this.f32045c[r3]) goto L9;
        r3 = r3 + 1;
        goto L6
    L9:
        return false;
    L11:
        return true;
    }
}
