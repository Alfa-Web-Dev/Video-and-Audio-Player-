package org.jacoco.core.internal.flow;

import org.objectweb.asm.MethodVisitor;

/* JADX INFO: loaded from: classes7.dex */
public abstract class MethodProbesVisitor extends MethodVisitor {
    public MethodProbesVisitor() {
        this(null);
    }

    public MethodProbesVisitor(MethodVisitor r3) {
        super(589824, r3);
    }
}
