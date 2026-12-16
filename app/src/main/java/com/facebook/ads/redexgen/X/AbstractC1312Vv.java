package com.facebook.ads.redexgen.X;

import com.google.common.collect.ParametricNullness;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Vv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public abstract class AbstractC1312Vv<T> implements Iterator<T> {
    public int A00;
    public int A01;
    public int A02;
    public final /* synthetic */ C1310Vs A03;

    @ParametricNullness
    public abstract T A03(int entry);

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vv != com.google.common.collect.CompactHashMap<K, V>$Itr<T> */
    public AbstractC1312Vv(final C1310Vs this$0) {
        this.A03 = this$0;
        this.A01 = C1310Vs.A03(this.A03);
        this.A00 = this.A03.A0a();
        this.A02 = -1;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vv != com.google.common.collect.CompactHashMap<K, V>$Itr<T> */
    public /* synthetic */ AbstractC1312Vv(C1310Vs r3, C07639u r4) {
        this(r3);
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vv != com.google.common.collect.CompactHashMap<K, V>$Itr<T> */
    private void A01() {
        if (C1310Vs.A03(this.A03) != this.A01) goto L6;
        return;
    L6:
        throw new ConcurrentModificationException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vv != com.google.common.collect.CompactHashMap<K, V>$Itr<T> */
    private final void A02() {
        this.A01 += 32;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vv != com.google.common.collect.CompactHashMap<K, V>$Itr<T> */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.A00 < 0) goto L6;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vv != com.google.common.collect.CompactHashMap<K, V>$Itr<T> */
    @Override // java.util.Iterator
    @ParametricNullness
    public final T next() {
        A01();
        if (hasNext() == false) goto L7;
        this.A02 = this.A00;
        T r3 = A03(this.A00);
        this.A00 = this.A03.A0b(this.A00);
        return r3;
    L7:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Vv != com.google.common.collect.CompactHashMap<K, V>$Itr<T> */
    @Override // java.util.Iterator
    public final void remove() {
        A01();
        if (this.A02 < 0) goto L7;
        boolean r3 = true;
    L5:
        AbstractC1316Vz.A04(r3);
        A02();
        this.A03.remove(C1310Vs.A0H(this.A03, this.A02));
        this.A00 = this.A03.A0c(this.A00, this.A02);
        this.A02 = -1;
        return;
    L7:
        r3 = false;
        goto L5
    }
}
