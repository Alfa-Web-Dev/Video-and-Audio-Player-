package com.google.common.graph;

import com.google.common.base.Preconditions;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
@ElementTypesAreNonnullByDefault
class MapIteratorCache<K, V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f37348a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile transient Map.Entry f37349b;

    static /* synthetic */ Map a(MapIteratorCache r3) {
        return r3.f37348a;
    }

    static /* synthetic */ Map.Entry b(MapIteratorCache r3, Map.Entry r4) {
        r3.f37349b = r4;
        return r4;
    }

    final boolean c(Object r3) {
        if (e(r3) == null) goto L5;
        return true;
    L5:
        if (this.f37348a.containsKey(r3) == true) goto L11;
        return false;
    L11:
        return true;
    }

    Object d(Object r3) {
        Preconditions.t(r3);
        Object r4 = e(r3);
        if (r4 == null) goto L5;
        return r4;
    L5:
        return f(r3);
    }

    Object e(Object r3) {
        Map.Entry r4 = this.f37349b;
        if (r4 != null) goto L5;
        return null;
    L5:
        if (r4.getKey() == r3) goto L7;
        return null;
    L7:
        return r4.getValue();
    }

    final Object f(Object r3) {
        Preconditions.t(r3);
        return this.f37348a.get(r3);
    }

    final Set g() {
        return new AnonymousClass1(this);
    }
}
