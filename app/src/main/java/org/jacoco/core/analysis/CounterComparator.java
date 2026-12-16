package org.jacoco.core.analysis;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class CounterComparator implements Comparator<ICounter>, Serializable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final CounterComparator f98860c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final CounterComparator f98861d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final CounterComparator f98862e = null;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final CounterComparator f98863f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final CounterComparator f98864g = null;
    private static final long serialVersionUID = -3777463066252746748L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ICounter.CounterValue f98865a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f98866b;

    static {
        f98860c = new CounterComparator(ICounter.CounterValue.f98876a);
        f98861d = new CounterComparator(ICounter.CounterValue.f98878c);
        f98862e = new CounterComparator(ICounter.CounterValue.f98877b);
        f98863f = new CounterComparator(ICounter.CounterValue.f98880e);
        f98864g = new CounterComparator(ICounter.CounterValue.f98879d);
    }

    private CounterComparator(ICounter.CounterValue r3) {
        this(r3, false);
    }

    public int a(ICounter r3, ICounter r4) {
        int r5 = Double.compare(r3.c(this.f98865a), r4.c(this.f98865a));
        if (this.f98866b == true) goto L5;
        return r5;
    L5:
        return -r5;
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(ICounter r3, ICounter r4) {
        return a(r3, r4);
    }

    private CounterComparator(ICounter.CounterValue r3, boolean r4) {
        this.f98865a = r3;
        this.f98866b = r4;
    }
}
