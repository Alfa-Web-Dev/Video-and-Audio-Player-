package org.objectweb.asm.commons;

import org.objectweb.asm.ClassVisitor;

/* JADX INFO: loaded from: classes4.dex */
public class SerialVersionUIDAdder extends ClassVisitor {

    private static final class Item implements Comparable<Item> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f99620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f99621b;

        public int a(Item r3) {
            int r4 = this.f99620a.compareTo(r3.f99620a);
            if (r4 == 0) goto L5;
            return r4;
        L5:
            return this.f99621b.compareTo(r3.f99621b);
        }

        @Override // java.lang.Comparable
        public /* bridge */ /* synthetic */ int compareTo(Item r3) {
            return a(r3);
        }

        public boolean equals(Object r3) {
            if ((r3 instanceof Item) == true) goto L5;
        L8:
            return false;
        L5:
            if (a((Item) r3) != 0) goto L8;
            return true;
        }

        public int hashCode() {
            return this.f99620a.hashCode() ^ this.f99621b.hashCode();
        }
    }
}
