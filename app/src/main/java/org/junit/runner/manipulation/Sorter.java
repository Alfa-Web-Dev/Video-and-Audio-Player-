package org.junit.runner.manipulation;

import java.util.Comparator;
import org.junit.runner.Description;

/* JADX INFO: loaded from: classes3.dex */
public class Sorter extends Ordering implements Comparator<Description> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Sorter f99464b = null;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator f99465a;

    static {
        f99464b = new Sorter(new AnonymousClass1());
    }

    public Sorter(Comparator r3) {
        this.f99465a = r3;
    }

    public void a(Object r3) {
        if ((r3 instanceof Sortable) == false) goto L6;
        ((Sortable) r3).sort(this);
        return;
    }

    public int b(Description r3, Description r4) {
        return this.f99465a.compare(r3, r4);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(Description r3, Description r4) {
        return b(r3, r4);
    }
}
