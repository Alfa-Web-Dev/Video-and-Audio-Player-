package com.google.firebase.database.collection;

import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ImmutableSortedMap<K, V> implements Iterable<Map.Entry<K, V>> {

    public static class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final KeyTranslator f42957a = null;

        public interface KeyTranslator<C, D> {
            Object a(Object r3);
        }

        static {
            f42957a = new a();
        }

        public static /* synthetic */ Object a(Object r3) {
            return r3;
        }

        public static ImmutableSortedMap b(List r3, Map r4, KeyTranslator r5, Comparator r6) {
            if (r3.size() >= 25) goto L7;
            return ArraySortedMap.u(r3, r4, r5, r6);
        L7:
            return RBTreeSortedMap.o(r3, r4, r5, r6);
        }

        public static ImmutableSortedMap c(Comparator r3) {
            return new ArraySortedMap(r3);
        }

        public static ImmutableSortedMap d(Map r3, Comparator r4) {
            if (r3.size() >= 25) goto L7;
            return ArraySortedMap.x(r3, r4);
        L7:
            return RBTreeSortedMap.p(r3, r4);
        }

        public static KeyTranslator e() {
            return f42957a;
        }
    }

    public ImmutableSortedMap() {
    }

    public abstract boolean a(Object r3);

    public abstract Iterator a0();

    public abstract Object d(Object r3);

    public abstract Comparator e();

    public boolean equals(Object r6) {
        if (this != r6) goto L6;
        return true;
    L6:
        if ((r6 instanceof ImmutableSortedMap) == true) goto L8;
        return false;
    L8:
        ImmutableSortedMap r7 = (ImmutableSortedMap) r6;
        if (e().equals(r7.e()) == true) goto L12;
        return false;
    L12:
        if (size() == r7.size()) goto L14;
        return false;
    L14:
        Iterator r3 = iterator();
        Iterator r8 = r7.iterator();
    L16:
        if (r3.hasNext() == false) goto L20;
        if (((Map.Entry) r3.next()).equals(r8.next()) == true) goto L16;
        return false;
    L20:
        return true;
    }

    public abstract Object f();

    public abstract Object g();

    public abstract Object h(Object r3);

    public int hashCode() {
        int r3 = e().hashCode();
        Iterator r4 = iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3 = (r3 * 31) + ((Map.Entry) r4.next()).hashCode();
        goto L4
    L6:
        return r3;
    }

    public abstract void i(LLRBNode.NodeVisitor r3);

    public abstract boolean isEmpty();

    @Override // java.lang.Iterable
    public abstract Iterator iterator();

    public abstract ImmutableSortedMap k(Object r3, Object r4);

    public abstract ImmutableSortedMap l(Object r3);

    public abstract int size();

    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append(getClass().getSimpleName());
        r3.append("{");
        Iterator r4 = iterator();
        boolean r5 = true;
    L4:
        if (r4.hasNext() == false) goto L10;
        Map.Entry r6 = (Map.Entry) r4.next();
        if (r5 == false) goto L8;
        r5 = false;
    L9:
        r3.append("(");
        r3.append(r6.getKey());
        r3.append("=>");
        r3.append(r6.getValue());
        r3.append(")");
        goto L4
    L8:
        r3.append(", ");
        goto L9
    L10:
        r3.append("};");
        return r3.toString();
    }
}
