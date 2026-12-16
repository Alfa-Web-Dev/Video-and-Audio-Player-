package org.objectweb.asm.tree;

import java.util.ArrayList;
import org.objectweb.asm.MethodVisitor;

/* JADX INFO: loaded from: classes4.dex */
public class MethodNode extends MethodVisitor {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f99635c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public InsnList f99636d;

    /* JADX INFO: renamed from: org.objectweb.asm.tree.MethodNode$1, reason: invalid class name */
    class AnonymousClass1 extends ArrayList<Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ MethodNode f99637a;

        @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
        public boolean add(Object r3) {
            this.f99637a.f99635c = r3;
            return super.add(r3);
        }
    }
}
