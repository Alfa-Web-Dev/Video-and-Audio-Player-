package org.chromium.net.internal.com.google.protobuf;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes7.dex */
final class zzch implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f98465a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ zzcj f98466b;

    /* synthetic */ zzch(zzcj r3, zzcf r4) {
        this.f98466b = r3;
        this.f98465a = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzcj r3 = this.f98466b;
        zzcj.e(r3);
        if ((this.f98465a + 1) >= zzcj.a(r3)) goto L5;
        return true;
    L5:
        return false;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzcj r3 = this.f98466b;
        zzcj.e(r3);
        if (hasNext() == false) goto L7;
        Object[] r4 = zzcj.g(r3);
        int r5 = this.f98465a + 1;
        this.f98465a = r5;
        return (zzcg) r4[r5];
    L7:
        throw new NoSuchElementException();
    }
}
