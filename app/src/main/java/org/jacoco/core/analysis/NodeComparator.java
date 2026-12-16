package org.jacoco.core.analysis;

import java.io.Serializable;
import java.util.Comparator;

/* JADX INFO: loaded from: classes7.dex */
public class NodeComparator implements Comparator<ICoverageNode>, Serializable {
    private static final long serialVersionUID = 8550521643608826519L;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Comparator f98896a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ICoverageNode.CounterEntity f98897b;

    /* JADX INFO: renamed from: org.jacoco.core.analysis.NodeComparator$1, reason: invalid class name */
    class AnonymousClass1 extends NodeComparator {
        private static final long serialVersionUID = -5515272752138802838L;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Comparator f98898c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Comparator f98899d;

        @Override // org.jacoco.core.analysis.NodeComparator
        public int a(ICoverageNode r3, ICoverageNode r4) {
            int r5 = this.f98898c.compare(r3, r4);
            if (r5 == 0) goto L5;
            return r5;
        L5:
            return this.f98899d.compare(r3, r4);
        }

        @Override // org.jacoco.core.analysis.NodeComparator, java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(ICoverageNode r3, ICoverageNode r4) {
            return a(r3, r4);
        }
    }

    public int a(ICoverageNode r3, ICoverageNode r4) {
        ICounter r5 = r3.a(this.f98897b);
        ICounter r6 = r4.a(this.f98897b);
        return this.f98896a.compare(r5, r6);
    }

    @Override // java.util.Comparator
    public /* bridge */ /* synthetic */ int compare(ICoverageNode r3, ICoverageNode r4) {
        return a(r3, r4);
    }
}
