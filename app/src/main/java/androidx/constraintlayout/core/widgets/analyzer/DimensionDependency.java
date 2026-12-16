package androidx.constraintlayout.core.widgets.analyzer;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
class DimensionDependency extends DependencyNode {
    public int wrapValue;

    DimensionDependency(WidgetRun r3) {
        super(r3);
        if ((r3 instanceof HorizontalWidgetRun) == false) goto L6;
        this.mType = DependencyNode.Type.HORIZONTAL_DIMENSION;
        return;
    L6:
        this.mType = DependencyNode.Type.VERTICAL_DIMENSION;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.DependencyNode
    public void resolve(int r3) {
        if (this.resolved == true) goto L9;
        this.resolved = true;
        this.value = r3;
        Iterator<Dependency> r4 = this.mDependencies.iterator();
    L7:
        if (r4.hasNext() == false) goto L11;
        Dependency r5 = r4.next();
        r5.update(r5);
        goto L7
    L11:
        return;
    }
}
