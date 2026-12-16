package com.bumptech.glide.load.engine.bitmap_recycle;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: loaded from: classes2.dex */
class PrettyPrintTreeMap<K, V> extends TreeMap<K, V> {
    @Override // java.util.AbstractMap
    public String toString() {
        StringBuilder r3 = new StringBuilder();
        r3.append("( ");
        Iterator<Map.Entry<K, V>> r4 = entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        Map.Entry<K, V> r5 = r4.next();
        r3.append('{');
        r3.append(r5.getKey());
        r3.append(':');
        r3.append(r5.getValue());
        r3.append("}, ");
        goto L4
    L7:
        if (isEmpty() == true) goto L9;
        r3.replace(r3.length() - 2, r3.length(), "");
    L9:
        r3.append(" )");
        return r3.toString();
    }
}
