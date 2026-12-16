package dagger.internal;

import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class MapFactory<K, V> extends AbstractMapFactory<K, V, V> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Provider f81609b = null;

    /* JADX INFO: renamed from: dagger.internal.MapFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, V> {
    }

    static {
        f81609b = InstanceFactory.a(Collections.EMPTY_MAP);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Map b() {
        LinkedHashMap r3 = DaggerCollections.c(a().size());
        Iterator<Map.Entry<K, V>> r4 = a().entrySet().iterator();
    L4:
        if (r4.hasNext() == false) goto L7;
        Map.Entry<K, V> r5 = r4.next();
        r3.put(r5.getKey(), ((Provider) r5.getValue()).get());
        goto L4
    L7:
        return Collections.unmodifiableMap(r3);
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
