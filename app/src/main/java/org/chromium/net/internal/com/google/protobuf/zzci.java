package org.chromium.net.internal.com.google.protobuf;

import java.util.AbstractSet;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
final class zzci extends AbstractSet {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ zzcj f98467a;

    /* synthetic */ zzci(zzcj r3, zzcf r4) {
        this.f98467a = r3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final boolean contains(Object r4) {
        Map.Entry r5 = (Map.Entry) r4;
        Object r3 = r5.getKey();
        Object r6 = this.f98467a.get(r3);
        Object r7 = r5.getValue();
        if (r6 != r7) goto L5;
        return true;
    L5:
        if (r6 != null) goto L7;
    L9:
        return false;
    L7:
        if (r6.equals(r7) == false) goto L9;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        zzcj r3 = this.f98467a;
        zzcj.e(r3);
        return new zzch(r3, null);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.Set
    public final int size() {
        return this.f98467a.size();
    }
}
