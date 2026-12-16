package com.facebook.ads.redexgen.X;

import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9T, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C9T<E> extends VP<E> {
    public final /* synthetic */ Set A00;
    public final /* synthetic */ Set A01;

    public C9T(final Set val$set1, final Set val$set2) {
        this.A00 = val$set1;
        this.A01 = val$set2;
        super(null);
    }

    public final VM<E> A00() {
        return new C4R(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object object) {
        if (this.A00.contains(object) == false) goto L5;
    L6:
        return true;
    L5:
        if (this.A01.contains(object) == true) goto L6;
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        if (this.A00.isEmpty() == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A01.isEmpty() == false) goto L8;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return A00();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int r3 = this.A00.size();
        Iterator<E> r4 = this.A01.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        E r5 = r4.next();
        if (this.A00.contains(r5) == true) goto L4;
        r3 = r3 + 1;
        goto L4
    L8:
        return r3;
    }
}
