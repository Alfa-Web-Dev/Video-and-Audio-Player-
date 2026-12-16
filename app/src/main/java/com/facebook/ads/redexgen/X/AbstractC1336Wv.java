package com.facebook.ads.redexgen.X;

import com.google.common.base.ElementTypesAreNonnullByDefault;
import com.google.common.base.ParametricNullness;
import java.util.Iterator;
import java.util.NoSuchElementException;
import javax.annotation.CheckForNull;

/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.Wv, reason: case insensitive filesystem */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
@ElementTypesAreNonnullByDefault
public abstract class AbstractC1336Wv<T> implements Iterator<T> {
    public EnumC1337Ww A00;

    @CheckForNull
    public T A01;

    @CheckForNull
    public abstract T A03();

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wv != com.google.common.base.AbstractIterator<T> */
    public AbstractC1336Wv() {
        this.A00 = EnumC1337Ww.A05;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wv != com.google.common.base.AbstractIterator<T> */
    private boolean A01() {
        this.A00 = EnumC1337Ww.A04;
        this.A01 = A03();
        if (this.A00 == EnumC1337Ww.A03) goto L6;
        this.A00 = EnumC1337Ww.A06;
        return true;
    L6:
        return false;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wv != com.google.common.base.AbstractIterator<T> */
    @CheckForNull
    public final T A02() {
        this.A00 = EnumC1337Ww.A03;
        return null;
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wv != com.google.common.base.AbstractIterator<T> */
    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.A00 == EnumC1337Ww.A04) goto L9;
        boolean r3 = true;
    L5:
        WZ.A0D(r3);
        switch(this.A00.ordinal()) {
            case 0: goto L11;
            case 1: goto L8;
            case 2: goto L10;
            default: goto L8;
        };
    L10:
        return false;
    L11:
        return true;
    L8:
        return A01();
    L9:
        r3 = false;
        goto L5
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wv != com.google.common.base.AbstractIterator<T> */
    @Override // java.util.Iterator
    @ParametricNullness
    public final T next() {
        if (hasNext() == false) goto L7;
        this.A00 = EnumC1337Ww.A05;
        T r3 = (T) AbstractC1319Wd.A00(this.A01);
        this.A01 = null;
        return r3;
    L7:
        throw new NoSuchElementException();
    }

    /* JADX WARN: Generic types in debug info not equals: com.facebook.ads.redexgen.X.Wv != com.google.common.base.AbstractIterator<T> */
    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
