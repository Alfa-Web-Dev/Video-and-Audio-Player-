package org.apache.http.impl.client;

import java.net.URI;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.apache.http.annotation.NotThreadSafe;

/* JADX INFO: loaded from: classes7.dex */
@NotThreadSafe
public class RedirectLocations {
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

    public List<URI> getAll() {
        return new ArrayList(this.all);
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
}
