package org.hamcrest.internal;

import java.util.Iterator;
import org.hamcrest.SelfDescribing;

/* JADX INFO: loaded from: classes7.dex */
public class SelfDescribingValueIterator<T> implements Iterator<SelfDescribing> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Iterator f98737a;

    public SelfDescribingValueIterator(Iterator r3) {
        this.f98737a = r3;
    }

    public SelfDescribing b() {
        return new SelfDescribingValue(this.f98737a.next());
    }

    @Override // java.util.Iterator
    public boolean hasNext() {
        return this.f98737a.hasNext();
    }

    @Override // java.util.Iterator
    public /* bridge */ /* synthetic */ SelfDescribing next() {
        return b();
    }

    @Override // java.util.Iterator
    public void remove() {
        this.f98737a.remove();
    }
}
