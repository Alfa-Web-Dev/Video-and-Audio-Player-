package org.jacoco.agent.rt.internal_8ff85ea.asm;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MethodVisitor {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final int f98759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected MethodVisitor f98760b;

    public MethodVisitor(int r3, MethodVisitor r4) {
        if (r3 != 262144) goto L5;
    L9:
        this.f98759a = r3;
        this.f98760b = r4;
        return;
    L5:
        if (r3 == 327680) goto L9;
        throw new IllegalArgumentException();
    }
}
