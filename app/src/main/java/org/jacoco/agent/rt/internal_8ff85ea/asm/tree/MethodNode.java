package org.jacoco.agent.rt.internal_8ff85ea.asm.tree;

import java.util.ArrayList;
import org.jacoco.agent.rt.internal_8ff85ea.asm.MethodVisitor;

/* JADX INFO: loaded from: classes7.dex */
public class MethodNode extends MethodVisitor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f98792c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InsnList f98793d;

    /* JADX INFO: renamed from: org.jacoco.agent.rt.internal_8ff85ea.asm.tree.MethodNode$1, reason: invalid class name */
    class AnonymousClass1 extends ArrayList<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MethodNode f98794a;

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object r3) {
            this.f98794a.f98792c = r3;
            return super.add(r3);
        }
    }
}
