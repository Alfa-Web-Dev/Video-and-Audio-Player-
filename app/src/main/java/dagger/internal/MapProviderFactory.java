package dagger.internal;

import dagger.Lazy;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public final class MapProviderFactory<K, V> extends AbstractMapFactory<K, V, Provider<V>> implements Lazy<Map<K, Provider<V>>> {

    /* JADX INFO: renamed from: dagger.internal.MapProviderFactory$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
    }

    public static final class Builder<K, V> extends AbstractMapFactory.Builder<K, V, Provider<V>> {

        /* JADX INFO: renamed from: dagger.internal.MapProviderFactory$Builder$1, reason: invalid class name */
        class AnonymousClass1 implements Provider<Map<Object, Provider<Object>>> {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ javax.inject.Provider f81610a;

            public Map a() {
                Map r3 = (Map) this.f81610a.get();
                if (r3.isEmpty() == true) goto L5;
                LinkedHashMap r4 = DaggerCollections.c(r3.size());
                Iterator<Map.Entry<K, V>> r5 = r3.entrySet().iterator();
            L8:
                if (r5.hasNext() == false) goto L11;
                Map.Entry<K, V> r6 = r5.next();
                r4.put(r6.getKey(), Providers.a((javax.inject.Provider) r6.getValue()));
                goto L8
            L11:
                return Collections.unmodifiableMap(r4);
            L5:
                return Collections.EMPTY_MAP;
            }

            @Override // javax.inject.Provider
            public /* bridge */ /* synthetic */ Object get() {
                return a();
            }
        }
    }

    public Map b() {
        return a();
    }

    @Override // javax.inject.Provider
    public /* bridge */ /* synthetic */ Object get() {
        return b();
    }
}
