package com.bytedance.sdk.component.qam;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes2.dex */
public class xp<K, V> {
    private final Map<V, Set<K>> nf;
    private final Map<K, V> qam;

    public xp() {
        this.qam = new HashMap();
        this.nf = new HashMap();
    }

    public void nf(K r3) {
        V r4 = this.qam.remove(r3);
        if (r4 == null) goto L13;
        Set<K> r5 = this.nf.get(r4);
        if (r5 == null) goto L11;
        r5.remove(r3);
        if (r5.isEmpty() == false) goto L12;
        this.nf.remove(r4);
        return;
    L12:
        return;
    L11:
        return;
    }

    public void qam(Set<K> r4, V r5) {
        Iterator<K> r3 = r4.iterator();
    L4:
        if (r3.hasNext() == false) goto L8;
        K r6 = r3.next();
        if (this.qam.containsKey(r6) == false) goto L4;
        nf(r6);
        goto L4
    L8:
        Set<K> r7 = this.nf.get(r5);
        if (r7 != null) goto L11;
        r7 = new HashSet();
        this.nf.put(r5, r7);
    L11:
        r7.addAll(r4);
        Iterator<K> r8 = r4.iterator();
    L13:
        if (r8.hasNext() == false) goto L15;
        K r9 = r8.next();
        this.qam.put(r9, r5);
        goto L13
    }

    public V qam(K r3) {
        return this.qam.get(r3);
    }

    public void qam() {
        this.qam.clear();
        this.nf.clear();
    }
}
