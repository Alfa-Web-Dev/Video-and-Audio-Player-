package org.objectweb.asm.tree.analysis;

import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public class SourceValue implements Value {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f99656a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Set f99657b;

    public boolean equals(Object r4) {
        if ((r4 instanceof SourceValue) == true) goto L5;
        return false;
    L5:
        SourceValue r5 = (SourceValue) r4;
        if (this.f99656a == r5.f99656a) goto L8;
    L11:
        return false;
    L8:
        if (this.f99657b.equals(r5.f99657b) == false) goto L11;
        return true;
    }

    public int hashCode() {
        return this.f99657b.hashCode();
    }
}
