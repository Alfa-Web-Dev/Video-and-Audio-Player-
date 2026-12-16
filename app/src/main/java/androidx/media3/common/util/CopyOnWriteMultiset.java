package androidx.media3.common.util;

import androidx.annotation.GuardedBy;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
@UnstableApi
public final class CopyOnWriteMultiset<E> implements Iterable<E> {

    @GuardedBy("lock")
    private final Map<E, Integer> elementCounts;

    @GuardedBy("lock")
    private Set<E> elementSet;

    @GuardedBy("lock")
    private List<E> elements;
    private final Object lock;

    public CopyOnWriteMultiset() {
        this.lock = new Object();
        this.elementCounts = new HashMap();
        this.elementSet = Collections.EMPTY_SET;
        this.elements = Collections.EMPTY_LIST;
    }

    public void add(E r5) {
        Object r3 = this.lock;
        monitor-enter(r3);
        ArrayList r4 = new ArrayList(this.elements);     // Catch: Throwable -> L7
        r4.add(r5);     // Catch: Throwable -> L7
        this.elements = Collections.unmodifiableList(r4);     // Catch: Throwable -> L7
        Integer r6 = this.elementCounts.get(r5);     // Catch: Throwable -> L7
        if (r6 != null) goto L9;
        HashSet r7 = new HashSet(this.elementSet);     // Catch: Throwable -> L7
        r7.add(r5);     // Catch: Throwable -> L7
        this.elementSet = Collections.unmodifiableSet(r7);     // Catch: Throwable -> L7
    L9:
        Map<E, Integer> r8 = this.elementCounts;     // Catch: Throwable -> L7
        int r9 = 1;
        if (r6 == null) goto L12;
        r9 = 1 + r6.intValue();     // Catch: Throwable -> L7
    L12:
        r8.put(r5, Integer.valueOf(r9));     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return;
    L7:
        th = move-exception;
        throw th;
    }

    public int count(E r3) {
        Object r4 = this.lock;
        monitor-enter(r4);
    L7:
        th = move-exception;
        throw th;
    L5:
        if (this.elementCounts.containsKey(r3) == false) goto L9;
        int r5 = this.elementCounts.get(r3).intValue();     // Catch: Throwable -> L7
    L10:
        monitor-exit(r4);     // Catch: Throwable -> L7
        return r5;
    L9:
        r5 = 0;
        goto L10
    }

    public Set<E> elementSet() {
        Object r3 = this.lock;
        monitor-enter(r3);
        Set<E> r4 = this.elementSet;     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    @Override // java.lang.Iterable
    public Iterator<E> iterator() {
        Object r3 = this.lock;
        monitor-enter(r3);
        Iterator<E> r4 = this.elements.iterator();     // Catch: Throwable -> L7
        monitor-exit(r3);     // Catch: Throwable -> L7
        return r4;
    L7:
        th = move-exception;
        throw th;
    }

    public void remove(E r5) {
        Object r3 = this.lock;
        monitor-enter(r3);
        Integer r4 = this.elementCounts.get(r5);     // Catch: Throwable -> L8
        if (r4 != null) goto L10;
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L10:
        ArrayList r6 = new ArrayList(this.elements);     // Catch: Throwable -> L8
        r6.remove(r5);     // Catch: Throwable -> L8
        this.elements = Collections.unmodifiableList(r6);     // Catch: Throwable -> L8
        if (r4.intValue() != 1) goto L13;
        this.elementCounts.remove(r5);     // Catch: Throwable -> L8
        HashSet r7 = new HashSet(this.elementSet);     // Catch: Throwable -> L8
        r7.remove(r5);     // Catch: Throwable -> L8
        this.elementSet = Collections.unmodifiableSet(r7);     // Catch: Throwable -> L8
    L14:
        monitor-exit(r3);     // Catch: Throwable -> L8
        return;
    L13:
        this.elementCounts.put(r5, Integer.valueOf(r4.intValue() - 1));     // Catch: Throwable -> L8
    L8:
        th = move-exception;
        throw th;
    }
}
