package org.jacoco.agent.rt.internal_8ff85ea.asm.commons;

import java.util.AbstractMap;
import java.util.BitSet;
import java.util.Map;
import java.util.Set;
import org.jacoco.agent.rt.internal_8ff85ea.asm.Opcodes;
import org.jacoco.agent.rt.internal_8ff85ea.asm.tree.LabelNode;
import org.jacoco.agent.rt.internal_8ff85ea.asm.tree.MethodNode;

/* JADX INFO: loaded from: classes7.dex */
public class JSRInlinerAdapter extends MethodNode implements Opcodes {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final BitSet f98776e;

    private class Instantiation extends AbstractMap<LabelNode, LabelNode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Instantiation f98777a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final BitSet f98778b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f98779c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ JSRInlinerAdapter f98780d;

        public Instantiation a(int r4) {
            if (this.f98778b.get(r4) == true) goto L7;
            return null;
        L7:
            if (this.f98780d.f98776e.get(r4) == true) goto L9;
            return this;
        L9:
            Instantiation r3 = this.f98777a;
            Instantiation r5 = this;
        L10:
            if (r3 == null) goto L15;
            if (r3.f98778b.get(r4) == false) goto L14;
            r5 = r3;
        L14:
            r3 = r3.f98777a;
            goto L10
        L15:
            return r5;
        }

        public LabelNode b(Object r3) {
            return c((LabelNode) r3);
        }

        public LabelNode c(LabelNode r3) {
            return (LabelNode) a(this.f98780d.f98793d.b(r3)).f98779c.get(r3);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            return null;
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object get(Object r3) {
            return b(r3);
        }
    }
}
