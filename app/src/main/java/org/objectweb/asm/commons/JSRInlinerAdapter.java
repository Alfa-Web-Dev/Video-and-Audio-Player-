package org.objectweb.asm.commons;

import java.util.AbstractMap;
import java.util.BitSet;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.Opcodes;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.MethodNode;

/* JADX INFO: loaded from: classes4.dex */
public class JSRInlinerAdapter extends MethodNode implements Opcodes {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final BitSet f99611e;

    private class Instantiation extends AbstractMap<LabelNode, LabelNode> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Instantiation f99612a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final BitSet f99613b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final Map f99614c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ JSRInlinerAdapter f99615d;

        Instantiation a(int r4) {
            if (this.f99613b.get(r4) == true) goto L7;
            return null;
        L7:
            if (this.f99615d.f99611e.get(r4) == true) goto L9;
            return this;
        L9:
            Instantiation r3 = this.f99612a;
            Instantiation r5 = this;
        L10:
            if (r3 == null) goto L15;
            if (r3.f99613b.get(r4) == false) goto L14;
            r5 = r3;
        L14:
            r3 = r3.f99612a;
            goto L10
        L15:
            return r5;
        }

        public LabelNode b(Object r3) {
            return c((LabelNode) r3);
        }

        LabelNode c(LabelNode r3) {
            return (LabelNode) a(this.f99615d.f99636d.f(r3)).f99614c.get(r3);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public Set entrySet() {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public boolean equals(Object r3) {
            throw new UnsupportedOperationException();
        }

        @Override // java.util.AbstractMap, java.util.Map
        public /* bridge */ /* synthetic */ Object get(Object r3) {
            return b(r3);
        }

        @Override // java.util.AbstractMap, java.util.Map
        public int hashCode() {
            throw new UnsupportedOperationException();
        }
    }
}
