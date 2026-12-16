package com.facebook.ads.redexgen.X;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.h1, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public final class C1847h1<T> implements Iterator<T> {
    public int A00;
    public int A01;
    public boolean A02;
    public final int A03;
    public final /* synthetic */ AbstractC1852h6 A04;

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h1 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$ArrayIterator<T> */
    public C1847h1(AbstractC1852h6 r3, int r4) {
        this.A04 = r3;
        this.A02 = false;
        this.A03 = r4;
        this.A01 = r3.A04();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h1 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$ArrayIterator<T> */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.A00 >= this.A01) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h1 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$ArrayIterator<T> */
    @Override // java.util.Iterator
    public final T next() {
        if (hasNext() == false) goto L7;
        T r3 = (T) this.A04.A0B(this.A00, this.A03);
        this.A00++;
        this.A02 = true;
        return r3;
    L7:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.h1 != com.facebook.ads.internal.androidx.support.v4.util.MapCollections<K, V>$ArrayIterator<T> */
    @Override // java.util.Iterator
    public final void remove() {
        if (this.A02 == false) goto L7;
        this.A00--;
        this.A01--;
        this.A02 = false;
        this.A04.A0E(this.A00);
        return;
    L7:
        throw new IllegalStateException();
    }
}
