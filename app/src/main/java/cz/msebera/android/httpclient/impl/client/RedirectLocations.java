package cz.msebera.android.httpclient.impl.client;

import java.net.URI;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public class RedirectLocations extends AbstractList<Object> {
    private final List<URI> all;
    private final Set<URI> unique;

    public RedirectLocations() {
        this.unique = new HashSet();
        this.all = new ArrayList();
    }

    public void add(URI r3) {
        this.unique.add(r3);
        this.all.add(r3);
    }

    public boolean contains(URI r3) {
        return this.unique.contains(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object get(int r3) {
        return get(r3);
    }

    public List<URI> getAll() {
        return new ArrayList(this.all);
    }

    @Override // java.util.AbstractList, java.util.List
    public /* bridge */ /* synthetic */ Object remove(int r3) {
        return remove(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public Object set(int r3, Object r4) {
        URI r5 = (URI) r4;
        URI r6 = this.all.set(r3, r5);
        this.unique.remove(r6);
        this.unique.add(r5);
        if (this.all.size() == this.unique.size()) goto L5;
        this.unique.addAll(this.all);
    L5:
        return r6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.all.size();
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object r3) {
        return this.unique.contains(r3);
    }

    @Override // java.util.AbstractList, java.util.List
    public URI get(int r3) {
        return this.all.get(r3);
    }

    public boolean remove(URI r4) {
        boolean r3 = this.unique.remove(r4);
        if (r3 == false) goto L10;
        Iterator<URI> r5 = this.all.iterator();
    L6:
        if (r5.hasNext() == false) goto L10;
        if (r5.next().equals(r4) == false) goto L6;
        r5.remove();
    L10:
        return r3;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int r3, Object r4) {
        URI r5 = (URI) r4;
        this.all.add(r3, r5);
        this.unique.add(r5);
    }

    @Override // java.util.AbstractList, java.util.List
    public URI remove(int r3) {
        URI r4 = this.all.remove(r3);
        this.unique.remove(r4);
        if (this.all.size() == this.unique.size()) goto L5;
        this.unique.addAll(this.all);
    L5:
        return r4;
    }
}
