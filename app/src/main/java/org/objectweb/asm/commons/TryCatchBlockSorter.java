package org.objectweb.asm.commons;

import java.util.Comparator;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.TryCatchBlockNode;

/* JADX INFO: loaded from: classes4.dex */
public class TryCatchBlockSorter extends MethodNode {

    /* JADX INFO: renamed from: org.objectweb.asm.commons.TryCatchBlockSorter$1, reason: invalid class name */
    class AnonymousClass1 implements Comparator<TryCatchBlockNode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ TryCatchBlockSorter f99622a;

        private int a(TryCatchBlockNode r3) {
            int r4 = this.f99622a.f99636d.f(r3.f99638a);
            return this.f99622a.f99636d.f(r3.f99639b) - r4;
        }

        public int b(TryCatchBlockNode r3, TryCatchBlockNode r4) {
            return a(r3) - a(r4);
        }

        @Override // java.util.Comparator
        public /* bridge */ /* synthetic */ int compare(TryCatchBlockNode r3, TryCatchBlockNode r4) {
            return b(r3, r4);
        }
    }
}
