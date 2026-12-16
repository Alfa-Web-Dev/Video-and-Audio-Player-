package cz.msebera.android.httpclient.protocol;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
final class ChainBuilder<E> {
    private final LinkedList<E> list;
    private final Map<Class<?>, E> uniqueClasses;

    public ChainBuilder() {
        this.list = new LinkedList();
        this.uniqueClasses = new HashMap();
    }

    private void ensureUnique(E r3) {
        E r4 = this.uniqueClasses.remove(r3.getClass());
        if (r4 == null) goto L5;
        this.list.remove(r4);
    L5:
        this.uniqueClasses.put(r3.getClass(), r3);
    }

    public ChainBuilder<E> addAllFirst(Collection<E> r3) {
        if (r3 == null) goto L8;
        Iterator<E> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        addFirst(r4.next());
    L8:
        return this;
    }

    public ChainBuilder<E> addAllLast(Collection<E> r3) {
        if (r3 == null) goto L8;
        Iterator<E> r4 = r3.iterator();
    L6:
        if (r4.hasNext() == false) goto L8;
        addLast(r4.next());
    L8:
        return this;
    }

    public ChainBuilder<E> addFirst(E r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        ensureUnique(r3);
        this.list.addFirst(r3);
        return this;
    }

    public ChainBuilder<E> addLast(E r3) {
        if (r3 != null) goto L4;
        return this;
    L4:
        ensureUnique(r3);
        this.list.addLast(r3);
        return this;
    }

    public LinkedList<E> build() {
        return new LinkedList(this.list);
    }

    public ChainBuilder<E> addAllFirst(E... r4) {
        if (r4 == null) goto L7;
        int r3 = r4.length;
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L7;
        addFirst(r4[r5]);
        r5 = r5 + 1;
    L7:
        return this;
    }

    public ChainBuilder<E> addAllLast(E... r4) {
        if (r4 == null) goto L7;
        int r3 = r4.length;
        int r5 = 0;
    L5:
        if (r5 >= r3) goto L7;
        addLast(r4[r5]);
        r5 = r5 + 1;
    L7:
        return this;
    }
}
