package com.google.common.collect;

import com.google.common.annotations.GwtCompatible;
import com.google.common.base.Preconditions;
import java.io.Serializable;

/* JADX INFO: loaded from: classes4.dex */
@GwtCompatible
@ElementTypesAreNonnullByDefault
final class NaturalOrdering extends Ordering<Comparable<?>> implements Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    static final NaturalOrdering f36910c = null;
    private static final long serialVersionUID = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private transient Ordering f36911a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private transient Ordering f36912b;

    static {
        f36910c = new NaturalOrdering();
    }

    private NaturalOrdering() {
    }

    private Object readResolve() {
        return f36910c;
    }

    @Override // com.google.common.collect.Ordering, java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
        return o((Comparable) r3, (Comparable) r4);
    }

    @Override // com.google.common.collect.Ordering
    public Ordering h() {
        Ordering r3 = this.f36911a;
        if (r3 != null) goto L6;
        Ordering r4 = super.h();
        this.f36911a = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering i() {
        Ordering r3 = this.f36912b;
        if (r3 != null) goto L6;
        Ordering r4 = super.i();
        this.f36912b = r4;
        return r4;
    L6:
        return r3;
    }

    @Override // com.google.common.collect.Ordering
    public Ordering m() {
        return ReverseNaturalOrdering.f36997a;
    }

    public int o(Comparable r3, Comparable r4) {
        Preconditions.t(r3);
        Preconditions.t(r4);
        return r3.compareTo(r4);
    }

    public String toString() {
        return "Ordering.natural()";
    }
}
