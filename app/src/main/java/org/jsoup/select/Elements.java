package org.jsoup.select;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.jsoup.nodes.Element;

/* JADX INFO: loaded from: classes6.dex */
public class Elements extends ArrayList<Element> {
    public Elements() {
    }

    @Override // java.util.ArrayList
    public /* bridge */ /* synthetic */ Object clone() {
        return g();
    }

    public Elements g() {
        Elements r3 = new Elements(size());
        Iterator<Element> r4 = iterator();
    L4:
        if (r4.hasNext() == false) goto L6;
        r3.add(r4.next().Z());
        goto L4
    L6:
        return r3;
    }

    public String i() {
        StringBuilder r3 = new StringBuilder();
        Iterator<Element> r4 = iterator();
    L4:
        if (r4.hasNext() == false) goto L10;
        Element r5 = r4.next();
        if (r3.length() == 0) goto L8;
        r3.append("\n");
    L8:
        r3.append(r5.y());
        goto L4
    L10:
        return r3.toString();
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return i();
    }

    public Elements(int r3) {
        super(r3);
    }

    public Elements(List r3) {
        super(r3);
    }
}
