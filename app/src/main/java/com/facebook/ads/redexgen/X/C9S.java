package com.facebook.ads.redexgen.X;

import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import javax.annotation.CheckForNull;

/* JADX INFO: Add missing generic type declarations: [E] */
/* JADX INFO: renamed from: com.facebook.ads.redexgen.X.9S, reason: invalid class name */
/* JADX INFO: loaded from: assets/audience_network/classes.dex */
public class C9S<E> extends VP<E> {
    public static String[] A02;
    public final /* synthetic */ Set A00;
    public final /* synthetic */ Set A01;

    static {
        A02 = new String[]{"OSm0e3RL", "blR7VeAz63hNsRiDu7Y", "0JleGVqOjhuWWSJ74BTEH61vCZC3", "rVLzlt", "uHPA3vHkHSV3DEW4jngXPsouTmk8lzyw", "uEMOgZJzKPA1oXO", "qYotUWymhbO3lokEs9pDsX6bGi", "51CqHtAbrDsjwN3D"};
    }

    public C9S(final Set val$set1, final Set val$set2) {
        this.A00 = val$set1;
        this.A01 = val$set2;
        super(null);
    }

    public final VM<E> A00() {
        return new C4Q(this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(@CheckForNull Object object) {
        if (this.A00.contains(object) == false) goto L10;
        Set r3 = this.A01;
        String[] r4 = A02;
        String r5 = r4[7];
        String r6 = r4[6];
        if (r5.length() == r6.length()) goto L12;
        String[] r7 = A02;
        r7[7] = "Rn5H4z8Ul7O0ZONy";
        r7[6] = "gs3sDKYfzpL2LoqYXI3iqsOw3a";
        if (r3.contains(object) == false) goto L10;
        return true;
    L12:
        throw new RuntimeException();
    L10:
        return false;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean containsAll(Collection<?> collection) {
        if (this.A00.containsAll(collection) == true) goto L5;
    L8:
        return false;
    L5:
        if (this.A01.containsAll(collection) == false) goto L8;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return Collections.disjoint(this.A01, this.A00);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final /* bridge */ /* synthetic */ Iterator iterator() {
        return A00();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        int r3 = 0;
        Iterator<E> r4 = this.A00.iterator();
    L4:
        if (r4.hasNext() == false) goto L8;
        E r5 = r4.next();
        if (this.A01.contains(r5) == false) goto L4;
        r3 = r3 + 1;
        goto L4
    L8:
        return r3;
    }
}
