package org.chromium.net.internal.com.google.protobuf;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzbb implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Iterator f98395a;

    public zzbb(Iterator r3) {
        this.f98395a = r3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f98395a.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        Map.Entry r3 = (Map.Entry) this.f98395a.next();
        if ((r3.getValue() instanceof zzbc) == true) goto L5;
        return r3;
    L5:
        return new zzba(r3, null);
    }

    @Override // java.util.Iterator
    public final void remove() {
        this.f98395a.remove();
    }
}
