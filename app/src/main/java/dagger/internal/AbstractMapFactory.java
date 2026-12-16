package dagger.internal;

import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
abstract class AbstractMapFactory<K, V, V2> implements Factory<Map<K, V2>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map f81599a;

    public static abstract class Builder<K, V, V2> {
    }

    final Map a() {
        return this.f81599a;
    }
}
