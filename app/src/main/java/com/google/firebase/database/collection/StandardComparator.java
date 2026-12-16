package com.google.firebase.database.collection;

import java.lang.Comparable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes4.dex */
public class StandardComparator<A extends Comparable<A>> implements Comparator<A> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static StandardComparator f42985a;

    static {
        f42985a = new StandardComparator();
    }

    private StandardComparator() {
    }

    public static StandardComparator b(Class r3) {
        return f42985a;
    }

    public int a(Comparable r3, Comparable r4) {
        return r3.compareTo(r4);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Object r3, Object r4) {
        return a((Comparable) r3, (Comparable) r4);
    }
}
