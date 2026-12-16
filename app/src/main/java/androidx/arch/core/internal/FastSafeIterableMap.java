package androidx.arch.core.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
@RestrictTo({RestrictTo.Scope.LIBRARY_GROUP_PREFIX})
public class FastSafeIterableMap<K, V> extends SafeIterableMap<K, V> {
    private final HashMap<K, SafeIterableMap.Entry<K, V>> mHashMap;

    public FastSafeIterableMap() {
        this.mHashMap = new HashMap();
    }

    @Nullable
    public Map.Entry<K, V> ceil(K r3) {
        if (contains(r3) == true) goto L5;
        return null;
    L5:
        return this.mHashMap.get(r3).mPrevious;
    }

    public boolean contains(K r3) {
        return this.mHashMap.containsKey(r3);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    @Nullable
    protected SafeIterableMap.Entry<K, V> get(K r3) {
        return this.mHashMap.get(r3);
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public V putIfAbsent(@NonNull K r3, @NonNull V r4) {
        SafeIterableMap.Entry<K, V> r5 = get(r3);
        if (r5 != null) goto L5;
        this.mHashMap.put(r3, put(r3, r4));
        return null;
    L5:
        return r5.mValue;
    }

    @Override // androidx.arch.core.internal.SafeIterableMap
    public V remove(@NonNull K r3) {
        V r4 = (V) super.remove(r3);
        this.mHashMap.remove(r3);
        return r4;
    }
}
