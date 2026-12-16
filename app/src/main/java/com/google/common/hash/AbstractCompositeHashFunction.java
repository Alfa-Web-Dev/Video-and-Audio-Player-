package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;

/* JADX INFO: loaded from: classes4.dex */
@Immutable
@ElementTypesAreNonnullByDefault
abstract class AbstractCompositeHashFunction extends AbstractHashFunction {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final HashFunction[] f37408a;

    private Hasher b(final Hasher[] r3) {
        return new AnonymousClass1(this, r3);
    }

    abstract HashCode c(Hasher[] r3);

    @Override // com.google.common.hash.HashFunction
    public Hasher g() {
        int r3 = this.f37408a.length;
        Hasher[] r4 = new Hasher[r3];
        int r5 = 0;
    L3:
        if (r5 >= r3) goto L6;
        r4[r5] = this.f37408a[r5].g();
        r5 = r5 + 1;
        goto L3
    L6:
        return b(r4);
    }
}
